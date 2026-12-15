#!/usr/bin/env python3
# List project lines (outside source/captures, extracts and .git) that cite a capture file path.
# Output TSV: path tail | citing file:line | type (line = followed by :NUMBER, hash = line also holds a sha256, ref = other)
# Usage: python3 -I find_citations.py <out.tsv> [tails.lst]
import os, re, subprocess, sys
PROJ = '/Volumes/stuff/projects/GT6-Kernel'; CAP = os.path.join(PROJ, 'source/captures')
tails = set()
if len(sys.argv) > 2:
    tails = set(l.strip() for l in open(sys.argv[2]) if l.strip())
for dp, dn, fn in ([] if tails else os.walk(CAP)):
    for n in fn:
        rel = os.path.relpath(os.path.join(dp, n), CAP)
        tails.add(rel if rel.count('/') <= 1 else '/'.join(rel.split('/')[-2:]))
pat = os.path.join(os.path.dirname(sys.argv[1]), '.tails.tmp')
open(pat, 'w').write('\n'.join(sorted(tails)) + '\n')
roots = [os.path.join(PROJ, d) for d in os.listdir(PROJ) if d not in ('source', 'extracts', '.git')]
roots += [os.path.join(PROJ, 'source', d) for d in os.listdir(os.path.join(PROJ, 'source')) if d != 'captures']
r = subprocess.run(['grep', '-rIlF', '-D', 'skip'] + ['--include=*.' + e for e in ('tsv', 'md', 'txt', 'py', 'sh', 'c', 'h', 'dts', 'dtsi', 'yaml', 'log', 'patch', 'json', 'csv', 'out', 'raw', 'diff')] + ['--include=SHA256SUMS*', '-f', pat] + roots, capture_output=True, text=True)
os.remove(pat)
files = [f for f in r.stdout.splitlines() if f]
H = re.compile(r'\b[0-9a-f]{64}\b')
with open(sys.argv[1], 'w') as fo:
    for f in files:
        for i, line in enumerate(open(f, errors='replace'), 1):
            for t in tails:
                k = line.find(t)
                while k >= 0:
                    end = k + len(t)
                    if end == len(line) or not (line[end].isalnum() or line[end] in '_.-'):
                        typ = 'line' if re.match(r':\d', line[end:end + 2]) else ('hash' if H.search(line) else 'ref')
                        fo.write('%s\t%s:%d\t%s\n' % (t, os.path.relpath(f, PROJ), i, typ))
                        break
                    k = line.find(t, end)
print('grep_exit', r.returncode, 'files', len(files))
