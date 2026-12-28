#!/bin/bash
# Round 6 (macpro) build of image A and image 2: Image, Image.gz and the W=1 DTB (D44 build values,
# the same KBUILD_BUILD_* values as round 5), with the Android clang r596125.
# dt-validate is not installed on macpro, thus the DTB build has W=1 but no CHECK_DTBS.
set -uo pipefail
C=~/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125
export PATH=$C/bin:$PATH
S=/mnt/ram/gt6_r6
W=/mnt/ram/gt6_r6_wt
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
cd "$W"
for t in gt6min gt6net; do
	B=$S/build-$t
	date -u +"$t build start %FT%TZ"
	make O="$B" ARCH=arm64 LLVM=1 -j48 Image Image.gz > "$S/build_$t.log" 2>&1
	echo "$t make Image Image.gz rc=$?"
	date -u +"$t build end %FT%TZ"
	make O="$B" ARCH=arm64 LLVM=1 W=1 qcom/sm6125-aucar-gt6.dtb > "$S/dtb_w1_$t.log" 2>&1
	echo "$t make W=1 dtb rc=$?"
	echo "$t warning: lines $(grep -c 'warning:' "$S/build_$t.log"), error: lines $(grep -c 'error:' "$S/build_$t.log")"
	mkdir -p "$S/out_$t"
	cp "$B/arch/arm64/boot/Image" "$B/arch/arm64/boot/Image.gz" "$B/vmlinux" "$B/System.map" "$S/out_$t/"
	cp "$B/arch/arm64/boot/dts/qcom/sm6125-aucar-gt6.dtb" "$S/out_$t/"
	cp "$B/.config" "$S/out_$t/kernel.config"
	llvm-objcopy --strip-debug "$S/out_$t/vmlinux" "$S/out_$t/vmlinux.nodebug"
	echo "$t llvm-objcopy --strip-debug rc=$?"
	(cd "$S/out_$t" && sha256sum Image Image.gz vmlinux vmlinux.nodebug sm6125-aucar-gt6.dtb kernel.config && stat -c "%n %s" Image Image.gz vmlinux vmlinux.nodebug sm6125-aucar-gt6.dtb kernel.config)
	strings -a "$S/out_$t/Image" | grep -m1 "Linux version"
	if gzip -dc "$S/out_$t/Image.gz" | cmp -s - "$S/out_$t/Image"; then echo "$t gzip -dc Image.gz = Image"; else echo "$t gzip -dc Image.gz DIFFERS"; fi
done
echo "m4 done"
