# vmlinux memory model with .rela.dyn applied (R_AARCH64_RELATIVE)
import struct, sys, bisect
ELF='/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs/vmlinux54.elf'
KS='/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs/kallsyms_54.map'
d=open(ELF,'rb').read()
segs=[(0xffffff8008080000,0x240,0x1c6e518),(0xffffff8009f51078,0x1c6e758,0x2aa188)]
mem={}
rel={}
o=0x2443889
for i in range(0x2629e0//24):
    off,info,add=struct.unpack_from('<QQq',d,o+i*24)
    if info&0xffffffff==1027: rel[off]=add&0xffffffffffffffff
def foff(va):
    for b,f,s in segs:
        if b<=va<b+s: return f+va-b
    return None
def rd(va,n):
    f=foff(va); return d[f:f+n] if f is not None else None
def q(va):
    if va in rel: return rel[va]
    return struct.unpack('<Q',rd(va,8))[0]
def u32(va): return struct.unpack('<I',rd(va,4))[0]
def u16(va): return struct.unpack('<H',rd(va,2))[0]
def cstr(va):
    f=foff(va)
    if f is None: return None
    e=d.index(b'\0',f); return d[f:e].decode('latin1')
syms=[];names={}
for l in open(KS):
    p=l.split()
    if len(p)>=3:
        a=int(p[0],16); syms.append((a,p[2])); names.setdefault(p[2],a)
syms.sort(); sa=[s[0] for s in syms]
def sym(va):
    i=bisect.bisect_right(sa,va)-1
    if i<0: return '?'
    a,n=syms[i]; return n if a==va else '%s+0x%x'%(n,va-a)
def S(n): return names[n]
