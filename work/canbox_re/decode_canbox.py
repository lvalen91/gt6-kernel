#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-2.0-only
"""Decode a GT6 CAN-box update file (simplecanupdate.bin).

The file stores each byte as (plain + 1) mod 256. The result is a raw
STM32F10x (connectivity line) application image for flash address
0x08001000 (vector table: 84 words, SP 0x20001BE8, reset 0x08001235).
"""
import sys

src, dst = sys.argv[1], sys.argv[2]
data = open(src, "rb").read()
open(dst, "wb").write(bytes((b - 1) & 0xFF for b in data))
