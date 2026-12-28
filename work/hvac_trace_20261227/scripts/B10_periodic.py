import sys; import os; sys.path.insert(0,os.environ['HARNESS'])
from emu import *
JOBS={6:'0x273',7:'0x2D3',8:'0x2D4',0xB:'0x342',0xC:'0x302'}
def job(f,ev,arg=0):
    f.can.clear(); f.call(0x08005238,0,ev,arg); f.call(Q0_CONSUMER); return f.can_str()
for mode in (0,1):
    f=Fw(); f.set_can_running(); f.w8(0x2000134b,mode)
    print('mode=%d boot periodic:'%mode, {JOBS[j]:job(f,j) for j in JOBS})
    print('mode=%d second run:'%mode, {JOBS[j]:job(f,j) for j in JOBS})
# mode 1: effect of keys on periodic 0x273
for K in (0x04,0x05,0x06,0x07,0x08,0x09,0x0A,0x0B,0x0C,0x0F,0x10,0x14,0x15):
    f=Fw(); f.set_can_running(); f.w8(0x2000134b,1)
    f.send_cmd(0x82,[K,0]); f.drain(80); f.can.clear()
    print('mode=1 after K=%02x: 0x273 %s | 136b=%02x 136d=%02x 1375=%02x 1377=%02x'%(K,job(f,6),f.u8(0x2000136b),f.u8(0x2000136d),f.u8(0x20001375),f.u8(0x20001377)))
# mode 1: repeated temp up to the top
f=Fw(); f.set_can_running(); f.w8(0x2000134b,1)
seq=[]
for i in range(20):
    f.send_cmd(0x82,[0x04,0]); f.drain(40); seq.append('%02x:%s'%(f.u8(0x2000136d),job(f,6)[0].split('] ')[1]))
print('mode=1 K=04 x20 (136d:0x273):',' | '.join(seq))
f=Fw(); f.set_can_running(); f.w8(0x2000134b,1)
seq=[]
for i in range(8):
    f.send_cmd(0x82,[0x06,0]); f.drain(40); seq.append('%02x/%02x:%s'%(f.u8(0x2000136b),f.u8(0x200007dd),job(f,6)[0].split('] ')[1]))
print('mode=1 K=06 x8 (136b/7dd:0x273):',' | '.join(seq))
