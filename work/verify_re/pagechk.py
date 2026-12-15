import sys,bisect
IN='/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs/'
syms=sorted((int(l.split()[0],16),l.split()[2]) for l in open(IN+'kallsyms_54.map') if len(l.split())>=3)
A=[a for a,_ in syms]
f=open(IN+'vmlinux54.elf','rb')
def rd(a,n):
    f.seek(0x240+a-0xffffff8008080000); return f.read(n)
for s in sys.argv[1:]:
    a=int(s,16); k=bisect.bisect_right(A,a)-1; base=syms[k][0]
    d=rd(base,a-base+2); page=None
    for i in range(0,a-base,2):
        if d[i]==0xff: page=d[i+1]
    print(s,'in',syms[k][1],'+%#x'%(a-base),'entry',d[a-base:a-base+2].hex(),'page_before',None if page is None else hex(page), 'entry_index',(a-base)//2)
