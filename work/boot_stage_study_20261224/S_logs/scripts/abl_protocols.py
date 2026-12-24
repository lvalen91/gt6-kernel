#!/usr/bin/env python3
# List the protocol and GUID C names that LinuxLoader links (LinuxLoader.inf plus
# the library .inf files that the package .dsc maps for its LibraryClasses), and
# resolve each name to its GUID value from the .dec files of the tree.
# Usage: abl_protocols.py <tree> -> TSV: kind, cname, guid, inf
import os, re, sys
tree = sys.argv[1]
def sections(path):
    cur = None; out = {}
    for ln in open(path, errors='replace'):
        ln = ln.split('#')[0].strip()
        if not ln: continue
        m = re.match(r'^\[([^\]]+)\]', ln)
        if m:
            cur = [s.strip().split('.')[0] for s in m.group(1).split(',')][0]; continue
        if cur: out.setdefault(cur, []).append(ln)
    return out
dsc = os.path.join(tree, 'QcomModulePkg/QcomModulePkg.dsc')
libmap = {}
for ln in open(dsc, errors='replace'):
    ln = ln.split('#')[0].strip()
    m = re.match(r'^(\w+)\|([\w/\.\-]+\.inf)', ln)
    if m and m.group(1) not in libmap: libmap[m.group(1)] = m.group(2)
ll = os.path.join(tree, 'QcomModulePkg/Application/LinuxLoader/LinuxLoader.inf')
todo = [ll]; seen = set(); names = {}
while todo:
    p = todo.pop()
    if p in seen or not os.path.exists(p): continue
    seen.add(p); s = sections(p)
    for k in ('Protocols', 'Guids'):
        for e in s.get(k, []):
            n = e.split('|')[0].split()[0]
            names.setdefault((k, n), os.path.relpath(p, tree))
    for lc in s.get('LibraryClasses', []):
        lc = lc.split('|')[0].split()[0]
        if lc in libmap: todo.append(os.path.join(tree, libmap[lc]))
guids = {}
for root, dirs, files in os.walk(tree):
    if '.git' in root: continue
    for f in files:
        if not f.endswith('.dec'): continue
        for ln in open(os.path.join(root, f), errors='replace'):
            m = re.match(r'^\s*(g\w+)\s*=\s*(\{.*\})', ln)
            if m and m.group(1) not in guids:
                g = [int(x, 16) for x in re.findall(r'0x[0-9a-fA-F]+', m.group(2))]
                if len(g) == 11:
                    guids[m.group(1)] = '%08x-%04x-%04x-%s-%s' % (g[0], g[1], g[2], ''.join('%02x' % x for x in g[3:5]), ''.join('%02x' % x for x in g[5:]))
for (k, n), inf in sorted(names.items()):
    print('\t'.join([k, n, guids.get(n, 'UNRESOLVED'), inf]))
print('# infs scanned: %d' % len(seen), file=sys.stderr)
