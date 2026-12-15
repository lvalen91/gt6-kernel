import sys,struct,capstone,bisect
# usage: dis.py ELF KALLSYMS VA_hex NBYTES  -> disasm with string refs and bl symbol names
E,K,va,n=sys.argv[1],sys.argv[2],int(sys.argv[3],16),int(sys.argv[4],0)
d=open(E,'rb').read()
phoff=struct.unpack_from('<Q',d,0x20)[0]; phnum=struct.unpack_from('<H',d,0x38)[0]; phes=struct.unpack_from('<H',d,0x36)[0]
segs=[]
for i in range(phnum):
    t,fl,off,v,pa,fsz,msz,al=struct.unpack_from('<IIQQQQQQ',d,phoff+i*phes)
    if t==1: segs.append((v,off,fsz))
def v2o(x):
    for s,o,z in segs:
        if s<=x<s+z: return o+x-s
syms=[];names=[]
for l in open(K):
    p=l.split()
    if len(p)>=3:
        try: syms.append(int(p[0],16)); names.append(p[2])
        except: pass
order=sorted(range(len(syms)),key=lambda i:syms[i]); syms=[syms[i] for i in order]; names=[names[i] for i in order]
def sym(x):
    i=bisect.bisect_right(syms,x)-1
    return '%s+0x%x'%(names[i],x-syms[i]) if i>=0 else '?'
def cstr(x):
    o=v2o(x)
    if o is None: return None
    e=d.find(b'\0',o,o+200)
    s=d[o:e]
    if s[:1]==b'\x01': s=s[2:]
    if len(s)>=3 and all(32<=c<127 or c in (9,10) for c in s): return s.decode()
    return None
md=capstone.Cs(capstone.CS_ARCH_ARM64,capstone.CS_MODE_ARM); md.detail=False
o=v2o(va); code=d[o:o+n]
regs={}
for ins in md.disasm(code,va):
    c=''
    if ins.mnemonic=='adrp':
        r,imm=ins.op_str.split(', '); regs[r]=int(imm.replace('#',''),16)
    elif ins.mnemonic=='add' and ins.op_str.count(',')==2:
        a,b,cc=[x.strip() for x in ins.op_str.split(',')]
        if b in regs and cc.startswith('#'):
            t=regs[b]+int(cc[1:],16 if 'x' in cc else 10); regs[a]=t
            s=cstr(t); c='; =0x%x %s'%(t, repr(s) if s else sym(t))
    elif ins.mnemonic in ('bl','b') and ins.op_str.startswith('#'):
        c='; '+sym(int(ins.op_str[1:],16))
    elif ins.mnemonic=='ldr' and '[x' in ins.op_str:
        pass
    print('%x: %-8s %-40s %s'%(ins.address,ins.mnemonic,ins.op_str,c))
