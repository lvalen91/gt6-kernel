import sys;sys.path.insert(0,'.');from kv import *
import struct
# trinket_clks[] holds struct clk_hw * ; clk_hw sits at +0x20 inside struct clk_smd_rpm (base = entry-0x20)
desc=S['rpm_clk_trinket']; arr=ptr(desc); n=u64(desc+8)
print('desc_va\t%s\tarray\t%s\tnum\t%d'%(hex(desc),hex(arr),n))
def fourcc(x): return struct.pack('<I',x).rstrip(b'\0').decode('latin1')
for i in range(n):
    e=arr+8*i
    if e not in rel: print('idx\t%d\t0x%x\tNULL'%(i,i)); continue
    hw=rel[e]; b=hw-0x20
    w=[u32(b+4*k) for k in range(6)]
    try:
        init=ptr(hw+0x10); name=cstr(ptr(init))
    except Exception: name='?'
    print('idx\t%d\t0x%x\t%s\tbase\t%s\tres\t%s\tkey\t%s\tclk_id\t%d\tw3..5\t%s\tinit.name\t%s'%(i,i,sym(hw),hex(b),fourcc(w[0]),fourcc(w[1]),w[2],' '.join(hex(x) for x in w[3:6]),name))
