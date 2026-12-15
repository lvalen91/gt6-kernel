# Cross-check lane_regs_sm6125 (C source) against the vmlinux csiphy_v3_5_3ph table
# and the field offsets used by msm_csiphy_2phase_lane_config.
import sys,re
sys.path.insert(0,'<SCRATCH>/2fd545a1-7f73-4e65-82d6-7797578ac23e/scratchpad/re/work_camss/tools')
from vm import *
T=S('csiphy_v3_5_3ph')
def e(i): return u32(T+8*i), u32(T+8*i+4)
# ctrl_reg offsets read by msm_csiphy_2phase_lane_config, minus 0x70 = 3ph table offset
seq_data=[0x230,0x228,0x238,('misc',0x1f0),0x248,0x208,('settle',0x210),0x200,0x220,0x240,0x250]
seq_clk =[0x230,0x228,0x238,('misc',0x1f0),0x248,0x208,('settle',0x210),('abs',0x268),0x218,0x220,0x240,0x250]
exp=[]
for base,clk in ((0,0),(0x700,1),(0x200,0),(0x400,0),(0x600,0)):
    for it in (seq_clk if clk else seq_data):
        if isinstance(it,tuple):
            k,off=it; a,v=e((off-0x70)//8)
            if k=='misc': exp.append((base+a, 4 if clk else 0,'D'))
            elif k=='settle': exp.append((base+a,0,'S'))
            elif k=='abs': exp.append((a,v,'D'))
        else:
            a,v=e((it-0x70)//8); exp.append((base+a,v,'D'))
src=open(sys.argv[1]).read()
blk=src[src.index('lane_regs_sm6125[] = {'):]; blk=blk[:blk.index('};')]
got=[(int(a,16),int(v,16),'S' if 'SETTLE' in t else 'D') for a,v,t in re.findall(r'\{(0x[0-9a-f]+), (0x[0-9a-f]+), 0x00, (\w+)\}',blk)]
print('entries expected %d, source %d'%(len(exp),len(got)))
bad=[(i,x,y) for i,(x,y) in enumerate(zip(exp,got)) if x!=y]
print('mismatches',len(bad),bad[:5])
