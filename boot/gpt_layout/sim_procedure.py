#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-2.0-only
"""Offline simulation of the owner-run GPT procedure (boot/gpt_layout).

It runs the "exact command" cells of procedure.tsv and rollback.tsv against
sparse disk image files of the exact LUN sizes in a work folder. Nothing in
this script opens a USB device or runs edl, adb or fastboot:
  - "edl ws" and the wrapper read commands (rs, rl, printgpt) are emulated
    on the image files; rl and printgpt use bkerler/edl gpt.py (--edl-gpt-py)
    to list the partitions, as edl does;
  - the D66 wrapper rules (work/d66_check/edl) are checked statically: its
    constants and allow list are read, its main() is never called;
  - "python3 boot/gpt_layout/bench_host.py" runs for real, with --map to the
    work folder;
  - adb, fastboot, getstorageinfo and owner actions are NOT SIMULATED.

Run order: build the modelled pre-change state from edl_backup_20261223
(plus the 2026-12-23 changes after that backup: E13 vendor blocks, TWRP v5
in recovery_a/_b, the vbmeta_a flag), run procedure.tsv, check the end
state, run rollback set A, compare with the pre-change state, run the
forward writes again, run rollback set B, compare again.
Output: simulation_results.tsv.
"""
import argparse
import csv
import fnmatch
import hashlib
import importlib.machinery
import importlib.util
import os
import shlex
import struct
import subprocess
import sys
import time
import types

HERE = os.path.dirname(os.path.abspath(__file__))
ROOT = os.path.normpath(os.path.join(HERE, "..", ".."))
SS = 4096
TOTAL = {0: 30054400, 1: 2048, 2: 2048, 3: 32768, 4: 1048576, 5: 32768}
FRESH = "source/firmware/edl_backup_pre_d67"
REF = "source/firmware/edl_backup_20261223"
BENCH = "source/firmware/gpt_d67_bench"
POST = "source/firmware/edl_backup_post_d67"
LOADER_SHA = "2a2123157b81d78701a54822305749d751d789e1cd83c15cea5bf891efab30e0"
ZERO_GUID = b"\0" * 16

RESULTS = []


def res(run, step, cmd, how, ok, detail):
    r = "PASS" if ok is True else ("FAIL" if ok is False else ok)
    RESULTS.append((run, step, cmd[:160], how, r, detail))
    print("%-9s %-8s %-12s %-14s %s" % (run, step, how, r, detail[:120]), flush=True)


class Sim:
    def __init__(self, work, gpt_py):
        self.work = work
        self.dev = os.path.join(work, "dev")
        self.map = {FRESH: os.path.join(work, "fresh"), BENCH: os.path.join(work, "bench"),
                    POST: os.path.join(work, "post")}
        self.vars = {}
        spec = importlib.util.spec_from_file_location("bkerler_gpt", gpt_py)
        if "colorama" not in sys.modules:
            try:
                import colorama  # noqa: F401
            except ImportError:
                stub = types.ModuleType("colorama")
                stub.Fore = types.SimpleNamespace(RED="", LIGHTMAGENTA_EX="", YELLOW="")
                stub.Style = types.SimpleNamespace(RESET_ALL="")
                sys.modules["colorama"] = stub
        self.bk = importlib.util.module_from_spec(spec)
        spec.loader.exec_module(self.bk)
        loader = importlib.machinery.SourceFileLoader("d66_edl", os.path.join(ROOT, "work/d66_check/edl"))
        wspec = importlib.util.spec_from_loader("d66_edl", loader)
        self.wrap = importlib.util.module_from_spec(wspec)
        loader.exec_module(self.wrap)      # defines constants only (main() is guarded)

    # -- paths --------------------------------------------------------------
    def path(self, rel):
        for old, new in self.map.items():
            if rel == old or rel.startswith(old + "/"):
                return new + rel[len(old):]
        if os.path.isabs(rel):
            raise SystemExit("absolute path in a command: " + rel)
        return os.path.join(ROOT, rel)

    def img(self, lun):
        return os.path.join(self.dev, "lun%d.img" % lun)

    # -- raw device access ----------------------------------------------------
    def dev_write(self, lun, start, data):
        if len(data) % SS:
            data = data + bytes(SS - len(data) % SS)
        if start + len(data) // SS > TOTAL[lun]:
            raise SystemExit("write past the end of LUN%d" % lun)
        with open(self.img(lun), "r+b") as f:
            f.seek(start * SS)
            f.write(data)

    def dev_write_file(self, lun, start, src):
        size = os.path.getsize(src)
        nsec = (size + SS - 1) // SS
        if start + nsec > TOTAL[lun]:
            raise SystemExit("write past the end of LUN%d" % lun)
        with open(src, "rb") as fi, open(self.img(lun), "r+b") as fo:
            fo.seek(start * SS)
            left = size
            while left:
                b = fi.read(min(left, 1 << 24))
                fo.write(b)
                left -= len(b)
            if size % SS:
                fo.write(bytes(SS - size % SS))
        return nsec

    def dev_read_to(self, lun, start, nsec, dst):
        """Copy a range to a file. Zero chunks become holes (sparse output)."""
        os.makedirs(os.path.dirname(dst), exist_ok=True)
        zero = bytes(1 << 24)
        with open(self.img(lun), "rb") as fi, open(dst, "wb") as fo:
            fi.seek(start * SS)
            left = nsec * SS
            while left:
                b = fi.read(min(left, 1 << 24))
                if b == zero[:len(b)]:
                    fo.seek(len(b), 1)
                else:
                    fo.write(b)
                left -= len(b)
            fo.truncate(nsec * SS)

    def dev_sha(self, lun, start, nsec):
        h = hashlib.sha256()
        with open(self.img(lun), "rb") as f:
            f.seek(start * SS)
            left = nsec * SS
            while left:
                b = f.read(min(left, 1 << 24))
                h.update(b)
                left -= len(b)
        return h.hexdigest()

    def dev_read(self, lun, start, nsec):
        with open(self.img(lun), "rb") as f:
            f.seek(start * SS)
            return f.read(nsec * SS)

    # -- GPT through bkerler gpt.py (as edl) ------------------------------------
    def bk_gpt(self, lun):
        head = self.dev_read(lun, 0, 2)
        n, esz = struct.unpack_from("<II", head, SS + 80)
        sectors = min(64, (n * esz + SS - 1) // SS)
        elba = struct.unpack_from("<Q", head, SS + 72)[0]
        data = head + self.dev_read(lun, elba, sectors)
        g = self.bk.gpt()
        if not g.parse(data, SS):
            return None, None
        return data, g

    # -- emulated edl -------------------------------------------------------------
    def edl(self, words, via_wrapper):
        args = [w for w in words if not w.startswith("--")]
        opts = dict(w[2:].split("=", 1) for w in words if w.startswith("--") and "=" in w)
        verb = args[0]
        if via_wrapper:
            low = " ".join(words).lower()
            for bad in self.wrap.REFUSED_ARG_WORDS:
                if bad in low:
                    return False, "wrapper refuses the word %r" % bad
            if verb in self.wrap.WRITE_CMDS:
                if len(args) < 2 or args[1] not in self.wrap.allowed_partitions():
                    return False, "wrapper refuses write of %s" % args[1:2]
            elif verb not in self.wrap.READ_CMDS | self.wrap.OTHER_CMDS:
                return False, "wrapper refuses verb %s" % verb
        else:
            if verb != "ws":
                return False, "direct edl call with verb %s (only ws is expected)" % verb
        lun = int(opts.get("lun", 0))
        if verb == "ws":
            start, src = int(args[1]), self.path(args[2])
            nsec = self.dev_write_file(lun, start, src)
            return True, "Wrote %s to sector %d (%d sectors, LUN%d)." % (args[2], start, nsec, lun)
        if verb == "rs":
            start, nsec, dst = int(args[1]), int(args[2]), self.path(args[3])
            self.dev_read_to(lun, start, nsec, dst)
            return True, "Dumped sector %d with sector count %d (LUN%d)." % (start, nsec, lun)
        if verb == "printgpt":
            _, g = self.bk_gpt(lun)
            if g is None:
                return False, "no GPT"
            self.last_print = (lun, g)
            return True, "LUN%d: %d partitions, totalsectors %d" % (lun, len(g.partentries), g.totalsectors)
        if verb == "rl":
            out = self.path(args[1])
            skip = opts.get("skip", "").split(",") if opts.get("skip") else []
            nfiles = 0
            for l in range(6):
                data, g = self.bk_gpt(l)
                if g is None:
                    break
                d = os.path.join(out, "lun%d" % l)
                os.makedirs(d, exist_ok=True)
                with open(os.path.join(d, "gpt_main%d.bin" % l), "wb") as f:
                    f.write(data)
                with open(os.path.join(d, "gpt_backup%d.bin" % l), "wb") as f:
                    f.write(data[2 * SS:])
                skipped = []
                for sp in skip:
                    flt = fnmatch.filter(g.partentries, sp)
                    if flt:
                        skipped.append(flt[0])
                for name, pe in g.partentries.items():
                    if name in skipped:
                        continue
                    self.dev_read_to(l, pe.sector, pe.sectors, os.path.join(d, name + ".bin"))
                    nfiles += 1
            return True, "%d partition files" % nfiles
        if verb == "reset":
            return True, "reset (emulated: no effect on the images)"
        if verb == "getstorageinfo":
            return "NOT SIMULATED", "getstorageinfo needs the unit"
        return False, "verb %s is not emulated" % verb

    # -- one command cell ----------------------------------------------------------
    @staticmethod
    def split_outside_quotes(text, sep):
        out, cur, q, i = [], [], None, 0
        while i < len(text):
            c = text[i]
            if q:
                if c == q:
                    q = None
                cur.append(c)
                i += 1
                continue
            if c in "'\"":
                q = c
                cur.append(c)
                i += 1
                continue
            if text.startswith(sep, i):
                out.append("".join(cur))
                cur = []
                i += len(sep)
                continue
            cur.append(c)
            i += 1
        out.append("".join(cur))
        return out

    def run_cell(self, run, step, cell, expect=None):
        if cell.strip() == "-":
            res(run, step, cell, "owner action", "NOT SIMULATED", "owner action on the unit")
            return True
        allok = True
        for sub in self.split_outside_quotes(cell, " && "):
            sub = sub.strip()
            pipe_out = None
            parts = self.split_outside_quotes(sub, " | tee ")
            if len(parts) == 2:
                sub, pipe_out = parts
            for k, v in self.vars.items():
                sub = sub.replace("$" + k, v)
            words = shlex.split(sub)
            if words[0] == "export":
                for w in words[1:]:
                    k, v = w.split("=", 1)
                    self.vars[k] = v
                res(run, step, sub, "shell", True, "variables %s" % ",".join(self.vars))
                continue
            if words[0] == "mkdir":
                for d in words[2:]:
                    os.makedirs(self.path(d), exist_ok=True)
                res(run, step, sub, "shell", True, "made %d folders" % (len(words) - 2))
                continue
            if words[0] == "shasum":
                got = hashlib.sha256(open(self.path(words[-1]), "rb").read()).hexdigest()
                ok = got == LOADER_SHA
                res(run, step, sub, "host", ok, "loader sha256 %s" % got)
                allok &= ok
                continue
            if words[0] == "command":
                res(run, step, sub, "host", "NOT SIMULATED", "tool lookup on the bench Mac")
                continue
            if words[0] in ("adb", "fastboot"):
                res(run, step, sub, "unit", "NOT SIMULATED", "needs the unit")
                continue
            if words[0] == "python3" and words[1] == "boot/gpt_layout/bench_host.py":
                cmd = [sys.executable, "-I", os.path.join(HERE, "bench_host.py")]
                for old, new in self.map.items():
                    cmd += ["--map", "%s=%s" % (old, new)]
                cmd += words[2:]
                r = subprocess.run(cmd, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, text=True)
                last = r.stdout.strip().splitlines()[-1] if r.stdout.strip() else ""
                ok = r.returncode == 0
                if expect == "check-fresh-sim":
                    # The simulated pre-change state is a model; record the
                    # FAIL rows of check-fresh as detail.
                    fails = [l for l in r.stdout.splitlines() if "\tFAIL\t" in l]
                    res(run, step, sub, "host (real)", ok, "%s; FAIL rows: %s" % (last, [f.split("\t")[0] for f in fails]))
                else:
                    res(run, step, sub, "host (real)", ok, last)
                allok &= ok
                continue
            if words[0] == "python3":
                res(run, step, sub, "unit", "NOT SIMULATED", "bench tool (CAN keep-alive)")
                continue
            if words[0] in ("edl", "work/d66_check/edl"):
                ok, detail = self.edl(words[1:], words[0] != "edl")
                if ok is True and expect and words[1] == "printgpt":
                    ok, detail = self.check_print(expect, detail)
                res(run, step, sub, "edl (emulated)" if words[0] == "edl" else "wrapper+edl", ok, detail)
                if pipe_out:
                    pass
                allok &= ok is True or ok == "NOT SIMULATED"
                continue
            res(run, step, sub, "unknown", False, "command not understood")
            allok = False
        return allok

    def check_print(self, expect, detail):
        lun, g = self.last_print
        want = expect.get(lun)
        if want is None:
            return True, detail
        n, name, off, length = want
        pe = g.partentries.get(name)
        ok = len(g.partentries) == n and pe is not None and pe.sector * SS == off and pe.sectors * SS == length
        return ok, "%s; %s at 0x%x length 0x%x" % (detail, name, pe.sector * SS if pe else -1,
                                                    pe.sectors * SS if pe else -1)

    def run_table(self, run, table, steps=None, expect=None):
        with open(os.path.join(HERE, table), encoding="utf-8") as f:
            rows = list(csv.DictReader(f, delimiter="\t", quoting=csv.QUOTE_NONE))
        ok = True
        for r in rows:
            if steps and not steps(r):
                continue
            e = (expect or {}).get(r["step"])
            ok &= self.run_cell(run, r["step"], r["exact command"], e)
        return ok


# ---------------------------------------------------------------------------
# State model and checks
# ---------------------------------------------------------------------------
def build_prestate(sim):
    os.makedirs(sim.dev, exist_ok=True)
    for lun, total in TOTAL.items():
        with open(sim.img(lun), "wb") as f:
            f.truncate(total * SS)
    for lun in range(6):
        gm = open(os.path.join(ROOT, REF, "lun%d" % lun, "gpt_main%d.bin" % lun), "rb").read()
        sim.dev_write(lun, 0, gm + bytes(6 * SS - len(gm)))
        if lun in (0, 4):
            sim.dev_write_file(lun, TOTAL[lun] - 5, os.path.join(HERE, "images", "lun%d_gpt_backup_orig.bin" % lun))
        _, g = sim.bk_gpt(lun)
        for name, pe in g.partentries.items():
            src = os.path.join(ROOT, REF, "lun%d" % lun, name + ".bin")
            if os.path.exists(src):
                sim.dev_write_file(lun, pe.sector, src)
    # 2026-12-23 changes after the backup (results.tsv E13, E14, E19, E20).
    sim.dev_write_file(0, 1033209, os.path.join(ROOT, "source/firmware/stock_usb_device_patch_20261223/blocks_9201_9204_new.bin"))
    sim.dev_write_file(4, 82102, os.path.join(ROOT, "source/firmware/stock_usb_device_patch_20261223/vbmeta_a_hashtree_disabled.bin"))
    twrp = os.path.join(ROOT, "source/software/twrp/out/twrp_gt6_fromsrc_twrp11_v5_usbdev.img")
    sim.dev_write_file(0, 1581576, twrp)
    sim.dev_write_file(0, 1606152, twrp)
    # Markers (0xA5) in the old userdata area and in LUN4 free space, at the
    # places that the procedure must overwrite or zero.
    mark = b"\xa5" * (1 << 20)
    for lun, lba in ((0, 2198056), (0, 6937600), (0, 6316832), (0, 6317056), (0, 6300416), (4, 241920), (4, 311552)):
        sim.dev_write(lun, lba, mark)


def snapshot(sim):
    """Hash the regions that a rollback must restore."""
    snap = {}
    for lun in range(6):
        if lun in (1, 2, 3, 5):
            snap["LUN%d whole" % lun] = sim.dev_sha(lun, 0, TOTAL[lun])
            continue
        snap["LUN%d head" % lun] = sim.dev_sha(lun, 0, 6)
        snap["LUN%d tail" % lun] = sim.dev_sha(lun, TOTAL[lun] - 5, 5)
        _, g = sim.bk_gpt(lun)
        for name, pe in g.partentries.items():
            if name == "userdata":
                continue
            snap["LUN%d %s" % (lun, name)] = sim.dev_sha(lun, pe.sector, pe.sectors)
    return snap


def compare(run, a, b, step):
    diff = [k for k in a if a[k] != b.get(k)]
    res(run, step, "-", "state compare", not diff, "%d regions; differ: %s" % (len(a), diff[:8]))
    return not diff


def end_state_checks(sim, run, fresh_sha):
    # GPT parse with the validator's parser and with bkerler, against the images.
    for lun in (0, 4):
        head = sim.dev_read(lun, 0, 6)
        tail = sim.dev_read(lun, TOTAL[lun] - 5, 5)
        hp = open(os.path.join(HERE, "images", "lun%d_gpt_primary.bin" % lun), "rb").read()
        bp = open(os.path.join(HERE, "images", "lun%d_gpt_backup.bin" % lun), "rb").read()
        res(run, "E.gpt%d" % lun, "-", "end state", head == hp and tail == bp,
            "LUN%d head and tail equal to the GPT images" % lun)
    tgt = {}
    with open(os.path.join(HERE, "target_layout.tsv"), encoding="utf-8") as f:
        for r in csv.DictReader(f, delimiter="\t"):
            if r["index"] != "-" and r["type_guid"] != "00000000-0000-0000-0000-000000000000":
                tgt.setdefault(int(r["lun"]), {})[r["name"]] = (int(r["first_lba"]), int(r["sectors"]))
    for lun in (0, 4):
        _, g = sim.bk_gpt(lun)
        got = {n: (pe.sector, pe.sectors) for n, pe in g.partentries.items()}
        res(run, "E.bk%d" % lun, "-", "end state", got == tgt[lun],
            "bkerler gpt.py on the device image: %d partitions equal to target_layout.tsv" % len(got))
    # Data at the new places.
    lay = tgt[0]
    checks = []
    for name in ("privdata1", "privdata2", "recovery_a", "recovery_b", "vbmeta_system_a", "vbmeta_system_b"):
        s, n = lay[name]
        checks.append((name, sim.dev_sha(0, s, n) == fresh_sha[name]))
    s, n = lay["super"]
    checks.append(("super first 6 GiB", sim.dev_sha(0, s, 1572864) == fresh_sha["super"]))
    for name in ("vbmeta_system_dlkm_a", "vbmeta_system_dlkm_b", "vbmeta_vendor_dlkm_a", "vbmeta_vendor_dlkm_b",
                 "android_esp_a", "android_esp_b"):
        s, n = lay[name]
        checks.append((name + " zero", not any(sim.dev_read(0, s, n))))
    s, _ = lay["userdata"]
    checks.append(("userdata head zero", not any(sim.dev_read(0, s, 256))))
    s, n = lay["metadata"]
    sb = sim.dev_read(0, s, 1)[1024:1024 + 256]
    checks.append(("metadata ext4 magic", struct.unpack_from("<H", sb, 0x38)[0] == 0xEF53 and
                   struct.unpack_from("<I", sb, 4)[0] == 16384))
    s, _ = lay["privdata2"]
    checks.append(("privdata2 magic", sim.dev_read(0, s, 1)[:12] == b"[zxw_Config]"))
    for name in ("vendor_boot_a", "vendor_boot_b", "init_boot_a", "init_boot_b"):
        s, n = tgt[4][name]
        checks.append((name + " zero", not any(sim.dev_read(4, s, n))))
    bad = [c for c, ok in checks if not ok]
    res(run, "E.data", "-", "end state", not bad, "%d data checks; bad: %s" % (len(checks), bad))
    # LP metadata at the new super place.
    s, _ = lay["super"]
    tmp = os.path.join(sim.work, "super_head.bin")
    sim.dev_read_to(0, s, 32, tmp)
    sys.path.insert(0, HERE)
    import bench_host
    d = bench_host.lp_parse(tmp)
    ok = d["geometry_magic"] and d["metadata_magic"] and d["header_sha_ok"] and d["tables_sha_ok"] and \
        d["max_extent_end"] <= lay["super"][1] * SS
    res(run, "E.lp", "-", "end state", ok, "LP metadata at LBA %d: block device size %d, alignment %d, alignment_offset %d, "
        "max extent end %d <= %d" % (s, d["block_device_size"], d["alignment"], d["alignment_offset"],
                                     d["max_extent_end"], lay["super"][1] * SS))


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--work", required=True, help="empty work folder outside the project")
    ap.add_argument("--edl-gpt-py", required=True, help="bkerler/edl edlclient/Library/gpt.py")
    ap.add_argument("--out", default=os.path.join(HERE, "simulation_results.tsv"))
    a = ap.parse_args()
    if os.path.realpath(a.work).startswith(os.path.realpath(ROOT)):
        raise SystemExit("the work folder must be outside the project")
    t0 = time.time()
    sim = Sim(a.work, a.edl_gpt_py)
    build_prestate(sim)
    pre = snapshot(sim)
    res("setup", "S0", "-", "model", True, "pre-change state built: %d regions hashed" % len(pre))

    expect = {
        "B02": {0: (14, "super", 8712 * SS, 6 << 30)},
        "X01": {0: (20, "super", 8960 * SS, 24 << 30), 4: (60, "vendor_boot_a", 241920 * SS, 128 << 20)},
        "B06": "check-fresh-sim",
    }
    sim.run_table("forward", "procedure.tsv", expect=expect)
    fresh_sha = {}
    for name in ("privdata1", "privdata2", "recovery_a", "recovery_b", "vbmeta_system_a", "vbmeta_system_b", "super"):
        fresh_sha[name] = hashlib.sha256(open(os.path.join(sim.map[FRESH], "lun0", name + ".bin"), "rb").read()).hexdigest()
    end_state_checks(sim, "forward", fresh_sha)
    post_fw = snapshot(sim)
    unchanged = [k for k in pre if k.startswith(("LUN1", "LUN2", "LUN3", "LUN5"))]
    res("forward", "E.other", "-", "state compare", all(pre[k] == post_fw[k] for k in unchanged),
        "LUN1/2/3/5 whole images unchanged (%d)" % len(unchanged))
    fw4 = [k for k in pre if k.startswith("LUN4 ") and k not in ("LUN4 head", "LUN4 tail")]
    res("forward", "E.lun4", "-", "state compare", all(pre[k] == post_fw.get(k) for k in fw4),
        "LUN4 old partitions (%d) unchanged" % len(fw4))

    # Negative tests: the checks must detect a wrong byte and a changed GPT.
    s5 = 6316800
    orig = sim.dev_read(0, s5, 1)
    sim.dev_write(0, s5, bytes([orig[0] ^ 0xFF]) + orig[1:])
    with open(os.path.join(HERE, "procedure.tsv"), encoding="utf-8") as f:
        w5v = [r for r in csv.DictReader(f, delimiter="\t", quoting=csv.QUOTE_NONE) if r["step"] == "W05.v"][0]
    before = len(RESULTS)
    sim.run_cell("negative", "W05.v", w5v["exact command"])
    got = RESULTS[before + 1][4]
    RESULTS[before + 1] = RESULTS[before + 1][:4] + ("FAIL (expected)",) + RESULTS[before + 1][5:]
    res("negative", "N1", "-", "detection", got == "FAIL", "one changed byte in vbmeta_system_a: verify W05 gave %s" % got)
    sim.dev_write(0, s5, orig)
    gm = os.path.join(sim.map[FRESH], "lun0", "gpt_main0.bin")
    keep = open(gm, "rb").read()
    bad = bytearray(keep)
    bad[2 * SS + 6 * 128 + 48] ^= 0x01          # one attribute bit of recovery_a
    open(gm, "wb").write(bytes(bad))
    r = subprocess.run([sys.executable, "-I", os.path.join(HERE, "bench_host.py"), "--map",
                        "%s=%s" % (FRESH, sim.map[FRESH]), "--map", "%s=%s" % (BENCH, sim.map[BENCH]),
                        "check-fresh"], stdout=subprocess.PIPE, stderr=subprocess.STDOUT, text=True)
    hit = "gpt_main_lun0\t" in r.stdout and "gpt_main_lun0\tfresh LUN0 primary GPT dump equal to edl_backup_20261223\tFAIL" in r.stdout
    res("negative", "N2", "-", "detection", hit and r.returncode == 1,
        "changed attribute bit in the fresh gpt_main0.bin: check-fresh exit %d, gpt_main_lun0 FAIL=%s" % (r.returncode, hit))
    open(gm, "wb").write(keep)
    subprocess.run([sys.executable, "-I", os.path.join(HERE, "bench_host.py"), "--map",
                    "%s=%s" % (FRESH, sim.map[FRESH]), "--map", "%s=%s" % (BENCH, sim.map[BENCH]),
                    "check-fresh"], stdout=subprocess.PIPE, stderr=subprocess.STDOUT, text=True)

    rb_expect = {"RA14": {0: (14, "super", 8712 * SS, 6 << 30), 4: (56, "abl_a", 56838 * SS, 1 << 20)}}
    sim.run_table("rollbackA", "rollback.tsv", steps=lambda r: r["step"].startswith("RA") or r["step"] == "R00",
                  expect=rb_expect)
    after_a = snapshot(sim)
    compare("rollbackA", pre, after_a, "C.A")
    zero = not any(sim.dev_read(0, 2198056, 256))
    res("rollbackA", "C.A.ud", "-", "state compare", zero, "old userdata head (LBA 2198056) zero")

    sim.run_table("forward2", "procedure.tsv", steps=lambda r: r["step"].startswith("W"))
    sim.run_table("rollbackB", "rollback.tsv", steps=lambda r: r["step"] == "RA00")
    sim.run_table("rollbackB", "rollback.tsv", steps=lambda r: r["step"].startswith("RB"))
    sim.run_table("rollbackB", "rollback.tsv", steps=lambda r: r["step"] in ("RA14", "RA15"), expect=rb_expect)
    after_b = snapshot(sim)
    compare("rollbackB", pre, after_b, "C.B")
    res("rollbackB", "C.B.ud", "-", "state compare", not any(sim.dev_read(0, 2198056, 256)),
        "old userdata head (LBA 2198056) zero")
    res("all", "T", "-", "time", True, "%.0f s" % (time.time() - t0))

    with open(a.out, "w", encoding="utf-8") as f:
        f.write("run\tstep\tcommand\tsimulated as\tresult\tdetail\n")
        for r in RESULTS:
            f.write("\t".join(str(x).replace("\t", " ") for x in r) + "\n")
    nf = sum(1 for r in RESULTS if r[4] == "FAIL")
    print("results: %d rows, %d FAIL, %d PASS, %d NOT SIMULATED -> %s" % (
        len(RESULTS), nf, sum(1 for r in RESULTS if r[4] == "PASS"),
        sum(1 for r in RESULTS if r[4] == "NOT SIMULATED"), a.out))
    return 1 if nf else 0


if __name__ == "__main__":
    sys.exit(main())
