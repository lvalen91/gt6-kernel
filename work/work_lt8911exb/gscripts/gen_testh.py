import re, sys
out = sys.argv[1]
o = open(out, 'w')
o.write('/* SPDX-License-Identifier: GPL-2.0 */\n/*\n * lt8911exb_test_tables.h - generated from vmlinux54.elf (kernel 4.14.190-perf #54)\n'
        ' * Straight-line I2C write lists that test_lcd_1080p (0xffffff80087a7798) and\n'
        ' * test_lcd (0xffffff80087a90a0) inline before DpcdRead(0x10a).\n'
        ' * Each entry: { reg, value }  -- comment = address of the bl i2c_write.\n'
        ' * Generator: gen_testh.py over c08_extract.txt (method.tsv C31).\n */\n'
        '#ifndef LT8911EXB_TEST_TABLES_H\n#define LT8911EXB_TEST_TABLES_H\n\nstruct lt8911exb_reg { u8 reg; u8 val; };\n\n')
for name, fn in (('lt8911exb_test_1080p_seq', sys.argv[2]), ('lt8911exb_test_seq', sys.argv[3])):
    o.write('static const struct lt8911exb_reg %s[] = {\n' % name)
    n = 0
    for l in open(fn):
        m = re.match(r'([0-9a-f]{16}) WR reg=(0x[0-9a-f]{2}) val=(0x[0-9a-f]{2})$', l.strip())
        if m:
            o.write('\t{ %s, %s },\t/* 0x%s */\n' % (m.group(2), m.group(3), m.group(1))); n += 1
        elif ' WR ' in l:
            raise SystemExit('unresolved write: ' + l)
    o.write('};\t/* %d writes */\n\n' % n)
o.write('#endif /* LT8911EXB_TEST_TABLES_H */\n')
o.close()
