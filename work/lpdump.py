import struct,sys
f=open(sys.argv[1],'rb')
f.seek(4096)
g=f.read(4096)
magic,maj,minr,hsz=struct.unpack_from('<IHHI',g,0)
print("geometry magic %x ver %d.%d"%(magic,maj,minr))
_,_,_,_,meta_max,slots,lbs=struct.unpack_from('<IIII32s',g,0)[:4]+struct.unpack_from('<III',g,4+4+32)
print("metadata_max_size",meta_max,"slots",slots,"logical_block_size",lbs)
off=4096*3  # primary metadata slot0 at 12288
f.seek(off); h=f.read(256)
m,mj,mn,hs=struct.unpack_from('<IHHI',h,0)
print("header magic %x v%d.%d"%(m,mj,mn))
tabs_size=struct.unpack_from('<I',h,0x2c)[0] if False else None
# header layout: magic,maj,min,header_size,header_checksum[32],tables_size,tables_checksum[32], partitions desc(off,num,size), extents, groups, block_devices
p=12+32
tables_size=struct.unpack_from('<I',h,p)[0]; p+=4+32
descs=[struct.unpack_from('<III',h,p+12*i) for i in range(4)]
flags=struct.unpack_from('<I',h,p+48)[0] if mn>=2 else 0
f.seek(off+hs); t=f.read(tables_size)
(po,pn,ps),(eo,en,es),(go,gn,gs),(bo,bn,bs)=descs
groups=[]
for i in range(gn):
  name,fl,maxs=struct.unpack_from('<36sIQ',t,go+i*gs); groups.append(name.rstrip(b'\0').decode()); print("group",groups[-1],"max",maxs)
exts=[struct.unpack_from('<QIQI',t,eo+i*es) for i in range(en)]
for i in range(bn):
  fs,al,ao,sz,nm,fl=struct.unpack_from('<QIIQ36sI',t,bo+i*bs); print("blockdev",nm.rstrip(b'\0').decode(),"size",sz,"first_sector",fs)
for i in range(pn):
  nm,attr,fe,ne,gi=struct.unpack_from('<36sIIII',t,po+i*ps)
  sec=sum(exts[j][0] for j in range(fe,fe+ne))
  start=exts[fe][2] if ne else None
  print("part %-20s attr=%d group=%-20s size=%d bytes extents=%d start_sector=%s"%(nm.rstrip(b'\0').decode(),attr,groups[gi],sec*512,ne,start))
if len(sys.argv)>2:
  out=sys.argv[2]
  import os
  for i in range(pn):
    nm,attr,fe,ne,gi=struct.unpack_from('<36sIIII',t,po+i*ps); nm=nm.rstrip(b'\0').decode()
    if nm.endswith('-cow'): continue
    with open(os.path.join(out,nm+'.img'),'wb') as o:
      for j in range(fe,fe+ne):
        n,tt,tgt,src=exts[j]
        f.seek(tgt*512); rem=n*512
        while rem:
          c=f.read(min(rem,1<<24)); o.write(c); rem-=len(c)
