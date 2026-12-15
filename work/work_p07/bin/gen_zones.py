# Build thermal_zones.tsv from out/Z01_zones.tsv (zones.py output).
import sys
src,dst=sys.argv[1],sys.argv[2]
ov={'pm6125-tz':'ov2 fragment@0 (ov2.dts:10-96) adds cooling-maps: trip0 (95000) -> CPU0..CPU7 <0xfffffffd 0xfffffffd> = state 7; trip1 (120000) -> CPU1..CPU7 <0xfffffffe 0xfffffffe> = state 8 (isolate). trip2 145000 has no map.',
    'quiet-therm-step':'ov2 fragment@14 (ov2.dts:5543-5551) sets status = "disabled". Zone absent at runtime (05_thermal.txt lists 47 zones, no quiet-therm-step).'}
import re
def st(m):
    # stock cpufreq cdev (CPUn only): max_state 8; max-N = 8-N. Other devices keep max-N (max = that device max_state).
    parts=[]
    for x in m.split('; '):
        if '->CPU' in x:
            x=re.sub(r'max-(\d)',lambda g:'%d(max-%s)'%(8-int(g.group(1)),g.group(1)),x)
        parts.append(x)
    return '; '.join(parts)
hdr=['id','zone','sensor (tsens0 = /soc/tsens@4410000, phandle 0x23)','trips name=temp mC','hysteresis mC (per trip, same order)','type / governor / polling (passive ms, poll ms) / flags','cooling map (node:trip->device[min..max]; CPUn = thermal-cpufreq cdev, stock max_state 8)','file:line','GT6 overlay changes','label (RAW/RUNTIME/DOC/CALC/INFERENCE/UNKNOWN)','command id']
out=[ '\t'.join(hdr) ]
for i,l in enumerate(open(src)):
    z,s,trips,gov,pol,extra,maps,lines=l.rstrip('\n').split('\t')
    tn=[];hy=[];ty=set()
    for t in trips.split('; '):
        n,v=t.split('=')
        temp,h,typ=v.split('/')
        tn.append('%s=%s'%(n,temp)); hy.append(h); ty.add(typ)
    a,b=lines.split('-')
    flags=extra.replace('phandle','').strip(',') or '-'
    out.append('\t'.join(['TZ.%02d'%(i+1),z,s,'; '.join(tn),'; '.join(hy),'%s / %s / %s / %s'%('+'.join(sorted(ty)),gov,pol,flags),st(maps),'re_drivers/inputs/base_dtb0.dts:%s-%s'%(a,b),ov.get(z,'none'),'RAW' if z not in ov else 'RAW + RUNTIME','C02 C04'+(' R02' if z in ov else '')]))
open(dst,'w').write('\n'.join(out)+'\n')
print(len(out)-1)
