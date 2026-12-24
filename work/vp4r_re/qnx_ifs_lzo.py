# Decompress LZO-compressed QNX IFS images found in a partition dump and extract their files.
import struct, sys, os, lzo
sys.path.insert(0, os.path.dirname(__file__))
from qnx_ifs_ucl import list_ifs

def decompress(d, hdr):
    h = struct.unpack_from("<IHBBHHIIIIIIIII", d, hdr)
    startup_size, stored_size, ifs_size = h[11], h[12], h[14]
    pos = hdr + startup_size; out = bytearray()
    while len(out) < ifs_size:
        n = struct.unpack_from(">H", d, pos)[0]; pos += 2
        if n == 0: break
        out += lzo.decompress(bytes(d[pos:pos+n]), False, 0x10000); pos += n
    return bytes(out[:ifs_size])

part, outroot = sys.argv[1], sys.argv[2]
d = open(part, "rb").read()
i = d.find(b"\xeb\x7e\xff\x00")
while i >= 0:
    flags1 = d[i+6]
    if (flags1 & 0x1c) == 0x08:
        try:
            ifs = decompress(d, i)
            ents = list_ifs(ifs)
            od = os.path.join(outroot, "ifs_%x" % i)
            os.makedirs(od, exist_ok=True)
            with open(os.path.join(od, "listing.tsv"), "w") as L:
                for t, n, o, s in ents:
                    L.write(f"{t}\t{n}\t{o}\t{s}\n")
                    if t == "f":
                        p = os.path.join(od, "files", n.lstrip("/"))
                        os.makedirs(os.path.dirname(p), exist_ok=True)
                        open(p, "wb").write(ifs[o:o+s])
            print("%#x size %d files %d" % (i, len(ifs), sum(1 for e in ents if e[0] == "f")))
        except Exception as e:
            print("%#x error %s" % (i, e))
    i = d.find(b"\xeb\x7e\xff\x00", i + 4)
