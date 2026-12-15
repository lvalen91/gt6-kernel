#!/usr/bin/env python3
# Emit C table text for pr2000 and xs9922b reconstructions; substitute into template files.
import sys, struct
W = sys.argv[1]
sys.path.insert(0, W + '/py')
import vm

def pr2000_tables():
    out = []
    names = ['REG_INIT_ARRAY', 'AHD_720P_25HZ_STOP_START', 'AHD_720P_25HZ', 'AHD_720P_30HZ', 'AHD_720P_60HZ_STOP_START', 'AHD_720P_60HZ',
             'AHD_1080P_25HZ_STOP_START', 'AHD_1080P_25HZ', 'NTSC_480I_25HZ_STOP_START', 'NTSC_480I_25HZ', 'PAL_576I_25HZ_STOP_START',
             'PAL_576I_25HZ', 'PAL60_480I_60HZ', 'AHD_1080P_30HZ']
    for n in names:
        a = vm.addr(n)
        nxt = min(x for x, s in vm.syms if x > a)
        size = nxt - a
        if n == 'AHD_1080P_30HZ':
            # last table: size up to terminator
            i = 0
            while vm.read(a + 2 * i, 2) != b'\xff\xff':
                i += 1
            size = 2 * (i + 1)
        raw = vm.read(a, size)
        pairs = [(raw[i], raw[i + 1]) for i in range(0, size, 2)]
        out.append('/* %s: vmlinux 0x%x, .rodata (kallsyms type R), %d bytes, %d pairs%s */' % (
            n, a, size, len(pairs), '' if pairs[-1] == (0xff, 0xff) else '; NO {0xff,0xff} terminator inside symbol; not referenced by code'))
        out.append('const struct pr2000_reg %s[] = {' % n)
        line = []
        for r, v in pairs:
            line.append('{0x%02x, 0x%02x},' % (r, v))
            if len(line) == 8:
                out.append('\t' + ' '.join(line)); line = []
        if line:
            out.append('\t' + ' '.join(line))
        out.append('};')
        out.append('')
    return '\n'.join(out)

def xs_tables():
    a = vm.addr('INIT0_REG_ARRAY')
    out = ['/* INIT0_REG_ARRAY: vmlinux 0x%x, .data (kallsyms type d), 0x7e0 bytes, 504 entries {u16 reg; u8 val; u8 delay} */' % a,
           'static struct xs9922b_reg INIT0_REG_ARRAY[] = {']
    i = 0; line = []
    while True:
        r, v, d = struct.unpack('<HBB', vm.read(a + 4 * i, 4))
        line.append('{0x%04x, 0x%02x, 0x%02x},' % (r, v, d))
        if len(line) == 6:
            out.append('\t' + ' '.join(line)); line = []
        if r == 0xffff and v == 0xff:
            break
        i += 1
    if line:
        out.append('\t' + ' '.join(line))
    out.append('};')
    return '\n'.join(out)

for tpl, key, fn in [(sys.argv[2], '/*@@PR2000_TABLES@@*/', pr2000_tables), (sys.argv[3], '/*@@XS9922B_TABLES@@*/', xs_tables)]:
    s = open(tpl).read()
    assert key in s, tpl
    s = s.replace(key, fn())
    open(tpl, 'w').write(s)
    print('ok', tpl)
