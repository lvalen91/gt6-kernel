import sys,array,subprocess
sys.path.insert(0,'.')
from elf import *
va,off,fs,ms=segs[0]
W=array.array('I',B[off:off+fs-fs%4])
PAGE=0xffffff800a11e000; LO,HI=0xffffff800a11e948,0xffffff800a11edce
nadrp=0; tg={}; adr=0
for i,w in enumerate(W):
    pc=va+4*i
    if (w&0x9f000000)==0x90000000:
        immlo=(w>>29)&3; immhi=(w>>5)&0x7ffff; imm=(immhi<<2)|immlo
        if imm&(1<<20): imm-=1<<21
        t=((pc&~0xfff)+(imm<<12))&0xffffffffffffffff
        if t!=PAGE: continue
        nadrp+=1; rd_=w&31; found=None
        for j in range(1,65):
            if i+j>=len(W): break
            x=W[i+j]
            # ADD imm 64-bit
            if (x&0xffc00000)==0x91000000 and ((x>>5)&31)==rd_:
                found=('add',PAGE+((x>>10)&0xfff)); break
            # LDR/STR unsigned imm (size bits 31:30), opc 01/00, V=0 or 1
            if (x&0x3b000000)==0x39000000 and ((x>>5)&31)==rd_:
                sz=x>>30; found=('ldst',PAGE+(((x>>10)&0xfff)<<sz)); break
            # LDP/STP signed offset
            if (x&0x3bc00000)in(0x29000000,0x29400000) and ((x>>5)&31)==rd_:
                opc=x>>30; sc=2 if opc==0 else 3; im=(x>>15)&0x7f
                if im&0x40: im-=0x80
                found=('ldp',PAGE+(im<<sc)); break
        tg.setdefault(found,[]).append(hex(pc))
    elif (w&0x9f000000)==0x10000000:
        immlo=(w>>29)&3; immhi=(w>>5)&0x7ffff; imm=(immhi<<2)|immlo
        if imm&(1<<20): imm-=1<<21
        t=(pc+imm)&0xffffffffffffffff
        if LO<=t<HI: adr+=1; print('ADR hit',hex(pc),hex(t))
print('ADRP to page',hex(PAGE),':',nadrp)
for k,v in sorted(tg.items(),key=lambda kv:str(kv[0])):
    inr = k and LO<=k[1]<HI
    print(k[0] if k else None, hex(k[1]) if k else '-', len(v), 'IN_DAT_RANGE' if inr else '', v[:3])
print('ADR hits in range:',adr)
