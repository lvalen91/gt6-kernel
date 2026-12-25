#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-2.0-only
# V13 generic scan: pattern classes from V13_patterns.tsv (no owner value), searched with
# ripgrep (PCRE2) in the raw capture files and in all corpus views of v13_corpus.py.
# Each candidate gets a category, a masked value, a verdict (KEEP or LEAK) and a rule.
# The protected value is never written: only masked forms and short context classes.
# Usage: python3 -I v13_generic.py <project root> <corpus dir> <patterns.tsv> <out candidates.tsv>
import os
import re
import sys
import csv
import ipaddress
import subprocess
import collections

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import v13_values as V  # noqa: E402

PROJ, CORPUS, PATS, OUT = sys.argv[1:5]
RG = os.environ.get('V13_RG', '/opt/homebrew/Caskroom/claude-code/2.1.352/claude')
DECODED = tuple(os.path.join(CORPUS, d) + os.sep for d in ('u16le', 'u16be', 'hexdec', 'b64dec', 'txtdec'))


def load_patterns():
    rows = []
    with open(PATS) as f:
        for r in csv.DictReader(f, delimiter='\t'):
            if r['id'].startswith('#'):
                continue
            rows.append(r)
    return rows


def origin_map():
    om = {}
    with open(os.path.join(CORPUS, 'map.tsv')) as f:
        next(f)
        for r in f:
            view, cp, of, mem = r.rstrip('\n').split('\t')
            om[cp] = (view, of, mem)
    return om


def run(rx, roots, case_insensitive):
    cmd = ['rg', '-P', '-a', '-o', '-b', '-n', '--null', '--no-ignore', '--hidden', '--no-messages',
           '--no-config', '-g', '!twadbfifo']
    if case_insensitive:
        cmd.append('-i')
    cmd += ['-e', rx] + roots
    pr = subprocess.run(cmd, capture_output=True, executable=RG)
    out = []
    for line in pr.stdout.split(b'\n'):
        if not line:
            continue
        path, rest = line.split(b'\0', 1)
        ln, off, mt = rest.split(b':', 2)
        out.append((path.decode(), int(ln), int(off), mt))
    return pr.returncode, out


def main():
    pats = load_patterns()
    om = origin_map()
    roots = [os.path.join(PROJ, 'source', 'captures')] + [
        os.path.join(CORPUS, d) for d in ('member', 'u16le', 'u16be', 'hexdec', 'b64dec', 'txtdec')
        if os.path.isdir(os.path.join(CORPUS, d))]
    cache = {}

    def data_of(p):
        if p not in cache:
            cache.clear()
            cache[p] = open(p, 'rb').read()
        return cache[p]

    with open(OUT, 'w') as o:
        o.write('scan id\trg exit\tview\torigin file\tmember\tline\tbyte offset\tsearched file\tsearched offset\tmatch length\n')
        summary = []
        for p in pats:
            rc, hits = run(p['regex'], roots, p['case'] == 'i')
            n = 0
            for path, ln, off, mt in hits:
                if path.startswith(DECODED):
                    d = data_of(path)
                    ls = d.rfind(b'\n', 0, off) + 1
                    tab = d.find(b'\t', ls)
                    if tab >= off:
                        continue
                view, of, mem = om.get(path, ('raw', os.path.relpath(path, PROJ), ''))
                o_ln, o_off = ln, off
                if view != 'raw' and view != 'member':
                    d = data_of(path)
                    ls = d.rfind(b'\n', 0, off) + 1
                    first = d[ls:d.find(b'\t', ls)].decode()
                    if view in ('u16le', 'u16be'):
                        o_ln, o_off = '-', first
                    else:
                        o_ln, o_off = first, '-'
                o.write('%s\t%d\t%s\t%s\t%s\t%s\t%s\t%s\t%d\t%d\n' % (
                    p['id'], rc, view, of, mem, o_ln, o_off, path, off, len(mt)))
                n += 1
            summary.append((p['id'], rc, n))
    for s in summary:
        print('%s\trg exit %d\tcandidates %d' % s)


if __name__ == '__main__':
    main()
