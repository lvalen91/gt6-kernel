#!/usr/bin/env python3
# Final leak check for the capture files that become tracked (decision D48).
# It builds the value list at run time with redact_captures.py and gives the values to grep -a on stdin.
# It prints counts only. It holds no value.
# Usage: python3 -I leak_grep.py <captures root> <NUL file list> <archive of unredacted originals>
import os, re, sys, subprocess, collections, importlib.util, ipaddress

ROOT, LIST, ARCH = sys.argv[1:4]
here = os.path.dirname(os.path.abspath(__file__))
sys.argv = ['redact_captures.py', 'leak', ROOT, LIST, os.devnull, ARCH]
spec = importlib.util.spec_from_file_location('rc', os.path.join(here, 'redact_captures.py'))
rc = importlib.util.module_from_spec(spec); spec.loader.exec_module(rc)
v, stats = rc.build(ROOT)
files = [os.path.join(rc.PROJ, f) for f in open(LIST, 'rb').read().decode().split('\0') if f]
files = [f for f in files if os.path.isfile(f) and not os.path.islink(f)]


def grep_count(values, flags):
    """Number of matches of the fixed strings in all files (grep -a -o -F, values on stdin)."""
    if not values:
        return 0, 'NOT RUN (no value)'
    n = 0
    codes = set()
    for i in range(0, len(files), 200):
        r = subprocess.run(['grep', '-a', '-o', '-h', '-F'] + flags + ['-f', '/dev/stdin', '--'] + files[i:i + 200],
                           input=b'\n'.join(sorted(values)) + b'\n', capture_output=True)
        codes.add(r.returncode)
        n += r.stdout.count(b'\n')
    return n, ','.join(str(x) for x in sorted(codes))


def forms_mac(nap):
    hx = nap.replace(b':', b'')
    prs = [hx[i:i + 2] for i in range(0, 12, 2)]
    return {nap, hx, b':'.join(prs), b'-'.join(prs), b':'.join(prs[::-1]), b'-'.join(prs[::-1]), b''.join(prs[::-1]),
            hx[0:4] + b'.' + hx[4:8] + b'.' + hx[8:12], b' '.join(prs)}


rows = []
names = set(v.city_names) | {n.replace(b' ', b'_') for n in v.city_names}
tzforms = {t for t in v.tz if any(t.endswith(b'/' + n) for n in names)}
n_all, e1 = grep_count(names, ['-i'])
n_tz, e2 = grep_count(tzforms, ['-i'])
rows.append(('city names, all forms, case-insensitive (%d values)' % len(v.city_names), n_all, e1))
rows.append(('time zone names that hold a city name (keep, D48) (%d values)' % len(tzforms), n_tz, e2))
rows.append(('city names outside the time zone form [CALC]', n_all - n_tz, '-'))
rows.append(('weather city IDs (%d values)' % len(v.city_ids),) + grep_count(v.city_ids, ['-i']))
ipv = set(v.ip_tokens)
for net in v.nets:
    g = ['%x' % ((int(net.network_address) >> s) & 0xffff) for s in (112, 96, 80, 64)]
    ipv.add(':'.join(g).encode()); ipv.add(':'.join(x.zfill(4) for x in g).encode())
    ipv.add(str(net.network_address).rstrip(':').encode())
rows.append(('global IPv6 addresses and /64 prefix text forms (%d values)' % len(ipv),) + grep_count(ipv, ['-i']))
macs = set()
for nap in v.phone:
    macs |= forms_mac(nap)
rows.append(('phone Bluetooth address, 9 forms (%d addresses)' % len(v.phone),) + grep_count(macs, ['-i']))
rows.append(('Bluetooth LE local keys, metrics salt, netd stable_secret (%d values)' % len(v.secrets),) + grep_count(v.secrets, ['-i']))
rows.append(('Google account identifier (%d values)' % len(v.accounts),) + grep_count(v.accounts, []))

# Host identity terms, built at run time.
user = os.environ.get('USER', '')
host = subprocess.run(['scutil', '--get', 'ComputerName'], capture_output=True, text=True).stdout.strip()
full = subprocess.run(['id', '-F'], capture_output=True, text=True).stdout.strip()
terms = {user.encode()} if user else set()
for t in re.split(r"[\s'’-]+", host + ' ' + full):
    if len(t) >= 4 and t.lower() not in ('macbook', 'pro', 'local', 'air', 'mac'):
        terms.add(t.encode())
rows.append(('host account name from $USER, whole word, case-insensitive (1 value)',) + grep_count({user.encode()} if user else set(), ['-i', '-w']))
rows.append(('host terms: account, computer name parts, owner name parts, whole word (%d values)' % len(terms),) + grep_count(terms, ['-i', '-w']))

# Pattern checks in Python (bytes, all files).
EMAIL_RE = re.compile(rb'[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(?:\.[A-Za-z0-9-]+)*\.[A-Za-z]{2,}')
ANDROID_NAME = re.compile(rb'@\d+\.\d+|^(?:apex|javalib|overlay|base|split\w*|system|vendor|product)@|\.(?:apk|jar|so|odex|vdex|art|oat|xml|rc|png|img|bin|conf|frro)$|-(?:service|impl)\b', re.I)
JAVA_OBJ = re.compile(rb'@(?:[a-z_]\w*\.)+[A-Z]\w*$')
PUBLIC_DOM = re.compile(rb'@(?:[\w.-]+\.)?(?:kernel\.org|redhat\.com|choiceway\.com|szchoiceway\.com|android\.com|google\.com|codeaurora\.org|quicinc\.com|qualcomm\.com|linaro\.org|linux\.intel\.com|intel\.com|example\.(?:com|org))$', re.I)
NMEA_RE = re.compile(rb'\$G[PNLAB](?:GGA|RMC|GLL|GSV|GSA|VTG|GNS|ZDA),[^\s]*')
LOCOBJ_RE = re.compile(rb'Location\[\w+\s+(-?\d{1,3}\.\d{3,}),\s*(-?\d{1,3}\.\d{3,})')
LATLON_KW_RE = re.compile(rb'(?i)(latitude|longitude|(?<![a-z])lat|(?<![a-z])lng|(?<![a-z])lon)(?![a-z])[^0-9\-\n]{0,14}(-?\d{1,3}\.\d{3,})')
COORD_PAIR_RE = re.compile(rb'(?<![\d.])(-?\d{1,2}\.\d{4,})\s*,\s*(-?\d{1,3}\.\d{4,})(?![\d.])')
SSID_RE = re.compile(rb'(?i)(?<![A-Za-z])(?:SSID|wifiSsid|mSsid)\s*["\']?\s*[:=]\s*("[^"\n]*"|[^\s,;)\]]+)')
BSSID_RE = re.compile(rb'(?i)\bBSSID\s*["\']?\s*[:=]\s*["\']?([0-9A-Fa-f]{2}(?::[0-9A-Fa-f]{2}){5})')
NULL_SSID = (b'', b'null', b'<unknown', b'<unknown ssid>', b'<none>', b'none', b'(null)', b'%s', b'0x0', b'0')
c = collections.Counter()
dom = collections.Counter()
for f in files:
    data = open(f, 'rb').read()
    code = f.endswith(('.java', '.dts', '.dis', '.c', '.sh', '.py'))
    for m in EMAIL_RE.finditer(data):
        e = m.group(0)
        if f.endswith(('.png', '.raw')):
            c['email form: random bytes in an image file (not text)'] += 1
        elif JAVA_OBJ.search(e):
            c['email form: Java class name after @ (not an address)'] += 1
        elif ANDROID_NAME.search(e):
            c['email form: Android HAL, apex, javalib or file name (filtered)'] += 1
        elif PUBLIC_DOM.search(e):
            c['email form: public kernel list, maintainer or vendor address (keep class of the scan)'] += 1
        else:
            c['email form: other (person address candidate)'] += 1
            c['email form: other (person address candidate), in decompiled code or scripts'] += code
    c['GPS NMEA sentences'] += len(NMEA_RE.findall(data))
    c['GPS Location[] objects with numbers'] += len(LOCOBJ_RE.findall(data))
    n = len(LATLON_KW_RE.findall(data)); c['GPS lat/lon keyword with a number'] += n; c['GPS lat/lon keyword with a number, in decompiled code'] += n if code else 0
    n = len(COORD_PAIR_RE.findall(data)); c['GPS coordinate pairs'] += n; c['GPS coordinate pairs, in decompiled code'] += n if code else 0
    for m in SSID_RE.finditer(data):
        val = m.group(1).strip(b'"\'')
        if b'REDACTED' in val or val.lower() in NULL_SSID:
            continue
        c['SSID key with a value that is not a placeholder'] += 1
        c['SSID key with a value that is not a placeholder, in decompiled code'] += code
    for m in BSSID_RE.finditer(data):
        if m.group(1).lower() in (b'00:00:00:00:00:00', b'02:00:00:00:00:00', b'ff:ff:ff:ff:ff:ff'):
            c['BSSID zero or broadcast placeholder'] += 1
        else:
            c['BSSID with a real address'] += 1
keys = ['email form: random bytes in an image file (not text)', 'email form: Java class name after @ (not an address)',
        'email form: Android HAL, apex, javalib or file name (filtered)', 'email form: public kernel list, maintainer or vendor address (keep class of the scan)',
        'email form: other (person address candidate)', 'email form: other (person address candidate), in decompiled code or scripts', 'GPS NMEA sentences', 'GPS Location[] objects with numbers',
        'GPS lat/lon keyword with a number', 'GPS lat/lon keyword with a number, in decompiled code', 'GPS coordinate pairs', 'GPS coordinate pairs, in decompiled code',
        'SSID key with a value that is not a placeholder', 'SSID key with a value that is not a placeholder, in decompiled code',
        'BSSID zero or broadcast placeholder', 'BSSID with a real address']
print('check\tcount\tgrep exit codes of the batches of 200 files (0 = match, 1 = no match)')
print('files searched\t%d\t-' % len(files))
print('value list: files read %d, archive members read %d, members of the unredacted archive read %d\t-\t-' % (
    stats['files read'], stats['archive members read'], stats['extra archive members read']))
for r in rows:
    print('%s\t%d\t%s' % r)
for k in keys:
    print('%s\t%d\t-' % (k, c[k]))
