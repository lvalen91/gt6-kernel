import sys,struct,bisect
# usage: adrpscan2.py ELF KALLSYMS PAGE_hex LO_hex HI_hex [WINDOW]
# For each ADRP to PAGE, scan the next WINDOW insns (default 64) for ADD-imm / LDR/STR-unsigned-imm (any size, incl. pair LDP/STP and LDUR/STUR)
# whose base register = ADRP Rd, until Rd is redefined by another ADRP. Prints targets in [LO,HI). Over-reports, never under-reports within WINDOW.
E,K=sys.argv[1],sys.argv[2]; page,lo,hi=(int(x,16) for x in sys.argv[3:6]); W=int(sys.argv[6]) if len(sys.argv)>6 else 64
d=open(E,'rb').read(); base=0xffffff8008080000; off=0x240; size=0x1c6e518
syms=[];names=[]
for l in open(K):
    p=l.split()
    if len(p)>=3 and p[1] in 'tT': syms.append(int(p[0],16)); names.append(p[2])
o=sorted(range(len(syms)),key=lambda i:syms[i]); syms=[syms[i] for i in o]; names=[names[i] for i in o]
def sym(x):
    i=bisect.bisect_right(syms,x)-1; return '%s+0x%x'%(names[i],x-syms[i])
words=struct.unpack_from('<%dI'%(size//4),d,off)
n_adrp=0
for i,w in enumerate(words):
    if (w&0x9f000000)!=0x90000000: continue
    pc=base+i*4
    imm=((w>>29)&3)|(((w>>5)&0x7ffff)<<2)
    if imm&(1<<20): imm-=1<<21
    tgt=((pc&~0xfff)+(imm<<12))&0xffffffffffffffff
    if tgt!=page: continue
    n_adrp+=1; rd=w&31
    for j in range(1,W+1):
        if i+j>=len(words): break
        v=words[i+j]
        if (v&0x9f000000)==0x90000000 and (v&31)==rd: break
        rn=(v>>5)&31
        if rn!=rd: continue
        t=None
        if (v&0xffc00000)==0x91000000: t=tgt+((v>>10)&0xfff)                    # add x imm
        elif (v&0x3b000000)==0x39000000: t=tgt+(((v>>10)&0xfff)<<((v>>30)&3))   # ldr/str uimm
        elif (v&0x3b200c00)==0x38000000: s=(v>>12)&0x1ff; s=s-512 if s&256 else s; t=tgt+s  # ldur/stur
        elif (v&0x3a000000)==0x28000000: s=(v>>15)&0x7f; s=s-128 if s&64 else s; t=tgt+s*(8 if v>>31 else 4)  # ldp/stp
        if t is not None and lo<=t<hi: print('%x %s -> %x (insn at %x)'%(pc,sym(pc),t,pc+4*j))
print('adrp_to_page',n_adrp)
