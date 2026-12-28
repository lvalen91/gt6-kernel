#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-2.0-only
"""Resolve clock table entries of the stock 4.14 kernel through its RELA table.

Usage: clk_rela_lookup.py VMLINUX KALLSYMS TABLE INDEX [INDEX ...]
The arm64 relocatable kernel keeps the table pointers as R_AARCH64_RELATIVE
entries (r_offset, r_info 0x403, r_addend). The script finds the entry with
r_offset = TABLE + 8 * INDEX and prints the kallsyms symbol of r_addend.
"""
import bisect
import struct
import sys


def main():
    if len(sys.argv) < 5:
        sys.exit(__doc__)
    vml, ksyms, table = sys.argv[1], sys.argv[2], sys.argv[3]
    syms = []
    with open(ksyms, encoding="utf-8", errors="replace") as k:
        for line in k:
            p = line.split()
            if len(p) >= 3:
                syms.append((int(p[0], 16), p[2]))
    syms.sort()
    addrs = [a for a, _ in syms]
    tab = dict((n, a) for a, n in syms).get(table)
    if tab is None:
        sys.exit("table symbol not found")
    data = open(vml, "rb").read()
    for idx in sys.argv[4:]:
        i = int(idx, 0)
        key = struct.pack("<QQ", tab + 8 * i, 0x403)
        hits = []
        start = 0
        while True:
            off = data.find(key, start)
            if off < 0:
                break
            hits.append(off)
            start = off + 1
        if len(hits) != 1:
            print("%s[0x%x]\tRELA entries found: %d" % (table, i, len(hits)))
            continue
        addend, = struct.unpack_from("<Q", data, hits[0] + 16)
        j = bisect.bisect_right(addrs, addend) - 1
        print("%s[0x%x]\trela_file_off=0x%x\taddend=0x%x\t%s+0x%x" %
              (table, i, hits[0], addend, syms[j][1], addend - syms[j][0]))


if __name__ == "__main__":
    main()
