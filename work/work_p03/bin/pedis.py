import sys,struct,capstone
# usage: pedis.py FILE start_hex len_hex  (raw==rva PE, base 0)  OR pedis.py FILE xref target_hex  (scan .text for adrp/add to target or target+-0x100 and ldr/str offsets)
f=sys.argv[1]; d=open(f,'rb').read()
md=capstone.Cs(capstone.CS_ARCH_ARM64,capstone.CS_MODE_ARM); md.skipdata=True
def s(p):
    if 0<p<len(d):
        e=d.find(b'\0',p,p+80); t=d[p:e]
        if len(t)>=3 and all(32<=c<127 for c in t): return repr(t.decode())
    return ''
if sys.argv[2]=='xref':
    tgt=int(sys.argv[3],16); rng=int(sys.argv[4],16) if len(sys.argv)>4 else 0
    regs={}
    for ins in md.disasm(d[0x1000:0x1000+0x60000],0x1000):
        op=ins.op_str
        if ins.mnemonic=='adrp':
            r,i=op.split(', '); regs[r]=int(i.replace('#',''),16)
        elif ins.mnemonic=='add' and op.count(',')==2:
            a,b,c=[x.strip() for x in op.split(',')]
            if b in regs and c.startswith('#'):
                v=regs[b]+int(c[1:],16 if 'x' in c else 10)
                if tgt<=v<=tgt+rng: print('%x: %s %s ; =0x%x'%(ins.address,ins.mnemonic,op,v))
                regs[a]=v
        elif ins.mnemonic[:3] in ('ldr','str') and '[x' in op:
            try:
                base=op.split('[')[1].split(']')[0].split(',')
                if base[0] in regs and len(base)>1 and '#' in base[1]:
                    v=regs[base[0]]+int(base[1].strip()[1:],16 if 'x' in base[1] else 10)
                    if tgt<=v<=tgt+rng: print('%x: %s %s ; =0x%x'%(ins.address,ins.mnemonic,op,v))
            except Exception: pass
    sys.exit()
a=int(sys.argv[2],16); n=int(sys.argv[3],16); regs={}
for ins in md.disasm(d[a:a+n],a):
    c=''; op=ins.op_str
    if ins.mnemonic=='adrp':
        r,i=op.split(', '); regs[r]=int(i.replace('#',''),16)
    elif ins.mnemonic=='add' and op.count(',')==2:
        x,b,cc=[t.strip() for t in op.split(',')]
        if b in regs and cc.startswith('#'):
            v=regs[b]+int(cc[1:],16 if 'x' in cc else 10); regs[x]=v; c='; =0x%x %s'%(v,s(v))
    print('%x: %-7s %-36s %s'%(ins.address,ins.mnemonic,op,c))
