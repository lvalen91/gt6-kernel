import struct,sys
P='/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs/vmlinux54.elf'
D=open(P,'rb').read()
SECS=[(0xffffff8008080000,0x240,0x1c6e518),(0xffffff8009f51078,0x1c6e758,0x2aa188)]
def off(va):
    for b,o,s in SECS:
        if b<=va<b+s: return va-b+o
    raise ValueError(hex(va))
# relocations
REL={}
ro,rs=0x2443889,0x2629e0
for i in range(ro,ro+rs,24):
    r_off,r_info,r_add=struct.unpack_from('<QQq',D,i)
    if (r_info&0xffffffff)==1027: REL[r_off]=r_add&0xffffffffffffffff
def u64(va):
    return REL.get(va, struct.unpack_from('<Q',D,off(va))[0])
def u32(va): return struct.unpack_from('<I',D,off(va))[0]
def cstr(va):
    o=off(va); e=D.index(b'\0',o); return D[o:e].decode('latin1')
