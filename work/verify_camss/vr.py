import struct,sys
P='/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs/vmlinux54.elf'
D=open(P,'rb').read()
secs=[(0xffffff8008080000,0x240,0x1c6e518),(0xffffff8009f51078,0x1c6e758,0x2aa188)]
rel={}
ro,rs=0x2443889,0x2629e0
for i in range(ro,ro+rs,24):
    o,inf,a=struct.unpack_from('<QQq',D,i)
    if inf&0xffffffff==1027: rel[o]=a&0xffffffffffffffff
def rd(va,n):
    for a,o,s in secs:
        if a<=va and va+n<=a+s: return D[o+va-a:o+va-a+n]
    raise ValueError(hex(va))
def q(va):
    return rel.get(va, struct.unpack('<Q',rd(va,8))[0])
