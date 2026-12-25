import sys, json, re, os, glob
HOME = os.path.expanduser('~')
ROOT = os.path.join(HOME, '.claude', 'projects')
CUR = 'b42a2bfb-bcb5-4ed6-9736-de12f4f05866'
def find(rel):
    hits = glob.glob(os.path.join(ROOT, '*', rel))
    return hits
def strings(o, out):
    if isinstance(o, str): out.append(o)
    elif isinstance(o, dict):
        for v in o.values(): strings(v, out)
    elif isinstance(o, list):
        for v in o: strings(v, out)
def norm(s):
    s = s.replace(HOME, '~')
    return s
for log in sys.argv[1:]:
    txt = open(log, encoding='utf-8').read().split('\n')
    blocks = []; cur = None
    for l in txt:
        m = re.match(r'^### (\S+) line (\d+) \(([^,]+), ([^)]*)\)', l)
        if m:
            cur = [m.group(1), int(m.group(2)), m.group(3), m.group(4), []]; blocks.append(cur); continue
        if cur is not None: cur[4].append(l)
    print('==', os.path.basename(log), 'blocks', len(blocks))
    for rel, n, kind, ts, lines in blocks:
        if CUR in rel: print('  CURRENT SESSION CITED', rel); continue
        f = find(rel)
        if len(f) != 1: print('  FILE', rel, 'hits', len(f)); continue
        with open(f[0], encoding='utf-8') as fh:
            for i, jl in enumerate(fh, 1):
                if i == n: break
            else:
                print('  LINE MISSING', rel, n); continue
        o = json.loads(jl)
        ss = []; strings(o, ss)
        ss = [norm(s) for s in ss]
        blob = '\n'.join(ss)
        role = o.get('type'); tsj = o.get('timestamp')
        ok = 0; bad = []
        while lines and lines[-1].strip() == '': lines.pop()
        for l in lines:
            t = l
            if kind == 'tool call' and t.startswith('$ '): t = t[2:]
            if t.strip() == '': continue
            parts = [p for p in re.split(r'<REDACTED[^>]*>', t) if p.strip()]
            if all(p in blob for p in parts): ok += 1
            else:
                # try tab-joined continuation: check pieces split on tabs
                sub = [q for p in parts for q in p.split('\t') if q.strip()]
                if all(q in blob for q in sub): ok += 1; bad.append(('TABSPLIT', l[:100]))
                else: bad.append(('MISS', l[:160]))
        print('  %s L%d %s jsontype=%s ts_match=%s ok=%d bad=%d' % (rel.split('/')[-1][:12], n, kind, role, (tsj == ts) if tsj else 'n/a:'+str(tsj), ok, len([b for b in bad if b[0]=='MISS'])))
        for b in bad: print('     ', b)
