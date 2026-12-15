#!/bin/bash
# Host tests of the fix6 changes. usage: host_tests.sh <scratch dir> <project dir>
# The script writes only into <scratch dir>. A limactl stub replaces limactl.
# The script makes no git repo and no commit.
set -u
S=$1; P=$2
L6=$P/linux-6.18; G=$L6/drivers/media/i2c/generator; RE=$P/re
T=$S/t; rm -rf "$T"; mkdir -p "$T"
cd /
snap(){ (cd "$1" && find . -print | LC_ALL=C sort | while read -r f; do
	if [ -f "$f" ]; then echo "$(shasum -a 256 < "$f" | cut -c1-64) $f"; else echo "dir $f"; fi; done) | shasum -a 256 | cut -c1-16; }
flat(){ tr '\n' '|' < "$1" | sed "s#$S#<SCRATCH>#g; s#$P#<PROJECT>#g" | cut -c1-330; }

echo "# PART 1: gen_cam_tables.py, comment_overrides.tsv rules (V1.8, N3). old = fix5 script, new = fix6 script."
HDR=$(printf 'device\tstep\tcomment text\tevidence')
gen(){ # $1 old|new  $2 case  $3 tsv file
	d=$T/gen_$1_$2; mkdir -p "$d/g" "$d/o"
	if [ "$1" = old ]; then cp "$S/old/gen_cam_tables.py" "$d/g/"; else cp "$G/gen_cam_tables.py" "$d/g/"; fi
	cp "$3" "$d/g/comment_overrides.tsv"
	python3 -I "$d/g/gen_cam_tables.py" "$RE" "$G/pr2000.c.in" "$d/o/pr2000.c" "$G/lt8918.c.in" "$d/o/lt8918.c" > "$d/o/gen_out.tsv" 2> "$d/err"
	rc=$?
	w=no; [ -f "$d/o/lt8918.c" ] && w=yes
	tb=no; grep -q Traceback "$d/err" && tb=yes
	echo "[$2 $1] exit=$rc traceback=$tb c_files_written=$w stderr=$(flat "$d/err")"
	if [ "$w" = yes ]; then echo "    $(grep -n 'step 95:' "$d/o/lt8918.c" | head -1)"; fi
}
both(){ gen old "$1" "$2"; gen new "$1" "$2"; }
c=$T/cases; mkdir -p "$c"
cp "$G/comment_overrides.tsv" "$c/good.tsv"
printf '%s\nlt8918\t\xd9\xa9\xd9\xa5\tstep 95: abc\tev\n' "$HDR" > "$c/v18_arabic_indic_95.tsv"
printf '%s\nlt8918\t\xc2\xb2\tstep 2: abc\tev\n' "$HDR" > "$c/v18_superscript_two.tsv"
printf '%s\nlt8918\t9\xc2\xb25\tstep 95: abc\tev\n' "$HDR" > "$c/v18_9_superscript_5.tsv"
printf '%s\nlt8918\t\xef\xbc\x99\xef\xbc\x95\tstep 95: abc\tev\n' "$HDR" > "$c/v18_fullwidth_95.tsv"
printf '%s\nlt8918\t\tstep 95: abc\tev\n' "$HDR" > "$c/v18_empty_step.tsv"
printf '%s\nlt8918\t-95\tstep 95: abc\tev\n' "$HDR" > "$c/v18_minus_95.tsv"
printf '%s\nlt8918\t95\tstep 95: abc\tev\n' "$HDR" > "$c/v18_ascii_95.tsv"
printf '%s\nlt8918\t95\tstep 95: abc\n' "$HDR" > "$c/n3_three_columns.tsv"
printf '%s\nlt8918\t95\tstep 95: abc\tev\t\n' "$HDR" > "$c/n3_five_columns_empty_last.tsv"
printf '%s\nlt8918\t95\tstep 95: abc\tev\textra\n' "$HDR" > "$c/n3_five_columns_text.tsv"
printf '%s\nlt8918\t95\tstep 95: abc\tev\tx\ty\n' "$HDR" > "$c/n3_six_columns.tsv"
printf '%s\nlt8918\t95\tstep 95: abc\tev\n\n' "$HDR" > "$c/n3_blank_last_line.tsv"
printf '%s\n' "$HDR" > "$c/header_only.tsv"
: > "$c/empty_file.tsv"
printf 'device\tstep\tcomment text\tevidence\textra\n' > "$c/header_five_columns.tsv"
for n in good v18_arabic_indic_95 v18_superscript_two v18_9_superscript_5 v18_fullwidth_95 v18_empty_step v18_minus_95 v18_ascii_95 \
	n3_three_columns n3_five_columns_empty_last n3_five_columns_text n3_six_columns n3_blank_last_line header_only empty_file header_five_columns; do
	both "$n" "$c/$n.tsv"
done
echo "# good case: old output against new output"
for f in pr2000.c lt8918.c gen_out.tsv; do cmp "$T/gen_old_good/o/$f" "$T/gen_new_good/o/$f"; echo "cmp old new $f exit=$?"; done
echo "# header_only case: old output against new output"
for f in pr2000.c lt8918.c gen_out.tsv; do cmp "$T/gen_old_header_only/o/$f" "$T/gen_new_header_only/o/$f"; echo "cmp old new $f exit=$?"; done

echo "# PART 2: patch_check.sh path guard (N2). limactl is a stub. old = fix5 script, new = fix6 script."
echo "# The commands mktemp, tar, cp and mkdir are wrappers: each one writes a WRAP line, then it runs the real command."
mkdir -p "$T/bin"
cat > "$T/bin/limactl" <<'STUB'
#!/bin/bash
printf 'STUB limactl' >> "$STUBLOG"; for a in "$@"; do printf ' %s' "$a" >> "$STUBLOG"; done; printf '\n' >> "$STUBLOG"
exit 0
STUB
chmod +x "$T/bin/limactl"
for w in mktemp tar cp mkdir; do
	real=$(command -v "$w")
	printf '#!/bin/bash\nprintf "WRAP %s\\n" >> "$STUBLOG"\nexec %s "$@"\n' "$w" "$real" > "$T/bin/$w"
	chmod +x "$T/bin/$w"
done
for v in old new; do
	r=$T/pc_$v/linux-6.18; mkdir -p "$r/drivers/media/i2c/generator" "$r/Documentation/devicetree/bindings/media"
	cp "$L6/0003-media-i2c-add-pr2000-and-lt8918.patch" "$r/"
	cp "$L6/drivers/media/i2c/pr2000.c" "$L6/drivers/media/i2c/lt8918.c" "$r/drivers/media/i2c/"
	cp -R "$L6/Documentation/devicetree/bindings/media/i2c" "$r/Documentation/devicetree/bindings/media/"
	cp "$G/mkpatch_vm.sh" "$r/drivers/media/i2c/generator/"
	if [ "$v" = old ]; then cp "$S/old/patch_check.sh" "$r/drivers/media/i2c/generator/"; else cp "$G/patch_check.sh" "$r/drivers/media/i2c/generator/"; fi
done
pc(){ # $1 old|new  $2 case  $3.. args
	v=$1; n=$2; shift 2
	export STUBLOG=$T/stub_${v}_$n.log; : > "$STUBLOG"
	b=$(snap "$T/pc_$v")
	PATH="$T/bin:$PATH" bash "$T/pc_$v/linux-6.18/drivers/media/i2c/generator/patch_check.sh" "$@" > "$T/pc.out" 2> "$T/pc.err"
	rc=$?
	a=$(snap "$T/pc_$v")
	calls=$(grep -c '^STUB limactl' "$STUBLOG")
	echo "[$n $v] args=$* exit=$rc limactl_calls=$calls write_command_calls=$(grep -c '^WRAP' "$STUBLOG") ($(grep '^WRAP' "$STUBLOG" | tr '\n' ' ')) tree=$([ "$a" = "$b" ] && echo UNCHANGED || echo CHANGED) stderr=$(flat "$T/pc.err")"
	grep '^STUB limactl' "$STUBLOG" | sed -E 's#/[^ ]*/tmp\.[A-Za-z0-9]+/#<TMP>/#g' | cut -c1-150 | sed 's/^/    /'
}
pcb(){ n=$1; shift; pc old "$n" "$@"; pc new "$n" "$@"; }
pcb root_both kernel/review/ kernel/review/ sfx
pcb root_wt kernel/review/ kernel/review/d sfx
pcb root_workdir kernel/review/wt kernel/review/ sfx
pcb dslash_wt kernel/review//wt kernel/review/d sfx
pcb dslash_workdir kernel/review/wt kernel/review//d sfx
pcb dslash_root kernel/review// kernel/review/d sfx
pcb dot_last_root kernel/review/. kernel/review/d sfx
pcb dot_last_workdir kernel/review/wt kernel/review/. sfx
pcb dot_last_sub kernel/review/wt/. kernel/review/d sfx
pcb dotslash_mid kernel/review/x/./y kernel/review/d sfx
pcb dotslash_mid_workdir kernel/review/wt kernel/review/x/./y sfx
pcb dotslash_root kernel/review/./ kernel/review/d sfx
pcb root_noslash kernel/review kernel/review/d sfx
pcb dotdot kernel/review/../trees/ack-6.18 kernel/review/d sfx
pcb trees kernel/trees/ack-6.18 kernel/review/d sfx
pcb buildack kernel/review/wt kernel/build-ack618-lt8911 sfx
pcb abs /x/kernel/review/wt kernel/review/d sfx
pcb one_arg kernel/review/wt
pcb good kernel/review/wt kernel/review/d sfx
pcb good_trailing_slash kernel/review/wt/ kernel/review/d/ sfx
pcb good_dot_name kernel/review/wt.x kernel/review/.d
echo "# good case: old stub log against new stub log (temporary dir names replaced)"
for v in old new; do sed -E 's#/[^ ]*/tmp\.[A-Za-z0-9]+/#<TMP>/#g' "$T/stub_${v}_good.log" > "$T/stubn_$v.log"; done
cmp -s "$T/stubn_old.log" "$T/stubn_new.log"; echo "cmp exit=$? lines=$(wc -l < "$T/stubn_new.log" | tr -d ' ')"

echo "# PART 3: install_vm.sh Kconfig menu check (N1). Fake HOME, plain dir tree, no git repo. old = fix5 script, new = fix6 script."
echo "# Kconfig and Makefile: git show HEAD:drivers/media/i2c/<file> from the VM tree (read only), saved in <SCRATCH>/up."
iv(){ # $1 old|new  $2 case  $3 sed program for the Kconfig
	fh=$T/home_$1_$2; w=$fh/kernel/review/wt; mkdir -p "$w/drivers/media/i2c"
	sed "$3" "$S/up/Kconfig" > "$w/drivers/media/i2c/Kconfig"; cp "$S/up/Makefile" "$w/drivers/media/i2c/Makefile"
	if [ "$1" = old ]; then s=$S/old/install_vm.sh; else s=$G/install_vm.sh; fi
	(cd "$w" && find . -type f | LC_ALL=C sort | while read -r f; do shasum -a 256 "$f"; done) > "$T/iv_before"
	HOME=$fh bash "$s" "$L6" "$w" > "$T/iv.out" 2> "$T/iv.err"; rc=$?
	(cd "$w" && find . -type f | LC_ALL=C sort | while read -r f; do shasum -a 256 "$f"; done) > "$T/iv_after"
	tb=no; grep -q Traceback "$T/iv.err" && tb=yes
	cmp -s "$T/iv_before" "$T/iv_after"; eq=$?
	echo "[$2 $1] exit=$rc traceback=$tb menu_lines=$(grep -c '^menu "Video decoders"$' "$w/drivers/media/i2c/Kconfig") worktree=$([ $eq -eq 0 ] && echo UNCHANGED || echo CHANGED) files_before=$(wc -l < "$T/iv_before" | tr -d ' ') files_after=$(wc -l < "$T/iv_after" | tr -d ' ')"
	echo "    stdout=$(flat "$T/iv.out")"; echo "    stderr=$(flat "$T/iv.err")"
	sed 's/^/    after: /' "$T/iv_after" | cut -c1-110
}
ivb(){ iv old "$1" "$2"; iv new "$1" "$2"; }
ivb n1_no_menu 's/^menu "Video decoders"$/menu "Video decoderz"/'
ivb n1_no_endmenu_after_menu '/^menu "Video decoders"$/,$ s/^endmenu$/endmenux/'
ivb n1_empty_kconfig 'd'
echo "# END"
