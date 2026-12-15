#!/usr/bin/env python3
# Emulate the GT6 ABL (LinuxLoader sha256 76f01bac...) checks for a header v2
# recovery image (BootIntoRecovery, multislot). Code addresses refer to
# work/work_abl/x/LinuxLoader_pe0.efi (file offset == RVA).
# Usage: python3 -I abl_contract_check.py <label> <image>
# Output: TSV lines: label, check id, result (PASS/FAIL/INFO), value, ABL code address
import sys, struct, hashlib

KERNEL_BASE = 0x40000000   # CALC from runtime proc_iomem "40080000-41bfffff : Kernel code"
KERNEL_SIZE = 0x5700000    # CALC from runtime initrd-start 0x449a7000 + 0xd59000
PLATFORM_TYPE = 0x22       # CALC from runtime androidboot.dtbo_idx=2 (dtbo entry 2 board-id <0x22 0>)
SUBTYPE = 0
CHIP_ID = 0x1d3

label, path = sys.argv[1], sys.argv[2]
img = open(path, 'rb').read()
def out(cid, res, val, addr):
    print('\t'.join([label, cid, res, str(val), addr]))
def align(x, a):
    return (x + a - 1) & ~(a - 1)

# ---- FDT parser -----------------------------------------------------------
class Node:
    def __init__(s, name):
        s.name = name; s.props = {}; s.children = []
def parse_fdt(b):
    magic, total, off_struct, off_strings = struct.unpack_from('>IIII', b, 0)
    assert magic == 0xd00dfeed
    p = off_struct; stack = []; root = None
    while True:
        tok = struct.unpack_from('>I', b, p)[0]; p += 4
        if tok == 1:
            e = b.index(b'\0', p); n = Node(b[p:e].decode()); p = (e + 4) & ~3
            if stack: stack[-1].children.append(n)
            else: root = n
            stack.append(n)
        elif tok == 2:
            stack.pop()
        elif tok == 3:
            ln, no = struct.unpack_from('>II', b, p); p += 8
            nm = b[off_strings+no:b.index(b'\0', off_strings+no)].decode()
            stack[-1].props[nm] = b[p:p+ln]; p = (p + ln + 3) & ~3
        elif tok == 4: continue
        elif tok == 9: break
    return root
def find(root, path):
    if path == '/': return root
    n = root
    for comp in path.strip('/').split('/'):
        m = None
        for c in n.children:
            if c.name == comp or (('@' not in comp) and c.name.split('@')[0] == comp):
                m = c; break
        if m is None: return None
        n = m
    return n
def cells(v): return struct.unpack('>%dI' % (len(v)//4), v) if v else ()

# ---- header ---------------------------------------------------------------
if img[:8] != b'ANDROID!':
    out('H1_magic', 'FAIL', img[:8], '0x13b48'); sys.exit()
out('H1_magic', 'PASS', 'ANDROID!', '0x13b48')
(ksz, kaddr, rsz, raddr, ssz, saddr, tags, page, hver, osver) = struct.unpack_from('<10I', img, 8)
cmdline = img[0x40:0x40+512].split(b'\0')[0]
rdo_size, rdo_off, hdr_size = struct.unpack_from('<IQI', img, 0x660)
dtb_size, dtb_addr = struct.unpack_from('<IQ', img, 0x670)
out('H2_header_version', 'PASS' if hver < 3 else 'FAIL', hver, '0x13b48 (v<3 path) / 0x12030')
out('H3_header_size_v2', 'PASS' if (hver != 2 or hdr_size == 0x67c) else 'FAIL', hdr_size, '0x13b48 (recovery: v2 needs 0x67c, v1 needs 0x670)')
out('H4_page_size', 'PASS' if (page and page <= 0x1000) else 'FAIL', page, '0x13b48 "Invalid image pagesize"')
out('H5_kernel_size_nonzero', 'PASS' if ksz else 'FAIL', ksz, '0x13b48 "Invalid image Sizes"')
out('H6_rec_dtbo_size_max_24MiB', 'PASS' if align(rdo_size, page) <= 0x1800000 else 'FAIL', rdo_size, '0x13b48 "Recovery Dtbo Size too big"')
kp = align(ksz, page)//page; rp = align(rsz, page)//page; sp = align(ssz, page)//page; dp = align(rdo_size, page)//page
dtb_off = (1 + kp + rp + sp + dp) * page
img_size_hdr = dtb_off + dtb_size
out('H7_image_size_from_header', 'INFO', img_size_hdr, '0x12030 (DtbOffset=(1+k+r+s+rdo pages)*page)')
out('H8_image_fits_file', 'PASS' if img_size_hdr <= len(img) else 'FAIL', '%d<=%d' % (img_size_hdr, len(img)), 'CALC')
out('H9_cmdline_len', 'INFO', len(cmdline), 'header field 512 bytes; ABL copies header+0x40 (0x12030)')
out('H10_os_version_field', 'INFO', hex(osver), '0x4f2c reads header+0x2c (os_version/patch level) for KeyMaster')

# ---- kernel ---------------------------------------------------------------
k = img[page:page+ksz]
is_gz = k[:2] == b'\x1f\x8b'
arm64 = k[0x38:0x3c] == b'ARMd'
out('K1_kernel_format', 'PASS' if (arm64 and not is_gz) else ('INFO' if is_gz else 'FAIL'),
    'raw arm64 Image' if arm64 else ('gzip' if is_gz else 'not arm64 (32-bit path)'), '0x12030 (0x644d5241 at +0x38; gzip via 0x149c8)')
text_off, image_size = struct.unpack_from('<QQ', k, 8) if arm64 else (0, 0)
out('K2_image_text_offset', 'INFO', hex(text_off), 'ABL ignores; loads at KernelBaseAddr+0x80000 (0x12030)')
kload = KERNEL_BASE + 0x80000
kend = KERNEL_BASE + KERNEL_SIZE
rd_addr = kend - (align(rsz, page) + page)
dt_addr = rd_addr - (page + 0x200000)
out('K3_ramdisk_load_addr', 'INFO', hex(rd_addr), 'CALC 0x12030 formula')
out('K4_dt_load_addr', 'INFO', hex(dt_addr), 'CALC 0x12030 formula')
out('K5_space_for_kernel_image_size', 'PASS' if (dt_addr - kload) >= image_size else 'FAIL',
    'avail=%#x image_size=%#x' % (dt_addr - kload, image_size), '0x12030 "DTB header can get corrupted due to runtime kernel size"')
out('K6_2MiB_aligned_load', 'INFO', 'load %#x, 2MiB aligned=%s' % (kload, kload % 0x200000 == 0), 'kernel-side requirement not checked by ABL')

# ---- recovery dtbo --------------------------------------------------------
dtbo_valid = False; overlays = []
if rdo_size:
    if rdo_off + align(rdo_size, page) > img_size_hdr:
        out('D1_rec_dtbo_in_image', 'FAIL', 'off+size>image', '0x23da8')
    else:
        b = img[rdo_off:rdo_off+rdo_size]
        magic, total, hs, es, cnt, eoff = struct.unpack_from('>6I', b, 0)
        ok = (magic == 0xd7b7ab1e and 0 < total <= 0x1800000 and hs == 32 and es == 32 and eoff <= 0x1800000
              and cnt*es <= align(rdo_size, page) and eoff + cnt*es <= align(rdo_size, page))
        dtbo_valid = ok
        out('D1_rec_dtbo_table', 'PASS' if ok else 'FAIL', 'magic=%#x total=%d hdr=%d esz=%d cnt=%d' % (magic, total, hs, es, cnt), '0x23da8')
        for i in range(cnt):
            dsz, doff = struct.unpack_from('>II', b, eoff + i*es)
            overlays.append((i, parse_fdt(b[doff:doff+dsz])))
else:
    out('D1_rec_dtbo_table', 'INFO', 'recovery_dtbo_size=0 -> buffer=header, "Dtbo hdr magic mismatch" -> legacy DTB path', '0x23da8 / 0x14a40')

# ---- dtb section ----------------------------------------------------------
dtbs = []
off = dtb_off; end = dtb_off + dtb_size
while off + 40 < end and img[off:off+4] == b'\xd0\x0d\xfe\xed':
    ts = struct.unpack_from('>I', img, off+4)[0]
    dtbs.append((len(dtbs), parse_fdt(img[off:off+ts]), ts)); off += ts
out('T1_dtb_count', 'PASS' if dtbs else 'FAIL', len(dtbs), '0x16020 / 0x14a40')
def soc_match(r):
    v = cells(r.props.get('qcom,msm-id', b''))
    return any((v[i] & 0xffff) == CHIP_ID for i in range(0, len(v) - 1, 2))
def board_match(r):
    v = cells(r.props.get('qcom,board-id', b''))
    if len(v) < 2: return False, False
    plat = (v[0] & 0xff) == PLATFORM_TYPE
    st = v[1] if v[1] != 0 else (v[0] >> 24)
    return plat, (st & 0xff) == SUBTYPE
soc = [(i, r, ts) for i, r, ts in dtbs if soc_match(r)]
out('T2_soc_dtb_match', 'PASS' if soc else 'FAIL', ','.join('idx%d' % i for i, r, t in soc) or '-', '0x16020 (bit 53, msm-id low 16 bits == 0x1d3)')
base = soc[0][1] if soc else None
if base is not None:
    pm, sm = board_match(base)
    out('T3_soc_dtb_exact', 'INFO', 'platform_match=%s subtype_match=%s -> exact needs platform type 0x22 + subtype + foundry + pmic' % (pm, sm), '0x16020 mask 0x35555555550000')
    out('T4_base_has___symbols__', 'PASS' if find(base, '/__symbols__') else 'FAIL', bool(find(base, '/__symbols__')), '0x282b8 "Bad main_symbols in ufdt_overlay_do_fixups"')
    out('T5_base_chosen', 'PASS' if find(base, '/chosen') else 'FAIL', bool(find(base, '/chosen')), '0x18608 "Could not find chosen node"')
    out('T6_base_memory', 'PASS' if find(base, '/memory') else 'FAIL', bool(find(base, '/memory')), '0x18608 "Could not find memory node"')
    ac = cells(base.props.get('#address-cells', b'')); sc = cells(base.props.get('#size-cells', b''))
    okc = ac and sc and ac[0] == sc[0] and ac[0] in (1, 2)
    out('T7_root_cells', 'PASS' if okc else 'FAIL', '%s/%s' % (ac, sc), '0x18608 "Mismatch memory address cell and size cell size"')
    out('T8_base_bootargs', 'INFO', (base.props.get('bootargs') or b'').rstrip(b'\0').decode() or '-' if find(base, '/chosen') is None else ((find(base, '/chosen').props.get('bootargs') or b'-').rstrip(b'\0').decode()), '0x3ac18 (ABL appends cmdline after existing bootargs, joined by a space)')
    out('T9_splash_region', 'INFO', bool(find(base, '/reserved-memory/splash_region')), '0x18608 (missing = log only)')
    if dtbo_valid:
        bm = [(i, o) for i, o in overlays if board_match(o)[0] and board_match(o)[1]]
        out('O1_board_dtbo_match', 'PASS' if bm else 'FAIL', ','.join('idx%d' % i for i, o in bm) or '-', '0x17390 (bit 52 platform type, subtype)')
        if bm:
            i, ov = bm[-1]
            fx = find(ov, '/__fixups__')
            out('O2_overlay_has___fixups__', 'PASS' if fx else 'FAIL', bool(fx), '0x282b8 "Bad overlay_fixups in ufdt_overlay_do_fixups"')
            sym = find(base, '/__symbols__')
            if fx and sym:
                missing = [p for p in fx.props if p not in sym.props]
                out('O3_fixup_labels_in_base', 'PASS' if not missing else 'FAIL', '%d labels, %d missing %s' % (len(fx.props), len(missing), ','.join(missing[:8])), '0x282b8 "Failed one fixup in ufdt_do_one_fixup" (INFERENCE: libufdt lookup)')
            bad_t = []
            for fr in ov.children:
                if '__overlay__' not in [c.name for c in fr.children]: continue
                tp = fr.props.get('target-path')
                if tp is not None and find(base, tp.rstrip(b'\0').decode()) is None: bad_t.append(tp)
            out('O4_target_path_exists', 'PASS' if not bad_t else 'FAIL', bad_t or 'all', 'string 0x4e97f "failed to find target-path"')
print('# sha256 %s' % hashlib.sha256(img).hexdigest(), file=sys.stderr)
