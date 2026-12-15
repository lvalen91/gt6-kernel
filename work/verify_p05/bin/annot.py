import re,sys
d=open('/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs/vmlinux54.elf','rb').read()
B=0xffffff8008080000; OFF=0x240
pages={}
for line in open(sys.argv[1]):
    m=re.search(r'adrp\s+(x\d+), (0x[0-9a-f]+)',line)
    if m: pages[m.group(1)]=int(m.group(2),16)
    m2=re.search(r'add\s+(x\d+), (x\d+), #(0x[0-9a-f]+)$',line.rstrip())
    ann=''
    if m2 and m2.group(2) in pages:
        va=pages[m2.group(2)]+int(m2.group(3),16); o=va-B+OFF
        if 0<=o<len(d):
            s=d[o:o+48].split(b'\0')[0]
            if s and all(32<=c<127 or c in (1,) for c in s): ann='  ; "%s" @%x'%(s.decode('latin1'),va)
    print(line.rstrip()+ann)
