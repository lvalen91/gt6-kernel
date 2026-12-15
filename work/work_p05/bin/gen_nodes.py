import sys,json;sys.path.insert(0,'.')
from dtsparse import *
B='/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs/base_dtb0.dts'
CK={}
for f in ['../out/R01_rpmclks.out','../out/R02_voterclks.out']:
    for l in open(f):
        p=l.rstrip('\n').split('\t')
        if p[0]=='idx' and len(p)>4 and p[3]!='NULL':
            i=int(p[1]) if not p[1].startswith('0x') else int(p[1],16)
            nm=p[p.index('init.name')+1] if 'init.name' in p else p[p.index('name')+1]
            par=p[p.index('parent')+1] if 'parent' in p else ''
            CK[i]=nm+('(parent '+par+')' if par else '')
ns=parse(B)
ph={}
for n in ns:
    if 'phandle' in n['props']: ph[cells(n['props']['phandle'][1])[0]]=n
ch=[n for n in ns if n['path'].startswith('/soc/ad-hoc-bus/')]
cid={}
for n in ch: cid[cells(n['props']['cell-id'][1])[0]]=strs(n['props']['label'][1])[0]
def P(n,k):
    return n['props'].get(k)
def clk(n):
    if not P(n,'clocks'): return ''
    c=cells(P(n,'clocks')[1]); nm=strs(P(n,'clock-names')[1])
    out=[]
    for j in range(0,len(c),2):
        out.append('%s=<0x%x 0x%x>=%s'%(nm[j//2],c[j],c[j+1],CK.get(c[j+1],'?') if c[j]==0x13 else '?'))
    return '; '.join(out)
fab=[];nodes=[]
top=[n for n in ns if n['path']=='/soc/ad-hoc-bus'][0]
reg=cells(top['props']['reg'][1]); regn=strs(top['props']['reg-names'][1])
rmap={regn[i]:(reg[2*i],reg[2*i+1]) for i in range(len(regn))}
for n in ch:
    lab=strs(P(n,'label')[1])[0]; c=cells(P(n,'cell-id')[1])[0]
    rec={'label':lab,'dtlabel':n['label'].strip(': '),'cell_id':c,'line':n['line'],'end':n['end']}
    if 'qcom,fab-dev' in n['props'] or 'qcom,vert-dev' in n['props']:
        bn=strs(P(n,'qcom,base-name')[1])[0]
        rec.update(kind='fab-dev' if 'qcom,fab-dev' in n['props'] else 'vert-dev',base_name=bn,reg='0x%x/0x%x'%rmap[bn],
          bus_type=cells(P(n,'qcom,bus-type')[1])[0],base_offset=hex(cells(P(n,'qcom,base-offset')[1])[0]) if P(n,'qcom,base-offset') else '',
          qos_off=hex(cells(P(n,'qcom,qos-off')[1])[0]) if P(n,'qcom,qos-off') else '',
          util_fact=cells(P(n,'qcom,util-fact')[1])[0] if P(n,'qcom,util-fact') else '',
          bypass_qos='yes' if 'qcom,bypass-qos-prg' in n['props'] else 'no',clocks=clk(n))
        fab.append(rec);continue
    g=lambda k:(cells(P(n,k)[1])[0] if P(n,k) else '')
    conns=cells(P(n,'qcom,connections')[1]) if P(n,'qcom,connections') else []
    cn=[]
    for x in conns:
        t=ph.get(x); cn.append('%s(%d)'%(strs(t['props']['label'][1])[0],cells(t['props']['cell-id'][1])[0]) if t and t['path'].startswith('/soc/ad-hoc-bus/') else 'UNRESOLVED_0x%x'%x)
    bd=ph[g('qcom,bus-dev')]; 
    rec.update(kind='master' if lab.startswith('mas-') else 'slave',fabric=strs(bd['props']['label'][1])[0],buswidth=g('qcom,buswidth'),agg_ports=g('qcom,agg-ports'),
      mas_rpm_id=g('qcom,mas-rpm-id'),slv_rpm_id=g('qcom,slv-rpm-id'),qport=g('qcom,qport'),qos_mode=strs(P(n,'qcom,qos-mode')[1])[0] if P(n,'qcom,qos-mode') else '',
      prio=g('qcom,prio'),prio_lvl=g('qcom,prio-lvl'),prio_rd=g('qcom,prio-rd'),prio_wr=g('qcom,prio-wr'),
      ap_owned='yes' if 'qcom,ap-owned' in n['props'] else 'no',forwarding='yes' if 'qcom,forwarding' in n['props'] else 'no',
      connections=' '.join(cn),clocks=clk(n),other=' '.join(k for k in n['props'] if k not in ('cell-id','label','phandle','qcom,buswidth','qcom,agg-ports','qcom,mas-rpm-id','qcom,slv-rpm-id','qcom,qport','qcom,qos-mode','qcom,prio','qcom,prio-lvl','qcom,prio-rd','qcom,prio-wr','qcom,ap-owned','qcom,forwarding','qcom,connections','clocks','clock-names','qcom,bus-dev')))
    nodes.append(rec)
# reverse links (incoming)
inc={}
for r in nodes:
    for c in r['connections'].split():
        inc.setdefault(c.split('(')[0],[]).append(r['label'])
for r in nodes: r['incoming']=' '.join(inc.get(r['label'],[]))
json.dump({'fab':fab,'nodes':nodes,'cid':cid,'rmap':{k:list(v) for k,v in rmap.items()},'top':[top['line'],top['end']]},open('../out/N01_nodes.json','w'),indent=1)
print(len(fab),len(nodes),sum(r['kind']=='master' for r in nodes),sum(r['kind']=='slave' for r in nodes))
for r in fab: print(r)
