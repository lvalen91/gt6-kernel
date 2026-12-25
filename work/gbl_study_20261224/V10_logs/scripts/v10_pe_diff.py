#!/usr/bin/env python3
"""V10: group byte differences of two PE files and name the PE region of each group."""
import struct, sys
a = open(sys.argv[1], 'rb').read(); b = open(sys.argv[2], 'rb').read()
pe = struct.unpack_from('<I', a, 0x3c)[0]
nsec = struct.unpack_from('<H', a, pe + 6)[0]; opt = struct.unpack_from('<H', a, pe + 20)[0]
print('PE header at 0x%x TimeDateStamp old=0x%08x new=0x%08x' % (pe, struct.unpack_from('<I', a, pe + 8)[0], struct.unpack_from('<I', b, pe + 8)[0]))
secs = []
for i in range(nsec):
    s = pe + 24 + opt + 40 * i
    name = a[s:s + 8].rstrip(b'\0').decode()
    vsz, va, rsz, rp = struct.unpack_from('<IIII', a, s + 8)
    secs.append((name, rp, rsz)); print('section %-8s raw 0x%x size 0x%x' % (name, rp, rsz))
diffs = [i for i in range(min(len(a), len(b))) if a[i] != b[i]]
groups = []
for i in diffs:
    if groups and i - groups[-1][1] <= 16: groups[-1][1] = i
    else: groups.append([i, i])
for s, e in groups:
    sec = next((n for n, rp, rs in secs if rp <= s < rp + rs), 'header')
    ctx = a[max(0, s - 48):e + 48]
    txt = ''.join(chr(c) if 32 <= c < 127 else '.' for c in ctx)
    print('diff 0x%x-0x%x (%d bytes) in %s | %s' % (s, e, e - s + 1, sec, txt))
print('groups=%d total_diff_bytes=%d' % (len(groups), len(diffs)))
