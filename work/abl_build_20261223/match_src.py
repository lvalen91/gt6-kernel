#!/usr/bin/env python3
"""Count how many stock LinuxLoader strings occur as C string literals in an edk2 tree.

Adjacent literals ("a" "b") are joined, as the C compiler does. Simple escapes are decoded.
Usage: match_src.py <strings.txt> <edk2_root> [missing_out.txt]
"""
import os
import re
import sys

LIT = re.compile(r'"((?:[^"\\\n]|\\.)*)"')
SEQ = re.compile(r'"(?:[^"\\\n]|\\.)*"(?:\s*"(?:[^"\\\n]|\\.)*")*')
ESC = {'n': '\n', 't': '\t', 'r': '\r', '"': '"', '\\': '\\', '0': '\0', "'": "'"}


def decode(s):
    return re.sub(r'\\(.)', lambda m: ESC.get(m.group(1), m.group(1)), s)


strings = [l.rstrip('\n') for l in open(sys.argv[1], encoding='utf-8')]
root = sys.argv[2]
lits = []
for sub in ('QcomModulePkg', 'EmbeddedPkg', 'MdePkg', 'MdeModulePkg', 'ArmPkg', 'IntelFrameworkModulePkg'):
    for dp, dn, fn in os.walk(os.path.join(root, sub)):
        for f in fn:
            if not f.endswith(('.c', '.h')):
                continue
            try:
                src = open(os.path.join(dp, f), encoding='latin-1').read()
            except OSError:
                continue
            for m in SEQ.finditer(src):
                lits.append(''.join(decode(x) for x in LIT.findall(m.group())))
text = '\0'.join(lits)
hit = 0
miss = []
for s in strings:
    if s in text:
        hit += 1
    else:
        miss.append(s)
print('%s: %d/%d strings found (%.1f%%)' % (root, hit, len(strings), 100.0 * hit / len(strings)))
if len(sys.argv) > 3:
    with open(sys.argv[3], 'w') as f:
        f.write('\n'.join(miss) + '\n')
