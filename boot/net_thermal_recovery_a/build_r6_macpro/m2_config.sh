#!/bin/bash
# Round 6 (macpro): defconfig + merge_config.sh -m + olddefconfig for image A and image 2,
# with the Android clang r596125 (ACK build.config.constants CLANG_VERSION). Steps as round 5.
set -euo pipefail
export PATH=~/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125/bin:$PATH
W=/mnt/ram/gt6_r6_wt
S=/mnt/ram/gt6_r6
P=$S/linux-6.18/arch/arm64/configs
BA=$S/build-gt6min
B2=$S/build-gt6net
for B in "$BA" "$B2"; do
	if [ -e "$B" ]; then
		echo "build dir $B exists; stop"
		exit 1
	fi
	mkdir -p "$B"
	cp "$P/gt6_minimal.fragment" "$P/gt6_net_thermal.fragment" "$B/"
done
echo "clang: $(command -v clang)"
cd "$W"
echo "=== image A"
make O="$BA" ARCH=arm64 LLVM=1 defconfig
KCONFIG_CONFIG=$BA/.config scripts/kconfig/merge_config.sh -m -O "$BA" "$BA/.config" "$BA/gt6_minimal.fragment" > "$S/merge_gt6min.log" 2>&1
make O="$BA" ARCH=arm64 LLVM=1 olddefconfig
echo "=== image 2"
make O="$B2" ARCH=arm64 LLVM=1 defconfig
KCONFIG_CONFIG=$B2/.config scripts/kconfig/merge_config.sh -m -O "$B2" "$B2/.config" "$B2/gt6_minimal.fragment" "$B2/gt6_net_thermal.fragment" > "$S/merge_gt6net.log" 2>&1
make O="$B2" ARCH=arm64 LLVM=1 olddefconfig
sha256sum "$BA/.config" "$B2/.config"
echo "m2 done rc=0"
