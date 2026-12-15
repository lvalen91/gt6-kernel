import random,re
d='/Volumes/stuff/projects/GT6-Kernel/re/platform/08_remoteprocs/'
rows=[]
pat=re.compile(r'(\.(dts|txt|config|c|dtsi|h|tsv|yaml|dts)[^\s;]*:\d+|off 0x[0-9a-f]+|VA [0-9a-f]+|\+0x[0-9a-f]+|@\d+)')
for f in ['subsystems.tsv','reserved_memory.tsv','smp2p_glink.tsv','rmtfs.tsv','firmware_images.tsv']:
    L=open(d+f).read().splitlines()
    h=L[0].split('\t')
    for l in L[1:]:
        if not l.strip(): continue
        c=l.split('\t')
        # evidence column: 'evidence' or 'file:line'
        ei=[i for i,x in enumerate(h) if x in('evidence','file:line')][0]
        ev=c[ei] if ei<len(c) else ''
        if pat.search(ev): rows.append((f,c[0]))
random.seed(1222)
print(len(rows))
for r in random.sample(rows,10): print(*r)
