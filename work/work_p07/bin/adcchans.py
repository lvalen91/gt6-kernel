import sys; sys.path.insert(0,sys.argv[1]); import kv
tab=int(sys.argv[2],16); n=int(sys.argv[3]); sz=int(sys.argv[4])
for i in range(n):
    b=tab+i*sz
    p=kv.ptr(b)
    if not p: continue
    name=kv.cstr(p)
    print('0x%02x\t%s\tpre=%d\ttype=%d\tmask=0x%x\tscale=%d\tva=%x\tptr_src=%s'%(i,name,kv.u32(b+8),kv.u32(b+12),kv.u64(b+16),kv.u32(b+24),b,'rela' if b in kv.rel else 'raw'))
