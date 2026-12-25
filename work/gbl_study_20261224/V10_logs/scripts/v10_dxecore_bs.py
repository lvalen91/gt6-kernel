#!/usr/bin/env python3
"""V10: DxeCore boot-services table and disassembly around LoadedImage GUID xrefs."""
import struct, sys
sys.path.insert(0, __file__.rsplit('/', 1)[0])
import capstone
import v10_fv_producers as m

d = open(sys.argv[1], 'rb').read()
for off, fg, ft, body in m.walk_fv(d, 8):
    ui = pe = None
    for t, so, sb in m.sections(body, off + 24):
        if t == 0x15: ui = sb.decode('utf-16-le').rstrip('\0')
        if t == 0x10: pe = sb
    if ui == 'DxeCore':
        break
pehdr = struct.unpack_from('<I', pe, 0x3c)[0]
base = struct.unpack_from('<Q', pe, pehdr + 24 + 24)[0]
print('DxeCore ImageBase=0x%x' % base)
sig = struct.pack('<Q', 0x56524553544f4f42)
i = pe.find(sig)
print('BOOTSERV signature at file 0x%x' % i)
for name, o in (('InstallProtocolInterface', 0x80), ('HandleProtocol', 0x98), ('LocateProtocol', 0x140), ('InstallMultipleProtocolInterfaces', 0x148), ('LoadImage', 0xc8)):
    print('%s -> 0x%x' % (name, struct.unpack_from('<Q', pe, i + o)[0] - base))
md = capstone.Cs(capstone.CS_ARCH_ARM64, capstone.CS_MODE_ARM)
md.skipdata = True
for a in [int(x, 0) for x in sys.argv[2:]]:
    print('== around 0x%x' % a)
    for x in md.disasm(pe[a - 0x20:a + 0x40], a - 0x20):
        print('  0x%x %s %s' % (x.address, x.mnemonic, x.op_str))
