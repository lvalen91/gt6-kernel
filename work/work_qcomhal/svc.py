import sys,os,re,glob,hashlib
import xml.etree.ElementTree as ET
V=sys.argv[1]; out=sys.argv[2]
rows=[]
# VINTF
mfiles=[V+'/etc/vintf/manifest.xml']+sorted(glob.glob(V+'/etc/vintf/manifest/*.xml'))
for mf in mfiles:
    try: t=ET.parse(mf)
    except Exception as e: rows.append(('VINTF',os.path.relpath(mf,V),'PARSE_FAIL',str(e),'','','','','')); continue
    for h in t.getroot().iter('hal'):
        fmt=h.get('format','hidl'); name=h.findtext('name','')
        tr=h.findtext('transport','') or ''
        vers=[v.text for v in h.findall('version')]
        insts=[]
        for itf in h.findall('interface'):
            n=itf.findtext('name',''); 
            for i in itf.findall('instance'): insts.append(n+'/'+i.text)
        for fq in h.findall('fqname'): insts.append(fq.text)
        rows.append(('VINTF',os.path.relpath(mf,V),fmt,name,','.join(v or '' for v in vers),tr,';'.join(insts),'',''))
# init rc
for rc in sorted(glob.glob(V+'/etc/init/*.rc')+glob.glob(V+'/etc/init/hw/*.rc')+[V+'/ueventd.rc']):
    cur=None
    for line in open(rc,errors='replace'):
        s=line.strip()
        if s.startswith('service '):
            if cur: rows.append(cur)
            p=s.split()
            cur=['INIT',os.path.relpath(rc,V),'service',p[1],' '.join(p[2:]),'','','','']
            continue
        if cur is None: continue
        if s.startswith(('on ','import ')) : rows.append(cur); cur=None; continue
        k=s.split(None,1)
        if not k: continue
        if k[0]=='user': cur[5]=k[1] if len(k)>1 else ''
        elif k[0]=='group': cur[6]=k[1] if len(k)>1 else ''
        elif k[0]=='class': cur[7]=k[1] if len(k)>1 else ''
        elif k[0] in('disabled','oneshot','interface','capabilities','socket'): cur[8]=(cur[8]+'; ' if cur[8] else '')+s
    if cur: rows.append(cur)
with open(out,'w') as f:
    f.write('source\tfile\tkind_or_format\tname\tversion_or_cmdline\ttransport_or_user\tinstances_or_group\tclass\tother_flags\n')
    for r in rows: f.write('\t'.join(x.replace('\t',' ') for x in r)+'\n')
print(len(rows))
