import sys,struct
sys.path.insert(0,sys.argv[1]); import vm
names=sys.argv[2].split(',')
tg={vm.addr(n):n for n in names}
tg={k:v for k,v in tg.items() if k}
base,o,sz=vm.secs[0]
d=vm.data[o:o+sz]
import array
words=array.array('I'); words.frombytes(d[:len(d)//4*4])
for i,w in enumerate(words):
    if (w & 0xfc000000) in (0x94000000,0x14000000):
        imm=w&0x3ffffff
        if imm&0x2000000: imm-=0x4000000
        t=base+i*4+imm*4
        if t in tg:
            pc=base+i*4
            print("%s\t%x\t%s\t%s"%("BL" if w>>26==0x25 else "B",pc,vm.sym(pc),tg[t]))
