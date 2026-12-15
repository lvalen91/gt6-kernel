# helper: VA read with RELA applied, symbol lookup
import struct, bisect, subprocess, re, os
ELF='/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs/vmlinux54.elf'
MAP='/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs/kallsyms_54.map'
data=open(ELF,'rb').read()
SEGS=[(0xffffff8008080000,0x240,0x1c6e518),(0xffffff8009f51078,0x1c6e758,0x2aa188)]
BSS=(0xffffff800a1fb200,0x1000000)
def off(va):
    for b,o,s in SEGS:
        if b<=va<b+s: return o+va-b
    return None
# relocs
RELA={}
ro=0x2443889; n=104212
for i in range(n):
    r_off,r_info,r_add=struct.unpack_from('<QQq',data,ro+i*24)
    RELA[r_off]=r_add & 0xffffffffffffffff
def rd(va,n):
    o=off(va)
    if o is None:
        if BSS[0]<=va<BSS[0]+BSS[1]: return b'\0'*n
        raise ValueError(hex(va))
    return data[o:o+n]
def q(va):
    if va in RELA: return RELA[va]
    return struct.unpack('<Q',rd(va,8))[0]
def u32(va): return struct.unpack('<I',rd(va,4))[0]
def cstr(va,mx=512):
    b=rd(va,mx); return b.split(b'\0')[0].decode('latin1')
SYMS=[]
for l in open(MAP):
    p=l.split()
    if len(p)>=3:
        try: SYMS.append((int(p[0],16),p[1],p[2]))
        except: pass
SYMS.sort()
ADDRS=[s[0] for s in SYMS]
NAME={}
for a,t,nm in SYMS: NAME.setdefault(nm,a)
def sym(va):
    i=bisect.bisect_right(ADDRS,va)-1
    if i<0: return hex(va)
    a,t,nm=SYMS[i]
    return nm if a==va else '%s+0x%x'%(nm,va-a)
