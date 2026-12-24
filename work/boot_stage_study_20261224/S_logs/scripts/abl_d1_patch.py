#!/usr/bin/env python3
# Option D1 study build: patch one instruction in the stock LinuxLoader so that
# BootInfo.BootIntoRecovery is always 1 (PE offset 0x1a54: "ldrb w8, [x21, #0x4]"
# -> "mov w8, #0x1"), then repack the LZMA section, the FFS and the firmware
# volume of the ABL ELF. The ELF hash segment is NOT updated here: sign the
# output with qtestsign and copy the stock OEM metadata after this step.
# Usage: abl_d1_patch.py <stock abl.img> <out.elf>
import sys, struct, lzma, hashlib, uuid

PE_OFF = 0x1a54
OLD = 0x394012a8          # ldrb w8, [x21, #0x4]
NEW = 0x52800028          # mov  w8, #0x1
LZMA_GUID = uuid.UUID('ee4e5898-3914-4259-9d6e-dc7bd79403cf').bytes_le

def sha(b): return hashlib.sha256(b).hexdigest()
def sum8(b): return sum(b) & 0xff

elf = bytearray(open(sys.argv[1], 'rb').read())
# ELF32 program header 2 = PT_LOAD with the outer FV (offset 0x3000, 0x22000 bytes)
e_phoff = struct.unpack_from('<I', elf, 0x1c)[0]
ph = [struct.unpack_from('<8I', elf, e_phoff + 32 * i) for i in range(3)]
p_off, p_filesz = ph[2][1], ph[2][4]
fv = bytearray(elf[p_off:p_off + p_filesz])
assert fv[40:44] == b'_FVH'
fvlen = struct.unpack_from('<Q', fv, 32)[0]; hlen = struct.unpack_from('<H', fv, 48)[0]
attrs = struct.unpack_from('<I', fv, 44)[0]
erase = 0xff if attrs & 0x800 else 0x00
f = (hlen + 7) & ~7
ffs_hdr = fv[f:f + 24]
ffs_size = int.from_bytes(ffs_hdr[20:23], 'little'); ffs_attr = ffs_hdr[19]; ffs_type = ffs_hdr[18]
print('outer FV len %#x hdr %#x attrs %#x erase %#x; FFS at %#x type %#x attr %#x size %d' % (fvlen, hlen, attrs, erase, f, ffs_type, ffs_attr, ffs_size))
sec = fv[f + 24:f + ffs_size]
ssize = int.from_bytes(sec[0:3], 'little'); stype = sec[3]
assert stype == 0x02 and sec[4:20] == LZMA_GUID, 'not an LZMA GUIDed section'
doff, gattr = struct.unpack_from('<HH', sec, 20)
comp = bytes(sec[doff:ssize])
plain = bytearray(lzma.LZMADecompressor(format=lzma.FORMAT_ALONE).decompress(comp))
print('LZMA in %d -> out %d sha256 %s' % (len(comp), len(plain), sha(plain)))
# locate the LinuxLoader FFS (GUID f536d559-459f-48fa-8bbc-43b554ecae8d) and its PE32 section
LL_GUID = uuid.UUID('f536d559-459f-48fa-8bbc-43b554ecae8d').bytes_le
# the GUID also occurs inside the PE (gEfiCallerIdGuid): take the FFS header (type 0x09)
hits = [i for i in range(len(plain)) if plain.startswith(LL_GUID, i) and plain[i + 18] == 0x09]
assert len(hits) == 1, 'LinuxLoader FFS header not unique: %r' % hits
p = hits[0]
sz = int.from_bytes(plain[p + 20:p + 23], 'little')
q = p + 24; pe_start = -1
while q < p + sz:
    l = int.from_bytes(plain[q:q + 3], 'little'); t = plain[q + 3]
    if t == 0x10:
        pe_start = q + 4; pe_len = l - 4; break
    q = (q + l + 3) & ~3
assert pe_start > 0, 'no PE32 section'
print('stock PE sha256 %s (%d bytes)' % (sha(plain[pe_start:pe_start + pe_len]), pe_len))
word = struct.unpack_from('<I', plain, pe_start + PE_OFF)[0]
print('PE at payload+%#x; word at PE+%#x = %#x' % (pe_start, PE_OFF, word))
assert word == OLD, 'unexpected instruction'
struct.pack_into('<I', plain, pe_start + PE_OFF, NEW)
print('patched PE sha256 %s' % sha(plain[pe_start:pe_start + pe_len]))
iattr = plain[p + 19]
print('inner FFS at payload+%#x size %d attr %#x state %#x' % (p, sz, iattr, plain[p + 23]))
if iattr & 0x40:
    data = plain[p + 24:p + sz]
    plain[p + 17] = (0x100 - sum8(data)) & 0xff
    print('inner FFS data checksum updated')
print('patched payload sha256 %s' % sha(plain))
newcomp = lzma.compress(bytes(plain), format=lzma.FORMAT_ALONE,
                        filters=[{'id': lzma.FILTER_LZMA1, 'preset': 9 | lzma.PRESET_EXTREME, 'dict_size': 1 << 22}])
print('LZMA recompressed %d bytes (stock %d)' % (len(newcomp), len(comp)))
assert bytes(lzma.LZMADecompressor(format=lzma.FORMAT_ALONE).decompress(newcomp)) == bytes(plain)
newsec = bytearray(sec[:doff]) + newcomp
struct.pack_into('<I', newsec, 0, (len(newsec) & 0xffffff) | (0x02 << 24))
newffs = bytearray(ffs_hdr) + newsec
nsz = len(newffs)
assert f + nsz <= fvlen, 'new FFS does not fit in the FV (%d > %d)' % (f + nsz, fvlen)
newffs[20:23] = nsz.to_bytes(3, 'little')
state = newffs[23]
newffs[16] = 0; newffs[17] = 0; newffs[23] = 0
newffs[16] = (0x100 - sum8(newffs[:24])) & 0xff
newffs[17] = (0x100 - sum8(newffs[24:])) & 0xff if ffs_attr & 0x40 else 0xaa
newffs[23] = state
nfv = bytearray(fv[:f]) + newffs
nfv += bytes([erase]) * (fvlen - len(nfv))
assert len(nfv) == fvlen
elf[p_off:p_off + p_filesz] = nfv
open(sys.argv[2], 'wb').write(elf)
print('FV free bytes after FFS: %d' % (fvlen - f - nsz))
print('out %s %d bytes sha256 %s' % (sys.argv[2], len(elf), sha(elf)))
