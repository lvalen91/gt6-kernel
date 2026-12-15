#!/bin/bash
# usage: sim_setup.sh   (run in the VM)
# Make the harness copy ~/kernel/review/r9-harness from the project harness
# (work/code_review_20261214/sim/harness). Change the paths to the r9 dirs.
set -e
W=~/kernel/review/r9-work; H=~/kernel/review/r9-harness
rm -rf "$H"; mkdir -p "$H"
cp -r "$W"/h/sim/harness/. "$H"/
cp "$W"/h/fix2/scripts/runq.sh "$H"/
# shellcheck disable=SC2046,SC2016 # The file list is words. The sed text is literal.
sed -i -e 's#kernel/review/sim-harness#kernel/review/r9-harness#g' \
	-e 's#kernel/review/fix2-harness#kernel/review/r9-harness#g' \
	-e 's#/home/<VM-USER>/kernel/review/build-sim#$HOME/kernel/review/r9-build/sim#g' \
	-e 's#kernel/review/build-sim#kernel/review/r9-build/sim#g' \
	-e 's#kernel/review/sim\b#kernel/review/r9#g' \
	-e 's#kernel/review/qemu#kernel/review/r9-harness/q#g' \
	$(grep -rl "kernel/review" "$H")
mkdir -p "$H"/q/logs "$H"/q/dtb
grep -rn "kernel/review" "$H" | grep -v "r9" || echo "all paths are r9 paths"
