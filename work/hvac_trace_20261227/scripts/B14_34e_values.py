import sys; import os; sys.path.insert(0,os.environ['HARNESS'])
from f4emu import *
def rx34e(data,unit=0):
    f=F4(); f.w8(0x2000134b,0); f.w8(0x20001398,unit)
    m=struct.pack('<II',0x34E,0)+bytes([0,0,8])+bytes(data)+b'\0'
    f.u.mem_write(0x2000F000,m); f.call(0x08007fc8,0x2000F000)
    r=f.q1(2,0,n=2)
    return r, f.u8(0x2000134b)
cases=[
 ('fan 1..7 (D4)',[[0x40,0x7F,0x40,0x7F,v,0x0A,0,0] for v in range(0,8)]),
 ('D5 mode nibble 0..15 (fan 3)',[[0x40,0x7F,0x40,0x7F,3,v,0,0] for v in range(0,16)]),
 ('ATC temps D0/D2 with D1=0x7F (fan 3)',[[t,0x7F,t2,0x7F,3,0x0A,0,0] for t,t2 in ((0,0),(1,1),(0x0E,0x0E),(0x30,0x30),(0x31,0x40),(0x54,0x54),(0x7D,0x7D),(0x7E,0x7E))]),
 ('MTC temp D1<0x7F (fan 3)',[[0x00,t,0x00,0x7F,3,0x0A,0,0] for t in (0,1,0x10,0x30,0x31,0x64,0x7E)]),
]
for name,lst in cases:
    print('== %s'%name)
    for d in lst:
        for unit in (0,1):
            r,mode=rx34e(d,unit)
            print('0x34E %s unit1398=%d -> %s mode134b=%d'%(bytes(d).hex(' '),unit,r,mode))
