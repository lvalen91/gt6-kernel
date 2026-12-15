import sys,struct
sys.path.insert(0,'<SCRATCH>/2fd545a1-7f73-4e65-82d6-7797578ac23e/scratchpad/re/verify_p03')
from rd import rd
size=list(struct.unpack('<2i',rd(0xffffff800992d240,8)))
pdiv=list(struct.unpack('<4i',rd(0xffffff800992d248,16)))
clk=list(struct.unpack('<3I',rd(0xffffff80095744e0,12)))
print('pwm_size',size,'prediv',pdiv,'clk',clk)
def search(period):
    best=(1<<64)-1; x8=(1<<64)-1; cfg=None
    for si,sz in enumerate(size):
        cur=None
        pn=period>>sz
        for ci in (2,1,0):
            cp=(1000000000//clk[ci]) & 0xffffffff
            for pd in pdiv:
                base=pd*cp
                for e in range(8):
                    p=base<<e; diff=abs(pn-p)
                    if diff<best: best=diff; cur=[sz,clk[ci],pd,e,p]
        if cur is None: cur=[sz,None,None,None,0]  # slot unchanged in asm (stack garbage) - not reached here
        cur[4]*= (1<<sz)
        if (best<<sz)<x8: cfg=list(cur); x8=best<<sz
    # promote
    if cfg[0]<9 and cfg[3]>=9-cfg[0]: cfg[3]-=9-cfg[0]; cfg[0]=9
    return cfg
for p in (100000,106459,106496,80000):
    c=search(p); print(p,'-> size %d clk %d prediv %d exp %d best %d'%tuple(c))
d=40000; c=search(100000); v=(d<<c[0])//100000; print('pwm_value',min(v,(1<<c[0])-1))
bl=lambda b:(b//255)*4095+((b%255)*4095)//255
for b in (102,255,1):
    l=bl(b); du=(100000*l)//4095; v=(du<<9)//100000; print('b',b,'bl',l,'duty',du,'val',min(v,511))
