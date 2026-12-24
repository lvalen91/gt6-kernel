#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-2.0-only
# Leak check, round 3, for the publishable capture files (owner instruction 2026-12-23 "redact").
# Checks: the local account name (all forms), mobile cell identity values, RDS programme service text.
# Two kinds of check:
#   key   a field or message form with a real value (no placeholder) after it
#   value the values of the originals (from the unredacted archive of redact3_captures.py),
#         searched in all files and archive members
# The script holds no value and prints counts only. Exit code 0 = 0 hits, 1 = hits, 2 = read failure.
# Usage: python3 -I leak3_grep.py <project root> <NUL file list> <unredacted archive .tar.gz>
import os
import io
import re
import sys
import gzip
import stat
import tarfile
import zipfile
import importlib.util
import collections

PROJ, LIST, ORIG = sys.argv[1:4]
here = os.path.dirname(os.path.abspath(__file__))
spec = importlib.util.spec_from_file_location('redact3_captures', os.path.join(here, 'redact3_captures.py'))
r3 = importlib.util.module_from_spec(spec)
spec.loader.exec_module(r3)
ARCH_EXT = r3.ARCH_EXT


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


# Account name: plain (any case), UTF-16LE, hex, and home paths with a real user name.
acct = r3.ACCOUNT
KEY = collections.OrderedDict()
KEY['account name (plain, any case)'] = re.compile(re.escape(acct), re.I)
KEY['account name (UTF-16LE)'] = re.compile(re.escape(acct.decode().encode('utf-16-le')), re.I)
KEY['account name (hex)'] = re.compile(re.escape(acct.hex().encode()), re.I)
KEY['home path with a user name (/Users/x, /home/x of the host)'] = re.compile(rb'/Users/(?!<USER>|Shared\b)[A-Za-z0-9._-]+')
# Cell identity: the same key lists as redact3, here with no line-context condition.
# A value of exactly 0 holds no cell data (for example "mMcc=0" of the audio service), thus it is not a hit.
RV = rb'(?!0(?![0-9A-Za-z.]))' + r3.VAL
KEY['cell: Java key=value with a real value'] = re.compile(
    rb'(?<![A-Za-z0-9_.])(?:' + b'|'.join(k for k in r3.JAVA_KEYS if k not in (b'ta',)) + rb')\s*=\s*' + RV)
KEY['cell: CellSignalStrength ta= with a real value'] = re.compile(rb'CellSignalStrength[^\r\n]*?(?<![A-Za-z0-9_.])ta=-?\d')
KEY['cell: HIDL .key = value with a real value'] = re.compile(
    rb'(?<![A-Za-z0-9_])\.(?:' + b'|'.join(r3.HIDL_KEYS) + rb')\s*=\s*' + RV)
KEY['cell: hashed cellIdentity [..]'] = re.compile(rb'cellIdentity[ =:]*\[(?!<CELL>\])[^\]\s]+\]')
KEY['cell: CellIdentity record with a digit value'] = re.compile(
    rb'CellIdentity(?:Lte|Gsm|Wcdma|Nr|Tdscdma|Cdma)?\s*:?\s*\{[^}\r\n]*?\b(?:m?Ci|m?Cid|m?Tac|m?Lac|m?Nci|m?Pci)\s*=\s*\d', re.I)
KEY['cell: gsm_rat_switched event with a number'] = re.compile(rb'gsm_rat_switched(?:_new)?:\s*\[\s*-?\d')
KEY['cell: "RAT switched ... at cell" with a number'] = re.compile(rb'RAT switched [^\r\n]*? at cell\s+-?\d')
KEY['cell: GsmCellLocation / CdmaCellLocation with numbers'] = re.compile(rb'(?:Gsm|Cdma)CellLocation\s*[\[{:]\s*-?\d')
KEY['rds: EventService PSName with text'] = re.compile(
    rb'EventService(?:\(\s*\d+\))?:[ \t]*PSName:(?![ \t]*<RDS-TEXT>[ \t]*\r?$)[^\r\n]*[A-Za-z]', re.M)
RX_PSHEX = re.compile(rb'onCmdRadioEvent:\s*0[xX]73\s+0[xX]06\s+((?:0[xX][0-9A-Fa-f]{2}\s+){7}0[xX][0-9A-Fa-f]{2})')


def pshex_hits(d):
    n = 0
    for m in RX_PSHEX.finditer(d):
        if r3.ps_has_letter(m.group(1)):
            n += 1
    return n


# Value lists from the originals.
cell_ids, tacs, cell_hash, ps_text = set(), set(), set(), set()
with tarfile.open(ORIG) as tf:
    for m in tf.getmembers():
        if not m.isfile():
            continue
        d = tf.extractfile(m).read()
        for k, v in re.findall(rb'(?<![A-Za-z0-9_])(mCi|mCid|mNci|\.ci|\.cid|\.nci)\s*=\s*(\d+)', d):
            cell_ids.add(v)
        for k, v in re.findall(rb'(?<![A-Za-z0-9_])(mTac|mLac|\.tac|\.lac)\s*=\s*(\d+)', d):
            tacs.add(v)
        for v in re.findall(rb'cellIdentity[ =:]*\[([^\]\s]+)\]', d):
            if v != b'<CELL>':
                cell_hash.add(v)
        for v in re.findall(rb'EventService(?:\(\s*\d+\))?:[ \t]*PSName:[ \t]*([^\r\n]*)', d):
            v = v.strip()
            if re.search(rb'[A-Za-z]', v) and v != b'<RDS-TEXT>':
                ps_text.add(v)
        for m2 in RX_PSHEX.finditer(d):
            bs = bytes(int(x, 16) for x in re.findall(rb'0[xX]([0-9A-Fa-f]{2})', m2.group(1)))[:8].strip()
            if re.search(rb'[A-Za-z]', bs):
                ps_text.add(bs)
# 2147483647 (INT_MAX) is the Android value for "unavailable"; it identifies no cell.
cell_ids = {v for v in cell_ids if len(v) >= 5 and v.strip(b'0') and v != b'2147483647'}
tacs = {v for v in tacs if len(v) >= 4 and v.strip(b'0')}
ps_text = {v for v in ps_text if len(v) >= 4}
VAL = collections.OrderedDict()
VAL['value: cell ID (decimal)'] = re.compile(rb'(?<![0-9])(?:' + b'|'.join(sorted(cell_ids)) + rb')(?![0-9])') if cell_ids else None
VAL['value: cell ID (hex, 7+ digits)'] = re.compile(rb'(?<![0-9A-Fa-f])(?:' + b'|'.join(sorted(b'%x' % int(v) for v in cell_ids if int(v) >= 0x1000000)) + rb')(?![0-9A-Fa-f])', re.I) if cell_ids else None
VAL['value: TAC/LAC (decimal, after a key or "tac"/"lac" word)'] = re.compile(rb'(?i)(?:tac|lac)\W{0,4}(?:' + b'|'.join(sorted(tacs)) + rb')(?![0-9])') if tacs else None
VAL['value: hashed cell identity'] = re.compile(b'|'.join(re.escape(v) for v in sorted(cell_hash))) if cell_hash else None
# RDS PS texts are checked separately (rds_value_hits): whole tokens only ("_" is a word character, thus
# a code identifier does not match). A PS text of one plain word is a hit only on a radio-stack line,
# because the same word also occurs in fixed system messages. The other matches are an INFO count.
PS_WORD = {v for v in ps_text if re.fullmatch(rb'[A-Za-z]+', v)}
RX_PS = re.compile(rb'(?<![A-Za-z0-9_])(?:' + b'|'.join(re.escape(v) for v in sorted(ps_text, key=lambda x: (-len(x), x))) + rb')(?![A-Za-z0-9_])') if ps_text else None
RX_RADIO_LINE = re.compile(rb'(?i)EventService|Radio|rds|PSName|onCmdRadioEvent|tuner|\bFM\b')


def rds_value_hits(d):
    """Return (hits, info): info counts single-word matches on lines outside the radio stack."""
    if RX_PS is None:
        return 0, 0
    hit = info = 0
    for m in RX_PS.finditer(d):
        if m.group(0) in PS_WORD:
            a = d.rfind(b'\n', 0, m.start()) + 1
            b = d.find(b'\n', m.end())
            if not RX_RADIO_LINE.search(d[a:b if b >= 0 else len(d)]):
                info += 1
                continue
        hit += 1
    return hit, info

files = sorted(f for f in open(LIST, 'rb').read().decode().split('\0') if f)
hits = collections.Counter()
info = collections.Counter()
hitfiles = collections.defaultdict(set)
nfile = nmemb = failed = notreg = 0
for rel in files:
    p = os.path.join(PROJ, rel)
    st = os.lstat(p)
    if not stat.S_ISREG(st.st_mode):
        notreg += 1
        continue
    data = open(p, 'rb').read()
    items = [(rel, data)]
    nfile += 1
    if rel.lower().endswith(ARCH_EXT):
        try:
            mm = list(members(rel, data))
            nmemb += len(mm)
            items += [(rel + '::' + n, d) for n, d in mm]
        except Exception:
            failed += 1
    for name, d in items:
        for label, rx in list(KEY.items()) + list(VAL.items()):
            if rx is None:
                continue
            n = len(rx.findall(d))
            if n:
                hits[label] += n
                hitfiles[label].add(name)
        n, i = rds_value_hits(d)
        if n:
            hits['value: RDS PS text (whole token)'] += n
            hitfiles['value: RDS PS text (whole token)'].add(name)
        info['RDS PS text of one plain word outside radio-stack lines (not a hit)'] += i
        n = pshex_hits(d)
        if n:
            hits['rds: radio event 0x73 0x06 with PS letters'] += n
            hitfiles['rds: radio event 0x73 0x06 with PS letters'].add(name)

print('files\t%d\tarchive members\t%d\tnot regular\t%d\tread failures\t%d' % (nfile, nmemb, notreg, failed))
print('value lists\tcell IDs %d\tTAC/LAC %d\thashed cell identities %d\tRDS PS texts %d' % (len(cell_ids), len(tacs), len(cell_hash), len(ps_text)))
labels = list(KEY) + ['rds: radio event 0x73 0x06 with PS letters'] + list(VAL) + ['value: RDS PS text (whole token)']
for label in labels:
    print('%s\t%d\t%s' % (label, hits[label], ';'.join(sorted(hitfiles[label]))))
for label, n in info.items():
    print('INFO\t%s\t%d' % (label, n))
total = sum(hits.values())
print('TOTAL HITS\t%d' % total)
sys.exit(2 if failed else (1 if total else 0))
