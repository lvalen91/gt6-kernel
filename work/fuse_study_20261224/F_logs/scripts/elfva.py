import sys, struct
# usage: elfva.py ELF VA_HEX LEN_HEX OUT   copy LEN bytes at virtual address VA (ELF64 LE program headers) to OUT
fn, va, ln, out = sys.argv[1], int(sys.argv[2], 16), int(sys.argv[3], 16), sys.argv[4]
d = open(fn, 'rb').read()
assert d[:4] == b'\x7fELF' and d[4] == 2
phoff = struct.unpack_from('<Q', d, 0x20)[0]
phentsize, phnum = struct.unpack_from('<HH', d, 0x36)
for i in range(phnum):
    p_type, p_flags, p_offset, p_vaddr, p_paddr, p_filesz = struct.unpack_from('<IIQQQQ', d, phoff + i * phentsize)
    if p_type == 1 and p_vaddr <= va < p_vaddr + p_filesz:
        off = p_offset + va - p_vaddr
        open(out, 'wb').write(d[off:off + ln])
        print('seg %d vaddr %x offset %x -> file offset %x flags %x' % (i, p_vaddr, p_offset, off, p_flags))
        break
else:
    print('VA not in a PT_LOAD segment')
