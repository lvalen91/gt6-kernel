# Annotate Ghidra C output: replace "DAT_xxxx + 0xpc" with the string it points to.
import re, struct, sys
binp, cfile, func = sys.argv[1], sys.argv[2], sys.argv[3]
d = open(binp, "rb").read()
ph = struct.unpack_from("<I", d, 0x1c)[0]; n = struct.unpack_from("<H", d, 0x2c)[0]
segs = []
for i in range(n):
    t, off, va, pa, fs, ms, fl, al = struct.unpack_from("<8I", d, ph + 32 * i)
    if t == 1: segs.append((va, off, fs))
def rd(va):
    for v, o, s in segs:
        if v <= va < v + s: return struct.unpack_from("<I", d, o + va - v)[0]
def st(va):
    for v, o, s in segs:
        if v <= va < v + s:
            b = d[o + va - v:o + va - v + 100].split(b"\0")[0]
            if b and all(32 <= c < 127 for c in b): return b.decode()
txt = open(cfile).read()
m = re.search(r"----- FUNC " + func + r" @.*?(?=----- FUNC|\Z)", txt, re.S)
body = m.group(0)
def rep(mo):
    dat, pc = int(mo.group(1), 16), int(mo.group(2), 16)
    v = rd(dat)
    if v is None: return mo.group(0)
    s = st((v + pc) & 0xffffffff)
    return '"%s"' % s if s else mo.group(0)
print(re.sub(r"DAT_([0-9a-f]{8}) \+ 0x([0-9a-f]+)", rep, body))
