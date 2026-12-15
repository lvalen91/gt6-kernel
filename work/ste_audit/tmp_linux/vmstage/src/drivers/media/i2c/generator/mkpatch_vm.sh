#!/bin/bash
# Make 0003 patch of the camera input files only; keep the tree uncommitted.
set -e
T=~/kernel/trees/ack-6.18; B=~/kernel/build-ack618-lt8911
SRC=$HOME/Desktop/GT6_capture_20261209/software/re_drivers/linux-6.18
OUT=$B/0003-media-i2c-add-pr2000-and-lt8918.patch
NEW="drivers/media/i2c/pr2000.c drivers/media/i2c/lt8918.c Documentation/devicetree/bindings/media/i2c/techpoint,pr2000.yaml Documentation/devicetree/bindings/media/i2c/lontium,lt8918.yaml arch/arm64/boot/dts/qcom/gt6-camera-inputs.dtsi"
MOD="drivers/media/i2c/Kconfig drivers/media/i2c/Makefile"
cd $T
git add -N $NEW
{ cat $SRC/.patch_header.txt; git diff --stat HEAD -- $MOD $NEW | sed 's/^/ /' ; echo; git diff HEAD -- $MOD $NEW; echo "-- "; echo "2.43.0"; echo; } > $OUT
git reset -q -- $NEW
rm -rf /tmp/camwt; git worktree add -q --detach /tmp/camwt HEAD
cd /tmp/camwt && git apply --check $OUT && echo APPLY_CHECK_OK
cd $T && git worktree remove --force /tmp/camwt
cp $OUT $SRC/
git status --short
