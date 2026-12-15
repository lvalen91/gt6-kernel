import sys,re,collections
for p in open(sys.argv[1]).read().split():
    if not p.endswith('.tsv'): continue
    lines=open(p,encoding='utf-8').read().split('\n')
    hdr=lines[0].split('\t'); u=collections.defaultdict(set)
    for l in lines[1:]:
        for j,c in enumerate(l.split('\t')):
            if len(re.findall(r'\b[A-Za-z]{2,}\b',c))>=3: u[j].add(c)
    print(p, ' | '.join(f"{hdr[j] if j<len(hdr) else j}:{len(s)}" for j,s in sorted(u.items())))
