#!/bin/bash
# Configure and build the LT8911EXB objects. Log: $B/build_<n>.log
T=~/kernel/trees/ack-6.18
B=~/kernel/build-ack618-lt8911
N=${1:-1}
L=$B/build_$N.log
cd $T
M="make O=$B ARCH=arm64 LLVM=1"
run() { echo "### CMD: $*" >> $L; "$@" >> $L 2>&1; rc=$?; echo "### EXIT: $rc" >> $L; return $rc; }
: > $L
run ./scripts/config --file $B/.config -e DRM -e QCOM_LLCC -e QCOM_OCMEM -e QCOM_AOSS_QMP -e DRM_MSM -e DRM_PANEL_EDP -e DRM_DISPLAY_HELPER -e DRM_DISPLAY_DP_AUX_BUS -m DRM_LONTIUM_LT8911EXB
run $M olddefconfig
grep -E "^CONFIG_(DRM|DRM_MSM|DRM_PANEL_EDP|DRM_DISPLAY_DP_AUX_BUS|DRM_DISPLAY_HELPER|DRM_LONTIUM_LT8911EXB)=" $B/.config >> $L
run $M -j10 W=1 drivers/gpu/drm/bridge/lontium-lt8911exb.o
run $M -j10 W=1 drivers/gpu/drm/bridge/
echo DONE >> $L
