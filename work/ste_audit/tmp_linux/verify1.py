#!/usr/bin/env python3
"""Verification 1: code is unchanged after comment removal (string aware)."""
import os, sys, yaml

T = '/Volumes/stuff/projects/GT6-Kernel/work/ste_audit/tmp_linux'
L = '/Volumes/stuff/projects/GT6-Kernel/linux-6.18'


def strip_c(src):
    out, i, n = [], 0, len(src)
    line, had = [], False
    lines = []

    def flush():
        nonlocal line, had
        s = ''.join(line)
        if had:
            s = s.rstrip()
            if s.strip() == '':
                line, had = [], False
                return
        lines.append(s)
        line, had = [], False

    while i < n:
        c = src[i]
        if c == '\n':
            flush(); i += 1
        elif src.startswith('/*', i):
            j = src.find('*/', i + 2)
            assert j >= 0
            had = True
            # newlines inside the comment: end lines that are comment-only
            seg = src[i:j + 2]
            for _ in range(seg.count('\n')):
                flush(); had = True
            i = j + 2
        elif src.startswith('//', i):
            j = src.find('\n', i)
            had = True
            i = n if j < 0 else j
        elif c in '"\'':
            j = i + 1
            while src[j] != c:
                j += 2 if src[j] == '\\' else 1
            line.append(src[i:j + 1]); i = j + 1
        else:
            line.append(c); i += 1
    if line or had:
        flush()
    return '\n'.join(lines)


def strip_yaml(d):
    if isinstance(d, dict):
        return {k: strip_yaml(v) for k, v in d.items() if k not in ('description', 'title')}
    if isinstance(d, list):
        return [strip_yaml(x) for x in d]
    return d


def kconf_nonhelp(t):
    out, inhelp = [], False
    for l in t.split('\n'):
        if l.startswith('config '):
            inhelp = False
        if inhelp and (l.startswith('\t  ') or l == ''):
            continue
        if l.strip() == 'help':
            inhelp = True
        out.append(l)
    return out


pairs = []
for base, new in ((T + '/orig', L), (T + '/orig6', T + '/edit6')):
    for dp, _, fs in os.walk(base):
        for f in [x for x in fs if x != '.DS_Store']:
            o = os.path.join(dp, f)
            rel = os.path.relpath(o, base)
            if rel.startswith('soc_camera/') or rel.endswith('.patch'):
                if not rel.endswith('.tsv'):
                    continue
            pairs.append((rel, o, os.path.join(new, rel)))

bad = 0
stats = {}
for rel, o, n in sorted(pairs):
    ra_, rb_ = open(o, 'rb').read(), open(n, 'rb').read()
    try:
        a, b = ra_.decode(), rb_.decode()
    except UnicodeDecodeError:
        print(('OK ' if ra_ == rb_ else 'BAD') + ' binary', rel)
        bad += ra_ != rb_
        continue
    changed = a != b
    if rel.endswith(('.c', '.h', '.in', '.dtsi')):
        kind = 'c-strip'
        ok = strip_c(a) == strip_c(b)
    elif rel.endswith('.yaml'):
        kind = 'yaml-parsed'
        ok = strip_yaml(yaml.safe_load(a)) == strip_yaml(yaml.safe_load(b))
    elif rel.endswith('Kconfig.fragment'):
        kind = 'kconfig-nonhelp'
        ok = kconf_nonhelp(a) == kconf_nonhelp(b)
    elif rel.endswith('.tsv'):
        kind = 'tsv-shape'
        ra, rb = a.split('\n'), b.split('\n')
        ok = len(ra) == len(rb) and all(x.count('\t') == y.count('\t') for x, y in zip(ra, rb)) \
            and ra[0] == rb[0]
        if rel.endswith('SHA256SUMS.tsv'):
            ok = True
    else:
        kind = 'other(unchanged?)'
        ok = not changed or rel.endswith('SHA256SUMS.tsv')
    if changed:
        long = [i + 1 for i, l in enumerate(b.split('\n')) if len(l.expandtabs(8)) > 100
                and not rel.endswith('.tsv')]
        ws = [i + 1 for i, l in enumerate(b.split('\n')) if l != l.rstrip()
              and not rel.endswith('.tsv')]
        newlong = [x for x in long if b.split('\n')[x - 1] not in a.split('\n')]
        if newlong or ws:
            ok = False
            print('STYLE', rel, 'long', newlong, 'ws', ws)
    print(f"{'OK ' if ok else 'BAD'} {'changed  ' if changed else 'unchanged'} {kind:16} {rel}")
    bad += not ok
print('FAILURES', bad)
sys.exit(1 if bad else 0)
