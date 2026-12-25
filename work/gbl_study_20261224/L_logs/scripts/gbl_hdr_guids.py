#!/usr/bin/env python3
# Extract EFI_GUID(NAME, d1, d2, d3, b0..b7) definitions from GBL libefi_types headers.
# Usage: gbl_hdr_guids.py <include_root>  -> TSV: kind cname guid source
import os, re, sys
pat = re.compile(r'EFI_GUID\(\s*(\w+)\s*,\s*' + r'\s*,\s*'.join([r'(0x[0-9a-fA-F]+)'] * 11) + r'\s*\)', re.S)
root = sys.argv[1]
for dp, _, fs in sorted(os.walk(root)):
    for f in sorted(fs):
        if not f.endswith('.h'):
            continue
        p = os.path.join(dp, f)
        t = open(p, encoding='utf-8', errors='replace').read()
        for m in pat.finditer(t):
            if m.group(1) in ('FOO', 'name'):
                continue
            v = [int(x, 16) for x in m.groups()[1:]]
            g = '%08x-%04x-%04x-%02x%02x-%s' % (v[0], v[1], v[2], v[3], v[4], ''.join('%02x' % b for b in v[5:]))
            line = t[:m.start()].count('\n') + 1
            print('Protocols\t%s\t%s\t%s:%d' % (m.group(1), g, os.path.relpath(p, root), line))
