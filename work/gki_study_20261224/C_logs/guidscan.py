import sys,struct,uuid,hashlib,os
SS=4096
B=sys.argv[1]  # edl backup root
bins=sys.argv[2:]
parts=[]
for lun in range(6):
    p=os.path.join(B,f"lun{lun}",f"gpt_main{lun}.bin"); d=open(p,'rb').read()
    elba,n,esz=struct.unpack_from('<QII',d,SS+72)
    for i in range(n):
        e=d[elba*SS+i*esz:elba*SS+(i+1)*esz]
        if e[:16]==b'\0'*16: continue
        fl,ll,attr=struct.unpack_from('<QQQ',e,32)
        parts.append((lun,e[56:128].decode('utf-16-le').rstrip('\0'),str(uuid.UUID(bytes_le=e[:16])),e[:16],str(uuid.UUID(bytes_le=e[16:32])),(ll-fl+1)*SS,attr))
data={}
for b in bins:
    d=open(b,'rb').read(); data[b]=d
    print(f"#bin\t{b}\t{len(d)}\t{hashlib.sha256(d).hexdigest()}")
print("lun\tname\ttype_guid\tunique_guid\tsize\tattr\t"+"\t".join(os.path.basename(b) for b in bins))
for lun,name,tg,tgb,ug,size,attr in parts:
    base=name[:-2] if name.endswith(('_a','_b')) else name
    cells=[]
    for b in bins:
        d=data[b]; hits=[]
        o=d.find(tgb)
        if o>=0: hits.append(f"guid@{o:#x}")
        for enc,pat in (('a',base.encode()),('u',base.encode('utf-16-le'))):
            # whole-word-ish: require non-alnum neighbours
            start=0; found=None
            while True:
                o=d.find(pat,start)
                if o<0: break
                step=2 if enc=='u' else 1
                pre=d[o-step:o] if o>=step else b'\0'
                post=d[o+len(pat):o+len(pat)+step]
                ok=lambda c: not (chr(c[0]).isalnum() or c[0]==0x5f) if c else True
                if ok(pre) and ok(post): found=o; break
                start=o+1
            if found is not None: hits.append(f"{enc}:{base}@{found:#x}")
        cells.append(",".join(hits) if hits else "-")
    print(f"{lun}\t{name}\t{tg}\t{ug}\t{size}\t{attr:#018x}\t"+"\t".join(cells))
