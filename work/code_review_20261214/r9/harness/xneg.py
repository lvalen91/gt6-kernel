#!/usr/bin/env python3
"""Negative tests of xcheck.py: bad LT8918 "W " cells, old and new script.

usage: xneg.py <re dir> <i2c dir> <old xcheck.py> <new xcheck.py>
               <gen_cam_tables.py> <generator dir>

For each case, the script makes a copy of the 3 input TSV files in a temporary
dir. It changes the value/mask cell of one LT8918 step. Then it runs the old
xcheck.py, the new xcheck.py and gen_cam_tables.py on the copy. The C files
are the project files. The script writes only into the temporary dir.
"""
import csv, os, shutil, subprocess, sys, tempfile
re_dir, i2c, old, new, gen, gdir = sys.argv[1:7]
FILES = ["kernel/pr2000/spec_registers.tsv", "kernel/lt8918/spec_registers.tsv",
         "vendor/ais_camera/register_tables.tsv"]
LT = FILES[1]
def run(cmd):
    p = subprocess.run(cmd, capture_output=True, text=True)
    out = (p.stdout + p.stderr).strip().split("\n")
    return p.returncode, out[-1][:110]
def case(name, step, fn):
    d = tempfile.mkdtemp()
    try:
        for f in FILES:
            os.makedirs(os.path.dirname(os.path.join(d, f)), exist_ok=True)
            shutil.copy(os.path.join(re_dir, f), os.path.join(d, f))
        p = os.path.join(d, LT)
        with open(p, newline="") as f:
            rows = list(csv.reader(f, delimiter="\t"))
        col = rows[0].index("value/mask")
        before = after = None
        for r in rows[1:]:
            if r[0] == str(step):
                before = r[col]; r[col] = fn(r[col]); after = r[col]
        with open(p, "w", newline="") as f:
            csv.writer(f, delimiter="\t", lineterminator="\n").writerows(rows)
        o = run([sys.executable, "-I", old, d, i2c + "/pr2000.c", i2c + "/lt8918.c"])
        n = run([sys.executable, "-I", new, d, i2c + "/pr2000.c", i2c + "/lt8918.c"])
        # gen_cam_tables.py reads comment_overrides.tsv from its own dir.
        g = run([sys.executable, "-I", gen, d, gdir + "/pr2000.c.in", os.path.join(d, "pr.c"),
                 gdir + "/lt8918.c.in", os.path.join(d, "lt.c")])
        print("%s\tstep %d\t%s -> %s\told xcheck exit=%d [%s]\tnew xcheck exit=%d [%s]\tgen exit=%d [%s]"
              % (name, step, ascii(before), ascii(after), o[0], o[1], n[0], n[1], g[0], g[1]))
    finally:
        shutil.rmtree(d)
C, W = int(sys.argv[7]), int(sys.argv[8])
case("N0 no change (copy written with csv.writer)", C, lambda v: v)
case("N1 computed cell, newline at the end", C, lambda v: v + "\n")
case("N2 computed cell, space at the end", C, lambda v: v + " ")
case("N3 computed cell, tab at the end", C, lambda v: v + "\t")
case("N4 computed cell, non-ASCII character", C, lambda v: v + "é")
case("N5 computed cell, space after 'W '", C, lambda v: "W  " + v[2:])
case("N6 computed cell, only 'W '", C, lambda v: "W ")
case("N7 fixed write cell 'W 0xNN', newline at the end", W, lambda v: v + "\n")
case("N8 fixed write cell 'W 0xNN', space at the end", W, lambda v: v + " ")
case("N9 fixed write cell 'W 0xNN', tab at the end", W, lambda v: v + "\t")
case("N10 fixed write cell 'W 0xNN', non-ASCII character", W, lambda v: v + "é")
