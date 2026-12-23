#!/usr/bin/env python3
"""Write the distinctive ASCII strings of the stock LinuxLoader PE, one per line.

Usage: ll_fmt_strings.py <LinuxLoader.efi> <out.txt>
Keeps runs of 16 or more printable characters with a space, and drops build paths.
"""
import re
import sys

d = open(sys.argv[1], 'rb').read()
out = []
for m in re.finditer(rb'[\x20-\x7e\t]{16,}', d):
    s = m.group().decode().strip()
    if ' ' not in s or s.startswith('/home') or '/home/' in s:
        continue
    if len(s) < 16:
        continue
    out.append(s)
seen = set()
with open(sys.argv[2], 'w') as f:
    for s in out:
        if s not in seen:
            seen.add(s)
            f.write(s + '\n')
print(len(seen), 'strings')
