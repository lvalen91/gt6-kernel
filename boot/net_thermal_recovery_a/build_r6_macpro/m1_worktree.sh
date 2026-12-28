#!/bin/bash
# Round 6 (macpro): clean ACK worktree at 58e1a36bc in /mnt/ram, apply 0001-0013 in order,
# compare with the linux-6.18 sources (as round 5 s1_worktree.sh).
set -euo pipefail
T=~/gt6-gki-study/ack
W=/mnt/ram/gt6_r6_wt
P=/mnt/ram/gt6_r6/linux-6.18
git -C "$T" worktree add --detach "$W" 58e1a36bc54cdd07a88ad6196c92340ba2797a9f
cd "$W"
echo "HEAD $(git rev-parse HEAD)"
echo "changed files before apply: $(git status --porcelain | wc -l)"
for p in 0001-drm-bridge-add-lontium-lt8911exb.patch 0002-input-misc-add-zxw-io.patch \
	0003-media-i2c-add-pr2000-and-lt8918.patch soc_camera/0004-i2c-qcom-cci-add-sm6125.patch \
	soc_camera/0005-media-qcom-camss-add-sm6125.patch soc_camera/0006-arm64-dts-qcom-sm6125-add-cci-and-camss.patch \
	0007-arm64-dts-qcom-sm6125-add-aucar-gt6.patch 0008-dt-bindings-vendor-prefixes-add-aucar.patch \
	0009-dt-bindings-arm-qcom-add-aucar-gt6-car.patch 0010-dt-bindings-watchdog-qcom-wdt-add-sm6125.patch \
	soc_thermal/0011-arm64-dts-qcom-sm6125-add-tsens-cpufreq-thermal.patch \
	soc_thermal/0012-dt-bindings-add-sm6125-tsens-cpufreq-hw.patch \
	0013-nvmem-qcom-make-the-fuse-driver-read-only.patch; do
	git apply --check "$P/$p"
	git apply "$P/$p"
	echo "APPLY OK $p $(sha256sum "$P/$p" | cut -c1-16)"
done
echo "changed or new files after apply: $(git status --porcelain | wc -l)"
cd "$P"
for f in $(find arch drivers Documentation include -type f \( -name "*.c" -o -name "*.h" -o -name "*.dts" -o -name "*.dtsi" -o -name "*.yaml" \) | sort); do
	if [ -f "$W/$f" ]; then
		if cmp -s "$f" "$W/$f"; then echo "EQ $f"; else echo "DIFF $f"; fi
	else
		echo "NOT-IN-WORKTREE $f"
	fi
done
echo "m1 done rc=0"
