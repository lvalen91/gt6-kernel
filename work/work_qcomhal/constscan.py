import sys,re,subprocess
OD='/opt/homebrew/Cellar/llvm/23.1.7_1/bin/llvm-objdump'
p=sys.argv[1]; typ=int(sys.argv[2],0); thumb=len(sys.argv)>3
r=subprocess.run([OD,'-d','--no-show-raw-insn']+(['--triple=thumbv7-linux-androideabi'] if thumb else [])+[p],capture_output=True,text=True,errors='replace')
lo={}; out={}
for l in r.stdout.splitlines():
    m=re.match(r'\s*([0-9a-f]+):\s+(mov|movw|movk|movt)\s+([wr]\d+), #(0x[0-9a-f]+|\d+)(, lsl #16)?',l)
    if not m: continue
    a,op,reg,v,sh=m.groups(); v=int(v,0)
    if op in('mov','movw') and not sh: lo[reg]=(a,v)
    elif op in('movk','movt') and reg in lo:
        a0,l0=lo.pop(reg); val=(v<<16)|l0
        if (val>>8)&0xff==typ and (val>>30)&3: out.setdefault(val,a0)
for val,a in sorted(out.items()):
    d=(val>>30)&3; print('%s\t0x%s\t0x%08x\t%s\tnr=%d\tsize=%d'%(p.split('vendor_fs/')[-1],a,val,{1:'_IOW',2:'_IOR',3:'_IOWR'}[d],val&0xff,(val>>16)&0x3fff))
