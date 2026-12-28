#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-2.0-only
"""Host-side helper for the owner-run GPT procedure (boot/gpt_layout).

It works on files on the Mac only. It never opens a device and never runs
edl, adb or fastboot.

Commands:
  images        Make the zero images and the empty metadata ext4 image in
                <bench>/images and compare their sha256 with the expected
                values (EXPECTED_IMAGES, also in SHA256SUMS.tsv).
  check-fresh   Check the fresh EDL backup (procedure step B06) and write
                <bench>/fresh_check.tsv.
  verify ID     Compare a read-back file with its source (readback_verify.tsv
                row ID) and append the result to <bench>/verify_log.tsv.
                ID X02 compares the GPT head and tail reads with the images.
  compare-gpt ID  Compare GPT head and tail reads (step X08) with the images
                and list the differences.
  lp FILE       Print the LP (dynamic partition) metadata of a super image.

Paths are relative to the project root. --map OLD=NEW replaces a path
prefix (the offline simulation uses it).
"""
import argparse
import csv
import hashlib
import os
import struct
import subprocess
import sys
import uuid
import zlib

HERE = os.path.dirname(os.path.abspath(__file__))
ROOT = os.path.normpath(os.path.join(HERE, "..", ".."))
SS = 4096
FRESH = "source/firmware/edl_backup_pre_d67"
REF = "source/firmware/edl_backup_20261223"
BENCH = "source/firmware/gpt_d67_bench"
IMG = "boot/gpt_layout/images"
TOTAL = {0: 30054400, 1: 2048, 2: 2048, 3: 32768, 4: 1048576, 5: 32768}
TWRP5_SHA = "7aa19d9e71899420eaa6adc3d581293dd3c1baa03b8529ebd6c7f8a1ff34acb0"
TWRP5_LEN = 50454528
MKE2FS_DEFAULT = os.path.expanduser("~/Library/Android/sdk/platform-tools/mke2fs")

# Zero images: name -> sectors. The metadata image: 64 MiB ext4 with the
# feature set of the stock metadata file system (edl_backup_20261223
# lun0/metadata.bin superblock: compat 0x2c, incompat 0x42 without the
# needs_recovery bit, ro_compat 0x7b).
ZERO_IMAGES = {"zero_1m.bin": 256, "zero_256k.bin": 64, "zero_32m.bin": 8192, "zero_288m.bin": 73728}
META_NAME = "metadata_ext4_64m.img"
META_BLOCKS = 16384
META_FEATURES = ("none,has_journal,ext_attr,dir_index,filetype,extent,sparse_super,"
                 "large_file,huge_file,uninit_bg,dir_nlink,extra_isize")
META_UUID = str(uuid.uuid5(uuid.NAMESPACE_URL, "urn:gt6-kernel:gpt-d67:metadata-ext4"))
META_TIME = "1767225600"   # 2026-01-01T00:00:00Z, for a reproducible image
EXPECTED_IMAGES = {
    "zero_1m.bin": "30e14955ebf1352266dc2ff8067e68104607e750abb9d3b36582b8af909fcb58",
    "zero_256k.bin": "8a39d2abd3999ab73c34db2476849cddf303ce389b35826850f9a700589b4a90",
    "zero_32m.bin": "83ee47245398adee79bd9c0a8bc57b821e92aba10f5f9ade8a5d1fae4d8c4302",
    "zero_288m.bin": "8dde49f4732ef43a4c732f5a41912ac47441abc2688aca07c55c611e8877e215",
    META_NAME: "47ef96ad15da2babcff63fcf6f31d495d47a388311b0aa9c77c57f8e28f9a922",
}

PATH_MAP = []


def p(rel):
    """Resolve a project-relative path, with --map prefix replacement."""
    for old, new in PATH_MAP:
        if rel == old or rel.startswith(old.rstrip("/") + "/"):
            return new + rel[len(old):]
    return os.path.join(ROOT, rel)


def sha_file(path, length=None):
    h = hashlib.sha256()
    with open(path, "rb") as f:
        left = length
        while True:
            n = 1 << 22 if left is None else min(1 << 22, left)
            if n == 0:
                break
            b = f.read(n)
            if not b:
                break
            h.update(b)
            if left is not None:
                left -= len(b)
    return h.hexdigest()


def sha_zero(nbytes):
    h = hashlib.sha256()
    blk = bytes(1 << 20)
    while nbytes:
        k = min(nbytes, len(blk))
        h.update(blk[:k])
        nbytes -= k
    return h.hexdigest()


def sha_padded(path, sectors):
    """sha256 of the file padded with zeros to sectors x 4096 (edl ws pads so)."""
    size = os.path.getsize(path)
    want = sectors * SS
    h = hashlib.sha256()
    with open(path, "rb") as f:
        while True:
            b = f.read(1 << 22)
            if not b:
                break
            h.update(b)
    if size < want:
        blk = bytes(1 << 20)
        left = want - size
        while left:
            k = min(left, len(blk))
            h.update(blk[:k])
            left -= k
    return h.hexdigest(), size


# ---------------------------------------------------------------------------
# images
# ---------------------------------------------------------------------------
def make_metadata(path, mke2fs):
    if os.path.exists(path):
        os.remove(path)
    with open(path, "wb") as f:
        f.truncate(META_BLOCKS * SS)
    env = dict(os.environ, E2FSPROGS_FAKE_TIME=META_TIME, MKE2FS_CONFIG="/dev/null")
    cmd = [mke2fs, "-q", "-F", "-t", "ext4", "-b", "4096", "-I", "256", "-m", "1",
           "-O", META_FEATURES, "-U", META_UUID,
           "-E", "hash_seed=%s,nodiscard,lazy_itable_init=0" % META_UUID, path, str(META_BLOCKS)]
    r = subprocess.run(cmd, env=env, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, text=True)
    if r.returncode != 0:
        print(r.stdout)
        raise SystemExit("mke2fs failed with exit %d" % r.returncode)
    ver = subprocess.run([mke2fs, "-V"], stdout=subprocess.PIPE, stderr=subprocess.STDOUT, text=True).stdout
    return ver.strip().splitlines()[0] if ver else "unknown"


def cmd_images(a):
    out = p(BENCH + "/images")
    os.makedirs(out, exist_ok=True)
    bad = 0
    for name, sectors in ZERO_IMAGES.items():
        path = os.path.join(out, name)
        with open(path, "wb") as f:
            f.truncate(sectors * SS)
        got = sha_file(path)
        exp = EXPECTED_IMAGES[name]
        ok = got == exp
        bad += not ok
        print("%s %s %s" % (name, got, "PASS" if ok else "FAIL (expected %s)" % exp))
    path = os.path.join(out, META_NAME)
    ver = make_metadata(path, a.mke2fs)
    got = sha_file(path)
    exp = EXPECTED_IMAGES[META_NAME]
    sb = open(path, "rb").read(2048)[1024:]
    feat = struct.unpack_from("<III", sb, 0x5C)
    ok = got == exp and struct.unpack_from("<H", sb, 0x38)[0] == 0xEF53 and feat == (0x2C, 0x42, 0x7B)
    bad += not ok
    print("%s %s %s (%s; features 0x%x 0x%x 0x%x)" % (META_NAME, got, "PASS" if ok else "FAIL (expected %s)" % exp,
                                                    ver, feat[0], feat[1], feat[2]))
    return 1 if bad else 0


# ---------------------------------------------------------------------------
# GPT and LP parsing (small, for checks)
# ---------------------------------------------------------------------------
def gpt_parse_primary(buf):
    h = buf[SS:SS + 92]
    if h[:8] != b"EFI PART":
        return None
    hh = bytearray(h)
    hh[16:20] = b"\0\0\0\0"
    n, esz, ecrc = struct.unpack_from("<III", h, 80)
    area = buf[2 * SS:2 * SS + n * esz]
    return {"hcrc": zlib.crc32(bytes(hh)) == struct.unpack_from("<I", h, 16)[0],
            "ecrc": zlib.crc32(area) == ecrc, "alt": struct.unpack_from("<Q", h, 32)[0],
            "n": n, "area": area}


def gpt_parse_backup(buf):
    if len(buf) != 5 * SS:
        return None
    h = buf[4 * SS:4 * SS + 92]
    if h[:8] != b"EFI PART":
        return None
    hh = bytearray(h)
    hh[16:20] = b"\0\0\0\0"
    my, alt = struct.unpack_from("<QQ", h, 24)
    elba = struct.unpack_from("<Q", h, 72)[0]
    n, esz, ecrc = struct.unpack_from("<III", h, 80)
    area = buf[:n * esz]
    return {"hcrc": zlib.crc32(bytes(hh)) == struct.unpack_from("<I", h, 16)[0],
            "ecrc": zlib.crc32(area) == ecrc, "my": my, "alt": alt, "elba": elba, "n": n, "area": area}


def lp_parse(path):
    """Parse the LP metadata (slot 0) of a super image. Return a dict."""
    with open(path, "rb") as f:
        f.seek(4096)
        g = f.read(4096)
        g2 = f.read(4096)
        magic, _ = struct.unpack_from("<II", g, 0)
        mms, slots, lbs = struct.unpack_from("<III", g, 40)
        f.seek(12288)
        m = f.read(mms)
    out = {"geometry_magic": magic == 0x616C4467, "backup_geometry_equal": g == g2,
           "metadata_max_size": mms, "slots": slots, "logical_block_size": lbs}
    mg, maj, mino, hs = struct.unpack_from("<IHHI", m, 0)
    ts = struct.unpack_from("<I", m, 44)[0]
    out.update(metadata_magic=mg == 0x414C5030, version="%d.%d" % (maj, mino))
    hdr = bytearray(m[:hs])
    hdr[12:44] = bytes(32)
    out["header_sha_ok"] = hashlib.sha256(bytes(hdr)).digest() == m[12:44]
    t = m[hs:hs + ts]
    out["tables_sha_ok"] = hashlib.sha256(t).digest() == m[48:80]
    desc = lambda o: struct.unpack_from("<III", m, o)
    P, E, G, B = desc(80), desc(92), desc(104), desc(116)
    o = B[0]
    fls, al, alo, size = struct.unpack_from("<QIIQ", t, o)
    out.update(first_logical_sector=fls, alignment=al, alignment_offset=alo, block_device_size=size,
               block_device_name=t[o + 24:o + 60].rstrip(b"\0").decode())
    ext = [struct.unpack_from("<QIQI", t, E[0] + i * E[2]) for i in range(E[1])]
    parts, end = [], 0
    for i in range(P[1]):
        o = P[0] + i * P[2]
        name = t[o:o + 36].rstrip(b"\0").decode()
        _attr, fe, ne, _g = struct.unpack_from("<IIII", t, o + 36)
        secs = 0
        for j in range(fe, fe + ne):
            n, ttype, tdata, _dev = ext[j]
            secs += n
            if ttype == 0:
                end = max(end, (tdata + n) * 512)
        parts.append((name, secs * 512))
    out.update(partitions=parts, max_extent_end=end)
    return out


def cmd_lp(a):
    d = lp_parse(a.file)
    for k, v in d.items():
        print("%s\t%s" % (k, v))


# ---------------------------------------------------------------------------
# check-fresh
# ---------------------------------------------------------------------------
def cmd_check_fresh(a):
    rows = []

    def r(cid, check, ok, detail):
        rows.append((cid, check, "PASS" if ok else ("FAIL" if ok is not None else "INFO"), detail))

    fresh, ref = FRESH, REF
    for lun in (0, 4):
        fm = p("%s/lun%d/gpt_main%d.bin" % (fresh, lun, lun))
        rm = p("%s/lun%d/gpt_main%d.bin" % (ref, lun, lun))
        same = os.path.exists(fm) and open(fm, "rb").read() == open(rm, "rb").read()
        r("gpt_main_lun%d" % lun, "fresh LUN%d primary GPT dump equal to edl_backup_20261223" % lun, same,
          "equal" if same else "DIFFERENT or missing: generate the GPT images again from the fresh backup")
        head = p("%s/lun%d/gpt_head6_lun%d.bin" % (fresh, lun, lun))
        hb = open(head, "rb").read() if os.path.exists(head) else b""
        ok = len(hb) == 6 * SS and os.path.exists(fm) and hb[:os.path.getsize(fm)] == open(fm, "rb").read()
        tailz = not any(hb[os.path.getsize(fm):]) if ok else None
        r("head_lun%d" % lun, "LUN%d LBA 0-5 read: starts with gpt_main%d.bin; rest zero" % (lun, lun), ok,
          "rest zero=%s" % tailz)
        tail = p("%s/lun%d/gpt_tail5_lun%d.bin" % (fresh, lun, lun))
        tb = open(tail, "rb").read() if os.path.exists(tail) else b""
        bk = gpt_parse_backup(tb)
        pr = gpt_parse_primary(hb) if hb else None
        ok = bool(bk and pr and bk["hcrc"] and bk["ecrc"] and bk["my"] == TOTAL[lun] - 1 and
                  bk["elba"] == TOTAL[lun] - 5 and bk["area"] == pr["area"])
        orig = p("%s/lun%d_gpt_backup_orig.bin" % (IMG, lun))
        eq_orig = tb == open(orig, "rb").read() if os.path.exists(orig) else False
        r("tail_lun%d" % lun, "LUN%d LBA total-5 .. total-1 read: valid backup GPT at total-5, entries equal to the primary" % lun,
          ok, "equal to %s: %s" % (os.path.basename(orig), eq_orig))
    rb = p("%s/lun0/recovery_b.bin" % fresh)
    ra = p("%s/lun0/recovery_a.bin" % fresh)
    for name, path, must in (("recovery_b", rb, True), ("recovery_a", ra, False)):
        if os.path.exists(path):
            got = sha_file(path, TWRP5_LEN)
            ok = got == TWRP5_SHA
            r("twrp5_%s" % name, "%s starts with TWRP v5 (sha256 of the first %d bytes)" % (name, TWRP5_LEN),
              ok if must else (True if ok else None), got)
        else:
            r("twrp5_%s" % name, "%s file present" % name, False, "missing")
    p2 = p("%s/lun0/privdata2.bin" % fresh)
    head = open(p2, "rb").read(12) if os.path.exists(p2) else b""
    r("privdata2_magic", "privdata2 starts with [zxw_Config]", head == b"[zxw_Config]", head.hex())
    sup = p("%s/lun0/super.bin" % fresh)
    if os.path.exists(sup):
        d = lp_parse(sup)
        ok = (d["geometry_magic"] and d["backup_geometry_equal"] and d["metadata_magic"] and d["header_sha_ok"]
              and d["tables_sha_ok"] and d["block_device_size"] == 6442450944 and d["max_extent_end"] <= 6442450944)
        r("super_lp", "super LP metadata valid; block device size 6 GiB; all extents inside 6 GiB", ok,
          "alignment %d, alignment_offset %d, max extent end %d, partitions %s" % (
              d["alignment"], d["alignment_offset"], d["max_extent_end"], [x[0] for x in d["partitions"]]))
    else:
        r("super_lp", "super.bin present", False, "missing")
    sizes = {"super": 6442450944, "recovery_a": 100663296, "recovery_b": 100663296, "vbmeta_system_a": 65536,
             "vbmeta_system_b": 65536, "metadata": 16777216, "privdata1": 2097152000, "privdata2": 209715200,
             "misc": 1048576}
    bad = [n for n, s in sizes.items() if not os.path.exists(p("%s/lun0/%s.bin" % (fresh, n)))
           or os.path.getsize(p("%s/lun0/%s.bin" % (fresh, n))) != s]
    r("sizes", "fresh LUN0 partition files have the GPT sizes", not bad, "bad=%s" % bad)
    # Source sha256 for the read-back compares.
    src = {}
    with open(os.path.join(HERE, "readback_verify.tsv"), encoding="utf-8") as f:
        for row in csv.DictReader(f, delimiter="\t"):
            if row["source"].startswith(fresh + "/"):
                path = p(row["source"])
                if os.path.exists(path) and row["source"] not in src:
                    src[row["source"]] = sha_padded(path, int(row["sectors"]))[0]
    os.makedirs(p(BENCH), exist_ok=True)
    with open(p(BENCH + "/source_sha256.tsv"), "w", encoding="utf-8") as f:
        f.write("source\tsha256\n")
        for k in sorted(src):
            f.write("%s\t%s\n" % (k, src[k]))
    r("source_sha", "sha256 of each pre-change source file written to source_sha256.tsv", len(src) > 0,
      "%d files" % len(src))
    if "lun0/privdata2.bin" in " ".join(src):
        key = [k for k in src if k.endswith("lun0/privdata2.bin")][0]
        r("privdata2_sha", "privdata2 sha256 (step X07 expects it in TWRP)", None, src[key])
    with open(p(BENCH + "/fresh_check.tsv"), "w", encoding="utf-8") as f:
        f.write("id\tcheck\tresult\tdetail\n")
        for row in rows:
            f.write("\t".join(row) + "\n")
    nfail = sum(1 for x in rows if x[2] == "FAIL")
    for row in rows:
        print("\t".join(row))
    print("check-fresh: %d FAIL" % nfail)
    return 1 if nfail else 0


# ---------------------------------------------------------------------------
# verify
# ---------------------------------------------------------------------------
def expected_for(row):
    exp = row["expected sha256"]
    if len(exp) == 64 and all(c in "0123456789abcdef" for c in exp):
        return exp, "fixed"
    table = p(BENCH + "/source_sha256.tsv")
    if os.path.exists(table):
        with open(table, encoding="utf-8") as f:
            for r in csv.DictReader(f, delimiter="\t"):
                if r["source"] == row["source"]:
                    return r["sha256"], "source_sha256.tsv"
    return sha_padded(p(row["source"]), int(row["sectors"]))[0], "computed now"


def log(line):
    os.makedirs(p(BENCH), exist_ok=True)
    with open(p(BENCH + "/verify_log.tsv"), "a", encoding="utf-8") as f:
        f.write(line + "\n")


def cmd_verify(a):
    if a.id == "X02":
        bad = []
        for lun in (0, 4):
            for form, name in (("h", "primary"), ("t", "backup")):
                rb = p("%s/readback/X02_%s%d.bin" % (BENCH, form, lun))
                img = p("%s/lun%d_gpt_%s.bin" % (IMG, lun, name))
                if open(rb, "rb").read() != open(img, "rb").read():
                    bad.append("%s%d" % (form, lun))
        res = "PASS" if not bad else "FAIL"
        print("X02 %s %s" % (res, bad))
        log("X02\t%s\t%s" % (res, bad))
        return 0 if not bad else 1
    rows = {}
    with open(os.path.join(HERE, "readback_verify.tsv"), encoding="utf-8") as f:
        for r in csv.DictReader(f, delimiter="\t"):
            rows[r["id"]] = r
    row = rows.get(a.id)
    if row is None:
        raise SystemExit("unknown id %s" % a.id)
    rb = p(row["readback file"])
    size = os.path.getsize(rb)
    want = int(row["sectors"]) * SS
    got = sha_file(rb)
    exp, how = expected_for(row)
    ok = got == exp and size == want
    res = "PASS" if ok else "FAIL"
    print("%s %s sha256 %s (expected %s, %s; %d bytes)" % (a.id, res, got, exp, how, size))
    log("%s\t%s\t%s\t%s\t%d" % (a.id, res, got, exp, size))
    if ok and size > (1 << 20) and not a.keep:
        os.remove(rb)
    return 0 if ok else 1


def cmd_compare_gpt(a):
    out = []
    for lun in (0, 4):
        for form, name in (("h", "primary"), ("t", "backup")):
            rb = open(p("%s/readback/%s_%s%d.bin" % (BENCH, a.id, form, lun)), "rb").read()
            img = open(p("%s/lun%d_gpt_%s.bin" % (IMG, lun, name)), "rb").read()
            if rb == img:
                out.append("LUN%d %s: equal" % (lun, name))
                continue
            area_off = 2 * SS if form == "h" else 0
            diffs = []
            for i in range(64):
                o = area_off + i * 128
                if rb[o:o + 128] != img[o:o + 128]:
                    only_attr = rb[o:o + 48] == img[o:o + 48] and rb[o + 56:o + 128] == img[o + 56:o + 128]
                    diffs.append("entry %d %s" % (i, "attributes 0x%016x -> 0x%016x" % (
                        struct.unpack_from("<Q", img, o + 48)[0], struct.unpack_from("<Q", rb, o + 48)[0])
                        if only_attr else "OTHER BYTES"))
            out.append("LUN%d %s: %s" % (lun, name, "; ".join(diffs) if diffs else "header only"))
    for line in out:
        print(line)
        log("%s\t%s" % (a.id, line))
    return 1 if any("OTHER" in x for x in out) else 0


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--map", action="append", default=[], help="OLD=NEW path prefix replacement")
    sub = ap.add_subparsers(dest="cmd", required=True)
    s = sub.add_parser("images")
    s.add_argument("--mke2fs", default=MKE2FS_DEFAULT)
    s.set_defaults(func=cmd_images)
    s = sub.add_parser("check-fresh")
    s.set_defaults(func=cmd_check_fresh)
    s = sub.add_parser("verify")
    s.add_argument("id")
    s.add_argument("--keep", action="store_true", help="keep a large read-back file after a PASS")
    s.set_defaults(func=cmd_verify)
    s = sub.add_parser("compare-gpt")
    s.add_argument("id")
    s.set_defaults(func=cmd_compare_gpt)
    s = sub.add_parser("lp")
    s.add_argument("file")
    s.set_defaults(func=cmd_lp)
    a = ap.parse_args()
    for m in a.map:
        old, new = m.split("=", 1)
        PATH_MAP.append((old, new))
    sys.exit(a.func(a))


if __name__ == "__main__":
    main()
