import sys; import os; sys.path.insert(0,os.environ['HARNESS'])
from f4emu import *
def run(v136f,v1370):
    f=F4(); f.w8(0x2000136f,v136f); f.w8(0x20001370,v1370)
    out={}
    for ev in range(0,0x16):
        for arg in (0,1):
            try: out[(ev,arg)]=f.q1(ev,arg,n=4)
            except Exception as e: out[(ev,arg)]=['ERR %s'%e]
    return out
a=run(0,0); b=run(0x59,0x09)
for k in sorted(a):
    if a[k]!=b[k]: print('q1 ev 0x%02x arg %d: 136f=00,1370=00 -> %s | 136f=59,1370=09 -> %s'%(k[0],k[1],a[k],b[k]))
print('done')
# also CAN TX jobs: does any q0 job read 136f/1370?
def runq0(v):
    f=F4(); f.set_can_running(); f.w8(0x2000133c,1); f.w8(0x2000136f,v); f.w8(0x20001370,v)
    res={}
    for ev in range(0,0x1a):
        f.can.clear(); f.call(0x08005238,0,ev,0); f.call(Q0_CONSUMER); res[ev]=f.can_str()
    return res
x=runq0(0); y=runq0(0x59)
for k in x:
    if x[k]!=y[k]: print('q0 job 0x%02x differs: %s | %s'%(k,x[k],y[k]))
print('done q0')
