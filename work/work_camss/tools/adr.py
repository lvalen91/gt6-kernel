# annotate adrp+add/ldr pairs with resolved addresses & strings
import sys,re; sys.path.insert(0,'<SCRATCH>/2fd545a1-7f73-4e65-82d6-7797578ac23e/scratchpad/re/work_camss/tools')
from vm import *
regs={}
for line in open(sys.argv[1]):
    line=line.rstrip()
    m=re.match(r'\s*([0-9a-f]+):\s+(\w+)\s*(.*)',line)
    note=''
    if m:
        a=int(m.group(1),16); op=m.group(2); args=m.group(3)
        if op=='adrp':
            r,t=re.match(r'(\w+), 0x([0-9a-f]+)',args).groups(); regs[r]=int(t,16)
        elif op=='add':
            mm=re.match(r'(\w+), (\w+), #0x([0-9a-f]+)',args)
            if mm and mm.group(2) in regs:
                v=regs[mm.group(2)]+int(mm.group(3),16); regs[mm.group(1)]=v
                s=cstr(v); note=' ; =%x %s %r'%(v,sym(v),s[:60] if s and s.isprintable() else '')
        elif op in('ldr','ldrb','ldrh','str'):
            mm=re.match(r'(\w+), \[(\w+), #0x([0-9a-f]+)\]',args)
            if mm and mm.group(2) in regs:
                v=regs[mm.group(2)]+int(mm.group(3),16); note=' ; [%x %s]'%(v,sym(v))
        elif op=='bl':
            mm=re.match(r'0x([0-9a-f]+)',args)
            if mm: note=' ; '+sym(int(mm.group(1),16))
    print(line+note)
