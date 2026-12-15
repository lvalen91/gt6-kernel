#!/usr/bin/env python3
import sys,os,glob,subprocess,collections
sys.path.insert(0,os.path.dirname(__file__)); from stelib import *
T='/Volumes/stuff/projects/GT6-Kernel/work/ste_audit/tmp_re'
files=open(T+'/filelist.txt').read().split()
rc1=rc3=0; out=[]
# (1) C/H
for f in files:
    if f.endswith(('.c','.h')):
        o=open(ORIG_ROOT+'/'+f,errors='surrogateescape').read(); n=open(RE_ROOT+'/'+f,errors='surrogateescape').read()
        ok=strip_c(o)==strip_c(n) and len(comments(o))==len(comments(n))
        ch=sum(a!=b for (_,a),(_,b) in zip(comments(o),comments(n)))
        out.append(f'CHECK1\t{f}\t{"PASS" if ok else "FAIL"}\tcomments_changed={ch}'); rc1|=not ok
# (3) TSV
for f in files:
    if f.endswith('.tsv'):
        o=open(ORIG_ROOT+'/'+f,encoding='utf-8').read(); n=open(RE_ROOT+'/'+f,encoding='utf-8').read()
        ol,nl=o.split('\n'),n.split('\n')
        shape=len(ol)==len(nl) and all(a.count('\t')==b.count('\t') for a,b in zip(ol,nl)) and ol[0]==nl[0]
        ids=all(a.split('\t')[0]==b.split('\t')[0] for a,b in zip(ol,nl))
        miss=+(tokens(o)-tokens(n))
        cells=sum(x!=y for a,b in zip(ol,nl) for x,y in zip(a.split('\t'),b.split('\t')))
        ok=shape and ids and not miss
        out.append(f'CHECK3\t{f}\t{"PASS" if ok else "FAIL"}\trows={len(ol)-(ol[-1]=="")} shape={shape} ids={ids} lost_tokens={len(miss)} cells_changed={cells}'+(f' {dict(list(miss.items())[:5])}' if miss else ''))
        rc3|=not ok
print('\n'.join(out)); print(f'RC1={int(rc1)} RC3={int(rc3)}')
sys.exit(1 if rc1 or rc3 else 0)
