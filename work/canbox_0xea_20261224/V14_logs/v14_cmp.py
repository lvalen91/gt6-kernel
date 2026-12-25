from unicorn import *
from unicorn.arm_const import *
BASE=0x08001000
IMG=open('bin_in/dec.bin','rb').read()
u=Uc(UC_ARCH_ARM,UC_MODE_THUMB|UC_MODE_MCLASS)
u.mem_map(0x08000000,0x20000);u.mem_write(0x08000000,b'\xff'*0x20000)
u.mem_write(BASE,IMG);u.mem_write(0x0800FFF0,b'\xfe\xe7')
u.mem_map(0x20000000,0x10000);u.mem_map(0x40000000,0x30000)
u.mem_map(0xE0000000,0x100000);u.mem_map(0x1FFFF000,0x1000)
u.mem_write(0x08001214,b'\xfe\xe7');u.reg_write(UC_ARM_REG_SP,0x2000FF00)
u.emu_start(0x08001158|1,0x08001214,count=5000000)
def rd(a,n):return bytes(u.mem_read(a,n))
def dec(a,n):
    t=rd(a,n);return [(t[i],t[i+1]) for i in range(0,n,2)]
tables={'EA_init':(0x20000090,0x5F0),'DE_init':(0x200007b9,0x24),'BA_init':(0x2000076c,0x18)}
mine={}
for sec,(a,n) in tables.items():
    mine[sec]=dec(a,n)
# load E1
import csv
rows={'EA_init':[],'DE_init':[],'BA_init':[]}
with open('/Volumes/stuff/projects/GT6-Kernel/work/canbox_0xea_20261224/E1_pairs.tsv') as f:
    for line in f:
        if line.startswith('#') or line.startswith('section'):continue
        c=line.rstrip('\n').split('\t')
        if c[0] in rows:
            rows[c[0]].append((int(c[6],16),int(c[7],16)))
mism=0
for sec in rows:
    m=mine[sec];e=rows[sec]
    if len(m)!=len(e):
        print("LEN MISMATCH",sec,len(m),len(e));mism+=1;continue
    for i,(a,b) in enumerate(zip(m,e)):
        if a!=b:
            print("MISMATCH",sec,i,"mine",['%02x'%x for x in a],"E1",['%02x'%x for x in b]);mism+=1
    print("%s: %d pairs compared, match=%s"%(sec,len(m),len(m)-sum(1 for a,b in zip(m,e) if a!=b)))
print("TOTAL MISMATCHES:",mism)
# print 30 sampled EA pairs for the record
print("\n30 sampled EA pairs (idx: mine == E1):")
import random
idxs=list(range(0,760,26))[:30]
for i in idxs:
    print("  idx %3d  mine=%02x,%02x  E1=%02x,%02x  %s"%(i,mine['EA_init'][i][0],mine['EA_init'][i][1],rows['EA_init'][i][0],rows['EA_init'][i][1],"OK" if mine['EA_init'][i]==rows['EA_init'][i] else "DIFF"))
