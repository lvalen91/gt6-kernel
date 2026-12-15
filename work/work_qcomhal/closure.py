import sys,os,re,subprocess,csv,hashlib,glob
V=sys.argv[1]; svc=sys.argv[2]; outdir=sys.argv[3]
RE='/opt/homebrew/Cellar/llvm/23.1.7_1/bin/llvm-readelf'
cache={}
def info(p):
    if p in cache: return cache[p]
    r=subprocess.run([RE,'-h','-d',p],capture_output=True,text=True)
    cls='64' if 'ELF64' in r.stdout else ('32' if 'ELF32' in r.stdout else '?')
    need=re.findall(r'\(NEEDED\)\s+Shared library: \[([^\]]+)\]',r.stdout)
    cache[p]=(cls,need,r.returncode); return cache[p]
def resolve(lib,cls):
    d='lib64' if cls=='64' else 'lib'
    for sub in ['', 'hw/', 'egl/','vndk-sp/']:
        p=os.path.join(V,d,sub+lib) if sub else os.path.join(V,d,lib)
        if os.path.isfile(p): return p
    return None
def mappath(b):
    for pre in ('/system/vendor/','/vendor/'):
        if b.startswith(pre): return os.path.join(V,b[len(pre):])
    return None
roots={}  # path -> set(service names)
for row in csv.reader(open(svc),delimiter='\t'):
    if row[0]!='INIT': continue
    p=mappath(row[4].split()[0] if row[4] else '')
    if p and os.path.isfile(p):
        with open(p,'rb') as f:
            if f.read(4)!=b'\x7fELF': continue
        roots.setdefault(p,set()).add(row[3])
for p in glob.glob(V+'/bin/hw/*'):
    roots.setdefault(p,set()).add('(bin/hw, no rc service)' )
# hw modules (dlopen'ed, not NEEDED)
for p in glob.glob(V+'/lib64/hw/*.so')+glob.glob(V+'/lib/hw/*.so'):
    roots.setdefault(p,set()).add('(hw module dlopen)')
edges=[]; members={}
for r,names in sorted(roots.items()):
    for n in list(names):
        if n.startswith('(') and len(names)>1: names.discard(n)
    cls,need,rc=info(r)
    seen=set(); stack=[(r,0)]
    while stack:
        p,dep=stack.pop()
        if p in seen: continue
        seen.add(p)
        c,nd,_=info(p)
        for l in nd:
            q=resolve(l,cls)
            edges.append((os.path.relpath(r,V),','.join(sorted(names)),os.path.relpath(p,V),l,os.path.relpath(q,V) if q else 'NOT_IN_VENDOR(system/apex/vndk)'))
            if q: stack.append((q,dep+1))
    for p in seen: members.setdefault(p,set()).update((os.path.relpath(r,V)+'|'+','.join(sorted(names)),))
with open(outdir+'/binary_needed.tsv','w') as f:
    f.write('root_binary\tinit_service_or_role\tparent_elf\tNEEDED\tresolved_path_in_vendor\n')
    for e in edges: f.write('\t'.join(e)+'\n')
with open(outdir+'/../work_members.tsv' if False else os.path.join(sys.argv[4],'members.tsv'),'w') as f:
    for p,s in sorted(members.items()):
        f.write(os.path.relpath(p,V)+'\t'+info(p)[0]+'\t'+';'.join(sorted(s))+'\n')
print(len(roots),len(edges),len(members))
