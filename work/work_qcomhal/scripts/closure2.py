import sys,os,re,subprocess,csv,glob
V=sys.argv[1]; svc=sys.argv[2]; outdir=sys.argv[3]; W=sys.argv[4]
RE='/opt/homebrew/Cellar/llvm/23.1.7_1/bin/llvm-readelf'; ST='/opt/homebrew/Cellar/llvm/23.1.7_1/bin/llvm-strings'
cache={}; scache={}
def info(p):
    if p in cache: return cache[p]
    r=subprocess.run([RE,'-h','-d',p],capture_output=True,text=True)
    cls='64' if 'ELF64' in r.stdout else ('32' if 'ELF32' in r.stdout else '?')
    need=re.findall(r'\(NEEDED\)\s+Shared library: \[([^\]]+)\]',r.stdout)
    cache[p]=(cls,need); return cache[p]
def sorefs(p):
    if p in scache: return scache[p]
    r=subprocess.run([ST,'-a','-n','5',p],capture_output=True,text=True,errors='replace')
    s=set(x.strip().split('/')[-1] for x in r.stdout.splitlines() if re.match(r'^[/\w.@+-]*[\w@.+-]+\.so$',x.strip()))
    scache[p]=s; return s
def resolve(lib,cls):
    d='lib64' if cls=='64' else 'lib'
    for sub in ['','hw/','egl/','soundfx/','sensors/','camera/','mediadrm/']:
        p=os.path.join(V,d,sub,lib)
        if os.path.isfile(p): return p
    return None
def mappath(b):
    for pre in ('/system/vendor/','/vendor/'):
        if b.startswith(pre): return os.path.join(V,b[len(pre):])
    return None
roots={}
for row in csv.reader(open(svc),delimiter='\t'):
    if row[0]!='INIT': continue
    p=mappath(row[4].split()[0] if row[4] else '')
    if p and os.path.isfile(p) and open(p,'rb').read(4)==b'\x7fELF':
        roots.setdefault(p,set()).add(row[3])
for p in glob.glob(V+'/bin/hw/*'):
    if p not in roots: roots[p]={'(bin/hw, no rc service)'}
# INFERENCE edges: passthrough impl + hw_get_module ids
HWMOD={'android.hardware.graphics.composer@2.4-service':['hwcomposer.trinket.so','gralloc.trinket.so'],
 'android.hardware.lights-service.qti':['lights.trinket.so'],
 'android.hardware.audio.service':['audio.primary.trinket.so','sound_trigger.primary.trinket.so','audio.usb.default.so','audio.r_submix.default.so','audio.bluetooth_qti.default.so','audio.bluetooth.default.so'],
 'android.hardware.camera.provider@2.4-service':['camera.trinket.so'],
 'android.hardware.memtrack@1.0-service':['memtrack.trinket.so'],
 'android.hardware.sensors@2.0-service.multihal':['sensors.ssc.so'],
 'android.hardware.media.omx@1.0-service':['libstagefrighthw.so'],
}
def extra(root):
    b=os.path.basename(root); cls=info(root)[0]; d='lib64' if cls=='64' else 'lib'
    out=[]
    m=re.match(r'^((?:android|vendor)\.[\w.]+)@[\d.]+-service',b)
    if m:
        pkg=m.group(1)
        for q in glob.glob(os.path.join(V,d,'hw',pkg+'@*-impl*.so')): out.append((q,'INFERENCE:HIDL passthrough impl name match'))
        if pkg=='android.hardware.audio':
            for q in glob.glob(os.path.join(V,d,'hw','*audio*impl*.so'))+glob.glob(os.path.join(V,d,'hw','android.hardware.soundtrigger@*-impl.so')): out.append((q,'INFERENCE:HIDL passthrough impl hosted by audio service'))
    if b=='android.hardware.audio.service':
        for q in glob.glob(os.path.join(V,d,'hw','*audio*impl*.so')): out.append((q,'INFERENCE:HIDL passthrough impl hosted by audio service'))
    for n in HWMOD.get(b,[]):
        q=resolve(n,cls)
        if q: out.append((q,'INFERENCE:hw_get_module/<id>.trinket.so or hals.conf'))
    return out
edges=[]; members={}
for r,names in sorted(roots.items()):
    cls,_=info(r); tag=','.join(sorted(names))
    seen=set(); stack=[r]+[q for q,_ in extra(r)]
    for q,lab in extra(r): edges.append((os.path.relpath(r,V),tag,os.path.relpath(r,V),os.path.basename(q),os.path.relpath(q,V),lab))
    while stack:
        p=stack.pop()
        if p in seen: continue
        seen.add(p)
        _,nd=info(p)
        for l in nd:
            q=resolve(l,cls)
            edges.append((os.path.relpath(r,V),tag,os.path.relpath(p,V),l,os.path.relpath(q,V) if q else 'NOT_IN_VENDOR(system/apex/vndk)','NEEDED'))
            if q: stack.append(q)
        for l in sorefs(p)-set(nd):
            q=resolve(l,cls)
            if q and q not in seen:
                edges.append((os.path.relpath(r,V),tag,os.path.relpath(p,V),l,os.path.relpath(q,V),'STRING_REF(.so name string, possible dlopen)'))
                stack.append(q)
    for p in seen: members.setdefault(p,set()).add(os.path.relpath(r,V)+'|'+tag)
with open(outdir+'/binary_needed.tsv','w') as f:
    f.write('root_binary\tinit_service_or_role\tparent_elf\tlibrary\tresolved_path_in_vendor\tedge_type\n')
    for e in edges: f.write('\t'.join(e)+'\n')
with open(W+'/members.tsv','w') as f:
    for p,s in sorted(members.items()): f.write(os.path.relpath(p,V)+'\t'+info(p)[0]+'\t'+';'.join(sorted(s))+'\n')
print(len(roots),len(edges),len(members))
