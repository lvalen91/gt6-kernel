#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-2.0-only
# V13 classification: gives each hit of v13_search.py (removed owner values) and each candidate
# of v13_generic.py (pattern classes) a verdict KEEP or LEAK with its rule (AGENTS.md section 4,
# DECISIONS.md D21, D48, D57, D64 and the rows D64 scope, D64 public name, D64 owner answers).
# Output rows are grouped by file, category, verdict and rule. A value shape is a coarse class
# only (no character of a protected value, no length of a name).
# Usage: python3 -I v13_classify.py <project root> <NUL list of publishable files>
#        <value_hits.tsv> <generic_cand.tsv> <out V13_verify.tsv> <out summary.tsv>
import os
import re
import sys
import csv
import ipaddress
import subprocess
import collections

PROJ, LIST, VHITS, GCAND, OUT, SUM = sys.argv[1:7]
csv.field_size_limit(1 << 30)
PUB = set(f for f in open(LIST, 'rb').read().decode().split('\0') if f)
WORDS = set()
if os.path.exists('/usr/share/dict/words'):
    WORDS = {w.strip().lower().encode() for w in open('/usr/share/dict/words', encoding='latin-1')}
GENERIC_MODEL = {b'iphone', b'ipad', b'android', b'galaxy', b'pixel'}
PUBLIC_SW = re.compile(r'\.java$|/jadx|/sources/|kconfig|config\.gz|vintf|kallsyms|\.dts$|devicetree|proc_device-tree|fdt|debugfs_lsR|settings_global|\.xml$|mixer_paths|dmesg|\.sh$|\.py$|09_hci_tools|23_bt_hal_power|08_recovery_a_dt|18_sde_debugfs|results\.tsv')
PH = re.compile(rb'<(?:SSID|NAME|BSSID|PUBLIC-IP|IMEI15|MAC|GPS|IP|SECRET|ACCOUNT)-REDACTED>|<USER>|<CELL>|<RDS-TEXT>')
cache = {}


def data_of(p):
    if p not in cache:
        cache.clear()
        cache[p] = open(p, 'rb').read()
    return cache[p]


def line_at(d, s):
    a = d.rfind(b'\n', 0, s) + 1
    b = d.find(b'\n', s)
    return a, (len(d) if b < 0 else b)


def ignore_rules():
    files = []
    for dp, dn, fn in os.walk(os.path.join(PROJ, 'source', 'captures')):
        for f in fn:
            files.append(os.path.relpath(os.path.join(dp, f), PROJ))
    r = subprocess.run(['git', '-C', PROJ, 'check-ignore', '-v', '-z', '--stdin'],
                       input='\0'.join(files).encode() + b'\0', capture_output=True)
    out = {}
    parts = r.stdout.split(b'\0')
    for i in range(0, len(parts) - 3, 4):
        src, ln, pat, path = parts[i:i + 4]
        out[path.decode()] = '.gitignore:%s "%s"' % (ln.decode(), pat.decode())
    return out


IGN = ignore_rules()


def scope_rule(f):
    if f in PUB:
        return None
    return 'not published: git-ignored (%s)' % IGN.get(f, 'not in the publishable list')


groups = collections.OrderedDict()
counts = collections.Counter()


def emit(f, ln, cat, shape, verdict, rule, cmd):
    key = (f, cat, shape, verdict, rule, cmd)
    if key not in groups:
        groups[key] = [str(ln), 0]
    groups[key][1] += 1
    counts[(cat, verdict, 'published' if f in PUB else 'git-ignored')] += 1


# ---------- A. removed owner values (V03) ----------
SHAPE_V = {'LOCATION': 'TEXT or NUMBER (removed location value)', 'CELL': 'DIGITS (removed cell value)',
           'RDS': 'TEXT (removed RDS PS text)', 'WIFI_SSID': 'TEXT (removed SSID)',
           'SECRET': 'HEX (removed key or secret)', 'PERSON_NAME': 'TEXT (removed name)',
           'MAC_OTHER': 'hh:hh:hh:hh:hh:hh (removed third-party address)',
           'WIFI_BSSID': 'hh:hh:hh:hh:hh:hh (removed BSSID)', 'GOOGLE_ACCOUNT': 'BASE64URL (removed account id)',
           'IPV6_GLOBAL': 'IPv6 global (removed)', 'IPV6_GLOBAL_PREFIX': 'IPv6 /64 or /48 prefix (removed)',
           'PUBLIC_IP': 'd.d.d.d (removed public IPv4)', 'ACCOUNT_NAME': 'TEXT (host account name)',
           'OWNER_NAME': 'TEXT (owner name token)', 'OWNER_EMAIL': 'local@domain (owner e-mail)',
           'OWNER_EMAIL_LOCAL': 'TEXT (owner e-mail local part)', 'HOST_NAME': 'TEXT (host name token)'}
with open(VHITS) as fh:
    for r in csv.DictReader(fh, delimiter='\t'):
        f, cat, enc = r['origin file'], r['category'], r['encoding']
        ln = r['line'] if r['line'] != '-' else 'offset ' + r['byte offset']
        if r['member']:
            ln = 'member %s: %s' % (r['member'][:80], ln)
        shape = SHAPE_V.get(cat, cat) + ', form ' + enc
        sr = scope_rule(f)
        d = data_of(r['searched file'])
        s, L = int(r['searched offset']), int(r['match length'])
        a, b = line_at(d, s)
        line = d[a:b]
        m = d[s:s + L].lower()
        if sr:
            emit(f, ln, cat, shape, 'KEEP', sr, 'V03')
        elif cat == 'LOCATION' and d[max(0, s - 8):s].lower() == b'america/':
            emit(f, ln, 'LOCATION (time zone name)', 'TEXT in "America/<zone>"', 'KEEP',
                 'D48: time zone region names stay', 'V03')
        elif cat == 'CELL' and re.search(rb'OperatorNumeric\(|Operator numeric changes', line):
            emit(f, ln, 'CELL (operator PLMN)', 'DIGITS (MCC+MNC)', 'KEEP',
                 'not a protected category: operator code MCC+MNC (country level), not a cell identity; INFERENCE', 'V03')
        elif cat == 'RDS' and (re.search(rb'PSName:|onCmdRadioEvent', line) and not f.endswith('.java')):
            emit(f, ln, cat, shape, 'LEAK', 'owner instruction 2026-12-23 (round 3): RDS text on a radio log line', 'V03')
        elif cat in ('RDS', 'WIFI_SSID') and (PUBLIC_SW.search(f) or m in WORDS or m in GENERIC_MODEL):
            why = 'public word in software text' if PUBLIC_SW.search(f) or m not in GENERIC_MODEL else 'generic device model word'
            emit(f, ln, cat + ' (generic word)', shape, 'KEEP',
                 '%s; the removed value equals a common word, this hit is not the owner value' % why, 'V03')
        elif cat == 'RDS' and (m in WORDS or re.sub(rb"'s$", b'', m) in WORDS):
            emit(f, ln, cat + ' (generic word)', shape, 'KEEP', 'common word outside radio log lines', 'V03')
        else:
            emit(f, ln, cat, shape, 'LEAK', 'D48/D64: removed protected value found again', 'V03')

# ---------- B. pattern classes (V05) ----------
MACRX = re.compile(rb'[0-9a-fA-F]{2}([:-])[0-9a-fA-F]{2}(?:\1[0-9a-fA-F]{2}){4}')
UNIT_CTX = re.compile(rb'(?i)/sys/class/net/(?:wlan\d|p2p\d|bond\d|dummy\d|lo) addr=$|link/(?:ether|loopback)\s*$|'
                      rb'(?:wlan\d|p2p\d|bond\d|dummy\d)\s+Link encap:Ethernet\s+HWaddr\s*$|Own MAC address:\s*$|'
                      rb'GET_MAC_ADDR\) return: \d+, Mac = $|Bluetooth Adapter address changed to\s*$|'
                      rb'bluetooth_address=$|Stored bluetooth Name=GT6-\w+,Address=$|Stored Bluetoothaddress:\s*$|'
                      rb'bdroid\.bdaddr\]: \[$|BD Address:\s*$|SetAddr\s*$|From\s*$|waitForAck \d+ to \S+ from\s*$|'
                      rb'Disassoc RX: vdev \d+ from \S+ for\s*$|on mac\s*$|\(vdevid-\d+\):\s*$|changed from\s*$|'
                      rb'changed from \S+ to\s*$|^\s*address:\s*$|ADDR=$|ADDR\s+\|\s*$|mac_address:\s*$|mac\]: \[$|addr:\s*$')
ETH_CTX = re.compile(rb'(?i)/sys/class/net/eth\d addr=$|eth\d(?::\d)?\s+Link encap:Ethernet\s+HWaddr\s*$|Ethernet CONNECT\w* extra:\s*$|APN_NAME:\s*$')
EXEMPT = {b'000000000000', b'ffffffffffff', b'020000000000'}


def mac_cls(h, pre):
    if h in EXEMPT:
        return 'MAC (zero, broadcast or Android default)', 'hh:hh:hh:hh:hh:hh exempt', 'KEEP', 'exempt value, no device'
    if ETH_CTX.search(pre) or h in ETH_SET:
        return ('MAC (USB Ethernet bench adapter eth0)', 'hh:hh:hh:hh:hh:hh', 'KEEP',
                'INFERENCE: wired RTL8153 bench adapter (D47), not Bluetooth and not Wi-Fi; verify2 and verify3 kept it; owner may decide')
    if UNIT_CTX.search(pre):
        return ('MAC/BT (unit own address)', 'hh:hh:hh:hh:hh:hh', 'KEEP',
                'D21/D48: address of the unit (interface, vdev, BT adapter, SetAddr)')
    return 'MAC (other device)', 'hh:hh:hh:hh:hh:hh', 'LEAK', 'D48/D64 scope: device address of another device'


def classify(sid, f, line, m, pre, post):
    """Return (category, shape, verdict, rule)."""
    if sid == 'G01':
        dom = m.split(b'@', 1)[1].lower()
        if dom.endswith((b'redhat.com', b'kernel.org', b'openssl.org', b'one-eyed-alien.net')):
            return 'EMAIL (upstream credit)', 'list@public-domain', 'KEEP', 'D57/D64: public software credit'
        if re.search(rb'^\d|\.(?:so|xml|rc|apk|frro|json|widevine|multihal|bin)$|service|impl|manager|hal|qti|\d\.\d', dom) or re.search(rb'AudioManagerUtils|szchoiceway', m):
            return 'EMAIL form (Android identifier)', 'name@version', 'KEEP', 'not an e-mail address: HAL, overlay or file identifier'
        if not re.fullmatch(rb'[\x20-\x7e]+', line[:200]) or re.search(r'\.png$|\.raw$', f):
            return 'EMAIL form (binary bytes)', 'x@y.z', 'KEEP', 'random bytes in binary data'
        return 'EMAIL', 'local@domain', 'LEAK', 'D64: e-mail address'
    if sid == 'G02':
        a = ipaddress.IPv4Address(m.decode())
        if not a.is_global:
            return 'IPv4 (private or reserved)', 'd.d.d.d', 'KEEP', 'brief KEEP list: 192.168.x.x and 10.x private, also loopback and reserved'
        if pre[-1:] in (b'-', b':', b'V', b'v', b'.') or re.search(rb'(?i)version|LOWI|uv:|uhv:|\d-\d', pre[-12:]) or post.startswith(b'.'):
            return 'IPv4 form (version string or USB path)', 'd.d.d.d', 'KEEP', 'not an address: version string or USB port path'
        if re.match(rb'\.in-addr\.arpa', post):
            return 'IPv4 form (reverse DNS label)', 'd.d.d.d.in-addr.arpa', 'KEEP', 'reversed private address label'
        return 'PUBLIC_IP', 'd.d.d.d', 'LEAK', 'D64: public IP address'
    if sid == 'G03':
        tok = m.decode()
        for end in range(len(tok), 3, -1):
            try:
                a = ipaddress.IPv6Address(tok[:end])
            except ValueError:
                continue
            if tok[:end].count(':') >= 2 and a in ipaddress.IPv6Network('2000::/3'):
                return 'IPV6_GLOBAL', 'hhhh:...', 'LEAK', 'D48/D64: global IPv6 address'
            break
        return 'IPv6 form (not an address)', 'dddd:dd', 'KEEP', 'not an IPv6 address: time, PID or counter'
    if sid in ('G04', 'G04E'):
        nums = [float(x) for x in re.findall(rb'-?\d{1,3}\.\d+', m)]
        region = any(51 <= abs(n) <= 72 for n in nums) and any(129 <= abs(n) <= 180 for n in nums) if len(nums) >= 2 else \
            any(51 <= abs(n) <= 72 or 129 <= abs(n) <= 180 for n in nums)
        if region and not re.search(rb'(?i)fps|refresh|hz|rate|width|height|kworke|wccd|schedu|\[\s*\d|PosX|PosY|mCurPos|\d\d:\d\d:?$', pre[-40:]) \
                and not re.match(rb'(?i)Access:|Modify:|Change:|Birth:', line):
            return 'GPS', 'COORD', 'LEAK', 'D64: home location and GPS'
        return 'GPS form (not a position)', 'decimal number', 'KEEP', 'not a position: display matrix, spline, frame rate, kernel time or statistics'
    if sid == 'G04C':
        if PH.search(m):
            return 'GPS (Location record, placeholder)', '<GPS-REDACTED>', 'KEEP', 'redaction placeholder (D48 round 1)'
        return 'GPS', 'Location[]', 'LEAK', 'D64: GPS data'
    if sid == 'G05A':
        if re.search(r'lshal|hals', f):
            return 'PHONE form (lshal PID columns)', 'ddd ddd dddd', 'KEEP', 'not a phone number: PID columns'
        return 'PHONE', 'NANP', 'LEAK', 'D64 scope: phone number'
    if sid == 'G05D':
        if re.search(rb'am_pss|phone,\d', line):
            return 'PHONE form (process memory record)', 'phone,digits', 'KEEP', 'not a phone number: am_pss record of the phone process'
        return 'PHONE', 'key+digits', 'LEAK', 'D64 scope: phone number'
    if sid in ('G06A', 'G06D'):
        if sid == 'G06D':
            return 'VIN form (DT property vin-supply)', 'vin-supply', 'KEEP', 'not a VIN: regulator property name'
        if m.isdigit():
            return 'VIN form (17-digit number)', 'DIGITS (17)', 'KEEP', 'not a VIN: a number with no letter'
        return 'VIN', 'VIN alphabet (17)', 'LEAK', 'AGENTS.md section 4: no full VIN'
    if sid in ('G07A', 'G07B', 'G07C', 'G07D'):
        if sid == 'G07D':
            h = re.findall(rb'[0-9A-Fa-f]{12}', m)[-1].lower()
            pre = pre + m[:-12]
        else:
            h = re.sub(rb'(?i)addr\(|[^0-9A-Fa-f]', b'', m).lower()
        pre = MACRX.sub(b'MAC', pre)
        c = mac_cls(h, pre)
        if c[2] == 'LEAK' and h in UNIT_SET:
            return ('MAC/BT (unit own address)', 'hh:hh:hh:hh:hh:hh', 'KEEP',
                    'D21/D48: the same address shows in a unit context in other lines')
        return c
    if sid == 'G08':
        if PH.search(m) or re.search(rb'(?i)SSID-REDACTE|BSSID-REDACTE|<unknown ssid>|ssid\s*[,=:]?\s*(?:,|$)|SSID , |BSS <BSSID', m):
            return 'WIFI (placeholder or empty)', '<SSID-REDACTED>/<BSSID-REDACTED>/empty', 'KEEP', 'redaction placeholder or empty field'
        mm = MACRX.search(m)
        if mm:
            h = re.sub(rb'[^0-9a-fA-F]', b'', mm.group(0)).lower()
            if h in EXEMPT:
                return 'WIFI BSSID (zero or Android default)', 'hh:hh:hh:hh:hh:hh exempt', 'KEEP', 'exempt value, no device'
            if h in UNIT_SET:
                return 'WIFI field with the unit address', 'hh:hh:hh:hh:hh:hh', 'KEEP', 'D21/D48: unit address'
            return 'WIFI_BSSID', 'hh:hh:hh:hh:hh:hh', 'LEAK', 'D64: owner BSSID'
        if re.search(rb'(?i)ssid[^\r\n]{0,6}?(?:=|:)\s*["\']?[^\s"\'<,]{2,}', m) and not re.search(rb'(?i)ssid(?:_|\w)', m[:8]):
            return 'WIFI_SSID (field with a value)', 'TEXT', 'LEAK', 'D64: owner SSID (review)'
        return 'WIFI form (key word only)', 'key', 'KEEP', 'field name or code, no SSID value'
    if sid == 'G08B':
        if re.search(rb'password="(?:false|true)"|speak_password=\d', line):
            return 'WIFI secret form (UI attribute or setting)', 'false/0', 'KEEP', 'UI attribute or Android setting, not a secret'
        return 'WIFI secret', 'TEXT', 'LEAK', 'D64: Wi-Fi secret'
    if sid == 'G09':
        return None
    if sid == 'G10':
        if PH.search(post[:30]) or PH.search(m):
            return 'SECRET (placeholder)', '<SECRET-REDACTED>', 'KEEP', 'redaction placeholder (D48)'
        if re.search(r'kallsyms|\.java$|/sources/', f) or re.search(rb'session_keyring|key_via_sub|stable_secret\s*$', m):
            return 'SECRET form (kernel symbol or code constant)', 'identifier', 'KEEP', 'name in software text, no secret value'
        return 'SECRET', 'HEX or TOKEN', 'LEAK', 'D48: keys, salts and secrets'
    if sid == 'G11A':
        if b'<ACCOUNT-REDACTED>' in m:
            return 'GOOGLE_ACCOUNT (placeholder)', '<ACCOUNT-REDACTED>', 'KEEP', 'redaction placeholder (D48)'
        return 'GOOGLE_ACCOUNT', 'BASE64URL', 'LEAK', 'D48: Google account identifier'
    if sid == 'G11B':
        if m.endswith(b'[]'):
            return 'GOOGLE_ACCOUNT (round-4 token removed)', 'empty []', 'KEEP', 'round 4 (owner 2026-12-23): token removed, brackets empty'
        return 'GOOGLE_ACCOUNT (experiment-flag token)', 'BASE64URL (43)', 'LEAK', 'owner 2026-12-23: remove the tokens'
    if sid == 'G11C':
        return 'GOOGLE_ACCOUNT (bracketed 43-char token)', 'BASE64URL (43)', 'LEAK', 'owner 2026-12-23 and D48'
    if sid == 'G11D':
        if re.search(rb'no accounts|zwieback', m + post[:40]):
            return 'GOOGLE_ACCOUNT form (log text)', 'text', 'KEEP', 'log text with no identifier'
        return 'GOOGLE_ACCOUNT', 'account form', 'LEAK', 'D64: account'
    if sid == 'G11E':
        if re.search(r'SHA256SUMS|panel_timing|\.apk$', f) or re.search(rb'[0-9A-Fa-f]{30,}', line[max(0, len(pre) - 40):len(pre) + 60]) or re.search(rb"config_fill: '", line):
            return 'GOOGLE_ACCOUNT form (hex or hash digits)', 'DIGITS (21)', 'KEEP', 'part of a hex string or hash, not an account number'
        return 'GOOGLE_ACCOUNT (21-digit number)', 'DIGITS (21)', 'LEAK', 'D48: Google account identifier (review)'
    if sid == 'G12':
        if b'/home/ubuntu' in m:
            return 'ACCOUNT_NAME form (vendor build path)', '/home/<generic>', 'KEEP', 'generic vendor build account'
        return 'ACCOUNT_NAME (host home path)', '/Users/<name>', 'LEAK', 'D64: account name'
    if sid == 'G12B':
        return 'ACCOUNT_NAME form (Android user or log word)', 'user N', 'KEEP', 'Android user ID or log word, no host account (V03 gives 0 host-account hits)'
    if sid == 'G13':
        t = 'IMEI' if m.lower().startswith(b'imei') else 'ANDROID_ID' if m.lower().startswith(b'android_id') else 'SERIAL'
        return 'DEVICE_ID (%s)' % t, t, 'KEEP', 'D21/D48: IMEI, android_id and serial numbers stay'
    if sid == 'G14':
        if PH.search(m) or PH.search(post[:30]):
            return 'LOCATION (weather field, placeholder)', '<GPS-REDACTED>', 'KEEP', 'redaction placeholder (D48)'
        if re.search(rb'&quot;path&quot;:&quot;|"path":"', m):
            return 'LOCATION (weather path)', 'path', 'LEAK', 'D48: city in the weather path'
        return 'LOCATION form (service or code name)', 'identifier', 'KEEP', 'service, class or field name, no place value'
    if sid == 'G15':
        if re.search(rb'(?:mCi|mCid|mTac|mLac|mNci|mPci)\s*=\s*-?\d', m) and not re.search(rb'=\s*(?:<CELL>|2147483647|-1|0)\b', m):
            return 'LOCATION_CELL', 'DIGITS', 'LEAK', 'owner instruction 2026-12-23 (round 3): cell identity'
        return 'LOCATION_CELL (placeholder)', '<CELL>', 'KEEP', 'redaction placeholder (round 3)'
    if sid == 'G16':
        if m.startswith(b'PSName:'):
            v = m[7:].strip()
            if v.startswith(b'<RDS-TEXT>') or not re.search(rb'[A-Za-z]', v) or f.endswith('.java'):
                return 'RDS (placeholder or no text)', '<RDS-TEXT>/digits', 'KEEP', 'redaction placeholder or frequency digits (round 3)'
            return 'RDS', 'TEXT', 'LEAK', 'owner instruction 2026-12-23 (round 3): RDS text'
        hx = re.findall(rb'0[xX]([0-9A-Fa-f]{2})', m)[2:10]
        bs = bytes(int(x, 16) for x in hx)
        if b'<RDS-TEXT>' in m or not re.search(rb'[A-Za-z]', bs):
            return 'RDS (placeholder or no text)', '<RDS-TEXT>/digits', 'KEEP', 'redaction placeholder or frequency digits (round 3)'
        return 'RDS', 'PS bytes', 'LEAK', 'owner instruction 2026-12-23 (round 3): RDS text'
    return 'OTHER', '-', 'LEAK', 'no rule (review)'


BT_KEYS = re.compile(rb'(?i)key:name\d+ value:|get name:|get_name_by_addr|remote_?name|device_?name|friendly_?name|bt_?name|'
                     rb'display_?name|caller_?name|account_?name|Account \{name=|authAccount|accountName|owner_?name|user_?name|nickname|BEGIN:VCARD|^FN:|^N:|\bcontact|people|vcard')
BT_LINE = re.compile(rb'(?i)blue|\bbt\b|\bbt_|hfp|a2dp|avrcp|pbap|blink|\bpair|\bbond\b|\bhci\b|gatt|rfcomm|\bsdp\b|remote_?name|contact|account|caller')


PROPER = set()
if os.path.exists('/usr/share/dict/propernames'):
    PROPER = {w.strip().lower().encode() for w in open('/usr/share/dict/propernames', encoding='latin-1')}


def classify_name(f, line, m):
    """G09: person names in Bluetooth names, contacts and accounts.

    The text after the key is split into word tokens. A token is a person-name candidate when it
    is capitalised and not in the system word list, or when it is in the system list of first names.
    Placeholders, the unit name GT6-*, identifiers and common words are not candidates.
    """
    if f.endswith('.java') or '/jadx' in f or '/sources/' in f:
        return 'NAME form (decompiled code)', 'identifier', 'KEEP', 'public software text'
    k = BT_KEYS.search(m)
    if not k and not BT_LINE.search(line):
        return 'NAME form (software object name)', 'identifier', 'KEEP', 'driver, DT, mixer or process name in software text'
    rest = m[k.end():] if k else m
    rest = PH.sub(b' ', rest)
    rest = re.sub(rb'(?i)GT6-[A-Za-z0-9-]+', b' ', rest)
    toks = re.findall(rb"[A-Za-z][A-Za-z']*", rest)
    cand = []
    keyed = k is not None and not re.match(rb'(?i)display_?name', k.group(0))
    if re.search(rb'Display_Name:', m) and 'recovery.log' in f:
        return 'NAME form (TWRP partition display name)', 'identifier', 'KEEP', 'TWRP partition name, no person name'
    for t in toks:
        low = re.sub(rb"'s$", b'', t.lower()).rstrip(b"'")
        forms = {low, re.sub(rb's$', b'', low), re.sub(rb'ing$', b'', low), re.sub(rb'ing$', b'e', low), re.sub(rb'ed$', b'', low)}
        if len(low) < 3 or low in GENERIC_MODEL or forms & WORDS and low not in PROPER:
            continue
        if low in PROPER and low in WORDS:
            continue
        if low in PROPER:
            cand.append(t)
        elif keyed and re.fullmatch(rb"[A-Z][a-z']{2,}", t):
            cand.append(t)
    if cand:
        return 'NAME (person name candidate)', 'TEXT', 'LEAK', 'D64 scope: name of a person (review)'
    if PH.search(m):
        return 'NAME (placeholder)', '<NAME-REDACTED>/<MAC-REDACTED>/<SSID-REDACTED>', 'KEEP', 'redaction placeholder'
    if re.search(rb'(?i)GT6-', m):
        return 'NAME (unit Bluetooth name)', 'GT6-BT-hhhh', 'KEEP', 'D21/D48 class: name of the unit, derived from the unit address'
    return 'NAME form (identifier or common word)', 'identifier', 'KEEP', 'package, service, driver, mixer or field name; no person name token'


# unit address set: addresses that show in a unit context anywhere
UNIT_SET = set()
ETH_SET = set()
rows_g = []
with open(GCAND) as fh:
    for r in csv.DictReader(fh, delimiter='\t'):
        rows_g.append(r)
for r in rows_g:
    if r['scan id'] not in ('G07A', 'G07B'):
        continue
    d = data_of(r['searched file'])
    s, L = int(r['searched offset']), int(r['match length'])
    a, b = line_at(d, s)
    pre = MACRX.sub(b'MAC', d[max(a, s - 80):s])
    h = re.sub(rb'[^0-9A-Fa-f]', b'', d[s:s + L]).lower()
    if ETH_CTX.search(pre):
        ETH_SET.add(h)
    elif UNIT_CTX.search(pre):
        UNIT_SET.add(h)
UNIT_SET -= ETH_SET

for r in rows_g:
    sid, f = r['scan id'], r['origin file']
    ln = r['line'] if r['line'] != '-' else 'offset ' + r['byte offset']
    if r['member']:
        ln = 'member %s: %s' % (r['member'][:80], ln)
    d = data_of(r['searched file'])
    s, L = int(r['searched offset']), int(r['match length'])
    a, b = line_at(d, s)
    line, m, pre, post = d[a:b], d[s:s + L], d[max(a, s - 80):s], d[s + L:min(b, s + L + 80)]
    sr = scope_rule(f)
    if sid == 'G09':
        c = classify_name(f, line, m)
    else:
        c = classify(sid, f, line, m, pre, post)
    cat, shape, verdict, rule = c
    if verdict == 'LEAK' and sr:
        verdict, rule = 'KEEP', sr + '; class: ' + rule
    emit(f, ln, cat, shape, verdict, rule, 'V05 ' + sid)

with open(OUT, 'w') as o:
    o.write('file\toffset/line\tcategory\tvalue shape\tverdict\trule\tcommand id\n')
    for (f, cat, shape, verdict, rule, cmd), (first, n) in groups.items():
        o.write('%s\tfirst %s; %d hits\t%s\t%s\t%s\t%s\t%s\n' % (f, first, n, cat, shape, verdict, rule, cmd))
with open(SUM, 'w') as o:
    o.write('category\tverdict\tscope\thits\n')
    for (cat, verdict, scope), n in sorted(counts.items()):
        o.write('%s\t%s\t%s\t%d\n' % (cat, verdict, scope, n))
leaks = sum(n for (c, v, sc), n in counts.items() if v == 'LEAK')
print('rows', len(groups), 'hits', sum(counts.values()), 'LEAK hits', leaks, 'unit addresses', len(UNIT_SET), 'bench adapter addresses', len(ETH_SET))
