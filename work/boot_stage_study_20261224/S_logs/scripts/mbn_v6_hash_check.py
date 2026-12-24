#!/usr/bin/env python3
# Check the MBN v6 hash table of an ELF32 image: entry 0 = SHA-384 of ELF+program
# headers, entry 1 = hash segment (zero), entry 2.. = SHA-384 of each later segment.
# Also print the OEM metadata sw_id and extract LinuxLoader PE sha via the FV chain.
# Usage: mbn_v6_hash_check.py <image>
import sys, struct, hashlib
d = open(sys.argv[1], 'rb').read()
phoff = struct.unpack_from('<I', d, 0x1c)[0]; phnum = struct.unpack_from('<H', d, 0x2c)[0]
ph = [struct.unpack_from('<8I', d, phoff + 32 * i) for i in range(phnum)]
hs = [p for p in ph if (p[6] >> 24) & 7 == 2][0]
h = d[hs[1]:hs[1] + hs[4]]
hdr = struct.unpack_from('<12I', h, 0)
print('MBN version', hdr[1], 'hash_size', hdr[5], 'metadata_size', hdr[11])
meta = h[48:48 + hdr[11]]
print('oem metadata sw_id %#x' % struct.unpack_from('<I', meta, 8)[0])
tab = h[48 + hdr[11]:48 + hdr[11] + hdr[5]]
ok = True
for i, p in enumerate(ph):
    want = tab[48 * i:48 * i + 48]
    if i == 0:
        got = hashlib.sha384(d[:phoff + 32 * phnum]).digest()
    elif p is hs:
        got = bytes(48)
    else:
        got = hashlib.sha384(d[p[1]:p[1] + p[4]]).digest() if p[4] else bytes(48)
    print('entry', i, 'match' if got == want else 'MISMATCH')
    ok &= got == want
print('RESULT', 'PASS' if ok else 'FAIL')
