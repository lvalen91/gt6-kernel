import struct,sys
P='/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs/vmlinux54.elf'
B=open(P,'rb').read()
e_phoff,=struct.unpack_from('<Q',B,0x20); e_shoff,=struct.unpack_from('<Q',B,0x28)
phentsize,phnum,shentsize,shnum,shstrndx=struct.unpack_from('<HHHHH',B,0x36)
segs=[]
for i in range(phnum):
    t,f,off,va,pa,fs,ms,al=struct.unpack_from('<IIQQQQQQ',B,e_phoff+i*phentsize)
    if t==1: segs.append((va,off,fs,ms))
secs=[]
for i in range(shnum):
    s=struct.unpack_from('<IIQQQQIIQQ',B,e_shoff+i*shentsize); secs.append(s)
so=secs[shstrndx][4]
def nm(s): n=B[so+s[0]:B.index(b'\0',so+s[0])]; return n.decode()
SEC={nm(s):s for s in secs}
def rd(va,n):
    for v,o,fs,ms in segs:
        if v<=va<v+fs: return B[o+va-v:o+va-v+n]
    raise KeyError(hex(va))
def rela():
    s=SEC['.rela.dyn']; o=s[4]; sz=s[5]
    for i in range(0,sz,24):
        r_off,info,add=struct.unpack_from('<QQq',B,o+i)
        yield r_off,info&0xffffffff,add&0xffffffffffffffff
