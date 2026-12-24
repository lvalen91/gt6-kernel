import sys,re
# usage: sscan.py REGEX file...  (ASCII and UTF-16LE strings, min len 5, case-insensitive)
pat=re.compile(sys.argv[1].encode(),re.I)
for fn in sys.argv[2:]:
    d=open(fn,'rb').read()
    print("==",fn,len(d))
    for m in re.finditer(rb'[\x20-\x7e]{5,}',d):
        if pat.search(m.group()): print("A %x %s"%(m.start(),m.group().decode()))
    for m in re.finditer(rb'(?:[\x20-\x7e]\x00){5,}',d):
        s=m.group().decode('utf-16le')
        if pat.search(s.encode()): print("U %x %s"%(m.start(),s))
