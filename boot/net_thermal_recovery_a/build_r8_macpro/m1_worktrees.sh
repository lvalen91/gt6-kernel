#!/bin/bash
# Round 8 (macpro): two clean ACK worktrees at 58e1a36bc in /mnt/ram/gt6_r8, with the
# round 7 patch sets (build_r7_macpro/m1_worktrees.sh and m3_apply0019.sh).
#   wt8a: 0001-0013, then 0016-0018 (= r7a, D71)
#   wt8b: 0001-0013, 0014, 0015, 0016-0018, 0019 (= r7b, D71)
# git apply --check, then git apply, for each patch in this order. No commit.
set -euo pipefail
T=~/gt6-gki-study/ack
S=/mnt/ram/gt6_r8
P=$S/linux-6.18
BASE="0001-drm-bridge-add-lontium-lt8911exb.patch 0002-input-misc-add-zxw-io.patch
0003-media-i2c-add-pr2000-and-lt8918.patch soc_camera/0004-i2c-qcom-cci-add-sm6125.patch
soc_camera/0005-media-qcom-camss-add-sm6125.patch soc_camera/0006-arm64-dts-qcom-sm6125-add-cci-and-camss.patch
0007-arm64-dts-qcom-sm6125-add-aucar-gt6.patch 0008-dt-bindings-vendor-prefixes-add-aucar.patch
0009-dt-bindings-arm-qcom-add-aucar-gt6-car.patch 0010-dt-bindings-watchdog-qcom-wdt-add-sm6125.patch
soc_thermal/0011-arm64-dts-qcom-sm6125-add-tsens-cpufreq-thermal.patch
soc_thermal/0012-dt-bindings-add-sm6125-tsens-cpufreq-hw.patch
0013-nvmem-qcom-make-the-fuse-driver-read-only.patch"
ICC="soc_icc/0014-interconnect-qcom-add-sm6125-provider.patch soc_icc/0015-arm64-dts-qcom-sm6125-add-interconnect-nodes.patch"
GW="soc_gpu_wlan/0016-soc-qcom-pd-mapper-add-support-for-sm6125.patch soc_gpu_wlan/0017-arm64-dts-qcom-sm6125-add-gpu.patch
soc_gpu_wlan/0018-arm64-dts-qcom-sm6125-add-wcn3990-wifi.patch"
V="soc_icc/0019-arm64-dts-qcom-sm6125-add-interconnect-votes-for-ufs-and-usb.patch"
echo "clone HEAD $(git -C "$T" rev-parse HEAD), status lines $(git -C "$T" status --porcelain | wc -l)"
for v in 8a 8b; do
	W=$S/wt$v
	if [ "$v" = 8a ]; then LIST="$BASE $GW"; else LIST="$BASE $ICC $GW $V"; fi
	git -C "$T" worktree add --detach "$W" 58e1a36bc54cdd07a88ad6196c92340ba2797a9f
	cd "$W"
	echo "=== wt$v HEAD $(git rev-parse HEAD), changed files before apply: $(git status --porcelain | wc -l)"
	for p in $LIST; do
		git apply --check "$P/$p"
		git apply "$P/$p"
		echo "APPLY OK wt$v $p $(sha256sum "$P/$p" | cut -c1-16)"
	done
	echo "wt$v changed or new files after apply: $(git status --porcelain | wc -l)"
done
echo "--- files that differ between wt8a and wt8b (diff -rq, without .git)"
diff -rq --exclude=.git "$S/wt8a" "$S/wt8b" || true
echo "m1 done rc=0"
