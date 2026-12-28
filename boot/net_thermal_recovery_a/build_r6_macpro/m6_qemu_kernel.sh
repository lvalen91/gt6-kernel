#!/bin/bash
# Round 6 (macpro) QEMU-only kernel: copy of the image 2 build dir, plus CONFIG_USB_DUMMY_HCD=y
# (as R4.11 and R5.07). Never for the unit.
set -euo pipefail
export PATH=~/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125/bin:$PATH
W=/mnt/ram/gt6_r6_wt
S=/mnt/ram/gt6_r6
B=$S/build-gt6net
BQ=$S/build-gt6net-qemu
rm -rf "$BQ"
cp -a "$B" "$BQ"
cd "$W"
scripts/config --file "$BQ/.config" -e USB_DUMMY_HCD
make O="$BQ" ARCH=arm64 LLVM=1 olddefconfig
echo "=== config diff (image kernel -> QEMU kernel)"
diff "$B/.config" "$BQ/.config" || true
export KBUILD_BUILD_USER=gt6 KBUILD_BUILD_HOST=build
export KBUILD_BUILD_TIMESTAMP="Thu Dec 24 00:00:00 UTC 2026"
make O="$BQ" ARCH=arm64 LLVM=1 -j48 Image > "$S/build_qemu_image.log" 2>&1
echo "make Image (QEMU kernel) rc=$?"
mkdir -p "$S/out_gt6net_qemu"
cp "$BQ/arch/arm64/boot/Image" "$BQ/.config" "$S/out_gt6net_qemu/"
sha256sum "$S/out_gt6net_qemu/Image" "$S/out_gt6net_qemu/.config"
stat -c "%n %s" "$S/out_gt6net_qemu/Image"
strings -a "$S/out_gt6net_qemu/Image" | grep -m1 "Linux version"
echo "m6 done"
