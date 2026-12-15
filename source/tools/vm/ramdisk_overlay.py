#!/usr/bin/env python3
"""newc cpio overlay without extraction (no root needed).

  ramdisk_overlay.py build STOCK_CPIO OVERLAY_DIR OUT_CPIO [MANIFEST_TSV]
  ramdisk_overlay.py dump  CPIO > MANIFEST_TSV

build, no manifest : stock entries keep their header fields; overlay entries get uid/gid 0, mtime 0, nlink 1,
                     mode 0644 (0755 if u+x; dirs 040755; symlinks 0120777); entries sorted bytewise by name;
                     inodes renumbered from the lowest stock inode; trailer fields and padding as in STOCK_CPIO.
build, manifest    : entry order and all header fields (ino mode uid gid nlink mtime dev rdev), trailer and block
                     padding come from MANIFEST_TSV; file data from OVERLAY_DIR if present there, else STOCK_CPIO.
"""
import os, stat, sys

F = ("ino", "mode", "uid", "gid", "nlink", "mtime", "size", "devmaj", "devmin", "rdevmaj", "rdevmin", "namesize", "check")

def parse(path):
    d = open(path, "rb").read(); o = 0; ents = []
    while True:
        h = d[o:o + 110]
        if h[:6] != b"070701": raise SystemExit("%s: not newc at %d" % (path, o))
        f = dict(zip(F, (int(h[6 + i * 8:14 + i * 8], 16) for i in range(13))))
        name = d[o + 110:o + 110 + f["namesize"] - 1].decode()
        o = (o + 110 + f["namesize"] + 3) & ~3
        data = d[o:o + f["size"]]; o = (o + f["size"] + 3) & ~3
        ents.append((name, f, data))
        if name == "TRAILER!!!": break
    return ents, o, len(d)

def emit(out, name, f, data):
    nb = name.encode() + b"\0"
    h = b"070701" + b"".join(b"%08X" % v for v in (f["ino"], f["mode"], f["uid"], f["gid"], f["nlink"], f["mtime"],
        len(data), f["devmaj"], f["devmin"], f["rdevmaj"], f["rdevmin"], len(nb), 0))
    out += h + nb; out += b"\0" * (-len(out) % 4)
    out += data;   out += b"\0" * (-len(out) % 4)

def overlay(ovl):
    res = {}
    for root, dirs, files in os.walk(ovl):
        for n in dirs + files:
            p = os.path.join(root, n); rel = os.path.relpath(p, ovl); st = os.lstat(p)
            if stat.S_ISLNK(st.st_mode): mode, data = 0o120777, os.readlink(p).encode()
            elif stat.S_ISDIR(st.st_mode): mode, data = 0o040755, b""
            else: mode, data = (0o100755 if st.st_mode & 0o100 else 0o100644), open(p, "rb").read()
            res[rel] = (mode, data)
    return res

def dump(path):
    ents, end, total = parse(path)
    blk = 512 if total % 512 == 0 and (total - end) < 512 and total % 256 == 0 and ((end + 255) & ~255) != total else 256
    print("#pad\t%d" % blk)
    print("#name\t" + "\t".join(k for k in F if k not in ("size", "namesize", "check")))
    for name, f, _ in ents:
        print(name + "\t" + "\t".join(str(f[k]) if k != "mode" else "%o" % f[k] for k in F if k not in ("size", "namesize", "check")))

def build(stock, ovl, outp, manifest=None):
    ents, end, total = parse(stock)
    sd = {n: (f, d) for n, f, d in ents}
    od = overlay(ovl)
    out = bytearray()
    if manifest:
        pad = 512; keys = None
        for line in open(manifest):
            c = line.rstrip("\n").split("\t")
            if c[0] == "#pad": pad = int(c[1]); continue
            if c[0] == "#name": keys = c[1:]; continue
            f = {k: (int(v, 8) if k == "mode" else int(v)) for k, v in zip(keys, c[1:])}
            name = c[0]
            if name == "TRAILER!!!": data = b""
            elif name in od: data = od.pop(name)[1]
            elif name in sd: data = sd[name][1]
            else: raise SystemExit("manifest entry %s in neither overlay nor stock" % name)
            emit(out, name, f, data)
        if od: raise SystemExit("overlay entries missing from manifest: %s" % sorted(od))
    else:
        tr = sd.pop("TRAILER!!!")[0]
        allents = {n: (dict(f), d) for n, (f, d) in sd.items()}
        z = dict(uid=0, gid=0, nlink=1, mtime=0, devmaj=0, devmin=0, rdevmaj=0, rdevmin=0)
        for n, (mode, data) in od.items():
            allents[n] = (dict(z, mode=mode, ino=0), data)
        ino = min(f["ino"] for f, _ in sd.values())
        for n in sorted(allents, key=lambda s: s.encode()):
            f, data = allents[n]; f["ino"] = ino; ino += 1
            emit(out, n, f, data)
        emit(out, "TRAILER!!!", dict(tr, ino=ino), b"")
        pad = 512 if (total % 512 == 0 and ((end + 255) & ~255) != total) else 256
    out += b"\0" * (-len(out) % pad)
    open(outp, "wb").write(out)
    print("wrote %s (%d bytes)" % (outp, len(out)))

if __name__ == "__main__":
    a = sys.argv[1:]
    if len(a) == 2 and a[0] == "dump": dump(a[1])
    elif len(a) in (4, 5) and a[0] == "build": build(*a[1:])
    else: sys.exit(__doc__)
