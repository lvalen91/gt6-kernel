import sys,re,subprocess,struct,os
OD='/opt/homebrew/Cellar/llvm/23.1.7_1/bin/llvm-objdump'
V=sys.argv[1]; rel=sys.argv[2]; p=os.path.join(V,rel)
data=open(p,'rb').read()
is64=data[4]==2
# segment map for literal loads
segs=[]
if is64:
    phoff=struct.unpack_from('<Q',data,0x20)[0]; phnum=struct.unpack_from('<H',data,0x38)[0]; phes=struct.unpack_from('<H',data,0x36)[0]
    for i in range(phnum):
        t,fl,off,va,pa,fs,ms,al=struct.unpack_from('<IIQQQQQQ',data,phoff+i*phes)
        if t==1: segs.append((va,off,fs))
else:
    phoff=struct.unpack_from('<I',data,0x1c)[0]; phnum=struct.unpack_from('<H',data,0x2c)[0]; phes=struct.unpack_from('<H',data,0x2a)[0]
    for i in range(phnum):
        t,off,va,pa,fs,ms,fl,al=struct.unpack_from('<IIIIIIII',data,phoff+i*phes)
        if t==1: segs.append((va,off,fs))
def rd32(va):
    for s,o,fs in segs:
        if s<=va<s+fs: return struct.unpack_from('<I',data,o+va-s)[0]
    return None
r=subprocess.run([OD,'-d','--no-show-raw-insn']+([] if is64 else ['--triple=thumbv7-linux-androideabi'])+[p],capture_output=True,text=True,errors='replace')
lines=r.stdout.splitlines()
ins=re.compile(r'^\s*([0-9a-f]+):\s+(\S+)\s*(.*)$')
res=set()
for i,l in enumerate(lines):
    if '<ioctl@plt>' not in l or not re.search(r'\b(bl|blx|b)\b',l): continue
    m0=ins.match(l); call=m0.group(1) if m0 else '?'
    val=None; parts={}; src='r1' if not is64 else 'w1'
    tgt={'w1','x1'} if is64 else {'r1'}
    for j in range(i-1,max(i-25,0),-1):
        m=ins.match(lines[j])
        if not m: break
        op,args=m.group(2),m.group(3).split('//')[0].split('@')[0].strip()
        a=[x.strip() for x in args.split(',')]
        if not a or a[0] not in tgt: 
            if op in('bl','blx','ret','b') : break
            continue
        if op in('mov','movs','movz','movw','orr','mvn') and len(a)>=2:
            mm=re.search(r'#(-?0x[0-9a-f]+|-?\d+)',args)
            if op=='orr' and 'zr' not in args: break
            if mm:
                v=int(mm.group(1),0)
                sh=re.search(r'lsl #(\d+)',args)
                if sh: v<<=int(sh.group(1))
                if op=='mvn': v=~v
                val=(v | parts.get('hi',0))&0xffffffff; break
            elif re.match(r'^[wxr]\d+$',a[1]) and a[1] not in tgt:
                tgt={a[1]} | ({a[1].replace('x','w'),a[1].replace('w','x')} if is64 else set()); continue
            else: break
        elif op in('movk','movt'):
            mm=re.search(r'#(0x[0-9a-f]+|\d+)',args); v=int(mm.group(1),0)
            sh=re.search(r'lsl #(\d+)',args); s=int(sh.group(1)) if sh else 16
            parts['hi']=parts.get('hi',0)|(v<<s); continue
        elif op.startswith('ldr') and not is64:
            mm=re.search(r'\[pc, #(-?\d+|-?0x[0-9a-f]+)\]',args)
            if mm:
                pc=int(m.group(1),16)
                thumb=False
                addr=((pc+4)&~3)+int(mm.group(1),0)
                v=rd32(addr)
                if v is not None: val=v; break
            break
        else: break
    if val is None:
        res.add((call,'UNRESOLVED','','','','')); continue
    d=(val>>30)&3; sz=(val>>16)&0x3fff; t=(val>>8)&0xff; nr=val&0xff
    tc=chr(t) if 32<t<127 else '0x%02x'%t
    res.add((call,'0x%08x'%val,{0:'_IO',1:'_IOW',2:'_IOR',3:'_IOWR'}[d],tc,str(nr),str(sz)))
for x in sorted(res): print('\t'.join((rel,)+x))
