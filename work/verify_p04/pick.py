import random,re,sys
D='/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/platform/04_touch/'
rows=[]
for f in ['stock_driver','config_compare','dt_nodes','transform_check']:
    L=open(D+f+'.tsv').read().splitlines()
    for i,l in enumerate(L[1:],2):
        if re.search(r'0x[0-9a-f]{8,}|:\d+|\+0x[0-9a-f]+',l): rows.append((f,i,l.split('\t')[0]))
print(len(rows))
random.seed(1218)
for r in random.sample(rows,8): print(r)
