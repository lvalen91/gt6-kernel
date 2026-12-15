import re,sys
# find adrp/add pairs that resolve to target addresses
L=[(int(m.group(1),16),m.group(2)) for m in (re.match(r'\s+([0-9a-f]+):\s+(.*)',l) for l in open(sys.argv[1])) if m]
targets={int(x,16) for x in sys.argv[2:]}
pg={}
for a,t in L:
    m=re.match(r'adrp\s+(x\d+), 0x([0-9a-f]+)',t)
    if m: pg[m.group(1)]=int(m.group(2),16);continue
    m=re.match(r'add\s+(x\d+), (x\d+), #0x([0-9a-f]+)',t)
    if m and m.group(2) in pg:
        v=pg[m.group(2)]+int(m.group(3),16)
        if v in targets: print('%x -> %x'%(a,v))
