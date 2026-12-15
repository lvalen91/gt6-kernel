import struct,sys
f=open(sys.argv[1],'rb').read()
segs=[(0xffffff8008080000,0x240,0x1c6e518),(0xffffff8009f51078,0x1c6e758,0x2aa188)]
def off(va):
    for v,o,s in segs:
        if v<=va<v+s: return o+va-v
    return None
rel={}; types={}
ro,rs=0x2443889,0x2629e0
for i in range(ro,ro+rs,24):
    r_off,r_info,r_add=struct.unpack_from('<QQq',f,i)
    t=r_info&0xffffffff; types[t]=types.get(t,0)+1
    if t==1027: rel[r_off]=r_add&0xffffffffffffffff
print('rela types',types,'RELATIVE count',len(rel))
def ptr(va):
    raw=struct.unpack_from('<Q',f,off(va))[0]
    return rel.get(va), raw
def cstr(va):
    o=off(va); e=f.index(b'\0',o); return f[o:e].decode('latin1')
# T1
base=0xffffff8009618240
print('pmic_names VA %x off %x'%(base,off(base)))
names=[]
for i in range(0x40):
    va=base+8*i; r,raw=ptr(va)
    if r is None: names.append((i,None,raw)); continue
    names.append((i,r,cstr(r)))
for i,r,s in names:
    if r is None: print('idx %#x VA %x NO RELA raw=%x'%(i,base+8*i,s)); break
    print('idx %#x entryVA %x off %x -> %x off %x %r'%(i,base+8*i,off(base+8*i),r,off(r),s))
# T6 of_match tables
for nm,va in [('pm8008_regulator_match_table',0xffffff800958bff8),('pm8008_chip_match_table',0xffffff800958c230),('i2c_pmic_match_table',0xffffff80095bb3c0),('qpnp_revid_match_table',0xffffff80096180b0),('pmic_gpio_of_match',0xffffff800956cef8),('msm_sensor_driver_dt_match',0xffffff80095fdc30)]:
    out=[]
    for k in range(8):
        e=va+0xc8*k
        o=off(e); comp=f[o+0x40:o+0xc0].split(b'\0')[0].decode('latin1')
        if not comp and not f[o:o+0x40].strip(b'\0'): break
        out.append(comp)
    print(nm,hex(va),out)
