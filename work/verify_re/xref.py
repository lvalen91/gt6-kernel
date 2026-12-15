# usage: xref.py PAGEHEX OFFHEX  ; streams objdump of whole .kernel, reports uses of reg loaded via adrp PAGE then #OFF
import sys,subprocess,re,collections
page=sys.argv[1].lower(); off=sys.argv[2].lower()
p=subprocess.Popen(['/opt/homebrew/Cellar/llvm/23.1.7_1/bin/llvm-objdump','-d','--no-show-raw-insn','--no-leading-headers','/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs/vmlinux54.elf'],stdout=subprocess.PIPE,text=True,bufsize=1<<20)
regs={}; cnt=0; func=''
for l in p.stdout:
    if l.endswith('>:\n'): func=l.strip(); regs={}; continue
    m=re.match(r'\s*([0-9a-f]+):\s+(\S+)\s+(.*)',l)
    if not m: continue
    cnt+=1
    a,op,args=m.groups()
    if op=='adrp':
        r,t=args.split(',')[:2]
        if t.strip().split()[0]=='0x'+page: regs[r.strip()]=cnt
        else: regs.pop(r.strip(),None)
        continue
    for r,c in list(regs.items()):
        if cnt-c>200: regs.pop(r); continue
        if re.search(r'\[%s, #0x%s\]|%s, #0x%s\b'%(r,off,r,off),args):
            print(func,a,op,args.strip())
print('scanned',cnt)
