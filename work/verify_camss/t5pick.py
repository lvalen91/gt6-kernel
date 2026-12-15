import random
R=open('/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/linux-6.18/soc_camera/hw_inventory.tsv').read().split('\n')
items=[]
for n in range(4,14):
    c=R[n-1].split('\t')
    for x in c[2].split('; '): items.append((n,c[1],'reg',x.strip()))
    items.append((n,c[1],'irq',c[3].split(';')[0].strip()))
    for x in c[4].split('; '): items.append((n,c[1],'clk',x.strip()))
random.seed(1215)
print('population',len(items))
for it in random.sample(items,8): print(it)
