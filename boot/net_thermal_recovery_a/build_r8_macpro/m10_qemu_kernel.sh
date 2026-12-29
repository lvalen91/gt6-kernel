#!/bin/bash
# Round 8 (macpro) QEMU-only kernels: a copy of each image build dir, plus CONFIG_USB_DUMMY_HCD=y
# (as build_r7_macpro/m10_qemu_kernel.sh). Never for the unit.
set -uo pipefail
rc=0
export PATH=~/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125/bin:$PATH
S=/mnt/ram/gt6_r8
export KBUILD_BUILD_USER=gt6 KBUILD_BUILD_HOST=build
export KBUILD_BUILD_TIMESTAMP="Thu Dec 24 00:00:00 UTC 2026"
for v in 8a 8b; do
	B=$S/build-r$v
	BQ=$S/build-r$v-qemu
	rm -rf "$BQ"
	cp -a "$B" "$BQ"
	cd "$S/wt$v"
	scripts/config --file "$BQ/.config" -e USB_DUMMY_HCD
	make O="$BQ" ARCH=arm64 LLVM=1 olddefconfig > /dev/null
	echo "=== r$v config diff (image kernel -> QEMU kernel)"
	diff "$B/.config" "$BQ/.config"
	make O="$BQ" ARCH=arm64 LLVM=1 -j48 Image > "$S/logs/build_qemu_r$v.log" 2>&1
	r=$?; [ $r = 0 ] || rc=1
	echo "r$v make Image (QEMU kernel) rc=$r"
	mkdir -p "$S/out_r${v}_qemu"
	cp "$BQ/arch/arm64/boot/Image" "$BQ/.config" "$S/out_r${v}_qemu/"
	sha256sum "$S/out_r${v}_qemu/Image" "$S/out_r${v}_qemu/.config"
	stat -c "%n %s" "$S/out_r${v}_qemu/Image"
	strings -a "$S/out_r${v}_qemu/Image" | grep -m1 "Linux version" || true
done
echo "m10 done rc=$rc"
exit $rc
