import sys,struct,bisect
# usage: blscan.py ELF KALLSYMS TARGET_hex... -> all BL/B call sites in .kernel to each target
E,K=sys.argv[1],sys.argv[2]; T=set(int(x,16) for x in sys.argv[3:])
d=open(E,'rb').read(); base=0xffffff8008080000; off=0x240; size=0x1c6e518
syms=[];names=[]
for l in open(K):
    p=l.split()
    if len(p)>=3 and p[1] in 'tT': syms.append(int(p[0],16)); names.append(p[2])
o=sorted(range(len(syms)),key=lambda i:syms[i]); syms=[syms[i] for i in o]; names=[names[i] for i in o]
def sym(x):
    i=bisect.bisect_right(syms,x)-1; return '%s+0x%x'%(names[i],x-syms[i])
words=struct.unpack_from('<%dI'%(size//4),d,off)
for i,w in enumerate(words):
    if (w&0x7c000000)!=0x14000000: continue
    imm=w&0x3ffffff
    if imm&(1<<25): imm-=1<<26
    pc=base+i*4; t=(pc+imm*4)&0xffffffffffffffff
    if t in T: print('%x %s %s -> %s'%(pc,sym(pc),'bl' if w>>31 else 'b',sym(t)))
