import struct,sys
f=open(sys.argv[1],"rb").read()
def off(va):
    if va>=0xffffff8009f51078: return va-0xffffff8009f51078+0x1c6e758
    return va-0xffffff8008080000+0x240
# rela.dyn
ro,rs=0x2443889,0x2629e0
rel={}
for i in range(0,rs,24):
    o,t,a=struct.unpack_from("<QQQ",f,ro+i)
    if t&0xffffffff==1027: rel[o]=a
print("RELATIVE relocs:",len(rel))
def cstr(va):
    o=off(va); return f[o:f.index(b"\0",o)].decode()
base=0xffffff8009637f80
for ch in [0x00,0x01,0x06,0x18,0x4c,0x4d,0x4e,0x52,0x54,0x83,0x85,0x95]:
    va=base+ch*32; o=off(va); raw=f[o:o+32]
    nm=rel.get(va); 
    print(hex(ch),hex(va),hex(o),raw.hex(), "name_reloc=",(hex(nm)+" "+repr(cstr(nm))) if nm else None, "inline q0=",hex(struct.unpack_from("<Q",raw)[0]))
