import sys,os,glob;sys.path.insert(0,'.');from kel import *
import toc
lo,hi=int(sys.argv[1],16),int(sys.argv[2],16); skip=set(sys.argv[4].split(',')) if len(sys.argv)>4 else set()
out=[]
n=0
for a,t,nm in SYMS:
    if not (lo<=a<hi) or t not in 'Tt': continue
    if nm in skip: continue
    fs=glob.glob('../decomp4/0x%x_*.c'%a)
    if not fs:
        out.append('/* %s @ 0x%x : UNKNOWN: no decompile output */\n'%(nm,a)); continue
    txt=open(fs[0]).read()
    txt=txt.split('\n',1)[1]          # drop ghidra header comment
    body=toc.clean(txt).strip('\n')
    out.append('/* %s @ 0x%x  [decompiler-derived, cleaned; see method.tsv M-REC2] */\n%s\n'%(nm,a,body))
    n+=1
open(sys.argv[3],'w').write('\n'.join(out))
print(n)
