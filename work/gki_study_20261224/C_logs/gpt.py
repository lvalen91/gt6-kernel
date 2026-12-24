import sys,struct,zlib,uuid,hashlib
SS=4096
for path in sys.argv[1:]:
    d=open(path,'rb').read()
    print(f"### {path} bytes={len(d)} sha256={hashlib.sha256(d).hexdigest()}")
    h=d[SS:SS+92]
    sig,rev,hsz,hcrc,_,cur,alt,first,last,dguid,elba,n,esz,ecrc=struct.unpack('<8sIIIIQQQQ16sQIII',h)
    hh=bytearray(d[SS:SS+hsz]); hh[16:20]=b'\0'*4
    print(f"sig={sig} hdr_crc_ok={zlib.crc32(hh)==hcrc} cur={cur} alt(backup hdr lba)={alt} first_usable={first} last_usable={last} entries_lba={elba} n={n} esz={esz}")
    ent=d[elba*SS:elba*SS+n*esz]
    print(f"entries bytes in file={len(ent)} of {n*esz}; entries_crc_ok={zlib.crc32(ent)==ecrc if len(ent)==n*esz else 'N/A (truncated)'}")
    parts=[]
    for i in range(len(ent)//esz):
        e=ent[i*esz:(i+1)*esz]
        t=e[:16]
        if t==b'\0'*16: continue
        fl,ll,attr=struct.unpack_from('<QQQ',e,32)
        name=e[56:128].decode('utf-16-le').rstrip('\0')
        parts.append((fl,ll,name,attr))
    parts.sort()
    used_end=first
    print("idx\tname\tfirst_lba\tlast_lba\tsize_bytes\tattr_hi16")
    for i,(fl,ll,name,attr) in enumerate(parts):
        print(f"{i}\t{name}\t{fl}\t{ll}\t{(ll-fl+1)*SS}\t{attr>>48:#x}")
    if parts:
        mx=max(p[1] for p in parts)
        print(f"free_after_last_partition_lba={mx+1}..{last} free_bytes={(last-mx)*SS} ({(last-mx)*SS/2**20:.1f} MiB)")
        # gaps
        prev=first
        for fl,ll,name,attr in parts:
            if fl>prev: print(f"gap before {name}: {prev}..{fl-1} {(fl-prev)*SS} bytes")
            prev=max(prev,ll+1)
    print(f"lun_total_bytes(approx alt+1)={(alt+1)*SS} ({(alt+1)*SS/2**30:.3f} GiB)")
