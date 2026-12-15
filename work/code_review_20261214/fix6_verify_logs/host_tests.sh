#!/bin/bash
# Verify7 host tests of the fix6 generator changes. Scratch copies only.
# usage: host_tests.sh <scratch dir> <project dir>
set -u
S=$1; PRJ=$2
GEN=$PRJ/linux-6.18/drivers/media/i2c/generator
RE=$PRJ/re
TAB=$(printf '\t')

echo "=== A. gen_cam_tables.py override tests"
rm -rf "$S/g" && mkdir -p "$S/g"
cp -p "$GEN/gen_cam_tables.py" "$GEN/pr2000.c.in" "$GEN/lt8918.c.in" "$S/g/"
HDR="device${TAB}step${TAB}comment text${TAB}evidence"
EV="re/kernel/lt8918/spec_registers.tsv:96"
mk() { printf '%s\n' "$HDR" > "$S/g/comment_overrides.tsv"; if [ $# -gt 0 ]; then printf '%s\n' "$@" >> "$S/g/comment_overrides.tsv"; fi; }
run() {
	local id=$1
	rm -rf "$S/o" && mkdir -p "$S/o"
	python3 -I "$S/g/gen_cam_tables.py" "$RE" "$S/g/pr2000.c.in" "$S/o/pr2000.c" \
		"$S/g/lt8918.c.in" "$S/o/lt8918.c" > "$S/o/gen_out.tsv" 2> "$S/o/err"
	local rc=$?
	local tb=no; grep -q Traceback "$S/o/err" && tb=yes
	local files; files=$(ls "$S/o" | grep -c '\.c$')
	echo "[$id] exit=$rc traceback=$tb c_files=$files stderr=$(head -c 300 "$S/o/err" | tr '\n' '|')"
	if [ $rc -eq 0 ]; then grep -n 'LT8918_C(0x33, 95)' "$S/o/lt8918.c" | head -2; fi
}
cp -p "$GEN/comment_overrides.tsv" "$S/g/comment_overrides.tsv"; run A0_project_file
for f in pr2000.c lt8918.c; do cmp "$S/o/$f" "$GEN/../$f"; echo "cmp $f exit=$?"; done
cmp "$S/o/gen_out.tsv" "$GEN/gen_out.tsv"; echo "cmp gen_out.tsv exit=$?"
mk "lt8918${TAB}95${TAB}step 95: abc${TAB}$EV"; run A1_ascii_95
mk "lt8918${TAB}$(printf '\331\251\331\245')${TAB}step 95: abc${TAB}$EV"; run A2_arabic_indic_95
mk "lt8918${TAB}$(printf '\302\262')${TAB}step 2: abc${TAB}$EV"; run A3_superscript_two
mk "lt8918${TAB}9$(printf '\302\262')5${TAB}step 95: abc${TAB}$EV"; run A4_9_sup2_5
mk "lt8918${TAB}$(printf '\357\274\231\357\274\225')${TAB}step 95: abc${TAB}$EV"; run A5_fullwidth_95
mk "lt8918${TAB}95${TAB}$EV"; run A6_three_columns
mk "lt8918${TAB}95${TAB}step 95: abc${TAB}$EV"
mk "lt8918${TAB}95${TAB}step 95: abc${TAB}$EV${TAB}"; run A7_five_columns_empty_last
mk "lt8918${TAB}95${TAB}step 95: abc${TAB}$EV${TAB}x"; run A8_five_columns_text
mk "lt8918${TAB}95${TAB}step 95: abc${TAB}$EV${TAB}x${TAB}y"; run A9_six_columns
mk; run A10_header_only
: > "$S/g/comment_overrides.tsv"; run A11_empty_file
printf '%s\n\n' "$HDR" > "$S/g/comment_overrides.tsv"; run A12_header_then_blank_line
mk "lt8918${TAB} 95${TAB}step 95: abc${TAB}$EV"; run A13_space_95
mk "lt8918${TAB}095${TAB}step 95: abc${TAB}$EV"; run A14_leading_zero_095
# Quoted field with an embedded newline at the end of the comment text.
printf '%s\nlt8918\t95\t"step 95: abc\n"\t%s\n' "$HDR" "$EV" > "$S/g/comment_overrides.tsv"; run A15_quoted_text_trailing_newline
if [ -f "$S/o/lt8918.c" ]; then grep -n -A1 'LT8918_C(0x33, 95)' "$S/o/lt8918.c"; fi
printf '%s\nlt8918\t"95\n"\tstep 95: abc\t%s\n' "$HDR" "$EV" > "$S/g/comment_overrides.tsv"; run A16_quoted_step_trailing_newline
printf '%s\n' "$HDR" "lt8918${TAB}95${TAB}step 95: abc${TAB}$EV" | sed 's/$/\r/' > "$S/g/comment_overrides.tsv"; run A17_crlf_lines

echo "=== B. install_vm.sh embedded Python"
rm -rf "$S/b" && mkdir -p "$S/b"
awk '/<<.PY.$/{f=1;next} /^PY$/{f=0} f' "$GEN/install_vm.sh" > "$S/b/embedded.py"
echo "embedded.py lines=$(wc -l < "$S/b/embedded.py")"
python3 -I -c 'import py_compile,sys; py_compile.compile(sys.argv[1], cfile="/dev/null", doraise=True)' "$S/b/embedded.py"; echo "py_compile embedded exit=$?"
FRAG=$PRJ/linux-6.18/drivers/media/i2c/Kconfig.fragment
binp() {
	local id=$1 kc=$2
	rm -f "$S/b/Kconfig.out" "$S/b/Makefile.out"
	python3 -I "$S/b/embedded.py" "$FRAG" "$kc" "$S/up_Makefile" "$S/b/Kconfig.out" "$S/b/Makefile.out" > "$S/b/out" 2> "$S/b/err"
	local rc=$?
	local tb=no; grep -q Traceback "$S/b/err" && tb=yes
	echo "[$id] exit=$rc traceback=$tb stdout=$(tr '\n' '|' < "$S/b/out") stderr=$(tr '\n' '|' < "$S/b/err" | sed "s#$S#<SCRATCH>#g") written=$(ls "$S/b" | grep -c '\.out$')"
}
sed 's/^menu "Video decoders"$/menu "Video decoderX"/' "$S/up_Kconfig" > "$S/b/K_nomenu"
awk 'NR>=1085 && /^endmenu$/ {next} NR<1085 {print; next} {print}' "$S/up_Kconfig" > "$S/b/K_noendmenu"
grep -c '^endmenu$' "$S/up_Kconfig" "$S/b/K_noendmenu"
: > "$S/b/K_empty"
binp B1_no_menu_line "$S/b/K_nomenu"
binp B2_no_endmenu_after_menu "$S/b/K_noendmenu"
binp B3_empty_kconfig "$S/b/K_empty"
binp B4_good_upstream "$S/up_Kconfig"
diff "$S/up_Kconfig" "$S/b/Kconfig.out" | head -40; echo "diff Kconfig (1 = changed)"
diff "$S/up_Makefile" "$S/b/Makefile.out"; echo "diff Makefile (1 = changed)"
cp "$S/b/Kconfig.out" "$S/b/K_patched"
binp B5_already_patched "$S/b/K_patched"

echo "=== B2. install_vm.sh full script, fake HOME, plain dirs (no git)"
FH=$S/fh; rm -rf "$FH"; mkdir -p "$FH/kernel/review/wt/drivers/media/i2c" "$FH/src"
cp -Rp "$PRJ/linux-6.18/drivers" "$PRJ/linux-6.18/Documentation" "$FH/src/"
cp "$S/up_Makefile" "$FH/kernel/review/wt/drivers/media/i2c/Makefile"
for c in K_nomenu K_noendmenu; do
	cp "$S/b/$c" "$FH/kernel/review/wt/drivers/media/i2c/Kconfig"
	before=$(cd "$FH/kernel/review/wt" && find . -type f | sort | xargs shasum -a 256 | shasum -a 256)
	HOME=$FH bash "$GEN/install_vm.sh" "$FH/src" "$FH/kernel/review/wt" > "$S/b/full_out" 2>&1
	rc=$?
	after=$(cd "$FH/kernel/review/wt" && find . -type f | sort | xargs shasum -a 256 | shasum -a 256)
	same=CHANGED; [ "$before" = "$after" ] && same=UNCHANGED
	echo "[B2_full_$c] exit=$rc worktree=$same files=$(find "$FH/kernel/review/wt" -type f | wc -l | tr -d ' ') out=$(sed "s#$S#<SCRATCH>#g" "$S/b/full_out" | tr '\n' '|')"
done

echo "=== C. patch_check.sh guard with stubs"
T=$S/t; rm -rf "$T"; mkdir -p "$T/linux-6.18/drivers/media/i2c/generator" "$T/bin"
cp -p "$GEN/patch_check.sh" "$GEN/mkpatch_vm.sh" "$T/linux-6.18/drivers/media/i2c/generator/"
cp -p "$PRJ/linux-6.18/0003-media-i2c-add-pr2000-and-lt8918.patch" "$T/linux-6.18/"
cp -p "$GEN/../pr2000.c" "$GEN/../lt8918.c" "$T/linux-6.18/drivers/media/i2c/"
mkdir -p "$T/linux-6.18/Documentation/devicetree/bindings/media/i2c"
cp -p "$PRJ/linux-6.18/Documentation/devicetree/bindings/media/i2c/"* "$T/linux-6.18/Documentation/devicetree/bindings/media/i2c/" 2>/dev/null
LOG=$T/calls.log
cat > "$T/bin/limactl" <<EOF
#!/bin/bash
echo "limactl \$*" >> "$LOG"
exit 0
EOF
for c in mktemp tar cp mkdir; do
	real=$(command -v $c)
	printf '#!/bin/bash\necho "%s $*" >> "%s"\nexec %s "$@"\n' "$c" "$LOG" "$real" > "$T/bin/$c"
done
chmod +x "$T/bin/"*
pc() {
	local id=$1; shift
	: > "$LOG"
	PATH=$T/bin:$PATH bash "$T/linux-6.18/drivers/media/i2c/generator/patch_check.sh" "$@" > "$T/out" 2>&1
	local rc=$?
	echo "[$id] args=$* exit=$rc calls=$(wc -l < "$LOG" | tr -d ' ') limactl=$(grep -c '^limactl' "$LOG") mktemp=$(grep -c '^mktemp' "$LOG") tar=$(grep -c '^tar' "$LOG") cp=$(grep -c '^cp' "$LOG") mkdir=$(grep -c '^mkdir' "$LOG") out=$(tr '\n' '|' < "$T/out")"
}
pc C1_root_wt kernel/review/ kernel/review/d
pc C2_root_d kernel/review/wt kernel/review/
pc C3_dslash_wt kernel/review//wt kernel/review/d
pc C4_dot kernel/review/. kernel/review/d
pc C5_dot_mid kernel/review/x/./y kernel/review/d
pc C6_dot_slash kernel/review/./ kernel/review/d
pc C7_dot_end_d kernel/review/wt kernel/review/d/.
pc C8_no_slash kernel/review kernel/review/d
pc C9_dotdot kernel/review/wt kernel/review/x/../..
pc C10_one_arg kernel/review/wt
pc C11_good kernel/review/wt kernel/review/d
sed "s#$T#<T>#g" "$LOG"
pc C12_good_trailing_slash kernel/review/wt/ kernel/review/d/
pc C13_space_name "kernel/review/ " kernel/review/d
pc C14_dot_dir_name kernel/review/.d kernel/review/wt.x
echo "=== end"
