#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-2.0-only
"""Raw scans of the decoded CAN-box image (load address 0x08001000).

Usage: scan_bl_literals.py <fw_decoded.bin>
1. Counts Thumb-2 BL instructions (any halfword offset) that target
   0x08005140 (post, de-dup) and 0x08005238 (post), and the immediate
   of the nearest preceding "movs r0,#imm" / "movs r1,#imm" (7 halfwords).
2. Lists word-aligned literals that fall in peripheral ranges.
"""
import struct
import sys

BASE = 0x08001000
POST = (0x08005140, 0x08005238)
RANGES = (
    ('TIM2-7', 0x40000000, 0x40001800), ('EXTI', 0x40010400, 0x40010800),
    ('USART3', 0x40004800, 0x40004C00), ('I2C1/2', 0x40005400, 0x40005C00),
    ('SPI2/3', 0x40003800, 0x40004000), ('SPI1', 0x40013000, 0x40013400),
    ('TIM1', 0x40012C00, 0x40013000), ('DBGMCU', 0xE0042000, 0xE0042010),
    ('UID/FSIZE', 0x1FFFF7E0, 0x1FFFF800),
)


def bl_target(d, i):
    h1, h2 = struct.unpack_from('<HH', d, i)
    if (h1 & 0xF800) != 0xF000 or (h2 & 0xD000) != 0xD000:
        return None
    s = (h1 >> 10) & 1
    j1 = (h2 >> 13) & 1
    j2 = (h2 >> 11) & 1
    i1 = 1 - (j1 ^ s)
    i2 = 1 - (j2 ^ s)
    off = (s << 24) | (i1 << 23) | (i2 << 22) | ((h1 & 0x3FF) << 12) | ((h2 & 0x7FF) << 1)
    if s:
        off -= 1 << 25
    return BASE + i + 4 + off


def prev_movs(d, i, reg):
    for k in range(1, 8):
        h = struct.unpack_from('<H', d, i - 2 * k)[0]
        if (h & 0xFF00) == 0x2000 | (reg << 8):
            return h & 0xFF
    return None


def main():
    d = open(sys.argv[1], 'rb').read()
    cnt = {t: 0 for t in POST}
    q = {}
    ev = {}
    for i in range(0x150, len(d) - 4, 2):
        t = bl_target(d, i)
        if t in cnt:
            cnt[t] += 1
            r0 = prev_movs(d, i, 0)
            r1 = prev_movs(d, i, 1)
            q[r0] = q.get(r0, 0) + 1
            ev.setdefault((r0, r1), []).append(BASE + i)
    print('BL sites', {hex(k): v for k, v in cnt.items()}, 'total', sum(cnt.values()))
    print('r0 (queue) immediates', q)
    for key in sorted(ev, key=lambda x: (str(x[0]), str(x[1]))):
        print('q=%s ev=%s n=%d first=0x%08x' % (key[0], key[1], len(ev[key]), ev[key][0]))
    for name, lo, hi in RANGES:
        hits = ['0x%08x' % (BASE + i) for i in range(0, len(d) - 3, 4)
                if lo <= struct.unpack_from('<I', d, i)[0] < hi]
        print('literal', name, hits)
    print('string CV3688 offset', d.find(b'CV3688'))


if __name__ == '__main__':
    main()
