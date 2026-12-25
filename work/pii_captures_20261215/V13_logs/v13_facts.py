#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-2.0-only
# V13 evidence check: each FACTS.tsv citation into source/captures must still hold its evidence
# after the redaction rounds. For each cited path: does it exist; is it published (not git-ignored);
# do the cited lines exist; does a cited line hold a redaction placeholder; did a redaction change
# a cited line (compared with the unredacted original, where one exists); is each quoted text there.
# Output: TSV, no protected value (lines that changed are given by number and placeholder type only).
# Usage: python3 -I v13_facts.py <project root> <out.tsv>
import os
import re
import sys
import subprocess

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import v13_values as V  # noqa: E402

PROJ, OUT = sys.argv[1:3]
FACTS = os.path.join(PROJ, 'FACTS.tsv')
CAPT = os.path.join(PROJ, 'source', 'captures')
RX_CIT = re.compile(r'(source/captures/[^\s;,()":]+|(?<![\w/])(?:aucar_runtime/|field_[0-9]{8}[^\s;,()":]*|device_pull_[0-9]{8}/)[^\s;,()":]*)'
                    r'(?::([0-9][0-9,\- ]*[0-9]|[0-9]+))?(?:\s*\+\s*(0x[0-9a-fA-F]+))?(?:\s+"((?:[^"\\]|\\.)*)")?')


def lines_of(spec):
    out = set()
    for part in re.split(r'[, ]+', spec or ''):
        if not part:
            continue
        if '-' in part:
            a, b = part.split('-', 1)
            if a.isdigit() and b.isdigit() and int(b) >= int(a) and int(b) - int(a) < 5000:
                out.update(range(int(a), int(b) + 1))
        elif part.isdigit():
            out.add(int(part))
    return sorted(out)


def resolve(tok, last_dir):
    cands = []
    if tok.startswith('source/captures/'):
        cands.append(os.path.join(PROJ, tok))
    else:
        cands += [os.path.join(CAPT, tok), os.path.join(CAPT, 'aucar_runtime', tok)]
        if last_dir:
            cands.append(os.path.join(last_dir, tok))
    for c in cands:
        c = c.rstrip('/.')
        if os.path.exists(c):
            return c
    return None


def ignored(path):
    r = subprocess.run(['git', '-C', PROJ, 'check-ignore', '-q', os.path.relpath(path, PROJ)])
    return r.returncode == 0


def main():
    orig = V.originals(PROJ)
    rows = []
    with open(FACTS, encoding='utf-8') as f:
        header = f.readline().rstrip('\n').split('\t')
        for n, line in enumerate(f, 2):
            cols = line.rstrip('\n').split('\t')
            fid = cols[0]
            text = '\t'.join(cols[3:7]) if len(cols) > 6 else '\t'.join(cols[1:])
            if 'source/captures' not in text and 'field_20' not in text and 'aucar_runtime' not in text:
                continue
            last_dir = None
            for m in RX_CIT.finditer(text):
                tok, lspec, off, quote = m.group(1), m.group(2), m.group(3), m.group(4)
                tok = tok.rstrip('.:')
                if not tok.startswith('source/captures') and last_dir is None and not tok.startswith(('aucar_runtime', 'field_', 'device_pull')):
                    continue
                p = resolve(tok, last_dir)
                if p is None:
                    rows.append((fid, n, tok, lspec or '-', 'MISSING PATH', '-', '-', '-', '-'))
                    continue
                last_dir = p if os.path.isdir(p) else os.path.dirname(p)
                pub = 'git-ignored' if ignored(p) else 'published'
                if os.path.isdir(p):
                    rows.append((fid, n, os.path.relpath(p, PROJ), '-', 'DIRECTORY EXISTS', pub, '-', '-', '-'))
                    continue
                data = open(p, 'rb').read()
                cl = data.splitlines()
                want = lines_of(lspec)
                miss = [x for x in want if x > len(cl)]
                ph = [x for x in want if x <= len(cl) and V.PH_RX.search(cl[x - 1])]
                rel = os.path.relpath(p, CAPT)
                changed = '-'
                od = orig[rel][0][1] if rel in orig else None
                if od is None and V.cache_copy(rel):
                    od = open(V.cache_copy(rel), 'rb').read()
                if od is not None and want:
                    ol = od.splitlines()
                    ch = [x for x in want if x <= len(cl) and x <= len(ol) and cl[x - 1] != ol[x - 1]]
                    changed = ','.join(map(str, ch)) if ch else 'none'
                qres = '-'
                if quote:
                    q = quote.replace('\\"', '"').encode()
                    if want:
                        hit = any(q in cl[x - 1] for x in want if x <= len(cl))
                        qres = 'FOUND IN CITED LINES' if hit else ('FOUND IN FILE' if q in data else 'NOT FOUND')
                    else:
                        qres = 'FOUND IN FILE' if q in data else 'NOT FOUND'
                status = 'OK'
                if miss:
                    status = 'LINE MISSING %s' % ','.join(map(str, miss))
                elif quote and qres == 'NOT FOUND':
                    status = 'QUOTE NOT FOUND'
                elif ph:
                    status = 'CITED LINE HAS PLACEHOLDER'
                phs = ','.join('%d:%s' % (x, ';'.join(sorted(set(t.decode() for t in V.PH_RX.findall(cl[x - 1]))))) for x in ph) or '-'
                rows.append((fid, n, os.path.relpath(p, PROJ), lspec or (off or '-'), status, pub, phs, changed, qres))
    with open(OUT, 'w') as o:
        o.write('fact id\tFACTS.tsv line\tcited path\tcited lines or offset\tstatus\tpublication\tcited lines with placeholder\tcited lines changed by redaction\tquoted text\n')
        for r in rows:
            o.write('\t'.join(str(x) for x in r) + '\n')
    st = {}
    for r in rows:
        st[r[4]] = st.get(r[4], 0) + 1
    print('citations', len(rows), st)


if __name__ == '__main__':
    main()
