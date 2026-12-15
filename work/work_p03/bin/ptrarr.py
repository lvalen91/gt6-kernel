import sys,struct,runpy
sys.argv=[sys.argv[0]]+sys.argv[1:]
E,va,n=sys.argv[1],int(sys.argv[2],16),int(sys.argv[3])
d=open(E,'rb').read()
phoff=struct.unpack_from('<Q',d,0x20)[0]; phnum=struct.unpack_from('<H',d,0x38)[0]; phes=struct.unpack_from('<H',d,0x36)[0]
segs=[]
for i in range(phnum):
    t,fl,off,v,pa,fsz,msz,al=struct.unpack_from('<IIQQQQQQ',d,phoff+i*phes)
    if t==1: segs.append((v,off,fsz))
def v2o(x):
    for s,o,z in segs:
        if s<=x<s+z: return o+x-s
for i in range(n):
    p=struct.unpack_from('<Q',d,v2o(va+8*i))[0]
    s=''
    if p:
        o=v2o(p); s=d[o:d.index(b'\0',o)].decode('latin1') if o else '?'
    print('subtype 0x%02x\tptr_va 0x%x\tentry_va 0x%x\tentry_fileoff 0x%x\t%r'%(i,p,va+8*i,v2o(va+8*i),s))
