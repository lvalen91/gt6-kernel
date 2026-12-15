#!/bin/bash
# usage: gen_tests.sh   (run in the VM)
# Tests of dts_test.sh and install_vm.sh in the review worktree fixwork/gen.
W=~/kernel/review/fix3-harness/fixwork; SC=$W/sc
echo "== dts_test.sh on gen (patch 0003 only), build dir build-fix3/gcc-y"
git -C $W/gen status --short
bash $SC/dts_test.sh $W/gen ~/kernel/review/build-fix3/gcc-y; echo "dts_test_exit=$?"
ls ~/kernel/review/build-fix3/gcc-y/camtest
echo "gen status lines after dts_test.sh: $(git -C $W/gen status --short | wc -l)"
echo "== dts_test.sh guard"
bash $SC/dts_test.sh ~/kernel/trees/ack-6.18 ~/kernel/review/build-fix3/gcc-y; echo "guard_exit=$?"
echo "== install_vm.sh on gen after a reset"
bash $W/gen_reset.sh $W/gen
bash $SC/install_vm.sh $W/proj $W/gen; echo "install_exit=$?"
git -C $W/gen status --short
for f in drivers/media/i2c/Kconfig drivers/media/i2c/Makefile drivers/media/i2c/pr2000.c drivers/media/i2c/lt8918.c Documentation/devicetree/bindings/media/i2c/techpoint,pr2000.yaml Documentation/devicetree/bindings/media/i2c/lontium,lt8918.yaml; do
	cmp -s $W/gen/$f $W/clean/$f && echo "SAME-AS-PATCHED-TREE $f" || echo "DIFFERENT $f"
done
echo "== install_vm.sh guard"
bash $SC/install_vm.sh $W/proj ~/kernel/trees/ack-6.18; echo "guard_exit=$?"
echo "== working copy ~/kernel/trees/ack-6.18: status lines for the camera paths"
git -C ~/kernel/trees/ack-6.18 status --short | wc -l
