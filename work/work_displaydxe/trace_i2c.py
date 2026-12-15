import re,sys
lines=open(sys.argv[1]).read().splitlines()
lo,hi=int(sys.argv[2],16),int(sys.argv[3],16)
WR={0x809c:'WR',0x7f5c:'WR',0x7fe8:'WR3'}
RD={0x8018:'RD',0x7ee0:'RD',0x7fd0:'RD2'}
reg={}
for l in lines:
    m=re.match(r'\s+([0-9a-f]+):\s+(\S+)\s*(.*)',l)
    if not m: continue
    a=int(m.group(1),16)
    if a<lo or a>=hi: continue
    op,args=m.group(2),m.group(3)
    args=args.split('//')[0].strip()
    mm=re.match(r'([wx]\d+), (?:wzr, )?#(-?0x[0-9a-f]+|-?\d+)$',args)
    if op in('mov','orr') and mm:
        reg[mm.group(1)[1:]]=int(mm.group(2),0)&0xffffffff
    elif op=='mov' and re.match(r'([wx]\d+), wzr$',args):
        reg[args.split(',')[0][1:]]=0
    elif op=='mov' and re.match(r'[wx]\d+, [wx]\d+$',args):
        d,s=[x.strip()[1:] for x in args.split(',')]
        reg[d]=reg.get(s)
    elif op in('mov','orr','and','add','sub','ldr','ldrb','ldurb','ldp','lsl','lsr','mul','udiv','sdiv','csel','cset','bfi','ubfx','sxtw','madd','msub','eor','neg') and re.match(r'[wx]\d+',args):
        for r in re.findall(r'^([wx]\d+)',args): reg[r[1:]]=None
        if op=='ldp':
            for r in re.findall(r'([wx]\d+)',args)[:2]: reg[r[1:]]=None
    def f(r):
        v=reg.get(r); return '?' if v is None else hex(v)
    tag=''
    if op=='bl':
        t=int(args.split()[0],16)
        if t in WR: tag='%s reg=%s val=%s'%(WR[t],f('0'),f('1')) if WR[t]=='WR' else 'WR3 page=%s reg=%s val=%s'%(f('0'),f('1'),f('2'))
        elif t in RD: tag='%s reg=%s'%(RD[t],f('0')) if RD[t]=='RD' else 'RD2 page=%s reg=%s'%(f('0'),f('1'))
        elif t==0x10d3c: tag='DELAY_MS %s'%f('0')
        elif t==0x8110: tag='SET_SLAVE %s'%f('0')
        elif t==0x3660: tag='PRINT'
        else: tag='CALL %x w0=%s w1=%s w2=%s'%(t,f('0'),f('1'),f('2'))
        for r in range(0,19): reg[str(r)]=None
    if op.startswith('b.') or op in('cbz','cbnz','tbz','tbnz','b','ret','br'):
        tag='>> %s %s'%(op,args)
    if op in ('cmp','tst'): tag='?? %s %s'%(op,args)
    if tag: print('%x\t%s'%(a,tag))
