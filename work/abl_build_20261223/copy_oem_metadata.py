#!/usr/bin/env python3
"""Copy the 120-byte OEM metadata of a reference MBN v6 image into a qtestsign v6 image.

Usage: copy_oem_metadata.py <reference.mbn> <qtestsign.mbn> <out.mbn>
Both images must be ELF32 MBN v6 with qti_metadata_size 0 and oem_metadata_size 0x78.
The hash table entry 0 covers only the ELF and program headers, so the hashes stay valid.
"""
import struct
import sys


def hash_seg(d):
    phoff, = struct.unpack_from('<I', d, 0x1c)
    phnum, = struct.unpack_from('<H', d, 0x2c)
    for i in range(phnum):
        t, off, va, pa, fsz, msz, fl, al = struct.unpack_from('<8I', d, phoff + 32 * i)
        if (fl >> 24) & 7 == 2:
            return off
    raise SystemExit('no hash segment')


ref = open(sys.argv[1], 'rb').read()
img = bytearray(open(sys.argv[2], 'rb').read())
ro = hash_seg(ref)
io = hash_seg(img)
for name, d, o in (('ref', ref, ro), ('img', img, io)):
    ver, = struct.unpack_from('<I', d, o + 4)
    qm, om = struct.unpack_from('<II', d, o + 0x28)
    if ver != 6 or qm != 0 or om != 0x78:
        raise SystemExit('%s: unexpected header v%d qti_meta %#x oem_meta %#x' % (name, ver, qm, om))
img[io + 0x30:io + 0xa8] = ref[ro + 0x30:ro + 0xa8]
open(sys.argv[3], 'wb').write(img)
print('copied oem metadata', ref[ro + 0x30:ro + 0xa8].hex())
