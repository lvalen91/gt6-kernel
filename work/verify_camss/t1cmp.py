import sys,re,struct
sys.path.insert(0,'.')
from vr import *
T=0xffffff80095fad08-0x70  # ctrl_reg base: ctrl_reg+0x70 = csiphy_v3_5_3ph (memcpy at 0xffffff8008b9a6c4)
def f(o): return struct.unpack('<I',rd(T+o,4))[0]
# sequence per msm_csiphy_2phase_lane_config 0xffffff8008b9cbe4..0xffffff8008b9cd64, hw_version 0x35, combo=0
exp=[]
for off,clk in [(0,0),(0x700,1),(0x200,0),(0x400,0),(0x600,0)]:
    L=[]
    L.append((f(0x230)+off,f(0x234),'DEF'))
    L.append((f(0x228)+off,f(0x22c),'DEF'))
    L.append((f(0x238)+off,f(0x23c),'DEF'))
    L.append((f(0x1f0)+off,4 if clk else 0,'DEF'))
    L.append((f(0x248)+off,f(0x24c),'DEF'))
    L.append((f(0x208)+off,f(0x20c),'DEF'))
    L.append((f(0x210)+off,None,'SETTLE'))
    if clk:
        L.append((f(0x268),f(0x26c),'DEF'))  # absolute, no lane offset
        L.append((f(0x218)+off,f(0x21c),'DEF'))
    else:
        L.append((f(0x200)+off,f(0x204),'DEF'))
    L.append((f(0x220)+off,f(0x224),'DEF'))
    L.append((f(0x240)+off,f(0x244),'DEF'))
    L.append((f(0x250)+off,f(0x254),'DEF'))
    exp+=L
pat=[]
src=open('/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/linux-6.18/soc_camera/0005-media-qcom-camss-add-sm6125.patch').read()
blk=src.split('lane_regs_sm6125[] = {')[1].split('};')[0]
for m in re.finditer(r'\{(0x[0-9a-f]+),\s*(0x[0-9a-f]+),\s*(0x[0-9a-f]+),\s*(\w+)\}',blk):
    pat.append((int(m[1],16),int(m[2],16),int(m[3],16),m[4]))
print('expected',len(exp),'patch',len(pat))
mm=0
for i,(e,p) in enumerate(zip(exp,pat)):
    ok = e[0]==p[0] and p[2]==0 and ((e[2]=='SETTLE' and p[3]=='CSIPHY_SETTLE_CNT_LOWER_BYTE') or (e[2]=='DEF' and p[3]=='CSIPHY_DEFAULT_PARAMS' and e[1]==p[1]))
    if not ok: mm+=1
    print(i+1,hex(e[0]),e[1] if e[1] is None else hex(e[1]),e[2],'|',hex(p[0]),hex(p[1]),p[2],p[3],'OK' if ok else 'MISMATCH')
print('mismatches',mm)
