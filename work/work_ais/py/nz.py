import sys
sys.path.insert(0,'<SCRATCH>/2fd545a1-7f73-4e65-82d6-7797578ac23e/scratchpad/re/work_ais/py')
from elfva import *
path,va,size=sys.argv[1],int(sys.argv[2],16),int(sys.argv[3],16)
d,s=load(path); off=va2off(s,va)
b=d[off:off+size]
i=0
while i<size:
    if b[i]!=0:
        j=i
        while j<size and any(b[j:j+16]): j+=16
        j=min(j,size)
        print("struct+0x%05x (va 0x%x, fileoff 0x%x) len 0x%x: %s"%(i,va+i,off+i,j-i,b[i:j][:96].hex()))
        i=j
    else: i+=1
