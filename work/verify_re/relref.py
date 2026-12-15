import struct,sys,bisect
IN='/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs/'
syms=sorted((int(l.split()[0],16),l.split()[2]) for l in open(IN+'kallsyms_54.map') if len(l.split())>=3)
A=[a for a,_ in syms]
def nm(v):
    k=bisect.bisect_right(A,v)-1; return '%s+%#x'%(syms[k][1],v-syms[k][0])
f=open(IN+'vmlinux54.elf','rb'); f.seek(0x2443889); d=f.read(0x2629e0)
R={}
for i in range(0,len(d),24):
    o,info,add=struct.unpack('<QQq',d[i:i+24]); R[o]=add&0xffffffffffffffff
lo=int(sys.argv[1],16); hi=int(sys.argv[2],16) if len(sys.argv)>2 else lo+1
for o,a in R.items():
    if lo<=a<hi:
        print('ptr at',hex(o),nm(o),'->',hex(a),'; next ptrs:',[ (hex(R.get(o+k,0)),nm(R[o+k]) if o+k in R else None) for k in (8,16,24,32,40)])
