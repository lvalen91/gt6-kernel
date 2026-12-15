import sys,struct,bisect
# usage: blscan.py ELF KALLSYMS sym1 [sym2..] -> BL/B call sites to each symbol, with containing function
E,K=sys.argv[1],sys.argv[2]; names=sys.argv[3:]
d=open(E,'rb').read()
phoff=struct.unpack_from('<Q',d,0x20)[0]; phnum=struct.unpack_from('<H',d,0x38)[0]; phes=struct.unpack_from('<H',d,0x36)[0]
segs=[]
for i in range(phnum):
    t,fl,off,v,pa,fsz,msz,al=struct.unpack_from('<IIQQQQQQ',d,phoff+i*phes)
    if t==1 and (fl&1): segs.append((v,off,fsz))
S=[];N=[];want={}
for l in open(K):
    p=l.split()
    if len(p)>=3:
        try: a=int(p[0],16)
        except: continue
        S.append(a);N.append(p[2])
        if p[2] in names: want[a]=p[2]
o=sorted(range(len(S)),key=lambda i:S[i]); S=[S[i] for i in o]; N=[N[i] for i in o]
def sym(x):
    i=bisect.bisect_right(S,x)-1; return '%s+0x%x'%(N[i],x-S[i])
for v,off,sz in segs:
    for i in range(0,sz-3,4):
        w=struct.unpack_from('<I',d,off+i)[0]
        if (w>>26) in (0x25,0x5):
            imm=w&0x3ffffff
            if imm&0x2000000: imm-=0x4000000
            t=(v+i+imm*4)&0xffffffffffffffff
            if t in want: print('%s\t0x%x\t%s'%(want[t],v+i,sym(v+i)))
