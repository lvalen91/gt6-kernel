# parse upstream icc-rpm driver C file: nodes, link arrays, desc->nodes membership
import re,sys,json
def parse(f):
    s=open(f).read(); lines=s.split('\n')
    def ln(pos): return s.count('\n',0,pos)+1
    arrs={}
    for m in re.finditer(r'static const u16 (\w+)\[\] = \{(.*?)\};',s,re.S):
        arrs[m.group(1)]=[x.strip() for x in m.group(2).split(',') if x.strip()]
    nodes={}
    for m in re.finditer(r'static struct qcom_icc_node (\w+) = \{(.*?)\n\};',s,re.S):
        b=m.group(2); d={'var':m.group(1),'line':ln(m.start())}
        for k,v in re.findall(r'\.([\w\.]+)\s*=\s*([^,\n]+),',b): d[k]=v.strip()
        if 'links' in d: d['links_resolved']=arrs.get(d['links'],[d['links']])
        nodes[m.group(1)]=d
    descs={}
    for m in re.finditer(r'static struct qcom_icc_node \* const (\w+)\[\] = \{(.*?)\};',s,re.S):
        descs[m.group(1)]=[(a.strip(),b.strip().lstrip('&')) for a,b in re.findall(r'\[(\w+)\]\s*=\s*([^,\n]+)',m.group(2))]
    for dn,lst in descs.items():
        for idx,var in lst:
            if var in nodes: nodes[var].setdefault('provider_arrays',[]).append(dn); nodes[var]['dt_index']=idx
    return nodes,descs
if __name__=='__main__':
    n,d=parse(sys.argv[1]); json.dump({'nodes':n,'descs':d},open(sys.argv[2],'w'),indent=1)
    print(len(n),{k:len(v) for k,v in d.items()})
