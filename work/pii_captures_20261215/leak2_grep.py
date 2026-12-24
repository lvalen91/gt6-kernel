#!/usr/bin/env python3
# Final leak check, round 2, for the capture files that become tracked (decision D48).
# It builds the value lists at run time with redact_captures.py (D48 classes) and redact2_captures.py
# (addresses, access points, pairing key fragments, position values). It gives the values to grep -a on stdin.
# It prints counts only. It holds no value.
# The system grep is slow with a long pattern list. Thus each check uses a short list or one extended
# pattern, and the checks run in parallel on parts of the file list.
# Usage: python3 -I leak2_grep.py <captures root> <NUL file list> <empty scratch folder> <archive> [<archive> ...]
# The archives hold the unredacted originals. The scratch folder gets the members of the tracked archives
# (numbered files), because grep must read each member.
import os, re, sys, subprocess, collections, importlib.util
from concurrent.futures import ThreadPoolExecutor

ROOT, LIST, SCRATCH = sys.argv[1:4]
ARCH = sys.argv[4:]
here = os.path.dirname(os.path.abspath(__file__))
sys.argv = ['redact_captures.py', 'leak', ROOT, LIST, os.devnull] + ARCH


def load(name):
    spec = importlib.util.spec_from_file_location(name, os.path.join(here, name + '.py'))
    mod = importlib.util.module_from_spec(spec)
    spec.loader.exec_module(mod)
    return mod


rc = load('redact_captures')
r2 = load('redact2_captures')
v1, st1 = rc.build(ROOT)
v2, st2 = r2.build(ROOT, ARCH)
plain = [os.path.join(rc.PROJ, f) for f in open(LIST, 'rb').read().decode().split('\0') if f]
plain = [f for f in plain if os.path.isfile(f) and not os.path.islink(f)]

# Members of the tracked archives, as numbered files in the scratch folder.
assert os.path.isdir(SCRATCH) and not os.listdir(SCRATCH), 'the scratch folder must be empty'
memb, n_arch, failed = [], 0, 0
for f in plain:
    if f.lower().endswith(r2.ARCH_EXT):
        n_arch += 1
        try:
            for name, d in r2.members(f, open(f, 'rb').read()):
                p = os.path.join(SCRATCH, '%06d' % len(memb))
                with open(p, 'wb') as fo:
                    fo.write(d)
                memb.append(p)
        except Exception:
            failed += 1
SETS = (('tracked files', plain), ('archive members', memb))
POOL = ThreadPoolExecutor(max_workers=max(2, (os.cpu_count() or 4) - 2))


def parts(files, n):
    """Split a file list into n parts of almost equal size in bytes. The names are relative to the scratch folder or absolute."""
    if not files:
        return []
    order = sorted(files, key=os.path.getsize, reverse=True)
    out, size = [[] for _ in range(n)], [0] * n
    for f in order:
        i = size.index(min(size))
        out[i].append(f)
        size[i] += os.path.getsize(f)
    return [[os.path.basename(f) if f.startswith(SCRATCH + os.sep) else f for f in x] for x in out if x]


PARTS = {'tracked files': parts(plain, 8), 'archive members': parts(memb, 6)}


def run(sname, args, stdin=None):
    """Run grep -a on each part of one file set. Return the output lines and the exit codes."""
    cwd = SCRATCH if sname == 'archive members' else None
    futs = [POOL.submit(subprocess.run, ['grep', '-a'] + args + ['--'] + x, input=stdin, capture_output=True, cwd=cwd) for x in PARTS[sname]]
    out, codes = [], set()
    for f in futs:
        r = f.result()
        codes.add(r.returncode)
        out += [x for x in r.stdout.split(b'\n') if x]
    return out, ','.join(str(x) for x in sorted(codes)) if codes else 'NOT RUN (no file)'


def grep(sname, values, flags):
    """Number of matches (grep -a -o -h, patterns on stdin) and the exit codes of the parts."""
    if not values:
        return 0, 'NOT RUN (no value)'
    out, codes = run(sname, ['-o', '-h'] + flags + ['-f', '/dev/stdin'], b'\n'.join(sorted(values)) + b'\n')
    return len(out), codes


def grep_out(sname, pattern, flags):
    """Matched texts of one extended pattern (grep -a -o -h -E, pattern on stdin)."""
    return run(sname, ['-o', '-h', '-E'] + flags + ['-f', '/dev/stdin'], pattern.encode() + b'\n')


rows = []


def row(label, values, flags):
    r = [label]
    for sname, _ in SETS:
        r += list(grep(sname, values, flags))
    rows.append(r)


def row_calc(label, a, b):
    rows.append([label, a, '-', b, '-'])


# ---- D48 classes of round 1 (value lists of redact_captures.py) ----
names = set(v1.city_names) | {n.replace(b' ', b'_') for n in v1.city_names}
tzforms = {t for t in v1.tz if any(t.endswith(b'/' + n) for n in names)}
row('city names, all forms, case-insensitive (%d values)' % len(v1.city_names), names, ['-F', '-i'])
row('time zone names that hold a city name (keep, D48) (%d values)' % len(tzforms), tzforms, ['-F', '-i'])
row_calc('city names outside the time zone form [CALC: row 1 minus row 2]', rows[0][1] - rows[1][1], rows[0][3] - rows[1][3])
row('weather city IDs (%d values)' % len(v1.city_ids), v1.city_ids, ['-F', '-i'])
ipv = set(v1.ip_tokens)
for net in v1.nets:
    g = ['%x' % ((int(net.network_address) >> s) & 0xffff) for s in (112, 96, 80, 64)]
    ipv.add(':'.join(g).encode()); ipv.add(':'.join(x.zfill(4) for x in g).encode())
    ipv.add(str(net.network_address).rstrip(':').encode())
row('global IPv6 addresses and /64 prefix text forms (%d values)' % len(ipv), ipv, ['-F', '-i'])
row('Bluetooth LE local keys, metrics salt, netd stable_secret (%d values)' % len(v1.secrets), v1.secrets, ['-F', '-i'])
row('Google account identifier (%d values)' % len(v1.accounts), v1.accounts, ['-F'])

# ---- Addresses (value lists of redact2_captures.py) ----
def pairs(v):
    return [v[i:i + 2] for i in range(0, 12, 2)]


phone = {r2.norm(x) for x in v1.phone}
bt = {v for v in v2.third if 'nap-comma' in v2.seen[v] or 'nap' in v2.seen[v]} | phone
ap = set(v2.apset)
other = set(v2.third) - bt - ap
SEP = '[^0-9A-Za-z]{0,2}(0x)?'


def flex(v):
    """Extended patterns for one address, both byte orders, with 0 to 2 separator characters between the bytes."""
    p = [x.decode() for x in pairs(v)]
    return [SEP.join(p).encode(), SEP.join(p[::-1]).encode()]


for label, vals in (('phone and paired Bluetooth devices', bt), ('Wi-Fi access points (BSSID)', ap), ('other Wi-Fi devices (DHCP servers, clients)', other)):
    pats = set()
    for v in vals:
        pats |= set(flex(v))
    row('%s: all 6 bytes, both byte orders, no separator or any separator of 1 or 2 characters, also 0x forms, case-insensitive (%d addresses)' % (label, len(vals)), pats, ['-E', '-i'])
    row('%s: last 3 bytes, 6 digits, whole word (%d addresses)' % (label, len(vals)), {v[6:] for v in vals}, ['-F', '-i', '-w'])
    row('%s: last 4 bytes with colons (%d addresses)' % (label, len(vals)), {b':'.join(pairs(v)[2:]) for v in vals}, ['-F', '-i'])
row('partial address forms XX:XX:XX:XX:hh:hh (%d values)' % len(v2.partial), v2.partial, ['-F', '-i'])
kp = {b'(^|[^0-9A-Za-z:])' + k.replace(b':', b'[-: ]?') + b'($|[^0-9A-Za-z:])' for k in v2.keys}
row('pairing key fragments, forms with colon, space, dash or no separator, whole word (%d values)' % len(v2.keys), kp, ['-E', '-i'])

# ---- Position values ----
gps_pairs = {g for g in v2.gps if re.search(rb'[:,;]', g) and b'.' in g}
gps_single = {x for x in v2.gps_parts if len(x.split(b'.')[1]) >= 4}
sun = {g for g in v2.gps if g not in gps_pairs and b'.' in g and len(g.split(b'.')[1]) >= 4}


def member_row(label, pattern, values):
    """grep gives each number token. Python counts the tokens that are in the value list."""
    r = [label]
    for sname, _ in SETS:
        out, codes = grep_out(sname, pattern, [])
        r += [sum(1 for t in out if t in values), codes]
    rows.append(r)


member_row('coordinate pairs "lat:lon" of the weather lines, exact text (%d values)' % len(gps_pairs), r'-?[0-9]{1,3}\.[0-9]+ ?[:,;] ?-?[0-9]{1,3}\.[0-9]+', gps_pairs)
member_row('single coordinates of these pairs and sunrise or sunset values, 4 or more decimals, exact text (%d values)' % len(gps_single | sun),
           r'-?[0-9]{1,3}\.[0-9]{4,}', gps_single | sun)

# ---- Pattern checks with grep -a -o -E ----
PATTERNS = (
    ('pattern: loadWeather location with a number', r'loadWeather: location = -?[0-9]', []),
    ('pattern: location = <number>.<number>', r'location ?= ?-?[0-9]+\.[0-9]+', ['-i']),
    ('pattern: latitude/longitude key with a number', r'(latitude|longitude|[^A-Za-z_](lat|lng|lon))["\']? ?[=:] ?["\']?-?[0-9]{1,3}\.[0-9]+', ['-i']),
    ('pattern: Location[provider lat,lon with numbers', r'Location\[[a-z]+ -?[0-9]{1,3}\.[0-9]+,', []),
    ('pattern: NMEA sentence', r'\$(G[PNLAB]|BD)(GGA|RMC|GLL|GSV|GSA|VTG|GNS|ZDA),', []),
    ('pattern: sunrise or sunset value of GpsManage', '(日出时间值：|日落时间值：|日出时间：|日落时间：|rc值 = |rl值 = )[0-9]', []),
    ('pattern: geo: URI or URL position parameter', r'(geo:|[?&](q|ll|latlng|location|lat|lon)=)-?[0-9]{1,3}\.[0-9]+', ['-i']),
    ('pattern: Addr(nnnn,uu,llllll), also without brackets', r'[0-9A-Fa-f]{4},[0-9A-Fa-f]{2},[0-9A-Fa-f]{6}', ['-w']),
    ('pattern: key(xx:xx:xx:xx)', r'key\([0-9A-Fa-f]{2}(:[0-9A-Fa-f]{2}){3}\)', []),
    ('pattern: partial address XX:XX:XX:XX:hh:hh', r'((XX|xx|\*\*):){1,5}[0-9A-Fa-f]{2}(:[0-9A-Fa-f]{2}){0,4}', []),
)
for label, pat, flags in PATTERNS:
    r = [label]
    for sname, _ in SETS:
        out, codes = grep_out(sname, pat, flags)
        r += [len(out), codes]
    rows.append(r)

# Address tokens: grep gives each token, Python compares it with the unit list and the exempt list.
def classify(label, pat, strip):
    r = [label]
    keep = [label.replace('not of the unit and not exempt', 'of the unit or exempt (keep, D21)')]
    for sname, _ in SETS:
        out, codes = grep_out(sname, pat, [])
        bad = good = 0
        for t in out:
            v = r2.norm(strip(t))
            if v in v2.ownset or r2.exempt(v):
                good += 1
            else:
                bad += 1
        r += [bad, codes]
        keep += [good, '-']
    rows.append(r)
    rows.append(keep)


M6E = r'[0-9A-Fa-f]{2}(:[0-9A-Fa-f]{2}){5}'
classify('pattern: address after "SA:" or "DA:", not of the unit and not exempt', r'[SD]A:' + M6E, lambda t: t[3:])
classify('pattern: address after a space, "=", "[", "(" or at line start, not of the unit and not exempt', r'(^|[ =\[(\'"])' + M6E + r'($|[^:0-9A-Fa-f])',
         lambda t: re.search(rb'[0-9A-Fa-f]{2}(?::[0-9A-Fa-f]{2}){5}', t).group(0))
classify('pattern: address with dashes, whole word, not of the unit and not exempt', r'(^|[^0-9A-Za-z-])[0-9A-Fa-f]{2}(-[0-9A-Fa-f]{2}){5}($|[^0-9A-Za-z-])',
         lambda t: re.search(rb'[0-9A-Fa-f]{2}(?:-[0-9A-Fa-f]{2}){5}', t).group(0))
classify('pattern: form nnnn:uu:llllll, not of the unit and not exempt', r'(^|[^0-9A-Za-z:])[0-9A-Fa-f]{4}:[0-9A-Fa-f]{2}:[0-9A-Fa-f]{6}($|[^0-9A-Za-z:])',
         lambda t: re.search(rb'[0-9A-Fa-f]{4}:[0-9A-Fa-f]{2}:[0-9A-Fa-f]{6}', t).group(0))
classify('pattern: plain 12 digits after an address key, not of the unit and not exempt',
         r'(get_name_by_addr:|!=|ADDR=|ADDR  \||mac_address:|addr\(|_mac = \'|BTmac\]: \[)[0-9A-Fa-f]{12}($|[^0-9A-Za-z])',
         lambda t: re.search(rb'[0-9A-Fa-f]{12}', t).group(0))

# Coordinate pairs with 4 or more decimals: whole lines from grep, then the classes that are not positions go out.
r_all = ['pattern: number pair with 4 or more decimals, all lines']
r_code = ['pattern: number pair with 4 or more decimals, lines in decompiled code (.java) and image files (constants and random bytes, not position data)']
r_pos = ['pattern: number pair with 4 or more decimals, other lines that are not in a known class without position data']
for sname, _ in SETS:
    lines, codes = run(sname, ['-H', '-E', '-f', '/dev/stdin'], rb'-?[0-9]{1,3}\.[0-9]{4,} ?[,:;/] ?-?[0-9]{1,3}\.[0-9]{4,}' + b'\n')
    code = [x for x in lines if x.split(b':', 1)[0].endswith((b'.java', b'.png', b'.raw'))]
    rest = [x.split(b':', 1)[-1] for x in lines if x not in set(code)]
    r_all += [len(lines), codes]
    r_code += [len(code), '-']
    r_pos += [sum(1 for x in rest if r2.GPS_PAIR.search(x) and not r2.GPS_PAIR_NOT.search(x)), '-']
rows.append(r_all)
rows.append(r_code)
rows.append(r_pos)

# ---- Host identity ----
user = os.environ.get('USER', '')
host = subprocess.run(['scutil', '--get', 'ComputerName'], capture_output=True, text=True).stdout.strip()
full = subprocess.run(['id', '-F'], capture_output=True, text=True).stdout.strip()
terms = {user.encode()} if user else set()
for t in re.split(r"[\s'’-]+", host + ' ' + full):
    if len(t) >= 4 and t.lower() not in ('macbook', 'pro', 'local', 'air', 'mac'):
        terms.add(t.encode())
row('host account name from $USER, whole word, case-insensitive (%d value)' % (1 if user else 0), {user.encode()} if user else set(), ['-F', '-i', '-w'])
row('host terms: account, computer name parts, owner name parts, whole word (%d values)' % len(terms), terms, ['-F', '-i', '-w'])
row('host home folder path /Users/<account>', {b'/Users/' + user.encode()} if user else set(), ['-F'])

# ---- Email and SSID classes (Python, bytes, all files and members) ----
EMAIL_RE = re.compile(rb'[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(?:\.[A-Za-z0-9-]+)*\.[A-Za-z]{2,}')
ANDROID_NAME = re.compile(rb'@\d+\.\d+|^(?:apex|javalib|overlay|base|split\w*|system|vendor|product)@|\.(?:apk|jar|so|odex|vdex|art|oat|xml|rc|png|img|bin|conf|frro)$|-(?:service|impl)\b', re.I)
JAVA_OBJ = re.compile(rb'@(?:[a-z_]\w*\.)+[A-Z]\w*$')
PUBLIC_DOM = re.compile(rb'@(?:[\w.-]+\.)?(?:kernel\.org|redhat\.com|choiceway\.com|szchoiceway\.com|android\.com|google\.com|codeaurora\.org|quicinc\.com|qualcomm\.com|linaro\.org|linux\.intel\.com|intel\.com|example\.(?:com|org))$', re.I)
SSID_RE = re.compile(rb'(?i)(?<![A-Za-z])(?:SSID|wifiSsid|mSsid)\s*["\']?\s*[:=]\s*("[^"\n]*"|[^\s,;)\]]+)')
BSSID_RE = re.compile(rb'(?i)\bBSSID\s*["\']?\s*[:=]\s*["\']?([0-9A-Fa-f]{2}(?::[0-9A-Fa-f]{2}){5})')
NULL_SSID = (b'', b'null', b'<unknown', b'<unknown ssid>', b'<none>', b'none', b'(null)', b'%s', b'0x0', b'0')
KEYS = ['email form: random bytes in a binary file (not text)', 'email form: Java class name after @ (not an address)',
        'email form: Android HAL, apex, javalib or file name (filtered)', 'email form: public kernel list, maintainer or vendor address (keep class of the scan)',
        'email form: other (person address candidate)', 'SSID key with a value that is not a placeholder',
        'BSSID key with the zero, broadcast or Android default address', 'BSSID key with a real address']
cnt = {}
for sname, files in SETS:
    c = collections.Counter()
    for f in files:
        data = open(f, 'rb').read()
        binary = f.endswith(('.png', '.raw')) or r2.is_binary(data)
        for m in EMAIL_RE.finditer(data):
            e = m.group(0)
            if binary:
                c[KEYS[0]] += 1
            elif JAVA_OBJ.search(e):
                c[KEYS[1]] += 1
            elif ANDROID_NAME.search(e):
                c[KEYS[2]] += 1
            elif PUBLIC_DOM.search(e):
                c[KEYS[3]] += 1
            else:
                c[KEYS[4]] += 1
        if binary:
            continue
        for m in SSID_RE.finditer(data):
            val = m.group(1).strip(b'"\'')
            if b'REDACTED' in val or val.lower() in NULL_SSID:
                continue
            c[KEYS[5]] += 1
        for m in BSSID_RE.finditer(data):
            c[KEYS[6] if r2.exempt(r2.norm(m.group(1))) else KEYS[7]] += 1
    cnt[sname] = c

print('check\tcount in the tracked files\tgrep exit codes (0 = match, 1 = no match)\tcount in the members of the tracked archives\tgrep exit codes')
print('files searched\t%d\t-\t%d\t-' % (len(plain), len(memb)))
print('tracked archives read\t%d\t-\tFAILED reads %d\t-' % (n_arch, failed))
print('value lists: files read %d, archive members read %d, members of the unredacted archives read %d\t-\t-\t-\t-' % (
    st2['files read'], st2['archive members read'], st2['extra archive members read']))
print('addresses of the unit that stay (D21, D48): %d; exempt values: %d; third-party addresses in the value list: %d\t-\t-\t-\t-' % (
    len(v2.ownset), len({v for v in v2.seen if r2.exempt(v)}), len(v2.third)))
for r in rows:
    print('\t'.join(str(x) for x in r))
for k in KEYS:
    print('%s\t%d\t-\t%d\t-' % (k, cnt['tracked files'][k], cnt['archive members'][k]))
