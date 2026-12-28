import sys; import os; sys.path.insert(0,os.environ['HARNESS'])
from f4emu import *
H={0x30E:0x08007ec0,0x31E:0x08008378,0x34E:0x08007fc8,0x37A:0x0800942c,0x3C9:0x08008138,0x30A:0x0800885c,0x332:0x08008ae0,0x33A:0x08009110}
WATCH=(0x20001340,0x20001400)
def fresh(mode=0):
    f=F4(); f.w8(0x2000134b,mode); return f
def rx(f,id_,data):
    m=struct.pack('<II',id_,0)+bytes([0,0,8])+bytes(data)+b'\0'
    f.u.mem_write(0x2000F000,m)
    before=f.rd(WATCH[0],WATCH[1]-WATCH[0])
    f.uart.clear(); f.call(H[id_],0x2000F000)
    for _ in range(6): f.call(Q1_CONSUMER)
    after=f.rd(WATCH[0],WATCH[1]-WATCH[0])
    diff=['%08x:%02x->%02x'%(WATCH[0]+i,before[i],after[i]) for i in range(len(before)) if before[i]!=after[i]]
    return diff,[u.hex(' ') for u in f.uart]
mode=int(sys.argv[1]) if len(sys.argv)>1 else 0
for id_ in sorted(H):
    f=fresh(mode)
    d0,u0=rx(f,id_,[0]*8)
    print('mode=%d id=0x%03X zero-frame | RAM %s | UART %s'%(mode,id_,' '.join(d0),' ; '.join(u0)))
    for bit in range(64):
        f=fresh(mode); rx(f,id_,[0]*8)
        data=[0]*8; data[bit//8]|=1<<(bit%8)
        d,u=rx(f,id_,data)
        if d or u:
            print('mode=%d id=0x%03X D%d.b%d (data %s) | RAM %s | UART %s'%(mode,id_,bit//8,bit%8,bytes(data).hex(' '),' '.join(d),' ; '.join(u)))
