import sys
sys.path.insert(0,'.')
from vr import *
def cstr(va):
    return rd(va,64).split(b'\0')[0].decode()
base=0xffffff800a09b8e0
for i in range(220):
    p=q(base+8*i)
    if p==0: print(i,'NULL'); continue
    if p>>40!=0xffffff: print(i,'END?',hex(p)); break
    try:
        init=q(p+0x10); name=cstr(q(init))
    except Exception as e: name='ERR '+str(e)
    print(i,hex(i),hex(p),name)
