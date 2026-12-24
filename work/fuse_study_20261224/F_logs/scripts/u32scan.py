import sys, struct
# usage: u32scan.py VALUES_CSV file...   find little-endian u32 values (aligned and unaligned)
vals = [int(v, 16) for v in sys.argv[1].split(',')]
for fn in sys.argv[2:]:
    d = open(fn, 'rb').read()
    print('==', fn, len(d))
    for v in vals:
        b = struct.pack('<I', v)
        hits = []
        i = d.find(b)
        while i >= 0 and len(hits) < 20:
            hits.append(i)
            i = d.find(b, i + 1)
        print('0x%08x' % v, 'count', len(hits), ' '.join('%x%s' % (h, '' if h % 4 == 0 else 'u') for h in hits))
