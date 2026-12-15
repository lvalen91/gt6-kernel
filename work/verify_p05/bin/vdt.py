import re, json, sys
P='/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs/base_dtb0.dts'
L=open(P).read().split('\n')
nodes=[]; cur=None
for i in range(12048,13183):  # 0-based index => lines 12049..13183
    s=L[i].strip()
    m=re.match(r'^(\w+): ([\w-]+) \{$',s)
    if m and L[i].startswith('\t\t\t') and not L[i].startswith('\t\t\t\t'):
        cur={'_dtlabel':m.group(1),'_name':m.group(2),'_line':i+1}; nodes.append(cur); continue
    if s=='};': continue
    if cur is None: continue
    m=re.match(r'^([\w,#-]+)(?: = (.*))?;$',s)
    if not m: print('UNPARSED',i+1,s); continue
    k,v=m.group(1),m.group(2)
    if v is None: val=True
    elif v.startswith('<'): val=[int(x,0) for x in v.strip('<>').split()]
    elif v.startswith('"'): val=re.findall(r'"([^"]*)"',v)
    else: val=v
    cur[k]=val
json.dump(nodes,open(sys.argv[1],'w'),indent=1)
print(len(nodes))
