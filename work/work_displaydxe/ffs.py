import sys,struct,hashlib,uuid,os
d=open(sys.argv[1],'rb').read(); out=sys.argv[2]; os.makedirs(out,exist_ok=True)
def g(b): return str(uuid.UUID(bytes_le=bytes(b)))
def secs(buf,base,depth):
    p=0;res=[]
    while p+4<=len(buf):
        sz=int.from_bytes(buf[p:p+3],'little');t=buf[p+3];hl=4
        if sz==0xffffff: sz=struct.unpack_from('<I',buf,p+4)[0];hl=8
        if sz<hl: break
        res.append((t,base+p,base+p+hl,buf[p+hl:p+sz]))
        p+=(sz+3)&~3
    return res
def walkfv(fvoff,depth=0):
    fvlen=struct.unpack_from('<Q',d,fvoff+0x20)[0];hl=struct.unpack_from('<H',d,fvoff+0x30)[0]
    ext=struct.unpack_from('<H',d,fvoff+0x34)[0]
    p=fvoff+hl
    if ext: p=fvoff+ext+struct.unpack_from('<I',d,fvoff+ext+16)[0]
    p=(p+7)&~7; end=fvoff+fvlen
    while p+24<=end:
        if d[p:p+24]==b'\xff'*24: break
        name=g(d[p:p+16]);ft=d[p+18];attr=d[p+19];sz=int.from_bytes(d[p+20:p+23],'little');fh=24
        if attr&1: sz=struct.unpack_from('<Q',d,p+24)[0];fh=32
        body=d[p+fh:p+sz]; ui=None; ss=[]
        if ft!=0xf0:
            ss=secs(body,p+fh,depth)
            for t,o,do,b in ss:
                if t==0x15: ui=b.decode('utf-16le').rstrip('\0')
        print('\t'.join([' '*depth+hex(p),hex(sz),'%02x'%ft,name,str(ui)]+['%02x@%x+%x'%(t,do,len(b)) for t,o,do,b in ss]))
        for t,o,do,b in ss:
            fn='%s/%s_%x_%02x.bin'%(out,(ui or name).replace('/','_'),do,t)
            open(fn,'wb').write(b)
            if t==0x17: walkfv(do,depth+1)
        p=(p+sz+7)&~7
walkfv(8)
