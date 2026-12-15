import sys,re
# usage: strsearch.py pattern file...   ASCII + UTF-16LE case-insensitive
pat=sys.argv[1]
for fn in sys.argv[2:]:
    d=open(fn,'rb').read()
    for m in re.finditer(pat.encode(),d,re.I):
        s=d.rfind(b'\0',max(0,m.start()-60),m.start())+1; e=d.find(b'\0',m.end()); 
        print(fn.split('/')[-1],'ascii',hex(m.start()),d[s:min(e,s+120)])
    u=b''.join(bytes([c,0]) if c!=0x2e else b'.\x00' for c in pat.encode())
    for m in re.finditer(re.escape(pat.encode('utf-16-le')),d,re.I):
        e=d.find(b'\0\0',m.end()); print(fn.split('/')[-1],'utf16',hex(m.start()),d[max(0,m.start()-40):e+1].decode('utf-16-le','replace'))
