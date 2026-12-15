# usage: disf.py OUTDIR name... -> runs kdis on each function (length from next kallsyms entry)
import sys,subprocess,bisect
I='/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs'
K=I+'/kallsyms_54.map'; E=I+'/vmlinux54.elf'
A=sorted({int(l.split()[0],16) for l in open(K) if len(l.split())>=3})
S={}
for l in open(K):
    p=l.split()
    if len(p)>=3 and p[1] in 'tT': S.setdefault(p[2],int(p[0],16))
out=sys.argv[1]
for n in sys.argv[2:]:
    a=S[n]; nx=A[bisect.bisect_right(A,a)]; ln=nx-a
    r=subprocess.run(['python3','-I','<SCRATCH>/2fd545a1-7f73-4e65-82d6-7797578ac23e/scratchpad/re/work_p08/bin/kdis.py',E,K,'%x'%a,str(ln)],capture_output=True,text=True)
    open('%s/V_%s.dis'%(out,n),'w').write(r.stdout+r.stderr)
    print(n,'%x'%a,'len',ln,'lines',r.stdout.count('\n'))
