import sys;sys.path.insert(0,'.')
from vr import *
base=0xffffff80095fad08
for i in range(0x260//8):
    a,d=struct.unpack('<II',rd(base+8*i,8))
    print(i,hex(base+8*i),hex(a),hex(d))
