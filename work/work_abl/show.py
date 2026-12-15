#!/usr/bin/env python3
# Print the decompiled C of functions by address. Usage: show.py <decomp.c> addr...
import sys
lines=open(sys.argv[1]).read().split('\n')
idx=[(i,l) for i,l in enumerate(lines) if l.startswith('// ==== FUNC')]
for a in sys.argv[2:]:
    a=a.lower().rjust(8,'0')
    for k,(i,l) in enumerate(idx):
        if l.endswith('@ '+a):
            end=idx[k+1][0] if k+1<len(idx) else len(lines)
            for j in range(i,end):
                s=lines[j]
                if s.strip()=='' : continue
                print('%d:%s'%(j+1,s))
