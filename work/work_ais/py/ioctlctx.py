import re,sys
for path in sys.argv[1:]:
    L=open(path).read().split('\n'); fn=None
    for i,l in enumerate(L):
        m=re.match(r'// ==== FUNC (\S+) @ (\S+)',l)
        if m: fn=m.group(1)+'@'+m.group(2)
        m=re.search(r'ioctl\(([^,]+),(0x[0-9a-f]+)',l)
        if m:
            ctx=' | '.join(re.findall(r'"([^"]{6,})"',' '.join(L[max(0,i-6):i+14])))[:400]
            print(f"{path.split('/')[-1]}\t{fn}\t{m.group(2)}\t{ctx}")
