#!/bin/bash
# usage: static.sh   (run in the VM)
# W=1 builds of pr2000.o with CONFIG_WERROR=y (gcc and LLVM=1, =y and =m),
# then sparse C=2 and smatch. The config script is fix2/scripts/mkcfg.sh with
# the r9 worktree. Use 8 make jobs at most.
S=~/kernel/review/r9; BB=~/kernel/review/r9-build; W=~/kernel/review/r9-work
O=drivers/media/i2c/pr2000.o; C=drivers/media/i2c/pr2000.c
sed 's#kernel/review/fix2#kernel/review/r9#' "$W"/h/fix2/scripts/mkcfg.sh > "$W"/mkcfg.sh
fail=0
for v in "gcc-y y" "gcc-m m" "llvm-y y LLVM=1" "llvm-m m LLVM=1"; do
	# shellcheck disable=SC2086 # The variable holds words.
	set -- $v
	d=$1; yn=$2; ll=${3:-}
	echo "== config $d"
	# shellcheck disable=SC2086 # $ll is empty or one word.
	bash "$W"/mkcfg.sh "$BB/$d" "$yn" $ll || fail=1
	cd "$S" || exit 1
	rm -f "$BB/$d/$O"
	# shellcheck disable=SC2086 # $ll is empty or one word.
	make O="$BB/$d" ARCH=arm64 $ll -j8 W=1 "$O" > "$BB/build_$d.log" 2>&1
	rc=$?
	echo "BUILD $d exit=$rc warning_lines=$(grep -c 'warning:' "$BB/build_$d.log") error_lines=$(grep -c 'error:' "$BB/build_$d.log") module_flag=$(grep -c -- '-DMODULE' "$BB/$d/drivers/media/i2c/.pr2000.o.cmd")"
	grep -A3 'warning:\|error:' "$BB/build_$d.log" | head -30
	sha256sum "$BB/$d/$O" | sed "s#$BB/##"
	[ $rc -eq 0 ] || fail=1
done
cd "$S" || exit 1
echo "== sparse C=2 (gcc-m)"
sparse --version
make O="$BB/gcc-m" ARCH=arm64 -j4 C=2 CF=-D__CHECK_ENDIAN__ "$O" > "$BB/sparse.log" 2>&1
rc=$?
echo "SPARSE exit=$rc lines with pr2000.c: $(grep -c 'pr2000\.c' "$BB/sparse.log") warning_lines=$(grep -c 'warning:' "$BB/sparse.log") error_lines=$(grep -c 'error:' "$BB/sparse.log")"
grep 'pr2000\.c\|warning:\|error:' "$BB/sparse.log" | head -20
[ $rc -eq 0 ] || fail=1
echo "== smatch (gcc-m)"
rm -f "$C.smatch" "$BB/gcc-m/$C.smatch"
make O="$BB/gcc-m" ARCH=arm64 -j4 C=2 CHECK="$HOME/kernel/review/tools/smatch/smatch -p=kernel --file-output" "$O" > "$BB/smatch.log" 2>&1
rc=$?
echo "SMATCH exit=$rc"
for f in "$BB/gcc-m/$C.smatch" "$C.smatch"; do
	if [ -f "$f" ]; then echo "smatch output file $(basename "$f"): $(wc -l < "$f") lines"; cat "$f"; rm -f "$f"; fi
done
grep 'pr2000\.c\|warn:\|error:' "$BB/smatch.log" | head -20
[ $rc -eq 0 ] || fail=1
echo "== checkpatch --strict on the new patch 0003"
scripts/checkpatch.pl --strict "$W"/proj/0003-media-i2c-add-pr2000-and-lt8918.patch > "$BB/checkpatch.log" 2>&1
echo "CHECKPATCH exit=$?"
grep -A3 '^WARNING\|^ERROR\|^CHECK' "$BB/checkpatch.log"
grep '^total:' "$BB/checkpatch.log"
sha256sum "$W"/proj/0003-media-i2c-add-pr2000-and-lt8918.patch | sed "s#$W/##"
echo "RESULT fail=$fail"
exit $fail
