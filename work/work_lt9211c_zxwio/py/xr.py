import sys, pickle; sys.path.insert(0,'.'); from kel import *
calls,adr=pickle.load(open('xref.pkl','rb'))
def xto(t):
    return [(s,k) for s,d,k in calls if d==t]+[(s,k) for s,d,k in adr if d==t]
if __name__=='__main__':
    for a in sys.argv[1:]:
        t=NAME[a] if a in NAME else int(a,16)
        r=xto(t)
        print('%s %x : %d refs'%(a,t,len(r)))
        for s,k in r: print('   %x %s %s'%(s,k,sym(s)))
