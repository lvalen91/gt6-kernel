#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-2.0-only
# Third redaction tool for source/captures (owner instruction 2026-12-23 "redact",
# verifier file work/pii_captures_20261215/verify2_20261223.tsv).
# Categories:
#   ACCOUNT  the local account name of the host (read at run time from the user database) -> <USER>
#   CELL     mobile cell identity values (cell ID, TAC/LAC, PCI, channel numbers, bands,
#            MCC/MNC and PLMN inside cell records, timing advance, hashed cell identity,
#            the cell ID in the RAT switch event and message) -> <CELL>
#   RDS      RDS programme service text (PSName lines and the PS bytes of radio event 0x73 0x06) -> <RDS-TEXT>
# The script holds no personal value and prints no value. It is deterministic and idempotent:
# a placeholder never matches a rule again.
# Usage:
#   python3 -I redact3_captures.py scan  <project root> <NUL file list> <log.tsv>
#   python3 -I redact3_captures.py apply <project root> <NUL file list> <log.tsv>
# The file list holds project-relative paths (git ls-files -z). The log gets one row for each
# changed line and category: file | line | category | count. "scan" writes the same log, changes nothing.
import os
import pwd
import re
import stat
import sys
import hashlib
import collections

P_USER = b'<USER>'
P_CELL = b'<CELL>'
P_RDS = b'<RDS-TEXT>'
ARCH_EXT = ('.tgz', '.tar', '.tar.gz', '.gz', '.zip')

ACCOUNT = pwd.getpwuid(os.getuid()).pw_name.encode()
assert len(ACCOUNT) >= 3, 'account name too short for a safe match'
RX_ACCOUNT = re.compile(rb'(?<![A-Za-z0-9_])' + re.escape(ACCOUNT) + rb'(?![A-Za-z0-9_])', re.I)

# A value that holds a digit; a placeholder starts with "<" and does not match.
VAL = rb'(\[[^\]\r\n]*\d[^\]\r\n]*\]|\'[^\'\r\n]*\d[^\'\r\n]*\'|"[^"\r\n]*\d[^"\r\n]*"|-?\d[0-9A-Za-z.]*)'
# Java toString() form "key=value" (CellIdentity*, CellInfo*, CellSignalStrength*, ServiceState,
# NetworkRegistrationInfo, PhysicalChannelConfig).
JAVA_KEYS = (b'mCi', b'mPci', b'mTac', b'mLac', b'mCid', b'mPsc', b'mBsic', b'mArfcn', b'mUarfcn',
             b'mEarfcn', b'mNrArfcn', b'mNci', b'mBand', b'mBands', b'mMcc', b'mMnc', b'mMccStr',
             b'mMncStr', b'mPhysicalCellId', b'mChannelNumber', b'mDownlinkChannelNumber',
             b'mUplinkChannelNumber', b'mDownlinkFrequency', b'mUplinkFrequency', b'rRplmn',
             b'mRplmn', b'ta', b'mTa', b'mTimingAdvance', b'mOperatorNumeric')
RX_JAVA = re.compile(rb'(?<![A-Za-z0-9_.])(' + b'|'.join(JAVA_KEYS) + rb')(\s*=\s*)' + VAL)
# HIDL / AIDL struct form ".key = value" (RILJ responses).
HIDL_KEYS = (b'mcc', b'mnc', b'ci', b'pci', b'tac', b'lac', b'cid', b'psc', b'bsic', b'arfcn',
             b'uarfcn', b'earfcn', b'nrarfcn', b'nci', b'bands', b'band', b'registeredPlmn',
             b'timingAdvance', b'physicalCellId', b'channelNumber', b'downlinkChannelNumber',
             b'uplinkChannelNumber', b'rplmn')
RX_HIDL = re.compile(rb'(?<![A-Za-z0-9_])(\.(?:' + b'|'.join(HIDL_KEYS) + rb'))(\s*=\s*)' + VAL)
# Hashed cell identity (Rlog.pii form): "cellIdentity [<base64>]" or "cellIdentity=[...]".
RX_CELLHASH = re.compile(rb'(cellIdentity[ =:]*\[)(?!<CELL>\])([^\]\s]+)(\])')
# Event log "gsm_rat_switched_new: [cid,from,to]" and SST "RAT switched A -> B at cell <cid>".
RX_RATSW = re.compile(rb'(gsm_rat_switched(?:_new)?:\s*\[\s*)(-?\d+)')
RX_ATCELL = re.compile(rb'(RAT switched [^\r\n]*? at cell\s+)(-?\d+)')
# Only lines with a cell or registration record get the CELL rules.
RX_CELL_LINE = re.compile(rb'Cell|cell|ServiceState|NetworkRegistration|registeredPlmn|rRplmn|PhysicalChannel|\.ci = ')

# RDS programme service text: the log message "EventService: PSName: <text>" to the end of the line
# (logcat threadtime and brief forms; decompiled source code does not match). A value with no letter
# (for example a frequency "101.1 -") stays.
RX_PSNAME = re.compile(rb'(EventService(?:\(\s*\d+\))?:[ \t]*PSName:[ \t]*)([^\r\n]*?)([ \t]*\r?)$')
# Radio event 0x73 0x06: 8 PS characters and 1 check byte after the 2 header bytes.
HB = rb'0[xX][0-9A-Fa-f]{2}'
RX_PSHEX = re.compile(rb'(onCmdRadioEvent:\s*0[xX]73\s+0[xX]06\s+)(' + HB + rb'(?:\s+' + HB + rb'){8})(?![ \t]*0[xX])')
LETTER = re.compile(rb'[A-Za-z]')


def is_binary(data):
    if not data:
        return False
    sample = data[:65536]
    if b'\x00' in sample:
        return True
    nontext = sum(1 for b in sample if b < 9 or (13 < b < 32 and b != 27) or b == 127)
    return nontext > len(sample) * 0.05


def ps_has_letter(hexrun):
    bs = bytes(int(x, 16) for x in re.findall(rb'0[xX]([0-9A-Fa-f]{2})', hexrun))
    return bool(LETTER.search(bs[:8]))


def redact_line(ln):
    """Return (new line, Counter of category -> count)."""
    c = collections.Counter()

    def sub(rx, fn, s, cat):
        n = [0]

        def f(m):
            r = fn(m)
            if r != m.group(0):
                n[0] += 1
            return r
        s = rx.sub(f, s)
        c[cat] += n[0]
        return s

    ln = sub(RX_ACCOUNT, lambda m: P_USER, ln, 'ACCOUNT')
    if RX_CELL_LINE.search(ln):
        ln = sub(RX_JAVA, lambda m: m.group(1) + m.group(2) + P_CELL, ln, 'CELL')
        ln = sub(RX_HIDL, lambda m: m.group(1) + m.group(2) + P_CELL, ln, 'CELL')
        ln = sub(RX_CELLHASH, lambda m: m.group(1) + P_CELL + m.group(3), ln, 'CELL')
    ln = sub(RX_RATSW, lambda m: m.group(1) + P_CELL, ln, 'CELL')
    ln = sub(RX_ATCELL, lambda m: m.group(1) + P_CELL, ln, 'CELL')
    if b'PSName' in ln:
        ln = sub(RX_PSNAME, lambda m: m.group(1) + P_RDS + m.group(3)
                 if LETTER.search(m.group(2)) and m.group(2) != P_RDS else m.group(0), ln, 'RDS')
    if b'onCmdRadioEvent' in ln:
        ln = sub(RX_PSHEX, lambda m: m.group(1) + P_RDS if ps_has_letter(m.group(2)) else m.group(0), ln, 'RDS')
    return ln, +c


def redact(data):
    out, rows = [], []
    for i, ln in enumerate(data.splitlines(keepends=True), 1):
        new, c = redact_line(ln)
        out.append(new)
        for cat, n in sorted(c.items()):
            rows.append((i, cat, n))
    return b''.join(out), rows


def main():
    mode, proj, lst, log = sys.argv[1:5]
    assert mode in ('scan', 'apply')
    files = sorted(f for f in open(lst, 'rb').read().decode().split('\0') if f)
    tot, nfiles, skipped = collections.Counter(), 0, collections.Counter()
    with open(log, 'w') as lo:
        lo.write('file\tline\tcategory\tcount\n')
        for rel in files:
            p = os.path.join(proj, rel)
            st = os.lstat(p)
            if not stat.S_ISREG(st.st_mode):
                skipped['not a regular file'] += 1
                continue
            data = open(p, 'rb').read()
            if rel.lower().endswith(ARCH_EXT) or is_binary(data):
                skipped['archive or binary'] += 1
                continue
            new, rows = redact(data)
            if not rows:
                continue
            nfiles += 1
            for i, cat, n in rows:
                lo.write('%s\t%d\t%s\t%d\n' % (rel, i, cat, n))
                tot[cat] += n
            if mode == 'apply':
                assert new.count(b'\n') == data.count(b'\n'), rel
                again, rows2 = redact(new)
                assert not rows2 and again == new, rel
                with open(p, 'wb') as fo:
                    fo.write(new)
                os.utime(p, ns=(st.st_atime_ns, st.st_mtime_ns))
            print('%s\t%s\t%s\t%s' % (mode, rel, hashlib.sha256(data).hexdigest(), hashlib.sha256(new).hexdigest()))
    print('mode', mode, 'files in list', len(files), 'files with changes', nfiles,
          'counts', dict(sorted(tot.items())), 'skipped', dict(skipped))


if __name__ == '__main__':
    main()
