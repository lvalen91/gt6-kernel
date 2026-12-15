import random,re,glob,os
R='/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/'
folders=['kernel/lt8911exb','kernel/pr2000','kernel/xs9922b','kernel/lt8918','kernel/lt9211c','kernel/zxw_io','vendor/ais_camera','vendor/zxw_io_userspace','vendor/apps_audio_can_mcu','vendor/qcom_hal_interfaces']
pat=re.compile(r'(ffffff80[0-9a-f]{8}|\b0x[0-9a-fA-F]+\b|\boff(set)?[=:]\s*0x[0-9a-f]+|@0x[0-9a-f]+)')
for fo in folders:
    rows=[]
    for f in sorted(glob.glob(R+fo+'/*.tsv')):
        if os.path.basename(f)=='method.tsv': continue
        for i,l in enumerate(open(f,errors='replace'),1):
            if i==1: continue
            if pat.search(l): rows.append((os.path.basename(f),i,l.rstrip('\n')))
    random.seed(1213)
    pick=random.sample(rows,min(5,len(rows)))
    print('#####',fo,'eligible rows:',len(rows))
    for f,i,l in pick: print('%s:%d\t%s'%(f,i,l[:600]))
