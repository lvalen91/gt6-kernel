import sys,struct,bisect
E='/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs/vmlinux54.elf'
M='/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs/kallsyms_54.map'
d=open(E,'rb').read()
secs=[(0xffffff8008080000,0x240,0x1c6e518),(0xffffff8009f51078,0x1c6e758,0x2aa188)]
def off(va):
    for a,o,s in secs:
        if a<=va<a+s: return va-a+o
    raise Exception('va?%x'%va)
rel={}
ro=0x2443889
for i in range(0x2629e0//24):
    r_off,info,add=struct.unpack_from('<QQq',d,ro+i*24)
    if info&0xffffffff==0x403: rel[r_off]=add&0xffffffffffffffff
syms=[]
for l in open(M):
    p=l.split()
    if len(p)>=3:
        try: syms.append((int(p[0],16),p[2]))
        except: pass
syms.sort(); keys=[s[0] for s in syms]
def sym(va):
    i=bisect.bisect_right(keys,va)-1
    return '%s+0x%x'%(syms[i][1],va-syms[i][0]) if i>=0 else '?'
def q(va):
    if va in rel: return rel[va],'R'
    return struct.unpack_from('<Q',d,off(va))[0],' '
def addr(n):
    for a,s in syms:
        if s==n: return a
cmd=sys.argv[1]
if cmd=='q':
    va=int(sys.argv[2],16) if sys.argv[2].startswith('ff') else addr(sys.argv[2])
    for k in range(int(sys.argv[3])):
        v,f=q(va+8*k); print('%x +0x%02x: %016x %s %s'%(va+8*k,8*k,v,f,sym(v) if v>>40==0xffffff else ''))
elif cmd=='w':
    va=int(sys.argv[2],16) if sys.argv[2].startswith('ff') else addr(sys.argv[2])
    for k in range(int(sys.argv[3])):
        print('%x +0x%02x: %08x'%(va+4*k,4*k,struct.unpack_from('<I',d,off(va+4*k))[0]))
elif cmd=='s':
    va=int(sys.argv[2],16); print(d[off(va):off(va)+80].split(b'\0')[0])
