import random,re,sys
D='/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/platform/03_backlight/'
pop=[]
for f in ['kernel_pwm_path.tsv','lpg_register_map.tsv','xbl_backlight_path.tsv','block_decision.tsv']:
    L=open(D+f).read().splitlines()
    for i,l in enumerate(L[1:],start=2):
        if re.search(r'0x[0-9a-fA-F]{3,}|\.\w+:\d+',l): pop.append((f,i,l.split('\t')[0]))
print(len(pop))
random.seed(1217)
for p in random.sample(pop,8): print(p)
