import struct,sys
f=open(sys.argv[1],"rb").read()
TB=0xffffff8008080000; TO=0x240
start=int(sys.argv[2],16); end=int(sys.argv[3],16)
targets=[int(x,16) for x in sys.argv[4:]]
pages={t&~0xfff:t for t in targets}
hits=[]
for va in range(start,end,4):
    w=struct.unpack_from("<I",f,va-TB+TO)[0]
    if (w&0x9f000000)==0x90000000:
        rd=w&31; imm=((w>>29)&3)|(((w>>5)&0x7ffff)<<2)
        if imm&(1<<20): imm-=1<<21
        pg=(va&~0xfff)+(imm<<12)
        if pg in pages:
            # look ahead up to 8 insns for add/ldr using rd
            for k in range(1,9):
                w2=struct.unpack_from("<I",f,va+4*k-TB+TO)[0]
                if (w2&0xff800000)==0x91000000 and ((w2>>5)&31)==rd:
                    lo=(w2>>10)&0xfff; hits.append((hex(va),hex(pg+lo))); break
                if (w2&0x3b000000)==0x39000000 and ((w2>>5)&31)==rd:
                    sz=w2>>30; lo=((w2>>10)&0xfff)<<sz; hits.append((hex(va),hex(pg+lo),"ldst")); break
for h in hits: print(*h)
print("total page hits",len(hits))
