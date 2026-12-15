#!/bin/bash
# Round 2: panel-edp built in, vmlinux for Module.symvers, then the .ko with W=1.
T=~/kernel/trees/ack-6.18
B=~/kernel/build-ack618-lt8911
N=${1:-2}
L=$B/build_$N.log
cd $T
M="make O=$B ARCH=arm64 LLVM=1"
run() { echo "### CMD: $*" >> $L; "$@" >> $L 2>&1; rc=$?; echo "### EXIT: $rc" >> $L; return $rc; }
: > $L
run ./scripts/config --file $B/.config -e BACKLIGHT_CLASS_DEVICE -e DRM_PANEL_EDP -m DRM_LONTIUM_LT8911EXB
run $M olddefconfig
grep -E "^CONFIG_(DRM|DRM_MSM|DRM_PANEL_EDP|DRM_DISPLAY_DP_AUX_BUS|DRM_DISPLAY_HELPER|DRM_LONTIUM_LT8911EXB|BACKLIGHT_CLASS_DEVICE)=" $B/.config >> $L
run $M -j10 vmlinux
run $M -j10 W=1 drivers/gpu/drm/bridge/lontium-lt8911exb.o
run $M -j10 W=1 drivers/gpu/drm/bridge/lontium-lt8911exb.ko
run $M -j10 W=1 drivers/gpu/drm/bridge/
run $M -j10 W=1 drivers/gpu/drm/panel/panel-edp.o drivers/gpu/drm/display/
echo DONE >> $L
