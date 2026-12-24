#!/usr/bin/env python3
# Second redaction tool for source/captures (decision D48, verifier rows V06-V08, V12, V14, V15).
# It builds all value lists at run time from the captures. It holds no value and prints no value.
# Usage:
#   python3 -I redact2_captures.py scan   <captures root> <NUL file list> <out.json> [<archive> ...]
#   python3 -I redact2_captures.py apply  <captures root> <NUL file list> <out.json> [<archive> ...]
#   python3 -I redact2_captures.py leak   <captures root> <NUL file list> <out.json> [<archive> ...]
#   python3 -I redact2_captures.py report <captures root> <NUL file list> <out.tsv>  [<archive> ...]
# The optional archives hold the unredacted originals. They give the values again after the redaction.
# The file list holds project-relative paths (git ls-files -z). The outputs hold counts, sha256 and
# masked forms (2 characters + "***") only.
import os, re, sys, io, json, stat, gzip, tarfile, zipfile, hashlib, collections

PH = {'GPS': b'<GPS-REDACTED>', 'MAC': b'<MAC-REDACTED>', 'BSSID': b'<BSSID-REDACTED>', 'SECRET': b'<SECRET-REDACTED>'}
ARCH_EXT = ('.tgz', '.tar', '.tar.gz', '.gz', '.zip')
H = rb'[0-9A-Fa-f]'
H2 = H + rb'{2}'
M6 = H2 + rb'(?::' + H2 + rb'){5}'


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


# ---- Token finders (generic forms). Group 1 is the address text. ----
# "SA:" and "DA:" come before an address in the wlan driver lines; "DA" is also a hex pair.
F_COLON = re.compile(rb'(?:(?<=[^0-9A-Za-z:][SD]A:)|(?<!' + H + rb')(?<!' + H2 + rb':))(' + M6 + rb')(?!:?' + H + rb')')
F_DASH = re.compile(rb'(?<![0-9A-Fa-f-])(' + H2 + rb'(?:-' + H2 + rb'){5})(?![0-9A-Fa-f-])')
F_NAP = re.compile(rb'(?<!' + H + rb')(?<!' + H2 + rb':)(' + H + rb'{4}:' + H2 + rb':' + H + rb'{6})(?!:?' + H + rb')')
# Form of the blink database lines: Addr(nnnn,uu,llllll), also without the brackets.
F_ADDR = re.compile(rb'(?<![0-9A-Za-z,])(' + H + rb'{4},' + H2 + rb',' + H + rb'{6})(?![0-9A-Za-z,])')
F_DOT = re.compile(rb'(?<![0-9A-Fa-f.])(' + H + rb'{4}\.' + H + rb'{4}\.' + H + rb'{4})(?![0-9A-Fa-f.])')
# Plain 12-digit form: only after a key that names an address.
PLAIN_KEY = rb'(?:get_name_by_addr:|(?<=REDACTED>)!=|(?<=' + H + rb'{12})!=|ADDR=|ADDR  \||mac_address:|addr\(|_mac = \'|BTmac\]: \[|(?i:bd_?addr|bssid|mac_?addr|macaddr|hwaddr)\w{0,8}["\']?\s?[:=]\s?["\'\[]?)'
F_PLAIN = re.compile(PLAIN_KEY + rb'(' + H + rb'{12})(?![0-9A-Za-z])')
F_PLAIN_L = re.compile(rb'(?<![0-9A-Za-z])(' + H + rb'{12})(?=!=)')
# Partial form of the Android log: XX:XX:XX:XX:hh:hh (also other mask lengths).
F_PART = re.compile(rb'(?<![0-9A-Za-z:])((?:(?:XX|xx|\*\*):){1,5}' + H2 + rb'(?::' + H2 + rb'){0,4})(?![:0-9A-Za-z])')
F_KEY = re.compile(rb'(?<=key\()(' + H2 + rb'(?::' + H2 + rb'){3})(?=\))')
FINDERS = (('colon', F_COLON), ('dash', F_DASH), ('nap', F_NAP), ('nap-comma', F_ADDR), ('dot', F_DOT),
           ('plain', F_PLAIN), ('plain', F_PLAIN_L))

# ---- Contexts that prove an address of the unit (label RAW: the interface or adapter gives it). ----
OWN_CTX = [re.compile(p) for p in (
    rb'link/ether (' + M6 + rb')',
    rb'HWaddr (' + M6 + rb')',
    rb'/sys/class/net/\S+ addr=(' + M6 + rb')(?![:0-9A-Fa-f])',
    rb'(?m)^\s*[Aa]ddress: (' + M6 + rb')\s*$',
    rb'(?m)^Address = (' + M6 + rb')\s*$',
    rb'Own MAC address: (' + M6 + rb')',
    rb'GET_MAC_ADDR\) return: \d+, Mac = (' + M6 + rb')',
    rb'wlan\d+\(vdevid-\d+\): (' + M6 + rb') connected to',
    rb'\(wlan\d+\) changed from (' + M6 + rb') to ' + M6,
    rb'\(wlan\d+\) changed from ' + M6 + rb' to (' + M6 + rb')',
    rb'hwAddress: (' + M6 + rb')',
    rb'Ethernet CONNECT(?:ING|ED) extra: (' + M6 + rb')',
    rb'bdroid\.bdaddr\]: \[(' + M6 + rb')\]',
    rb'patch_dl_manager[^\n]{0,12}: BD Address: (' + M6 + rb')',
    rb'Stored Bluetoothaddress: (' + M6 + rb')',
    rb'Bluetooth Adapter address changed to (' + M6 + rb')',
    rb'Stored bluetooth Name=[^,\n]*,Address=(' + M6 + rb')',
    rb'bluetooth_address=(' + M6 + rb')',
    rb'AdapterProperties[^\n]{0,12}: Address is:(' + M6 + rb')',
    rb'set_bt_config SetAddr\s+(' + H + rb'{4}:' + H2 + rb':' + H + rb'{6})(?!' + H + rb')',
    rb'local_mac_address:(' + H + rb'{12})(?![0-9A-Za-z])',
    rb'localaddr\((' + H + rb'{12})\)',
    rb'local_BT_mac = \'(' + H + rb'{12})(?![0-9A-Za-z])',
    rb'persist\.zj\.BTmac\]: \[(' + H + rb'{12})\]',
)]
# Contexts of the wlan driver that give the address of the unit's own interface.
# INFERENCE basis: the unit transmits these frames itself (management frames and EAPOL frames are not forwarded).
OWN_CTX_DRV = [re.compile(p) for p in (
    rb'(?:Disassoc|Deauth) TX: [^\n]{0,80} to \S+ [Ff]rom (' + M6 + rb')',
    rb'(?:Disassoc|Deauth) RX: [^\n]{0,40} from \S+ for (' + M6 + rb')',
    rb', on mac (' + M6 + rb'), vdev',
    rb'EAPOL-\d TX: SA:(' + M6 + rb')',
    rb'EAPOL-\d RX: SA:\S+ DA:(' + M6 + rb')',
)]
# Contexts that give an access point address (the authenticator sends EAPOL message 1 and 3).
AP_CTX = [re.compile(p) for p in (
    rb'EAPOL-[13] RX: SA:(' + M6 + rb')',
    rb'EAPOL-[24] TX: SA:\S+ DA:(' + M6 + rb')',
    rb'(?i)bssid\s?[:=]\s?(' + M6 + rb')',
    rb'connected to (' + M6 + rb')',
)]
ZERO = b'0' * 12
BCAST = b'f' * 12
ANDROID_DEFAULT = b'020000000000'      # Android constant for "no address" (WifiInfo.DEFAULT_MAC_ADDRESS)
MCAST_PREFIX = (b'01005e', b'3333', b'0180c2')

GPS_PATS = [re.compile(p) for p in (
    rb'(?<=loadWeather: location = )(-?\d+(?:\.\d+)?\s*[:,;]\s*-?\d+(?:\.\d+)?)',
    # Sunrise and sunset values that the weather app calculates from the position (GpsManage).
    '(?<=日出时间值：)([0-9.]+)'.encode(), '(?<=日落时间值：)([0-9.]+)'.encode(),
    '(?<=日出时间：)([0-9]{1,2}:[0-9]{2})'.encode(), '(?<=日落时间：)([0-9]{1,2}:[0-9]{2})'.encode(),
    '(?<=rc值 = )([0-9.]+)'.encode(),
    '(?<=rl值 = )([0-9.]+)'.encode(),
)]
# Checks for coordinate forms that must give 0 (not used for the replacement).
GPS_CHECK = {
    'location = <number>': re.compile(rb'(?i)location\s?=\s?-?\d+\.\d+'),
    'latitude/longitude key with a number': re.compile(rb'(?i)(?:latitude|longitude|(?<![a-z_])(?:lat|lng|lon)(?![a-z_]))["\']?\s?[=:]\s?["\']?-?\d{1,3}\.\d+'),
    'Location[...] with numbers': re.compile(rb'Location\[\w+\s+-?\d{1,3}\.\d+,\s*-?\d{1,3}\.\d+'),
    'NMEA sentence': re.compile(rb'\$(?:G[PNLAB]|BD)(?:GGA|RMC|GLL|GSV|GSA|VTG|GNS|ZDA),'),
    'geo: URI or URL parameter with a pair': re.compile(rb'(?i)(?:geo:|[?&](?:q|ll|latlng|location|lat|lon)=)-?\d{1,3}\.\d+'),
    'sunrise or sunset value (GpsManage)': re.compile('(?:日出时间值：|日落时间值：|日出时间：|日落时间：|rc值 = |rl值 = )[0-9]'.encode()),
}
# Coordinate pair with 4 or more decimals. Lines of these known classes are not positions.
GPS_PAIR = re.compile(rb'(?<![\d.\w])(-?\d{1,3}\.\d{4,})\s*[,:;/ ]\s*(-?\d{1,3}\.\d{4,})(?![\d.])')
GPS_PAIR_NOT = re.compile(rb'ColorDisplayService|MonotoneCubicSpline|mSpline|extfrag|unusable_index|Node \d+, zone|fraction|xdpi|hAcc=|matrix|Matrix|scale|\d\.\d+ \d\.\d+ \d\.\d+')


def norm(tok):
    """12 hex characters, lower case. The Addr() and NAP forms have the same byte order as the colon form."""
    return re.sub(rb'[^0-9a-f]', b'', tok.lower())


def exempt(v):
    return v in (ZERO, BCAST, ANDROID_DEFAULT) or v.startswith(MCAST_PREFIX)


def forms(v):
    """Text forms of one address value (bytes, lower case)."""
    p = [v[i:i + 2] for i in range(0, 12, 2)]
    r = p[::-1]
    out = set()
    for q in (p, r):
        for sep in (b':', b'-', b' ', b'_', b'.', b','):
            out.add(sep.join(q))
        j = b''.join(q)
        out.add(j[0:4] + b':' + j[4:6] + b':' + j[6:12])
        out.add(j[0:4] + b',' + j[4:6] + b',' + j[6:12])
        out.add(j[0:4] + b'.' + j[4:8] + b'.' + j[8:12])
        out.add(j[0:4] + b' ' + j[4:8] + b' ' + j[8:12])
        out.add(j[0:6] + b'-' + j[6:12])
        out.add(j[0:6] + b':' + j[6:12])
        out.add(b', '.join(b'0x' + x for x in q))
        out.add(b' '.join(b'0x' + x for x in q))
    return out


class Values:
    def __init__(self):
        self.seen = collections.defaultdict(collections.Counter)   # value -> form -> count
        self.own = collections.defaultdict(set)                    # value -> context numbers
        self.own_drv = collections.defaultdict(set)
        self.ap = set()
        self.keys = set()
        self.partial = set()
        self.gps = set()

    def feed(self, data, generic=True):
        if generic:
            for name, f in FINDERS:
                for m in f.finditer(data):
                    self.seen[norm(m.group(1))][name] += 1
            for m in F_PART.finditer(data):
                self.partial.add(m.group(1).lower())
            for m in F_KEY.finditer(data):
                self.keys.add(m.group(1).lower())
            for p in GPS_PATS:
                for m in p.finditer(data):
                    self.gps.add(m.group(1))
        for i, p in enumerate(OWN_CTX):
            for m in p.finditer(data):
                self.own[norm(m.group(1))].add(i)
        for i, p in enumerate(OWN_CTX_DRV):
            for m in p.finditer(data):
                self.own_drv[norm(m.group(1))].add(i)
        for p in AP_CTX:
            for m in p.finditer(data):
                self.ap.add(norm(m.group(1)))

    def finish(self):
        self.ownset = {v for v in set(self.own) | set(self.own_drv) if not exempt(v)}
        self.third = {v for v in self.seen if v not in self.ownset and not exempt(v)}
        self.conflict = {v for v in self.ap if v in self.ownset}
        self.apset = {v for v in self.ap if v in self.third}
        # A partial form stays only if its visible end is the end of an address of the unit.
        own_tail = set()
        for v in self.ownset:
            p = [v[i:i + 2] for i in range(0, 12, 2)]
            for n in range(1, 6):
                own_tail.add(b':'.join(p[-n:]))
        self.own_tail = own_tail
        alt_mac, alt_ap = [], []
        for v in sorted(self.third):
            dst = alt_ap if v in self.apset else alt_mac
            for f in sorted(forms(v), key=len, reverse=True):
                dst.append(re.escape(f))
            for q in (v, b''.join([v[i:i + 2] for i in range(0, 12, 2)][::-1])):
                dst.append(b'(?<![0-9A-Za-z])' + q + b'(?![0-9A-Za-z])')
        self.re_ap = re.compile(b'(?i)' + b'|'.join(alt_ap)) if alt_ap else None
        self.re_mac = re.compile(b'(?i)' + b'|'.join(alt_mac)) if alt_mac else None
        ks = sorted(self.keys)
        kf = set()
        for k in ks:
            kf |= {k, k.replace(b':', b''), k.replace(b':', b' '), k.replace(b':', b'-')}
        self.re_key = re.compile(b'(?i)(?<![0-9A-Za-z:])(?:' + b'|'.join(re.escape(k) for k in sorted(kf, key=len, reverse=True)) + b')(?![0-9A-Za-z:])') if kf else None
        gs = sorted(self.gps, key=len, reverse=True)
        self.gps_parts = set()
        for g in gs:
            for part in re.split(rb'\s*[:,;]\s*', g):
                if b'.' in part and len(part.split(b'.')[1]) >= 3:
                    self.gps_parts.add(part)
        return self

    def third_tok(self, tok):
        v = norm(tok)
        return len(v) == 12 and v not in self.ownset and not exempt(v)

    def part_personal(self, tok):
        tail = re.sub(rb'^(?:(?:xx|\*\*):)+', b'', tok.lower())
        return tail not in self.own_tail

    def spans(self, data, text=True):
        """List of (start, end, placeholder type). The generic finders run only on text data."""
        sp = []
        if text:
            for m in F_KEY.finditer(data):
                sp.append((m.start(1), m.end(1), 'SECRET'))
            for name, f in FINDERS:
                for m in f.finditer(data):
                    if self.third_tok(m.group(1)):
                        sp.append((m.start(1), m.end(1), 'BSSID' if norm(m.group(1)) in self.apset else 'MAC'))
            for m in F_PART.finditer(data):
                if self.part_personal(m.group(1)):
                    sp.append((m.start(1), m.end(1), 'MAC'))
            for p in GPS_PATS:
                for m in p.finditer(data):
                    sp.append((m.start(1), m.end(1), 'GPS'))
        for rx, k in ((self.re_ap, 'BSSID'), (self.re_mac, 'MAC'), (self.re_key if text else None, 'SECRET')):
            if rx is not None:
                for m in rx.finditer(data):
                    sp.append((m.start(), m.end(), k))
        # Remove the spans that are inside an earlier or a longer span.
        sp.sort(key=lambda s: (s[0], -(s[1] - s[0])))
        out, end = [], -1
        for s in sp:
            if s[0] >= end:
                out.append(s)
                end = s[1]
        return out

    def count(self, data, text=True):
        c = collections.Counter(k for _, _, k in self.spans(data, text))
        if not text:
            for vals, k in ((self.third, 'MAC_UTF16'),):
                low = data.lower()
                for v in vals:
                    for f in (b':'.join(v[i:i + 2] for i in range(0, 12, 2)), v):
                        n = low.count(f.decode().encode('utf-16-le'))
                        if n:
                            c[k] += n
        return c

    def redact(self, data):
        sp = self.spans(data)
        c = collections.Counter(k for _, _, k in sp)
        for s, e, k in reversed(sp):
            data = data[:s] + PH[k] + data[e:]
        return data, c

    def summary(self):
        return {'address values found (all forms)': len(self.seen),
                'addresses of the unit (interface or adapter context)': len({v for v in self.own if not exempt(v)}),
                'addresses of the unit (wlan driver context only)': len({v for v in self.own_drv if v not in self.own and not exempt(v)}),
                'exempt values (zero, broadcast, multicast, Android default)': len({v for v in self.seen if exempt(v)}),
                'third-party addresses': len(self.third), 'of these: access point addresses': len(self.apset),
                'values that are in an access point context and in a unit context (must be 0)': len(self.conflict),
                'pairing key fragments key(..)': len(self.keys), 'partial address forms': len(self.partial),
                'position values (coordinate pairs, sunrise and sunset values)': len(self.gps)}


def build(root, extra):
    v = Values()
    stats = collections.Counter()
    for p in extra:
        for name, d in members(p, open(p, 'rb').read()):
            stats['extra archive members read'] += 1
            v.feed(d, generic=not is_binary(d))
    for p in walk_all(root):
        data = open(p, 'rb').read()
        stats['files read'] += 1
        v.feed(data, generic=not is_binary(data))
        if p.lower().endswith(ARCH_EXT):
            try:
                for name, d in members(p, data):
                    stats['archive members read'] += 1
                    v.feed(d, generic=not is_binary(d))
            except Exception as e:
                stats['FAILED archive ' + type(e).__name__] += 1
    return v.finish(), stats


def sha(b):
    return hashlib.sha256(b).hexdigest()


def mask(v):
    return v[:2].decode() + '***'


def main():
    mode, root, lst, out = sys.argv[1:5]
    extra = sys.argv[5:]
    proj = os.path.dirname(os.path.dirname(os.path.abspath(root)))
    v, bstats = build(root, extra)
    files = [f for f in open(lst, 'rb').read().decode().split('\0') if f]
    if mode == 'report':
        with open(out, 'w') as fo:
            fo.write('class\tmasked value\tforms and counts in the value-list sources\tcontext numbers (unit)\n')
            for val in sorted(v.seen, key=lambda x: (x not in v.ownset, exempt(x), x not in v.apset, x)):
                cls = 'EXEMPT' if exempt(val) else 'UNIT' if val in v.own else 'UNIT (driver context)' if val in v.ownset else 'ACCESS POINT' if val in v.apset else 'THIRD PARTY'
                fo.write('%s\t%s\t%s\t%s\n' % (cls, mask(val), '; '.join('%s %d' % kv for kv in sorted(v.seen[val].items())),
                                               ','.join(str(i) for i in sorted(v.own.get(val, ()))) + ('|drv ' + ','.join(str(i) for i in sorted(v.own_drv[val])) if val in v.own_drv else '')))
        print(json.dumps(v.summary(), indent=1))
        return
    res = {'mode': mode, 'values': v.summary(), 'build': dict(bstats), 'files in list': len(files),
           'text': {}, 'binary': {}, 'archive': {}, 'failed': {}, 'other': {}}
    tot = collections.Counter()
    for rel in files:
        p = os.path.join(proj, rel)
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
                    c.update(v.count(d, text=not is_binary(d)))
                if c:
                    res['archive'][rel] = dict(c)
                tot['archive members scanned'] += nm
            except Exception as e:
                res['failed'][rel] = type(e).__name__
            continue
        if is_binary(data):
            c = v.count(data, text=False)
            if c:
                res['binary'][rel] = dict(c)
            continue
        c = v.count(data)
        if not c:
            continue
        if mode == 'apply':
            new, c2 = v.redact(data)
            assert dict(c2) == dict(c), rel
            assert new.count(b'\n') == data.count(b'\n'), rel
            assert not v.count(new), rel
            with open(p, 'wb') as fo:
                fo.write(new)
            os.utime(p, ns=(st.st_atime_ns, st.st_mtime_ns))
            res['text'][rel] = {'counts': dict(c), 'old': sha(data), 'new': sha(new), 'lines': data.count(b'\n')}
        else:
            res['text'][rel] = {'counts': dict(c), 'old': sha(data), 'lines': data.count(b'\n')}
        tot.update(c)
    res['totals in text files'] = dict(tot)
    json.dump(res, open(out, 'w'), indent=1, sort_keys=True)
    print('mode', mode, 'files', len(files), 'text files with values', len(res['text']), 'binary', len(res['binary']),
          'archives', len(res['archive']), 'failed', len(res['failed']), 'totals', dict(tot))
    if mode == 'leak':
        sys.exit(1 if (res['text'] or res['binary'] or res['archive'] or res['failed']) else 0)


if __name__ == '__main__':
    main()
