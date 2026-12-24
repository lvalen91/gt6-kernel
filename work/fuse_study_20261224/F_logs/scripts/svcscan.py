import sys, struct
# usage: svcscan.py OWNER_SVC_HEX file   list aligned u32 values (v & 0xffffff00) == OWNER_SVC<<8,
# with the next u32 (param id), the u32 after (flags) and the u64 at +8 (handler) as in a 0x18 table entry
base = int(sys.argv[1], 16) << 8
d = open(sys.argv[2], 'rb').read()
for o in range(0, len(d) - 0x18, 4):
    v, p, f, pad = struct.unpack_from('<IIII', d, o)
    if (v & 0xffffff00) == base:
        h = struct.unpack_from('<Q', d, o + 0x10)[0]
        print('off %x id 0x%08x param 0x%x flags 0x%x handler 0x%x' % (o, v, p, f, h))
