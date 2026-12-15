import sys,struct
# usage: pe.py FILE [findptr RVA_hex ...] -> prints header/sections; findptr searches 8-byte and 4-byte LE values (rva and imagebase+rva)
f=sys.argv[1]; d=open(f,'rb').read()
pe=struct.unpack_from('<I',d,0x3c)[0]; assert d[pe:pe+4]==b'PE\0\0'
nsec=struct.unpack_from('<H',d,pe+6)[0]; optsz=struct.unpack_from('<H',d,pe+20)[0]
opt=pe+24; magic=struct.unpack_from('<H',d,opt)[0]
base=struct.unpack_from('<Q',d,opt+24)[0] if magic==0x20b else struct.unpack_from('<I',d,opt+28)[0]
print('magic',hex(magic),'imagebase',hex(base))
sec=opt+optsz
for i in range(nsec):
    n,vs,va,rs,rp=struct.unpack_from('<8sIIII',d,sec+40*i)
    print('section',n.rstrip(b'\0'),'va',hex(va),'vsize',hex(vs),'rawptr',hex(rp),'rawsize',hex(rs))
if len(sys.argv)>2 and sys.argv[2]=='findptr':
    for t in sys.argv[3:]:
        r=int(t,16)
        for v,fmt,l in ((r,'<Q',8),(base+r,'<Q',8),(r,'<I',4)):
            pat=struct.pack(fmt,v); i=d.find(pat); hits=[]
            while i!=-1 and len(hits)<20: hits.append(hex(i)); i=d.find(pat,i+1)
            print('target',hex(r),'as',fmt,hex(v),'hits',hits)
