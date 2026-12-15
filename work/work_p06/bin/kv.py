# vmlinux helper: VA->fileoff, .rela.dyn RELATIVE map, kallsyms lookup, struct reads
import struct,bisect
E='/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs/vmlinux54.elf'
K='/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs/kallsyms_54.map'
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
S={};A=[];N=[]
for l in open(K):
    p=l.split()
    if len(p)>=3:
        try: a=int(p[0],16)
        except: continue
        S.setdefault(p[2],a); A.append(a); N.append(p[2])
o=sorted(range(len(A)),key=lambda i:A[i]); A=[A[i] for i in o]; N=[N[i] for i in o]
def sym(x):
    i=bisect.bisect_right(A,x)-1
    return '%s+0x%x'%(N[i],x-A[i]) if i>=0 else hex(x)
def u32(va): return struct.unpack_from('<I',d,v2o(va))[0]
def u64(va): return struct.unpack_from('<Q',d,v2o(va))[0]
def ptr(va):
    r=rel.get(va)
    return r if r is not None else u64(va)
def cstr(va):
    if not va: return None
    o=v2o(va)
    if o is None: return None
    return d[o:d.index(b'\0',o)].decode('latin1')
