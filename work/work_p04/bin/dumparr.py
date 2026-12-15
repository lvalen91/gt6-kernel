import sys,struct
# usage: dumparr.py ELF  -> dumps gt9xx config arrays (VA ranges from kallsyms) as hex, and checks .rela.dyn targets inside
E=sys.argv[1]
d=open(E,'rb').read()
phoff=struct.unpack_from('<Q',d,0x20)[0]; phnum=struct.unpack_from('<H',d,0x38)[0]
segs=[]
for i in range(phnum):
    t,fl,off,v,pa,fsz,msz,al=struct.unpack_from('<IIQQQQQQ',d,phoff+i*56)
    if t==1 and fsz: segs.append((v,off,fsz))
def rd(va,n):
    for s,o,z in segs:
        if s<=va<s+z: return d[o+va-s:o+va-s+n]
arr=[('gtp_dat_gt11',0xffffff800a11e948,0xffffff800a11ea02),('gtp_dat_8_9',0xffffff800a11ea02,0xffffff800a11eabc),('gtp_dat_8_9_1',0xffffff800a11eabc,0xffffff800a11eb76),('gtp_dat_9_7',0xffffff800a11eb76,0xffffff800a11ec30),('gtp_dat_10_1',0xffffff800a11ec30,0xffffff800a11ecea),('gtp_dat_7',0xffffff800a11ecea,0xffffff800a11edce),('config',0xffffff800a11edce,0xffffff800a11eec0),('TmpValue',0xffffff800a11eec0,0xffffff800a11eec8)]
# rela check
shoff=struct.unpack_from('<Q',d,0x28)[0]; shes,shnum,shstr=struct.unpack_from('<HHH',d,0x3a)
for i in range(shnum):
    s=struct.unpack_from('<IIQQQQIIQQ',d,shoff+i*shes)
    if s[1]==4: ro,rs=s[4],s[5]
hits=[]
for k in range(0,rs,24):
    off,info,add=struct.unpack_from('<QQq',d,ro+k)
    if 0xffffff800a11e948<=off<0xffffff800a11eec8: hits.append((hex(off),info&0xffffffff,hex(add&0xffffffffffffffff)))
print('rela targets in range:',hits)
for n,a,b in arr:
    x=rd(a,b-a)
    print('%s va=0x%x len=%d nonzero=%d'%(n,a,b-a,sum(1 for c in x if c)))
    for i in range(0,len(x),16): print('  +%03x: %s'%(i,' '.join('%02x'%c for c in x[i:i+16])))
