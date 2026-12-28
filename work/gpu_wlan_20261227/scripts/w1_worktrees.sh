#!/bin/bash
# R03 round 7 (macpro): detached worktrees of the clean ACK clone at 58e1a36bc54c.
# wtA0 = 0001-0013, wtA = 0001-0013 + 0016-0018,
# wtB0 = 0001-0015, wtB = 0001-0015 + 0016-0018,
# wtC  = dependency checks of 0016-0018 (git apply --check only), removed at the end.
set -uo pipefail
T=$HOME/gt6-gki-study/ack
R=/mnt/ram/gt6_r7_gw
P=$R/linux-6.18
HEADC=58e1a36bc54cdd07a88ad6196c92340ba2797a9f
S13="0001-drm-bridge-add-lontium-lt8911exb.patch 0002-input-misc-add-zxw-io.patch
0003-media-i2c-add-pr2000-and-lt8918.patch soc_camera/0004-i2c-qcom-cci-add-sm6125.patch
soc_camera/0005-media-qcom-camss-add-sm6125.patch soc_camera/0006-arm64-dts-qcom-sm6125-add-cci-and-camss.patch
0007-arm64-dts-qcom-sm6125-add-aucar-gt6.patch 0008-dt-bindings-vendor-prefixes-add-aucar.patch
0009-dt-bindings-arm-qcom-add-aucar-gt6-car.patch 0010-dt-bindings-watchdog-qcom-wdt-add-sm6125.patch
soc_thermal/0011-arm64-dts-qcom-sm6125-add-tsens-cpufreq-thermal.patch
soc_thermal/0012-dt-bindings-add-sm6125-tsens-cpufreq-hw.patch
0013-nvmem-qcom-make-the-fuse-driver-read-only.patch"
S15="soc_icc/0014-interconnect-qcom-add-sm6125-provider.patch
soc_icc/0015-arm64-dts-qcom-sm6125-add-interconnect-nodes.patch"
S18="soc_gpu_wlan/0016-soc-qcom-pd-mapper-add-support-for-sm6125.patch
soc_gpu_wlan/0017-arm64-dts-qcom-sm6125-add-gpu.patch
soc_gpu_wlan/0018-arm64-dts-qcom-sm6125-add-wcn3990-wifi.patch"
echo "clone HEAD $(git -C "$T" rev-parse HEAD)"
apply_set() {
	local w=$1; shift
	cd "$w" || return 1
	for p in "$@"; do
		if git apply --check "$P/$p" 2> "$R/logs/apply_err.tmp"; then
			git apply "$P/$p"
			echo "APPLY OK $(basename "$w") $p $(sha256sum "$P/$p" | cut -c1-64)"
		else
			echo "APPLY FAIL $(basename "$w") $p: $(tr '\n' ' ' < "$R/logs/apply_err.tmp")"
		fi
	done
}
for w in wtA0 wtA wtB0 wtB wtC; do
	git -C "$T" worktree add --detach "$R/$w" "$HEADC" > /dev/null 2>&1
	echo "worktree $w rc=$? HEAD $(git -C "$R/$w" rev-parse HEAD) status_lines $(git -C "$R/$w" status --porcelain | wc -l)"
done
# shellcheck disable=SC2086
apply_set "$R/wtA0" $S13
apply_set "$R/wtA" $S13 $S18
apply_set "$R/wtB0" $S13 $S15
apply_set "$R/wtB" $S13 $S15 $S18
echo "--- dependency checks in wtC (git apply --check, exit code)"
cd "$R/wtC" || exit 1
chk() { git apply --check "$P/$1" > /dev/null 2>&1; echo "CHECK rc=$? state=[$2] patch=$1"; }
chk soc_gpu_wlan/0016-soc-qcom-pd-mapper-add-support-for-sm6125.patch "HEAD only"
chk soc_gpu_wlan/0017-arm64-dts-qcom-sm6125-add-gpu.patch "HEAD only"
chk soc_gpu_wlan/0018-arm64-dts-qcom-sm6125-add-wcn3990-wifi.patch "HEAD only"
for p in $S13; do
	case $p in soc_camera/0006*) continue;; esac
	git apply "$P/$p" || echo "wtC apply FAIL $p"
done
chk soc_gpu_wlan/0017-arm64-dts-qcom-sm6125-add-gpu.patch "0001-0013 without 0006"
git apply "$P/soc_gpu_wlan/0016-soc-qcom-pd-mapper-add-support-for-sm6125.patch"
chk soc_gpu_wlan/0018-arm64-dts-qcom-sm6125-add-wcn3990-wifi.patch "0001-0013 without 0006, 0016, without 0017"
cd "$R" && git -C "$T" worktree remove --force "$R/wtC"
echo "wtC removed rc=$?"
echo "--- equality with the R03 final test tree (dt3/ack_clean, final.sh F02)"
diff -rq --exclude=.git "$HOME/gt6_work/dt3/ack_clean" "$R/wtA" > "$R/logs/w1_diff_ack_clean.txt" 2>&1
echo "diff -rq dt3/ack_clean wtA rc=$? lines $(wc -l < "$R/logs/w1_diff_ack_clean.txt")"
echo "--- changed files per worktree (git status --porcelain)"
for w in wtA0 wtA wtB0 wtB; do
	echo "$w $(git -C "$R/$w" status --porcelain | wc -l)"
done
echo "--- files that 0016-0018 change (wtA0 -> wtA, wtB0 -> wtB)"
diff -rq --exclude=.git "$R/wtA0" "$R/wtA"
diff -rq --exclude=.git "$R/wtB0" "$R/wtB"
echo "w1 done"
