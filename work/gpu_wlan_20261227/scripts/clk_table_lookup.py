#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-2.0-only
"""Resolve entries of a clock pointer table in the stock 4.14 vmlinux.

Usage: clk_table_lookup.py VMLINUX KALLSYMS TABLE INDEX [INDEX ...]
Reads the 8-byte pointer at TABLE + 8 * INDEX (ELF64 LE, PT_LOAD mapping)
and prints the kallsyms symbol that holds the pointed-to address.
"""
import bisect
import struct
import sys


def load_segments(f):
    f.seek(0)
    eh = f.read(64)
    if eh[:4] != b"\x7fELF" or eh[4] != 2 or eh[5] != 1:
        sys.exit("not an ELF64 little-endian file")
    phoff, = struct.unpack_from("<Q", eh, 0x20)
    phentsize, phnum = struct.unpack_from("<HH", eh, 0x36)
    segs = []
    for i in range(phnum):
        f.seek(phoff + i * phentsize)
        ph = f.read(phentsize)
        p_type, _, p_offset, p_vaddr, _, p_filesz = struct.unpack_from("<IIQQQQ", ph, 0)
        if p_type == 1:
            segs.append((p_vaddr, p_offset, p_filesz))
    return segs


def va_to_off(segs, va):
    for vaddr, off, size in segs:
        if vaddr <= va < vaddr + size:
            return off + va - vaddr
    return None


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
    with open(vml, "rb") as f:
        segs = load_segments(f)
        for idx in sys.argv[4:]:
            i = int(idx, 0)
            off = va_to_off(segs, tab + 8 * i)
            if off is None:
                print("%s[0x%x]\tUNMAPPED" % (table, i))
                continue
            f.seek(off)
            ptr, = struct.unpack("<Q", f.read(8))
            j = bisect.bisect_right(addrs, ptr) - 1
            name = syms[j][1] if j >= 0 and ptr else "NULL"
            delta = ptr - syms[j][0] if j >= 0 and ptr else 0
            print("%s[0x%x]\tptr=0x%x\t%s+0x%x\tfile_off=0x%x" % (table, i, ptr, name, delta, off))


if __name__ == "__main__":
    main()
