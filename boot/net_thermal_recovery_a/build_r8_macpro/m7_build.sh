#!/bin/bash
# Round 8 (macpro) build of variants 8a and 8b: Image and Image.gz (D44 build values,
# the round 6 KBUILD_BUILD_* values, CONFIG_WERROR=y from the .config), the W=1 DTB
# (as round 7), then the DTB again with W=1 CHECK_DTBS=y (dt-validate of the venv).
set -uo pipefail
rc=0
C=~/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125
export PATH=$C/bin:$PATH
S=/mnt/ram/gt6_r8
L=$S/logs
export KBUILD_BUILD_USER=gt6 KBUILD_BUILD_HOST=build
export KBUILD_BUILD_TIMESTAMP="Thu Dec 24 00:00:00 UTC 2026"
echo "=== toolchain"
clang --version | head -1
ld.lld --version
llvm-objcopy --version | head -2
make --version | head -1
head -2 /etc/os-release
uname -srm
echo "nproc $(nproc)"
for v in 8a 8b; do
	B=$S/build-r$v
	W=$S/wt$v
	O=$S/out_r$v
	cd "$W"
	grep -x "CONFIG_WERROR=y" "$B/.config"
	date -u +"r$v build start %FT%TZ"
	make O="$B" ARCH=arm64 LLVM=1 -j48 Image Image.gz > "$L/build_r$v.log" 2>&1
	r=$?; [ $r = 0 ] || rc=1; echo "r$v make Image Image.gz rc=$r"
	date -u +"r$v build end %FT%TZ"
	echo "r$v warning: lines $(grep -c 'warning:' "$L/build_r$v.log"), error: lines $(grep -c 'error:' "$L/build_r$v.log")"
	make O="$B" ARCH=arm64 LLVM=1 W=1 qcom/sm6125-aucar-gt6.dtb > "$L/dtb_w1_r$v.log" 2>&1
	r=$?; [ $r = 0 ] || rc=1; echo "r$v make W=1 dtb rc=$r"
	mkdir -p "$O"
	cp "$B/arch/arm64/boot/dts/qcom/sm6125-aucar-gt6.dtb" "$O/sm6125-aucar-gt6.dtb.w1"
	PATH=$S/venv/bin:$PATH make O="$B" ARCH=arm64 LLVM=1 W=1 CHECK_DTBS=y qcom/sm6125-aucar-gt6.dtb > "$L/dtbs_check_r$v.log" 2>&1
	r=$?; [ $r = 0 ] || rc=1; echo "r$v make W=1 CHECK_DTBS=y dtb rc=$r"
	if cmp -s "$B/arch/arm64/boot/dts/qcom/sm6125-aucar-gt6.dtb" "$O/sm6125-aucar-gt6.dtb.w1"; then
		echo "r$v DTB after CHECK_DTBS = W=1 DTB"
	else
		echo "r$v DTB after CHECK_DTBS DIFFERS"
	fi
	echo "r$v dtbs_check lines: $(wc -l < "$L/dtbs_check_r$v.log"); dtc warning: lines $(grep -c 'Warning' "$L/dtb_w1_r$v.log")"
	cp "$B/arch/arm64/boot/Image" "$B/arch/arm64/boot/Image.gz" "$B/vmlinux" "$B/System.map" "$O/"
	cp "$B/arch/arm64/boot/dts/qcom/sm6125-aucar-gt6.dtb" "$O/"
	cp "$B/.config" "$O/kernel.config"
	llvm-objcopy --strip-debug "$O/vmlinux" "$O/vmlinux.nodebug"
	r=$?; [ $r = 0 ] || rc=1; echo "r$v llvm-objcopy --strip-debug rc=$r"
	(cd "$O" && sha256sum Image Image.gz vmlinux vmlinux.nodebug sm6125-aucar-gt6.dtb kernel.config && stat -c "%n %s" Image Image.gz vmlinux vmlinux.nodebug sm6125-aucar-gt6.dtb kernel.config)
	strings -a "$O/Image" | grep -m1 "Linux version" || true
	if gzip -dc "$O/Image.gz" | cmp -s - "$O/Image"; then echo "r$v gzip -dc Image.gz = Image"; else echo "r$v gzip -dc Image.gz DIFFERS"; fi
done
echo "m7 done rc=$rc"
exit $rc
