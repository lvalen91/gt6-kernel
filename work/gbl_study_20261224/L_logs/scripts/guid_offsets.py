#!/usr/bin/env python3
# Print the file offsets of the little-endian EFI_GUID bytes of each GUID in each binary.
# Usage: guid_offsets.py <guid_tsv> <bin>...   (guid_tsv columns: kind cname guid source)
import sys, uuid
rows = [l.rstrip('\n').split('\t') for l in open(sys.argv[1]) if l.strip() and not l.startswith('#')]
bins = [(p, open(p, 'rb').read()) for p in sys.argv[2:]]
print('cname\tguid\t' + '\t'.join(p.split('/')[-1] for p, _ in bins))
for r in rows:
    le = uuid.UUID(r[2]).bytes_le
    cols = []
    for _, b in bins:
        offs, i = [], b.find(le)
        while i >= 0 and len(offs) < 6:
            offs.append('0x%x' % i)
            i = b.find(le, i + 1)
        cols.append(','.join(offs) or '-')
    print('%s\t%s\t%s' % (r[1], r[2], '\t'.join(cols)))
