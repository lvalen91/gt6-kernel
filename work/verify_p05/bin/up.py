import re,json,sys
def parse(path):
    s=open(path).read()
    links={m.group(1):re.findall(r'(\w+)',m.group(2)) for m in re.finditer(r'static const u16 (\w+)\[\] = \{(.*?)\};',s,re.S)}
    nodes={}
    for m in re.finditer(r'static struct qcom_icc_node (\w+) = \{(.*?)\n\};',s,re.S):
        var,body=m.group(1),m.group(2); d={}
        for k,v in re.findall(r'^\s*\.([\w.]+) = (.*?),\s*$',body,re.M): d[k]=v.strip('"')
        d['links']=links.get(d.get('links'),[]) if 'links' in d else []
        nodes[var]=d
    prov={}
    for m in re.finditer(r'static struct qcom_icc_node \* const (\w+)\[\] = \{(.*?)\};',s,re.S):
        for v in re.findall(r'&(\w+)',m.group(2)): prov.setdefault(v,[]).append(m.group(1))
    for v,d in nodes.items(): d['provider']=prov.get(v,['NONE'])
    idmap={d['id']:d['name'] for d in nodes.values()}
    for d in nodes.values(): d['links_names']=[idmap.get(x,'?'+x) for x in d['links']]
    return nodes
if __name__=='__main__':
    n=parse(sys.argv[1]); json.dump(n,open(sys.argv[2],'w'),indent=1)
    for v,d in n.items(): print(d['name'],d['provider'],{k:d[k] for k in d if k not in('links','links_names','name','provider','id','num_links')},d['links_names'])
