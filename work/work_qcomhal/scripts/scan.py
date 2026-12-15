import sys,os,re,subprocess,hashlib
V=sys.argv[1]; W=sys.argv[2]
ST='/opt/homebrew/Cellar/llvm/23.1.7_1/bin/llvm-strings'
pats=[('node',re.compile(r'(/dev/[A-Za-z0-9_\-./%]+)')),
('sysfs',re.compile(r'(/sys/[A-Za-z0-9_\-./%:,]+)')),
('procfs',re.compile(r'(/proc/[A-Za-z0-9_\-./%]+)')),
('debugfs',re.compile(r'(/d/[A-Za-z0-9_\-./%]+)')),
('uapi_hdr',re.compile(r'((?:linux|media|uapi|sound|msm)[A-Za-z0-9_/]*/[A-Za-z0-9_]+\.h|msm_[a-z0-9_]+\.h|ion\.h|kgsl\.h)')),
('ioctl_name',re.compile(r'\b((?:ION|KGSL|MSMFB|MDP|VIDIOC|MSM_[A-Z]+|QSEECOM|SMCINVOKE|FASTRPC|IPA|RMNET|WAN|AUDIO|SNDRV|DMA_HEAP|DRM|SDE|CAM|CSID|VFE)_IOC[A-Z0-9_]*|IOCTL_[A-Z0-9_]+|(?:QSEECOM|IPA|KGSL|ION|MSM_AUDIO|SNDRV_CTL)_IOCTL_[A-Z0-9_]+)')),
('netlink',re.compile(r'\b(NETLINK_[A-Z0-9_]+|nl80211|cld80211|RTM_[A-Z]+|GENL[A-Z_]*|AF_QIPCRTR|IPA_NL|rmnet_[a-z_]+|qrtr|QRTR)\b')),
]
out=open(W+'/strings_hits.tsv','w'); out.write('file\tsha256\tkind\toffset_hex\tmatch\tfull_string\n')
for line in open(W+'/members.tsv'):
    rel=line.split('\t')[0]; p=os.path.join(V,rel)
    h=hashlib.sha256(open(p,'rb').read()).hexdigest()
    r=subprocess.run([ST,'-a','-t','x','-n','4',p],capture_output=True,text=True,errors='replace')
    seen=set()
    for l in r.stdout.splitlines():
        l=l.strip(); 
        if ' ' not in l: continue
        off,s=l.split(' ',1)
        for k,rx in pats:
            for m in rx.findall(s):
                key=(k,m,off)
                if key in seen: continue
                seen.add(key)
                out.write('\t'.join([rel,h,k,'0x'+off,m,s[:200].replace('\t',' ')])+'\n')
print('done')
