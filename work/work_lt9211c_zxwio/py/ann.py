import sys,re,os;sys.path.insert(0,'.');from kel import *
src,dst=sys.argv[1],sys.argv[2]; os.makedirs(dst,exist_ok=True)
def desc(v):
    try: b=rd(v,200)
    except Exception: return None
    s=b.split(b'\0')[0]
    pre=''
    if len(s)>=2 and s[0]==1: pre='<KERN_%s>'%chr(s[1]); s=s[2:]
    if (rd(v-1,1)==b'\0' or len(s)>=4) and v>=0xffffff8009000000 and v<0xffffff800a000000 and all(32<=c<127 or c in (9,10,13) for c in s):
        return pre+'"%s"'%s.decode().replace('\n','\\n').replace('\r','\\r').replace('*/','*_/')
    return sym(v)
for fn in sorted(os.listdir(src)):
    t=open(os.path.join(src,fn)).read()
    def rep(m):
        v=int(m.group(0),16); d=desc(v)
        return m.group(0)+('/*%s*/'%d if d else '')
    t=re.sub(r'0xffffff80[0-9a-f]{8}',rep,t)
    open(os.path.join(dst,fn),'w').write(t)
