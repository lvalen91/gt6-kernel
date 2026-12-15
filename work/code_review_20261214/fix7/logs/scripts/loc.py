import re,os
from load import *
P='/Volumes/stuff/projects/GT6-Kernel/'
_cache={}
def lines(f):
    if f not in _cache:
        _cache[f]=open(P+f,newline='',encoding='utf-8').read().split('\n')
    return _cache[f]
def lineno(r):
    row=r['row']
    if r['src'] in('re_changes.tsv','residual_changes.tsv'):
        m=re.match(r'L(\d+)\b',row)
    elif r['src']=='platform_changes.tsv':
        m=re.search(r'\(line (\d+)\)',row)
    else:
        m=re.search(r'-> row (\d+)',row)
    return int(m.group(1)) if m else None
def locate(r):
    """Return (status, line_no, col_idx, cell). status: OK-CELL (cell==new), OK-FRAG (new occurs once in cell), or a problem text."""
    f=r['file']
    if not os.path.isfile(P+f): return ('NO FILE',None,None,None)
    L=lines(f); n=lineno(r)
    if n is None or n>len(L): return ('NO LINE',n,None,None)
    hdr=L[0].split('\t'); cells=L[n-1].split('\t')
    col=r['col']
    cand=[i for i,h in enumerate(hdr) if h==col]
    if not cand:
        m=re.match(r'C(\d+) ',col)
        if m: cand=[int(m.group(1))-1]
    if not cand: cand=[i for i,h in enumerate(hdr) if h.startswith(col) or col.startswith(h)]
    if len(cand)!=1: 
        # fall back: search all cells
        hit=[i for i,c in enumerate(cells) if r['new'] in c]
        if len(hit)==1: cand=hit
        else: return ('NO COLUMN %r hdr=%r hits=%r'%(col,hdr,hit),n,None,None)
    i=cand[0]
    if i>=len(cells): return ('SHORT ROW',n,i,None)
    c=cells[i]
    if c==r['new']: return ('OK-CELL',n,i,c)
    k=c.count(r['new'])
    if k==1: return ('OK-FRAG',n,i,c)
    if k>1: return ('NEW TEXT %d TIMES IN CELL'%k,n,i,c)
    if r['old'] in c: return ('CELL HAS OLD TEXT',n,i,c)
    return ('NEW TEXT NOT IN CELL',n,i,c)
