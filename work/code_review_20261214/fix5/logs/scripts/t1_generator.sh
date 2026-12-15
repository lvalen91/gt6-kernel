#!/bin/bash
# usage: t1_generator.sh <project dir> <dir with the fix4 generator files> <work dir>
# Generator tests: equality, fix4 output against fix5 output, xcheck, rule unit tests.
P=$1; OLD=$2; X=$3
G=$P/linux-6.18/drivers/media/i2c/generator; I2C=$P/linux-6.18/drivers/media/i2c
rm -rf "$X"; mkdir -p "$X/go_old" "$X/go_new"
cd "$P" || exit 1
echo "== sha256 of the inputs"
shasum -a 256 "$OLD/gen_cam_tables.py" linux-6.18/drivers/media/i2c/generator/gen_cam_tables.py linux-6.18/drivers/media/i2c/generator/comment_overrides.tsv linux-6.18/drivers/media/i2c/generator/lt8918.c.in linux-6.18/drivers/media/i2c/generator/pr2000.c.in linux-6.18/drivers/media/i2c/lt8918.c linux-6.18/drivers/media/i2c/pr2000.c re/kernel/lt8918/spec_registers.tsv | sed "s|$OLD|<old>|"
ls -l re/kernel/lt8918/spec_registers.tsv | awk '{print "spec_registers.tsv mtime:", $6, $7, $8}'
echo "== T1.1 check_equal.sh"
bash "$G/check_equal.sh" | sed "s|$P/||"; echo "check_equal_exit=${PIPESTATUS[0]}"
echo "== T1.2 fix4 script output against fix5 script output"
python3 -I "$OLD/gen_cam_tables.py" re "$G/pr2000.c.in" "$X/go_old/pr2000.c" "$G/lt8918.c.in" "$X/go_old/lt8918.c" > "$X/go_old/gen_out.tsv"; echo "fix4_generator_exit=$?"
python3 -I "$G/gen_cam_tables.py" re "$G/pr2000.c.in" "$X/go_new/pr2000.c" "$G/lt8918.c.in" "$X/go_new/lt8918.c" > "$X/go_new/gen_out.tsv"; echo "fix5_generator_exit=$?"
diff "$X/go_old/pr2000.c" "$X/go_new/pr2000.c"; echo "diff_pr2000_exit=$?"
diff "$X/go_old/gen_out.tsv" "$X/go_new/gen_out.tsv"; echo "diff_gen_out_exit=$?"
diff "$X/go_old/lt8918.c" "$X/go_new/lt8918.c"; echo "diff_lt8918_exit=$?"
echo "different lines in lt8918.c: $(diff "$X/go_old/lt8918.c" "$X/go_new/lt8918.c" | grep -c '^>')"
cmp "$X/go_old/lt8918.c" "$(dirname "$OLD")/lt8918.c"; echo "fix4_output_equal_to_fix4_lt8918_exit=$?"
wc -l "$X/go_old/lt8918.c" "$X/go_new/lt8918.c" | sed "s|$X|<work>|"
echo "== T1.3 xcheck.py"
python3 -I "$G/xcheck.py" re "$I2C/pr2000.c" "$I2C/lt8918.c"; echo "xcheck_exit=$?"
echo "== T1.4 unit tests of the rule (a copy of the generator dir with a changed TSV)"
run() { # $1 name; the TSV is in $X/u_$1/comment_overrides.tsv
	python3 -I "$X/u_$1/gen_cam_tables.py" re "$G/pr2000.c.in" "$X/u_$1/pr2000.c" "$G/lt8918.c.in" "$X/u_$1/lt8918.c" > "$X/u_$1/gen_out.tsv" 2> "$X/u_$1/err"
	echo "$1 generator_exit=$?"; sed "s|$X|<work>|g; s/^/  stderr: /" "$X/u_$1/err"
}
mk() { mkdir -p "$X/u_$1"; cp "$G/gen_cam_tables.py" "$X/u_$1/"; }
H=$'device\tstep\tcomment text\tevidence\n'
mk norow; printf '%s' "$H" > "$X/u_norow/comment_overrides.tsv"; run norow
grep -n 'step 95' "$X/u_norow/lt8918.c"
cmp "$X/u_norow/lt8918.c" "$X/go_old/lt8918.c"; echo "norow_equal_to_fix4_output_exit=$?"
cmp "$X/u_norow/pr2000.c" "$X/go_old/pr2000.c"; echo "norow_pr2000_equal_exit=$?"
mk nofile; run nofile
mk other; printf '%slt8918\t106\tstep 106: test text\ttest\n' "$H" > "$X/u_other/comment_overrides.tsv"; run other
grep -n 'step 95\|step 106' "$X/u_other/lt8918.c"
mk long; printf '%slt8918\t95\tstep 95: 0123456789012345678901234567890123456789X\ttest\n' "$H" > "$X/u_long/comment_overrides.tsv"; run long
mk max40; printf '%slt8918\t95\tstep 95: 0123456789012345678901234567890123456789\ttest\n' "$H" > "$X/u_max40/comment_overrides.tsv"; run max40
grep -n 'step 95' "$X/u_max40/lt8918.c"
mk endc; printf '%slt8918\t95\tstep 95: a */ b\ttest\n' "$H" > "$X/u_endc/comment_overrides.tsv"; run endc
mk prefix; printf '%slt8918\t95\tstep 96: text\ttest\n' "$H" > "$X/u_prefix/comment_overrides.tsv"; run prefix
mk notcalc; printf '%slt8918\t94\tstep 94: text\ttest\n' "$H" > "$X/u_notcalc/comment_overrides.tsv"; run notcalc
mk dup; printf '%slt8918\t95\tstep 95: a\ttest\nlt8918\t95\tstep 95: b\ttest\n' "$H" > "$X/u_dup/comment_overrides.tsv"; run dup
mk dev; printf '%spr2000\t95\tstep 95: a\ttest\n' "$H" > "$X/u_dev/comment_overrides.tsv"; run dev
mk noev; printf '%slt8918\t95\tstep 95: a\t\n' "$H" > "$X/u_noev/comment_overrides.tsv"; run noev
mk hdr; printf 'device\tstep\ttext\tevidence\n' > "$X/u_hdr/comment_overrides.tsv"; run hdr
mk cols; printf '%slt8918\t95\tstep 95: a\n' "$H" > "$X/u_cols/comment_overrides.tsv"; run cols
echo "== the comment text of the project row"
awk -F'\t' 'NR==2 {t=$3; sub(/^step 95: /, "", t); print "columns=" NF " text_after_prefix_chars=" length(t) " text=[" $3 "]"}' "$G/comment_overrides.tsv"
echo "== __pycache__ dirs in the generator dir: $(find "$G" -name __pycache__ | wc -l | tr -d ' ')"
