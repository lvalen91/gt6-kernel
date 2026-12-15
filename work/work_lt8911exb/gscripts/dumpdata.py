import sys,struct
elf=sys.argv[1]; d=open(elf,'rb').read()
SEGS=[(0xffffff8008080000,0x240,0x1c6e518),(0xffffff8009f51078,0x1c6e758,0x2aa188)]
def off(a):
    for va,o,sz in SEGS:
        if va<=a<va+sz: return o+a-va
# rela
import re
shoff=struct.unpack_from('<Q',d,0x28)[0]; shnum=struct.unpack_from('<H',d,0x3c)[0]
rel={}
for i in range(shnum):
    sh=d[shoff+i*64:shoff+i*64+64]
    typ=struct.unpack_from('<I',sh,4)[0]
    if typ==4:
        o=struct.unpack_from('<Q',sh,0x18)[0]; sz=struct.unpack_from('<Q',sh,0x20)[0]
        for j in range(0,sz,24):
            r_off,r_info,r_add=struct.unpack_from('<QQq',d,o+j)
            rel[r_off]=(r_info&0xffffffff,r_add&0xffffffffffffffff)
for spec in sys.argv[2:]:
    a,n=spec.split(':'); a=int(a,16); n=int(n,16)
    o=off(a); b=d[o:o+n]
    print('== %x len %x fileoff 0x%x'%(a,n,o))
    for k in range(0,n,16):
        print('%x: %s'%(a+k,' '.join('%02x'%x for x in b[k:k+16])))
    for k in range(0,n,8):
        if a+k in rel: print('  RELA @%x type=%d addend=%x'%(a+k,rel[a+k][0],rel[a+k][1]))
