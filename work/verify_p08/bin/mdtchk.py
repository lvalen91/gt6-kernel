import sys,struct,hashlib,os
mdt=sys.argv[1]; outd=sys.argv[2]
d=open(mdt,'rb').read()
base=mdt[:-4]
assert d[:4]==b'\x7fELF' and d[4]==1, 'not ELF32'
e_machine=struct.unpack_from('<H',d,18)[0]; e_entry,e_phoff=struct.unpack_from('<II',d,24); e_phnum=struct.unpack_from('<H',d,44)[0]
print(f'ELF32 machine=0x{e_machine:x} entry=0x{e_entry:x} phnum={e_phnum}')
ph=[struct.unpack_from('<8I',d,e_phoff+32*i) for i in range(e_phnum)]
hi=[i for i,p in enumerate(ph) if (p[6]>>24)&7==2]
print('hash segment index',hi)
h=ph[hi[0]]; sz=h[4]
hs=open(f'{base}.b{hi[0]:02d}','rb').read()
print(f'  hash seg filesz=0x{sz:x} b{hi[0]:02d} len=0x{len(hs):x}; equals mdt[ph0.filesz:]: {d[ph[0][4]:ph[0][4]+len(hs)]==hs}; mdt len=0x{len(d):x} ph0.filesz=0x{ph[0][4]:x}')
w=struct.unpack_from('<12I',hs,0)
names='image_id version qti_sig_size qti_cert_size image_size code_size sig_ptr sig_size cert_ptr cert_size qti_md_size md_size'.split()
for n,v in zip(names,w): print(f'  {n}=0x{v:x}')
hdr=48; md=hs[hdr:hdr+w[10]+w[11]]
print('  OEM metadata words:',' '.join(f'{x:08x}' for x in struct.unpack_from(f'<{w[11]//4}I',hs,hdr+w[10])))
tbl_off=hdr+w[10]+w[11]; tbl=hs[tbl_off:tbl_off+w[5]]
n=w[5]//48
print(f'  hash table {w[5]} bytes = {n} x 48 (SHA-384) ; phnum={e_phnum}')
ok=bad=zero=0
for i in range(n):
    ent=tbl[i*48:(i+1)*48]
    if ent==b'\0'*48:
        zero+=1; print(f'   ph{i:02d} zero entry (filesz=0x{ph[i][4]:x} type={(ph[i][6]>>24)&7})'); continue
    if i==0:
        data=d[:ph[0][4]] if ph[0][4] else d[:e_phoff+32*e_phnum]
    else:
        fn=f'{base}.b{i:02d}'
        if os.path.exists(fn): data=open(fn,'rb').read()
        else: data=None
    if data is None: bad+=1; print(f'   ph{i:02d} MISSING blob'); continue
    m=hashlib.sha384(data).digest()==ent
    ok+=m; bad+=(not m)
    if not m: print(f'   ph{i:02d} MISMATCH')
print(f'  check ok={ok} mismatch_or_missing={bad} zero={zero}')
p=tbl_off+w[5]
qsig=hs[p:p+w[2]]; p+=w[2]; qcert=hs[p:p+w[3]]; p+=w[3]
sig=hs[p:p+w[7]]; p+=w[7]; cert=hs[p:p+w[9]]; p+=w[9]
print(f'  oem sig len={len(sig)} oem cert chain len={len(cert)} hashseg_len={len(hs)} consumed={p}')
tag=os.path.basename(mdt)
open(f'{outd}/{tag}.sig','wb').write(sig)
open(f'{outd}/{tag}.tbs','wb').write(hs[:tbl_off+w[5]])
q=0;k=0
while q<len(cert) and cert[q]==0x30:
    L=struct.unpack_from('>H',cert,q+2)[0]+4 if cert[q+1]==0x82 else None
    open(f'{outd}/{tag}.cert{k}.der','wb').write(cert[q:q+L]); print(f'  cert{k} at +{q} len {L}'); q+=L;k+=1
print('  certs',k,'trailing nonzero bytes',sum(1 for b in cert[q:] if b))
