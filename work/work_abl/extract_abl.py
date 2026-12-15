#!/usr/bin/env python3
# Extract LinuxLoader PE32 from the ABL ELF (abl_a.img).
# Usage: python3 -I extract_abl.py <abl.img> <outdir>
# Output: log lines (TSV) on stdout; files in outdir.
import sys, struct, lzma, hashlib, uuid, os

LZMA_GUID = uuid.UUID('ee4e5898-3914-4259-9d6e-dc7bd79403cf')

def sha(b):
    return hashlib.sha256(b).hexdigest()

def log(*a):
    print('\t'.join(str(x) for x in a))

def parse_sections(buf, base_desc, out, depth=0):
    off = 0
    while off + 4 <= len(buf):
        size = int.from_bytes(buf[off:off+3], 'little')
        typ = buf[off+3]
        hdr = 4
        if size == 0xffffff:
            size = struct.unpack_from('<I', buf, off+4)[0]
            hdr = 8
        if size < hdr:
            break
        body = buf[off+hdr:off+size]
        log('section', base_desc, depth, hex(off), hex(typ), size)
        if typ == 0x02:  # GUID defined
            g = uuid.UUID(bytes_le=bytes(body[0:16]))
            doff, attr = struct.unpack_from('<HH', body, 16)
            data = body[doff-hdr:]
            log('guided', base_desc, str(g), hex(doff), hex(attr), len(data))
            if g == LZMA_GUID:
                dec = lzma.LZMADecompressor(format=lzma.FORMAT_ALONE).decompress(bytes(data))
                log('lzma_out', base_desc, len(dec), sha(dec))
                out['lzma'] = dec
                parse_fv_or_sections(dec, base_desc + '/lzma', out, depth+1)
        elif typ == 0x17:  # FV image
            parse_fv(body, base_desc + '/fv', out, depth+1)
        elif typ == 0x10:  # PE32
            out.setdefault('pe', []).append((base_desc, bytes(body)))
            log('pe32', base_desc, len(body), sha(body))
        elif typ == 0x15:  # UI
            name = body.decode('utf-16le', 'replace').rstrip('\x00')
            out.setdefault('ui', []).append((base_desc, name))
            log('ui', base_desc, name)
        off += size
        off = (off + 3) & ~3

def parse_fv_or_sections(buf, desc, out, depth):
    if buf[40:44] == b'_FVH':
        parse_fv(buf, desc, out, depth)
    else:
        parse_sections(buf, desc, out, depth)

def parse_fv(fv, desc, out, depth=0):
    assert fv[40:44] == b'_FVH', 'no _FVH'
    fvlen = struct.unpack_from('<Q', fv, 32)[0]
    hlen = struct.unpack_from('<H', fv, 48)[0]
    log('fv', desc, hex(fvlen), hex(hlen))
    off = hlen
    ext = struct.unpack_from('<H', fv, 52)[0]
    while off + 24 <= min(len(fv), fvlen):
        name = uuid.UUID(bytes_le=bytes(fv[off:off+16]))
        if fv[off:off+24] == b'\xff' * 24:
            break
        ftype = fv[off+18]
        attr = fv[off+19]
        size = int.from_bytes(fv[off+20:off+23], 'little')
        hdr = 24
        if attr & 0x01 and size == 0:
            size = struct.unpack_from('<Q', fv, off+24)[0]
            hdr = 32
        if size < hdr:
            break
        log('file', desc, hex(off), str(name), hex(ftype), size)
        if ftype not in (0xf0,):  # skip pad
            parse_sections(fv[off+hdr:off+size], desc + '/' + str(name), out, depth+1)
        off += size
        off = (off + 7) & ~7

def main():
    src, outdir = sys.argv[1], sys.argv[2]
    data = open(src, 'rb').read()
    log('input', src, len(data), sha(data))
    phoff = struct.unpack_from('<I', data, 28)[0]
    phnum = struct.unpack_from('<H', data, 44)[0]
    for i in range(phnum):
        p_type, p_off, p_vaddr, p_paddr, p_filesz = struct.unpack_from('<IIIII', data, phoff + 32*i)
        log('phdr', i, hex(p_type), hex(p_off), hex(p_vaddr), hex(p_filesz))
        if p_type == 1:
            seg = data[p_off:p_off+p_filesz]
            idx = seg.find(b'_FVH')
            fvstart = idx - 40
            log('fv_in_segment', hex(p_off), hex(fvstart), hex(p_off+fvstart))
            out = {}
            parse_fv(seg[fvstart:], 'abl', out)
            os.makedirs(outdir, exist_ok=True)
            if 'lzma' in out:
                open(os.path.join(outdir, 'abl_lzma_fv.bin'), 'wb').write(out['lzma'])
            for j, (d, pe) in enumerate(out.get('pe', [])):
                fn = os.path.join(outdir, 'LinuxLoader_pe%d.efi' % j)
                open(fn, 'wb').write(pe)
                log('wrote', fn, len(pe), sha(pe))
            for d, n in out.get('ui', []):
                log('ui_name', d, n)

main()
