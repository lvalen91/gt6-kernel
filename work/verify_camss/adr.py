import sys,re
sys.path.insert(0,'.')
from vr import *
regs={}
for line in open(sys.argv[1]):
    m=re.match(r'(\w+):\s+(\w+)\s+(.*)',line.strip())
    if not m: continue
    a,op,args=m.groups(); note=''
    if op=='adrp':
        r,v=args.split(',')[0],int(args.split(',')[1].split()[0],16); regs[r]=v
    elif op=='add' and '#' in args:
        p=[x.strip() for x in args.split(',')]
        if p[1] in regs:
            v=regs[p[1]]+int(p[2].lstrip('#').split()[0],16 if '0x' in p[2] else 10); note=hex(v)
            try:
                s=rd(v,40).split(b'\0')[0]
                if s and all(32<=c<127 for c in s): note+=' "'+s.decode()+'"'
            except: pass
            regs[p[0]]=v
    print(line.rstrip(), ('   ; '+note) if note else '')
