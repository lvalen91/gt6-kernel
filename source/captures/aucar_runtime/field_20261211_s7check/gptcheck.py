import sys, struct, zlib, os
d=sys.argv[1]; B=4096
for l in "sda sdb sdc sdd sde sdf".split():
    p=open(os.path.join(d,f"gpt_primary_{l}.bin"),"rb").read(); b=open(os.path.join(d,f"gpt_backup_{l}.bin"),"rb").read()
    def hdr(buf):
        sig,rev,hs,crc,_,cur,alt,first,last,guid,ent_lba,n,esz,ecrc=struct.unpack_from("<8sIIIIQQQQ16sQIII",buf)
        h=bytearray(buf[:hs]); h[16:20]=b"\0"*4
        return dict(sig=sig,cur=cur,alt=alt,first=first,last=last,ent_lba=ent_lba,n=n,esz=esz,ecrc=ecrc,hcrc_ok=(zlib.crc32(bytes(h))&0xffffffff)==crc)
    ph=hdr(p[B:2*B]); bh=hdr(b[4*B:5*B])
    pe=p[2*B:2*B+ph["n"]*ph["esz"]]; be=b[0:bh["n"]*bh["esz"]]
    print(l, "mbr_sig=%s"%p[510:512].hex(), "primary sig=%s hdrcrc=%s entcrc=%s cur=%d alt=%d" % (ph["sig"],ph["hcrc_ok"],(zlib.crc32(pe)&0xffffffff)==ph["ecrc"],ph["cur"],ph["alt"]),
          "| backup sig=%s hdrcrc=%s entcrc=%s cur=%d entlba=%d" % (bh["sig"],bh["hcrc_ok"],(zlib.crc32(be)&0xffffffff)==bh["ecrc"],bh["cur"],bh["ent_lba"]),
          "| entries_equal=%s n=%d esz=%d" % (pe==be, ph["n"], ph["esz"]))
