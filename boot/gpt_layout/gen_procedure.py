#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-2.0-only
"""Generate the owner-run GPT procedure files from one write table.

Inputs:  target_layout.tsv, the edl_backup_20261223 MANIFEST.tsv.
Outputs (in boot/gpt_layout): procedure.tsv, rollback.tsv, data_moves.tsv,
readback_verify.tsv, rawprogram_d67_lun0.xml, rawprogram_d67_lun4.xml,
rawprogram_rollback_lun0.xml, rawprogram_rollback_lun4.xml.

All commands are text for the owner. This script runs nothing on a device.
Paths in the commands are relative to the project root (the owner runs the
commands from /Volumes/stuff/projects/GT6-Kernel).
"""
import csv
import os
import sys
from xml.sax.saxutils import quoteattr

HERE = os.path.dirname(os.path.abspath(__file__))
ROOT = os.path.normpath(os.path.join(HERE, "..", ".."))
SS = 4096

LOADER = "source/firmware/edl_loader/001750e100000000_d40eee56f3194665_qcm6125_fhprg.bin"
LOADER_SHA = "2a2123157b81d78701a54822305749d751d789e1cd83c15cea5bf891efab30e0"
FRESH = "source/firmware/edl_backup_pre_d67"
REF = "source/firmware/edl_backup_20261223"
IMG = "boot/gpt_layout/images"
BENCH = "source/firmware/gpt_d67_bench"
BIMG = BENCH + "/images"
RB = BENCH + "/readback"
TWRP5 = "source/software/twrp/out/twrp_gt6_fromsrc_twrp11_v5_usbdev.img"
TWRP5_SHA = "7aa19d9e71899420eaa6adc3d581293dd3c1baa03b8529ebd6c7f8a1ff34acb0"
PATCH_NEW = "source/firmware/stock_usb_device_patch_20261223/blocks_9201_9204_new.bin"
PATCH_NEW_SHA = "5d9ecc2c30722e305153d44dcc8a6a786f91225c9f62b1d809d15272ff5cde99"
TOTAL = {0: 30054400, 4: 1048576}

RD = "work/d66_check/edl"      # D66 wrapper: read commands only
WR = "edl"                     # bkerler/edl itself: the owner-run write path
OPT = "--memory=ufs --loader=$L"
OWNER = "owner-run"


def load_target():
    rows = {}
    with open(os.path.join(HERE, "target_layout.tsv"), encoding="utf-8") as f:
        for r in csv.DictReader(f, delimiter="\t"):
            if r["index"] != "-":
                rows[(int(r["lun"]), r["name"])] = r
    return rows


def load_manifest():
    m = {}
    with open(os.path.join(ROOT, REF, "MANIFEST.tsv"), encoding="utf-8") as f:
        for r in csv.DictReader(f, delimiter="\t"):
            m[(r["lun"], r["partition"])] = (int(r["bytes"]), r["sha256"])
    return m


T = load_target()
M = load_manifest()


def lba(lun, name):
    r = T[(lun, name)]
    return int(r["first_lba"]), int(r["sectors"])


# ---------------------------------------------------------------------------
# Forward write table. Each item: id, lun, start, sectors, source, partitions,
# source kind, note. Order: (1) LUN4 free space, (2) LUN0 data inside the old
# userdata area only (the old layout stays usable), (3) LUN4 GPT, (4) LUN0
# GPT, (5) super (the only write over a live old partition).
# ---------------------------------------------------------------------------
def fwd_writes():
    w = []
    vb_a, _ = lba(4, "vendor_boot_a")
    ib_b, ib_n = lba(4, "init_boot_b")
    w.append(("W01", 4, vb_a, ib_b + ib_n - vb_a, BIMG + "/zero_288m.bin",
              "vendor_boot_a vendor_boot_b init_boot_a init_boot_b", "generated zero",
              "LUN4 free space after catecontentfv (241826); no old partition"))
    for wid, name in (("W02", "privdata2"), ("W03", "recovery_b"), ("W04", "recovery_a"),
                      ("W05", "vbmeta_system_a"), ("W06", "vbmeta_system_b")):
        s, n = lba(0, name)
        w.append((wid, 0, s, n, "%s/lun0/%s.bin" % (FRESH, name), name, "pre-change backup",
                  "inside the old userdata area"))
    s, _ = lba(0, "vbmeta_system_dlkm_a")
    e, en = lba(0, "vbmeta_vendor_dlkm_b")
    w.append(("W07", 0, s, e + en - s, BIMG + "/zero_256k.bin",
              "vbmeta_system_dlkm_a vbmeta_system_dlkm_b vbmeta_vendor_dlkm_a vbmeta_vendor_dlkm_b",
              "generated zero", "inside the old userdata area"))
    s, _ = lba(0, "android_esp_a")
    e, en = lba(0, "android_esp_b")
    w.append(("W08", 0, s, e + en - s, BIMG + "/zero_32m.bin", "android_esp_a android_esp_b",
              "generated zero", "inside the old userdata area"))
    s, n = lba(0, "metadata")
    w.append(("W09", 0, s, n, BIMG + "/metadata_ext4_64m.img", "metadata", "generated ext4",
              "inside the old userdata area"))
    s, n = lba(0, "privdata1")
    w.append(("W10", 0, s, n, FRESH + "/lun0/privdata1.bin", "privdata1", "pre-change backup",
              "inside the old userdata area"))
    s, _ = lba(0, "userdata")
    w.append(("W11", 0, s, 256, BIMG + "/zero_1m.bin", "userdata (first 1 MiB)", "generated zero",
              "inside the old userdata area"))
    w.append(("W12", 4, TOTAL[4] - 5, 5, IMG + "/lun4_gpt_backup.bin", "LUN4 backup GPT",
              "GPT image", "LBA total-5 .. total-1"))
    w.append(("W13", 4, 0, 6, IMG + "/lun4_gpt_primary.bin", "LUN4 primary GPT", "GPT image",
              "LBA 0-5"))
    w.append(("W14", 0, TOTAL[0] - 5, 5, IMG + "/lun0_gpt_backup.bin", "LUN0 backup GPT",
              "GPT image", "LBA total-5 .. total-1"))
    w.append(("W15", 0, 0, 6, IMG + "/lun0_gpt_primary.bin", "LUN0 primary GPT", "GPT image",
              "LBA 0-5"))
    s, _ = lba(0, "super")
    w.append(("W16", 0, s, 1572864, FRESH + "/lun0/super.bin", "super (first 6 GiB)",
              "pre-change backup", "overlaps the old super (8712-1581575) and the first 248 LBAs of the old recovery_a"))
    return w


OLD = {  # old first LBA and sectors from the base GPT (target_layout old_* columns)
    n: (int(T[(0, n)]["old_first_lba"]), int(T[(0, n)]["old_last_lba"]) - int(T[(0, n)]["old_first_lba"]) + 1)
    for n in ("super", "recovery_a", "recovery_b", "vbmeta_system_a", "vbmeta_system_b",
              "metadata", "privdata1", "privdata2", "userdata")
}


def rb_writes(src):
    """Rollback write table. src = 'A' (pre-change backup) or 'B' (20261223)."""
    w = []
    base = FRESH if src == "A" else REF
    p = "R" + src
    if src == "A":
        gpt = [("%s01" % p, 0, TOTAL[0] - 5, 5, FRESH + "/lun0/gpt_tail5_lun0.bin", "LUN0 backup GPT (old)"),
               ("%s02" % p, 0, 0, 6, FRESH + "/lun0/gpt_head6_lun0.bin", "LUN0 primary GPT (old)"),
               ("%s03" % p, 4, TOTAL[4] - 5, 5, FRESH + "/lun4/gpt_tail5_lun4.bin", "LUN4 backup GPT (old)"),
               ("%s04" % p, 4, 0, 6, FRESH + "/lun4/gpt_head6_lun4.bin", "LUN4 primary GPT (old)")]
    else:
        gpt = [("%s01" % p, 0, TOTAL[0] - 5, 5, IMG + "/lun0_gpt_backup_orig.bin", "LUN0 backup GPT (old)"),
               ("%s02" % p, 0, 0, 3, REF + "/lun0/gpt_main0.bin", "LUN0 primary GPT (old)"),
               ("%s03" % p, 4, TOTAL[4] - 5, 5, IMG + "/lun4_gpt_backup_orig.bin", "LUN4 backup GPT (old)"),
               ("%s04" % p, 4, 0, 4, REF + "/lun4/gpt_main4.bin", "LUN4 primary GPT (old)")]
    w += gpt
    i = 5
    for name in ("super", "recovery_a", "recovery_b", "vbmeta_system_a", "vbmeta_system_b",
                 "metadata", "privdata1", "privdata2"):
        s, n = OLD[name]
        w.append(("%s%02d" % (p, i), 0, s, n, "%s/lun0/%s.bin" % (base, name), name + " (old place)"))
        i += 1
        if src == "B" and name == "super":
            w.append(("%s%02d" % (p, i), 0, 1033209, 4, PATCH_NEW,
                      "vendor_a init.target.rc blocks (E13 device-mode patch)"))
            i += 1
        if src == "B" and name in ("recovery_a", "recovery_b"):
            w.append(("%s%02d" % (p, i), 0, s, 12318, TWRP5, name + " TWRP v5 prefix (E19, E20)"))
            i += 1
    s, _ = OLD["userdata"]
    w.append(("%s%02d" % (p, i), 0, s, 256, BIMG + "/zero_1m.bin", "userdata (old place, first 1 MiB)"))
    return w


RA_LIST = None   # filled in main()


def ra_refs():
    """Step references into rollback set A (ids come from rb_writes)."""
    ids = [x[0] for x in RA_LIST]
    ud = ids[-1]
    return {
        "ud": ud,
        "gpt0": "%s-%s" % (ids[0], ids[1]),
        "gpt4": "%s-%s" % (ids[2], ids[3]),
        "full": "RA00-%s" % ra_post()[-1],
    }


def ra_post():
    n = int(RA_LIST[-1][0][2:])
    return ["RA%02d" % (n + 1), "RA%02d" % (n + 2), "RA%02d" % (n + 3)]


def ws_cmd(lun, start, path):
    return "%s ws %d %s --lun=%d %s" % (WR, start, path, lun, OPT)


def rs_verify_cmd(wid, lun, start, n):
    return ("%s rs %d %d %s/%s.bin --lun=%d %s && python3 boot/gpt_layout/bench_host.py verify %s"
            % (RD, start, n, RB, wid, lun, OPT, wid))


def known_sha(path, sectors):
    """sha256 that is known now, else a rule for bench_host.py."""
    if path.startswith(REF + "/"):
        lun = path.split("/")[3]
        part = os.path.basename(path)[:-4]
        if (lun, part) in M and M[(lun, part)][0] == sectors * SS:
            return M[(lun, part)][1]
    if path.startswith(BIMG + "/"):
        import bench_host
        return bench_host.EXPECTED_IMAGES[os.path.basename(path)]
    if path == TWRP5:
        return TWRP5_SHA
    if path == PATCH_NEW:
        return PATCH_NEW_SHA
    if path.startswith(IMG + "/"):
        import hashlib
        with open(os.path.join(ROOT, path), "rb") as f:
            return hashlib.sha256(f.read()).hexdigest()
    if "zero_" in path:
        import hashlib
        h = hashlib.sha256()
        blk = bytes(1 << 20)
        left = sectors * SS
        while left:
            k = min(left, len(blk))
            h.update(blk[:k])
            left -= k
        return h.hexdigest()
    return "sha256 of the source file (bench_host.py, at bench time)"


# ---------------------------------------------------------------------------
# procedure.tsv
# ---------------------------------------------------------------------------
PROC_COLS = ["step", "action", "exact command", "expected output", "stop condition",
             "rollback step", "owner check", "run by"]


def procedure_rows(writes):
    R = []

    def add(step, action, cmd, exp, stop, rb, check):
        R.append([step, action, cmd, exp, stop, rb, check, OWNER])

    add("P01", "Record the owner instruction for this procedure (DECISIONS.md D54 order step 5; D56, D60). "
        "Read procedure.tsv, rollback.tsv and data_moves.tsv completely before step P02.",
        "-", "The owner instruction is recorded with the date.", "No owner instruction.", "none",
        "The owner gives the instruction.")
    add("P02", "Make sure that the EDL restore rehearsal of DECISIONS.md D54 order step 1 is done and passed "
        "(write the stock ABL to abl_b and read it back, equal).",
        "-", "The rehearsal result is PASS and is recorded.", "The rehearsal is not done or it failed.", "none",
        "The owner confirms the rehearsal result.")
    add("P03", "Set up the bench: radio power, the gs_usb CAN keep-alive, the Mac USB cable on the tap wires, "
        "access to the BOOT and M1.8V pads (HANDOFF.md section 3 bench setup).",
        "python3 source/hardware/aucar_bench/can_wake/keepalive.py <adapter serial> 125000 <seconds> <log>",
        "The keep-alive sends 0x122#4402000000000000 every 100 ms; the log grows.",
        "The keep-alive stops.", "none", "The owner sees LED activity on the radio.")
    add("P04", "Start stock Android on slot _a. Read the slot, the block queue limits and the stock Virtual A/B "
        "properties (open_items.tsv O01, O03). These commands only read.",
        "mkdir -p %s && adb shell 'getprop ro.boot.slot_suffix;" % BENCH + " getprop | grep -E \"virtual_ab|dynamic_partitions|first_api_level|ro.boot.veritymode\"; "
        "cat /sys/block/sda/queue/logical_block_size /sys/block/sda/queue/physical_block_size "
        "/sys/block/sda/queue/minimum_io_size /sys/block/sda/queue/optimal_io_size /sys/block/sda/alignment_offset "
        "/sys/block/sda/sda6/alignment_offset /sys/block/sda/sda6/start' | tee %s/P04.log" % BENCH,
        "_a; the Virtual A/B lines; 4096; minimum_io_size that divides 1048576 (expected 524288, INFERENCE from the stock super metadata); "
        "sda6 alignment_offset 491520 and start 69696 (512-byte units) for the old super.",
        "The slot is not _a; or minimum_io_size does not divide 1048576; or sda alignment_offset is not 0.",
        "none", "The owner keeps the output file.")
    add("P05", "Read the use of /data. CAUTION: the procedure erases userdata. Make a userdata backup now if the owner wants one "
        "(HANDOFF.md bench order step 1).",
        "adb shell df -h /data",
        "The used size of /data.", "The owner does not accept the userdata wipe.", "none",
        "The owner accepts the userdata wipe or makes a backup first.")
    add("P06", "Start ABL fastboot and read the slot and lock state (DECISIONS.md D66 order: read-only check).",
        "adb reboot bootloader && fastboot getvar current-slot && fastboot getvar slot-successful:a && "
        "fastboot getvar unlocked && fastboot getvar secure",
        "current-slot: a; slot-successful:a: yes; unlocked: yes; secure: no (results.tsv E17).",
        "current-slot is not a, or slot-successful:a is not yes.", "none", "-")
    add("P07", "Start TWRP v5 from RAM (FACTS.tsv F151) and make sure that no Virtual A/B merge is pending "
        "(the procedure formats /metadata).",
        "fastboot boot %s && adb wait-for-recovery && adb shell 'mkdir -p /tmp/md && mount -t ext4 -o ro "
        "/dev/block/bootdevice/by-name/metadata /tmp/md && ls -la /tmp/md/ota /tmp/md/ota/snapshots; umount /tmp/md'" % TWRP5,
        "The read-only mount works; no snapshot files in ota/snapshots; no merge state (as results.tsv E15).",
        "A snapshot or a merge state is present.", "none", "-")
    add("P08", "Enter EDL: bridge the BOOT and M1.8V pads, then power-cycle the radio (FACTS.tsv F002).",
        "-", "The Mac shows 05c6:9008 (QUSB_BULK).", "No 05c6:9008 after 60 s.", "none",
        "The owner keeps the bridge in place until step X03.")
    add("B01", "Set the shell variables, make the folders and check the loader file. Activate the bkerler/edl "
        "environment (commit 2ce7cf2d, source/firmware/edl_loader/README.tsv).",
        "export DYLD_LIBRARY_PATH=/opt/homebrew/lib L=%s && mkdir -p %s/lun0 %s/lun4 %s/images %s && "
        "shasum -a 256 $L && command -v edl" % (LOADER, FRESH, FRESH, BENCH, RB),
        "%s  %s; a path to the edl tool." % (LOADER_SHA, LOADER), "Another sha256, or no edl tool.", "none", "-")
    add("B02", "Read the LUN0 GPT. This command only reads.",
        "%s printgpt --lun=0 %s" % (RD, OPT),
        "HWID 0x001750e100000000; total_blocks:30054400; block_size:4096; 14 partitions equal to "
        "source/captures/aucar_runtime/field_20261223_edl_restore/printgpt_lun0.txt.",
        "Another HWID, another LUN size, or another partition list.", "none", "-")
    add("B03", "Read the storage information (DECISIONS.md D61, read-only). Record bConfigDescrLock and the "
        "UFS geometry (open_items.tsv O02).",
        "%s getstorageinfo %s | tee %s/getstorageinfo.log" % (RD, OPT, BENCH),
        "The UFS storage report; the values go to open_items.tsv O02.", "The command fails.", "none", "-")
    add("B04", "Make the fresh EDL backup of LUN 0-5 without userdata. This is the pre-change state and the rollback source.",
        "%s rl %s --skip=userdata %s" % (RD, FRESH, OPT),
        "One folder per LUN with gpt_main<n>.bin, gpt_backup<n>.bin and one .bin per partition (about 9.3 GiB, about 5 min).",
        "An error line, or a partition file is missing.", "none", "-")
    for lun in (0, 4):
        add("B05.%d" % lun, "Read the GPT head (LBA 0-5) and the GPT tail (LBA total-5 .. total-1) of LUN%d. "
            "The EDL dump does not hold the backup header (V9 claim 9a)." % lun,
            "%s rs 0 6 %s/lun%d/gpt_head6_lun%d.bin --lun=%d %s && %s rs %d 5 %s/lun%d/gpt_tail5_lun%d.bin --lun=%d %s"
            % (RD, FRESH, lun, lun, lun, OPT, RD, TOTAL[lun] - 5, FRESH, lun, lun, lun, OPT),
            "Two files of 24576 and 20480 bytes.", "An error line.", "none", "-")
    add("B06", "Check the fresh backup on the Mac. It compares the GPTs with edl_backup_20261223, checks the GPT tail, "
        "the TWRP v5 prefix of recovery_b, the privdata2 magic and the super metadata, and writes the expected sha256 of each source.",
        "python3 boot/gpt_layout/bench_host.py check-fresh",
        "All rows PASS in %s/fresh_check.tsv." % BENCH,
        "A FAIL row. If only the gpt_main compare fails, stop: generate the GPT images again from the fresh backup "
        "(gpt_tool.py build --base %s --allow-attr-drift, then validate_gpt.py) before step W12." % FRESH,
        "none", "The owner reads fresh_check.tsv.")
    add("B07", "Make the zero images and the empty metadata ext4 image on the Mac, and compare their sha256 with SHA256SUMS.tsv.",
        "python3 boot/gpt_layout/bench_host.py images",
        "All images PASS.", "A sha256 differs.", "none", "-")
    add("W00", "WARNING: the next steps write the UFS. Do them in this order. Do not stop between W12 and W16. "
        "Do the ignition cycle (AGENTS.md section 6) before each write step. Keep the BOOT and M1.8V bridge in place. "
        "If edl gives only 'Timed out' lines, power-cycle into EDL again and do the same step again (FACTS.tsv F180).",
        "-", "The owner confirms the start of the writes.", "The owner does not confirm.", "none",
        "The owner gives the write instruction.")
    for (wid, lun, start, n, src, parts, kind, note) in writes:
        if wid == "W12":
            add("W11.gate", "Make sure that steps W01-W11 all passed. Up to here the old GPT is valid and only the old "
                "userdata area and LUN4 free space have new bytes.",
                "-", "W01.v-W11.v all PASS.", "A FAIL in W01.v-W11.v.",
                "rollback.tsv RA00, %s (zero the old userdata head), %s-%s" % (ra_refs()["ud"], ra_post()[0], ra_post()[-1]),
                "The owner confirms the gate.")
        warn = ""
        if wid in ("W12", "W13", "W14", "W15"):
            warn = "WARNING: this step writes a GPT. "
        if wid == "W16":
            warn = "WARNING: this step overwrites the old super. "
        ref = ra_refs()
        post = "%s-%s" % (ra_post()[0], ra_post()[-1])
        if wid in ("W12", "W13"):
            rb = "RA00, %s, %s, %s" % (ref["gpt4"], ref["ud"], post)
        elif wid in ("W14", "W15"):
            rb = "RA00, %s, %s, %s, %s" % (ref["gpt0"], ref["gpt4"], ref["ud"], post)
        elif wid == "W16":
            rb = ref["full"] + " (full)"
        else:
            rb = "RA00, %s, %s" % (ref["ud"], post)
        add(wid, "%sIgnition cycle, then write %s (%s) to LUN%d LBA %d (%d sectors). %s." % (warn, parts, kind, lun, start, n, note[0].upper() + note[1:]),
            ws_cmd(lun, start, src), "Wrote ... to sector %d." % start, "An error line.",
            "rollback.tsv " + rb, "Ignition cycle done.")
        add(wid + ".v", "Read back the range of %s and compare its sha256 with the source." % wid,
            rs_verify_cmd(wid, lun, start, n), "%s PASS" % wid, "%s FAIL: write the same step again once; if it fails again, start the rollback." % wid,
            "rollback.tsv " + rb, "-")
    add("X01", "Read the new GPTs with edl (the edl GPT parser, bkerler gpt.py).",
        "%s printgpt --lun=0 %s && %s printgpt --lun=4 %s" % (RD, OPT, RD, OPT),
        "LUN0: 20 partitions as target_layout.tsv (super at offset 0x0000000002300000, length 0x0000000600000000); "
        "LUN4: 60 partitions, vendor_boot_a at offset 0x000000003b100000.",
        "Another list.", "rollback.tsv " + ra_refs()["full"] + " (full)", "-")
    add("X02", "Read the GPT head and tail of LUN0 and LUN4 again and compare them with the GPT images.",
        "%s rs 0 6 %s/X02_h0.bin --lun=0 %s && %s rs %d 5 %s/X02_t0.bin --lun=0 %s && %s rs 0 6 %s/X02_h4.bin --lun=4 %s && "
        "%s rs %d 5 %s/X02_t4.bin --lun=4 %s && python3 boot/gpt_layout/bench_host.py verify X02"
        % (RD, RB, OPT, RD, TOTAL[0] - 5, RB, OPT, RD, RB, OPT, RD, TOTAL[4] - 5, RB, OPT),
        "X02 PASS", "X02 FAIL", "rollback.tsv " + ra_refs()["full"] + " (full)", "-")
    add("X03", "Remove the BOOT and M1.8V bridge. Reset the radio for a normal boot.",
        "%s reset %s" % (RD, OPT), "The radio restarts.", "-", "-", "The owner removed the bridge before the reset.")
    add("X04", "Wait for stock Android. The first boot formats userdata (fstab flag formattable, first 4096 bytes zero), "
        "thus it can take some minutes.",
        "adb wait-for-device && adb shell getprop sys.boot_completed",
        "1", "No adb device after 10 min, or the unit stays in TWRP or in fastboot.",
        "rollback.tsv RF01 (metadata) or RF02 (userdata) first; else " + ra_refs()["full"] + " (full)",
        "The owner sees the stock home screen.")
    add("X05", "Read the new partition names, the mounts and the queue limits in stock Android.",
        "adb shell 'ls -l /dev/block/bootdevice/by-name/ | grep -E \"super|metadata|privdata|recovery|userdata|android_esp|vbmeta|vendor_boot|init_boot\"; "
        "df -h /data /metadata; mount | grep -E \" /data | /metadata | /mnt/privdata1 \"; getprop ro.boot.slot_suffix; "
        "cat /sys/block/sda/queue/minimum_io_size /sys/block/sda/sda6/alignment_offset /sys/block/sda/sda6/start' "
        "| tee %s/X05.log" % BENCH,
        "All new names; a /data size near 88 GiB (the partition is 94686392320 bytes); /metadata and /mnt/privdata1 mounted; _a; sda6 start 71680 (512-byte units) "
        "and alignment_offset 0 if minimum_io_size is 524288.",
        "A name is missing, or /data or /metadata is not mounted.", "rollback.tsv " + ra_refs()["full"] + " (full)", "-")
    add("X06", "Read the partition sizes in ABL fastboot (the ABL reads the new GPT).",
        "adb reboot bootloader && fastboot getvar partition-size:super && fastboot getvar partition-size:android_esp_a && "
        "fastboot getvar partition-size:vendor_boot_a && fastboot getvar partition-size:init_boot_a && "
        "fastboot getvar partition-size:userdata && fastboot getvar current-slot && fastboot reboot",
        ("0x600000000; 0x1000000; 0x8000000; 0x1000000; 0x%x; a. INFERENCE: the stock ABL publishes "
         "partition-size for each GPT partition." % (lba(0, "userdata")[1] * SS)),
        "Another size, or the variable is not known.", "none (report only)", "-")
    add("X07", "Start TWRP v5 from its new place in recovery_a and compare privdata2 with the backup. "
        "CAUTION: adb reboot recovery leaves boot-recovery in the misc BCB (DECISIONS.md D51). Use the TWRP menu "
        "Reboot System to return to Android.",
        "adb reboot recovery && adb wait-for-recovery && adb shell sha256sum /dev/block/bootdevice/by-name/privdata2",
        "The privdata2 sha256 from %s/fresh_check.tsv." % BENCH,
        "TWRP does not start, or another sha256.",
        "If Android does not start after Reboot System: write %s/lun0/misc.bin to misc with work/d66_check/edl w misc (allow list)" % FRESH,
        "The owner uses Reboot System in TWRP.")
    add("X08", "Optional: enter EDL again and read the GPT head and tail of LUN0 and LUN4 after the first boots. "
        "The ABL can change attribute bits (CLO UpdatePartitionAttributes). Record the differences.",
        "%s rs 0 6 %s/X08_h0.bin --lun=0 %s && %s rs %d 5 %s/X08_t0.bin --lun=0 %s && %s rs 0 6 %s/X08_h4.bin --lun=4 %s && "
        "%s rs %d 5 %s/X08_t4.bin --lun=4 %s && python3 boot/gpt_layout/bench_host.py compare-gpt X08"
        % (RD, RB, OPT, RD, TOTAL[0] - 5, RB, OPT, RD, RB, OPT, RD, TOTAL[4] - 5, RB, OPT),
        "Only attribute bits differ, or no difference.", "Other bytes differ.", "none (report only)", "-")
    add("X09", "Record the results: FACTS.tsv rows from facts_proposed.tsv, the D53 rollback address change "
        "(vendor_a blocks now at LUN0 sector 1033457), and a new EDL backup as the new restore base.",
        "%s rl source/firmware/edl_backup_post_d67 --skip=userdata,super %s && %s rs %d 1572864 "
        "source/firmware/edl_backup_post_d67/lun0/super_first6g.bin --lun=0 %s" % (RD, OPT, RD, lba(0, "super")[0], OPT),
        "The new backup folder (super: only the first 6 GiB, the written part).", "-", "none",
        "The owner approves the FACTS.tsv rows.")
    return R


# ---------------------------------------------------------------------------
# rollback.tsv
# ---------------------------------------------------------------------------
RB_COLS = ["step", "apply when", "action", "exact command", "expected output", "stop condition", "owner check", "run by"]


def rollback_rows(ra, rbb):
    R = []

    def add(step, when, action, cmd, exp, stop, check):
        R.append([step, when, action, cmd, exp, stop, check, OWNER])

    ref = ra_refs()
    p0, p2 = ra_post()[0], ra_post()[-1]
    add("R00", "always first", ("Choose the entry point from the last done step. P01-B07: no rollback. "
        "W01-W11: RA00, {ud}, {p0}-{p2}. W12-W13: RA00, {g4}, {ud}, {p0}-{p2}. "
        "W14-W15: RA00, {g0}, {g4}, {ud}, {p0}-{p2}. W16 or later: {full} (full). "
        "Use set B only if the pre-change backup ({fr}) is not usable.").format(
            ud=ref["ud"], p0=p0, p2=p2, g4=ref["gpt4"], g0=ref["gpt0"], full=ref["full"], fr=FRESH),
        "-", "The owner knows the last done step.", "-", "The owner writes down the last done step.")
    add("RA00", "set A", "Enter EDL (bridge BOOT and M1.8V, power-cycle), set the shell variables and read the LUN0 GPT.",
        "export DYLD_LIBRARY_PATH=/opt/homebrew/lib L=%s && %s printgpt --lun=0 %s" % (LOADER, RD, OPT),
        "The current LUN0 table (old or new).", "No EDL device.", "Ignition cycle done.")
    for (rid, lun, start, n, src, what) in ra:
        warn = "WARNING: this step writes a GPT. " if "GPT" in what else ""
        extra = ""
        if rid in ("RA01", "RA03"):
            extra = (" If fresh_check.tsv row tail_lun%d is not PASS, write %s/lun%d_gpt_backup_orig.bin instead."
                     % (lun, IMG, lun))
        add(rid, "set A", "%sIgnition cycle, then write %s from the pre-change backup to LUN%d LBA %d (%d sectors).%s"
            % (warn, what, lun, start, n, extra),
            ws_cmd(lun, start, src), "Wrote ... to sector %d." % start, "An error line: do the step again once.",
            "Ignition cycle done.")
        add(rid + ".v", "set A", "Read back and compare.", rs_verify_cmd(rid, lun, start, n), "%s PASS" % rid,
            "%s FAIL: do %s again." % (rid, rid), "-")
    post = ra_post()
    add(post[0], "set A", "Read the old GPTs with edl.",
        "%s printgpt --lun=0 %s && %s printgpt --lun=4 %s" % (RD, OPT, RD, OPT),
        "LUN0: 14 partitions as printgpt_lun0.txt (super at 0x0000000002208000); LUN4: 56 partitions.", "Another list.", "-")
    add(post[1], "set A", "Remove the bridge and reset the radio.", "%s reset %s" % (RD, OPT), "The radio restarts.", "-",
        "The owner removed the bridge.")
    add(post[2], "set A", "Wait for stock Android. The first boot formats userdata.",
        "adb wait-for-device && adb shell getprop sys.boot_completed", "1", "No boot: use set RB.", "-")
    add("RB00", "set B", "Use set B only if the pre-change backup is not usable. Set B restores the edl_backup_20261223 bytes, "
        "then writes the two changes made after that backup again: the E13 vendor_a blocks and TWRP v5 in recovery_a and recovery_b "
        "(results.tsv E13, E19, E20). vbmeta_a is not touched by this procedure. Do RA00 first.",
        "-", "-", "-", "The owner decides to use set B.")
    for (rid, lun, start, n, src, what) in rbb:
        warn = "WARNING: this step writes a GPT. " if "GPT" in what else ""
        add(rid, "set B", "%sIgnition cycle, then write %s to LUN%d LBA %d (%d sectors)." % (warn, what, lun, start, n),
            ws_cmd(lun, start, src), "Wrote ... to sector %d." % start, "An error line: do the step again once.",
            "Ignition cycle done.")
        add(rid + ".v", "set B", "Read back and compare.", rs_verify_cmd(rid, lun, start, n), "%s PASS" % rid,
            "%s FAIL: do %s again." % (rid, rid), "-")
    add("RB99", "set B", "Do %s, %s and %s." % tuple(post), "-", "As %s-%s." % (post[0], post[2]), "-", "-")
    add("RF01", "fix-forward after X04", "If stock Android does not mount /metadata after the change: write the old metadata "
        "file system (16 MiB, pre-change backup) to the start of the new metadata partition and boot again.",
        ws_cmd(0, lba(0, "metadata")[0], FRESH + "/lun0/metadata.bin"), "Wrote ... to sector %d." % lba(0, "metadata")[0],
        "No boot after RF01: do set A (full).", "Ignition cycle done.")
    add("RF02", "fix-forward after X04", "If stock Android does not format userdata: start TWRP v5 (adb reboot recovery, "
        "or fastboot boot of the TWRP v5 image) and use Wipe, Format Data in the TWRP menu.",
        "-", "TWRP formats /data.", "No TWRP: do set A (full).", "The owner uses Reboot System in TWRP.")
    return R


def write_tsv(name, cols, rows):
    """Plain TSV without quoting: a cell must not hold a tab or a newline."""
    with open(os.path.join(HERE, name), "w", encoding="utf-8", newline="") as f:
        for r in [cols] + rows:
            cells = [str(c) for c in r]
            for c in cells:
                if "\t" in c or "\n" in c:
                    raise SystemExit("tab or newline in a cell: %r" % c)
            f.write("\t".join(cells) + "\n")


def data_moves(writes):
    cols = ["id", "lun", "partition", "first_lba", "sectors", "bytes", "source", "source kind",
            "sha256 (20261223 or fixed)", "expected read-back sha256", "write step", "old first LBA", "note", "label"]
    rows = []
    for (wid, lun, start, n, src, parts, kind, note) in writes:
        ref = "-"
        diff_note = {
            "super": "differs: the E13 vendor_a blocks were written after edl_backup_20261223",
            "recovery_a": "differs: TWRP v5 was written after edl_backup_20261223 (E19)",
            "recovery_b": "differs: TWRP v5 was written after edl_backup_20261223 (E20)",
            "privdata1": "can differ: stock Android mounts privdata1 (fstab latemount)",
        }
        if src.startswith(FRESH + "/"):
            key = ("lun0", os.path.basename(src)[:-4])
            if key in M:
                ref = "%s (edl_backup_20261223; %s)" % (
                    M[key][1], diff_note.get(key[1], "expected equal, B06 records the fresh value"))
        exp = known_sha(src, n)
        oldl = "-"
        for p in parts.split():
            if (lun, p) in T and T[(lun, p)]["old_first_lba"] not in ("-", ""):
                oldl = T[(lun, p)]["old_first_lba"]
        rows.append([wid, lun, parts, start, n, n * SS, src, kind, ref, exp, wid, oldl, note,
                     "CALC" if kind != "pre-change backup" else "RAW (sizes) + CALC (LBAs)"])
    write_tsv("data_moves.tsv", cols, rows)


def readback(writes, ra, rbb):
    cols = ["id", "lun", "start_lba", "sectors", "readback file", "source", "expected sha256", "step"]
    rows = []
    for (wid, lun, start, n, src, *_rest) in list(writes) + [x + ("", "") for x in ra] + [x + ("", "") for x in rbb]:
        rows.append([wid, lun, start, n, "%s/%s.bin" % (RB, wid), src, known_sha(src, n), wid + ".v"])
    write_tsv("readback_verify.tsv", cols, rows)


def rawprogram(name, items):
    lines = ['<?xml version="1.0" ?>',
             "<!-- GT6 D67 GPT procedure (boot/gpt_layout). Generated by gen_procedure.py.",
             "     Reference form of the write table. The owner uses the edl ws commands of",
             "     procedure.tsv / rollback.tsv. Do not use this file with 'edl qfil'.",
             "     No patch XML is needed: the GPT images carry their final CRCs.",
             "     Paths are relative to the project root. -->",
             "<data>"]
    for (wid, lun, start, n, src, what) in items:
        lines.append("\t<program SECTOR_SIZE_IN_BYTES=\"4096\" file_sector_offset=\"0\" filename=%s label=%s "
                     "num_partition_sectors=\"%d\" partofsingleimage=\"false\" physical_partition_number=\"%d\" "
                     "readbackverify=\"false\" size_in_KB=\"%.1f\" sparse=\"false\" start_byte_hex=\"0x%x\" "
                     "start_sector=\"%d\"/>  <!-- %s -->"
                     % (quoteattr(src), quoteattr(what), n, lun, n * SS / 1024.0, start * SS, start, wid))
    lines.append("</data>")
    with open(os.path.join(HERE, name), "w", encoding="utf-8") as f:
        f.write("\n".join(lines) + "\n")


def main():
    global RA_LIST
    writes = fwd_writes()
    ra = rb_writes("A")
    RA_LIST = ra
    rbb = rb_writes("B")
    write_tsv("procedure.tsv", PROC_COLS, procedure_rows(writes))
    write_tsv("rollback.tsv", RB_COLS, rollback_rows(ra, rbb))
    data_moves(writes)
    readback(writes, ra, rbb)
    for lun in (0, 4):
        rawprogram("rawprogram_d67_lun%d.xml" % lun,
                   [(w[0], w[1], w[2], w[3], w[4], w[5]) for w in writes if w[1] == lun])
        rawprogram("rawprogram_rollback_lun%d.xml" % lun, [x for x in ra if x[1] == lun])
    print("procedure: %d writes; rollback A: %d writes; rollback B: %d writes" % (len(writes), len(ra), len(rbb)))


if __name__ == "__main__":
    sys.exit(main())
