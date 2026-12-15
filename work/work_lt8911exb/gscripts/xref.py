import sys, struct, bisect
elf=sys.argv[1]; ksyms=sys.argv[2]; tg=[int(x,16) for x in sys.argv[3:]]
d=open(elf,'rb').read()
VA,OFF,SZ=0xffffff8008080000,0x240,0x1c6e518
code=d[OFF:OFF+SZ]
syms=[]
for l in open(ksyms):
    p=l.split()
    if len(p)>=3 and p[1] in 'tTwW': syms.append((int(p[0],16),p[2]))
syms.sort(); sa=[s[0] for s in syms]
def fn(a):
    i=bisect.bisect_right(sa,a)-1
    return '%s+0x%x'%(syms[i][1],a-syms[i][0]) if i>=0 else '?'
n=len(code)//4
words=struct.unpack('<%dI'%n,code[:n*4])
tset=set(tg); pages={t&~0xfff:t for t in tg}
for i,w in enumerate(words):
    a=VA+i*4
    if (w>>26)&0x1f==0b00101:
        imm=w&0x3ffffff
        if imm&0x2000000: imm-=0x4000000
        t=a+imm*4
        if t in tset: print('%x %s %s -> %x'%(a,fn(a),'bl' if w>>31 else 'b',t))
    if (w&0x9f000000)==0x90000000:
        rd=w&0x1f
        immlo=(w>>29)&3; immhi=(w>>5)&0x7ffff
        imm=(immhi<<2)|immlo
        if imm&0x100000: imm-=0x200000
        pg=(a&~0xfff)+(imm<<12)
        for t in tg:
            if pg==(t&~0xfff):
                lo=t&0xfff
                for j in range(1,12):
                    if i+j>=n: break
                    w2=words[i+j]
                    rn=(w2>>5)&0x1f
                    if rn!=rd: continue
                    # add imm
                    if (w2&0xff800000)==0x91000000 or (w2&0xff800000)==0x11000000:
                        if ((w2>>10)&0xfff)==lo: print('%x %s adrp+add -> %x'%(a,fn(a),t)); break
                    # ldr/str unsigned imm
                    if (w2&0x3b000000)==0x39000000:
                        size=(w2>>30)&3; im=(w2>>10)&0xfff
                        if (w2>>26)&1: pass
                        if im<<size==lo: print('%x %s ldst -> %x (insn %x)'%(a,fn(a),t,VA+(i+j)*4)); break
