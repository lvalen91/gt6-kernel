import re,sys
L=open(sys.argv[1]).read().splitlines()
regs={}
hits=[];refs=[]
rx=re.compile(r'^\s*([0-9a-f]+):\s+(\S+)\s*(.*)$')
def val(r): return regs.get(r.replace('w','x',1) if r.startswith('w') else r)
for l in L:
    m=rx.match(l)
    if not m: continue
    a,op,args=int(m.group(1),16),m.group(2),m.group(3)
    ops=[x.strip() for x in re.split(r',(?![^\[]*\])',args)]
    if op=='ret': regs={}; continue
    if op=='adrp':
        regs[ops[0]]=int(ops[1].split()[0],16); continue
    if op=='add' and len(ops)==3 and ops[2].startswith('#') and val(ops[1]) is not None:
        try:
            imm=int(ops[2][1:].split()[0],0)
            if 'lsl #12' in ops[2]: imm<<=12
            regs[ops[0]]=val(ops[1])+imm
            v=regs[ops[0]]
            if 0xd5920<=v<0xd5a20: refs.append((hex(a),op,args,hex(v)))
            continue
        except: pass
    mm=re.match(r'\[(\w+)(?:, #(-?0x[0-9a-f]+|-?\d+))?\]',ops[-1] if op.startswith(('ldr','str','ldp','stp')) else '')
    if op.startswith(('str','stp','ldr','ldp')) and mm:
        b=val(mm.group(1))
        if b is not None:
            off=int(mm.group(2),0) if mm.group(2) else 0
            ea=b+off
            width=16 if op in('stp','ldp') else 8
            if ea<=0xd59e0<ea+width or 0xd5920<=ea<0xd5a20:
                hits.append((hex(a),op,args,hex(ea)))
        if op.startswith(('ldr','ldp')):
            for d in ops[:-1]: regs.pop(d if not d.startswith('w') else 'x'+d[1:],None)
        continue
    if ops and re.match(r'^[xw]\d+$',ops[0]) and op not in ('cmp','tst','cbz','cbnz','b','bl','blr','br','tbz','tbnz'):
        regs.pop(ops[0] if ops[0].startswith('x') else 'x'+ops[0][1:],None)
    if op in('bl','blr'):
        for i in range(0,19): regs.pop('x%d'%i,None)
print('address refs in [0xd5920,0xd5a20):'); [print(' ',*r) for r in refs]
print('direct mem ops in [0xd5920,0xd5a20) or covering 0xd59e0:'); [print(' ',*h) for h in hits]
