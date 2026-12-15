import sys,struct,bisect
# usage: adrpscan.py ELF KALLSYMS PAGE_hex LO_hex HI_hex -> code sites (adrp PAGE + add/ldr imm within 4 insns) whose target is in [LO,HI)
E,K=sys.argv[1],sys.argv[2]; page,lo,hi=(int(x,16) for x in sys.argv[3:6])
d=open(E,'rb').read()
base=0xffffff8008080000; off=0x240; size=0x1c6e518
syms=[];names=[]
for l in open(K):
    p=l.split()
    if len(p)>=3 and p[1] in 'tT': syms.append(int(p[0],16)); names.append(p[2])
o=sorted(range(len(syms)),key=lambda i:syms[i]); syms=[syms[i] for i in o]; names=[names[i] for i in o]
def sym(x):
    i=bisect.bisect_right(syms,x)-1; return '%s+0x%x'%(names[i],x-syms[i])
words=struct.unpack_from('<%dI'%(size//4),d,off)
for i,w in enumerate(words):
    if (w&0x9f000000)!=0x90000000: continue
    pc=base+i*4
    imm=((w>>29)&3)|(((w>>5)&0x7ffff)<<2)
    if imm&(1<<20): imm-=1<<21
    tgt=((pc&~0xfff)+(imm<<12))&0xffffffffffffffff
    if tgt!=page: continue
    rd=w&31
    for j in range(1,6):
        if i+j>=len(words): break
        v=words[i+j]
        if (v&0xffc00000)==0x91000000 and ((v>>5)&31)==rd:  # add imm 64
            t=tgt+((v>>10)&0xfff)
            if lo<=t<hi: print('%x %s add -> %x'%(pc,sym(pc),t))
            break
        if (v&0x3b000000)==0x39000000 and ((v>>5)&31)==rd:  # ldr/str unsigned imm
            sz=(v>>30)&3; t=tgt+(((v>>10)&0xfff)<<sz)
            if lo<=t<hi: print('%x %s ldst -> %x'%(pc,sym(pc),t))
            break
