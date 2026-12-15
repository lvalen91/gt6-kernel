#!/bin/bash
# fix7 tests. usage: tests.sh <project dir> <scratch dir>
# <scratch dir>/base holds the baseline: gen/ (generator output before the
# changes), the old generator files, p08_sample*.out and sha_before.txt.
# <scratch dir>/re_before holds the pre-revert copies of the changed TSVs.
set -u
P=$1; S=$2
G=$P/linux-6.18/drivers/media/i2c/generator
I2C=$P/linux-6.18/drivers/media/i2c
T=$S/t; rm -rf "$T"; mkdir -p "$T"
run() { echo "--- $*"; "$@"; echo "exit=$?"; }

echo "=== T1 generator equality"
run bash "$G/check_equal.sh"
run python3 -I "$G/xcheck.py" "$P/re" "$I2C/pr2000.c" "$I2C/lt8918.c"
mkdir -p "$T/new"
python3 -I "$G/gen_cam_tables.py" "$P/re" "$G/pr2000.c.in" "$T/new/pr2000.c" "$G/lt8918.c.in" "$T/new/lt8918.c" > "$T/new/gen_out.tsv"; echo "generator exit=$?"
for f in pr2000.c lt8918.c gen_out.tsv; do run cmp "$S/base/gen/$f" "$T/new/$f"; done
echo "--- old generator (baseline copy of gen_cam_tables.py) with the reverted TSVs"
mkdir -p "$T/oldgen" "$T/oldout"; cp "$S/base/gen_cam_tables.py" "$G/comment_overrides.tsv" "$T/oldgen/"
python3 -I "$T/oldgen/gen_cam_tables.py" "$P/re" "$G/pr2000.c.in" "$T/oldout/pr2000.c" "$G/lt8918.c.in" "$T/oldout/lt8918.c" > "$T/oldout/gen_out.tsv"; echo "old generator exit=$?"
for f in pr2000.c lt8918.c gen_out.tsv; do run cmp "$S/base/gen/$f" "$T/oldout/$f"; done
run sed -n '230p' "$I2C/lt8918.c"
run grep -n 'step 95' "$T/new/lt8918.c"
run sed -n '96p' "$P/re/kernel/lt8918/spec_registers.tsv"

echo "=== T2 other scripts that read a reverted TSV"
# The pre-revert tree: a copy of re/ with the pre-revert files put over it.
mkdir -p "$T/re_pre/kernel/pr2000" "$T/re_pre/kernel/lt8918" "$T/re_pre/vendor/ais_camera"
for f in kernel/pr2000/spec_registers.tsv kernel/lt8918/spec_registers.tsv vendor/ais_camera/register_tables.tsv; do cp "$S/re_before/re/$f" "$T/re_pre/$f"; done
for v in pre post; do
	if [ $v = pre ]; then B=$T/re_pre; else B=$P/re; fi
	mkdir -p "$T/wcd_$v"
	python3 -I "$P/work/work_cam_drv/gen_cam_tables.py" "$B" "$P/work/work_cam_drv/pr2000.c.in" "$T/wcd_$v/pr2000.c" "$P/work/work_cam_drv/lt8918.c.in" "$T/wcd_$v/lt8918.c" > "$T/wcd_$v/gen_out.tsv" 2> "$T/wcd_$v/stderr.txt"
	echo "work_cam_drv/gen_cam_tables.py $v exit=$?"; cat "$T/wcd_$v/stderr.txt"
	python3 -I "$P/work/work_cam_drv/xcheck.py" "$B" "$I2C/pr2000.c" "$I2C/lt8918.c" > "$T/wcd_$v/xcheck.out" 2>&1
	echo "work_cam_drv/xcheck.py $v exit=$?"; tail -1 "$T/wcd_$v/xcheck.out"
	python3 -I "$G/xcheck.py" "$B" "$I2C/pr2000.c" "$I2C/lt8918.c" > "$T/wcd_$v/xcheck_gen.out" 2>&1
	echo "generator/xcheck.py $v exit=$?"; tail -1 "$T/wcd_$v/xcheck_gen.out"
done
for f in pr2000.c gen_out.tsv xcheck.out xcheck_gen.out; do run cmp "$T/wcd_pre/$f" "$T/wcd_post/$f"; done
run diff "$T/wcd_pre/lt8918.c" "$T/wcd_post/lt8918.c"
for n in sample sample2; do
	python3 -I "$P/work/verify_p08/$n.py" > "$T/p08_$n.out" 2>&1; echo "verify_p08/$n.py exit=$?"
	run cmp "$S/base/p08_$n.out" "$T/p08_$n.out"
done

echo "=== T3 R25: override text with a newline at the end"
mk() { rm -rf "$T/g"; mkdir -p "$T/g" "$T/o"; cp "$G/gen_cam_tables.py" "$G/pr2000.c.in" "$G/lt8918.c.in" "$T/g/"; rm -f "$T/o/"*; }
gen() { python3 -I "$T/g/gen_cam_tables.py" "$1" "$T/g/pr2000.c.in" "$T/o/pr2000.c" "$T/g/lt8918.c.in" "$T/o/lt8918.c" > "$T/o/gen_out.tsv"; echo "exit=$?"; ls "$T/o" | tr '\n' ' '; echo; }
for case in new old; do
	mk; [ $case = old ] && cp "$S/base/gen_cam_tables.py" "$T/g/"
	printf 'device\tstep\tcomment text\tevidence\nlt8918\t95\t"step 95: abc\n"\tx\n' > "$T/g/comment_overrides.tsv"
	echo "--- R25 $case generator, quoted comment text with a newline at the end"; gen "$P/re"
	[ -f "$T/o/lt8918.c" ] && grep -n -A1 'step 95' "$T/o/lt8918.c"
done
mk; cp "$G/comment_overrides.tsv" "$T/g/"; echo "--- R25 control: the project comment_overrides.tsv"; gen "$P/re"; run cmp "$T/o/lt8918.c" "$I2C/lt8918.c"
mk; printf 'device\tstep\tcomment text\tevidence\nlt8918\t95\tstep 95: %s\tx\n' "0123456789012345678901234567890123456789" > "$T/g/comment_overrides.tsv"; echo "--- R25 control: text of 40 characters"; gen "$P/re"
mk; printf 'device\tstep\tcomment text\tevidence\nlt8918\t95\tstep 95: %s\tx\n' "01234567890123456789012345678901234567890" > "$T/g/comment_overrides.tsv"; echo "--- R25 control: text of 41 characters"; gen "$P/re"

echo "=== T3 R26: digits in an msleep cell and cells with a newline at the end"
edit() { # edit <step> <column> <python expression for the new text>
	rm -rf "$T/re2"; mkdir -p "$T/re2/kernel/pr2000" "$T/re2/kernel/lt8918" "$T/re2/vendor/ais_camera"
	cp "$P/re/kernel/pr2000/spec_registers.tsv" "$T/re2/kernel/pr2000/"; cp "$P/re/vendor/ais_camera/register_tables.tsv" "$T/re2/vendor/ais_camera/"
	python3 -I - "$P/re/kernel/lt8918/spec_registers.tsv" "$T/re2/kernel/lt8918/spec_registers.tsv" "$1" "$2" "$3" <<'PY'
import sys
src, dst, step, col, expr = sys.argv[1:6]
L = open(src, newline="").read().split("\n")
h = L[0].split("\t"); ci = h.index(col); n = 0
for i, l in enumerate(L[1:], 1):
    c = l.split("\t")
    if c[0] == step:
        old = c[ci]; c[ci] = eval(expr, {"old": old}); L[i] = "\t".join(c); n += 1
        sys.stdout.write("step %s %s: %r -> %r\n" % (step, col, old, c[ci]))
assert n == 1
open(dst, "w", newline="").write("\n".join(L))
PY
}
nonascii() { if [ -f "$T/o/lt8918.c" ]; then LC_ALL=C grep -c -n '[^ -~	]' "$T/o/lt8918.c"; echo "count of lines with a non-ASCII byte: grep exit=$?"; else echo "no lt8918.c"; fi; }
for case in new old; do
	mk; [ $case = old ] && cp "$S/base/gen_cam_tables.py" "$T/g/"; cp "$G/comment_overrides.tsv" "$T/g/"
	echo "--- R26 $case generator, step 6 msleep with Arabic-Indic digits"
	edit 6 value/mask '"msleep(" + "".join(chr(0x660 + int(ch)) for ch in old[7:-1]) + ")"'
	gen "$T/re2"; nonascii
	echo "--- R26 $case generator, step 6 msleep cell with a newline at the end (quoted field)"
	edit 6 value/mask "'\"' + old + '\n\"'"
	gen "$T/re2"; [ -f "$T/o/lt8918.c" ] && grep -n -A1 'LT8918_D' "$T/o/lt8918.c" | sed -n '1,3p'
	echo "--- R26 $case generator, step 7 value cell with a newline at the end (HEX8)"
	edit 7 value/mask "'\"' + old + '\n\"'"
	gen "$T/re2"; [ -f "$T/o/lt8918.c" ] && grep -n -A1 'step 7 ' "$T/o/lt8918.c" | sed -n '1,3p'
done
mk; cp "$G/comment_overrides.tsv" "$T/g/"
echo "--- R26 control: ASCII digits, step 6 msleep value changed to msleep(123)"
edit 6 value/mask '"msleep(123)"'
gen "$T/re2"; grep -n 'LT8918_D(123)' "$T/o/lt8918.c"; nonascii
echo "--- R26 control: unchanged spec copy"
edit 6 value/mask 'old'
gen "$T/re2"; run cmp "$T/o/lt8918.c" "$I2C/lt8918.c"

echo "=== T4 syntax"
for f in check_equal.sh dts_test.sh install_vm.sh mkpatch_vm.sh patch_check.sh rebuild.sh; do run bash -n "$G/$f"; done
mkdir -p "$T/pyc"
for f in gen_cam_tables.py xcheck.py; do cp "$G/$f" "$T/pyc/"; ( cd "$T/pyc" && run python3 -I -m py_compile "$f" ); done
( cd "$G" && run shasum -a 256 -c SHA256SUMS.tsv )
echo "--- R14 behaviour control (the scripts stop before limactl)"
for p in kernel/review/ kernel/review//wt kernel/review/x/./y kernel/review/x/.; do
	bash "$G/patch_check.sh" "$p" kernel/review/fix7_d 2>&1; echo "patch_check exit=$?"
	bash "$G/rebuild.sh" "$T/rb" "$p" kernel/review/fix7_b 2>&1; echo "rebuild exit=$?"
done
run sed -n '4p;8p;24p' "$G/patch_check.sh"
run sed -n '12,13p;43p' "$G/rebuild.sh"
ls "$T/rb" 2>&1
