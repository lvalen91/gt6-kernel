import re,sys
for f in sys.argv[1:]:
    d=open(f,'rb').read()
    for k in [b'swen',b'lsmd',b'ssmd',b'uv\0\0',b'ldoa',b'smpa',b'disp_prim']:
        hits=[m.start() for m in re.finditer(re.escape(k),d)]
        print(f.split('/')[-1],k,len(hits),[hex(h) for h in hits[:30]])
