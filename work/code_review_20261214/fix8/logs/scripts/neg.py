#!/usr/bin/env python3
"""Negative tests of gen_cam_tables.py: old generator and new generator.

usage: neg.py <re dir> <old generator dir> <new generator dir> <work dir>
Each case changes one "value/mask" cell of a copy of the LT8918 spec TSV.
The script prints the exit code and the first stderr line of each run.
"""
import os
import shutil
import subprocess
import sys

RE, OLD, NEW, WORK = sys.argv[1:5]
INPUTS = ["kernel/pr2000/spec_registers.tsv", "kernel/lt8918/spec_registers.tsv",
          "vendor/ais_camera/register_tables.tsv"]
# id, step, new cell text, expected new exit code, note
CASES = [
    ("C0", None, None, 0, "control: no change"),
    ("C1", 39, "W hact/256 (default 0x04)", 0, "control: good computed cell"),
    ("C2", 7, "W 0x61", 0, "control: good constant cell"),
    ("C3", 39, "W x", 0, "control: computed cell with 1 character"),
    ("N1", 7, "W 0x60\n", 1, "item 4: constant cell with a newline at the end (fix7_verify V6)"),
    ("N2", 7, "W 0x60 ", 1, "item 4: constant cell with a space at the end"),
    ("N3", 39, "W hact/256 (default 0x03)\n", 1, "item 4: computed cell with a newline at the end"),
    ("N4", 39, "W hact/256 (default 0x03)\t", 1, "item 4: computed cell with a tab at the end"),
    ("N5", 39, "W hact/256\n(default 0x03)", 1, "item 4: computed cell with a newline in the text"),
    ("N6", 39, "W  hact/256", 1, "item 4: computed cell with 2 spaces after W"),
    ("N7", 39, "W ", 1, "item 4: W and a space only"),
    ("N8", 39, "W 0x10 */ x", 1, "item 5: comment text with */ (fix7_verify V8)"),
    ("N9", 39, "W 0x10 /* x", 1, "item 5: comment text with /*"),
    ("N10", 39, "W hacté/256", 1, "item 5: character that is not ASCII (fix7_verify V9)"),
    ("N11", 39, "W ;x", 1, "item 5: no comment text before the first ;"),
    ("N12", 39, "W a/256; b */", 0, "*/ after the first ; is not in the comment: permitted"),
    ("N13", 95, "W 0x10 if FlagNormalMode */ else 0x0c", 0, "step 95 has an override row: the spec text is not in the comment"),
    ("N14", 95, "W 0x10 if FlagNormalMode else 0x0c\n", 1, "item 4 applies also to a step with an override row"),
]


def quote(cell):
    if any(c in cell for c in '"\n\r\t'):
        return '"' + cell.replace('"', '""') + '"'
    return cell


def make_re(dst, step, cell):
    for rel in INPUTS:
        os.makedirs(os.path.dirname(dst + "/" + rel), exist_ok=True)
        shutil.copyfile(RE + "/" + rel, dst + "/" + rel)
    if step is None:
        return
    p = dst + "/kernel/lt8918/spec_registers.tsv"
    with open(p, newline="", encoding="utf-8") as f:
        lines = f.read().split("\n")
    hdr = lines[0].split("\t")
    col = hdr.index("value/mask")
    hits = [i for i, ln in enumerate(lines) if ln.split("\t")[0] == str(step)]
    assert len(hits) == 1, hits
    cells = lines[hits[0]].split("\t")
    cells[col] = quote(cell)
    lines[hits[0]] = "\t".join(cells)
    with open(p, "w", newline="", encoding="utf-8") as f:
        f.write("\n".join(lines))


def run(gen, redir, out):
    os.makedirs(out, exist_ok=True)
    r = subprocess.run([sys.executable, "-I", gen + "/gen_cam_tables.py", redir,
                        NEW + "/pr2000.c.in", out + "/pr2000.c",
                        NEW + "/lt8918.c.in", out + "/lt8918.c"],
                       capture_output=True)
    with open(out + "/gen_out.tsv", "wb") as f:
        f.write(r.stdout)
    err = r.stderr.decode("utf-8", "replace").strip().split("\n")
    return r.returncode, err[-1] if err != [""] else "-"


def line_of(path, needle):
    if not os.path.isfile(path):
        return "no file"
    with open(path, "rb") as f:
        for n, ln in enumerate(f.read().split(b"\n"), start=1):
            if needle in ln:
                return "%d:%r" % (n, ln.decode("utf-8", "replace"))
    return "no line"


bad = 0
print("id\tstep\tcell (repr)\told exit\tnew exit\texpected new exit\tresult\tnote")
for cid, step, cell, exp, note in CASES:
    redir = WORK + "/" + cid + "/re"
    make_re(redir, step, cell)
    oc, oerr = run(OLD, redir, WORK + "/" + cid + "/old")
    nc, nerr = run(NEW, redir, WORK + "/" + cid + "/new")
    ok = nc == exp
    same = "-"
    if oc == 0 and nc == 0:
        same = "old and new output equal: %s" % all(
            open(WORK + "/%s/old/%s" % (cid, n), "rb").read()
            == open(WORK + "/%s/new/%s" % (cid, n), "rb").read()
            for n in ("pr2000.c", "lt8918.c", "gen_out.tsv"))
        ok = ok and same.endswith("True")
    bad += not ok
    print("%s\t%s\t%r\t%d\t%d\t%d\t%s\t%s" % (cid, step, cell, oc, nc, exp,
                                             "PASS" if ok else "FAILED", note))
    print("  old stderr: %s" % oerr)
    print("  new stderr: %s" % nerr)
    print("  %s" % same)
    if step is not None:
        tag = ("/* step %d" % step).encode()
        print("  old lt8918.c line: %s" % (line_of(WORK + "/%s/old/lt8918.c" % cid, tag) if oc == 0 else "-"))
        print("  new lt8918.c line: %s" % (line_of(WORK + "/%s/new/lt8918.c" % cid, tag) if nc == 0 else "-"))
print("cases=%d failed=%d" % (len(CASES), bad))
sys.exit(1 if bad else 0)
