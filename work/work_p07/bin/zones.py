# Extract thermal zones from base_dtb0.dts with phandle resolution.
# usage: python3 -I zones.py base_dtb0.dts  -> TSV lines on stdout
import sys,re,os
sys.path.insert(0,os.path.dirname(os.path.abspath(__file__)))
import dtsparse as P
path=sys.argv[1]
ns=P.parse(path)
ph={}
for n in ns:
    if 'phandle' in n['props']:
        ph[P.cells(n['props']['phandle'][1])[0]]=n
def pn(h):
    n=ph.get(h)
    if not n: return 'phandle 0x%x (UNRESOLVED)'%h
    lab=n['label'].strip().rstrip(':')
    return '%s(%s)'%(lab or n['name'],n['path'])
def mapval(v):
    if v==0xffffffff: return 'THERMAL_NO_LIMIT'
    if v>=0xfffffff0: return 'max-%d'%(0xfffffffe-v)
    return str(v)
tz=[n for n in ns if n['path'].startswith('/soc/thermal-zones/') and n['path'].count('/')==3]
mode=sys.argv[2] if len(sys.argv)>2 else 'zones'
if mode=='phandles':
    for h in sorted(ph): print('0x%x\t%s\t%d'%(h,pn(h),ph[h]['line']))
    sys.exit()
for z in tz:
    pr=z['props']
    sens=P.cells(pr['thermal-sensors'][1]) if 'thermal-sensors' in pr else []
    s=' '.join(['0x%x'%x for x in sens])
    if sens: s+=' = '+pn(sens[0])+(' sensor %d'%sens[1] if len(sens)>1 else '')
    gov=P.strs(pr.get('thermal-governor',(0,''))[1])
    pol='passive %s / poll %s'%(P.cells(pr['polling-delay-passive'][1])[0] if 'polling-delay-passive' in pr else '-',P.cells(pr['polling-delay'][1])[0] if 'polling-delay' in pr else '-')
    extra=[k for k in pr if k not in ('thermal-sensors','thermal-governor','polling-delay-passive','polling-delay')]
    trips=[];tripph={}
    maps=[]
    for c in ns:
        if c['path'].startswith(z['path']+'/trips/'):
            t=c['props']
            temp=P.cells(t['temperature'][1])[0] if 'temperature' in t else None
            if temp is not None and temp>=0x80000000: temp-=0x100000000
            hy=P.cells(t['hysteresis'][1])[0] if 'hysteresis' in t else None
            ty=P.strs(t.get('type',(0,''))[1])
            trips.append('%s=%s/%s/%s'%(c['name'],temp,hy,ty[0] if ty else '-'))
            if 'phandle' in t: tripph[P.cells(t['phandle'][1])[0]]=c['name']
        if c['path'].startswith(z['path']+'/cooling-maps/'):
            t=c['props']
            tr=P.cells(t['trip'][1])[0] if 'trip' in t else None
            cd=P.cells(t['cooling-device'][1]) if 'cooling-device' in t else []
            maps.append((tr,cd,c['name'],c['line']))
    ms=[]
    for tr,cd,nm,ln in maps:
        dev=pn(cd[0]).split('(')[0] if cd else '-'
        ms.append('%s:%s->%s[%s..%s]'%(nm,tripph.get(tr,'0x%x'%tr if tr is not None else '-'),dev,mapval(cd[1]) if len(cd)>1 else '-',mapval(cd[2]) if len(cd)>2 else '-'))
    print('\t'.join([z['name'],s or '(none)','; '.join(trips),gov[0] if gov else '-',pol,','.join(extra),'; '.join(ms) or 'none','%d-%d'%(z['line'],z['end'])]))
