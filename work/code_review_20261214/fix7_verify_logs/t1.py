import random,re,sys
P='/Volumes/stuff/projects/GT6-Kernel/'
A=P+'work/ste_audit/'
D=[l.split('\t') for l in open(P+'work/code_review_20261214/fix7/decisions.tsv',newline='').read().split('\n')[1:] if l]
def audit(src,n):
    r=open(A+src,newline='').read().split('\n')[int(n)-1].split('\t')
    if src=='linux618_changes.tsv': return r[5],r[6]
    if src in('re_changes.tsv','platform_changes.tsv','residual_changes.tsv'): return r[3],r[4]
def lno(src,row):
    m=re.match(r'L(\d+)\b',row) or re.search(r'\(line (\d+)\)',row) or re.search(r'-> row (\d+)',row)
    return int(m.group(1)) if m else None
def show(d):
    src,n,f,row,col,cls,dec,state,why=d
    old,new=audit(src,n)
    ln=lno(src,row)
    L=open(P+f,newline='').read().split('\n')
    line=L[ln-1] if ln and ln<=len(L) else ''
    exp=old if dec.startswith('reverted') else new
    other=new if dec.startswith('reverted') else old
    print('##',src+':'+n,'|',f,'L%s'%ln,'|',col,'|',cls,'|',dec)
    print('  OLD:',old); print('  NEW:',new)
    print('  expected in line:',exp in line,'| other text in line:',other in line and other not in exp)
    cells=[c for c in line.split('\t') if exp in c or other in c]
    for c in cells: print('  CELL:',c[:600])
    print('  WHY:',why[:300])
seed=int(sys.argv[1])
rnd=random.Random(seed)
ab=[d for d in D if d[5]!='c']; c=[d for d in D if d[5]=='c']
mode=sys.argv[2]
if mode=='sample':
    sa=rnd.sample(ab,25); sc=rnd.sample(c,25)
    print('seed',seed,'class a/b population',len(ab),'class c population',len(c))
    print('=== class a/b sample'); [show(d) for d in sa]
    print('=== class c sample'); [show(d) for d in sc]
else:
    keys=sys.argv[3:]
    for d in D:
        if d[0]+':'+d[1] in keys: show(d)
