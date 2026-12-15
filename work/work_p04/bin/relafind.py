import sys,struct
# usage: relafind.py ELF LO_hex HI_hex -> RELA entries whose addend is in [LO,HI)
d=open(sys.argv[1],'rb').read(); lo,hi=int(sys.argv[2],16),int(sys.argv[3],16)
shoff=struct.unpack_from('<Q',d,0x28)[0]; shes,shnum,shstr=struct.unpack_from('<HHH',d,0x3a)
for i in range(shnum):
    s=struct.unpack_from('<IIQQQQIIQQ',d,shoff+i*shes)
    if s[1]==4: ro,rs=s[4],s[5]
for k in range(0,rs,24):
    off,info,add=struct.unpack_from('<QQQ',d,ro+k)
    if lo<=add<hi: print('rela at 0x%x type %d addend 0x%x'%(off,info&0xffffffff,add))
print('done')
