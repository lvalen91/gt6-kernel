import re, sys, hashlib
out = sys.argv[1]; specs = sys.argv[2:]   # file::pathprefix::mode(all|props)::note
rows = []
for spec in specs:
    fn, want, mode, note = spec.split('::')
    sha = hashlib.sha256(open(fn,'rb').read()).hexdigest()[:16]
    stack = []
    for i, line in enumerate(open(fn, encoding='latin1'), 1):
        s = line.strip()
        m = re.match(r'^(?:[\w,.-]+:\s*)*([^\s{=]+)\s*\{$', s)
        if m:
            stack.append(m.group(1)); continue
        if s.startswith('};'):
            if stack: stack.pop()
            continue
        path = '/' + '/'.join(stack[1:]) if stack else '/'
        if mode == 'exact' and path != want: continue
        if mode == 'tree' and not (path == want or path.startswith(want + '/')): continue
        mp = re.match(r'^([^=;]+?)\s*(?:=\s*(.*))?;$', s)
        if mp:
            prop, val = mp.group(1), (mp.group(2) if mp.group(2) is not None else '(empty/boolean)')
            if 'command' in prop and len(val) > 60 and 'status' not in prop: val = val[:60] + '...(truncated)'
            rows.append((fn.split('/')[-1], path, prop, val, note, '%s:%d (sha256 %s...)' % (fn.split('/')[-1], i, sha)))
with open(out, 'w') as o:
    o.write('file\tnode_path\tproperty\tvalue\tnote\tevidence\n')
    for r in rows: o.write('\t'.join(r) + '\n')
print(len(rows))
