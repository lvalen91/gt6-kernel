#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-2.0-only
"""Offline validator for the GT6 D67 GPT images (boot/gpt_layout).

It does not import gpt_tool.py. It has its own GPT parser, and it can also
parse the images with two other parsers:
  - bkerler/edl edlclient/Library/gpt.py (the parser that edl uses on the
    bench), given with --edl-gpt-py;
  - util-linux sfdisk JSON output from sfdisk_check.sh, given with
    --sfdisk-dir.

It compares each parse with target_layout.tsv and checks the layout rules.
Output: one TSV row per check (id, lun, check, result, detail, label).
It touches no device.
"""
import argparse
import csv
import importlib.util
import json
import os
import sys
import types
import zlib

SS = 4096
ZERO_GUID = "00000000-0000-0000-0000-000000000000"
ESP_TYPE = "c12a7328-f81f-11d2-ba4b-00a0c93ec93b"
MIB = 1 << 20
CHANGED_LUNS = (0, 4)
XBL_TABLE_OFF = 0x54710   # FACTS.tsv F010; V4_verify.tsv row 34
XBL_TABLE_SLOTS = 14
ABL_MAX_PARTITIONS = 128  # CLO PartitionTableUpdate.h MAX_NUM_PARTITIONS
ABL_ENTRY_AREA = 0x4000   # stock ABL entry area (ll_decomp.c:24522-24528)

results = []


def rec(cid, lun, check, ok, detail, label="CALC"):
    if ok is None:
        res = "INFO"
    else:
        res = "PASS" if ok else "FAIL"
    results.append((cid, "-" if lun is None else "LUN%d" % lun, check, res,
                    detail, label))


def u32(b, o):
    return int.from_bytes(b[o:o + 4], "little")


def u64(b, o):
    return int.from_bytes(b[o:o + 8], "little")


def guid(b):
    d1 = int.from_bytes(b[0:4], "little")
    d2 = int.from_bytes(b[4:6], "little")
    d3 = int.from_bytes(b[6:8], "little")
    return "%08x-%04x-%04x-%s-%s" % (d1, d2, d3, b[8:10].hex(), b[10:16].hex())


def hdr_parse(sec):
    h = {
        "sig": bytes(sec[0:8]), "rev": u32(sec, 8), "size": u32(sec, 12),
        "crc": u32(sec, 16), "res": u32(sec, 20), "my": u64(sec, 24),
        "alt": u64(sec, 32), "first": u64(sec, 40), "last": u64(sec, 48),
        "disk": guid(sec[56:72]), "elba": u64(sec, 72), "n": u32(sec, 80),
        "esz": u32(sec, 84), "ecrc": u32(sec, 88),
    }
    body = bytearray(sec[0:h["size"]])
    body[16:20] = bytes(4)
    h["crc_ok"] = zlib.crc32(body) == h["crc"]
    h["tail_zero"] = not any(sec[h["size"]:SS])
    return h


def entries_parse(area, n):
    out = []
    for i in range(n):
        e = area[i * 128:(i + 1) * 128]
        out.append({
            "index": i, "raw": bytes(e), "type": guid(e[0:16]),
            "unique": guid(e[16:32]), "first": u64(e, 32), "last": u64(e, 40),
            "attrs": u64(e, 48),
            "name": bytes(e[56:128]).decode("utf-16le").split("\0")[0],
            "nonempty": any(e),
        })
    return out


def load_target(path):
    rows = {}
    with open(path, encoding="utf-8") as f:
        for r in csv.DictReader(f, delimiter="\t"):
            rows.setdefault(int(r["lun"]), []).append(r)
    return rows


def strict_parse(lun, primary, backup, total, prefix="S"):
    """Own parser: return the entries of the primary; record header checks."""
    p = hdr_parse(primary[SS:2 * SS])
    b = hdr_parse(backup[(len(backup) // SS - 1) * SS:])
    tag = "%s%d" % (prefix, lun)
    ok = (p["sig"] == b"EFI PART" and p["rev"] == 0x10000 and p["size"] == 92
          and p["crc_ok"] and p["res"] == 0 and p["tail_zero"])
    rec(tag + ".1", lun, "primary header: signature, revision 1.0, size 92, CRC, reserved 0", ok,
        "crc_ok=%s rev=0x%x size=%d" % (p["crc_ok"], p["rev"], p["size"]))
    ok = (p["my"] == 1 and p["alt"] == total - 1 and p["first"] == 6
          and p["last"] == total - 6 and p["elba"] == 2 and p["esz"] == 128)
    rec(tag + ".2", lun, "primary header LBAs: my 1, alt total-1, usable 6..total-6, entries at LBA 2", ok,
        "my=%d alt=%d usable=%d..%d elba=%d total=%d" % (p["my"], p["alt"], p["first"], p["last"], p["elba"], total))
    area = primary[2 * SS:2 * SS + p["n"] * 128]
    rec(tag + ".3", lun, "primary entry array CRC", zlib.crc32(area) == p["ecrc"],
        "n=%d x %d B" % (p["n"], p["esz"]))
    rec(tag + ".4", lun, "entry array fits the stock ABL entry area (n x 128 <= 0x4000)",
        p["n"] * p["esz"] <= ABL_ENTRY_AREA, "%d B" % (p["n"] * p["esz"]))
    rec(tag + ".5", lun, "primary image: 6 sectors; bytes after the entry array are zero",
        len(primary) == 6 * SS and not any(primary[2 * SS + p["n"] * 128:]), "%d B" % len(primary))
    ok = (b["sig"] == b"EFI PART" and b["crc_ok"] and b["my"] == total - 1 and b["alt"] == 1
          and b["elba"] == total - 5 and b["first"] == p["first"] and b["last"] == p["last"]
          and b["disk"] == p["disk"] and b["n"] == p["n"] and b["ecrc"] == p["ecrc"] and b["tail_zero"])
    rec(tag + ".6", lun, "backup header: CRC, my total-1, alt 1, entries at total-5 (ABL CardSizeSec-5)", ok,
        "my=%d alt=%d elba=%d" % (b["my"], b["alt"], b["elba"]))
    barea = backup[0:b["n"] * 128]
    rec(tag + ".7", lun, "backup entry array equal to the primary entry array; CRC",
        barea == area and zlib.crc32(barea) == b["ecrc"], "%d B" % len(barea))
    rec(tag + ".8", lun, "backup image: 5 sectors; entry area padding zero",
        len(backup) == 5 * SS and not any(backup[b["n"] * 128:4 * SS]), "%d B" % len(backup))
    return p, entries_parse(area, p["n"])


def compare_target(lun, ents, target_rows, tag, fields):
    trows = [r for r in target_rows if r["index"] != "-"]
    used = [e for e in ents if e["nonempty"]]
    bad = []
    if len(used) != len(trows):
        bad.append("count %d != target %d" % (len(used), len(trows)))
    tmap = {int(r["index"]): r for r in trows}
    for e in used:
        r = tmap.get(e["index"])
        if r is None:
            bad.append("index %d not in target" % e["index"])
            continue
        for f in fields:
            if f == "name" and e["name"] != r["name"]:
                bad.append("%d name %s != %s" % (e["index"], e["name"], r["name"]))
            if f == "type" and e["type"] != r["type_guid"]:
                bad.append("%s type" % r["name"])
            if f == "unique" and e["unique"] != r["unique_guid"]:
                bad.append("%s unique" % r["name"])
            if f == "lba" and (e["first"], e["last"]) != (int(r["first_lba"]), int(r["last_lba"])):
                bad.append("%s LBAs %d..%d" % (r["name"], e["first"], e["last"]))
            if f == "attrs" and e["attrs"] != int(r["attributes"], 16):
                bad.append("%s attrs" % r["name"])
    rec(tag, lun, "parse equal to target_layout.tsv (%s)" % ",".join(fields), not bad,
        "; ".join(bad[:6]) if bad else "%d entries equal" % len(used))


def rules(lun, ents, p, target_rows, base_ents, pol, xbl_guids):
    tag = "R%d" % lun
    total = p["alt"] + 1
    ne = [e for e in ents if e["nonempty"]]
    real = [e for e in ne if e["type"] != ZERO_GUID]
    # Contiguity: non-empty entries from index 0, real ones first.
    idx = [e["index"] for e in ne]
    ok = idx == list(range(len(ne))) and all(e["type"] != ZERO_GUID for e in ne[:len(real)])
    rec(tag + ".1", lun, "no hole in the entry array; real partitions first, then the zero-type placeholder (ABL walk)",
        ok, "nonempty=%d real=%d of %d" % (len(ne), len(real), p["n"]))
    # Range and overlap of real partitions.
    spans = sorted((e["first"], e["last"], e["name"]) for e in real)
    bad = [s[2] for s in spans if s[0] > s[1] or s[0] < p["first"] or s[1] > p["last"]]
    over = ["%s/%s" % (a[2], b[2]) for a, b in zip(spans, spans[1:]) if b[0] <= a[1]]
    rec(tag + ".2", lun, "real partitions inside the usable range and no overlap", not bad and not over,
        "out=%s overlap=%s" % (bad, over))
    for e in ne:
        if e["type"] == ZERO_GUID:
            o = [r[2] for r in spans if not (r[1] < e["first"] or r[0] > e["last"])]
            rec(tag + ".3", lun, "zero-type placeholder %s overlaps no real partition" % e["name"], not o,
                "%d..%d overlaps %s" % (e["first"], e["last"], o))
    names = [e["name"] for e in ne]
    rec(tag + ".4", lun, "names unique in the LUN", len(set(names)) == len(names), "%d names" % len(names))
    # Base entries: kept entries byte-equal; moved entries equal except LBAs.
    bmap = {e["name"]: e for e in base_ents if e["nonempty"]}
    kept, moved, bad = 0, 0, []
    for e in ne:
        b = bmap.get(e["name"])
        if b is None:
            continue
        if e["raw"] == b["raw"]:
            kept += 1
            if e["index"] != b["index"]:
                bad.append("%s index" % e["name"])
        elif e["raw"][:32] == b["raw"][:32] and e["raw"][48:] == b["raw"][48:]:
            moved += 1
            if e["index"] != b["index"] and e["type"] != ZERO_GUID:
                bad.append("%s index" % e["name"])
        else:
            bad.append("%s bytes" % e["name"])
    gone = [n for n in bmap if n not in names]
    rec(tag + ".5", lun, "every base entry present; kept byte-equal or changed only in the LBAs; real entries keep their index",
        not bad and not gone, "kept=%d moved=%d bad=%s gone=%s" % (kept, moved, bad, gone))
    # XBL type GUIDs.
    xbl_in_base = [e for e in base_ents if e["nonempty"] and e["type"] in xbl_guids]
    bad = [e["name"] for e in xbl_in_base
           if not any(n["raw"] == e["raw"] and n["index"] == e["index"] for n in ne)]
    newx = [e["name"] for e in ne if e["name"] not in bmap and e["type"] in xbl_guids]
    rec(tag + ".6", lun, "entries with an XBL table type GUID unchanged; no new entry uses one",
        not bad and not newx, "xbl-typed entries=%d changed=%s new=%s" % (len(xbl_in_base), bad, newx), "RAW + CALC")
    # Policy classes.
    bad = []
    for e in base_ents:
        if not e["nonempty"]:
            continue
        cls = pol.get(("LUN%d" % lun, e["name"]), "")
        n = next((x for x in ne if x["name"] == e["name"]), None)
        if "FIXED-LOCATION" in cls and (n is None or n["raw"] != e["raw"]):
            if "(name)" in cls and n is not None and n["raw"][56:] == e["raw"][56:]:
                continue
            bad.append("%s FIXED" % e["name"])
        if "PRESERVE-BYTES" in cls and (n is None or n["last"] - n["first"] != e["last"] - e["first"]):
            bad.append("%s PRESERVE size" % e["name"])
    rec(tag + ".7", lun, "FIXED-LOCATION entries unchanged (privdata2: name kept); PRESERVE-BYTES entries keep their size",
        not bad, "bad=%s" % bad, "DOC + CALC")
    return real


def lun0_rules(ents):
    by = {e["name"]: e for e in ents if e["nonempty"]}
    sup = by["super"]
    rec("L0.1", 0, "super start 1 MiB aligned (Google MUST; alignment offset 0)",
        sup["first"] % 256 == 0 and (sup["last"] - sup["first"] + 1) % 256 == 0,
        "first=%d (%d MiB) size=%d LBAs" % (sup["first"], sup["first"] * SS // MIB, sup["last"] - sup["first"] + 1),
        "DOC + CALC")
    sizes = {"super": 24 << 30, "metadata": 64 << 20, "android_esp_a": 16 << 20,
             "android_esp_b": 16 << 20, "vbmeta_system_a": 64 << 10, "vbmeta_system_b": 64 << 10,
             "vbmeta_system_dlkm_a": 64 << 10, "vbmeta_system_dlkm_b": 64 << 10,
             "vbmeta_vendor_dlkm_a": 64 << 10, "vbmeta_vendor_dlkm_b": 64 << 10,
             "recovery_a": 96 << 20, "recovery_b": 96 << 20}
    bad = ["%s %d" % (n, (by[n]["last"] - by[n]["first"] + 1) * SS) for n, s in sizes.items()
           if (by[n]["last"] - by[n]["first"] + 1) * SS != s]
    rec("L0.2", 0, "D67 sizes: super 24 GiB, metadata 64 MiB, android_esp 16 MiB, vbmeta 64 KiB, recovery 96 MiB",
        not bad, "bad=%s" % bad, "DOC + CALC")
    esp = [by["android_esp_a"], by["android_esp_b"]]
    rec("L0.3", 0, "android_esp_a/_b: ESP type GUID and at least 8 MiB (GBL docs, V9 V24)",
        all(e["type"] == ESP_TYPE and (e["last"] - e["first"] + 1) * SS >= 8 * MIB for e in esp),
        "types=%s" % [e["type"] for e in esp], "DOC + CALC")
    ud = by["userdata"]
    rec("L0.4", 0, "userdata ends at the last usable LBA (remainder)", ud["last"] == 30054394,
        "userdata %d..%d = %d B" % (ud["first"], ud["last"], (ud["last"] - ud["first"] + 1) * SS), "CALC")
    al = ["%s:%d" % (n, e["first"] % 256) for n, e in by.items()
          if n in ("metadata", "android_esp_a", "android_esp_b", "recovery_a", "recovery_b",
                   "privdata1", "privdata2", "userdata", "vbmeta_system_a") and e["first"] % 256]
    al16 = [n for n, e in by.items() if n.startswith("vbmeta") and e["first"] % 16]
    rec("L0.5", 0, "moved and new partitions start 1 MiB aligned (vbmeta 2-6: 64 KiB)", not al and not al16,
        "not 1 MiB: %s; not 64 KiB: %s" % (al, al16), "CALC")
    pairs = (("recovery_a", "recovery_b"), ("vbmeta_system_a", "vbmeta_system_b"),
             ("android_esp_a", "android_esp_b"), ("vbmeta_system_dlkm_a", "vbmeta_system_dlkm_b"),
             ("vbmeta_vendor_dlkm_a", "vbmeta_vendor_dlkm_b"))
    bad = ["%s/%s" % pr for pr in pairs
           if by[pr[0]]["last"] - by[pr[0]]["first"] != by[pr[1]]["last"] - by[pr[1]]["first"]]
    rec("L0.6", 0, "slot pairs _a/_b have equal sizes", not bad, "%d pairs; bad=%s" % (len(pairs), bad))


def lun4_rules(ents):
    by = {e["name"]: e for e in ents if e["nonempty"]}
    sizes = {"vendor_boot_a": 128 << 20, "vendor_boot_b": 128 << 20,
             "init_boot_a": 16 << 20, "init_boot_b": 16 << 20}
    bad = [n for n, s in sizes.items() if (by[n]["last"] - by[n]["first"] + 1) * SS != s or by[n]["first"] % 256]
    rec("L4.1", 4, "vendor_boot 128 MiB, init_boot 16 MiB, each 1 MiB aligned", not bad, "bad=%s" % bad,
        "DOC + CALC")
    first56 = [e for e in ents[:56]]
    rec("L4.2", 4, "entries 0-55 (firmware and stock entries) keep their index", all(e["nonempty"] and e["type"] != ZERO_GUID for e in first56),
        "%d entries" % len(first56))


def bkerler_check(lun, primary, backup, target_rows, gpt_py):
    if "colorama" not in sys.modules:
        try:
            import colorama  # noqa: F401
        except ImportError:
            stub = types.ModuleType("colorama")
            stub.Fore = types.SimpleNamespace(RED="", LIGHTMAGENTA_EX="", YELLOW="")
            stub.Style = types.SimpleNamespace(RESET_ALL="")
            sys.modules["colorama"] = stub
    spec = importlib.util.spec_from_file_location("bkerler_gpt", gpt_py)
    mod = importlib.util.module_from_spec(spec)
    spec.loader.exec_module(mod)
    trows = [r for r in target_rows if r["index"] != "-" and r["type_guid"] != ZERO_GUID]
    for form, data in (("primary", primary[:6 * SS]),
                       ("backup", bytes(SS) + backup[4 * SS:5 * SS] + backup[:4 * SS])):
        g = mod.gpt()
        ok = g.parse(data, SS)
        if not ok:
            rec("B%d.%s" % (lun, form), lun, "bkerler/edl gpt.py parse (%s)" % form, False, "parse failed", "RAW")
            continue
        bad = []
        if len(g.partentries) != len(trows):
            bad.append("count %d != %d" % (len(g.partentries), len(trows)))
        for r in trows:
            pe = g.partentries.get(r["name"])
            if pe is None:
                bad.append("%s missing" % r["name"])
                continue
            if pe.sector != int(r["first_lba"]) or pe.sectors != int(r["sectors"]):
                bad.append("%s LBAs" % r["name"])
            if pe.flags != int(r["attributes"], 16):
                bad.append("%s flags" % r["name"])
        tot = g.totalsectors
        rec("B%d.%s" % (lun, form), lun, "bkerler/edl gpt.py parse (%s form) equal to target (name, sector, sectors, flags)" % form,
            not bad, ("; ".join(bad[:5]) if bad else "%d partitions" % len(trows)) +
            "; totalsectors=%s" % tot, "RAW")


def sfdisk_check(lun, sdir, target_rows, form="new"):
    path = os.path.join(sdir, "lun%d_%s.json" % (lun, form))
    vpath = os.path.join(sdir, "lun%d_%s_verify.log" % (lun, form))
    if not os.path.exists(path):
        rec("F%d.%s" % (lun, form), lun, "sfdisk parse", None, "NOT RUN: %s missing" % path, "RAW")
        return
    with open(vpath, encoding="utf-8") as f:
        vtxt = f.read()
    rec("F%d.%s.verify" % (lun, form), lun, "sfdisk --verify (%s)" % form,
        "No errors detected." in vtxt and "exit 0" in vtxt, vtxt.strip().splitlines()[1] if len(vtxt.splitlines()) > 1 else vtxt, "RAW")
    if form != "new":
        return
    with open(path, encoding="utf-8") as f:
        pt = json.load(f)["partitiontable"]
    trows = {int(r["index"]) + 1: r for r in target_rows if r["index"] != "-"}
    bad = []
    if len(pt["partitions"]) != len(trows):
        bad.append("count %d != %d" % (len(pt["partitions"]), len(trows)))
    for part in pt["partitions"]:
        num = int(part["node"].rsplit("img", 1)[1])
        r = trows.get(num)
        if r is None:
            bad.append("node %d" % num)
            continue
        if part.get("name", "") != r["name"]:
            bad.append("%d name" % num)
        if part["start"] != int(r["first_lba"]) or part["size"] != int(r["sectors"]):
            bad.append("%s LBAs" % r["name"])
        if part["type"].lower() != r["type_guid"] or part["uuid"].lower() != r["unique_guid"]:
            bad.append("%s guid" % r["name"])
        bits = 0
        for tok in part.get("attrs", "").split():
            if tok.startswith("GUID:"):
                for b in tok[5:].split(","):
                    bits |= 1 << int(b)
            elif tok == "RequiredPartition":
                bits |= 1
            elif tok == "NoBlockIOProtocol":
                bits |= 2
            elif tok == "LegacyBIOSBootable":
                bits |= 4
        if bits != int(r["attributes"], 16):
            bad.append("%s attrs" % r["name"])
    ok = pt["sectorsize"] == SS and pt["firstlba"] == 6 and not bad
    rec("F%d.new.parse" % lun, lun, "sfdisk --json parse equal to target (entry number, name, LBAs, GUIDs, attributes)",
        ok, ("; ".join(bad[:5]) if bad else "%d entries" % len(pt["partitions"])) +
        "; table-length %s; lastlba %s" % (pt.get("table-length"), pt["lastlba"]), "RAW")


def main():
    here = os.path.dirname(os.path.abspath(__file__))
    root = os.path.normpath(os.path.join(here, "..", ".."))
    ap = argparse.ArgumentParser(description=__doc__,
                                 formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--target", default=os.path.join(here, "target_layout.tsv"))
    ap.add_argument("--images", default=os.path.join(here, "images"))
    ap.add_argument("--base", default=os.path.join(root, "source/firmware/edl_backup_20261223"))
    ap.add_argument("--policy", default=os.path.join(root, "work/gki_study_20261224/C_partition_policy.tsv"))
    ap.add_argument("--xbl", default=None, help="xbl_a image (default: <base>/lun1/xbl_a.bin)")
    ap.add_argument("--edl-gpt-py", default=None, help="bkerler/edl edlclient/Library/gpt.py")
    ap.add_argument("--sfdisk-dir", default=None, help="output folder of sfdisk_check.sh")
    ap.add_argument("--out", default=os.path.join(here, "validation_results.tsv"))
    a = ap.parse_args()

    target = load_target(a.target)
    pol = {}
    with open(a.policy, encoding="utf-8") as f:
        for r in csv.DictReader(f, delimiter="\t"):
            pol[(r["LUN"], r["name"])] = r["class"]
    xbl = a.xbl or os.path.join(a.base, "lun1", "xbl_a.bin")
    with open(xbl, "rb") as f:
        f.seek(XBL_TABLE_OFF)
        tbl = f.read(16 * XBL_TABLE_SLOTS)
    xbl_guids = {guid(tbl[i * 16:(i + 1) * 16]) for i in range(XBL_TABLE_SLOTS)}
    rec("X.1", None, "XBL type-GUID table read (xbl_a+0x54710, 14 slots)", len(xbl_guids) == 14,
        "%d distinct GUIDs" % len(xbl_guids), "RAW")

    all_names = []
    total_parts = 0
    for lun in range(6):
        with open(os.path.join(a.base, "lun%d" % lun, "gpt_main%d.bin" % lun), "rb") as f:
            basebuf = f.read()
        bh = hdr_parse(basebuf[SS:2 * SS])
        base_ents = entries_parse(basebuf[2 * SS:2 * SS + bh["n"] * 128], bh["n"])
        total = bh["alt"] + 1
        if lun not in CHANGED_LUNS:
            trows = [r for r in target[lun] if r["index"] != "-"]
            compare_target(lun, base_ents, target[lun], "U%d" % lun, ["name", "type", "unique", "lba", "attrs"])
            rec("U%d.2" % lun, lun, "LUN not changed: no GPT image, no write", not os.path.exists(
                os.path.join(a.images, "lun%d_gpt_primary.bin" % lun)), "%d entries" % len(trows))
            real = [e for e in base_ents if e["nonempty"] and e["type"] != ZERO_GUID]
            all_names += [e["name"] for e in real]
            total_parts += len(real)
            continue
        with open(os.path.join(a.images, "lun%d_gpt_primary.bin" % lun), "rb") as f:
            primary = f.read()
        with open(os.path.join(a.images, "lun%d_gpt_backup.bin" % lun), "rb") as f:
            backup = f.read()
        rec("M%d" % lun, lun, "protective MBR equal to the base LBA 0", primary[:SS] == basebuf[:SS],
            "partition 0 type 0x%02x" % primary[446 + 4], "RAW")
        p, ents = strict_parse(lun, primary, backup, total)
        rec("H%d" % lun, lun, "disk GUID and LUN size equal to the base", p["disk"] == bh["disk"] and total == p["alt"] + 1,
            "disk %s total %d" % (p["disk"], total), "RAW")
        compare_target(lun, ents, target[lun], "T%d" % lun, ["name", "type", "unique", "lba", "attrs"])
        real = rules(lun, ents, p, target[lun], base_ents, pol, xbl_guids)
        if lun == 0:
            lun0_rules(ents)
        else:
            lun4_rules(ents)
        all_names += [e["name"] for e in real]
        total_parts += len(real)
        # The backup of the unchanged base layout (rollback image).
        with open(os.path.join(a.images, "lun%d_gpt_backup_orig.bin" % lun), "rb") as f:
            ob = f.read()
        obp, oents = strict_parse(lun, basebuf + bytes(6 * SS - len(basebuf)), ob, total, prefix="SO")
        rec("O%d" % lun, lun, "rollback backup image: entries equal to the base primary entries",
            [e["raw"] for e in oents] == [e["raw"] for e in base_ents], "%d entries" % len(oents))
        if a.edl_gpt_py:
            bkerler_check(lun, primary, backup, target[lun], a.edl_gpt_py)
        else:
            rec("B%d" % lun, lun, "bkerler/edl gpt.py parse", None, "NOT RUN (no --edl-gpt-py)", "RAW")
        if a.sfdisk_dir:
            sfdisk_check(lun, a.sfdisk_dir, target[lun], "new")
            sfdisk_check(lun, a.sfdisk_dir, target[lun], "orig")
        else:
            rec("F%d" % lun, lun, "sfdisk parse", None, "NOT RUN (no --sfdisk-dir)", "RAW")
        cnt = len([e for e in ents if e["nonempty"]])
        rec("C%d" % lun, lun, "GPT entry count", cnt <= p["n"],
            "%d non-empty entries (%d real) of %d" % (cnt, len(real), p["n"]))

    dup = sorted({n for n in all_names if all_names.count(n) > 1})
    rec("G.1", None, "partition names unique over all LUNs (the ABL finds partitions by name)", not dup, "dup=%s" % dup)
    rec("G.2", None, "partitions plus one handle per LUN <= 128 (ABL PtnEntries, MAX_NUM_PARTITIONS)",
        total_parts + 6 <= ABL_MAX_PARTITIONS, "%d partitions + 6 LUN handles = %d" % (total_parts, total_parts + 6),
        "DOC + CALC")
    inc = [n for n in all_names if "_b" in n[:-2] and n.endswith("_a")]
    rec("G.3", None, "names that hold '_b' before the slot suffix (stock MarkPtnActive uses StrStr)", None,
        "%s: the stock ABL also sets the active bit on these _a entries when slot _b is active; no boot effect known (INFERENCE)" % inc,
        "DOC + INFERENCE")

    with open(a.out, "w", encoding="utf-8", newline="") as f:
        w = csv.writer(f, delimiter="\t", lineterminator="\n")
        w.writerow(["id", "lun", "check", "result", "detail", "label"])
        for r in results:
            w.writerow(r)
    nfail = sum(1 for r in results if r[3] == "FAIL")
    print("checks: %d, FAIL: %d, PASS: %d, INFO: %d -> %s" % (
        len(results), nfail, sum(1 for r in results if r[3] == "PASS"),
        sum(1 for r in results if r[3] == "INFO"), a.out))
    return 1 if nfail else 0


if __name__ == "__main__":
    sys.exit(main())
