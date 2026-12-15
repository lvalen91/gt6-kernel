#!/bin/bash
# usage: vm_script_tests.sh   (run in the VM)
# Tests of dts_test.sh, install_vm.sh and the shellcheck directives.
# sc_old holds the fix3 scripts. sc holds the fix4 scripts.
W=~/kernel/review/fix4-harness/fixwork
BB=~/kernel/review/build-fix4/gcc-y
PROT=~/kernel/build-ack618-lt8911
echo "== V1.8 dts_test.sh with a forbidden build dir and a stub mkdir"
mkdir() { echo "STUB mkdir called: $*"; return 0; }
export -f mkdir
ls -d "$PROT/camtest" 2>&1; echo "ls_before_exit=$?"
for v in sc_old sc; do
	echo "-- $v"
	bash "$W/$v/dts_test.sh" "$W/gen" "$PROT"; echo "$v dts_guard_exit=$?"
done
unset -f mkdir
ls -d "$PROT/camtest" 2>&1; echo "ls_after_exit=$?"
echo "== V1.8 dts_test.sh (new) with a forbidden worktree"
bash "$W/sc/dts_test.sh" ~/kernel/trees/ack-6.18 "$BB"; echo "guard_worktree_exit=$?"
echo "== V1.8 dts_test.sh (new) on gen (patch 0003 only), build dir build-fix4/gcc-y"
git -C "$W/gen" status --short
rm -rf "$BB/camtest"
bash "$W/sc/dts_test.sh" "$W/gen" "$BB"; echo "dts_test_exit=$?"
ls "$BB/camtest"
echo "gen status lines after dts_test.sh: $(git -C "$W/gen" status --short | wc -l)"
echo "== V1.11 install_vm.sh (new) on gen after a reset"
bash "$W/gen_reset.sh" "$W/gen"
bash "$W/sc/install_vm.sh" "$W/proj" "$W/gen"; echo "install_exit=$?"
for f in drivers/media/i2c/Kconfig drivers/media/i2c/Makefile drivers/media/i2c/pr2000.c drivers/media/i2c/lt8918.c Documentation/devicetree/bindings/media/i2c/techpoint,pr2000.yaml Documentation/devicetree/bindings/media/i2c/lontium,lt8918.yaml; do
	cmp -s "$W/gen/$f" "$W/clean/$f" && echo "SAME-AS-PATCHED-TREE $f" || echo "DIFFERENT $f"
done
echo "== install_vm.sh guard"
bash "$W/sc/install_vm.sh" "$W/proj" ~/kernel/trees/ack-6.18; echo "guard_exit=$?"
echo "== V1.13 shellcheck and bash -n"
shellcheck --version | sed -n 2p
for v in sc_old sc; do
	echo "-- $v"
	( cd "$W/$v" && sha256sum ./*.sh
	for f in rebuild.sh check_equal.sh install_vm.sh mkpatch_vm.sh patch_check.sh dts_test.sh; do
		shellcheck "$f"; echo "SHELLCHECK $v/$f exit=$?"
		bash -n "$f"; echo "BASH-N $v/$f exit=$?"
		echo "DIRECTIVES $v/$f total=$(grep -c 'shellcheck disable=' "$f") with_reason=$(grep -c 'shellcheck disable=[A-Z0-9,]* # ' "$f")"
	done )
done
echo "== V1.13 mkpatch_vm.sh (new) without the 3 directives at lines 44, 48, 51"
sed '44d;48d;51d' "$W/sc/mkpatch_vm.sh" > "$W/mkpatch_nodir.sh"
sed -n '44p;48p;51p' "$W/sc/mkpatch_vm.sh"
shellcheck -f gcc "$W/mkpatch_nodir.sh"; echo "shellcheck_without_directives_exit=$?"
rm -f "$W/mkpatch_nodir.sh"
