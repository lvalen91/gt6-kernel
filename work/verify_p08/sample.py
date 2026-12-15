import random,sys
d='/Volumes/stuff/projects/GT6-Kernel/re/platform/08_remoteprocs/'
rows=[]
for f in ['subsystems.tsv','reserved_memory.tsv','smp2p_glink.tsv','rmtfs.tsv','firmware_images.tsv']:
    L=open(d+f).read().splitlines()[1:]
    for l in L:
        if l.strip(): rows.append((f,l.split('\t')[0]))
random.seed(1222)
s=random.sample(rows,10)
print(len(rows))
for r in s: print(*r)
