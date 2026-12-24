#!/usr/bin/env python3
# Decompress the gzip GUIDed section (GUID 1d301fe9-be79-4353-91c2-d23bc959ae0c)
# of the FFS file 9e21fd93-9c72-4c15-8c4b-e77f1db2d792 in the XBL firmware volume.
# Usage: xbl_gzip_extract.py <xbl.img> <ffs_offset_hex> <out>
import sys, zlib, hashlib
d = open(sys.argv[1], 'rb').read()
p = int(sys.argv[2], 16)
s = p + 24
off = int.from_bytes(d[s+20:s+22], 'little')
out = zlib.decompressobj(16 + zlib.MAX_WBITS).decompress(d[s+off:s+off+0x1000000])
open(sys.argv[3], 'wb').write(out)
print('ffs %#x data %#x -> %d bytes sha256 %s' % (p, s + off, len(out), hashlib.sha256(out).hexdigest()))
