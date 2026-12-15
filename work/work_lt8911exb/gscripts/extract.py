import re, sys, struct
dis, elf = sys.argv[1], sys.argv[2]
data = open(elf,'rb').read()
SEGS=[(0xffffff8008080000,0x240,0x1c6e518),(0xffffff8009f51078,0x1c6e758,0x2aa188)]
def rd(a,n):
    for va,off,sz in SEGS:
        if va<=a<va+sz: return data[off+a-va:off+a-va+n]
    return None
def cstr(a):
    b=rd(a,300)
    if b is None: return None
    return b.split(b'\0')[0].decode('latin1')
lines=[]
cur=None
for l in open(dis):
    m=re.match(r'^([0-9a-f]{16}) <(.+)>:',l)
    if m: cur=m.group(2); continue
    m=re.match(r'^([0-9a-f]{16}):\s+(\S+)\s*(.*)$',l)
    if m: lines.append((int(m.group(1),16),m.group(2),m.group(3).split('//')[0].strip(),cur))
targets=set()
for a,mn,op,f in lines:
    if mn.startswith('b') and mn not in('bl','bic','bics') or mn in('cbz','cbnz','tbz','tbnz'):
        m=re.search(r'0x([0-9a-f]{16})',op)
        if m: targets.add(int(m.group(1),16))
def rn(r):
    r=r.strip()
    if r in('wzr','xzr'): return 'zr'
    return r[1:] if r[0] in 'wx' else r
regs={}; stack={}; ptrstk={}
def imm(s):
    s=s.strip().lstrip('#')
    return int(s,0)
out=[]
lastf=None
for a,mn,op,f in lines:
    if f!=lastf: regs={}; stack={}; ptrstk={}; out.append(f'== {f}'); lastf=f
    if a in targets: regs={}; out.append(f'{a:x} LABEL')
    opc=re.sub(r'\s*<[^>]*>','',op)
    ops=[o.strip() for o in re.split(r',(?![^\[]*\])',opc)] if op else []
    def get(r):
        r=rn(r)
        if r=='zr': return 0
        return regs.get(r)
    def setr(r,v): regs[rn(r)]=v
    try:
        if mn=='mov':
            if ops[1].startswith('#'): setr(ops[0],imm(ops[1]))
            elif ops[1]=='sp': setr(ops[0],('sp',0))
            else: setr(ops[0],get(ops[1]))
        elif mn=='movk':
            v=get(ops[0]); sh=0
            if len(ops)>2: sh=int(ops[2].split('#')[1],0)
            setr(ops[0], (v|(imm(ops[1])<<sh)) if isinstance(v,int) else None)
        elif mn=='orr' and ops[1] in('wzr','xzr') and ops[2].startswith('#'): setr(ops[0],imm(ops[2]))
        elif mn=='adrp': setr(ops[0],int(ops[1],16))
        elif mn=='add' and ops[1]=='sp' and ops[2].startswith('#'): setr(ops[0],('sp',imm(ops[2])))
        elif mn=='add' and len(ops)==3 and ops[2].startswith('#') and not 'lsl' in op:
            v=get(ops[1]); setr(ops[0], v+imm(ops[2]) if isinstance(v,int) else None)
        elif mn in('strb','sturb','strh','str','stur') and '[sp' in op:
            m=re.search(r'\[sp(?:, #(0x[0-9a-f]+|\d+))?\]',op); off=int(m.group(1),0) if m.group(1) else 0
            v=get(ops[0])
            if isinstance(v,tuple): ptrstk[off]=v[1]
            else:
                stack[off]=(v,a) if mn in('strb','sturb') else stack.get(off)
                if mn in('strb','sturb') and isinstance(v,int): stack[off]=(v&0xff,a)
                elif mn in('strb','sturb'): stack[off]=(None,a)
        elif mn=='bl':
            name=re.search(r'<(.+)>',op).group(1)
            if name=='i2c_write':
                r=get('w1'); p=get('x2'); v=None
                if isinstance(p,tuple): v=stack.get(p[1])
                vs = ('0x%02x'%v[0] if v and v[0] is not None else 'VAR(set@%x)'%v[1] if v else 'VAR')
                out.append(f'{a:x} WR reg={("0x%02x"%r) if isinstance(r,int) else r} val={vs}')
            elif name=='i2c_transfer':
                p=get('x1'); rs='?'
                if isinstance(p,tuple):
                    bp=ptrstk.get(p[1]+8)
                    if bp is not None and bp in stack: rs=('0x%02x'%stack[bp][0]) if stack[bp][0] is not None else 'VAR'
                out.append(f'{a:x} RD reg={rs}')
            elif name in('msleep','usleep_range','udelay','__const_udelay','mdelay'):
                out.append(f'{a:x} {name} w0={get("w0")} w1={get("w1")}')
            elif name=='printk' or 'dev_' in name or name.startswith('_dev'):
                x0=get('x0'); s=cstr(x0) if isinstance(x0,int) else None
                x1=get('x1'); s1=cstr(x1) if isinstance(x1,int) else None
                out.append(f'{a:x} {name} {s!r} x1={s1!r}' )
            else:
                x0=get('x0'); x1=get('x1'); w2=get('w2')
                out.append(f'{a:x} CALL {name} x0={x0 if not isinstance(x0,int) else hex(x0)} x1={x1 if not isinstance(x1,int) else hex(x1)} w2={w2}')
            for i in range(0,19): regs.pop(str(i),None)
        elif mn in('b','ret') or mn.startswith('b.') or mn in('cbz','cbnz','tbz','tbnz'):
            out.append(f'{a:x} {mn} {op}')
        elif mn.startswith('ldr') or mn.startswith('ldur'):
            if ops and ops[0][0] in 'wx': setr(ops[0],None)
            m=re.search(r'\[x(\d+), #(0x[0-9a-f]+)\]',op)
            base=get('x'+m.group(1)) if m else None
            if isinstance(base,int):
                out.append(f'{a:x} LOAD {ops[0]} <- [{base+int(m.group(2),16):x}]')
        elif mn.startswith('cmp') or mn.startswith('tst') or mn.startswith('ccmp'):
            out.append(f'{a:x} {mn} {op}')
        else:
            if ops and ops[0] and ops[0][0] in 'wx' and mn not in('stp','str','strb','strh','stur','sturb','sturh'):
                setr(ops[0],None)
                if mn not in ('sub','add') or 'sp' not in op: out.append(f'{a:x} op {mn} {op}')
    except Exception as e:
        out.append(f'{a:x} ERR {mn} {op} {e}')
print('\n'.join(out))
