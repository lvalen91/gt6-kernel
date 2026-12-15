#!/usr/bin/env python3
# PII scanner for source/captures. It writes only sha256 values and masked values (2 characters + ***).
# It builds the host identity, city and time zone patterns at run time from the host and the captures.
# Usage: python3 -I scan_pii.py <captures root> <out.jsonl> <comma list of sha256[:8] of the unit MACs>
import os, re, sys, json, hashlib, ipaddress, tarfile, io, subprocess

ROOT = sys.argv[1]
OUT = sys.argv[2]          # jsonl with masked findings
OWN_MACS = set(sys.argv[3].split(','))   # sha256[:8] of lowercase own MACs

def h(v): return hashlib.sha256(v.encode('utf-8', 'replace')).hexdigest()
def mask(v): return (v[:2] + '***') if len(v) > 2 else '***'

# Host identity patterns, built at run time, never printed.
user = os.environ.get('USER', '')
host = subprocess.run(['scutil', '--get', 'ComputerName'], capture_output=True, text=True).stdout.strip()
fullname = subprocess.run(['id', '-F'], capture_output=True, text=True).stdout.strip()
host_terms = set()
if user: host_terms.add(user)
for t in re.split(r"[\s'’-]+", host + ' ' + fullname):
    t = re.sub(r"s$", "", t) if t.endswith("s") and len(t) > 4 and t[:-1] in fullname else t
    if len(t) >= 4 and t.lower() not in ('macbook', 'pro', 'local', 'air', 'mac'):
        host_terms.add(t)
_w = open(os.path.join(ROOT, 'aucar_runtime/field_20261210_settings_state/settings_state/com.choiceway.weather/shared_prefs/config.xml')).read()
_city = re.search(r'Weather_CityName">([^<]+)<', _w).group(1); _cid = re.search(r'Weather_CityId">([^<]+)<', _w).group(1)
CITY_RE = re.compile(re.escape(_city) + '|' + re.escape(_cid))
_tz = re.search(r'persist.sys.timezone\]: \[([^\]]+)\]', open(os.path.join(ROOT, 'aucar_runtime/getprop.txt')).read()).group(1)
import datetime, zoneinfo
_abbr = {datetime.datetime(2026, m, 1, tzinfo=zoneinfo.ZoneInfo(_tz)).tzname() for m in (1, 7)}
TZ_RE = re.compile('|'.join([re.escape(_tz), re.escape(_tz.split('/')[-1])] + [r'\b' + re.escape(a) + r'\b' for a in sorted(_abbr)]))
HOST_RE = re.compile(r'(?i)(?<![A-Za-z])(' + '|'.join(re.escape(t) for t in sorted(host_terms)) + r')(?![a-z])') if host_terms else None

MAC_RE = re.compile(r'(?<![0-9A-Fa-f:])([0-9A-Fa-f]{2}(?::[0-9A-Fa-f]{2}){5})(?![0-9A-Fa-f:])')
MACDASH_RE = re.compile(r'(?<![0-9A-Fa-f-])([0-9A-Fa-f]{2}(?:-[0-9A-Fa-f]{2}){5})(?![0-9A-Fa-f-])')
EMAIL_RE = re.compile(r'[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(?:\.[A-Za-z0-9-]+)*\.[A-Za-z]{2,}')
IP4_RE = re.compile(r'(?<![\d.])(\d{1,3}(?:\.\d{1,3}){3})(?![\d.])')
IP6_RE = re.compile(r'(?<![0-9A-Fa-f:.])((?:[0-9A-Fa-f]{1,4}:){1,7}:?(?:[0-9A-Fa-f]{1,4})?(?::[0-9A-Fa-f]{1,4})*)(?![0-9A-Fa-f:])')
NMEA_RE = re.compile(r'\$G[PNLAB](?:GGA|RMC|GLL|GSV|GSA|VTG|GNS|ZDA),[^\s]*')
LOCOBJ_RE = re.compile(r'Location\[\w+\s+(-?\d{1,3}\.\d{3,}),\s*(-?\d{1,3}\.\d{3,})')
LATLON_KW_RE = re.compile(r'(?i)(latitude|longitude|(?<![a-z])lat|(?<![a-z])lng|(?<![a-z])lon)(?![a-z])[^0-9\-\n]{0,14}(-?\d{1,3}\.\d{3,})')
COORD_PAIR_RE = re.compile(r'(?<![\d.])(-?\d{1,2}\.\d{4,})\s*,\s*(-?\d{1,3}\.\d{4,})(?![\d.])')
SSID_RE = re.compile(r'(?i)(?<![A-Za-z])(?:SSID|ssid|wifiSsid|mSsid|WifiSsid)\s*["\']?\s*[:=]\s*("[^"]*"|\S+)')
BSSID_RE = re.compile(r'(?i)\bBSSID\s*["\']?\s*[:=]\s*["\']?([0-9A-Fa-f:]{17})')
PSK_RE = re.compile(r'(?i)\b(psk|password|passwd|passphrase|preSharedKey|wepKey\d?|sae_password|pwd)\b\s*["\']?\s*[:=]\s*("[^"]*"|\S+)')
TOKEN_RE = re.compile(r'(?i)(Bearer\s+[A-Za-z0-9._~+/=-]{16,}|Authorization\s*:\s*\S+|Cookie\s*:\s*\S+|Set-Cookie\s*:\s*\S+|AIza[0-9A-Za-z_-]{35}|ya29\.[0-9A-Za-z_-]+|-----BEGIN [A-Z ]*PRIVATE KEY-----|(?:api[_-]?key|access[_-]?token|auth[_-]?token|refresh[_-]?token|client[_-]?secret|secret[_-]?key)\s*["\']?\s*[:=]\s*["\']?[A-Za-z0-9._~+/=-]{8,})')
VIN_RE = re.compile(r'(?<![A-Za-z0-9])([A-HJ-NPR-Z0-9]{17})(?![A-Za-z0-9])')
VINKW_RE = re.compile(r'(?i)(?<![A-Za-z])vin(?:code|_?no|number)?(?![A-Za-z])\s*["\']?\s*[:=]\s*["\']?([A-Za-z0-9]{6,})')
PHONE_RE = re.compile(r'(?<![\w+])(\+\d{1,3}[\s-]?\(?\d{2,4}\)?[\s-]?\d{3,4}[\s-]?\d{3,4})(?![\w])')
PHONEKW_RE = re.compile(r'(?i)\b(line1Number|msisdn|mPhoneNumber|phoneNumber|phone_number|tel)\s*[:=]\s*["\']?(\+?\d[\d\s-]{5,})')
ACCT_RE = re.compile(r'(?i)(Account\s*\{\s*name=|accountName\s*[:=]|account_name\s*[:=]|ownerName\s*[:=]|owner_name\s*[:=]|user_?name\s*[:=]|displayName\s*[:=]|display_name\s*[:=]|contact_?name\s*[:=])\s*["\']?([^,"\'}\s][^,"\'}]*)')
KEYMAT_RE = re.compile(r'(?i)\b(\w*(?:KEY|IRK|LTK|CSRK|SALT\w*|SECRET|LinkKey|stable_secret)\w*)\]?\s*[=:]\s*\[?([0-9A-Fa-f:]{16,})')
NAPMAC_RE = re.compile(r'(?<![0-9A-Fa-f:])([0-9A-Fa-f]{4}:[0-9A-Fa-f]{2}:[0-9A-Fa-f]{6})(?![0-9A-Fa-f:])')
MAC12_RE = re.compile(r'(?i)\b(?:mac|bdaddr|bd_addr|lastaddr|addr\d*)\w*\s*[=:]\s*([0-9A-Fa-f]{12})\b')
BTCTX_RE = re.compile(r'(?i)bt_config|bonded|paired|pairlist|remote.?name|RemoteDevice|onDeviceFound|ACTION_FOUND|BluetoothDevice|btif_dm|bta_dm|HeadsetService|HeadsetClient|A2dpSink|AvrcpController|pbap|PhonePolicy|name\d+=|Bluetooth.*name|blink')
BTNAME_RE = re.compile(r'(?i)(remote(?:\s|_)?(?:device\s)?name|device_?name|deviceName|mName|bluetooth_name|localname|Name\d*)\s*[:=]\s*["\']?([^,"\'\]\)}]{2,40})')

VIN_W = [8,7,6,5,4,3,2,10,0,9,8,7,6,5,4,3,2]
VIN_T = {**{str(i): i for i in range(10)}, **dict(zip('ABCDEFGH', range(1,9))), **dict(zip('JKLMN', range(1,6))), 'P':7, 'R':9, **dict(zip('STUVWXYZ', range(2,10)))}
def vin_ok(v):
    s = sum(VIN_T[c]*w for c, w in zip(v, VIN_W)) % 11
    return v[8] == ('X' if s == 10 else str(s))

fh = open(OUT, 'w')
def emit(path, loc, cat, val, ctx=''):
    fh.write(json.dumps({'f': path, 'l': loc, 'c': cat, 'm': mask(val), 'h': h(val), 'x': ctx}) + '\n')

def is_public4(s):
    try:
        a = ipaddress.ip_address(s)
    except ValueError:
        return None
    if any(int(o) > 255 for o in s.split('.')): return None
    if a.is_private or a.is_loopback or a.is_link_local or a.is_multicast or a.is_unspecified or a.is_reserved:
        return False
    if str(a).startswith('0.') or a in ipaddress.ip_network('100.64.0.0/10') or a in ipaddress.ip_network('198.18.0.0/15'):
        return False
    return True

def scan_line(path, loc, line):
    for m in MAC_RE.finditer(line):
        v = m.group(1).lower(); hv = h(v)[:8]
        if v in ('00:00:00:00:00:00', 'ff:ff:ff:ff:ff:ff', '02:00:00:00:00:00'): continue
        cat = 'MAC_OWN' if hv in OWN_MACS else 'MAC'
        pre = line[max(0, m.start()-40):m.start()]
        emit(path, loc, cat, v, re.sub(r'[0-9A-Fa-f]{2}(:[0-9A-Fa-f]{2}){2,}', '#', pre)[-40:])
    for m in MACDASH_RE.finditer(line):
        emit(path, loc, 'MAC_DASH', m.group(1).lower(), '')
    for m in EMAIL_RE.finditer(line):
        emit(path, loc, 'EMAIL', m.group(0), m.group(0).split('@')[-1] if True else '')
    for m in IP4_RE.finditer(line):
        p = is_public4(m.group(1))
        if p: emit(path, loc, 'IPV4_PUBLIC', m.group(1), line[max(0, m.start()-25):m.start()].strip()[-25:])
    if line.count(':') >= 2:
        for m in IP6_RE.finditer(line):
            s = m.group(1)
            if MAC_RE.fullmatch(s): continue
            try:
                a = ipaddress.IPv6Address(s.split('%')[0])
            except ValueError:
                continue
            if ('::' not in s and s.count(':') != 7): continue
            if a in ipaddress.ip_network('2000::/3') and len([g for g in s.split(':') if g]) >= 3:
                emit(path, loc, 'IPV6_GLOBAL', s, line[max(0, m.start()-25):m.start()].strip()[-25:])
    for m in NMEA_RE.finditer(line):
        emit(path, loc, 'GPS_NMEA', m.group(0), m.group(0)[:6])
    for m in LOCOBJ_RE.finditer(line):
        emit(path, loc, 'GPS_LOCATION', m.group(1) + ',' + m.group(2), 'Location[')
    for m in LATLON_KW_RE.finditer(line):
        emit(path, loc, 'GPS_LATLON_KW', m.group(2), m.group(1))
    for m in COORD_PAIR_RE.finditer(line):
        emit(path, loc, 'GPS_COORD_PAIR', m.group(1) + ',' + m.group(2), line[max(0, m.start()-25):m.start()].strip()[-25:])
    for m in SSID_RE.finditer(line):
        v = m.group(1).strip('"')
        if v in ('', 'null', '<unknown', '<unknown ssid>', '<none>', 'None', '(null)'): continue
        emit(path, loc, 'WIFI_SSID', v, line[max(0, m.start()-25):m.start()+12])
    for m in BSSID_RE.finditer(line):
        v = m.group(1).lower()
        if v in ('00:00:00:00:00:00', '02:00:00:00:00:00', 'ff:ff:ff:ff:ff:ff'): continue
        emit(path, loc, 'WIFI_BSSID', v, '')
    for m in PSK_RE.finditer(line):
        emit(path, loc, 'PASSWORD_PSK', m.group(2), m.group(1))
    for m in TOKEN_RE.finditer(line):
        emit(path, loc, 'TOKEN_SECRET', m.group(0), re.sub(r'[:=\s].*', '', m.group(0))[:20])
    for m in VIN_RE.finditer(line):
        v = m.group(1)
        if re.search(r'[A-Z]', v) and re.search(r'\d', v) and not re.fullmatch(r'[0-9A-F]{17}', v):
            emit(path, loc, 'VIN_CHECKDIGIT_OK' if vin_ok(v) else 'VIN_FORMAT', v, '')
    for m in VINKW_RE.finditer(line):
        emit(path, loc, 'VIN_KEYWORD', m.group(1), 'vin')
    for m in PHONE_RE.finditer(line):
        emit(path, loc, 'PHONE', m.group(1), line[max(0, m.start()-25):m.start()].strip()[-25:])
    for m in PHONEKW_RE.finditer(line):
        emit(path, loc, 'PHONE_KW', m.group(2), m.group(1))
    for m in ACCT_RE.finditer(line):
        emit(path, loc, 'ACCOUNT_NAME', m.group(2).strip(), m.group(1))
    for m in BTNAME_RE.finditer(line):
        if BTCTX_RE.search(line):
            emit(path, loc, 'BT_DEVICE_NAME', m.group(2).strip(), m.group(1))
    for m in KEYMAT_RE.finditer(line):
        emit(path, loc, 'KEY_MATERIAL', m.group(2), m.group(1)[:24])
    for m in NAPMAC_RE.finditer(line):
        emit(path, loc, 'MAC_NAPFORMAT', m.group(1).lower(), line[max(0, m.start()-12):m.start()])
    for m in MAC12_RE.finditer(line):
        emit(path, loc, 'MAC_NOSEP', m.group(1).lower(), '')
    for m in CITY_RE.finditer(line):
        emit(path, loc, 'LOCATION_CITY', m.group(0), '')
    for m in TZ_RE.finditer(line):
        emit(path, loc, 'LOCATION_TIMEZONE', m.group(0), '')
    if HOST_RE:
        for m in HOST_RE.finditer(line):
            emit(path, loc, 'HOST_IDENTITY', m.group(1), '')

def scan_text_bytes(path, data, binary):
    if binary:
        for m in re.finditer(rb'[\x20-\x7e\t]{6,}', data):
            scan_line(path, 'binary@0x%x' % m.start(), m.group(0).decode('ascii'))
    else:
        for i, line in enumerate(data.decode('utf-8', 'replace').splitlines(), 1):
            scan_line(path, str(i), line)

def is_binary(data):
    if not data: return False
    sample = data[:65536]
    if b'\x00' in sample: return True
    nontext = sum(1 for b in sample if b < 9 or (13 < b < 32 and b != 27) or b == 127)
    return nontext > len(sample) * 0.05

SKIP_EXT = ('.img',)   # gitignored large partition images: listed, not scanned
manifest = open(OUT + '.files', 'w')
for dp, dn, fn in os.walk(ROOT):
    for f in sorted(fn):
        p = os.path.join(dp, f); rel = os.path.relpath(p, ROOT)
        import stat
        if not stat.S_ISREG(os.lstat(p).st_mode):
            manifest.write('SKIP_NONREGULAR\t' + rel + '\n'); continue
        if f.endswith(SKIP_EXT):
            manifest.write('SKIP_IMG\t' + rel + '\n'); continue
        try:
            data = open(p, 'rb').read()
        except Exception as e:
            manifest.write('FAILED_READ\t' + rel + '\t' + type(e).__name__ + '\n'); continue
        if f.endswith(('.tgz', '.tar', '.tar.gz')):
            try:
                with tarfile.open(fileobj=io.BytesIO(data)) as tf:
                    for mbr in tf.getmembers():
                        if not mbr.isfile(): continue
                        d = tf.extractfile(mbr).read()
                        b = is_binary(d)
                        manifest.write(('TAR_BIN\t' if b else 'TAR_TXT\t') + rel + '::' + mbr.name + '\n')
                        scan_text_bytes(rel + '::' + mbr.name, d, b)
            except Exception as e:
                manifest.write('FAILED_TAR\t' + rel + '\t' + type(e).__name__ + '\n')
            continue
        b = is_binary(data)
        manifest.write(('BIN\t' if b else 'TXT\t') + rel + '\n')
        scan_text_bytes(rel, data, b)
fh.close(); manifest.close()
