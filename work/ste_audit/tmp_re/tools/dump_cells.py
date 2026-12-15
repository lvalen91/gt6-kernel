#!/usr/bin/env python3
"""Usage: dump_cells.py RELPATH [--all]
Print the unique prose cells of the ORIGINAL TSV (header excluded) as:
count<TAB>colname<TAB>lint-issues<TAB>cell
Only cells with >=3 words are printed (use --all for every cell)."""
import sys,re,collections,os
sys.path.insert(0,os.path.dirname(__file__)); from stelib import *
rel=sys.argv[1]; allc='--all' in sys.argv
lines=open(os.path.join(ORIG_ROOT,rel),encoding='utf-8').read().split('\n')
hdr=lines[0].split('\t'); seen=collections.OrderedDict()
for l in lines[1:]:
    for j,c in enumerate(l.split('\t')):
        if allc or len(re.findall(r'\b[A-Za-z]{2,}\b',c))>=3:
            k=(hdr[j] if j<len(hdr) else str(j),c); seen[k]=seen.get(k,0)+1
for (h,c),n in seen.items(): print(f"{n}\t{h}\t{','.join(lint(c))}\t{c}")
