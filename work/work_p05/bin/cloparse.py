import re,sys,json
f=sys.argv[1]; h=sys.argv[2]
s=open(f).read()
def ln(pos): return s.count('\n',0,pos)+1
ids={m.group(1):int(m.group(2)) for m in re.finditer(r'#define\s+(\w+)\s+(\d+)',open(h).read())}
qb={}
for m in re.finditer(r'static struct qcom_icc_qosbox (\w+) = \{(.*?)\n\};',s,re.S):
    b=m.group(2); d={'line':ln(m.start())}
    d['regs']=re.search(r'\.regs = ([^,]+),',b).group(1)
    d['offsets']=re.search(r'\.offsets = \{([^}]*)\}',b).group(1).replace(' ','').strip(',')
    for k in ('prio','urg_fwd','bke_enable','prio_level','areq_prio','limit_commands'):
        mm=re.search(r'\.'+k+r' = (\w+)',b)
        if mm: d[k]=mm.group(1)
    qb[m.group(1)]=d
nodes={}
for m in re.finditer(r'static struct qcom_icc_node (\w+) = \{(.*?)\n\};',s,re.S):
    b=m.group(2); d={'var':m.group(1),'line':ln(m.start())}
    for k,v in re.findall(r'\.(\w+) = ([^,{\n]+),',b): d[k]=v.strip()
    lk=re.search(r'\.links = \{([^}]*)\}',b,re.S)
    d['links']=[x.strip() for x in lk.group(1).split(',') if x.strip()] if lk else []
    if 'qosbox' in d: d['qos']=qb.get(d['qosbox'].lstrip('&'))
    d['idnum']=ids.get(d.get('id'))
    nodes[m.group(1)]=d
descs={}
for m in re.finditer(r'static struct qcom_icc_node \*(\w+)\[\] = \{(.*?)\};',s,re.S):
    descs[m.group(1)]=[(a,b.lstrip('&')) for a,b in re.findall(r'\[(\w+)\]\s*=\s*([^,\n]+)',m.group(2))]
    for a,b in descs[m.group(1)]:
        if b in nodes: nodes[b]['provider']=m.group(1)
dd={}
for m in re.finditer(r'static struct qcom_icc_desc (\w+) = \{(.*?)\n\};',s,re.S):
    dd[m.group(1)]={'line':ln(m.start()),'body':' '.join(m.group(2).split())}
json.dump({'nodes':nodes,'descs':descs,'desc_structs':dd,'ids':ids},open(sys.argv[3],'w'),indent=1)
print(len(nodes),{k:len(v) for k,v in descs.items()},len(qb))
for k,v in dd.items(): print(k,v)
