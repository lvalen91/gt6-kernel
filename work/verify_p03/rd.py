import struct,sys
V='/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs/vmlinux54.elf'
d=open(V,'rb').read()
e_shoff,=struct.unpack_from('<Q',d,0x28); e_shentsize,e_shnum,e_shstrndx=struct.unpack_from('<HHH',d,0x3a)
secs=[]
for i in range(e_shnum):
    nm,ty,fl,addr,off,sz=struct.unpack_from('<IIQQQQ',d,e_shoff+i*e_shentsize)
    secs.append((nm,ty,addr,off,sz))
strt=secs[e_shstrndx][3]
def name(n): return d[strt+n:d.index(b'\0',strt+n)].decode()
def rd(va,n):
    for nm,ty,addr,off,sz in secs:
        if ty!=8 and addr<=va<addr+sz: return d[off+va-addr:off+va-addr+n]
    raise Exception('unmapped %x'%va)
# relocations
rel={}
for nm,ty,addr,off,sz in secs:
    if name(nm)=='.rela.dyn':
        for k in range(0,sz,24):
            o,inf,ad=struct.unpack_from('<QQq',d,off+k)
            if inf&0xffffffff==1027: rel[o]=ad&0xffffffffffffffff
if __name__=='__main__':
    for nm,ty,addr,off,sz in secs: print(name(nm),ty,hex(addr),hex(sz))
    print('relocs',len(rel))
