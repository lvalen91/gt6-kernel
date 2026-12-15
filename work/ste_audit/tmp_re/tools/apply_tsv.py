#!/usr/bin/env python3
"""Usage: apply_tsv.py MAPFILE LOGFILE
MAPFILE: TSV, no header, columns: relpath <TAB> old_cell <TAB> new_cell <TAB> rule
 - relpath is relative to re/ (example: kernel/pr2000/spec_registers.tsv)
 - old_cell must equal a full cell of the ORIGINAL file exactly; every non-header cell with that text is replaced.
 - optional 5th column: column name -> replace only in that column.
Always rebuilds each mapped file from the ORIGINAL copy (safe to rerun).
Rejects an entry if a protected token (hex, number, path, file:line, label, quoted string, identifier) of old is missing in new.
Writes the change log rows (file|row id or line|column|old|new|rule) to LOGFILE (overwrites)."""
import sys,os,collections
sys.path.insert(0,os.path.dirname(__file__)); from stelib import *
mp,logf=sys.argv[1],sys.argv[2]
bym=collections.defaultdict(list); bad=0
for ln,l in enumerate(open(mp,encoding='utf-8').read().split('\n'),1):
    if not l.strip(): continue
    p=l.split('\t')
    if len(p) not in (4,5): print(f'MAP L{ln}: need 4 or 5 columns, got {len(p)}'); bad+=1; continue
    rel,old,new,rule=p[:4]; col=p[4] if len(p)==5 else None
    if '\t' in new or '\n' in new: print(f'MAP L{ln}: tab/newline in new'); bad+=1; continue
    miss=missing_tokens(old,new)
    if miss: print(f'MAP L{ln}: REJECT, tokens lost: {dict(miss)}  | {old[:120]}'); bad+=1; continue
    bym[rel].append((old,new,rule,col,ln))
log=[]
for rel,ents in bym.items():
    src=open(os.path.join(ORIG_ROOT,rel),encoding='utf-8').read()
    lines=src.split('\n'); hdr=lines[0].split('\t'); used=set()
    for i in range(1,len(lines)):
        if lines[i]=='' : continue
        cells=lines[i].split('\t')
        for j,c in enumerate(cells):
            cn=hdr[j] if j<len(hdr) else str(j)
            for old,new,rule,col,ln in ents:
                if c==old and (col is None or col==cn) and old!=new:
                    cells[j]=new; used.add(ln)
                    log.append((rel,f'L{i+1} ({cells[0]})',cn,old,new,rule)); break
        lines[i]='\t'.join(cells)
    for old,new,rule,col,ln in ents:
        if ln not in used and old!=new: print(f'MAP L{ln}: NO MATCH in {rel}: {old[:120]}'); bad+=1
    open(os.path.join(RE_ROOT,rel),'w',encoding='utf-8').write('\n'.join(lines))
with open(logf,'w',encoding='utf-8') as f:
    for r in log: f.write('\t'.join(r)+'\n')
print(f'applied {len(log)} cell changes in {len(bym)} files; problems={bad}')
sys.exit(1 if bad else 0)
