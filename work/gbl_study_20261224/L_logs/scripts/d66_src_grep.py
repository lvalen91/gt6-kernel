#!/usr/bin/env python3
# Read-only D66 source check: match each line of the source files under the given
# roots against pattern files (one regex per line, '#' = comment, case-insensitive).
# Usage: d66_src_grep.py --patterns P1 [--patterns P2 ...] ROOT [ROOT ...]
# Output: per-pattern hit count, then "pattern<TAB>path:line<TAB>text" for each hit.
# Exit: 0 = no hit, 1 = hits, 2 = usage or read error.
import os, re, sys

pats, roots, a = [], [], sys.argv[1:]
while a:
    x = a.pop(0)
    if x == '--patterns':
        pf = a.pop(0)
        for l in open(pf, encoding='utf-8'):
            l = l.strip()
            if l and not l.startswith('#'):
                pats.append((pf.split('/')[-1], l, re.compile(l, re.I)))
    else:
        roots.append(x)
if not pats or not roots:
    sys.exit(2)
EXT = ('.rs', '.c', '.h', '.cc', '.cpp', '.py', '.bzl', '.bazel', '.S', '.s', '.ld', '.toml', '.md', '.sh')
hits, nfiles, errs = [], 0, 0
for root in roots:
    for dp, dns, fns in os.walk(root):
        dns[:] = [d for d in dns if d not in ('.git', '.repo')]
        for fn in fns:
            if not (fn.endswith(EXT) or fn in ('BUILD', 'Android.bp')):
                continue
            p = os.path.join(dp, fn)
            nfiles += 1
            try:
                for i, line in enumerate(open(p, encoding='utf-8', errors='replace'), 1):
                    for src, s, r in pats:
                        if r.search(line):
                            hits.append((src, s, p, i, line.strip()[:200]))
            except OSError:
                errs += 1
print('# files scanned: %d, read errors: %d, roots: %s' % (nfiles, errs, ' '.join(roots)))
for src, s, _ in pats:
    print('# count\t%s\t%s\t%d' % (src, s, sum(1 for h in hits if h[1] == s)))
for src, s, p, i, t in hits:
    print('%s\t%s:%d\t%s' % (s, p, i, t))
sys.exit(1 if hits else (2 if errs else 0))
