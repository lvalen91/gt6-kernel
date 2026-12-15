import sys,array
sys.path.insert(0,sys.argv[1]); import vm
names=sys.argv[2].split(',')
tg={}
for n in names:
    a=int(n,16) if n.startswith("0x") else vm.addr(n)
    if a: tg[a]=n
pages=set(a&~0xfff for a in tg)
base,o,sz=vm.secs[0]
words=array.array('I'); words.frombytes(vm.data[o:o+sz//4*4])
def lsimm(w):
    # LDR/STR unsigned immediate
    if (w & 0x3b000000)==0x39000000:
        size=w>>30; imm=(w>>10)&0xfff
        if (w>>26)&1: # SIMD
            return None
        return (w>>5)&31, imm<<size
    return None
for i,w in enumerate(words):
    if (w & 0x9f000000)==0x90000000:
        rd=w&31; immlo=(w>>29)&3; immhi=(w>>5)&0x7ffff
        imm=(immhi<<2)|immlo
        if imm&(1<<20): imm-=1<<21
        pc=base+i*4; page=(pc&~0xfff)+(imm<<12)
        if page not in pages: continue
        for j in range(i+1,min(i+12,len(words))):
            x=words[j]; t=None
            if (x & 0x9f000000)==0x90000000 and (x&31)==rd: break
            if (x & 0xff800000)==0x91000000 and ((x>>5)&31)==rd:  # add imm 64
                sh=(x>>22)&1; t=page+(((x>>10)&0xfff)<<(12*sh))
            else:
                r=lsimm(x)
                if r and r[0]==rd: t=page+r[1]
            if t is not None:
                for a,n in tg.items():
                    if a<=t<a+8:
                        print("%x\t%s\t%s+%d"%(base+j*4,vm.sym(base+j*4),n,t-a))
            isstore = (x & 0x3b400000)==0x39000000
            if (x&31)==rd and not isstore: break
