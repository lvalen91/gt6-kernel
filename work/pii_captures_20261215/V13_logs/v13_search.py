#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-2.0-only
# V13 value search: searches each removed protected value (v13_values.py) and the owner
# identity of the host in all corpus views (v13_corpus.py) and in the raw capture files,
# in many encodings. The patterns go to ripgrep through a pipe; no value is written to disk.
# Output: one TSV row per hit with a masked value only.
# Usage: python3 -I v13_search.py <project root> <corpus dir> <out.tsv> <patterns-summary.tsv>
import os
import re
import sys
import base64
import hashlib
import ipaddress
import subprocess
import collections
import urllib.parse

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import v13_values as V  # noqa: E402

PROJ, CORPUS, OUT, PSUM = sys.argv[1:5]
RG = os.environ.get('V13_RG', '/opt/homebrew/Caskroom/claude-code/2.1.352/claude')
HEX = re.compile(rb'^[0-9A-Fa-f]+$')
GENERIC_HOST_TOKENS = {b'macbook', b'macpro', b'imac', b'local', b'pro', b'air', b'mini'}

pats = collections.defaultdict(set)   # pattern bytes (lower) -> {(cat, vid, enc, boundary)}
vinfo = {}                            # vid -> (cat, masked shape, source)
excluded = collections.Counter()      # (cat, reason) -> count of values left out


BAD_UTF8 = collections.Counter()
BOUND = {'alpha': re.compile(rb'[A-Za-z]'), 'digit': re.compile(rb'[0-9]'), 'hex': re.compile(rb'[0-9A-Fa-f]')}


def add(cat, vid, enc, p, boundary=''):
    if not p or len(p) < 4:
        return
    try:
        p.decode('utf-8')
    except UnicodeDecodeError:
        BAD_UTF8[(cat, enc)] += 1
        return
    pats[p.lower()].add((cat, vid, enc, boundary))


def b64_variants(raw):
    """base64 forms of raw bytes at the 3 alignments in a longer stream (stable middle part)."""
    out = set()
    for k in range(3):
        e = base64.b64encode(b'\0' * k + raw)
        start = (k * 4 + 2) // 3 + (1 if k else 0)
        end = len(e) - (e.count(b'=') + 2)
        mid = e[start:end] if k else e.rstrip(b'=')
        if len(mid) >= 6:
            out.add(mid)
            out.add(mid.replace(b'+', b'-').replace(b'/', b'_'))
    return out


def text_forms(cat, vid, v, boundary=''):
    add(cat, vid, 'plain', v, boundary)
    add(cat, vid, 'hex', v.hex().encode())
    add(cat, vid, 'utf16le-hex', v.decode('latin-1').encode('utf-16-le').hex().encode())
    for b in b64_variants(v):
        add(cat, vid, 'base64', b)
    q = urllib.parse.quote(v, safe='').encode()
    if q != v:
        add(cat, vid, 'urlenc', q)
    qp = urllib.parse.quote_plus(v).encode()
    if qp != v and qp != q:
        add(cat, vid, 'urlenc+', qp)
    r = v.decode('utf-8', 'replace')[::-1].encode('utf-8')
    if len(v) >= 6 and r != v and b'\xef\xbf\xbd' not in r:
        add(cat, vid, 'reversed', r, boundary)


def mac12(v):
    """12 hex digits of a MAC in any separator form, or None."""
    h = re.sub(rb'[^0-9A-Fa-f]', b'', v)
    if re.search(rb'[G-Zg-z]', re.sub(rb'0[xX]', b'', v)):
        return None
    return h.lower() if len(h) == 12 else None


def mac_forms(cat, vid, h):
    o = [h[i:i + 2] for i in range(0, 12, 2)]
    add(cat, vid, 'mac-colon', b':'.join(o))
    add(cat, vid, 'mac-dash', b'-'.join(o))
    add(cat, vid, 'mac-plain', h, 'hex')
    add(cat, vid, 'mac-dot', b'.'.join((h[0:4], h[4:8], h[8:12])))
    add(cat, vid, 'mac-nap', h[0:4] + b':' + h[4:6] + b':' + h[6:12])
    add(cat, vid, 'mac-addr()', h[0:4] + b',' + h[4:6] + b',' + h[6:12])
    add(cat, vid, 'mac-space', b' '.join(o))
    add(cat, vid, 'mac-0x', b' '.join(b'0x' + x for x in o))
    ro = o[::-1]
    add(cat, vid, 'mac-rev-colon', b':'.join(ro))
    add(cat, vid, 'mac-rev-plain', b''.join(ro), 'hex')
    add(cat, vid, 'mac-last4', b':'.join(o[2:]))
    add(cat, vid, 'mac-mask4', b'xx:xx:' + b':'.join(o[2:]))
    for b in b64_variants(bytes.fromhex(h.decode())):
        if len(b) >= 8:
            add(cat, vid, 'mac-base64', b)


def ipv6_forms(cat, vid, v):
    try:
        a = ipaddress.IPv6Address(v.decode())
    except ValueError:
        return False
    full = a.exploded.encode()
    add(cat, vid, 'ip6-full', full)
    add(cat, vid, 'ip6-compressed', a.compressed.encode())
    add(cat, vid, 'ip6-32hex', full.replace(b':', b''), 'hex')
    pre = a.exploded.split(':')[:4]
    pfx = ipaddress.IPv6Network(':'.join(pre) + '::/64')
    vp = vid + '/64'
    vinfo[vp] = (cat + '_PREFIX', V.mask(pfx.network_address.compressed), vinfo[vid][2])
    add(cat + '_PREFIX', vp, 'p64-exploded', ':'.join(pre).encode() + b':')
    add(cat + '_PREFIX', vp, 'p64-short', ':'.join(x.lstrip('0') or '0' for x in pre).encode() + b':')
    add(cat + '_PREFIX', vp, 'p64-16hex', ''.join(pre).encode(), False)
    add(cat + '_PREFIX', vp, 'p64-arpa', '.'.join(reversed(''.join(pre))).encode() + b'.ip6.arpa')
    add(cat + '_PREFIX', vp, 'p64-arpa-nibbles', '.'.join(reversed(''.join(pre))).encode())
    # the /48 site prefix, compressed form
    add(cat + '_PREFIX', vp, 'p48-short', ':'.join(x.lstrip('0') or '0' for x in pre[:3]).encode() + b':')
    return True


def coord_forms(cat, vid, v):
    """A decimal coordinate with 4+ decimals: full, 4-decimal truncation, E5/E6/E7 integers, NMEA."""
    m = re.fullmatch(rb'(-?)(\d{1,3})\.(\d+)', v)
    if not m or len(m.group(3)) < 4:
        return False
    sign, deg, dec = m.groups()
    add(cat, vid, 'coord-full', v, 'digit')
    add(cat, vid, 'coord-4dec', deg + b'.' + dec[:4], 'digit')
    if sign:
        add(cat, vid, 'coord-4dec-abs', deg + b'.' + dec[:4], 'digit')
    for e, n in ((b'E5', 5), (b'E6', 6), (b'E7', 7)):
        if len(dec) >= n:
            add(cat, vid, 'coord-int' + e.decode(), sign + deg + dec[:n], 'digit')
    val = float(v)
    d = int(abs(val))
    mins = (abs(val) - d) * 60
    add(cat, vid, 'coord-nmea', b'%d%07.4f' % (d, mins), 'digit')
    add(cat, vid, 'coord-nmea2', b'%d%05.2f' % (d, mins), 'digit')
    return True


def main():
    vals, rows = V.derive(PROJ)
    src = collections.defaultdict(set)
    for rel, n, cat, m, label in rows:
        src[cat].add(label)
    vid_of = {}
    k = collections.Counter()

    def vid_for(cat, v):
        key = (cat, v)
        if key not in vid_of:
            k[cat] += 1
            vid_of[key] = '%s-%03d' % (cat, k[cat])
            vinfo[vid_of[key]] = (cat, V.mask(v), ','.join(sorted(src.get(cat, {'host'}))))
        return vid_of[key]

    for cat, vs in sorted(vals.items()):
        for v in sorted(vs):
            v = v.strip()
            if cat in ('MAC_OTHER', 'WIFI_BSSID'):
                h = mac12(v)
                if h:
                    mac_forms(cat, vid_for(cat, v), h)
                elif re.fullmatch(rb'(?:[Xx]{2}:){4}[0-9A-Fa-f]{2}:[0-9A-Fa-f]{2}', v):
                    vid = vid_for(cat, v)
                    add(cat, vid, 'mac-partial', v)
                else:
                    excluded[(cat, 'not a MAC form')] += 1
            elif cat == 'IPV6_GLOBAL':
                vid = vid_for(cat, v)
                if not ipv6_forms(cat, vid, v):
                    excluded[(cat, 'not an IPv6 address')] += 1
            elif cat == 'SECRET':
                vid = vid_for(cat, v)
                h = re.sub(rb'[^0-9A-Fa-f]', b'', v)
                add(cat, vid, 'plain', v)
                if len(h) >= 8:
                    add(cat, vid, 'hex-nosep', h, 'hex')
                    if len(h) % 2 == 0:
                        raw = bytes.fromhex(h.decode())
                        add(cat, vid, 'hex-revbytes', raw[::-1].hex().encode(), 'hex')
                        add(cat, vid, 'hex-colon', b':'.join(h[i:i + 2] for i in range(0, len(h), 2)))
                        for b in b64_variants(raw):
                            add(cat, vid, 'base64-raw', b)
                if len(h) == 32:
                    ipv6_like = b':'.join(h[i:i + 4] for i in range(0, 32, 4))
                    add(cat, vid, 'hex-4group', ipv6_like)
            elif cat == 'GOOGLE_ACCOUNT':
                vid = vid_for(cat, v)
                text_forms(cat, vid, v)
                try:
                    raw = base64.urlsafe_b64decode(v + b'=' * (-len(v) % 4))
                    add(cat, vid, 'b64-decoded-hex', raw.hex().encode())
                    add(cat, vid, 'b64-std', base64.b64encode(raw).rstrip(b'='))
                except Exception:
                    pass
            elif cat == 'LOCATION':
                parts = [p for p in re.split(rb'[:,]', v) if p]
                if len(parts) > 1 and all(re.fullmatch(rb'-?\d+\.\d+', p) for p in parts):
                    add(cat, vid_for(cat, v), 'pair', v)
                    for p in parts:
                        coord_forms(cat, vid_for(cat, p), p)
                elif re.fullmatch(rb'-?\d+\.\d+', v):
                    if not coord_forms(cat, vid_for(cat, v), v):
                        excluded[(cat, 'number with fewer than 4 decimals')] += 1
                elif re.fullmatch(rb'\d{1,2}:\d{2}', v):
                    excluded[(cat, 'clock time (sunrise or sunset)')] += 1
                elif len(v) >= 4:
                    text_forms(cat, vid_for(cat, v), v, boundary='alpha')
                else:
                    excluded[(cat, 'shorter than 4')] += 1
            elif cat == 'CELL':
                if re.fullmatch(rb'\d+', v):
                    if len(v) >= 5 and v.strip(b'0') and v != b'2147483647':
                        vid = vid_for(cat, v)
                        add(cat, vid, 'decimal', v, 'digit')
                        if int(v) >= 0x1000000:
                            add(cat, vid, 'hex', b'%x' % int(v), 'hex')
                    else:
                        excluded[(cat, 'number shorter than 5 digits or no cell ID')] += 1
                elif len(v) >= 16:
                    add(cat, vid_for(cat, v), 'hash', v)
                else:
                    excluded[(cat, 'short non-numeric')] += 1
            elif cat == 'RDS':
                hx = re.findall(rb'0[xX]([0-9A-Fa-f]{2})', v)
                t = bytes(int(x, 16) for x in hx)[:8].strip() if len(hx) >= 8 else v
                t = t.strip(b' -')
                if len(t) >= 4 and re.search(rb'[A-Za-z]', t):
                    text_forms(cat, vid_for(cat, t), t, boundary='alpha')
                else:
                    excluded[(cat, 'PS text shorter than 4 or no letter')] += 1
            elif cat in ('PERSON_NAME', 'WIFI_SSID', 'ACCOUNT_NAME', 'PUBLIC_IP', 'IMEI'):
                if cat == 'IMEI':
                    excluded[(cat, 'IMEI is KEEP (D21)')] += 1
                    continue
                t = v.strip(b'"\'')
                if len(t) >= 4:
                    text_forms(cat, vid_for(cat, t), t, boundary='alpha')
                else:
                    excluded[(cat, 'shorter than 4')] += 1
            else:
                excluded[(cat, 'other category')] += 1

    ident = V.owner_identity()
    for cat, vs in sorted(ident.items()):
        for v in sorted(vs):
            if cat == 'HOST_NAME' and v.lower() in GENERIC_HOST_TOKENS:
                excluded[(cat, 'generic host word')] += 1
                continue
            vid = vid_for(cat, v)
            vinfo[vid] = (cat, V.mask(v), 'host user database, git config, scutil')
            text_forms(cat, vid, v, boundary=('alpha' if cat != 'OWNER_EMAIL' else ''))

    # run ripgrep: fixed strings, any case, all bytes, only-matching with byte offsets
    plist = sorted(pats)
    roots = [os.path.join(PROJ, 'source', 'captures')] + [
        os.path.join(CORPUS, d) for d in ('member', 'u16le', 'u16be', 'hexdec', 'b64dec', 'txtdec')
        if os.path.isdir(os.path.join(CORPUS, d))]
    if os.environ.get('V13_ROOTS'):
        # positive control: search other roots (for example the unredacted originals)
        roots = os.environ['V13_ROOTS'].split(':')
    # One ripgrep pass per category, patterns longest first. ripgrep reports leftmost-first,
    # non-overlapping matches, thus each reported region is scanned again here for every
    # pattern of the category that starts inside it (no hidden overlap, no lost boundary case).
    cmd = ['rg', '-F', '-i', '-a', '-o', '-b', '-n', '--null', '--no-ignore', '--hidden', '--no-messages',
           '--no-config', '-g', '!twadbfifo', '-f', '-'] + roots
    bycat = collections.defaultdict(set)
    for p, ent in pats.items():
        for cat, vid, enc, bnd in ent:
            bycat[cat].add(p)
    rcs = {}
    hits = []
    seen = set()
    cache = {}

    def data_of(p):
        if p not in cache:
            cache.clear()
            cache[p] = open(p, 'rb').read()
        return cache[p]

    decoded = tuple(os.path.join(CORPUS, d) + os.sep for d in ('u16le', 'u16be', 'hexdec', 'b64dec', 'txtdec'))
    prefix_skipped = collections.Counter()

    for cat in sorted(bycat):
        plist = sorted(bycat[cat], key=lambda x: (-len(x), x))
        idx = collections.defaultdict(list)
        for p in plist:
            idx[p[:4]].append(p)
        pr = subprocess.run(cmd, input=b'\n'.join(plist) + b'\n', capture_output=True, executable=RG)
        rcs[cat] = pr.returncode
        for line in pr.stdout.split(b'\n'):
            if not line:
                continue
            path, rest = line.split(b'\0', 1)
            ln, off, mt = rest.split(b':', 2)
            p = path.decode()
            off = int(off)
            d = data_of(p)
            if p.startswith(decoded):
                # decoded views: "<origin line or offset>\t<text>"; the first column is not data
                ls = d.rfind(b'\n', 0, off) + 1
                tab = d.find(b'\t', ls)
                if tab >= off:
                    prefix_skipped[cat] += 1
                    continue
            for s in range(off, off + len(mt)):
                for q in idx.get(d[s:s + 4].lower(), ()):
                    if d[s:s + len(q)].lower() != q:
                        continue
                    for c2, vid, enc, bnd in pats[q]:
                        if c2 != cat:
                            continue
                        if bnd and not os.environ.get('V13_NOBOUND'):
                            # boundary classes: 'alpha' (a text value: no letter next to it; a digit
                            # or "_" next to it is allowed, for example a tar header "00<name>"),
                            # 'digit' (a number: no digit next to it), 'hex' (no hex digit next to it)
                            a = d[s - 1:s] if s > 0 else b''
                            b = d[s + len(q):s + len(q) + 1]
                            cls = BOUND[bnd]
                            if (a and cls.match(a)) or (b and cls.match(b)):
                                continue
                        key = (p, s, vid, enc)
                        if key not in seen:
                            seen.add(key)
                            hits.append((p, int(ln), s, cat, vid, enc, len(q)))
    rc = max(rcs.values()) if rcs else 0
    plist = sorted(pats)
    # map corpus files to origins
    origin = {}
    with open(os.path.join(CORPUS, 'map.tsv')) as f:
        next(f)
        for r in f:
            view, cp, of, mem = r.rstrip('\n').split('\t')
            origin[cp] = (view, of, mem)
    with open(OUT, 'w') as o:
        o.write('view\torigin file\tmember\tline\tbyte offset\tcategory\tvalue id\tmasked value\tencoding\tsearched file\tsearched line\tsearched offset\tmatch length\n')
        for p, ln, off, cat, vid, enc, mlen in hits:
            sp, sl, so = p, ln, off
            view, of, mem = origin.get(p, ('raw', os.path.relpath(p, PROJ), ''))
            if view != 'raw':
                # decoded views hold "<origin line or offset>\t<text>" lines
                try:
                    lines = open(p, 'rb').read().split(b'\n')
                    ln_o = lines[ln - 1].split(b'\t', 1)[0].decode()
                except Exception:
                    ln_o = '?'
                if view in ('u16le', 'u16be'):
                    off, ln = ln_o, '-'
                elif view in ('hexdec', 'b64dec', 'txtdec'):
                    ln, off = ln_o, '-'
            o.write('%s\t%s\t%s\t%s\t%s\t%s\t%s\t%s\t%s\t%s\t%s\t%s\t%d\n' % (view, of, mem, ln, off, cat, vid, vinfo[vid][1], enc, sp, sl, so, mlen))
    with open(PSUM, 'w') as o:
        o.write('value id\tcategory\tmasked value\tvalue source\tpatterns\n')
        npv = collections.Counter()
        for p, ent in pats.items():
            for cat, vid, enc, bnd in ent:
                npv[vid] += 1
        for vid in sorted(vinfo):
            cat, m, s = vinfo[vid]
            o.write('%s\t%s\t%s\t%s\t%d\n' % (vid, cat, m, s, npv[vid]))
        for (cat, why), n in sorted(excluded.items()):
            o.write('EXCLUDED\t%s\t%s\t-\t%d\n' % (cat, why, n))
    print('patterns', len(plist), 'values', len(vinfo), 'rg exit per category', rcs, 'hits', len(hits),
          'matches in the first column of decoded views (skipped)', dict(prefix_skipped))
    print('stderr lines', len(pr.stderr.splitlines()), 'invalid UTF-8 patterns left out', dict(BAD_UTF8))
    sys.exit(0 if rc in (0, 1) else 2)


if __name__ == '__main__':
    main()
