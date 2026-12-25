#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-2.0-only
# V13 value derivation (independent check of source/captures, D48/D64).
# Builds the list of removed protected values at run time: it compares each
# current capture file that holds a placeholder with its unredacted original
# (the 4 local archives, settings_state.tgz, and the local cache copy of the
# old project). It also reads the owner identity of the host (account name,
# full name, git name and e-mail, host names). The module holds no value and
# prints only masked forms.
import os
import io
import re
import pwd
import tarfile
import difflib
import subprocess
import collections

PH_RX = re.compile(rb'<(?:SSID|NAME|BSSID|PUBLIC-IP|IMEI15|MAC|GPS|IP|SECRET|ACCOUNT)-REDACTED>|<USER>|<CELL>|<RDS-TEXT>')
PH_CAT = {
    b'<SSID-REDACTED>': 'WIFI_SSID', b'<BSSID-REDACTED>': 'WIFI_BSSID', b'<NAME-REDACTED>': 'PERSON_NAME',
    b'<PUBLIC-IP-REDACTED>': 'PUBLIC_IP', b'<IP-REDACTED>': 'IPV6_GLOBAL', b'<IMEI15-REDACTED>': 'IMEI',
    b'<MAC-REDACTED>': 'MAC_OTHER', b'<GPS-REDACTED>': 'LOCATION', b'<SECRET-REDACTED>': 'SECRET',
    b'<ACCOUNT-REDACTED>': 'GOOGLE_ACCOUNT', b'<USER>': 'ACCOUNT_NAME', b'<CELL>': 'CELL', b'<RDS-TEXT>': 'RDS',
}
CACHE = '/Volumes/stuff/cache/gt6/pre_reorg_20261212'
ARCHIVES = ('captures_unredacted_20261215.tar.gz', 'captures_unredacted_20261215b.tar.gz',
            'captures_unredacted_20261223.tar.gz', 'captures_unredacted_20261223b.tar.gz')


def mask(v):
    """Masked shape of a value: character classes and length, no character of the value."""
    if isinstance(v, str):
        v = v.encode('utf-8', 'surrogateescape')
    s = []
    for b in v:
        c = chr(b)
        if c.isdigit():
            s.append('9')
        elif c in 'abcdefABCDEF':
            s.append('h')
        elif c.isalpha():
            s.append('a')
        elif c in ':-._/ ':
            s.append(c)
        else:
            s.append('?')
    # run-length form, for example a{5} 9{3}
    out, prev, n = [], None, 0
    for c in s + [None]:
        if c == prev:
            n += 1
            continue
        if prev is not None:
            out.append(prev if n == 1 else '%s{%d}' % (prev, n))
        prev, n = c, 1
    return ''.join(out) + ' (len %d)' % len(v)


def originals(proj):
    """Map capture-relative path -> list of (source label, bytes) of unredacted versions."""
    res = collections.defaultdict(list)
    src = os.path.join(proj, 'source')
    for a in ARCHIVES:
        with tarfile.open(os.path.join(src, a)) as tf:
            for m in tf.getmembers():
                if m.isfile():
                    rel = m.name.split('source/captures/', 1)[1]
                    res[rel].append((a, tf.extractfile(m).read()))
    sst = os.path.join(src, 'captures/aucar_runtime/field_20261210_settings_state/settings_state.tgz')
    with tarfile.open(sst) as tf:
        for m in tf.getmembers():
            if m.isfile():
                rel = 'aucar_runtime/field_20261210_settings_state/' + m.name
                res[rel].append(('settings_state.tgz', tf.extractfile(m).read()))
    return res


def cache_copy(rel):
    for p in (os.path.join(CACHE, rel), os.path.join(CACHE, 'firmware_ref', rel)):
        if os.path.isfile(p):
            return p
    return None


def removed_pairs(cur, org):
    """Yield (placeholder, removed bytes, current line no) for each placeholder in cur."""
    cl = cur.splitlines(keepends=True)
    ol = org.splitlines(keepends=True)
    sm = difflib.SequenceMatcher(None, ol, cl, autojunk=False)
    for tag, i1, i2, j1, j2 in sm.get_opcodes():
        if tag == 'equal':
            continue
        a = b''.join(ol[i1:i2])
        b = b''.join(cl[j1:j2])
        if not PH_RX.search(b):
            continue
        # character level inside the changed block
        s2 = difflib.SequenceMatcher(None, a, b, autojunk=False)
        for t, x1, x2, y1, y2 in s2.get_opcodes():
            if t == 'equal':
                continue
            new = b[y1:y2]
            old = a[x1:x2]
            for m in PH_RX.finditer(new):
                yield m.group(0), old, j1 + 1 + b[:y1].count(b'\n')
                break


def char_level(cur, org, stats=None):
    """Yield (placeholder, removed bytes, current line no).

    A value is taken only when the current line, split at its placeholders,
    matches the original line exactly in all fixed parts. Lines are paired
    one to one when the line counts are equal; else by a line diff, where only
    replaced blocks of equal size are paired. Unpaired placeholder lines are
    counted in stats['unmatched'].
    """
    cl = cur.splitlines(keepends=True)
    ol = org.splitlines(keepends=True)
    if len(cl) == len(ol):
        pairs = [(n, c, o) for n, (c, o) in enumerate(zip(cl, ol), 1)]
    else:
        pairs = []
        sm = difflib.SequenceMatcher(None, ol, cl, autojunk=False)
        for tag, i1, i2, j1, j2 in sm.get_opcodes():
            if tag == 'replace' and i2 - i1 == j2 - j1:
                pairs += [(j1 + 1 + k, cl[j1 + k], ol[i1 + k]) for k in range(j2 - j1)]
            elif tag in ('replace', 'insert'):
                for k in range(j1, j2):
                    if PH_RX.search(cl[k]) and stats is not None:
                        stats['unmatched'] += 1
    for n, c, o in pairs:
        if c == o or not PH_RX.search(c):
            continue
        parts = PH_RX.split(c)
        phs = PH_RX.findall(c)
        pat = b'(.*?)'.join(re.escape(p) for p in parts)
        m = re.fullmatch(pat, o, re.S)
        if m:
            for ph, v in zip(phs, m.groups()):
                yield ph, v, n
        elif stats is not None:
            stats['unmatched'] += 1


def owner_identity():
    """Host identity values of the owner (read at run time)."""
    vals = collections.defaultdict(set)
    pw = pwd.getpwuid(os.getuid())
    vals['ACCOUNT_NAME'].add(pw.pw_name.encode())
    for tok in re.split(r'[\s,]+', pw.pw_gecos or ''):
        if len(tok) >= 3:
            vals['OWNER_NAME'].add(tok.encode())
    cmds = {'OWNER_NAME': [['git', 'config', '--global', 'user.name']],
            'OWNER_EMAIL': [['git', 'config', '--global', 'user.email']],
            'HOST_NAME': [['scutil', '--get', 'ComputerName'], ['scutil', '--get', 'LocalHostName'],
                          ['hostname', '-s']]}
    for cat, cl in cmds.items():
        for c in cl:
            try:
                out = subprocess.run(c, capture_output=True, timeout=10).stdout.strip()
            except Exception:
                continue
            if not out:
                continue
            if cat == 'OWNER_EMAIL':
                vals[cat].add(out)
                vals['OWNER_EMAIL_LOCAL'].add(out.split(b'@')[0])
            elif cat == 'OWNER_NAME':
                vals[cat].add(out)
                for tok in re.split(rb'[\s,]+', out):
                    if len(tok) >= 3:
                        vals[cat].add(tok)
            else:
                vals[cat].add(out)
                for tok in re.split(rb'[\s\'-]+', out):
                    if len(tok) >= 4:
                        vals[cat].add(tok)
    return vals


def derive(proj):
    """Return (values: cat -> set of bytes, rows: list of (rel, line, cat, masked, source))."""
    capt = os.path.join(proj, 'source', 'captures')
    orig = originals(proj)
    vals = collections.defaultdict(set)
    rows = []
    stats = collections.Counter()
    for dp, dn, fn in os.walk(capt):
        for f in sorted(fn):
            p = os.path.join(dp, f)
            if not os.path.isfile(p) or os.path.islink(p):
                continue
            rel = os.path.relpath(p, capt)
            if rel.endswith('settings_state.tgz'):
                continue
            cur = open(p, 'rb').read()
            if not PH_RX.search(cur):
                continue
            cands = list(orig.get(rel, []))
            cc = cache_copy(rel)
            if cc:
                cands.append(('cache', open(cc, 'rb').read()))
            if not cands:
                rows.append((rel, '-', 'NO_ORIGINAL', '-', '-'))
                continue
            for label, org in cands:
                if org == cur:
                    continue
                st = collections.Counter()
                for ph, v, n in char_level(cur, org, st):
                    if PH_RX.fullmatch(v) or not v:
                        continue
                    cat = PH_CAT.get(ph, 'OTHER')
                    vals[cat].add(v)
                    rows.append((rel, n, cat, mask(v), label))
                if st['unmatched']:
                    rows.append((rel, '-', 'UNMATCHED_LINES', str(st['unmatched']), label))
    return vals, rows


if __name__ == '__main__':
    import sys
    proj = sys.argv[1]
    vals, rows = derive(proj)
    for cat in sorted(vals):
        print('%s\tdistinct %d' % (cat, len(vals[cat])))
    ident = owner_identity()
    for cat in sorted(ident):
        print('%s\tdistinct %d\t%s' % (cat, len(ident[cat]), '; '.join(sorted(mask(v) for v in ident[cat]))))
