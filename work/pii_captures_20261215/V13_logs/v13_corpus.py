#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-2.0-only
# V13 corpus builder: makes searchable views of every regular file in source/captures.
# Views (each one a file in the scratch folder, mapped in map.tsv):
#   raw      the file itself (searched in place, not copied)
#   member   each member of a tar, tgz, gz or zip (nested archives opened, up to 4 levels),
#            and the decompressed tar stream of a gzip file (tar headers included)
#   u16le / u16be   UTF-16 string runs (4+ characters) of each binary item
#   hexdec   ASCII and UTF-16 runs decoded from hex byte runs in text (0x41 0x42, 41 42, 4142...)
#   b64dec   printable runs decoded from base64 runs (16+ characters) in text
#   txtdec   lines with URL escapes, XML entities or \uXXXX escapes, decoded
# The script copies no protected value to the project; it writes only to the scratch folder.
# Usage: python3 -I v13_corpus.py <project root> <scratch corpus dir>
import os
import io
import re
import sys
import stat
import gzip
import html
import base64
import tarfile
import zipfile
import hashlib
import binascii
import urllib.parse

PROJ, OUT = sys.argv[1:3]
CAPT = os.path.join(PROJ, 'source', 'captures')
os.makedirs(OUT, exist_ok=True)
mapf = open(os.path.join(OUT, 'map.tsv'), 'w')
mapf.write('view\tcorpus file\torigin file\tmember\n')
inv = open(os.path.join(OUT, 'inventory.tsv'), 'w')
inv.write('file\tsize\tsha256\tkind\tmembers\tread error\n')
N = [0]


CTRL = re.compile(rb'[\x00-\x1f\x7f]')


def clean(b):
    """Decoded text goes on one line of its view: control characters become spaces."""
    return CTRL.sub(b' ', b)


def newpath(kind, ext='bin'):
    N[0] += 1
    d = os.path.join(OUT, kind)
    os.makedirs(d, exist_ok=True)
    return os.path.join(d, '%06d.%s' % (N[0], ext))


def is_binary(d):
    s = d[:65536]
    if not s:
        return False
    if b'\x00' in s:
        return True
    bad = sum(1 for b in s if b < 9 or (13 < b < 32 and b != 27) or b == 127)
    return bad > len(s) * 0.05


RX_U16LE = re.compile(rb'(?:[\x20-\x7e\xa0-\xff][\x00]|[\x00-\xff][\x01-\x9f\xa0-\xd7\xe0-\xff](?<![\x00-\x1f]\x00)){4,}')
RX_U16LE_A = re.compile(rb'(?:[\x20-\x7e][\x00]){4,}')
RX_U16BE_A = re.compile(rb'(?:[\x00][\x20-\x7e]){4,}')
RX_HEXRUN_SP = re.compile(rb'(?:(?:0[xX])?[0-9A-Fa-f]{2}[ ,:]+){3,}(?:0[xX])?[0-9A-Fa-f]{2}(?![0-9A-Fa-f])')
RX_HEXRUN_CONT = re.compile(rb'(?<![0-9A-Za-z])(?:[0-9A-Fa-f]{2}){6,}(?![0-9A-Za-z])')
RX_B64 = re.compile(rb'(?<![A-Za-z0-9+/_-])[A-Za-z0-9+/_-]{16,}={0,2}')
RX_PRINT = re.compile(rb'[\x20-\x7e]{4,}')
RX_ESC = re.compile(rb'%[0-9A-Fa-f]{2}|&(?:#\d+|#x[0-9A-Fa-f]+|[a-z]+);|\\u[0-9A-Fa-f]{4}|\\x[0-9A-Fa-f]{2}')


def utf16_views(d, origin, member):
    for kind, rx, enc in (('u16le', RX_U16LE_A, 'utf-16-le'), ('u16be', RX_U16BE_A, 'utf-16-be')):
        out = []
        for m in rx.finditer(d):
            out.append(b'%d\t' % m.start() + clean(m.group(0).decode(enc).encode()))
        # also non-ASCII BMP runs (names in other scripts), little-endian only
        if kind == 'u16le':
            for m in RX_U16LE.finditer(d):
                if RX_U16LE_A.fullmatch(m.group(0)):
                    continue
                try:
                    t = m.group(0)[:len(m.group(0)) // 2 * 2].decode('utf-16-le')
                except UnicodeDecodeError:
                    continue
                if sum(c.isalpha() for c in t) >= 4:
                    out.append(b'%d\t' % m.start() + clean(t.encode('utf-8', 'replace')))
        if out:
            p = newpath(kind, 'txt')
            open(p, 'wb').write(b'\n'.join(out) + b'\n')
            mapf.write('%s\t%s\t%s\t%s\n' % (kind, p, origin, member))


def text_views(d, origin, member):
    hexo, b64o, txo = [], [], []
    for ln, line in enumerate(d.split(b'\n'), 1):
        if len(line) > 200000:
            line = line[:200000]
        for m in RX_HEXRUN_SP.finditer(line):
            hx = re.findall(rb'(?:0[xX])?([0-9A-Fa-f]{2})', m.group(0))
            bs = bytes(int(x, 16) for x in hx)
            for r in RX_PRINT.finditer(bs):
                hexo.append(b'%d\t' % ln + r.group(0))
            for r in RX_U16LE_A.finditer(bs):
                hexo.append(b'%d\t' % ln + clean(r.group(0).decode('utf-16-le').encode()))
        for m in RX_HEXRUN_CONT.finditer(line):
            bs = binascii.unhexlify(m.group(0))
            for r in RX_PRINT.finditer(bs):
                hexo.append(b'%d\t' % ln + r.group(0))
            for r in RX_U16LE_A.finditer(bs):
                hexo.append(b'%d\t' % ln + clean(r.group(0).decode('utf-16-le').encode()))
        for m in RX_B64.finditer(line):
            s = m.group(0)
            for alt in (s, s.replace(b'-', b'+').replace(b'_', b'/')):
                pad = alt.rstrip(b'=') + b'=' * (-len(alt.rstrip(b'=')) % 4)
                try:
                    bs = base64.b64decode(pad, validate=False)
                except (binascii.Error, ValueError):
                    continue
                for r in RX_PRINT.finditer(bs):
                    if len(r.group(0)) >= 5:
                        b64o.append(b'%d\t' % ln + r.group(0))
        if RX_ESC.search(line):
            t = line.decode('utf-8', 'replace')
            try:
                t2 = urllib.parse.unquote(t)
                t2 = html.unescape(t2)
                t2 = re.sub(r'\\u([0-9A-Fa-f]{4})', lambda x: chr(int(x.group(1), 16)), t2)
                t2 = re.sub(r'\\x([0-9A-Fa-f]{2})', lambda x: chr(int(x.group(1), 16)), t2)
            except Exception:
                t2 = t
            if t2 != t:
                txo.append(b'%d\t' % ln + clean(t2.encode('utf-8', 'replace')))
    for kind, out in (('hexdec', hexo), ('b64dec', b64o), ('txtdec', txo)):
        if out:
            p = newpath(kind, 'txt')
            open(p, 'wb').write(b'\n'.join(out) + b'\n')
            mapf.write('%s\t%s\t%s\t%s\n' % (kind, p, origin, member))


def archive_members(d):
    """Yield (name, bytes). gzip: the stream; tar: members; zip: members."""
    if d[:2] == b'\x1f\x8b':
        yield '(gzip stream)', gzip.decompress(d)
        return
    if len(d) > 262 and d[257:262] == b'ustar':
        with tarfile.open(fileobj=io.BytesIO(d)) as tf:
            for m in tf.getmembers():
                if m.isfile():
                    yield m.name, tf.extractfile(m).read()
        return
    if d[:4] == b'PK\x03\x04':
        with zipfile.ZipFile(io.BytesIO(d)) as zf:
            for n in zf.namelist():
                yield n, zf.read(n)


def is_archive(d):
    return d[:2] == b'\x1f\x8b' or (len(d) > 262 and d[257:262] == b'ustar') or d[:4] == b'PK\x03\x04'


def views(d, origin, member, depth, raw_path=None):
    """Make all views of one item. Return the number of archive members."""
    n = 0
    if raw_path is None:
        p = newpath('member')
        open(p, 'wb').write(d)
        mapf.write('member\t%s\t%s\t%s\n' % (p, origin, member))
    if is_archive(d) and depth < 4:
        for name, md in archive_members(d):
            n += 1
            n += views(md, origin, (member + '::' if member else '') + name, depth + 1)
    if is_binary(d):
        utf16_views(d, origin, member)
    else:
        text_views(d, origin, member)
    return n


for dp, dn, fn in os.walk(CAPT):
    dn.sort()
    for f in sorted(fn):
        p = os.path.join(dp, f)
        st = os.lstat(p)
        rel = os.path.relpath(p, PROJ)
        if not stat.S_ISREG(st.st_mode):
            inv.write('%s\t-\t-\tNOT REGULAR\t0\t-\n' % rel)
            continue
        d = open(p, 'rb').read()
        kind = 'archive' if is_archive(d) else ('binary' if is_binary(d) else 'text')
        err = '-'
        try:
            nm = views(d, rel, '', 0, raw_path=p)
        except Exception as e:
            nm = -1
            err = type(e).__name__
        mapf.write('raw\t%s\t%s\t\n' % (p, rel))
        inv.write('%s\t%d\t%s\t%s\t%d\t%s\n' % (rel, st.st_size, hashlib.sha256(d).hexdigest(), kind, nm, err))
mapf.close()
inv.close()
print('corpus items', N[0])
