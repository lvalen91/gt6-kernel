import re,sys,collections
dm,tab=sys.argv[1],sys.argv[2]
live=[];page=None
for n,l in enumerate(open(dm,errors='replace'),1):
    m=re.search(r'\] page(\d):',l)
    if m: page=int(m.group(1)); continue
    m=re.search(r'pr2000_read_btye==== 0x([0-9a-f]{2}), 0x([0-9a-f]{2})',l)
    if m and page is not None:
        # static dump_reg_array: 72 reads on page 0, 170 on page 1, then W 0xff=0x00 and 3 reads (0x47,0x40,0x4e) with no page marker printed
        pg = 0 if len(live)>=239 else page
        live.append((pg,int(m.group(1),16),int(m.group(2),16),n))
    if 'dump pr2000 reg end' in l: page=None
print("# live reads: %d (p0 %d, p1 %d)"%(len(live),sum(1 for x in live if x[0]==0),sum(1 for x in live if x[0]==1)))
with open('live_regs.tsv','w') as f:
    f.write("seq\tpage\treg\tval\tdmesg_line\n")
    for i,(p,r,v,n) in enumerate(live): f.write("%d\t%d\t0x%02x\t0x%02x\t%d\n"%(i,p,r,v,n))
# repeated reads
seen=collections.defaultdict(list)
for p,r,v,n in live: seen[(p,r)].append((v,n))
for k,vs in seen.items():
    if len(vs)>1: print("# repeated read p%d 0x%02x:"%k, ' '.join("0x%02x@L%d"%x for x in vs))
lv={k:vs[0][0] for k,vs in seen.items()}   # first read (main block)
tabs=collections.OrderedDict();lines={}
for n,l in enumerate(open(tab),1):
    c=l.rstrip('\n').split('\t')
    if n==1 or len(c)<6: continue
    t=c[0]
    d=tabs.setdefault(t,collections.OrderedDict())
    if c[4]=='0xff' : 
        d['_page']=int(c[5],16); continue
    pg=int(c[3],16) if c[3] else d.get('_page')
    d[(pg,int(c[4],16))]=(int(c[5],16),n)
print("table\tentries_distinct(page,reg)\tin_dump_set\tmatch\tmismatch\tnot_dumped")
res={}
for t,d in tabs.items():
    keys=[k for k in d if k!='_page']
    ind=[k for k in keys if k in lv]
    mt=[k for k in ind if lv[k]==d[k][0]]
    res[t]=(d,ind,mt)
    print("%s\t%d\t%d\t%d\t%d\t%d"%(t,len(keys),len(ind),len(mt),len(ind)-len(mt),len(keys)-len(ind)))
for t in sys.argv[3:]:
    d,ind,mt=res[t]
    print("## mismatches vs %s (page reg live table tables.tsv_line dmesg_line)"%t)
    for k in ind:
        if lv[k]!=d[k][0]: print("p%d\t0x%02x\tlive=0x%02x\ttable=0x%02x\tT:%d\tD:%d"%(k[0],k[1],lv[k],d[k][0],d[k][1],seen[k][0][1]))
a=res['PAL_576I_25HZ'][0];b=res['PAL60_480I_60HZ'][0]
print("## PAL_576I_25HZ vs PAL60_480I_60HZ differing entries (page reg PAL PAL60 live)")
for k in a:
    if k!='_page' and k in b and a[k][0]!=b[k][0]: print("p%d\t0x%02x\tPAL=0x%02x(T:%d)\tPAL60=0x%02x(T:%d)\tlive=%s"%(k[0],k[1],a[k][0],a[k][1],b[k][0],b[k][1],"0x%02x"%lv[k] if k in lv else "n/a"))
print("## dumped registers not written by PAL_576I_25HZ or REG_INIT_ARRAY")
ri=res['REG_INIT_ARRAY'][0]
print(' '.join("p%d:0x%02x=0x%02x"%(k[0],k[1],lv[k]) for k in lv if k not in a and k not in ri))
print("## key registers")
for k in [(0,0),(0,1),(0,0x10),(0,0x11),(0,0x14),(0,0x40),(0,0x47),(0,0x4e),(1,0x20),(1,0x21),(1,0x22),(1,0x23),(1,0xc2),(1,0xc3)]:
    if k in seen: print("p%d 0x%02x = %s"%(k[0],k[1],' '.join("0x%02x@L%d"%x for x in seen[k])))
    else: print("p%d 0x%02x not in dump set"%k)
