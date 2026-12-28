#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-2.0-only
"""GPT layout tool for the GT6 D67 target layout (boot/gpt_layout).

This tool works on files only. It never opens a device and never runs edl.

Commands:
  layout   Compute the D67 target layout from the base GPT dumps and write
           target_layout.tsv (all six LUNs, one row per GPT entry, plus
           rows for free space).
  build    Read target_layout.tsv and the base GPT dumps and write the new
           primary GPT (LBA 0-5) and backup GPT (LBA total-5 .. total-1)
           of each changed LUN, plus the backup GPT of the unchanged base
           layout (the EDL dump has no backup header, V9 claim 9a).
  show     Parse GPT image files (primary or backup form) and print them.

GPT form (4096-byte sectors), as the stock ABL reads and writes it
(work/work_abl/ll_decomp.c:24522-24528, 24758-24762: entry area
0x4000 / block size = 4 blocks, backup at CardSizeSec - 5):
  primary: LBA 0 protective MBR, LBA 1 header, LBA 2-5 entry area
  backup:  LBA total-5 .. total-2 entry area, LBA total-1 header
"""
import argparse
import csv
import os
import struct
import sys
import uuid
import zlib

SS = 4096                       # UFS logical block size (printgpt_lun0.txt:48)
ENTRY_AREA_BYTES = 0x4000       # stock ABL MAX_PARTITION_ENTRIES_SZ
ENTRY_AREA_SECTORS = ENTRY_AREA_BYTES // SS
HEAD_SECTORS = 2 + ENTRY_AREA_SECTORS   # MBR + header + entry area = 6
TAIL_SECTORS = ENTRY_AREA_SECTORS + 1   # entry area + header = 5
ENTRY_SIZE = 128
HDR_SIZE = 92
MIB_LBAS = (1 << 20) // SS      # 256 LBAs = 1 MiB

ESP_TYPE = "c12a7328-f81f-11d2-ba4b-00a0c93ec93b"
LINUX_FS_TYPE = "0fc63daf-8483-4772-8e79-3d69d8477de4"
UUID_NS = uuid.NAMESPACE_URL
UUID_PREFIX = "urn:gt6-kernel:gpt-d67"

KIB = 1 << 10
MIB = 1 << 20
GIB = 1 << 30

# D67 target (work/gki_study_20261224/G_lun0_map.tsv rows 1-18, corrected
# by V9_verify.tsv V29-V33). Each item: (name, size in bytes or None = keep
# the base size or "rest" = up to the last usable LBA, start alignment in
# LBAs). Items are in disk order.
PLAN = {
    0: {
        "keep_prefix": ["ssd", "persist", "misc", "keystore", "frp"],
        "disk_order": [
            ("super", 24 * GIB, MIB_LBAS),
            ("metadata", 64 * MIB, MIB_LBAS),
            ("vbmeta_system_a", 64 * KIB, MIB_LBAS),
            ("vbmeta_system_b", 64 * KIB, 16),
            ("vbmeta_system_dlkm_a", 64 * KIB, 16),
            ("vbmeta_system_dlkm_b", 64 * KIB, 16),
            ("vbmeta_vendor_dlkm_a", 64 * KIB, 16),
            ("vbmeta_vendor_dlkm_b", 64 * KIB, 16),
            ("android_esp_a", 16 * MIB, MIB_LBAS),
            ("android_esp_b", 16 * MIB, MIB_LBAS),
            ("recovery_a", None, MIB_LBAS),
            ("recovery_b", None, MIB_LBAS),
            ("privdata1", None, MIB_LBAS),
            ("privdata2", None, MIB_LBAS),
            ("userdata", "rest", MIB_LBAS),
        ],
        # New entries are appended after the base entries, in this order.
        "new": [
            ("vbmeta_system_dlkm_a", LINUX_FS_TYPE),
            ("vbmeta_system_dlkm_b", LINUX_FS_TYPE),
            ("vbmeta_vendor_dlkm_a", LINUX_FS_TYPE),
            ("vbmeta_vendor_dlkm_b", LINUX_FS_TYPE),
            ("android_esp_a", ESP_TYPE),
            ("android_esp_b", ESP_TYPE),
        ],
    },
    4: {
        "keep_prefix": None,    # all base entries stay
        "disk_order": [
            ("vendor_boot_a", 128 * MIB, MIB_LBAS),
            ("vendor_boot_b", 128 * MIB, MIB_LBAS),
            ("init_boot_a", 16 * MIB, MIB_LBAS),
            ("init_boot_b", 16 * MIB, MIB_LBAS),
        ],
        "new": [
            ("vendor_boot_a", LINUX_FS_TYPE),
            ("vendor_boot_b", LINUX_FS_TYPE),
            ("init_boot_a", LINUX_FS_TYPE),
            ("init_boot_b", LINUX_FS_TYPE),
        ],
        # The stock zero-type placeholder "last_parti" (Qualcomm ptool style,
        # last entry of LUN1-LUN5) stays the last entry and covers the free
        # space after the new partitions.
        "placeholder": "last_parti",
    },
}

# Content of each changed or new partition after the procedure (prose cell).
CONTENT = {
    "super": "stock super bytes (6 GiB) from the pre-change EDL backup at offset 0; the tail is not written",
    "metadata": "new empty ext4 (64 MiB) made by bench_host.py images",
    "vbmeta_system_a": "bytes from the pre-change EDL backup",
    "vbmeta_system_b": "bytes from the pre-change EDL backup",
    "vbmeta_system_dlkm_a": "zero (no image yet)",
    "vbmeta_system_dlkm_b": "zero (no image yet)",
    "vbmeta_vendor_dlkm_a": "zero (no image yet)",
    "vbmeta_vendor_dlkm_b": "zero (no image yet)",
    "android_esp_a": "zero; the FAT image comes with the GBL install (open_items.tsv O07)",
    "android_esp_b": "zero; the FAT image comes with the GBL install (open_items.tsv O07)",
    "recovery_a": "bytes from the pre-change EDL backup (TWRP v5 prefix)",
    "recovery_b": "bytes from the pre-change EDL backup (TWRP v5 prefix)",
    "privdata1": "bytes from the pre-change EDL backup",
    "privdata2": "bytes from the pre-change EDL backup",
    "userdata": "first 1 MiB zero, so that stock fs_mgr formats it (formattable flag)",
    "vendor_boot_a": "zero (no image yet)",
    "vendor_boot_b": "zero (no image yet)",
    "init_boot_a": "zero (no image yet)",
    "init_boot_b": "zero (no image yet)",
    "last_parti": "not written; zero type GUID, thus UEFI, Linux, the ABL and edl do not use it as a partition",
}

BASIS = {
    "super": "G_lun0_map.tsv row 3; super alignment MUST (V9 V18); D67 sizes",
    "metadata": "G_lun0_map.tsv row 4; G_google_layout.tsv row metadata partition",
    "vbmeta_system_a": "G_lun0_map.tsv row 5",
    "vbmeta_system_b": "G_lun0_map.tsv row 5",
    "vbmeta_system_dlkm_a": "G_lun0_map.tsv row 5; Cuttlefish 1:1 (G_google_layout.tsv row vbmeta_system_dlkm)",
    "vbmeta_system_dlkm_b": "G_lun0_map.tsv row 5",
    "vbmeta_vendor_dlkm_a": "G_lun0_map.tsv row 5",
    "vbmeta_vendor_dlkm_b": "G_lun0_map.tsv row 5",
    "android_esp_a": "G_lun0_map.tsv row 6; GBL docs: FAT, >= 8 MB, ESP type GUID (V9 V24); D54 decision GBL",
    "android_esp_b": "G_lun0_map.tsv row 7",
    "recovery_a": "G_lun0_map.tsv row 8; D67 development phase (temporary exception, TWRP)",
    "recovery_b": "G_lun0_map.tsv row 9; D22, D67 development phase",
    "privdata1": "G_lun0_map.tsv row 10; D60 (move with a restore from the backup)",
    "privdata2": "G_lun0_map.tsv row 11; D60; name kept (ABL and XBL use the name)",
    "userdata": "G_lun0_map.tsv row 12 (remainder of LUN0)",
    "vendor_boot_a": "G_lun0_map.tsv row 14",
    "vendor_boot_b": "G_lun0_map.tsv row 15",
    "init_boot_a": "G_lun0_map.tsv row 16",
    "init_boot_b": "G_lun0_map.tsv row 17",
    "last_parti": "stock placeholder entry (LUN1-LUN5 have one as the last entry); kept as the last entry over the free remainder",
}

TSV_COLUMNS = [
    "lun", "index", "name", "type_guid", "unique_guid", "first_lba",
    "last_lba", "sectors", "size_bytes", "size", "attributes",
    "start_align", "change", "old_index", "old_first_lba", "old_last_lba",
    "policy_class", "content_after_change", "basis", "label",
]


def die(msg):
    print("gpt_tool: error: " + msg, file=sys.stderr)
    sys.exit(1)


def human(nbytes):
    for unit, size in (("GiB", GIB), ("MiB", MIB), ("KiB", KIB)):
        if nbytes >= size:
            val = nbytes / size
            if abs(val - round(val)) < 1e-9:
                return "%d %s" % (round(val), unit)
            return "%.2f %s" % (val, unit)
    return "%d B" % nbytes


def align_text(lba):
    if lba == 0:
        return "-"
    for name, lbas in (("1 MiB", MIB_LBAS), ("64 KiB", 16), ("4 KiB", 1)):
        if lba % lbas == 0:
            return name
    return "4 KiB"


def guid_str(raw):
    return str(uuid.UUID(bytes_le=bytes(raw)))


def guid_raw(text):
    return uuid.UUID(text).bytes_le


def new_unique_guid(lun, name):
    return str(uuid.uuid5(UUID_NS, "%s:lun%d:%s" % (UUID_PREFIX, lun, name)))


class Header:
    """GPT header fields (UEFI 2.x, 92 bytes)."""

    FMT = "<8sIIIIQQQQ16sQIII"

    def __init__(self, raw):
        if len(raw) < HDR_SIZE:
            die("short GPT header")
        (self.sig, self.rev, self.hsize, self.hcrc, self.reserved,
         self.my_lba, self.alt_lba, self.first_usable, self.last_usable,
         self.disk_guid, self.entries_lba, self.n_entries, self.entry_size,
         self.entries_crc) = struct.unpack(self.FMT, raw[:HDR_SIZE])
        self.raw = bytes(raw[:HDR_SIZE])

    def crc_ok(self):
        tmp = bytearray(self.raw[:self.hsize])
        tmp[16:20] = b"\0\0\0\0"
        return zlib.crc32(bytes(tmp)) == self.hcrc

    def pack(self):
        body = struct.pack(self.FMT, self.sig, self.rev, self.hsize, 0,
                           self.reserved, self.my_lba, self.alt_lba,
                           self.first_usable, self.last_usable,
                           self.disk_guid, self.entries_lba, self.n_entries,
                           self.entry_size, self.entries_crc)
        crc = zlib.crc32(body)
        return body[:16] + struct.pack("<I", crc) + body[20:]


class Entry:
    def __init__(self, raw):
        self.raw = bytes(raw)
        self.type_guid = guid_str(raw[0:16])
        self.unique_guid = guid_str(raw[16:32])
        self.first, self.last, self.attrs = struct.unpack("<QQQ", raw[32:56])
        self.name = raw[56:128].decode("utf-16le").split("\0")[0]

    @property
    def used(self):
        """A real partition: the type GUID is not zero (UEFI 2.x 5.3.3)."""
        return any(self.raw[0:16])

    @property
    def nonempty(self):
        """Any non-zero byte (real partition or zero-type placeholder)."""
        return any(self.raw)

    @staticmethod
    def pack(type_guid, unique_guid, first, last, attrs, name):
        enc = name.encode("utf-16le")
        if len(enc) > 72:
            die("name too long: " + name)
        return (guid_raw(type_guid) + guid_raw(unique_guid) +
                struct.pack("<QQQ", first, last, attrs) +
                enc + b"\0" * (72 - len(enc)))


def parse_primary(buf):
    """Parse a primary GPT dump (LBA 0 ...). Return (mbr, header, entries)."""
    if len(buf) < 3 * SS:
        die("primary GPT dump shorter than 3 sectors")
    hdr = Header(buf[SS:SS + HDR_SIZE])
    if hdr.sig != b"EFI PART" or not hdr.crc_ok():
        die("primary GPT header signature or CRC is not valid")
    if hdr.my_lba != 1 or hdr.entries_lba != 2 or hdr.entry_size != ENTRY_SIZE:
        die("primary GPT header has an unexpected location field")
    area = buf[2 * SS:2 * SS + hdr.n_entries * ENTRY_SIZE]
    if len(area) != hdr.n_entries * ENTRY_SIZE:
        die("primary GPT dump does not hold the full entry array")
    if zlib.crc32(area) != hdr.entries_crc:
        die("primary GPT entry array CRC is not valid")
    entries = [Entry(area[i * ENTRY_SIZE:(i + 1) * ENTRY_SIZE])
               for i in range(hdr.n_entries)]
    return buf[:SS], hdr, entries


def parse_backup(buf):
    """Parse a backup GPT image (entry area then header). Return (hdr, entries)."""
    if len(buf) != TAIL_SECTORS * SS:
        die("backup GPT image is not %d sectors" % TAIL_SECTORS)
    hdr = Header(buf[ENTRY_AREA_SECTORS * SS:ENTRY_AREA_SECTORS * SS + HDR_SIZE])
    if hdr.sig != b"EFI PART" or not hdr.crc_ok():
        die("backup GPT header signature or CRC is not valid")
    area = buf[:hdr.n_entries * ENTRY_SIZE]
    if zlib.crc32(area) != hdr.entries_crc:
        die("backup GPT entry array CRC is not valid")
    entries = [Entry(area[i * ENTRY_SIZE:(i + 1) * ENTRY_SIZE])
               for i in range(hdr.n_entries)]
    return hdr, entries


def load_base(base_dir, lun):
    path = os.path.join(base_dir, "lun%d" % lun, "gpt_main%d.bin" % lun)
    with open(path, "rb") as f:
        buf = f.read()
    mbr, hdr, entries = parse_primary(buf)
    total = hdr.alt_lba + 1
    if hdr.first_usable != HEAD_SECTORS or hdr.last_usable != total - HEAD_SECTORS:
        die("LUN%d: base header usable range is not 6 .. total-6" % lun)
    if hdr.n_entries * ENTRY_SIZE > ENTRY_AREA_BYTES:
        die("LUN%d: entry array larger than the stock ABL entry area" % lun)
    return path, mbr, hdr, entries, total


def load_policy(path):
    pol = {}
    with open(path, encoding="utf-8") as f:
        for row in csv.DictReader(f, delimiter="\t"):
            pol[(row["LUN"], row["name"])] = row["class"]
    return pol


def base_entries(lun, entries):
    """Return the non-empty base entries in index order and check the order:
    real partitions from index 0 with no hole, then zero-type placeholders."""
    nonempty = [e for e in entries if e.nonempty]
    if any(e.nonempty for e in entries[len(nonempty):]):
        die("LUN%d: base entry array has a hole" % lun)
    nreal = sum(1 for e in nonempty if e.used)
    if any(not e.used for e in nonempty[:nreal]):
        die("LUN%d: a zero-type entry is between real entries" % lun)
    return nonempty, nreal


def plan_lun(lun, hdr, entries, total):
    """Return the list of target rows (dicts) for LUN `lun`."""
    nonempty, nreal = base_entries(lun, entries)
    rows = {}
    for i, e in enumerate(nonempty):
        rows[i] = dict(index=i, old_index=i, name=e.name, type_guid=e.type_guid,
                       unique_guid=e.unique_guid, first=e.first, last=e.last,
                       attrs=e.attrs, change="UNCHANGED", old=(e.first, e.last))
    plan = PLAN.get(lun)
    if plan is None:
        return [rows[i] for i in sorted(rows)]

    by_name = {e.name: i for i, e in enumerate(nonempty)}
    placeholder = plan.get("placeholder")
    if nreal != len(nonempty) and placeholder is None:
        die("LUN%d: base has a placeholder entry but the plan has none" % lun)
    if placeholder is not None:
        if nonempty[-1].name != placeholder or nonempty[-1].used:
            die("LUN%d: base placeholder %s is not the last entry" % (lun, placeholder))
        ph_row = rows.pop(by_name[placeholder])
    idx = nreal
    for name, tguid in plan["new"]:
        if name in by_name:
            die("LUN%d: new entry %s exists in the base" % (lun, name))
        rows[idx] = dict(index=idx, old_index=None, name=name, type_guid=tguid,
                         unique_guid=new_unique_guid(lun, name), first=0,
                         last=0, attrs=0, change="NEW", old=None)
        by_name[name] = idx
        idx += 1
    if placeholder is not None:
        ph_row["index"] = idx
        rows[idx] = ph_row
        by_name[placeholder] = idx
        idx += 1
    if idx > hdr.n_entries:
        die("LUN%d: %d entries do not fit in %d" % (lun, idx, hdr.n_entries))

    real_used = [e for e in nonempty if e.used]
    if plan["keep_prefix"] is not None:
        cursor = max(nonempty[by_name[n]].last for n in plan["keep_prefix"]) + 1
    else:
        cursor = max(e.last for e in real_used) + 1
    order = list(plan["disk_order"])
    if placeholder is not None:
        order.append((placeholder, "rest", 1))
    for name, size, align in order:
        row = rows[by_name[name]]
        if cursor % align:
            cursor += align - cursor % align
        if size is None:
            nsec = row["last"] - row["first"] + 1
        elif size == "rest":
            nsec = hdr.last_usable - cursor + 1
        else:
            if size % SS:
                die("size of %s is not a sector multiple" % name)
            nsec = size // SS
        first, last = cursor, cursor + nsec - 1
        if row["change"] != "NEW":
            old_n = row["last"] - row["first"] + 1
            if (first, last) == (row["first"], row["last"]):
                change = "UNCHANGED"
            elif nsec == old_n:
                change = "MOVED"
            elif first == row["first"]:
                change = "RESIZED"
            else:
                change = "MOVED+RESIZED"
            row["change"] = change
        row["first"], row["last"] = first, last
        cursor = last + 1
    if cursor - 1 > hdr.last_usable:
        die("LUN%d: layout ends after the last usable LBA" % lun)
    return [rows[i] for i in sorted(rows)]


def free_rows(lun, rows, hdr):
    spans = sorted((r["first"], r["last"]) for r in rows
                   if r["type_guid"] != "00000000-0000-0000-0000-000000000000")
    out = []
    cur = hdr.first_usable
    for first, last in spans:
        if first > cur:
            out.append((cur, first - 1))
        cur = max(cur, last + 1)
    if cur <= hdr.last_usable:
        out.append((cur, hdr.last_usable))
    return out


def cmd_layout(args):
    pol = load_policy(args.policy)
    out_rows = []
    for lun in range(6):
        _, _, hdr, entries, total = load_base(args.base, lun)
        rows = plan_lun(lun, hdr, entries, total)
        lunname = "LUN%d" % lun
        for r in rows:
            nsec = r["last"] - r["first"] + 1
            cls = pol.get((lunname, r["name"]), "-")
            if r["change"] == "NEW":
                cls = "NEW (D67)"
            elif r["type_guid"] == "00000000-0000-0000-0000-000000000000":
                cls = "PLACEHOLDER (zero type GUID)"
            content = CONTENT.get(r["name"], "unchanged")
            if r["change"] == "UNCHANGED" and r["name"] not in CONTENT:
                content = "unchanged (not written)"
            basis = BASIS.get(r["name"], "base GPT entry kept (C_target_layout.tsv; C_partition_policy.tsv)")
            label = "CALC" if r["change"] != "UNCHANGED" else "RAW"
            out_rows.append({
                "lun": lun, "index": r["index"], "name": r["name"],
                "type_guid": r["type_guid"], "unique_guid": r["unique_guid"],
                "first_lba": r["first"], "last_lba": r["last"],
                "sectors": nsec, "size_bytes": nsec * SS,
                "size": human(nsec * SS),
                "attributes": "0x%016x" % r["attrs"],
                "start_align": align_text(r["first"]),
                "change": r["change"],
                "old_index": "-" if r["old_index"] is None else r["old_index"],
                "old_first_lba": r["old"][0] if r["old"] else "-",
                "old_last_lba": r["old"][1] if r["old"] else "-",
                "policy_class": cls, "content_after_change": content,
                "basis": basis, "label": label,
            })
        for first, last in free_rows(lun, rows, hdr):
            nsec = last - first + 1
            out_rows.append({
                "lun": lun, "index": "-", "name": "(free)", "type_guid": "-",
                "unique_guid": "-", "first_lba": first, "last_lba": last,
                "sectors": nsec, "size_bytes": nsec * SS, "size": human(nsec * SS),
                "attributes": "-", "start_align": align_text(first),
                "change": "FREE", "old_index": "-", "old_first_lba": "-", "old_last_lba": "-",
                "policy_class": "-", "content_after_change": "not in a partition",
                "basis": "gap between real partitions (a zero-type placeholder does not occupy space)",
                "label": "CALC",
            })
    out_rows.sort(key=lambda r: (r["lun"], int(r["first_lba"]), r["index"] == "-"))
    with open(args.out, "w", encoding="utf-8", newline="") as f:
        w = csv.DictWriter(f, fieldnames=TSV_COLUMNS, delimiter="\t",
                           lineterminator="\n")
        w.writeheader()
        for r in out_rows:
            w.writerow(r)
    print("wrote %s (%d rows)" % (args.out, len(out_rows)))


def read_target(path):
    luns = {}
    with open(path, encoding="utf-8") as f:
        for row in csv.DictReader(f, delimiter="\t"):
            if row["index"] == "-":
                continue
            luns.setdefault(int(row["lun"]), []).append(row)
    return luns


def build_lun(lun, mbr, hdr, entries, rows, total, allow_attr_drift):
    """Return (primary_bytes, backup_bytes, notes) for one LUN."""
    notes = []
    nonempty, _ = base_entries(lun, entries)
    base = {e.name: (i, e) for i, e in enumerate(nonempty)}
    rows = sorted(rows, key=lambda r: int(r["index"]))
    if [int(r["index"]) for r in rows] != list(range(len(rows))):
        die("LUN%d: target indexes are not 0..n-1 (a hole)" % lun)
    if len(rows) > hdr.n_entries:
        die("LUN%d: too many entries" % lun)
    seen_placeholder = False
    area = bytearray(hdr.n_entries * ENTRY_SIZE)
    for r in rows:
        i = int(r["index"])
        first, last = int(r["first_lba"]), int(r["last_lba"])
        attrs = int(r["attributes"], 16)
        zero_type = r["type_guid"] == "00000000-0000-0000-0000-000000000000"
        if zero_type:
            seen_placeholder = True
        elif seen_placeholder:
            die("LUN%d: a real entry follows a zero-type placeholder" % lun)
        if r["change"] == "NEW":
            if r["name"] in base:
                die("LUN%d: NEW entry %s exists in the base" % (lun, r["name"]))
            raw = Entry.pack(r["type_guid"], r["unique_guid"], first, last, attrs, r["name"])
            area[i * ENTRY_SIZE:(i + 1) * ENTRY_SIZE] = raw
            continue
        if r["name"] not in base:
            die("LUN%d: %s is not NEW but not in the base" % (lun, r["name"]))
        bi, b = base[r["name"]]
        if (b.type_guid, b.unique_guid) != (r["type_guid"], r["unique_guid"]):
            die("LUN%d %s: GUID differs from the base" % (lun, b.name))
        if bi != i and not zero_type:
            die("LUN%d %s: a real base entry changes its index" % (lun, b.name))
        if b.attrs != attrs:
            if not allow_attr_drift:
                die("LUN%d %s: attributes differ from the base (0x%016x)" % (lun, b.name, b.attrs))
            notes.append("LUN%d %s: attributes taken from the base 0x%016x (target %s)"
                         % (lun, b.name, b.attrs, r["attributes"]))
        if r["change"] == "UNCHANGED" and (b.first, b.last) != (first, last):
            die("LUN%d %s: UNCHANGED row has other LBAs than the base" % (lun, b.name))
        # A kept or moved entry keeps every base byte except the two LBAs.
        raw = b.raw[:32] + struct.pack("<QQ", first, last) + b.raw[48:]
        area[i * ENTRY_SIZE:(i + 1) * ENTRY_SIZE] = raw
    area = bytes(area)
    crc = zlib.crc32(area)
    pad = b"\0" * (ENTRY_AREA_BYTES - len(area))

    ph = Header(hdr.raw)
    ph.my_lba, ph.alt_lba, ph.entries_lba = 1, total - 1, 2
    ph.entries_crc = crc
    bh = Header(hdr.raw)
    bh.my_lba, bh.alt_lba, bh.entries_lba = total - 1, 1, total - TAIL_SECTORS
    bh.entries_crc = crc

    def hsec(h):
        return h.pack() + b"\0" * (SS - HDR_SIZE)

    primary = bytes(mbr) + hsec(ph) + area + pad
    backup = area + pad + hsec(bh)
    assert len(primary) == HEAD_SECTORS * SS and len(backup) == TAIL_SECTORS * SS
    return primary, backup, notes


def cmd_build(args):
    target = read_target(args.target)
    os.makedirs(args.out_dir, exist_ok=True)
    for lun in sorted(target):
        _, mbr, hdr, entries, total = load_base(args.base, lun)
        rows = target[lun]
        if all(r["change"] == "UNCHANGED" for r in rows):
            continue
        primary, backup, notes = build_lun(lun, mbr, hdr, entries, rows, total,
                                           args.allow_attr_drift)
        for n in notes:
            print("note: " + n)
        base_rows = []
        for i, e in enumerate(x for x in entries if x.nonempty):
            base_rows.append({"index": i, "name": e.name, "type_guid": e.type_guid,
                              "unique_guid": e.unique_guid, "first_lba": e.first,
                              "last_lba": e.last, "attributes": "0x%016x" % e.attrs,
                              "change": "UNCHANGED"})
        _, orig_backup, _ = build_lun(lun, mbr, hdr, entries, base_rows, total, False)
        for name, data in (("lun%d_gpt_primary.bin" % lun, primary),
                           ("lun%d_gpt_backup.bin" % lun, backup),
                           ("lun%d_gpt_backup_orig.bin" % lun, orig_backup)):
            with open(os.path.join(args.out_dir, name), "wb") as f:
                f.write(data)
        print("LUN%d: total %d LBAs; primary at LBA 0 (%d sectors); backup at LBA %d (%d sectors)"
              % (lun, total, HEAD_SECTORS, total - TAIL_SECTORS, TAIL_SECTORS))


def cmd_show(args):
    for path in args.files:
        with open(path, "rb") as f:
            buf = f.read()
        if len(buf) == TAIL_SECTORS * SS:
            hdr, entries = parse_backup(buf)
            form = "backup"
        else:
            _, hdr, entries = parse_primary(buf)
            form = "primary"
        print("%s: %s my_lba=%d alt_lba=%d usable=%d..%d entries_lba=%d n=%d crc_ok"
              % (path, form, hdr.my_lba, hdr.alt_lba, hdr.first_usable,
                 hdr.last_usable, hdr.entries_lba, hdr.n_entries))
        for i, e in enumerate(entries):
            if e.nonempty:
                print("  %2d %-22s %s %s %10d %10d attr=0x%016x"
                      % (i, e.name, e.type_guid, e.unique_guid, e.first, e.last, e.attrs))


def main():
    here = os.path.dirname(os.path.abspath(__file__))
    root = os.path.normpath(os.path.join(here, "..", ".."))
    p = argparse.ArgumentParser(description=__doc__,
                                formatter_class=argparse.RawDescriptionHelpFormatter)
    sub = p.add_subparsers(dest="cmd", required=True)
    base_default = os.path.join(root, "source/firmware/edl_backup_20261223")
    a = sub.add_parser("layout")
    a.add_argument("--base", default=base_default)
    a.add_argument("--policy", default=os.path.join(root, "work/gki_study_20261224/C_partition_policy.tsv"))
    a.add_argument("--out", default=os.path.join(here, "target_layout.tsv"))
    a.set_defaults(func=cmd_layout)
    b = sub.add_parser("build")
    b.add_argument("--base", default=base_default)
    b.add_argument("--target", default=os.path.join(here, "target_layout.tsv"))
    b.add_argument("--out-dir", default=os.path.join(here, "images"))
    b.add_argument("--allow-attr-drift", action="store_true",
                   help="take attribute bits of base entries from the base GPT "
                        "(for a fresh base with changed slot bits)")
    b.set_defaults(func=cmd_build)
    s = sub.add_parser("show")
    s.add_argument("files", nargs="+")
    s.set_defaults(func=cmd_show)
    args = p.parse_args()
    args.func(args)


if __name__ == "__main__":
    main()
