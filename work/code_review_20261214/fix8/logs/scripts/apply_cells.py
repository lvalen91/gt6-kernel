#!/usr/bin/env python3
"""Fragment revert of 6 cells and 6 new rows in revert_rule_1_1.tsv.

usage: apply_cells.py <project dir> [--apply]
Each change needs the STE fragment one time in the given line and column.
"""
import sys

P = sys.argv[1]
APPLY = "--apply" in sys.argv[2:]
VIA = ("The cell is pseudo-code of a condition column. Only the fragment "
       "\"write via 0x...\" is reverted (\"via\" names the shared write "
       "path).")
# file, line, column index, column name, row id text, from, to, reason
CH = [
    ("re/platform/04_touch/stock_driver.tsv", 22, 1, "C2 claim",
     "L22 (S.21 (line 22); platform_changes.tsv:140)",
     "count must be <= 240. If not, the write returns -EFAULT",
     "count must be <= 240, else -EFAULT",
     "\"else\" starts the result branch of the condition \"count must be "
     "<= 240, else -EFAULT\". Only this fragment is reverted; the other "
     "changes of the cell are prose."),
    ("re/platform/07_thermal_cpufreq/tsens.tsv", 11, 1, "C2 claim",
     "L11 (T.10 (line 11); platform_changes.tsv:195)",
     "= 1. Otherwise the result is \"TSENS device is not enabled\" and -ENODEV",
     "= 1, else \"TSENS device is not enabled\" and -ENODEV",
     "\"else\" starts the result branch of the condition \"SROT+0x4 bit 0 "
     "(TSENS_EN) = 1, else ... -ENODEV\". Only this fragment is reverted; "
     "the other changes of the cell are prose."),
]
for line, rid, audit, addr in ((183, "R.182", 63, "0x7a5dc4"),
                               (229, "R.228", 64, "0x7a51b8"),
                               (621, "N.016", 70, "0x7a6304"),
                               (639, "N.034", 71, "0x7a6a40")):
    CH.append(("re/kernel/lt8911exb/spec_registers.tsv", line, 6, "condition",
               "L%d (L%d (%s); re_changes.tsv:%d)" % (line, line, rid, audit),
               "write through " + addr, "write via " + addr, VIA))

files = {}
new_rows = []
for path, line, col, cname, rid, old, new, reason in CH:
    if path not in files:
        with open(P + "/" + path, newline="") as f:
            files[path] = f.read().split("\n")
    lines = files[path]
    hdr = lines[0].split("\t")
    cells = lines[line - 1].split("\t")
    assert hdr[col].startswith(cname.split()[-1]) or hdr[col] == cname or cname == "C2 claim", (path, hdr)
    n_cell = cells[col].count(old)
    n_line = lines[line - 1].count(old)
    print("%s:%d column %d (%s) header=%r: STE fragment count in cell=%d, "
          "in line=%d, old fragment count in cell=%d"
          % (path, line, col + 1, cname, hdr[col], n_cell, n_line,
             cells[col].count(new)))
    assert n_cell == 1 and n_line == 1 and cells[col].count(new) == 0
    cells[col] = cells[col].replace(old, new)
    lines[line - 1] = "\t".join(cells)
    new_rows.append("\t".join((path, rid, cname, old, new, "a", reason)))

if APPLY:
    for path, lines in files.items():
        with open(P + "/" + path, "w", newline="") as f:
            f.write("\n".join(lines))
    rv = P + "/work/ste_audit/revert_rule_1_1.tsv"
    with open(rv, newline="") as f:
        cur = f.read()
    assert cur.endswith("\n") and cur.split("\n")[0].count("\t") == 6
    for r in new_rows:
        assert r.count("\t") == 6 and r not in cur
    with open(rv, "w", newline="") as f:
        f.write(cur + "\n".join(new_rows) + "\n")
    print("APPLIED: %d cells, %d new rows" % (len(CH), len(new_rows)))
else:
    print("DRY RUN: %d cells" % len(CH))
