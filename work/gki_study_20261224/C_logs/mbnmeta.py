import sys,struct,hashlib,re
F=['major','minor','sw_id','hw_id','oem_id','model_id','app_id','flags']
def phdrs(d):
    c=d[4]
    if c==1:
        e_phoff,=struct.unpack_from('<I',d,0x1c); n,=struct.unpack_from('<H',d,0x2c); sz,=struct.unpack_from('<H',d,0x2a)
        for i in range(n):
            t,off,va,pa,fs,ms,fl,al=struct.unpack_from('<8I',d,e_phoff+i*sz); yield t,off,fs,fl
    else:
        e_phoff,=struct.unpack_from('<Q',d,0x20); n,=struct.unpack_from('<H',d,0x38); sz,=struct.unpack_from('<H',d,0x36)
        for i in range(n):
            t,fl,off,va,pa,fs,ms,al=struct.unpack_from('<IIQQQQQQ',d,e_phoff+i*sz); yield t,off,fs,fl
for p in sys.argv[1:]:
    d=open(p,'rb').read()
    print(f"### {p} sha256={hashlib.sha256(d).hexdigest()}")
    if d[:4]!=b'\x7fELF': print("not ELF"); continue
    for t,off,fs,fl in phdrs(d):
        if (fl>>24)&7==2:
            h=d[off:off+fs]
            v=struct.unpack_from('<I',h,4)[0]
            if v==6:
                hdr=struct.unpack_from('<12I',h,0)
                names=['image_id','version','qti_sig_size','qti_cert_chain_size','image_size','code_size','sig_ptr','sig_size','cert_chain_ptr','cert_chain_size','qti_metadata_size','oem_metadata_size']
                print("hash seg off",hex(off),{names[i]:hex(hdr[i]) for i in range(12)})
                o=48
                for nm,sz in (('qti',hdr[10]),('oem',hdr[11])):
                    if sz>=120:
                        w=struct.unpack_from('<30I',h,o)
                        print(f"  {nm}_metadata:",{F[i]:hex(w[i]) for i in range(8)},"soc_vers",[hex(x) for x in w[8:20] if x],"serials",[hex(x) for x in w[20:28] if x],"root_cert_index",w[28],"anti_rollback_version",w[29])
                    elif sz: print(f"  {nm}_metadata size {sz}: {h[o:o+sz].hex()}")
                    o+=sz
            else:
                print("hash seg off",hex(off),"header words",[hex(x) for x in struct.unpack_from('<10I',h,0)])
                ous=sorted(set(re.findall(rb'[0-9A-F]{2} [0-9A-F]{16} [A-Z_0-9]+',h)))
                for x in ous: print("  OU",x.decode())
            break
