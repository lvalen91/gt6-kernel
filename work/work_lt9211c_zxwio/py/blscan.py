import sys, struct, pickle; sys.path.insert(0,'.'); from kel import *
# build call graph: BL/B targets for whole .kernel segment, and ADRP+ADD address computations
base,o,s=SEGS[0]
# text end: limit to _etext
etext=base+s
n=(etext-base)//4
words=struct.unpack_from('<%dI'%n,data,o)
calls=[]  # (src,dst,kind)
adr=[]
for i,w in enumerate(words):
    top=w&0xfc000000
    if top==0x94000000 or top==0x14000000:
        imm=w&0x3ffffff
        if imm&0x2000000: imm-=0x4000000
        calls.append((base+i*4, base+i*4+imm*4, 'BL' if top==0x94000000 else 'B'))
    elif (w&0x9f000000)==0x90000000:  # ADRP
        rd_=w&31; immlo=(w>>29)&3; immhi=(w>>5)&0x7ffff
        imm=(immhi<<2)|immlo
        if imm&(1<<20): imm-=1<<21
        pc=base+i*4
        page=(pc&~0xfff)+(imm<<12)
        # look ahead up to 8 insns for ADD/LDR/STR using rd_
        for j in range(1,12):
            if i+j>=n: break
            w2=words[i+j]
            if (w2&0xffc00000)==0x91000000 and ((w2>>5)&31)==rd_:  # ADD imm
                adr.append((base+(i+j)*4, page+((w2>>10)&0xfff),'ADD')); break
            if (w2&0x3b400000)==0x39400000 and ((w2>>5)&31)==rd_: # LDR/STR (unsigned imm)
                size=(w2>>30)&3; 
                vr=(w2>>26)&1
                sc = size if not vr else size  # approx
                adr.append((base+(i+j)*4, page+(((w2>>10)&0xfff)<<sc),'LS')); break
pickle.dump((calls,adr),open('xref.pkl','wb'))
print(len(calls),len(adr),hex(etext))
