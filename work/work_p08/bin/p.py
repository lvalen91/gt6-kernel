import sys; sys.path.insert(0,'<SCRATCH>/2fd545a1-7f73-4e65-82d6-7797578ac23e/scratchpad/re/work_p07/bin')
import kv
def dumpq(nm,a,n):
    print(nm,'VA %x off %x'%(a,kv.v2o(a)))
    for k in range(0,n,8):
        r=kv.rel.get(a+k)
        print('  +0x%02x %016x %s'%(k,kv.u64(a+k),('REL-> %x %s'%(r,kv.sym(r))) if r else ''))
def ofid(b):
    i=0
    while True:
        e=b+i*0xc8
        c=kv.cstr(e+0x40)
        if not c: break
        dp=kv.ptr(e+0xc0)
        print('%d VA %x off %x compat=%r data=%x %s'%(i,e,kv.v2o(e),c,dp,kv.sym(dp) if dp else '-'))
        i+=1
