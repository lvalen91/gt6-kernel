#!/usr/bin/env python3
# Count the little-endian EFI_GUID byte form of each GUID in each binary.
# Usage: guid_scan.py <guid_tsv> <bin>... ; guid_tsv columns: kind, cname, guid, inf
import sys, uuid
rows = [l.rstrip('\n').split('\t') for l in open(sys.argv[1]) if l.strip() and not l.startswith('#')]
bins = [(p, open(p, 'rb').read()) for p in sys.argv[2:]]
print('\t'.join(['kind', 'cname', 'guid'] + [p.split('/')[-1] for p, _ in bins]))
for r in rows:
    if r[2] == 'UNRESOLVED':
        print('\t'.join(r[:3] + ['-'] * len(bins))); continue
    le = uuid.UUID(r[2]).bytes_le
    print('\t'.join(r[:3] + [str(b.count(le)) for _, b in bins]))
