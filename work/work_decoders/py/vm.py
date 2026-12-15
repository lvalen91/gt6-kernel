import struct,bisect
ELF="/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs/vmlinux54.elf"
MAP="/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs/kallsyms_54.map"
f=open(ELF,'rb'); data=f.read()
secs=[(0xffffff8008080000,0x240,0x1c6e518),(0xffffff8009f51078,0x1c6e758,0x2aa188)]
def off(va):
    for b,o,s in secs:
        if b<=va<b+s: return o+va-b
    return None
def read(va,n):
    o=off(va)
    if o is None: return b'\0'*n  # bss
    return data[o:o+n]
def cstr(va):
    o=off(va); e=data.index(b'\0',o); return data[o:e].decode('latin1')
# relocations
rela={}
shoff=struct.unpack_from('<Q',data,0x28)[0]; shnum=struct.unpack_from('<H',data,0x3c)[0]
for i in range(shnum):
    sh=struct.unpack_from('<IIQQQQIIQQ',data,shoff+i*64)
    if sh[1]==4:
        o,sz=sh[4],sh[5]
        for j in range(0,sz,24):
            r_off,r_info,r_add=struct.unpack_from('<QQq',data,o+j)
            rela[r_off]=(r_info&0xffffffff,r_add&0xffffffffffffffff)
def u64(va):
    if va in rela: return rela[va][1]
    return struct.unpack('<Q',read(va,8))[0]
def u32(va): return struct.unpack('<I',read(va,4))[0]
syms=[]
for l in open(MAP):
    p=l.split()
    if len(p)>=3: syms.append((int(p[0],16),p[2]))
syms.sort(); sa=[s[0] for s in syms]
def sym(va):
    i=bisect.bisect_right(sa,va)-1
    if i<0: return hex(va)
    a,n=syms[i]; return n if a==va else "%s+0x%x"%(n,va-a)
def addr(name):
    for a,n in syms:
        if n==name: return a
