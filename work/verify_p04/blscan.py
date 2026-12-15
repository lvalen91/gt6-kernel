import sys,struct,bisect
sys.path.insert(0,'.')
from elf import *
syms=[]
for l in open('/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs/kallsyms_54.map'):
    p=l.split()
    if len(p)>=3 and p[1] in 'tTwW': syms.append((int(p[0],16),p[2]))
syms.sort(); sa=[s[0] for s in syms]
def sym(a):
    i=bisect.bisect_right(sa,a)-1; return '%s+%#x'%(syms[i][1],a-syms[i][0])
va,off,fs,ms=segs[0]
tg=set(int(x,16) for x in sys.argv[1:] if x.startswith("0x"))
import array
W=array.array('I',B[off:off+fs-fs%4])
for i,w in enumerate(W):
    op=w>>26
    if op in (0x25,0x05):
        imm=w&0x3ffffff
        if imm&0x2000000: imm-=0x4000000
        pc=va+4*i; t=(pc+imm*4)&0xffffffffffffffff
        if t in tg: print('BL' if op==0x25 else 'B ',hex(pc),sym(pc),'->',hex(t))
