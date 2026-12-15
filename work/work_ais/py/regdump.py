import sys,struct
sys.path.insert(0,'<SCRATCH>/2fd545a1-7f73-4e65-82d6-7797578ac23e/scratchpad/re/work_ais/py')
from elfva import *
path=sys.argv[1]; va=int(sys.argv[2],16); n=int(sys.argv[3],0)
d,s=load(path); off=va2off(s,va)
for i in range(n):
    r,v,dl=struct.unpack_from('<HHI',d,off+i*8)
    print("%d\tva=0x%x\toff=0x%x\treg=0x%04x\tval=0x%04x\tdelay=%d"%(i,va+i*8,off+i*8,r,v,dl))
