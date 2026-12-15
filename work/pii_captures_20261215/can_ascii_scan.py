# Decode hex byte runs in text lines to ASCII; report VIN-like and long ASCII runs (masked/hashed only).
import os,re,sys,hashlib,collections
ROOT=sys.argv[1]
HEX=re.compile(r'(?:(?:0x)?[0-9A-Fa-f]{2}[ ,]+){6,}(?:0x)?[0-9A-Fa-f]{2}')
VIN=re.compile(rb'[A-HJ-NPR-Z0-9]{17}')
ALN=re.compile(rb'[A-Za-z0-9]{8,}')
res=collections.Counter(); first={}
for dp,dn,fn in os.walk(ROOT):
  for f in fn:
    if not f.endswith(('.txt','.log','.tsv')): continue
    p=os.path.join(dp,f); rel=os.path.relpath(p,ROOT)
    for i,l in enumerate(open(p,'r',errors='replace'),1):
      for m in HEX.finditer(l):
        bs=bytes(int(x,16) for x in re.findall(r'(?:0x)?([0-9A-Fa-f]{2})',m.group(0)))
        for r,cat in ((VIN,'CAN_VIN_LIKE'),(ALN,'CAN_ASCII_RUN8')):
          for v in r.finditer(bs):
            s=v.group(0).decode()
            if cat=='CAN_VIN_LIKE' and not (re.search('[A-Z]',s) and re.search('[0-9]',s)): continue
            k=(rel,cat,s[:2]+'***',hashlib.sha256(s.encode()).hexdigest()[:16]); res[k]+=1; first.setdefault(k,i)
for k,c in sorted(res.items()): print('\t'.join(k),first[k],c,sep='\t')
print('TOTAL',len(res))
