#!/usr/bin/env python3
"""Usage: check_c.py RELPATH [RULESFILE] [LOGFILE]
Compares ORIGINAL and current re/RELPATH: code with all comments removed must be byte-identical,
and the number of comments must be the same. Prints changed comments.
RULESFILE (optional TSV: relpath<TAB>old_line<TAB>rule) gives the rule per changed comment.
LOGFILE (optional): appends change-log rows (file|line|comment|old|new|rule); newlines in comments shown as \\n."""
import sys,os
sys.path.insert(0,os.path.dirname(__file__)); from stelib import *
rel=sys.argv[1]
o=open(os.path.join(ORIG_ROOT,rel),encoding='utf-8',errors='surrogateescape').read()
n=open(os.path.join(RE_ROOT,rel),encoding='utf-8',errors='surrogateescape').read()
rc=0
if strip_c(o)!=strip_c(n): print('FAIL: stripped code differs'); rc=1
co,cn=comments(o),comments(n)
if len(co)!=len(cn): print(f'FAIL: comment count {len(co)} -> {len(cn)}'); rc=1
rules={}
if len(sys.argv)>2 and os.path.exists(sys.argv[2]):
    for l in open(sys.argv[2],encoding='utf-8'):
        p=l.rstrip('\n').split('\t')
        if len(p)>=3 and p[0]==rel: rules[p[1]]=p[2]
ch=[]
for (lo,a),(ln,b) in zip(co,cn):
    if a!=b:
        ch.append((lo,a,b))
        miss=missing_tokens(a,b)
        if miss: print(f'WARN L{lo}: tokens lost {dict(miss)}')
print(f'{rel}: comments={len(co)} changed={len(ch)} rc={rc}')
if len(sys.argv)>3 and rc==0:
    with open(sys.argv[3],'a',encoding='utf-8') as f:
        for lo,a,b in ch:
            e=lambda s:s.replace('\\','\\\\').replace('\t','\\t').replace('\n','\\n')
            f.write('\t'.join([rel,f'line {lo}','comment',e(a),e(b),rules.get(str(lo),'')])+'\n')
sys.exit(rc)
