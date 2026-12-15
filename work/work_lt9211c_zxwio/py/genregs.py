import sys,csv,re,collections
sys.path.insert(0,'.')
from kel import sym
raw=sys.argv[1]; out=sys.argv[2]
rows=collections.defaultdict(list)   # func_addr -> list of rows
fname={}
with open(raw) as f:
    next(f)
    for l in f:
        p=l.rstrip('\n').split('\t')
        if len(p)<6: p+=['']*(6-len(p))
        fn,fa,ca,callee,args,cond=p
        fa=int(fa,16); fname[fa]=fn
        rows[fa].append((int(ca,16),callee,args,cond))
byname={}
for a,n in fname.items(): byname.setdefault(n,[]).append(a)
I2CW={'HDMI_WriteI2C_Byte','WriteI2C_Byte','icci_smbus_write_byte_data'}
I2CR={'HDMI_ReadI2C_Byte','ReadI2C_Byte','icci_smbus_read_byte_data'}
DLY={'msleep','Ocm_Timer0_Delay1ms'}
MODES={'Mod_LvdsRx_Handler':'chip_mode(VT+0x1c) in {0,1,2}','Mod_LvdsTx_Handler':'chip_mode in {0,3,6}',
 'Mod_MipiTx_Handler':'chip_mode in {1,4,7,12}','Mod_TtlTx_Handler':'chip_mode in {2,5,8}',
 'Mod_MipiRx_Handler':'chip_mode in {3,4,5}','Mod_TtlRx_Handler':'chip_mode in {6,7,8,12}',
 'Mod_MipiRpt_Handler':'chip_mode==9','Mod_MipiLs_Handler':'chip_mode==10','Mod_ChipTx_PtnOut':'chip_mode==11'}
def resolve(callee, lo, hi):
    for a in byname.get(callee,[]):
        if lo<=a<hi: return a
    return None
out_rows=[]
def walk(root_id, fa, lo, hi, addrdesc, path, ctx, seen, state):
    fn=fname[fa]
    if fa in seen:
        out_rows.append([f'{root_id}', fn, '', '', '', '', ctx, f'call already expanded at step {seen[fa]}', 'repeat'])
        return
    seen[fa]=f'{root_id}.{len(out_rows)+1}'
    local_page=None
    for ca,callee,args,cond in sorted(rows[fa]):
        lc=cond.strip().replace('merge','').replace('entry','').strip('; ').strip()
        c=('; '.join(x for x in [ctx, lc] if x)).strip('; ')
        if callee in I2CW or callee in I2CR:
            a=[x.strip() for x in args.split(', ')]
            if callee.startswith('HDMI_'): addr=addrdesc; reg=a[0]; val=a[1] if len(a)>1 else ''
            elif callee.startswith('icci'): addr=addrdesc; reg=a[1] if len(a)>1 else '?'; val=a[2] if len(a)>2 else ''
            else: addr=a[0]; reg=a[1] if len(a)>1 else '?'; val=a[2] if len(a)>2 else ''
            if callee in I2CR: val='READ'
            page = local_page if local_page else (('inherited:'+state['page']) if state['page'] else 'UNKNOWN')
            if callee in I2CW and reg=='0xff':
                label='page select'; local_page=val; state['page']=val; pg='-'
            else:
                pg=page
                if callee in I2CR: label='read'
                elif re.search(r'Read\w*\([^)]*\b'+re.escape(reg)+r'\)', val): label='read-modify-write'
                elif val.startswith('0x'): label='write const'
                else: label='write runtime value'
            out_rows.append([f'{root_id}.{len(out_rows)+1}', fn, addr, pg, reg, val, c, f'{callee}@0x{ca:x} in {fn}@0x{fa:x}', label])
        elif callee in DLY:
            a=args.replace('CALL:','')
            out_rows.append([f'{root_id}.{len(out_rows)+1}', fn, '', '', '', 'delay '+a+' ms', c, f'{callee}@0x{ca:x} in {fn}@0x{fa:x}', 'delay'])
        else:
            t=resolve(callee,lo,hi)
            if t is not None:
                c2=ctx
                if callee in MODES: c2=(ctx+'; ' if ctx else '')+MODES[callee]
                out_rows.append([f'{root_id}.{len(out_rows)+1}', fn, '', '', '', 'call '+callee, c2, f'BL@0x{ca:x} in {fn}@0x{fa:x}', 'call'])
                walk(root_id, t, lo, hi, addrdesc, path+[callee], c2, seen, state)
CSI=(0xffffff8008bb9c30,0xffffff8008bc5320); DSI=(0xffffff80087ac1c8,0xffffff80087aedc8)
CCI='CCI sid from userspace slave_info (UNKNOWN in kernel)'
roots=[('C1 csi probe',0xffffff8008bc3758,CSI,CCI),
       ('C2 sysfs lt9211 store',0xffffff8008bc39b0,CSI,CCI),
       ('C3 sysfs lt9211 show',0xffffff8008bc3860,CSI,CCI),
       ('C4 sysfs lt9211_resolution store',0xffffff8008bc51d0,CSI,CCI),
       ('C5 sysfs lt9211_status show',0xffffff8008bc52d8,CSI,CCI),
       ('C6 get_sensor_lt9211',0xffffff8008bc3698,CSI,CCI),
       ('C7 pm suspend',0xffffff8008bc36f0,CSI,CCI),
       ('C8 pm resume',0xffffff8008bc3718,CSI,CCI),
       ('D1 dsi lt9211d_mipi2lvds_init',0xffffff80087aecb0,DSI,''),
       ('D2 i2c lt9211c_probe',0xffffff80087aed50,DSI,'')]
GSEEN={}
for rid,fa,rng,ad in roots:
    walk(rid.split()[0], fa, rng[0], rng[1], ad, [], rid, GSEEN, {'page':None})
# list functions never reached
reached=set(r[1] for r in out_rows)
def symfix(x):
    def f(m):
        v=int(m.group(2),16); n=sym(v)
        if n.startswith('g_mstLt9211cVideoTiming'):
            off=0 if '+' not in n else int(n.split('+')[1],16)
            return 'VT+0x%02x'%off
        return n
    x=re.sub(r'\b(UNK|DAT|INDIRECT\(UNK)_?(ffffff80[0-9a-f]{8})',f,x)
    return x
out_rows=[[symfix(c) for c in r] for r in out_rows]
hdr=['step','function','i2c_addr','page','reg','value/mask','condition','evidence','label']
with open(out,'w') as f:
    f.write('\t'.join(hdr)+'\n')
    for r in out_rows: f.write('\t'.join(x.replace('\t',' ') for x in r)+'\n')
    # unreached functions with I2C ops
    for fa in sorted(rows):
        fn=fname[fa]
        if fn in reached: continue
        lo_hi = CSI if CSI[0]<=fa<CSI[1] else DSI
        ad = CCI if lo_hi==CSI else ''
        for ca,callee,args,cond in sorted(rows[fa]):
            if callee in I2CW or callee in I2CR:
                a=[x.strip() for x in args.split(', ')]
                if callee.startswith('HDMI_'): addr=ad; reg=a[0]; val=a[1] if len(a)>1 else ''
                else: addr=a[0]; reg=a[1] if len(a)>1 else '?'; val=a[2] if len(a)>2 else ''
                if callee in I2CR: val='READ'
                lab='page select' if (callee in I2CW and reg=='0xff') else ('read' if callee in I2CR else 'write')
                f.write('\t'.join(['U.'+fn, fn, addr, 'UNKNOWN (no static caller path from roots)', reg, val, cond.strip(), f'{callee}@0x{ca:x} in {fn}@0x{fa:x}', lab])+'\n')
print(len(out_rows))
