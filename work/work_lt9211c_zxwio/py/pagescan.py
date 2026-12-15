import sys,struct;sys.path.insert(0,'.');from kel import *
# usage: pagescan.py <target_va> ... : find ADRP to page + any ld/st/add with that low offset within 64 insns
targets=[int(x,16) for x in sys.argv[1:]]
base,o,s=SEGS[0]; n=s//4
words=struct.unpack_from('<%dI'%n,data,o)
pages={t&~0xfff for t in targets}
for i,w in enumerate(words):
    if (w&0x9f000000)!=0x90000000: continue
    rd_=w&31; immlo=(w>>29)&3; immhi=(w>>5)&0x7ffff
    imm=(immhi<<2)|immlo
    if imm&(1<<20): imm-=1<<21
    pc=base+i*4; page=(pc&~0xfff)+(imm<<12)
    if page not in pages: continue
    for j in range(1,64):
        if i+j>=n: break
        w2=words[i+j]
        if ((w2>>5)&31)!=rd_: continue
        cand=[]
        if (w2&0xff800000)==0x91000000: cand.append(((w2>>10)&0xfff,'ADD'))
        if (w2&0x3b000000)==0x39000000:
            size=(w2>>30)&3; cand.append((((w2>>10)&0xfff)<<size,'LDST%d'%(8<<size)))
        for offv,k in cand:
            if page+offv in targets: print(hex(base+(i+j)*4),sym(base+(i+j)*4),k,sym(page+offv))
