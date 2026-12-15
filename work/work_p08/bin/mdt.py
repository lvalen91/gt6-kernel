# usage: python3 -I mdt.py OUTDIR file.mdt|file.mbn|file.elf ...
# Parses ELF32/64 phdrs, QCOM hash segment (MBN v3/v5/v6 header), verifies segment hashes, dumps DER certs.
import sys,struct,hashlib,os,subprocess
out=sys.argv[1]; os.makedirs(out+'/certs',exist_ok=True)
def blobs(path):
    base=path[:-4]
    return base
for path in sys.argv[2:]:
    d=open(path,'rb').read()
    name=os.path.basename(path)
    print('=== %s size=%d sha256=%s'%(name,len(d),hashlib.sha256(d).hexdigest()))
    if d[:4]!=b'\x7fELF': print('  not ELF, magic',d[:8].hex()); continue
    cls=d[4]
    if cls==1:
        e_phoff,=struct.unpack_from('<I',d,0x1c); e_phentsize,e_phnum=struct.unpack_from('<HH',d,0x2a); e_entry,=struct.unpack_from('<I',d,0x18); e_machine,=struct.unpack_from('<H',d,0x12)
        ph=[struct.unpack_from('<IIIIIIII',d,e_phoff+i*e_phentsize) for i in range(e_phnum)]
        ph=[(t,o,v,p,fs,ms,fl,al) for (t,o,v,p,fs,ms,fl,al) in ph]
    else:
        e_entry,e_phoff=struct.unpack_from('<QQ',d,0x18); e_phentsize,e_phnum=struct.unpack_from('<HH',d,0x36); e_machine,=struct.unpack_from('<H',d,0x12)
        ph=[]
        for i in range(e_phnum):
            t,fl,o,v,p,fs,ms,al=struct.unpack_from('<IIQQQQQQ',d,e_phoff+i*e_phentsize); ph.append((t,o,v,p,fs,ms,fl,al))
    print('  ELF%d machine=0x%x entry=0x%x phnum=%d'%(32 if cls==1 else 64,e_machine,e_entry,e_phnum))
    hseg=None
    for i,(t,o,v,p,fs,ms,fl,al) in enumerate(ph):
        os_t=(fl>>24)&7
        tag={0:'',1:'',2:'HASH',4:'PHDR',5:'',7:'NONPAGED?'}.get(os_t,'ost%d'%os_t)
        print('  ph%02d type=0x%x off=0x%x vaddr=0x%x paddr=0x%x filesz=0x%x memsz=0x%x flags=0x%08x %s'%(i,t,o,v,p,fs,ms,fl,tag))
        if os_t==2: hseg=(i,o,fs)
    if not hseg: print('  no hash segment'); continue
    i,o,fs=hseg
    # hash segment bytes: from mdt if inside, else from .bNN
    if o+fs<=len(d): h=d[o:o+fs]; src='in-file'
    else:
        bp=path[:-4]+'.b%02d'%i
        h=open(bp,'rb').read() if os.path.exists(bp) else b''; src=os.path.basename(bp)
    print('  hash segment ph%d off=0x%x size=0x%x source=%s'%(i,o,fs,src))
    ver=struct.unpack_from('<I',h,4)[0]
    if ver==6:
        f=struct.unpack_from('<12I',h,0); hdr=48
        names=['image_id','version','qti_sig_size','qti_cert_size','image_size','code_size','sig_ptr','sig_size','cert_ptr','cert_size','qti_md_size','md_size']
    elif ver in (5,):
        f=struct.unpack_from('<10I',h,0); hdr=40
        names=['image_id','version','qti_sig_size','qti_cert_size','image_size','code_size','sig_ptr','sig_size','cert_ptr','cert_size']
    else:
        f=struct.unpack_from('<10I',h,0); hdr=40
        names=['image_id','version','image_src','image_dest','image_size','code_size','sig_ptr','sig_size','cert_ptr','cert_size']
    hd=dict(zip(names,f)); print('  MBN hdr v%d: '%ver+' '.join('%s=0x%x'%(k,v) for k,v in hd.items()))
    off=hdr
    if ver==6: md=h[off:off+hd['qti_md_size']+hd['md_size']]; print('  metadata(%d bytes) %s'%(len(md),md.hex())); off+=hd['qti_md_size']+hd['md_size']
    code=h[off:off+hd['code_size']]
    n=len(ph); es=hd['code_size']//n if n else 0
    alg={32:'sha256',48:'sha384'}.get(es,'?')
    print('  hash table: %d entries x %d bytes (%s)'%(n,es,alg))
    ok=bad=skip=0
    for k,(t,o2,v,p,fs2,ms,fl,al) in enumerate(ph):
        ent=code[k*es:(k+1)*es]
        if ent==b'\0'*es: skip+=1; continue
        if k==0 and o2==0 and fs2<=len(d):
            seg=d[0:fs2]
        else:
            bp=path[:-4]+'.b%02d'%k
            if path.endswith('.mdt'):
                seg=open(bp,'rb').read() if os.path.exists(bp) else None
            else:
                seg=d[o2:o2+fs2]
        if seg is None: print('  ph%02d blob missing'%k); bad+=1; continue
        hh=hashlib.new(alg,seg).digest()
        if hh==ent: ok+=1
        else: bad+=1; print('  ph%02d HASH MISMATCH (seg len %d)'%(k,len(seg)))
    print('  segment hash check: ok=%d mismatch_or_missing=%d zero_entries=%d'%(ok,bad,skip))
    sig=h[off+hd['code_size']:off+hd['code_size']+hd['sig_size']]
    certs=h[off+hd['code_size']+hd['sig_size']:off+hd['code_size']+hd['sig_size']+hd['cert_size']]
    print('  oem signature %d bytes; oem cert chain %d bytes'%(len(sig),len(certs)))
    if ver>=5 and hd.get('qti_sig_size'):
        q=off+hd['code_size']+hd['sig_size']+hd['cert_size']
        print('  qti signature %d bytes; qti cert chain %d bytes'%(hd['qti_sig_size'],hd['qti_cert_size']))
        qcerts=h[q+hd['qti_sig_size']:q+hd['qti_sig_size']+hd['qti_cert_size']]
    else: qcerts=b''
    for label,blob in (('oem',certs),('qti',qcerts)):
        j=0;c=0
        while j+4<len(blob) and blob[j]==0x30 and blob[j+1]==0x82:
            L=struct.unpack('>H',blob[j+2:j+4])[0]+4
            fn='%s/certs/%s.%s.%d.der'%(out,name,label,c); open(fn,'wb').write(blob[j:j+L])
            r=subprocess.run(['openssl','x509','-inform','der','-in',fn,'-noout','-subject','-issuer','-serial','-fingerprint','-sha256','-dates'],capture_output=True,text=True)
            k2=subprocess.run(['openssl','x509','-inform','der','-in',fn,'-noout','-text'],capture_output=True,text=True).stdout
            alg2=[l.strip() for l in k2.splitlines() if 'Public-Key' in l or 'Signature Algorithm' in l][:2]
            print('  %s cert%d len=%d sha256=%s\n    '%(label,c,L,hashlib.sha256(blob[j:j+L]).hexdigest())+r.stdout.replace('\n','\n    ')+' '.join(alg2))
            j+=L; c+=1
            while j<len(blob) and blob[j]==0xff: j+=1
        if blob and c==0: print('  %s cert chain: no DER at start (first bytes %s)'%(label,blob[:8].hex()))
