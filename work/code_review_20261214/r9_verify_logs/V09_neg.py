import csv, io, os, shutil, subprocess, sys, tempfile
proj, gdir = sys.argv[1:3]
cases = [
 ("V0 control (no change)", None, None),
 ("V1 C step 35 -> 'W 0x05' (WRITE cell in a C entry)", 35, "W 0x05"),
 ("V2 C step 35 -> '0x05' (HEX8 cell in a C entry)", 35, "0x05"),
 ("V3 C step 35 -> 'W ' only", 35, "W "),
 ("V4 C step 35 -> internal tab", 35, "W (hs+hbp)/256\t(default 0x00)"),
 ("V5 C step 35 -> leading space after W", 35, "W  (hs+hbp)/256"),
 ("V6 W step 8 -> 'W 0x1' (short hex)", 8, "W 0x1"),
 ("V7 W step 8 -> 'W 0X01' (upper case)", 8, "W 0X01"),
 ("V8 W step 8 -> 'W 0x02' (other value)", 8, "W 0x02"),
 ("V9 W step 8 -> '0x01' (bare HEX8, same value)", 8, "0x01"),
 ("V10 W step 8 -> 'W 0x01 ' (space at end)", 8, "W 0x01 "),
 ("V11 W step 8 -> 'W 0x01\\r' (CR at end)", 8, "W 0x01\r"),
]
for name, step, val in cases:
    d = tempfile.mkdtemp()
    base = os.path.join(d, "re")
    for sub in ("kernel/pr2000", "kernel/lt8918", "vendor/ais_camera"):
        os.makedirs(os.path.join(base, sub))
    shutil.copy(os.path.join(proj, "re/kernel/pr2000/spec_registers.tsv"), os.path.join(base, "kernel/pr2000"))
    shutil.copy(os.path.join(proj, "re/vendor/ais_camera/register_tables.tsv"), os.path.join(base, "vendor/ais_camera"))
    src = os.path.join(proj, "re/kernel/lt8918/spec_registers.tsv")
    dst = os.path.join(base, "kernel/lt8918/spec_registers.tsv")
    if step is None:
        shutil.copy(src, dst)
    else:
        rows = list(csv.reader(open(src, newline=""), delimiter="\t"))
        h = rows[0]; si = h.index("step"); vi = h.index("value/mask"); hit = 0
        for r in rows[1:]:
            if r and r[si] == str(step):
                r[vi] = val; hit += 1
        assert hit == 1
        with open(dst, "w", newline="") as f:
            csv.writer(f, delimiter="\t", lineterminator="\n").writerows(rows)
    # copy extra re files that gen_cam_tables.py may need
    for extra in ("kernel/lt8918", "kernel/pr2000"):
        for fn in os.listdir(os.path.join(proj, "re", extra)):
            p = os.path.join(base, extra, fn)
            if not os.path.exists(p) and os.path.isfile(os.path.join(proj, "re", extra, fn)):
                shutil.copy(os.path.join(proj, "re", extra, fn), p)
    x = subprocess.run([sys.executable, "-I", os.path.join(gdir, "xcheck.py"), base,
                        os.path.join(proj, "linux-6.18/drivers/media/i2c/pr2000.c"),
                        os.path.join(proj, "linux-6.18/drivers/media/i2c/lt8918.c")], capture_output=True, text=True)
    g = subprocess.run([sys.executable, "-I", os.path.join(gdir, "gen_cam_tables.py"), base,
                        os.path.join(gdir, "pr2000.c.in"), os.path.join(d, "pr2000.c"),
                        os.path.join(gdir, "lt8918.c.in"), os.path.join(d, "lt8918.c")], capture_output=True, text=True)
    geq = ""
    if g.returncode == 0:
        geq = " gen_lt8918_equal=%s" % (open(os.path.join(d, "lt8918.c")).read() == open(os.path.join(proj, "linux-6.18/drivers/media/i2c/lt8918.c")).read())
    print("%s | xcheck exit=%d out=%r err=%r | gen exit=%d%s" % (name, x.returncode, x.stdout.strip()[-60:], x.stderr.strip()[:60], g.returncode, geq))
    shutil.rmtree(d)
