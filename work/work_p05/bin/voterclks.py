import sys;sys.path.insert(0,'.');from kv import *
# trinket_clks[] entries past num_rpm_clks: clk_hw * inside struct clk_voter (hw at +0x8)
# clk_init_data: name(+0) ops(+8) parent_names(+0x10) num_parents(+0x18)
a=S['trinket_clks']
for i in range(0x5e,0xaa):
    e=a+8*i
    if e not in rel: continue
    hw=rel[e]; init=ptr(hw+0x10); name=cstr(ptr(init)); pn=ptr(init+0x10); par=cstr(ptr(pn)) if pn else None
    print('idx\t0x%x\t%d\tentry\t%s\thw\t%s\tname\t%s\tparent\t%s\tops\t%s'%(i,i,hex(e),sym(hw),name,par,sym(ptr(init+8))))
