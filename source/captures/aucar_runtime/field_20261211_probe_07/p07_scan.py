import sys, struct
from capstone import *
f=open(sys.argv[1],'rb').read()
# program headers
e_phoff=struct.unpack_from('<Q',f,0x20)[0]; e_phnum=struct.unpack_from('<H',f,0x38)[0]
segs=[]
for i in range(e_phnum):
    t,fl,off,va,pa,fs,ms,al=struct.unpack_from('<IIQQQQQQ',f,e_phoff+i*56)
    if t==1: segs.append((va,off,fs,fl)); print('LOAD va=%#x off=%#x filesz=%#x flags=%d'%(va,off,fs,fl))
targets={int(x,16) for x in sys.argv[2:]}
md=Cs(CS_ARCH_ARM64,CS_MODE_ARM); md.detail=False
for va,off,fs,fl in segs:
    if not fl&1: continue
    code=f[off:off+fs]
    regs={}
    for i in range(0,len(code)-3,4):
        w=struct.unpack_from('<I',code,i)[0]; pc=va+i
        if (w&0x9f000000)==0x90000000: # adrp
            rd=w&31; imm=((w>>5)&0x7ffff)<<2|((w>>29)&3)
            if imm&(1<<20): imm-=1<<21
            regs[rd]=((pc&~0xfff)+(imm<<12),pc)
        elif (w&0xffc00000)==0x91000000: # add imm
            rd=w&31; rn=(w>>5)&31; imm=(w>>10)&0xfff
            if rn in regs and pc-regs[rn][1]<=32:
                a=regs[rn][0]+imm
                if a in targets: print('ref %#x at %#x (adrp %#x)'%(a,pc,regs[rn][1]))
        elif (w&0xfc000000)==0x94000000: # bl
            imm=w&0x3ffffff
            if imm&(1<<25): imm-=1<<26
            t=pc+imm*4
            if t in targets: print('bl %#x at %#x'%(t,pc))
        elif (w&0x9f000000)==0x10000000: # adr
            imm=((w>>5)&0x7ffff)<<2|((w>>29)&3)
            if imm&(1<<20): imm-=1<<21
            if pc+imm in targets: print('adr %#x at %#x'%(pc+imm,pc))
