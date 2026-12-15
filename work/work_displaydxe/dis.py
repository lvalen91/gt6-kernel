import re,sys
L=[(int(m.group(1),16),re.sub(r'<.text[^>]*>','',m.group(2)).strip()) for m in (re.match(r'\s+([0-9a-f]+):\s+(.*)',l) for l in open(sys.argv[1])) if m]
for r in sys.argv[2:]:
    lo,hi=[int(x,16) for x in r.split('-')]
    print('==',r)
    for a,t in L:
        if lo<=a<hi: print('%x %s'%(a,re.sub(r'\s+',' ',t)))
