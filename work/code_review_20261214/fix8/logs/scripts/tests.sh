#!/bin/bash
# Tests of the fix8 changes. usage: tests.sh <project dir> <scratch dir>
# The scratch dir holds base/ (baseline) and oldgen/ (generator before fix8).
P=$1; S=$2
G=$P/linux-6.18/drivers/media/i2c/generator
I2C=$P/linux-6.18/drivers/media/i2c
cd "$P" || exit 2
echo "=== T1.1 check_equal.sh"
bash "$G/check_equal.sh"; echo "exit=$?"
echo "=== T1.2 lt8918.c line 230"
sed -n '230p' "$I2C/lt8918.c"
grep -c -F '/* step 95: 0x10 pattern mode, 0x0c normal */' "$I2C/lt8918.c"; echo "exit=$?"
echo "=== T1.3 xcheck.py"
python3 -I "$G/xcheck.py" "$P/re" "$I2C/pr2000.c" "$I2C/lt8918.c"; echo "exit=$?"
echo "=== T2 negative tests (old generator: <SCRATCH>/oldgen; new generator: project)"
rm -rf "$S/neg"; mkdir -p "$S/neg"
python3 -I "$P/work/code_review_20261214/fix8/logs/scripts/neg.py" "$P/re" "$S/oldgen" "$G" "$S/neg"; echo "exit=$?"
echo "=== T2.C0 control: new generator output and project files"
for f in pr2000.c lt8918.c; do cmp "$S/neg/C0/new/$f" "$I2C/$f"; echo "cmp $f exit=$?"; done
cmp "$S/neg/C0/new/gen_out.tsv" "$G/gen_out.tsv"; echo "cmp gen_out.tsv exit=$?"
echo "=== T3.1 bash -n"
for f in check_equal.sh dts_test.sh install_vm.sh mkpatch_vm.sh patch_check.sh rebuild.sh; do
	bash -n "$G/$f"; echo "bash -n $f exit=$?"
done
echo "=== T3.2 py_compile (pycache in the scratch dir)"
for f in gen_cam_tables.py xcheck.py; do
	python3 -I -X pycache_prefix="$S/pyc" -m py_compile "$G/$f"; echo "py_compile $f exit=$?"
done
find "$G" -name __pycache__ | wc -l
echo "=== T3.3 shasum -c SHA256SUMS.tsv"
(cd "$G" && shasum -a 256 -c SHA256SUMS.tsv); echo "exit=$?"
echo "=== T4 R14 guard behaviour (the scripts stop before limactl and before a write)"
for a in 'kernel/review/a..b' 'kernel/review/build-ack618-x' 'kernel/review/' 'kernel/review/a//b' 'kernel/review/a/./b' 'kernel/review/a/.' 'kernel/trees/ack-6.18' '../x'; do
	for g in "$S/oldgen/patch_check.sh" "$G/patch_check.sh"; do
		bash "$g" "$a" kernel/review/fix8_never 2>&1 | sed 's/^/  /'; echo "patch_check.sh ($(basename "$(dirname "$g")")) '$a' exit=${PIPESTATUS[0]}"
	done
	bash "$G/rebuild.sh" "$S/never_out" "$a" kernel/review/fix8_never 2>&1 | sed 's/^/  /'; echo "rebuild.sh (generator) '$a' exit=${PIPESTATUS[0]}"
done
ls -d "$S/never_out" 2>&1 | sed 's/.*: //'; echo "ls never_out exit=${PIPESTATUS[0]}"
echo "=== T5 cells: current text and the audit old text"
python3 -I - "$P" <<'PY'
import sys
P = sys.argv[1]
def line(path, n):
    with open(P + "/" + path, newline="") as f:
        return f.read().split("\n")[n - 1].split("\t")
bad = 0
# Full revert cells: the cell must be equal to the audit old text.
for tl, al in ((183, 63), (229, 64), (621, 70), (639, 71)):
    a = line("work/ste_audit/re_changes.tsv", al)
    c = line("re/kernel/lt8911exb/spec_registers.tsv", tl)
    ok = c[6] == a[3] and "re/" + a[0] == "re/kernel/lt8911exb/spec_registers.tsv"
    bad += not ok
    print("spec_registers.tsv:%d equal to re_changes.tsv:%d old text: %s | %s" % (tl, al, ok, c[6]))
# Fragment revert cells: old fragment 1 time, STE fragment 0 times, prose words kept.
for path, tl, al, oldf, stef, keep in (
        ("re/platform/04_touch/stock_driver.tsv", 22, 140,
         "count must be <= 240, else -EFAULT", "If not, the write returns",
         ("through RELATIVE relocations", "for all count values")),
        ("re/platform/07_thermal_cpufreq/tsens.tsv", 11, 195,
         "SROT+0x4 bit 0 (TSENS_EN) = 1, else \"TSENS device is not enabled\" and -ENODEV",
         "Otherwise the result is", ("Init needs",))):
    a = line("work/ste_audit/platform_changes.tsv", al)
    c = line(path, tl)[1]
    ok = (a[0] == path and c.count(oldf) == 1 and a[3].count(oldf) == 1
          and c.count(stef) == 0 and all(k in c and k in a[4] for k in keep))
    bad += not ok
    print("%s:%d old fragment of platform_changes.tsv:%d in cell, prose kept: %s" % (path, tl, al, ok))
with open(P + "/work/ste_audit/revert_rule_1_1.tsv", newline="") as f:
    rows = f.read().split("\n")
cols = {r.count("\t") for r in rows[:-1]}
print("revert_rule_1_1.tsv: lines=%d (1 header), TAB counts=%s, last line empty=%s"
      % (len(rows) - 1, sorted(cols), rows[-1] == ""))
bad += cols != {6} or len(rows) - 1 != 103
for r in rows[-7:-1]:
    f = r.split("\t")
    with open(P + "/" + f[0], newline="") as fh:
        ln = fh.read().split("\n")[int(f[1].split(" ")[0][1:]) - 1]
    ok = ln.count(f[4]) == 1 and ln.count(f[3]) == 0
    bad += not ok
    print("  row %s %s: 'reverted to' text in the target line 1 time, 'reverted from' text 0 times: %s" % (f[0], f[1], ok))
print("bad=%d" % bad)
sys.exit(1 if bad else 0)
PY
echo "exit=$?"
grep -c -F "through 0x" re/kernel/lt8911exb/spec_registers.tsv; echo "grep 'through 0x' exit=$?"
grep -c -F "write via 0x" re/kernel/lt8911exb/spec_registers.tsv; echo "grep 'write via 0x' exit=$?"
echo "=== T6 comment_overrides.tsv"
python3 -I - "$P" "$S" <<'PY'
import sys
P, S = sys.argv[1:3]
n = open(P + "/linux-6.18/drivers/media/i2c/generator/comment_overrides.tsv", newline="").read().split("\n")
o = open(S + "/oldgen/comment_overrides.tsv", newline="").read().split("\n")
spec = open(P + "/re/kernel/lt8918/spec_registers.tsv", newline="").read().split("\n")[95].split("\t")
print("lines old=%d new=%d" % (len(o), len(n)))
for i, (a, b) in enumerate(zip(o, n), start=1):
    ca, cb = a.split("\t"), b.split("\t")
    print("line %d: columns equal: %s" % (i, [x == y for x, y in zip(ca, cb)]))
print("spec_registers.tsv:96 step=%s cell=%r" % (spec[0], spec[5]))
q = "re/kernel/lt8918/spec_registers.tsv:96 (step %s: %s)" % (spec[0], spec[5])
print("evidence cell quotes the current cell: %s" % (q in n[1].split("\t")[3]))
print("old STE text in the new file: %d" % n[1].count("if not, W 0x0c"))
PY
echo "exit=$?"
