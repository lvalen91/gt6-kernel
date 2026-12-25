import sys, struct, os
d=sys.argv[1]; B=4096
for l in "sda sdb sdc sdd sde sdf".split():
    p=open(os.path.join(d,f"gpt_primary_{l}.bin"),"rb").read()
    first,last=struct.unpack_from("<QQ",p,B+40); ent_lba,n,esz=struct.unpack_from("<QII",p,B+72)
    parts=[]
    for i in range(n):
        e=p[ent_lba*B+i*esz:ent_lba*B+(i+1)*esz]
        if e==b"\0"*esz: continue
        s,en=struct.unpack_from("<QQ",e,32); name=e[56:128].decode("utf-16le").rstrip("\0")
        parts.append((s,en,name))
    parts.sort(); gaps=[]; cur=6
    cur=6  # LBA0-5 captured in gpt_primary_<lun>.bin
    for s,en,name in parts:
        if s>cur: gaps.append((cur,s-1))
        cur=max(cur,en+1)
    tot=struct.unpack_from("<Q",p,B+32)[0]+1
    if cur< tot-5: gaps.append((cur,tot-6))
    print(l,"first_usable=%d last_usable=%d nparts=%d"%(first,last,len(parts)),"uncovered_4k_blocks="+";".join("%d-%d(%d)"%(a,b,b-a+1) for a,b in gaps) if gaps else "uncovered=none", "zero_type_guid_parts:", ["%s %d-%d"%(x[2],x[0],x[1]) for x in parts if x[2]=="last_parti"])
