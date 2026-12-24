#!/usr/bin/env python3
# Redaction tool for source/captures (decision D48).
# It builds the value list at run time from the captures. It holds no value and prints no value.
# Usage:
#   python3 -I redact_captures.py scan  <captures root> <NUL file list> <out.json>
#   python3 -I redact_captures.py apply <captures root> <NUL file list> <out.json>
#   python3 -I redact_captures.py leak  <captures root> <NUL file list> <out.json> [<archive of unredacted originals>]
# The optional archive gives the values again after the redaction.
# The file list holds project-relative paths (git ls-files -z). The out.json holds counts and sha256 only.
import os, re, sys, io, json, stat, gzip, tarfile, zipfile, hashlib, ipaddress, collections

MODE, ROOT, LIST, OUT = sys.argv[1:5]
EXTRA = sys.argv[5:]
PROJ = os.path.dirname(os.path.dirname(os.path.abspath(ROOT)))
PH = {'GPS': b'<GPS-REDACTED>', 'IP': b'<IP-REDACTED>', 'MAC': b'<MAC-REDACTED>',
      'SECRET': b'<SECRET-REDACTED>', 'ACCOUNT': b'<ACCOUNT-REDACTED>'}
ARCH_EXT = ('.tgz', '.tar', '.tar.gz', '.gz', '.zip')
Q = rb'(?:\\?"|&quot;)'


def is_binary(data):
    if not data:
        return False
    sample = data[:65536]
    if b'\x00' in sample:
        return True
    nontext = sum(1 for b in sample if b < 9 or (13 < b < 32 and b != 27) or b == 127)
    return nontext > len(sample) * 0.05


def members(path, data):
    """Yield (member name, bytes) for an archive. Raise on a read error."""
    low = path.lower()
    if low.endswith(('.tgz', '.tar', '.tar.gz')):
        with tarfile.open(fileobj=io.BytesIO(data)) as tf:
            for m in tf.getmembers():
                if m.isfile():
                    yield m.name, tf.extractfile(m).read()
    elif low.endswith('.gz'):
        yield '(gzip stream)', gzip.decompress(data)
    elif low.endswith('.zip'):
        with zipfile.ZipFile(io.BytesIO(data)) as zf:
            for n in zf.namelist():
                yield n, zf.read(n)


def walk_all(root):
    """All regular files below root. Never open a non-regular file (named pipe)."""
    for dp, dn, fn in os.walk(root):
        for f in sorted(fn):
            p = os.path.join(dp, f)
            if stat.S_ISREG(os.lstat(p).st_mode):
                yield p


IP6_RE = re.compile(rb'(?<![0-9A-Fa-f:.])((?:[0-9A-Fa-f]{1,4}:){1,7}:?(?:[0-9A-Fa-f]{1,4})?(?::[0-9A-Fa-f]{1,4})*)(?![0-9A-Fa-f:])')
IP6_CTX = re.compile(rb'inet6|\bdev\s+\w+|Scope:\s*Global|\bvia\b')
NAP_RE = re.compile(rb'[0-9A-Fa-f]{4}:[0-9A-Fa-f]{2}:[0-9A-Fa-f]{6}(?![0-9A-Fa-f])')
NAP_CTX = re.compile(rb'(?:lastaddr\s*=\s*|key:lastaddr value:\s*|e_lastdev_addr:\s*|hfp_connect(?:_last)? addr\(|hfp_disconnect\w* addr\()([0-9A-Fa-f]{4}:[0-9A-Fa-f]{2}:[0-9A-Fa-f]{6})(?![0-9A-Fa-f])')
OWN_CTX = re.compile(rb'SetAddr\s+([0-9A-Fa-f]{4}:[0-9A-Fa-f]{2}:[0-9A-Fa-f]{6})')
KEY_CTX = re.compile(rb'(?m)^\s*(Salt256Bit|LE_LOCAL_KEY_\w+|LinkKey|LE_KEY_\w+)\s*=\s*([0-9A-Fa-f]{16,})')
NETD_CTX = re.compile(rb'stable_secret\]?\s*[:=]\s*\[?([0-9A-Fa-f:]{16,})')
ACCT_CTX = re.compile(rb'for account: \[([^\]\r\n]+)\]')
CITY_XML = re.compile(rb'(Weather_CityName|Weather_CityId|\w*LastCityId|\w*CityName|\w*CityId)">([^<]+)<')
LOC_OBJ = re.compile(Q + rb'location' + Q + rb'\s*:\s*\{(.*?)\}', re.S)
TZ_CTX = re.compile(Q + rb'timezone' + Q + rb'\s*:\s*' + Q + rb'([A-Za-z_]+/[A-Za-z_/+-]+)' + Q + rb'|persist\.sys\.timezone\]: \[([^\]]+)\]')


def loc_field(obj, key):
    m = re.search(Q + key + Q + rb'\s*:\s*' + Q + rb'(.*?)' + Q, obj, re.S)
    return m.group(1) if m else None


def global6(tok):
    try:
        a = ipaddress.IPv6Address(tok.decode('ascii'))
    except ValueError:
        return None
    if b'::' not in tok and tok.count(b':') != 7:
        return None
    return a if a in ipaddress.ip_network('2000::/3') else None


class Values:
    def __init__(self):
        self.city_names, self.city_ids, self.tz = set(), set(), set()
        self.nets, self.ip_tokens = set(), set()
        self.phone, self.own_nap = set(), set()
        self.secrets, self.keynames = set(), collections.Counter()
        self.accounts = set()
        self.path_shapes = collections.Counter()

    def feed(self, data):
        for m in CITY_XML.finditer(data):
            (self.city_ids if m.group(1).endswith(b'Id') else self.city_names).add(m.group(2).strip())
        for m in LOC_OBJ.finditer(data):
            o = m.group(1)
            i, n, p = loc_field(o, rb'id'), loc_field(o, rb'name'), loc_field(o, rb'path')
            if i:
                self.city_ids.add(i.strip())
            if n:
                self.city_names.add(n.strip())
            if p:
                parts = [x.strip() for x in p.split(b',')]
                self.path_shapes[len(parts)] += 1
                for x in parts[:-2]:      # the last two parts are the region and the country (keep, D48)
                    if x:
                        self.city_names.add(x)
        for m in TZ_CTX.finditer(data):
            self.tz.add((m.group(1) or m.group(2)).strip())
        if b'inet6' in data or b' dev ' in data:
            for line in data.split(b'\n'):
                if line.count(b':') >= 4 and IP6_CTX.search(line):
                    for m in IP6_RE.finditer(line):
                        a = global6(m.group(1))
                        if a is not None:
                            self.nets.add(ipaddress.ip_network((int(a) >> 64 << 64, 64)))
                            self.ip_tokens.add(m.group(1).lower())
        for m in NAP_CTX.finditer(data):
            self.phone.add(m.group(1).lower())
        for m in OWN_CTX.finditer(data):
            self.own_nap.add(m.group(1).lower())
        for m in KEY_CTX.finditer(data):
            self.secrets.add(m.group(2)); self.keynames[m.group(1).decode()] += 1
        for m in NETD_CTX.finditer(data):
            self.secrets.add(m.group(1)); self.keynames['stable_secret'] += 1
        for m in ACCT_CTX.finditer(data):
            v = m.group(1).strip()
            if v and v.lower() not in (b'null', b'none'):
                self.accounts.add(v)

    def finish(self):
        self.phone -= self.own_nap
        self.city_names = {v for v in self.city_names if len(v) >= 3 and b'REDACTED' not in v}
        self.city_ids = {v for v in self.city_ids if len(v) >= 5 and b'REDACTED' not in v}
        self.secrets = {v for v in self.secrets if b'REDACTED' not in v}
        self.accounts = {v for v in self.accounts if b'REDACTED' not in v}
        self.phone = {v for v in self.phone if b'REDACTED' not in v}
        pats = {}
        # City names: keep the time zone form (for example Region/City), decision D48.
        gps = []
        for n in sorted(self.city_names, key=len, reverse=True):
            guards = b''
            for t in self.tz:
                for form in (n, n.replace(b' ', b'_')):
                    if t.endswith(b'/' + form):
                        guards += b'(?<!' + re.escape(t[:-len(form)]) + b')'
            for form in {n, n.replace(b' ', b'_')}:
                gps.append(guards + re.escape(form))
        for i in sorted(self.city_ids, key=len, reverse=True):
            gps.append(re.escape(i))
        pats['GPS'] = re.compile(b'|'.join(gps)) if gps else None
        self.gps_ci = re.compile(b'(?i)' + b'|'.join(gps)) if gps else None
        mac = []
        for nap in sorted(self.phone):
            hx = nap.replace(b':', b'')
            prs = [hx[i:i + 2] for i in range(0, 12, 2)]
            forms = {nap, b':'.join(prs), b'-'.join(prs), b':'.join(prs[::-1]), b'-'.join(prs[::-1]),
                     hx[0:4] + b'.' + hx[4:8] + b'.' + hx[8:12], b' '.join(prs)}
            mac += [re.escape(f) for f in sorted(forms, key=len, reverse=True)]
            mac += [b'(?<![0-9A-Fa-f])' + re.escape(x) + b'(?![0-9A-Fa-f])' for x in (hx, b''.join(prs[::-1]))]
        pats['MAC'] = re.compile(b'(?i)' + b'|'.join(mac)) if mac else None
        sec = [re.escape(s) for s in sorted(self.secrets, key=len, reverse=True)]
        pats['SECRET'] = re.compile(b'(?i)' + b'|'.join(sec)) if sec else None
        acc = [re.escape(a) for a in sorted(self.accounts, key=len, reverse=True)]
        pats['ACCOUNT'] = re.compile(b'|'.join(acc)) if acc else None
        self.pats = pats
        # First group of each personal /64 network, as a fast filter.
        self.ip_first = {('%x:' % (int(n.network_address) >> 112)).encode() for n in self.nets}
        return self

    def ip_spans(self, data):
        """Spans of IPv6 tokens that are in a personal /64 network (all text forms)."""
        low = data.lower()
        if not any(f in low for f in self.ip_first):
            return []
        out = []
        for m in IP6_RE.finditer(data):
            tok = m.group(1)
            if tok.count(b':') < 2:
                continue
            try:
                a = ipaddress.IPv6Address(tok.decode('ascii'))
            except ValueError:
                continue
            if any(a in n for n in self.nets):
                out.append(m.span(1))
        return out

    def count(self, data):
        c = collections.Counter()
        for k, p in self.pats.items():
            if p is not None:
                n = len(p.findall(data))
                if n:
                    c[k] = n
        n = len(self.ip_spans(data))
        if n:
            c['IP'] = n
        # UTF-16LE forms of the literal values (binary files).
        if b'\x00' in data[:65536]:
            for k, vals in (('GPS', self.city_names | self.city_ids), ('SECRET', self.secrets),
                            ('ACCOUNT', self.accounts), ('MAC', self.phone)):
                for v in vals:
                    w = v.decode('utf-8', 'replace').encode('utf-16-le')
                    n = data.count(w) + (data.lower().count(w.lower()) if k == 'MAC' else 0)
                    if n:
                        c[k + '_UTF16'] += n
        return c

    def redact(self, data):
        c = collections.Counter()
        for k in ('SECRET', 'ACCOUNT', 'MAC'):
            p = self.pats[k]
            if p is not None:
                data, n = p.subn(PH[k], data)
                if n:
                    c[k] = n
        spans = self.ip_spans(data)
        for s, e in reversed(spans):
            data = data[:s] + PH['IP'] + data[e:]
        if spans:
            c['IP'] = len(spans)
        p = self.pats['GPS']
        if p is not None:
            data, n = p.subn(PH['GPS'], data)
            if n:
                c['GPS'] = n
        return data, c

    def summary(self):
        return {'city names': len(self.city_names), 'city ids': len(self.city_ids), 'time zone names (keep)': len(self.tz),
                'personal /64 networks': len(self.nets), 'ipv6 text tokens in trusted lines': len(self.ip_tokens),
                'phone bt addresses': len(self.phone), 'unit bt module addresses (keep)': len(self.own_nap),
                'secret values': len(self.secrets), 'secret key names': dict(self.keynames),
                'account identifiers': len(self.accounts), 'weather path part counts': {str(k): v for k, v in self.path_shapes.items()}}


def build(root):
    v = Values()
    stats = collections.Counter()
    for p in EXTRA:
        for name, d in members(p, open(p, 'rb').read()):
            stats['extra archive members read'] += 1
            v.feed(d)
    for p in walk_all(root):
        data = open(p, 'rb').read()
        stats['files read'] += 1
        v.feed(data)
        if p.lower().endswith(ARCH_EXT):
            try:
                for name, d in members(p, data):
                    stats['archive members read'] += 1
                    v.feed(d)
            except Exception as e:
                stats['FAILED archive ' + type(e).__name__] += 1
    return v.finish(), stats


def sha(b):
    return hashlib.sha256(b).hexdigest()


def main():
    v, bstats = build(ROOT)
    files = [f for f in open(LIST, 'rb').read().decode().split('\0') if f]
    res = {'mode': MODE, 'values': v.summary(), 'build': dict(bstats), 'files in list': len(files),
           'text': {}, 'binary': {}, 'archive': {}, 'failed': {}, 'other': {}}
    tot = collections.Counter()
    nap_other = 0
    ci_extra = 0
    for rel in files:
        p = os.path.join(PROJ, rel)
        st = os.lstat(p)
        if not stat.S_ISREG(st.st_mode):
            res['other'][rel] = 'not a regular file'
            continue
        data = open(p, 'rb').read()
        if rel.lower().endswith(ARCH_EXT):
            try:
                c = collections.Counter()
                nm = 0
                for name, d in members(p, data):
                    nm += 1
                    c.update(v.count(d))
                c.update(v.count(data))
                if c:
                    res['archive'][rel] = dict(c)
                tot['archive members scanned'] += nm
            except Exception as e:
                res['failed'][rel] = type(e).__name__
            continue
        c = v.count(data)
        nap_other += sum(1 for m in NAP_RE.finditer(data) if m.group(0).lower() not in v.phone and m.group(0).lower() not in v.own_nap)
        if v.gps_ci is not None:
            ci_extra += len(v.gps_ci.findall(data)) - c.get('GPS', 0)
        if not c:
            continue
        if is_binary(data):
            res['binary'][rel] = dict(c)
            continue
        if MODE == 'apply':
            new, c2 = v.redact(data)
            assert dict(c2) == dict(c), rel
            assert new.count(b'\n') == data.count(b'\n'), rel
            assert not v.count(new), rel
            with open(p, 'wb') as fo:
                fo.write(new)
            os.utime(p, ns=(st.st_atime_ns, st.st_mtime_ns))
            # No file sizes in the log: a size difference can show the length of a value.
            res['text'][rel] = {'counts': dict(c), 'old': sha(data), 'new': sha(new), 'lines': data.count(b'\n')}
        else:
            res['text'][rel] = {'counts': dict(c), 'old': sha(data), 'lines': data.count(b'\n')}
        tot.update(c)
    res['totals in text files'] = dict(tot)
    res['NAP-form addresses that are not in the value list and not the unit address'] = nap_other
    res['case-insensitive city matches that the exact match does not cover'] = ci_extra
    json.dump(res, open(OUT, 'w'), indent=1, sort_keys=True)
    print('mode', MODE, 'files', len(files), 'text files with values', len(res['text']), 'binary', len(res['binary']),
          'archives', len(res['archive']), 'failed', len(res['failed']), 'totals', dict(tot))
    if MODE == 'leak':
        sys.exit(1 if (res['text'] or res['binary'] or res['archive'] or res['failed']) else 0)


if __name__ == '__main__':
    main()
