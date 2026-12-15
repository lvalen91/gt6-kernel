import sys,subprocess,bisect
IN='/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs/'
syms=[]
for l in open(IN+'kallsyms_54.map'):
    p=l.split()
    if len(p)>=3: syms.append((int(p[0],16),p[2]))
syms.sort()
addrs=[a for a,_ in syms]
name=sys.argv[1]
if name.startswith('0x'):
    a=int(name,16); i=bisect.bisect_right(addrs,a)-1
else:
    i=[k for k,(a,n) in enumerate(syms) if n==name][0]
s=syms[i][0]; j=i+1
while syms[j][0]==s: j+=1
e=syms[j][0]
print('#',syms[i][1],hex(s),hex(e))
out=subprocess.run(['/opt/homebrew/Cellar/llvm/23.1.7_1/bin/llvm-objdump','-d','--no-show-raw-insn','--start-address=%#x'%s,'--stop-address=%#x'%e,IN+'vmlinux54.elf'],capture_output=True,text=True).stdout
import re
def rep(m):
    v=int(m.group(1),16); k=bisect.bisect_right(addrs,v)-1
    return m.group(0)+' <%s+%#x>'%(syms[k][1],v-syms[k][0]) if k>=0 else m.group(0)
for l in out.splitlines():
    if re.match(r'\s*ffffff',l):
        l=re.sub(r'\b(?:bl|b)\s+0x(ffffff[0-9a-f]+)', rep, l)
        print(l)
