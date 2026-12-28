#!/bin/bash
# Round 7 (macpro): defconfig + merge_config.sh -m + olddefconfig for variants 7a and 7b,
# with the Android clang r596125 (D70). Steps as round 6 m2_config.sh.
#   7a: wt7a, gt6_minimal + gt6_net_thermal + gt6_gpu_wlan
#   7b: wt7b, gt6_minimal + gt6_net_thermal + gt6_gpu_wlan + gt6_icc
set -euo pipefail
export PATH=~/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125/bin:$PATH
S=/mnt/ram/gt6_r7
P=$S/linux-6.18/arch/arm64/configs
echo "clang: $(command -v clang)"
for v in 7a 7b; do
	W=$S/wt$v
	B=$S/build-r$v
	if [ -e "$B" ]; then
		echo "build dir $B exists; stop"
		exit 1
	fi
	mkdir -p "$B"
	F="gt6_minimal.fragment gt6_net_thermal.fragment gt6_gpu_wlan.fragment"
	[ "$v" = 7b ] && F="$F gt6_icc.fragment"
	for f in $F; do cp "$P/$f" "$B/"; done
	echo "=== variant $v: fragments $F"
	cd "$W"
	make O="$B" ARCH=arm64 LLVM=1 defconfig
	args=()
	for f in $F; do args+=("$B/$f"); done
	KCONFIG_CONFIG=$B/.config scripts/kconfig/merge_config.sh -m -O "$B" "$B/.config" "${args[@]}" > "$S/logs/merge_r$v.log" 2>&1
	make O="$B" ARCH=arm64 LLVM=1 olddefconfig
	sha256sum "$B/.config"
	stat -c "%n %s" "$B/.config"
done
echo "--- comparison with the R03 build-test configs of work/gpu_wlan_20261227 (macpro /mnt/ram/gt6_r7_gw)"
for p in "7a bA" "7b bB"; do
	set -- $p
	if [ -f "/mnt/ram/gt6_r7_gw/$2/.config" ]; then
		if cmp -s "$S/build-r$1/.config" "/mnt/ram/gt6_r7_gw/$2/.config"; then
			echo "r$1 .config = gt6_r7_gw/$2/.config"
		else
			echo "r$1 .config DIFFERS from gt6_r7_gw/$2/.config"
		fi
	else
		echo "gt6_r7_gw/$2/.config not found"
	fi
done
echo "m5 done rc=0"
