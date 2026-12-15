import sys
d=open(sys.argv[1],'rb').read()
a0=int(sys.argv[2],16); a1=int(sys.argv[3],16)
SEGS=[(0xffffff8008080000,0x240,0x1c6e518),(0xffffff8009f51078,0x1c6e758,0x2aa188)]
for va,o,sz in SEGS:
    if va<=a0<va+sz: base=o+a0-va
b=d[base:base+(a1-a0)]
i=0
while i<len(b):
    j=b.find(b'\0',i)
    if j<0: break
    if j>i: print('%x\t%r'%(a0+i,b[i:j].decode('latin1')))
    i=j+1
