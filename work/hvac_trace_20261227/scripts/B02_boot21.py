import sys; import os; sys.path.insert(0,os.environ['HARNESS'])
from f4emu import *
f=F4()
print('q1 header after init', f.rd(0x20000886,2).hex())
names={0x20001346:'1346',0x2000134b:'134b(mode)',0x20001398:'1398'}
st=f.rd(0x20001340,0x70)
print('boot RAM 0x20001340..0x200013af:')
for i in range(0,0x70,16): print('  %08x: %s'%(0x20001340+i, st[i:i+16].hex(' ')))
print('boot 0x21 frame (q1 ev2 arg0):', f.q1(2,0,n=2))
print('boot 0x21 frame (q1 ev2 arg1):', f.q1(2,1,n=2))
