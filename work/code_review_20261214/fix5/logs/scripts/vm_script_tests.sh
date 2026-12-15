#!/bin/bash
# usage: vm_script_tests.sh   (run in the VM)
# Tests of install_vm.sh on a review worktree, shellcheck, bash -n, py_compile.
# sc_old holds the fix4 scripts. sc holds the fix5 scripts.
H=~/kernel/review/fix5-harness
GEN=~/kernel/review/fix5-gen
CLEAN=~/kernel/review/fix5-clean
B=Documentation/devicetree/bindings/media/i2c
FILES="drivers/media/i2c/Kconfig drivers/media/i2c/Makefile drivers/media/i2c/pr2000.c drivers/media/i2c/lt8918.c $B/techpoint,pr2000.yaml $B/lontium,lt8918.yaml"
reset_gen() { # Put the paths of the patch 0003 back into the HEAD state. No commit.
	( cd "$GEN" && git checkout -q HEAD -- drivers/media/i2c/Kconfig drivers/media/i2c/Makefile &&
	rm -f drivers/media/i2c/pr2000.c drivers/media/i2c/lt8918.c "$B/techpoint,pr2000.yaml" "$B/lontium,lt8918.yaml" arch/arm64/boot/dts/qcom/gt6-camera-inputs.dtsi
	echo "reset: status lines in fix5-gen: $(git status --short | wc -l)" )
}
state() { ( cd "$GEN" && git status --short --untracked-files=all; sha256sum drivers/media/i2c/Kconfig drivers/media/i2c/Makefile ); }
echo "== install_vm.sh on the review worktree fix5-gen (ACK HEAD), fix4 script and fix5 script"
for v in sc_old sc; do
	echo "-- $v"
	reset_gen
	bash "$H/$v/install_vm.sh" "$H/proj" "$GEN" > "$H/inst_$v.out" 2>&1; echo "$v install_exit=$?"
	tail -4 "$H/inst_$v.out"
	# shellcheck disable=SC2086 # The list is words.
	for f in $FILES; do
		if cmp -s "$GEN/$f" "$CLEAN/$f"; then echo "$v SAME-AS-PATCHED-TREE $f"; else echo "$v DIFFERENT $f"; fi
	done
	echo "$v status lines in fix5-gen after the install: $(cd "$GEN" && git status --short --untracked-files=all | wc -l)"
done
echo "== W5.8 and W5.9 on the review worktree: a Makefile without a later VIDEO_ name (fix5-gen copy of Makefile changed for the test)"
for v in sc_old sc; do
	echo "-- $v"
	reset_gen
	grep -v 'CONFIG_VIDEO_' "$GEN/drivers/media/i2c/Makefile" > "$H/Makefile.test"; cp "$H/Makefile.test" "$GEN/drivers/media/i2c/Makefile"
	state > "$H/state_before"
	bash "$H/$v/install_vm.sh" "$H/proj" "$GEN" > "$H/inst2_$v.out" 2> "$H/inst2_$v.err"; echo "$v install_exit=$? stderr_lines=$(wc -l < "$H/inst2_$v.err")"
	sed 's/^/  stderr: /' "$H/inst2_$v.err"
	state > "$H/state_after"
	if cmp -s "$H/state_before" "$H/state_after"; then echo "$v WORKTREE NOT CHANGED ($(wc -l < "$H/state_before") state lines)"; else echo "$v WORKTREE CHANGED:"; diff "$H/state_before" "$H/state_after" | grep '^[<>]' | sed 's/^/  /'; fi
done
reset_gen
echo "== install_vm.sh (new) guards: the working copy, the review root"
bash "$H/sc/install_vm.sh" "$H/proj" ~/kernel/trees/ack-6.18; echo "guard_trees_exit=$?"
bash "$H/sc/install_vm.sh" "$H/proj" ~/kernel/review; echo "guard_review_root_exit=$?"
echo "== shellcheck and bash -n"
shellcheck --version | sed -n 2p
for v in sc_old sc; do
	echo "-- $v"
	( cd "$H/$v" && sha256sum ./*.sh
	for f in rebuild.sh check_equal.sh install_vm.sh mkpatch_vm.sh patch_check.sh dts_test.sh; do
		shellcheck "$f"; echo "SHELLCHECK $v/$f exit=$?"
		bash -n "$f"; echo "BASH-N $v/$f exit=$?"
		echo "DIRECTIVES $v/$f total=$(grep -c 'shellcheck disable=' "$f") with_reason=$(grep -c 'shellcheck disable=[A-Z0-9,]* # ' "$f")"
	done )
done
echo "== python3 -I -m py_compile in the VM (copies in a temporary dir)"
python3 --version
X=$(mktemp -d); cp "$H/gen_cam_tables.py" "$H/install_embedded.py" "$X/"
( cd "$X" && python3 -I -m py_compile gen_cam_tables.py; echo "py_compile gen_cam_tables.py exit=$?"; python3 -I -m py_compile install_embedded.py; echo "py_compile install_embedded.py exit=$?" )
rm -rf "$X"
