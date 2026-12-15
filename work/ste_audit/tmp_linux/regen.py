#!/usr/bin/env python3
"""Rebuild patches 0001-0006 from edited sources.

usage: regen.py old|new OUTDIR
  old: sources = tmp_linux/orig + orig6, messages = original (must reproduce originals)
  new: sources = linux-6.18 + edit6, messages = tmp_linux/msgs
"""
import os, re, subprocess, sys

ROOT = '/Volumes/stuff/projects/GT6-Kernel'
T = ROOT + '/work/ste_audit/tmp_linux'
R = T + '/recon'
PATCHES = ['0001', '0002', '0003', 'soc_camera/0004', 'soc_camera/0005', 'soc_camera/0006']
KCONF = {'drivers/gpu/drm/bridge/Kconfig', 'drivers/input/misc/Kconfig', 'drivers/media/i2c/Kconfig'}
CAMIN = 'arch/arm64/boot/dts/qcom/gt6-camera-inputs.dtsi'

mode, outdir = sys.argv[1], sys.argv[2]
SRC = T + '/orig' if mode == 'old' else ROOT + '/linux-6.18'
SRC6 = T + '/orig6' if mode == 'old' else T + '/edit6'
OSRC = T + '/orig'


def git(*a, inp=None):
    return subprocess.run(['git', '-C', R] + list(a), check=True, capture_output=True,
                          input=inp).stdout


def rd(p):
    with open(p, 'rb') as f:
        return f.read()


old_commits = git('rev-list', '--reverse', 'base..old').decode().split()
assert len(old_commits) == 6
git('checkout', '-q', '-f', '-B', 'new', 'base')
touched = {}   # path -> first patch index
new_commits = []
for i, c in enumerate(old_commits):
    files = git('diff', '--name-only', c + '~1', c).decode().split()
    for f in files:
        touched.setdefault(f, i)
    git('checkout', c, '--', '.')
    for f in touched:
        dst = os.path.join(R, f)
        if f in KCONF:
            d = os.path.dirname(f)
            ofr, nfr = rd(f'{OSRC}/{d}/Kconfig.fragment'), rd(f'{SRC}/{d}/Kconfig.fragment')
            cur = rd(dst)
            ob = [b.rstrip(b'\n') + b'\n' for b in re.split(rb'(?m)^(?=config )', ofr) if b.strip()]
            nb = [b.rstrip(b'\n') + b'\n' for b in re.split(rb'(?m)^(?=config )', nfr) if b.strip()]
            assert len(ob) == len(nb), f
            for o_, n_ in zip(ob, nb):
                assert o_.split(b'\n', 1)[0] == n_.split(b'\n', 1)[0], f
                assert cur.count(o_) == 1, f
                cur = cur.replace(o_, n_)
            data = cur
        elif f == CAMIN:
            data = rd(f'{SRC6}/{f}') if i == 5 else rd(f'{SRC}/{f}')
        elif os.path.exists(f'{SRC6}/{f}'):
            data = rd(f'{SRC6}/{f}')
        elif os.path.exists(f'{SRC}/{f}'):
            data = rd(f'{SRC}/{f}')
        else:
            continue   # Makefiles: no prose, keep old content
        with open(dst, 'wb') as fh:
            fh.write(data)
    git('add', '-A')
    git('commit', '-q', '-m', f'new {i + 1}')
    new_commits.append(git('rev-parse', 'HEAD').decode().strip())

os.makedirs(outdir + '/soc_camera', exist_ok=True)
for i, p in enumerate(PATCHES):
    origf = [x for x in os.listdir(os.path.dirname(f'{OSRC}/{p}') or '.')
             if x.startswith(os.path.basename(p) + '-') and x.endswith('.patch')][0]
    rel = (os.path.dirname(p) + '/' if '/' in p else '') + origf
    old = rd(f'{OSRC}/{rel}').decode()
    head, rest = old.split('\n---\n', 1)
    oldstat, rest2 = rest.split('\n\n', 1)
    oldbody, trailer = rest2.split('\n-- \n', 1)
    trailer = '\n-- \n' + trailer
    oldsecs = re.split(r'(?m)^(?=diff --git )', oldbody + '\n')
    oldsecs = [s for s in oldsecs if s]
    order = [s.split('\n', 1)[0] for s in oldsecs]
    abbrev = {}
    for s in oldsecs:
        m = re.search(r'(?m)^index ([0-9a-f]+)\.\.([0-9a-f]+)', s)
        abbrev[s.split('\n', 1)[0]] = (len(m.group(1)), len(m.group(2)))
    nc = new_commits[i]
    full = git('diff', '--full-index', nc + '~1', nc).decode()
    secs = [s for s in re.split(r'(?m)^(?=diff --git )', full) if s]
    secd = {s.split('\n', 1)[0]: s for s in secs}
    assert sorted(secd) == sorted(order), (p, sorted(secd), order)
    out = []
    for k in order:
        a, b = abbrev[k]
        out.append(re.sub(r'(?m)^index ([0-9a-f]+)\.\.([0-9a-f]+)',
                          lambda m: f'index {m.group(1)[:a]}..{m.group(2)[:b]}', secd[k], count=1))
    body = ''.join(out)
    assert body.endswith('\n')
    body = body[:-1]
    if i in (0, 1):
        stat = git('diff', '--stat=72', nc + '~1', nc).decode().rstrip('\n')
    elif i == 2:
        stat = '\n'.join(' ' + l for l in git('diff', '--stat=80', nc + '~1', nc).decode().rstrip('\n').split('\n'))
    else:
        # hand formatted stat: update numbers only
        num = {}
        for l in git('diff', '--numstat', nc + '~1', nc).decode().split('\n'):
            if l:
                a_, d_, f_ = l.split('\t')
                num[f_] = (int(a_), int(d_))
        lines = oldstat.split('\n')
        newl = []
        ta = td = 0
        for l in lines[:-1]:
            m = re.match(r'^(\s*)(\S+)(\s*\|\s*)(\d+)(.*)$', l)
            name = m.group(2)
            cand = [f for f in num if f == name or (name.startswith('...') and f.endswith(name[3:]))]
            assert len(cand) == 1, (l, cand)
            a_, d_ = num[cand[0]]
            ta += a_; td += d_
            tot = a_ + d_
            pre = m.group(1) + m.group(2) + m.group(3)
            width = len(m.group(3)) - len(m.group(3).rstrip(' ')) + len(m.group(4))
            pre = m.group(1) + m.group(2) + m.group(3).rstrip(' ')
            graph = m.group(5)
            if int(m.group(4)) != tot:
                g = graph.strip()
                if g:
                    # rescale: keep the total graph length, split +/- by ratio
                    n = len(g)
                    np_ = round(n * a_ / tot) if tot else 0
                    graph = ' ' + '+' * np_ + '-' * (n - np_)
            newl.append(f'{pre}{str(tot).rjust(width)}{graph}')
        fn = len(lines) - 1
        summ = f' {fn} file{"s" if fn > 1 else ""} changed'
        if ta:
            summ += f', {ta} insertion{"s" if ta != 1 else ""}(+)'
        if td:
            summ += f', {td} deletion{"s" if td != 1 else ""}(-)'
        lead = re.match(r'^(\s*)', lines[-1]).group(1)
        newl.append(lead + summ.lstrip(' '))
        stat = '\n'.join(newl)
    if mode == 'new':
        mh = rd(f'{T}/msgs/{os.path.basename(p)}.head').decode()
        mb = rd(f'{T}/msgs/{os.path.basename(p)}.body').decode()
        head = (mh + mb).rstrip('\n')
    text = head + '\n---\n' + stat + '\n\n' + body + trailer
    with open(f'{outdir}/{rel}', 'w') as fh:
        fh.write(text)
    print('wrote', rel, 'commit', nc[:9])
