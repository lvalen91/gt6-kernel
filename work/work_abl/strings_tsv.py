#!/usr/bin/env python3
# Print ASCII (A) and UTF-16LE (U) strings with file offsets. Usage: strings_tsv.py <file>
import re, sys
d=open(sys.argv[1],'rb').read()
def esc(s): return s.replace('\\','\\\\').replace('\n','\\n').replace('\t','\\t').replace('\r','\\r')
for m in re.finditer(rb'[\x20-\x7e\t\n\r]{4,}\x00',d):
    print('%x\tA\t%s'%(m.start(),esc(m.group()[:-1].decode())))
for m in re.finditer(rb'(?:[\x20-\x7e\t\n\r]\x00){4,}\x00\x00',d):
    print('%x\tU\t%s'%(m.start(),esc(m.group()[:-2].decode('utf-16le'))))
