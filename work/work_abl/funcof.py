#!/usr/bin/env python3
# For each search text, print the function (entry) whose decompiled body contains it, with line.
# Usage: funcof.py <decomp.c> text...
import sys
lines=open(sys.argv[1]).read().split('\n')
cur=None
for i,l in enumerate(lines):
    if l.startswith('// ==== FUNC'): cur=l.split('@ ')[1]
    for t in sys.argv[2:]:
        if t in l: print('%s\t%d\t%s'%(cur,i+1,t))
