import sys,struct,hashlib
PK=sys.argv[1]
def der_len(d,o):
    l=d[o+1]
    if l<0x80: return 2,l
    n=l&0x7f; return 2+n,int.from_bytes(d[o+2:o+2+n],'big')
for p in sys.argv[2:]:
    d=open(p,'rb').read()
    # hash seg at 0x1000 (ELF ph); header v6
    h=d[0x1000:0x1000+0x8000]
    w=struct.unpack_from('<12I',h,0)
    o=48+w[10]+w[11]+w[5]   # code_size = hash table size
    o+=w[2]; qchain=(o,w[3]); o+=w[3]; o+=w[7]; ochain=(o,w[9])
    print("###",p,"sha256",hashlib.sha256(d).hexdigest())
    for nm,(co,cl) in (('qti',qchain),('oem',ochain)):
        x=co; i=0
        while x<co+cl and h[x]==0x30:
            hl,l=der_len(h,x); c=h[x:x+hl+l]
            # subject CN crude
            cn=[s for s in c.split(b'\x06\x03\x55\x04\x03')[1:]]
            cns=[s[2:2+s[1]].decode('latin1') for s in cn]
            s384=hashlib.sha384(c).hexdigest(); s256=hashlib.sha256(c).hexdigest()
            print(f"  {nm} cert{i} len={len(c)} CNs={cns} sha384={s384[:16]}.. eqPK={s384==PK or s256==PK[:64]}")
            x+=hl+l; i+=1
