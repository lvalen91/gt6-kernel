#!/usr/bin/env python3
# Walk an EDK2 firmware volume (FFS2/FFS3), decode LZMA GUID-defined sections and
# nested FV images, and report for each FFS file (UI name) the count of each GUID
# (little-endian EFI_GUID byte form) in its decoded content.
# Usage: fv_guid_map.py <guid_tsv> <fv_or_section_blob> [file_list_out.tsv]
# guid_tsv columns: kind cname guid source
# Output: TSV cname guid total files(name:offset:count;...)
import hashlib, lzma, struct, sys, uuid

LZMA_GUID = uuid.UUID('ee4e5898-3914-4259-9d6e-dc7bd79403cf').bytes_le
FFS_TYPES = {1: 'RAW', 2: 'FREEFORM', 3: 'SEC', 4: 'PEI_CORE', 5: 'DXE_CORE', 6: 'PEIM',
             7: 'DRIVER', 8: 'COMBINED', 9: 'APPLICATION', 0xa: 'MM', 0xb: 'FV_IMAGE', 0xf0: 'PAD'}
files = []  # (name, type, fv_off, file_off, guid, blob)


def sections(buf, base, ctx):
    o = 0
    while o + 4 <= len(buf):
        size = buf[o] | buf[o + 1] << 8 | buf[o + 2] << 16
        typ = buf[o + 3]
        hdr = 4
        if size == 0xffffff:
            size = struct.unpack_from('<I', buf, o + 4)[0]
            hdr = 8
        if size < hdr or o + size > len(buf):
            break
        body = buf[o + hdr:o + size]
        if typ == 0x15:  # USER_INTERFACE
            ctx['ui'] = body.decode('utf-16-le', 'replace').rstrip('\x00')
        elif typ == 0x02:  # GUID_DEFINED
            sg = body[:16]
            doff = struct.unpack_from('<H', body, 16)[0] - hdr
            data = body[doff:]
            if sg == LZMA_GUID:
                try:
                    dec = lzma.LZMADecompressor(lzma.FORMAT_ALONE).decompress(data)
                    sections(dec, -1, ctx)
                except Exception as e:
                    ctx['err'] = 'lzma:%s' % e
            else:
                sections(data, -1, ctx)
        elif typ == 0x01:  # COMPRESSION (assume not compressed = type 0)
            sections(body[5:], -1, ctx)
        elif typ == 0x17:  # FIRMWARE_VOLUME_IMAGE
            fv(body, ctx.get('fvoff', 0))
        else:
            ctx['blob'].append(body)
        o += size
        o = (o + 3) & ~3


def fv(buf, fvoff):
    if buf[0x28:0x2c] != b'_FVH':
        return
    flen = struct.unpack_from('<Q', buf, 0x20)[0]
    hlen = struct.unpack_from('<H', buf, 0x30)[0]
    ext = struct.unpack_from('<H', buf, 0x34)[0]
    o = hlen
    if ext:
        o = ext + struct.unpack_from('<I', buf, ext + 16)[0]
    o = (o + 7) & ~7
    while o + 24 <= min(len(buf), flen):
        g = buf[o:o + 16]
        if g == b'\xff' * 16:
            break
        typ = buf[o + 18]
        attr = buf[o + 19]
        size = buf[o + 20] | buf[o + 21] << 8 | buf[o + 22] << 16
        hdr = 24
        if attr & 0x01 and size == 0:  # FFS_ATTRIB_LARGE_FILE
            size = struct.unpack_from('<Q', buf, o + 24)[0]
            hdr = 32
        if size < hdr:
            break
        body = buf[o + hdr:o + size]
        ctx = {'ui': '', 'blob': [], 'fvoff': fvoff + o}
        if typ not in (0xf0,):
            sections(body, o, ctx)
            files.append((ctx['ui'] or str(uuid.UUID(bytes_le=g)), FFS_TYPES.get(typ, hex(typ)),
                          fvoff, o, str(uuid.UUID(bytes_le=g)), b''.join(ctx['blob']), ctx.get('err', '')))
        o += size
        o = (o + 7) & ~7


rows = [l.rstrip('\n').split('\t') for l in open(sys.argv[1]) if l.strip() and not l.startswith('#')]
raw = open(sys.argv[2], 'rb').read()
i = raw.find(b'_FVH')
fv(raw[i - 0x28:], i - 0x28)
if len(sys.argv) > 3:
    with open(sys.argv[3], 'w') as f:
        f.write('ui_name\tffs_type\tfv_offset\tffs_offset_in_fv\tffs_guid\tdecoded_size\tdecoded_sha256\terr\n')
        for n, t, fo, o, g, b, e in files:
            f.write('%s\t%s\t0x%x\t0x%x\t%s\t%d\t%s\t%s\n' % (n, t, fo, o, g, len(b), hashlib.sha256(b).hexdigest(), e))
print('cname\tguid\tsource\ttotal_in_decoded_files\tfiles (ui_name@ffs_offset_in_fv:count)')
for r in rows:
    le = uuid.UUID(r[2]).bytes_le
    hits = [(n, o, b.count(le)) for n, t, fo, o, g, b, e in files if b.count(le)]
    print('%s\t%s\t%s\t%d\t%s' % (r[1], r[2], r[3], sum(h[2] for h in hits),
                                   ';'.join('%s@0x%x:%d' % h for h in hits) or '-'))
