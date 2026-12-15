import json,sys,random,csv
N=json.load(open(sys.argv[1]))
rows=list(csv.reader(open(sys.argv[2]),delimiter='\t'))
hdr,rows=rows[0],rows[1:]
random.seed(1219); idx=random.sample(range(len(rows)),12)
byph={n['phandle'][0]:n for n in N}
byname={n['_name']:n for n in N}
def g(n,k,d='-'):
    v=n.get(k); 
    if v is None: return d
    if v is True: return 'yes'
    if isinstance(v,list) and isinstance(v[0],int): return ' '.join(str(x) for x in v)
    return ' '.join(v)
inc={}
for n in N:
    for p in n.get('qcom,connections',[]): inc.setdefault(byph[p]['_name'],[]).append(n['_name'])
tot=0;bad=0
for i in idx:
    r=dict(zip(hdr,rows[i])); n=byname.get(r['node label'])
    if n is None: print('ROW',i,'NOT IN DT',r['node label']); continue
    pl=[n.get('qcom,prio-lvl'),n.get('qcom,prio-rd'),n.get('qcom,prio-wr')]
    mine={
     'node label':n['_name'],'DT label':n['_dtlabel'],'cell-id':str(n['cell-id'][0]),'cell-id hex':hex(n['cell-id'][0]),
     'kind':'master' if n['_name'].startswith('mas-') else 'slave',
     'fabric (qcom,bus-dev)':byph[n['qcom,bus-dev'][0]]['label'][0],
     'qcom,buswidth (bytes)':g(n,'qcom,buswidth'),'qcom,agg-ports':g(n,'qcom,agg-ports'),
     'qcom,mas-rpm-id':g(n,'qcom,mas-rpm-id'),'qcom,slv-rpm-id':g(n,'qcom,slv-rpm-id'),
     'qcom,qport':g(n,'qcom,qport'),'qcom,qos-mode':g(n,'qcom,qos-mode'),'qcom,prio':g(n,'qcom,prio'),
     'qcom,prio-lvl/rd/wr':'-' if pl==[None]*3 else '/'.join(str(x[0]) if x else '-' for x in pl),
     'qcom,ap-owned':'yes' if 'qcom,ap-owned' in n else 'no','qcom,forwarding':'yes' if 'qcom,forwarding' in n else 'no',
     'node clocks':g(n,'clocks'),
     'qcom,connections (resolved: label(cell-id))':' '.join(f"{byph[p]['_name']}({byph[p]['cell-id'][0]})" for p in n.get('qcom,connections',[])) or '-',
     'incoming links (resolved)':' '.join(inc.get(n['_name'],[])) or '-',
    }
    diffs=[(k,r[k],v) for k,v in mine.items() if r[k]!=v]
    tot+=len(mine); bad+=len(diffs)
    print(f"row{i+2} {n['_name']} dtline {n['_line']} tsv-evidence {r['evidence']} fields {len(mine)} diffs {diffs}")
print('fields checked',tot,'mismatch',bad)
