import sys,struct
d=open(sys.argv[1],'rb').read()
tg=set(int(x,16) for x in sys.argv[2:])
shoff=struct.unpack_from('<Q',d,0x28)[0]; shnum=struct.unpack_from('<H',d,0x3c)[0]
n=0
for i in range(shnum):
    sh=d[shoff+i*64:shoff+i*64+64]
    if struct.unpack_from('<I',sh,4)[0]==4:
        o=struct.unpack_from('<Q',sh,0x18)[0]; sz=struct.unpack_from('<Q',sh,0x20)[0]
        for j in range(0,sz,24):
            r_off,r_info,r_add=struct.unpack_from('<QQQ',d,o+j)
            if r_add in tg: print('RELA at %x -> %x'%(r_off,r_add)); n+=1
print('matches',n)
