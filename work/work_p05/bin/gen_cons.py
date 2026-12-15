import sys,json;sys.path.insert(0,'.')
from dtsparse import *
B=sys.argv[1] if len(sys.argv)>1 else '/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs/base_dtb0.dts'
J=json.load(open('../out/N01_nodes.json')); cid={int(k):v for k,v in J['cid'].items()}
ns=parse(B); ph={}
for n in ns:
    if 'phandle' in n['props']: ph[cells(n['props']['phandle'][1])[0]]=n
def nm(x): return '%s(%d)'%(cid.get(x,'UNMAPPED'),x)
KEYS=('qcom,msm-bus,vectors-KBps','qcom,msm-bus,vectors-bus-ids','qcom,src-dst-ports','qcom,bus-master','qcom,bus-votes','qcom,mas-crypto')
rows=[]
for n in ns:
    p=n['props']
    if not any(k in p for k in KEYS): continue
    if n['path'].startswith('/soc/ad-hoc-bus'): continue
    r={'path':n['path'],'line':n['line'],'end':n['end'],'compat':' '.join(strs(p['compatible'][1])) if 'compatible' in p else '', 'status':strs(p['status'][1])[0] if 'status' in p else '(none)'}
    par=[m for m in ns if m['path']==n['path'].rsplit('/',1)[0]]
    if par and 'status' in par[0]['props']: r['parent_status']=strs(par[0]['props']['status'][1])[0]
    if 'qcom,msm-bus,vectors-KBps' in p:
        v=cells(p['qcom,msm-bus,vectors-KBps'][1]); nc=cells(p['qcom,msm-bus,num-cases'][1])[0]; np_=cells(p['qcom,msm-bus,num-paths'][1])[0]
        names=strs(p['qcom,bus-vector-names'][1]) if 'qcom,bus-vector-names' in p else []
        assert len(v)==nc*np_*4,(n['path'],len(v),nc,np_)
        uc=[]
        for c in range(nc):
            paths=[]
            for q in range(np_):
                m,s,ab,ib=v[(c*np_+q)*4:(c*np_+q)*4+4]; paths.append('%s->%s ab=%d ib=%d'%(nm(m),nm(s),ab,ib))
            uc.append('case%d%s: %s'%(c,('['+names[c]+']') if c<len(names) else '',' | '.join(paths)))
        r.update(kind='vectors-KBps',name=strs(p['qcom,msm-bus,name'][1])[0],cases=nc,paths=np_,vec_line=p['qcom,msm-bus,vectors-KBps'][0],usecases=' ; '.join(uc),
                 flags=' '.join(k for k in ('qcom,msm-bus,active-only','qcom,msm-bus-vector-dyn-vote','qcom,bus-control') if k in p))
    elif 'qcom,msm-bus,vectors-bus-ids' in p:
        v=cells(p['qcom,msm-bus,vectors-bus-ids'][1]); r.update(kind='vectors-bus-ids',vec_line=p['qcom,msm-bus,vectors-bus-ids'][0],usecases=' | '.join('%s->%s'%(nm(v[i]),nm(v[i+1])) for i in range(0,len(v),2))+' (ab/ib computed by driver)',flags=' '.join(k for k in ('qcom,vote-for-bw',) if k in p))
    elif 'qcom,src-dst-ports' in p:
        v=cells(p['qcom,src-dst-ports'][1]); opp=''
        srcs=[('',p)] if 'operating-points-v2' in p else [('ddr-type=%d '%cells(m['props']['qcom,ddr-type'][1])[0] if 'qcom,ddr-type' in m['props'] else '',m['props']) for m in ns if m['path'].startswith(n['path']+'/') and 'operating-points-v2' in m['props']]
        for pre,pp in srcs:
            t=ph.get(cells(pp['operating-points-v2'][1])[0])
            if t:
                ch=[m for m in ns if m['path'].startswith(t['path']+'/')]
                lv=[]
                for m in ch:
                    if 'opp-hz' in m['props']:
                        c=cells(m['props']['opp-hz'][1]); lv.append(str((c[0]<<32)|c[1]))
                opp+='%sopp table %s (line %d) opp-hz values: %s; '%(pre,t['path'],t['line'],' '.join(lv))
        r.update(kind='devbw src-dst-ports',vec_line=p['qcom,src-dst-ports'][0],usecases='%s->%s; governor=%s; %s'%(nm(v[0]),nm(v[1]),strs(p['governor'][1])[0] if 'governor' in p else '',opp))
    elif 'qcom,bus-master' in p and 'qcom,bus-slave' in p:
        r.update(kind='vidc bus',vec_line=p['qcom,bus-master'][0],name=strs(p['label'][1])[0] if 'label' in p else '',usecases='%s->%s range-kbps=%s governor=%s'%(nm(cells(p['qcom,bus-master'][1])[0]),nm(cells(p['qcom,bus-slave'][1])[0]),cells(p['qcom,bus-range-kbps'][1]),strs(p['qcom,bus-governor'][1])[0]))
    elif 'qcom,bus-votes' in p:
        r.update(kind='msm-cam bus-votes',vec_line=p['qcom,bus-votes'][0],usecases='names=%s values=%s'%(strs(p['bus-vectors'][1]),cells(p['qcom,bus-votes'][1])))
    elif 'qcom,mas-crypto' in p:
        t=ph.get(cells(p['qcom,mas-crypto'][1])[0]); r.update(kind='mas-crypto phandle',vec_line=p['qcom,mas-crypto'][0],usecases='qcom,mas-crypto -> %s'%(t['path'] if t else '?'))
    elif 'qcom,bus-master' in p:
        r.update(kind='bus-master flag',vec_line=p['qcom,bus-master'][0],usecases='qcom,bus-master=<%d> (camera driver flag, no slave)'%cells(p['qcom,bus-master'][1])[0])
    rows.append(r)
json.dump(rows,open(sys.argv[2] if len(sys.argv)>2 else '../out/C01_consumers.json','w'),indent=1)
for r in rows: print(r['line'],r['path'],r.get('kind'),r.get('name',''),r['status'],r.get('parent_status',''),'|',r['usecases'][:200])
