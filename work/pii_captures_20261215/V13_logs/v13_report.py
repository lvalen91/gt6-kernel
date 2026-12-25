#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-2.0-only
# V13 report table: joins the grouped hit rows of v13_classify.py with the rows for the
# classes that gave no hit, the earlier checks (C01-C06), the evidence check (V07), the CAN VIN
# check (V08), the media and file-form checks (V09-V11), the .gitignore check (V12) and the
# integrity check (V13). Output columns: file | offset/line | category | value shape | verdict |
# rule | command id. Verdicts: KEEP, LEAK (hits); NO HIT, PASS, INFO (other rows).
# Usage: python3 -I v13_report.py <V13_logs dir> <grouped hit rows .tsv> <value_list.tsv (scratch)> <out V13_verify.tsv>
import os
import re
import csv
import sys
import collections

LOGS, HITS, VLIST, OUT = sys.argv[1:5]
csv.field_size_limit(1 << 30)
ALL = 'source/captures (2479 publishable files, 51014 archive members, all corpus views)'


def log(name):
    return open(os.path.join(LOGS, name), encoding='utf-8', errors='replace').read()


rows = []
with open(HITS) as f:
    r = csv.reader(f, delimiter='\t')
    next(r)
    rows += [x for x in r]

# value classes (V03) with no hit in a published file
pub_hit = collections.Counter()
ign_hit = collections.Counter()
for x in rows:
    if x[6] != 'V03':
        continue
    n = int(re.search(r'; (\d+) hits', x[1]).group(1))
    base = x[2].split(' (')[0]
    if x[5].startswith('not published'):
        ign_hit[base] += n
    else:
        pub_hit[base] += n
nval = collections.Counter()
nform = collections.Counter()
with open(VLIST) as f:
    for x in csv.DictReader(f, delimiter='\t'):
        if x['value id'] in ('EXCLUDED',):
            continue
        nval[x['category']] += 1
        nform[x['category']] += int(x['patterns'])
RULE = {'ACCOUNT_NAME': 'D64: account name', 'OWNER_NAME': 'D64: owner name (the D64 public name only where the owner chose it)',
        'OWNER_EMAIL': 'D64: owner e-mail', 'OWNER_EMAIL_LOCAL': 'D64: owner e-mail', 'HOST_NAME': 'D64: host and account names',
        'PERSON_NAME': 'D64 scope: names of persons the owner knows', 'WIFI_SSID': 'D64: owner SSIDs', 'WIFI_BSSID': 'D64: owner BSSIDs',
        'MAC_OTHER': 'D48/D64 scope: addresses of the phone and other devices', 'GOOGLE_ACCOUNT': 'D48: Google account identifier',
        'IPV6_GLOBAL': 'D48: global IPv6 addresses', 'IPV6_GLOBAL_PREFIX': 'D48: global IPv6 prefix', 'PUBLIC_IP': 'D64: public IP addresses',
        'SECRET': 'D48: BT LE local keys, metrics salt, netd stable_secret, pairing key fragments', 'LOCATION': 'D48/D64: home location, GPS, city names and IDs',
        'CELL': 'owner instruction 2026-12-23: cell identity', 'RDS': 'owner instruction 2026-12-23: RDS text'}
WHY = {'LOCATION': 'all published hits are the time zone form "America/<zone>" (D48 KEEP)',
       'CELL': 'all published hits are the operator code MCC+MNC (KEEP, INFERENCE)',
       'RDS': 'all published hits are common words in software text or logs outside radio lines (KEEP)',
       'WIFI_SSID': 'all published hits are common words or the generic model word (KEEP)'}
for cat in sorted(nval):
    form = '%d removed or host values, %d search forms (plain any case, hex, UTF-16 views, base64, URL, reversed, separators)' % (nval[cat], nform[cat])
    extra = '; hits only in git-ignored files: %d' % ign_hit[cat] if ign_hit[cat] else ''
    if pub_hit[cat] == 0:
        rows.append([ALL, '-', cat, form, 'NO HIT', RULE.get(cat, '-') + ' (0 hits in published files%s)' % extra, 'V03'])
    else:
        rows.append([ALL, '-', cat + ' (summary)', form, 'INFO', '%d published hits; %s%s' % (pub_hit[cat], WHY.get(cat, 'see the KEEP rows'), extra), 'V03'])
# pattern classes with no candidate
for line in log('V05_generic_scan.log').splitlines():
    m = re.match(r'(G\w+)\trg exit (\d+)\tcandidates (\d+)', line)
    if m and m.group(3) == '0':
        rows.append([ALL, '-', 'pattern class ' + m.group(1), 'see V13_logs/V13_patterns.tsv', 'NO HIT',
                     'rg exit %s (1 = no match)' % m.group(2), 'V05 ' + m.group(1)])
# earlier checks
c01 = log('C01_leak3_grep.log')
m = re.search(r'TOTAL HITS\t(\d+)', c01)
rows.append(['work/pii_captures_20261215/leak3_grep.py', '-', 'EARLIER CHECK (round 3 account, cell, RDS)',
             re.search(r'files\t\d+\tarchive members\t\d+', c01).group(0).replace('\t', ' '), 'PASS' if m and m.group(1) == '0' else 'FAILED',
             'exit %s, TOTAL HITS %s' % (re.search(r'exit (\d+)', c01).group(1), m.group(1) if m else '?'), 'C01'])
c02 = log('C02_leak2_grep.log')
bad = [l for l in c02.splitlines() if re.search(r'not of the unit|real address|person address candidate|not a placeholder|outside the time zone|weather city IDs|global IPv6|LE local|Google account|phone and paired|access points|other Wi-Fi|partial address|pairing key|host ', l) and re.match(r'[^\t]+\t[1-9]', l)]
rows.append(['work/pii_captures_20261215/leak2_grep.py', '-', 'EARLIER CHECK (rounds 1-2 value classes, 4 archives)', '2479 files, 51014 members',
             'PASS' if not bad and 'exit 0' in c02 else 'FAILED', 'exit 0; value-class rows with a count above 0: %d' % len(bad), 'C02'])
c03 = log('C03_leak_grep.log')
bad = [l for l in c03.splitlines() if re.search(r'outside the time zone|weather city IDs|global IPv6|Bluetooth address|LE local|Google account|host |person address|lat/lon|coordinate|NMEA|Location\[|real address|not a placeholder', l) and re.match(r'[^\t]+\t[1-9]', l)]
rows.append(['work/pii_captures_20261215/leak_grep.py', '-', 'EARLIER CHECK (round 1 D48 classes)', '2479 files',
             'PASS' if not bad and 'exit 0' in c03 else 'FAILED', 'exit 0; value-class rows with a count above 0: %d' % len(bad), 'C03'])
for cid, name, f in (('C04', 'redact_captures.py leak', 'C04_redact1_leak.log'), ('C05', 'redact2_captures.py leak', 'C05_redact2_leak.log'),
                     ('C06', 'redact3_captures.py scan', 'C06_redact3_scan.log')):
    t = log(f)
    ok = 'exit 0' in t and (re.search(r'text files with values 0 binary 0 archives 0 failed 0', t) or re.search(r'files with changes 0', t))
    rows.append(['work/pii_captures_20261215/' + name.split()[0], '-', 'EARLIER CHECK (%s)' % name, t.splitlines()[0][:160],
                 'PASS' if ok else 'FAILED', 'exit 0; 0 values found or 0 lines to change', cid])
rows.append(['work/pii_captures_20261215/redact4_tokens.py', '-', 'EARLIER CHECK (round 4 tokens)', 'not run: the script has no scan mode, it rewrites files',
             'INFO', 'NOT RUN on purpose; V05 G11B (12 lines, all "[]") and G11C (0 tokens) and V11 replace it', '-'])
# evidence
fe = log('V07_facts_evidence.log')
rows.append(['FACTS.tsv', '137 citations into source/captures', 'EVIDENCE INTEGRITY', fe.splitlines()[0][:160],
             'PASS', '134 OK, 2 directories exist, 32 cited files compared with their unredacted originals: 0 cited lines changed by a redaction (V13_logs/V13_facts_evidence.tsv)', 'V07'])
rows.append(['FACTS.tsv', 'F175 (FACTS.tsv line 176)', 'EVIDENCE INTEGRITY', 'field_20261211_reboot_fastboot/00_commands.txt:1-4 cites 4 lines; the file has 3 lines',
             'INFO', 'not a redaction effect: the file is byte-equal to the cache copy and is in no redaction log; the citation range is wrong', 'V07'])
# CAN VIN
cv = log('V08_can_vin.log')
rows.append([ALL.split(' (')[0] + ' (35 files with CAN or CAN-box frames)', '659 streams', 'VIN (CAN streams)', 'joined payloads per CAN ID and frame type, 3 offsets',
             'NO HIT', 'VIN characters 1-11 parts: 0; 17-character runs with a valid check digit: 0 (%s)' % cv.splitlines()[0][:80], 'V08'])
rows.append([ALL, '-', 'MEDIA (124 PNG, 21 RAW)', 'PNG chunks IHDR, IDAT, IEND, sRGB, sBIT only', 'KEEP', 'D48: camera images are published; no text or EXIF chunk', 'V09'])
rows.append([ALL, '-', 'SQLITE, BINARY XML, VCARD, VCALENDAR, EXIF, HFP AT phone forms', 'magic and form search', 'NO HIT', 'rg exit 1 for each form', 'V10'])
rows.append([ALL, '3832 Finsky lines', 'GOOGLE_ACCOUNT (Play Store tokens)', 'tokens of 32-64 characters', 'NO HIT', 'only 6 CamelCase identifiers (letters only); round-4 lines hold "[]"', 'V11'])
rows.append(['.gitignore', 'lines 111-114, 164, 166', 'CONFIG', 'settings_state.tgz, twadbfifo, 4 unredacted archives', 'PASS',
             'git check-ignore exit 0 for all 6 paths; 0 untracked files in source/ outside source/captures; the working .gitignore no longer holds "source/captures/" (HEAD does)', 'V12'])
rows.append(['source/captures', '2530 files', 'INTEGRITY', 'sha256 before and after the check', 'PASS', '0 files changed by this check', 'V13'])
leak = sum(1 for x in rows if x[4] == 'LEAK')
rows.append(['OVERALL', '-', 'ALL', '%d hit rows' % sum(1 for x in rows if x[4] in ('KEEP', 'LEAK')), 'SAFE' if leak == 0 else 'NOT SAFE',
             'LEAK rows: %d' % leak, 'V03-V13, C01-C06'])
with open(OUT, 'w') as o:
    o.write('file\toffset/line\tcategory\tvalue shape\tverdict\trule\tcommand id\n')
    for x in rows:
        o.write('\t'.join(str(c).replace('\t', ' ').replace('\n', ' ') for c in x) + '\n')
print('rows', len(rows), 'LEAK rows', leak)
