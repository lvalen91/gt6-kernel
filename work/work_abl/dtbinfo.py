#!/usr/bin/env python3
# List concatenated DTBs (dtb section) or DTBO table entries with root ids.
# Usage: dtbinfo.py dtb|dtbo <file>
import sys, struct
mode, fn = sys.argv[1], sys.argv[2]
d = open(fn, 'rb').read()
def props(blob):
    off_struct, off_strings = struct.unpack_from('>II', blob, 8)
    p = off_struct; depth = 0; out = {}
    while True:
        tok = struct.unpack_from('>I', blob, p)[0]; p += 4
        if tok == 1:
            e = blob.index(b'\0', p); p = (e + 4) & ~3; depth += 1
        elif tok == 2:
            depth -= 1
            if depth == 0: break
        elif tok == 3:
            ln, no = struct.unpack_from('>II', blob, p); p += 8
            val = blob[p:p+ln]; p = (p + ln + 3) & ~3
            if depth == 1:
                name = blob[off_strings+no:blob.index(b'\0', off_strings+no)].decode()
                out[name] = val
        elif tok == 4: continue
        elif tok == 9: break
    return out
def fmt(v, cells=True):
    if v is None: return '-'
    if len(v) % 4 == 0 and not (v[-1:] == b'\0' and all(32 <= c < 127 or c == 0 for c in v) and len(v) > 4 and v[0] >= 32):
        return '<' + ' '.join('%#x' % x for x in struct.unpack('>%dI' % (len(v)//4), v)) + '>'
    return '"' + v.rstrip(b'\0').decode('latin1').replace('\0', '","') + '"'
def show(i, off, blob):
    pr = props(blob)
    print('\t'.join([str(i), hex(off), str(len(blob)), fmt(pr.get('model')), fmt(pr.get('compatible')), fmt(pr.get('qcom,msm-id')), fmt(pr.get('qcom,board-id')), fmt(pr.get('qcom,pmic-id'))]))
print('idx\toffset\tsize\tmodel\tcompatible\tqcom,msm-id\tqcom,board-id\tqcom,pmic-id')
if mode == 'dtb':
    off = 0; i = 0
    while off + 8 <= len(d) and d[off:off+4] == b'\xd0\x0d\xfe\xed':
        ts = struct.unpack_from('>I', d, off+4)[0]
        show(i, off, d[off:off+ts]); off += ts; i += 1
    print('# trailing bytes after last DTB:', len(d) - off)
else:
    magic, total, hsz, esz, cnt, eoff, pg, ver = struct.unpack_from('>8I', d, 0)
    print('# dt_table magic=%#x total=%d header=%d entry_size=%d count=%d entries_off=%d page=%d version=%d' % (magic, total, hsz, esz, cnt, eoff, pg, ver))
    for i in range(cnt):
        dsz, doff, did, drev, c0, c1, c2, c3 = struct.unpack_from('>8I', d, eoff + i*esz)
        print('# entry %d dt_size=%d dt_offset=%#x id=%#x rev=%#x custom=%#x,%#x,%#x,%#x' % (i, dsz, doff, did, drev, c0, c1, c2, c3))
        show(i, doff, d[doff:doff+dsz])
