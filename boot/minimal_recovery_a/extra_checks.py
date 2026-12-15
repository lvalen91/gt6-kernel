#!/usr/bin/env python3
# Extra ABL contract checks for the GT6-CAR minimal recovery_a image.
# These items are not in work/work_abl/abl_contract_check.py.
# Usage: python3 -I extra_checks.py <label> <image>
# Output: TSV lines: label, check id, result (PASS/FAIL/INFO), value, basis
import struct
import sys

label, path = sys.argv[1], sys.argv[2]
img = open(path, 'rb').read()


def out(cid, res, val, basis):
    print('\t'.join([label, cid, res, str(val), basis]))


def align(x, a):
    return (x + a - 1) & ~(a - 1)


(ksz, _ka, rsz, _ra, ssz, _sa, _tg, page, hver, _osv) = struct.unpack_from('<10I', img, 8)
cmd = img[0x40:0x40 + 512]
cmdline = cmd.split(b'\0')[0]
rdo_size, rdo_off, hdr_size = struct.unpack_from('<IQI', img, 0x660)
dtb_size = struct.unpack_from('<I', img, 0x670)[0]

out('E1_cmdline_le_511', 'PASS' if len(cmdline) <= 511 else 'FAIL', len(cmdline),
    'R14; ABL puts NUL at header+0x23f (ll_decomp.c:15537)')
out('E2_no_root_in_cmdline', 'PASS' if b'root=' not in cmdline else 'FAIL',
    b'root=' in cmdline, 'cmdline.tsv: root= stops the slot suffix item (ll_decomp.c:15757-15759)')
cons = [w for w in cmdline.split() if w.startswith(b'console=')]
out('E3_last_console_tty0', 'PASS' if cons and cons[-1] == b'console=tty0' else 'FAIL',
    b' '.join(cons).decode(), 'owner instruction 2026-12-14: tty0 is the last console')
out('E4_recovery_dtbo_absent', 'PASS' if rdo_size == 0 and rdo_off == 0 else 'FAIL',
    'size=%d off=%d' % (rdo_size, rdo_off), 'R10 no-overlay route')
# header buffer is used as DTBO when size is 0: magic must not be 0xd7b7ab1e
out('E5_header_not_dtbo_magic', 'PASS' if struct.unpack_from('>I', img, 0)[0] != 0xd7b7ab1e else 'FAIL',
    img[:8], 'fn 0x23da8 "Dtbo hdr magic mismatch" -> legacy path')

kp = align(ksz, page) // page
rp = align(rsz, page) // page
sp = align(ssz, page) // page
dtb_off = (1 + kp + rp + sp + 0) * page
d = img[dtb_off:dtb_off + dtb_size]
magic, total = struct.unpack_from('>II', d, 0)
out('E6_dtb_size_le_0x201000', 'PASS' if total <= 0x201000 else 'FAIL', hex(total), 'R13 (ll_decomp.c:16127-16160)')
out('E7_dtb_section_is_one_dtb', 'PASS' if total == dtb_size else 'FAIL',
    'totalsize=%d dtb_size=%d' % (total, dtb_size), 'R10 single DTB')
after = img[dtb_off + total:dtb_off + total + 4]
out('E8_no_fdt_after_dtb', 'PASS' if after != b'\xd0\x0d\xfe\xed' else 'FAIL', after.hex() or 'end-of-file',
    'fn 0x12030 "Not the single appended DTB" (ll_decomp.c:15820-15830)')
out('E9_dtb_not_page_end', 'PASS' if (dtb_off + total) % page != 0 else 'INFO',
    (dtb_off + total) % page, 'bytes after the DTB are mkbootimg zero padding, not old partition data')
total_img = dtb_off + dtb_size
out('E10_image_lt_recovery_a', 'PASS' if align(total_img, page) < 100663296 else 'FAIL', total_img,
    'R17 recovery_a 100663296 bytes')
k = img[page:page + ksz]
text_off, image_size, flags = struct.unpack_from('<QQQ', k, 8)
out('E11_kernel_header', 'INFO', 'text_offset=%#x image_size=%#x flags=%#x' % (text_off, image_size, flags),
    'Q1: ABL ignores text_offset; load 0x40080000')
out('E12_header_size', 'PASS' if hver == 2 and hdr_size == 1660 else 'FAIL', hdr_size, 'R2')
