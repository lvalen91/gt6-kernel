import os,re,sys,collections
os.chdir('/Volumes/stuff/projects/GT6-Kernel')
T='work/ste_audit/tmp_residual/orig'
pats=[r'\b0x[0-9a-fA-F]+\b',r'\b\d[\d.,]*\b',r'\S+\.(?:c|h|dts|dtsi|tsv|txt|img|efi|so|xml|yaml|md):\d+',r'\b[0-9a-fA-F]{64}\b',r'"[^"\n]*"',r'`[^`\n]*`']
fail=0; nfiles=0
for root,_,fs in os.walk(T):
    for fn in fs:
        o=os.path.join(root,fn); f=os.path.relpath(o,T); nfiles+=1
        a=open(o,encoding='utf-8').read(); b=open(f,encoding='utf-8').read()
        if f.endswith('.tsv'):
            ra=a.rstrip('\n').split('\n'); rb=b.rstrip('\n').split('\n')
            if len(ra)!=len(rb): print('ROWCOUNT',f,len(ra),len(rb)); fail+=1; continue
            for i,(x,y) in enumerate(zip(ra,rb),1):
                cx=x.split('\t'); cy=y.split('\t')
                if len(cx)!=len(cy): print('COLS',f,i); fail+=1
                if cx[0]!=cy[0]: print('ROWID',f,i); fail+=1
        else:
            if a.count('\n')!=b.count('\n'): print('LINECOUNT',f); fail+=1
        ca=collections.Counter(); cb=collections.Counter()
        for p in pats:
            ca.update(re.findall(p,a)); cb.update(re.findall(p,b))
        ca.update(t for t in a.split() if '/' in t); cb.update(t for t in b.split() if '/' in t)
        for t in ca:
            if cb[t]==0: print('LOST',f,repr(t)); fail+=1
print('files',nfiles,'failures',fail); sys.exit(1 if fail else 0)
