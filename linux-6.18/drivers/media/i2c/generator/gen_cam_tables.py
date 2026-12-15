#!/usr/bin/env python3
"""Generate the C register tables of pr2000.c and lt8918.c from the RE TSVs.

usage: gen_cam_tables.py <re dir> <pr2000 template> <pr2000 out>
                         <lt8918 template> <lt8918 out>

The templates hold the markers @@PR2000_TABLES@@ and @@LT8918_TABLES@@.
Every value comes from a TSV row. The script stops on any row that it cannot
classify.

The file comment_overrides.tsv in the dir of this script holds comment rules.
A row replaces the comment text of one computed LT8918 step. A row does not
change a table value. The script stops on a row that it cannot use.
"""
import csv
import os
import re
import sys

base = sys.argv[1]
PR_SPEC = base + "/kernel/pr2000/spec_registers.tsv"
LT_SPEC = base + "/kernel/lt8918/spec_registers.tsv"
AIS = base + "/vendor/ais_camera/register_tables.tsv"
OVERRIDES = os.path.join(os.path.dirname(os.path.abspath(__file__)),
                         "comment_overrides.tsv")
OVR_HDR = ["device", "step", "comment text", "evidence"]
# Each pattern below must match the full cell text. Use fullmatch().
OVR_TEXT = re.compile(r"[ -~]{1,40}")
# A step number has only the ASCII digits 0-9.
OVR_STEP = re.compile(r"[0-9]+")
HEX8 = re.compile(r"0x[0-9a-f]{2}")


def rows(path):
    with open(path, newline="") as f:
        r = csv.reader(f, delimiter="\t")
        hdr = next(r)
        out = []
        for line_no, row in enumerate(r, start=2):
            d = dict(zip(hdr, row))
            d["_line"] = line_no
            out.append(d)
        return out


def die(msg):
    sys.stderr.write("gen_cam_tables: " + msg + "\n")
    sys.exit(1)


def load_overrides(path):
    """Read the comment rules. Return {(device, step): comment text}."""
    if not os.path.isfile(path):
        die("no file " + path)
    with open(path, newline="") as f:
        raw = list(csv.reader(f, delimiter="\t"))
    if not raw or raw[0] != OVR_HDR:
        die("bad header in " + path)
    out = {}
    for line_no, row in enumerate(raw[1:], start=2):
        where = "%s line %d" % (path, line_no)
        # Count the columns of the raw row. Each row must have 4 columns.
        if len(row) != len(OVR_HDR):
            die("bad column count in " + where)
        r = dict(zip(OVR_HDR, row))
        if r["device"] != "lt8918" or not OVR_STEP.fullmatch(r["step"]):
            die("bad device or step in " + where)
        if not r["evidence"].strip():
            die("no evidence in " + where)
        key = (r["device"], int(r["step"]))
        if key in out:
            die("second row for one step in " + where)
        # Limits of the text after "step N: ": 1 to 40 printable ASCII
        # characters, and no "*/" or "/*". A comment from the spec TSV (see
        # the computed steps of the LT8918 part) has the same limits. That
        # text is the part of the cell before the first ";", without the
        # "W ". The script removes the spaces at the two ends of that text.
        # Then it cuts the text to 40 characters.
        text = r["comment text"]
        prefix = "step %d: " % key[1]
        if (not text.startswith(prefix) or "*/" in text or "/*" in text
                or not OVR_TEXT.fullmatch(text[len(prefix):])):
            die("bad comment text in " + where)
        out[key] = text
    return out


overrides = load_overrides(OVERRIDES)
used_overrides = set()

# ---------------------------------------------------------------- PR2000
pr = rows(PR_SPEC)
PR_TABLES = [
    # (C name, spec function, comment)
    ("pr2000_init_regs", "REG_INIT_ARRAY"),
    ("pr2000_ntsc_regs", "NTSC_480I_25HZ"),
    ("pr2000_pal_regs", "PAL_576I_25HZ"),
    ("pr2000_ahd720p25_regs", "AHD_720P_25HZ"),
    ("pr2000_ahd1080p25_regs", "AHD_1080P_25HZ"),
    ("pr2000_ahd720p60_regs", "AHD_720P_60HZ"),
    ("pr2000_ahd1080p30_regs", "AHD_1080P_30HZ"),
    ("pr2000_ahd720p30_regs", "AHD_720P_30HZ"),
    ("pr2000_pal60_regs", "PAL60_480I_60HZ"),
]


def emit_pr_table(cname, func):
    sel = [r for r in pr if r["function"] == func]
    if not sel:
        die("no rows for " + func)
    body = []
    term = None
    for r in sel:
        reg, val = r["reg"], r["value/mask"]
        if not HEX8.fullmatch(reg) or not HEX8.fullmatch(val):
            die("bad row %s" % r["step"])
        if reg == "0xff" and val == "0xff":
            term = r
            continue
        if term:
            die("row after terminator in " + func)
        body.append((reg, val))
    if not term:
        die("no terminator in " + func)
    first, last = sel[0], sel[-1]
    out = []
    out.append("/*\n * %s: kernel/pr2000/spec_registers.tsv steps %s-%s,\n"
               " * vmlinux %s..%s. The {0xff, 0xff} terminator (step %s)\n"
               " * is not copied.\n */" % (func, first["step"], last["step"],
                                          first["evidence vmlinux address"],
                                          last["evidence vmlinux address"],
                                          term["step"]))
    out.append("static const struct pr2000_reg %s[] = {" % cname)
    for i in range(0, len(body), 5):
        out.append("\t" + " ".join("{ %s, %s }," % p for p in body[i:i + 5]))
    out.append("};")
    return "\n".join(out), (func, first["step"], last["step"], len(body))


ais = rows(AIS)


def emit_ais(cname, backend, table, tsv_tag):
    sel = [r for r in ais if r["backend"] == backend and r["table"] == table]
    if not sel:
        die("no AIS rows for %s %s" % (backend, table))
    body = []
    for r in sel:
        reg = int(r["reg"], 16)
        val = r["value"]
        if reg > 0xff or not HEX8.fullmatch(val) or r["delay"] != "0":
            die("bad AIS row line %d" % r["_line"])
        body.append(("0x%02x" % reg, val))
    out = ["/*\n * AIS %s %s: vendor/ais_camera/register_tables.tsv lines %d-%d,\n"
           " * %s VA %s..%s.\n */" % (backend, table, sel[0]["_line"], sel[-1]["_line"],
                                    sel[0]["file"], sel[0]["va"], sel[-1]["va"])]
    out.append("static const struct %s %s[] = {" % (tsv_tag, cname))
    for i in range(0, len(body), 5):
        out.append("\t" + " ".join("{ %s, %s }," % p for p in body[i:i + 5]))
    out.append("};")
    return "\n".join(out), ("AIS " + backend + " " + table, sel[0]["_line"], sel[-1]["_line"], len(body))


trace = []
parts = []
for cname, func in PR_TABLES:
    s, t = emit_pr_table(cname, func)
    parts.append(s)
    trace.append(t)
for name, tbl in (("pr2000_ais_init1_regs", "init_setting_part1"),
                  ("pr2000_ais_init2_regs", "init_setting_part2")):
    s, t = emit_ais(name, "pr2000", tbl, "pr2000_reg")
    parts.append(s)
    trace.append(t)
for st in range(1, 9):
    for kind in ("start", "stop"):
        s, t = emit_ais("pr2000_ais_%s%d_regs" % (kind, st), "pr2000",
                        "%s_stream_camera_status_%d" % (kind, st), "pr2000_reg")
        parts.append(s)
        trace.append(t)
pr_frag = "\n\n".join(parts)

# ---------------------------------------------------------------- LT8918
lt = rows(LT_SPEC)
by_step = {int(r["step"]): r for r in lt}
MSLEEP = re.compile(r"msleep\(([0-9]+)\)")
WRITE = re.compile(r"W (0x[0-9a-f]{2})")
# A computed cell: "W ", then printable ASCII text that starts and ends with
# a character that is not a space.
COMPUTED = re.compile(r"W [!-~](?:[ -~]*[!-~])?")

LT_SEQS = [
    # C name, step list, comment
    ("lt8918_seq_probe", [1, 2], "lt8918_probe_setting (msm_sensor_match_id)"),
    ("lt8918_seq_i2c_enable", [6, 7, 8], "vdInit_LT8918L_State: inlined vdLT8918L_I2c_Enable"),
    ("lt8918_seq_check_id", [10, 11, 12, 13], "vdLT8918L_CheckID"),
    ("lt8918_seq_post_id", [9], "vdInit_LT8918L_State: delay after a good chip ID"),
    ("lt8918_seq_mlrx", list(range(14, 24)), "vdLT8918L_MLRX_Init"),
    ("lt8918_seq_input", list(range(24, 43)), "vdLT8918L_Input_Config (BT601)"),
    ("lt8918_seq_normal_resets", list(range(43, 53)), "vdLT8918L_Normal_Mode: inlined RX reset and TX DPHY logic reset"),
    ("lt8918_seq_video_check", list(range(53, 92)), "vdLT8918L_Video_check"),
    ("lt8918_seq_txpll", list(range(92, 112)), "vdLT8918L_TxPll_Output_Config"),
    ("lt8918_seq_txdphy", list(range(112, 132)), "vdLT8918L_TxDPhy_Config"),
    ("lt8918_seq_txprtcl", list(range(132, 149)), "vdLT8918L_TxPrtcl_Config"),
    ("lt8918_seq_dessc", list(range(149, 162)), "vdLT8918L_DesscPll_Init"),
    ("lt8918_seq_ptn", list(range(162, 181)), "vdLT8918L_PtnData_Config"),
    ("lt8918_seq_pattern_reset", list(range(181, 186)), "vdLT8918L_Pattern_Mode: inlined TX DPHY logic reset"),
]

calc_steps = []
lparts = []
for cname, steps, comment in LT_SEQS:
    ops = []
    for st in steps:
        r = by_step.get(st)
        if r is None:
            die("missing lt8918 step %d" % st)
        reg, val = r["reg"], r["value/mask"]
        m = MSLEEP.fullmatch(val)
        if reg == "-" and m:
            ops.append("LT8918_D(%s),\t\t/* step %d */" % (m.group(1), st))
            continue
        if reg == "0xff" and HEX8.fullmatch(val):
            ops.append("LT8918_W(0xff, %s),\t/* step %d bank */" % (val, st))
            continue
        if not HEX8.fullmatch(reg):
            die("bad reg at step %d" % st)
        if HEX8.fullmatch(val):
            ops.append("LT8918_W(%s, %s),\t/* step %d */" % (reg, val, st))
            continue
        m = WRITE.fullmatch(val)
        if m:
            ops.append("LT8918_W(%s, %s),\t/* step %d */" % (reg, m.group(1), st))
            continue
        if val == "R":
            ops.append("LT8918_R(%s),\t\t/* step %d */" % (reg, st))
            continue
        if val.startswith("W "):
            if not COMPUTED.fullmatch(val):
                die("bad computed cell at lt8918 step %d (%r)" % (st, val))
            # A row of comment_overrides.tsv replaces the text from the spec TSV.
            text = overrides.get(("lt8918", st))
            if text is None:
                ctext = val[2:].split(";")[0].strip()[:40]
                if ("*/" in ctext or "/*" in ctext
                        or not OVR_TEXT.fullmatch(ctext)):
                    die("bad comment text at lt8918 step %d (%r)" % (st, val))
                text = "step %d: %s" % (st, ctext)
            else:
                used_overrides.add(("lt8918", st))
            ops.append("LT8918_C(%s, %d),\t/* %s */" % (reg, st, text))
            calc_steps.append(st)
            continue
        die("cannot classify lt8918 step %d (%r)" % (st, val))
    contiguous = steps == list(range(steps[0], steps[-1] + 1))
    srange = ("%d-%d" % (steps[0], steps[-1]) if contiguous and len(steps) > 1
              else ",".join(str(s) for s in steps))
    lparts.append("/*\n * %s\n * kernel/lt8918/spec_registers.tsv steps %s\n */\n"
                  "static const struct lt8918_op %s[] = {\n\t%s\n};"
                  % (comment, srange, cname, "\n\t".join(ops)))
    trace.append(("LT8918 " + comment, steps[0], steps[-1], len(ops)))

for name, tbl in (("lt8918_ais_detect_regs", "detect_probe_write"),
                  ("lt8918_ais_init1_regs", "init_setting_part1"),
                  ("lt8918_ais_init2_regs", "init_setting_part2"),
                  ("lt8918_ais_start_regs", "start_stream"),
                  ("lt8918_ais_stop_regs", "stop_stream")):
    s, t = emit_ais(name, "lt8918", tbl, "lt8918_reg")
    lparts.append(s)
    trace.append(t)
lt_frag = "\n\n".join(lparts)
for dev, st in sorted(set(overrides) - used_overrides):
    die("comment_overrides.tsv: %s step %d is not a computed step" % (dev, st))


def fill(tpl, out, marker, frag):
    with open(tpl) as f:
        src = f.read()
    if src.count(marker) != 1:
        die("marker %s not found once in %s" % (marker, tpl))
    with open(out, "w") as f:
        f.write(src.replace(marker, frag))


fill(sys.argv[2], sys.argv[3], "/* @@PR2000_TABLES@@ */", pr_frag)
fill(sys.argv[4], sys.argv[5], "/* @@LT8918_TABLES@@ */", lt_frag)
for t in trace:
    print("%s\t%s\t%s\t%d" % t)
print("calc_steps\t" + ",".join(str(s) for s in calc_steps))
