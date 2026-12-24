import sys, struct
# usage: movzscan.py IMM_CSV file...  find A64 "movz wN/xN, #IMM" (any register, shift 0) at 4-byte aligned offsets,
# and report whether a "movk wN/xN, #0x200, lsl #16" on the same register follows within 16 instructions
imms = [int(v, 16) for v in sys.argv[1].split(',')]
for fn in sys.argv[2:]:
    d = open(fn, 'rb').read()
    print('==', fn)
    n = len(d) // 4
    words = struct.unpack_from('<%dI' % n, d, 0)
    for i, w in enumerate(words):
        for imm in imms:
            if (w & 0x7fffffe0) == (0x52800000 | (imm << 5)):
                rd = w & 0x1f
                pair = [j for j in range(i + 1, min(n, i + 17))
                        if (words[j] & 0x7fffffff) == (0x72a04000 | rd)]
                print('off %x movz #0x%x rd %d pair_movk_0x200: %s' % (i * 4, imm, rd, ' '.join('%x' % (j * 4) for j in pair) or '-'))
