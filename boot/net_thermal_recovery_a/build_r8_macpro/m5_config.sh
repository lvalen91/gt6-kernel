#!/bin/bash
# Round 8 (macpro): defconfig + merge_config.sh -m + olddefconfig for variants 8a and 8b, with
# the Android clang r596125 (D70). Steps as build_r7_macpro/m5_config.sh.
#   8a: wt8a, gt6_minimal + gt6_net_thermal + gt6_gpu_wlan + gt6_d74_removals
#   8b: wt8b, gt6_minimal + gt6_net_thermal + gt6_gpu_wlan + gt6_icc + gt6_d74_removals
set -euo pipefail
export PATH=~/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125/bin:$PATH
S=/mnt/ram/gt6_r8
P=$S/linux-6.18/arch/arm64/configs
echo "clang: $(command -v clang)"
for v in 8a 8b; do
	W=$S/wt$v
	B=$S/build-r$v
	if [ -e "$B" ]; then
		echo "build dir $B exists; stop"
		exit 1
	fi
	mkdir -p "$B"
	F="gt6_minimal.fragment gt6_net_thermal.fragment gt6_gpu_wlan.fragment"
	[ "$v" = 8b ] && F="$F gt6_icc.fragment"
	F="$F gt6_d74_removals.fragment"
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
echo "m5 done rc=0"
