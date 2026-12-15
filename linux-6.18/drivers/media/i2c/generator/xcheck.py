#!/usr/bin/env python3
"""Independent check: parse the C tables and compare them with the RE TSVs."""
import csv, re, sys
base, prc, ltc = sys.argv[1:4]
def tsv(p):
    with open(p, newline="") as f:
        return list(csv.DictReader(f, delimiter="\t"))
pr = tsv(base + "/kernel/pr2000/spec_registers.tsv")
lt = {int(r["step"]): r for r in tsv(base + "/kernel/lt8918/spec_registers.tsv")}
ais = tsv(base + "/vendor/ais_camera/register_tables.tsv")
def ctables(path):
    src = open(path).read()
    out = {}
    for m in re.finditer(r"static const struct (\w+) (\w+)\[\] = \{(.*?)\n\};", src, re.S):
        out[m.group(2)] = (m.group(1), m.group(3))
    return out
fail = 0; n = 0
pt = ctables(prc)
names = {"pr2000_init_regs": "REG_INIT_ARRAY", "pr2000_ntsc_regs": "NTSC_480I_25HZ",
         "pr2000_pal_regs": "PAL_576I_25HZ", "pr2000_ahd720p25_regs": "AHD_720P_25HZ",
         "pr2000_ahd1080p25_regs": "AHD_1080P_25HZ", "pr2000_ahd720p60_regs": "AHD_720P_60HZ",
         "pr2000_ahd1080p30_regs": "AHD_1080P_30HZ", "pr2000_ahd720p30_regs": "AHD_720P_30HZ",
         "pr2000_pal60_regs": "PAL60_480I_60HZ"}
for cn, fn in names.items():
    c = [(int(a, 16), int(b, 16)) for a, b in re.findall(r"\{ (0x\w+), (0x\w+) \}", pt[cn][1])]
    t = [(int(r["reg"], 16), int(r["value/mask"], 16)) for r in pr if r["function"] == fn]
    assert t[-1] == (0xff, 0xff); t = t[:-1]
    n += len(c)
    if c != t: fail += 1; print("MISMATCH", cn)
for cn, (st, body) in list(pt.items()) + list(ctables(ltc).items()):
    m = re.match(r"(pr2000|lt8918)_ais_(\w+?)(\d?)_regs$", cn)
    if not m: continue
    be, kind, num = m.groups()
    tblname = {"init1": "init_setting_part1", "init2": "init_setting_part2", "detect": "detect_probe_write"}.get(kind + num, None)
    if tblname is None:
        tblname = ("%s_stream_camera_status_%s" % (kind, num)) if num else ("%s_stream" % kind)
    if kind == "init": tblname = "init_setting_part" + num
    c = [(int(a, 16), int(b, 16)) for a, b in re.findall(r"\{ (0x\w+), (0x\w+) \}", body)]
    t = [(int(r["reg"], 16), int(r["value"], 16)) for r in ais if r["backend"] == be and r["table"] == tblname]
    n += len(c)
    if not t or c != t: fail += 1; print("MISMATCH", cn, tblname)
# The cell rules of gen_cam_tables.py (HEX8, WRITE, COMPUTED). Each pattern
# must match the full cell text. Use fullmatch().
HEX8 = re.compile(r"0x[0-9a-f]{2}")
WRITE = re.compile(r"W (0x[0-9a-f]{2})")
COMPUTED = re.compile(r"W [!-~](?:[ -~]*[!-~])?")
def bad(st, v):
    sys.stderr.write("xcheck: bad cell at lt8918 step %d (%r)\n" % (st, v))
    sys.exit(2)
lsrc = open(ltc).read()
for m in re.finditer(r"LT8918_(W|D|R|C)\(([^)]*)\),\s*/\* step (\d+)", lsrc):
    kind, args, st = m.group(1), [a.strip() for a in m.group(2).split(",")], int(m.group(3))
    r = lt[st]; v = r["value/mask"]; n += 1
    # Refuse each "W " cell that gen_cam_tables.py refuses.
    if v.startswith("W ") and not COMPUTED.fullmatch(v): bad(st, v)
    if kind == "W" and not (HEX8.fullmatch(v) or WRITE.fullmatch(v)): bad(st, v)
    ok = {"W": lambda: v.replace("W ", "") == args[1] and r["reg"] == args[0],
          "D": lambda: v == "msleep(%s)" % args[0],
          "R": lambda: v == "R" and r["reg"] == args[0],
          "C": lambda: r["reg"] == args[0] and int(args[1]) == st and v.startswith("W ") and not WRITE.fullmatch(v)}[kind]()
    if not ok: fail += 1; print("MISMATCH lt8918 step", st, args, v)
print("checked %d entries, %d mismatches" % (n, fail))
sys.exit(1 if fail else 0)
