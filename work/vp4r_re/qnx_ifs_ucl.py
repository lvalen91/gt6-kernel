# Decompress a QNX UCL-compressed IFS (startup header flags1 compress=3) and list/extract files.
import struct, sys, os

def nrv2b_decompress(src):
    dst = bytearray(); ilen = 0; bb = 0; bc = 0; last_m_off = 1
    def getbit():
        nonlocal bb, bc, ilen
        if bc == 0:
            bb = src[ilen]; ilen += 1; bc = 8
        bc -= 1
        return (bb >> bc) & 1
    while True:
        while getbit():
            dst.append(src[ilen]); ilen += 1
        m_off = 1
        while True:
            m_off = m_off * 2 + getbit()
            if getbit(): break
        if m_off == 2:
            m_off = last_m_off
        else:
            m_off = (m_off - 3) * 256 + src[ilen]; ilen += 1
            if m_off == 0xffffffff: break
            m_off += 1; last_m_off = m_off
        m_len = getbit(); m_len = m_len * 2 + getbit()
        if m_len == 0:
            m_len = 1
            while True:
                m_len = m_len * 2 + getbit()
                if getbit(): break
            m_len += 2
        m_len += (m_off > 0xd00)
        p = len(dst) - m_off
        for _ in range(m_len + 1):
            dst.append(dst[p]); p += 1
    return bytes(dst)

def decompress_ifs(d, hdr):
    (sig, ver, f1, f2, hsize, mach, svaddr, pbias, ipaddr, rpaddr, rsize,
     startup_size, stored_size, ifs_paddr, ifs_size) = struct.unpack_from("<IHBBHHIIIIIIIII", d, hdr)
    pos = hdr + startup_size; out = bytearray()
    while True:
        n = struct.unpack_from(">H", d, pos)[0]; pos += 2
        if n == 0: break
        out += nrv2b_decompress(d[pos:pos+n]); pos += n
    return startup_size, stored_size, ifs_size, bytes(out)

def list_ifs(img):
    # image_header: signature[7] flags u8 image_size hdr_dir_size dir_offset boot_ino[4] script_ino chain_paddr spare[10] mountflags mountpoint
    assert img[:7] == b"imagefs", img[:16]
    hdr_dir_size, dir_offset = struct.unpack_from("<II", img, 12)
    pos = dir_offset; ents = []
    while pos < hdr_dir_size:
        size, extattr_off, ino, mode, gid, uid, mtime = struct.unpack_from("<HHIIIII", img, pos)
        if size == 0: break
        body = img[pos+24:pos+size]
        t = mode & 0o170000
        if t == 0o100000:
            off, fsize = struct.unpack_from("<II", body, 0); name = body[8:].split(b"\0")[0]
            ents.append(("f", name.decode(errors="replace"), off, fsize))
        elif t == 0o120000:
            so, sl = struct.unpack_from("<HH", body, 0); name = body[4:].split(b"\0")[0]
            ents.append(("l", name.decode(errors="replace"), 0, 0))
        else:
            name = body.split(b"\0")[0]; ents.append(("d", name.decode(errors="replace"), 0, 0))
        pos += size
    return ents

if __name__ == "__main__":
    part, hdr_off, outdir = sys.argv[1], int(sys.argv[2], 0), sys.argv[3]
    d = open(part, "rb").read()
    ss, st, isz, ifs = decompress_ifs(d, hdr_off)
    os.makedirs(outdir, exist_ok=True)
    open(os.path.join(outdir, "imagefs.bin"), "wb").write(ifs)
    print("startup_size", ss, "stored", st, "imagefs_size", isz, "decompressed", len(ifs))
    with open(os.path.join(outdir, "listing.tsv"), "w") as L:
        for t, n, o, s in list_ifs(ifs):
            L.write(f"{t}\t{n}\t{o}\t{s}\n")
            if t == "f":
                p = os.path.join(outdir, "files", n.lstrip("/"))
                os.makedirs(os.path.dirname(p), exist_ok=True)
                open(p, "wb").write(ifs[o:o+s])
