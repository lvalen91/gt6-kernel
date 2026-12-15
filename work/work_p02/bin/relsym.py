import sys,struct,bisect
# usage: relsym.py ELF KALLSYMS VA N -> N qwords at VA resolved via .rela.dyn R_AARCH64_RELATIVE (1027), named via kallsyms
E,K,va,n=sys.argv[1],sys.argv[2],int(sys.argv[3],16),int(sys.argv[4])
d=open(E,'rb').read()
shoff=struct.unpack_from('<Q',d,0x28)[0]; shes,shnum,shstr=struct.unpack_from('<HHH',d,0x3a)
rel={}
for i in range(shnum):
    s=struct.unpack_from('<IIQQQQIIQQ',d,shoff+i*shes)
    if s[1]==4:
        for j in range(s[5]//24):
            ro,ri,ra=struct.unpack_from('<QQq',d,s[4]+24*j)
            if ri&0xffffffff==1027: rel[ro]=ra&0xffffffffffffffff
syms=[];names=[]
for l in open(K):
    p=l.split()
    if len(p)>=3:
        syms.append(int(p[0],16)); names.append(p[2])
o=sorted(range(len(syms)),key=lambda i:syms[i]); syms=[syms[i] for i in o]; names=[names[i] for i in o]
for i in range(n):
    a=va+8*i; t=rel.get(a)
    nm=''
    if t:
        k=bisect.bisect_right(syms,t)-1; nm='%s+0x%x'%(names[k],t-syms[k])
    print('idx %2d off_in_struct 0x%02x entry 0x%x -> %s %s'%(i,8*i,a,hex(t) if t else 'none',nm))
