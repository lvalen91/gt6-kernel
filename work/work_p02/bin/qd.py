import sys,struct
# usage: qd.py FILE off_hex len_hex  -> qwords with string annotation (raw==rva files)
f=sys.argv[1]; d=open(f,'rb').read(); o=int(sys.argv[2],16); n=int(sys.argv[3],16)
def s(p):
    if 0<p<len(d):
        e=d.find(b'\0',p,p+80); t=d[p:e]
        if len(t)>=3 and all(32<=c<127 for c in t): return t.decode()
    return ''
for i in range(o,o+n,8):
    q=struct.unpack_from('<Q',d,i)[0]; lo,hi=struct.unpack_from('<II',d,i)
    print('%06x  %016x  lo=%-10d hi=%-10d %s'%(i,q,lo,hi,s(q)))
