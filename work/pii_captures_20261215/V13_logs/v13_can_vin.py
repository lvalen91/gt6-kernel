#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-2.0-only
# V13 VIN check of CAN and CAN-box streams. A VIN on CAN is split over several frames, thus
# a search of single lines does not find it. This script joins the payload bytes per CAN ID
# (adapter logs "t - ID#DATA") and per CAN-box frame type (logcat "0x.. 0x.." byte lists),
# in time order, in 3 forms: all bytes, bytes 1..n of each frame (ISO-TP or index byte
# removed) and bytes 2..n. In each stream it searches:
#   a) any 4-character part of the public VIN characters 1-11 (FACTS.tsv F137)
#   b) any run of 11+ characters of the VIN alphabet with 2+ letters and 2+ digits
#   c) any 17-character VIN alphabet run with a valid ISO 3779 check digit
# Output: counts and masked forms only.
# Usage: python3 -I v13_can_vin.py <project root> <NUL list of publishable files> <out.tsv>
import os
import re
import sys
import collections

PROJ, LIST, OUT = sys.argv[1:4]
PREFIX = b'1C6JJTEG3LL'
PARTS = sorted({PREFIX[i:i + 4] for i in range(len(PREFIX) - 3)})
RX_ADAPTER = re.compile(rb'^\s*[0-9.]+\s+\S+\s+([0-9A-Fa-f]{3,8})#([0-9A-Fa-f]*)')
RX_CANDUMP = re.compile(rb'\b(?:v?can\d|slcan\d)\s+([0-9A-Fa-f]{3,8})\s+\[\d\]\s+((?:[0-9A-Fa-f]{2}\s?){0,8})')
RX_BOX = re.compile(rb'((?:0[xX][0-9A-Fa-f]{2}[ ,]+){4,}0[xX][0-9A-Fa-f]{2})')
VINCH = rb'[A-HJ-NPR-Z0-9]'
RX_RUN = re.compile(VINCH + rb'{11,}')
TR = {c: i for i, c in enumerate('0123456789')}
TR.update(dict(zip('ABCDEFGH', range(1, 9))))
TR.update(dict(zip('JKLMN', range(1, 6))))
TR.update({'P': 7, 'R': 9})
TR.update(dict(zip('STUVWXYZ', range(2, 10))))
W = [8, 7, 6, 5, 4, 3, 2, 10, 0, 9, 8, 7, 6, 5, 4, 3, 2]


def check_digit_ok(v):
    s = v.decode()
    try:
        tot = sum(TR[c] * w for c, w in zip(s, W))
    except KeyError:
        return False
    cd = tot % 11
    return s[8] == ('X' if cd == 10 else str(cd))


def scan_stream(b):
    res = collections.Counter()
    up = b.upper()
    for p in PARTS:
        res['prefix part'] += up.count(p)
    for m in RX_RUN.finditer(up):
        v = m.group(0)
        if sum(c.isalpha() for c in v.decode()) >= 2 and sum(c.isdigit() for c in v.decode()) >= 2:
            res['VIN-alphabet run 11+'] += 1
        for i in range(0, len(v) - 16):
            if check_digit_ok(v[i:i + 17]):
                res['17-char run with valid check digit'] += 1
    return res


def main():
    files = [f for f in open(LIST, 'rb').read().decode().split('\0') if f]
    rows = []
    tot = collections.Counter()
    nstreams = 0
    for rel in files:
        if rel.endswith('.java'):
            continue
        p = os.path.join(PROJ, rel)
        try:
            data = open(p, 'rb').read()
        except OSError:
            continue
        if b'#' not in data and b'0x' not in data.lower() and b'can' not in data:
            continue
        streams = collections.defaultdict(lambda: [bytearray(), bytearray(), bytearray()])
        for line in data.split(b'\n'):
            frames = []
            m = RX_ADAPTER.match(line)
            if m and len(m.group(2)) % 2 == 0:
                frames.append((b'id' + m.group(1).upper(), bytes.fromhex(m.group(2).decode())))
            m = RX_CANDUMP.search(line)
            if m:
                frames.append((b'id' + m.group(1).upper(), bytes.fromhex(m.group(2).replace(b' ', b'').decode())))
            for m in RX_BOX.finditer(line):
                bs = bytes(int(x, 16) for x in re.findall(rb'0[xX]([0-9A-Fa-f]{2})', m.group(1)))
                key = b'box' + bs[:4].hex().encode() if len(bs) >= 4 else b'box'
                frames.append((key[:9], bs))
            for key, bs in frames:
                s = streams[key]
                s[0] += bs
                s[1] += bs[1:]
                s[2] += bs[2:]
        if not streams:
            continue
        fc = collections.Counter()
        for key, forms in streams.items():
            nstreams += 1
            for b in forms:
                fc.update(scan_stream(bytes(b)))
                fc.update(scan_stream(bytes(b).replace(b'\x00', b'')))
        tot.update(fc)
        rows.append((rel, len(streams), fc['prefix part'], fc['VIN-alphabet run 11+'], fc['17-char run with valid check digit']))
    with open(OUT, 'w') as o:
        o.write('file\tstreams (CAN IDs and CAN-box frame types)\tVIN prefix 4-char parts\tVIN-alphabet runs 11+ (2+ letters, 2+ digits)\t17-char runs with valid check digit\n')
        for r in rows:
            o.write('%s\t%d\t%d\t%d\t%d\n' % r)
        o.write('TOTAL\t%d\t%d\t%d\t%d\n' % (nstreams, tot['prefix part'], tot['VIN-alphabet run 11+'], tot['17-char run with valid check digit']))
    print('files with streams', len(rows), 'streams', nstreams, dict(tot))


if __name__ == '__main__':
    main()
