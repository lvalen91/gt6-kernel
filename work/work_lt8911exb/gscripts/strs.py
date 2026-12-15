import sys
d=open(sys.argv[1],'rb').read()
SEGS=[(0xffffff8008080000,0x240,0x1c6e518),(0xffffff8009f51078,0x1c6e758,0x2aa188)]
for x in sys.argv[2:]:
    a=int(x,16)
    for va,off,sz in SEGS:
        if va<=a<va+sz:
            o=off+a-va; s=d[o:o+200].split(b'\0')[0]
            print('%x\tfileoff=0x%x\t%r'%(a,o,s.decode('latin1')))
