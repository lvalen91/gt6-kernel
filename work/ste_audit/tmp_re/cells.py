import sys,re,collections
cnt=collections.Counter(); where={}
for p in open(sys.argv[1]).read().split():
    if not p.endswith('.tsv'): continue
    for i,line in enumerate(open(p,encoding='utf-8')):
        if i==0: continue
        for j,c in enumerate(line.rstrip('\n').split('\t')):
            words=re.findall(r'\b[A-Za-z]{2,}\b',c)
            if len(words)>=3:
                cnt[c]+=1; where.setdefault(c,(p,i+1,j))
print(len(cnt), sum(len(c) for c in cnt))
pf=collections.Counter()
for c in cnt: pf[where[c][0]]+=1
for k,v in pf.most_common(): print(v,k)
