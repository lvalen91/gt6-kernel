import sys,struct
# usage: relptr.py ELF VA N  -> resolves N qwords at VA using .rela.dyn RELATIVE addends, prints string at target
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
shoff=struct.unpack_from('<Q',d,0x28)[0]; shes,shnum,shstr=struct.unpack_from('<HHH',d,0x3a)
rel={}
for i in range(shnum):
    s=struct.unpack_from('<IIQQQQIIQQ',d,shoff+i*shes)
    if s[1]==4:
        for j in range(s[5]//24):
            ro,ri,ra=struct.unpack_from('<QQq',d,s[4]+24*j)
            if ri&0xffffffff==1027: rel[ro]=ra&0xffffffffffffffff
for i in range(n):
    a=va+8*i; p=rel.get(a)
    s=''
    if p:
        o=v2o(p); s=d[o:d.index(b'\0',o)].decode('latin1') if o is not None else '?'
    print('idx 0x%02x\tentry_va 0x%x\tentry_fileoff 0x%x\trela_target %s\t%r'%(i,a,v2o(a),hex(p) if p else 'none',s))
