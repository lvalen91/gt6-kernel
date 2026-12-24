#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-2.0-only
"""Re-implement the scatter-load RW decompressor at 0x0800118c of the CAN-box image.

Usage: decompress_rw.py <fw_decoded.bin> <out.bin>
The scatter table at 0x0800c3c4 gives: src 0x0800c3e4, dst 0x20000000, len 0x7e4.
The code follows the Thumb-2 instructions at 0x0800118c..0x080011ee one to one.
"""
import struct
import sys

BASE = 0x08001000


def decompress(d, src, length):
    out = bytearray()
    p = src - BASE

    def nb():
        nonlocal p
        b = d[p]
        p += 1
        return b

    r3 = nb()
    while True:
        r4 = r3 & 3
        if r4 == 0:
            r4 = nb()
        r5 = r3 >> 4
        if r5 == 0:
            r5 = nb()
        for _ in range(r4 - 1):
            out.append(nb())
        if r5 != 0:
            off = nb()
            hi = r3 & 0xC
            src_i = len(out) - off
            if hi == 0xC:
                src_i -= nb() << 8
            else:
                src_i -= hi << 6
            for _ in range(r5 + 2):
                out.append(out[src_i])
                src_i += 1
        if len(out) >= length:
            return bytes(out[:length])
        r3 = nb()


def main():
    d = open(sys.argv[1], 'rb').read()
    src, dst, ln = struct.unpack_from('<3I', d, 0x0800C3C4 - BASE)
    out = decompress(d, src, ln)
    open(sys.argv[2], 'wb').write(out)
    print('src 0x%08x dst 0x%08x len 0x%x' % (src, dst, ln))


if __name__ == '__main__':
    main()
