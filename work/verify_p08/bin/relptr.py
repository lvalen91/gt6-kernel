import sys,struct
f=sys.argv[1]; d=open(f,'rb').read()
# section headers
shoff=struct.unpack_from('<Q',d,0x28)[0]; shentsize,shnum,shstrndx=struct.unpack_from('<HHH',d,0x3a)
secs=[struct.unpack_from('<IIQQQQIIQQ',d,shoff+i*shentsize) for i in range(shnum)]
strt=secs[shstrndx]; nm=lambda o:d[strt[4]+o:d.index(b'\0',strt[4]+o)].decode()
rela=[s for s in secs if nm(s[0])=='.rela.dyn'][0]
rel={}
for i in range(rela[5]//24):
    o,inf,a=struct.unpack_from('<QQq',d,rela[4]+24*i)
    if inf&0xffffffff==1027: rel[o]=a&0xffffffffffffffff
syms={}
for l in open(sys.argv[2]):
    p=l.split()
    if len(p)>=3: syms.setdefault(int(p[0],16),p[2])
def v2o(va):
    for s in secs:
        if s[1]==1 and s[3]<=va<s[3]+s[5]: return va-s[3]+s[4]
base=int(sys.argv[3],16)
for idx in sys.argv[4:]:
    i=int(idx,0); va=base+8*i; raw=struct.unpack_from('<Q',d,v2o(va))[0]
    tgt=rel.get(va); print(f'index {idx}: slot va {va:#x} file raw {raw:#x} RELATIVE addend {tgt:#x} -> {syms.get(tgt)}' if tgt else f'index {idx}: slot {va:#x} raw {raw:#x} no reloc')
