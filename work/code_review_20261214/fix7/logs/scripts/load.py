import csv,os
A='/Volumes/stuff/projects/GT6-Kernel/work/ste_audit/'
def raw(f):
    return [l.split('\t') for l in open(A+f,newline='').read().split('\n') if l][1:]
def load():
    """Return list of dict(src, n, file, row, col, old, new, rule, kind). The audit files are read as raw TSV (no quote rules)."""
    out=[]
    for n,r in enumerate(raw('re_changes.tsv'),2):
        out.append(dict(src='re_changes.tsv',n=n,file='re/'+r[0],row=r[1],col=r[2],old=r[3],new=r[4],rule=r[5],kind=''))
    for n,r in enumerate(raw('platform_changes.tsv'),2):
        out.append(dict(src='platform_changes.tsv',n=n,file=r[0],row=r[1],col=r[2],old=r[3],new=r[4],rule=r[5],kind=''))
    for n,r in enumerate(raw('linux618_changes.tsv'),2):
        out.append(dict(src='linux618_changes.tsv',n=n,file='linux-6.18/'+r[1],row=r[2]+' -> '+r[3],col=r[4],old=r[5],new=r[6],rule='',kind=r[0]))
    for n,r in enumerate(raw('residual_changes.tsv'),2):
        out.append(dict(src='residual_changes.tsv',n=n,file=r[0],row=r[1],col=r[2],old=r[3],new=r[4],rule=r[5],kind=''))
    for n,r in enumerate(raw('docs_changes.tsv'),2):
        out.append(dict(src='docs_changes.tsv',n=n,file=r[0],row=r[1],col='-',old=r[2],new=r[3],rule=r[4],kind=''))
    return out
