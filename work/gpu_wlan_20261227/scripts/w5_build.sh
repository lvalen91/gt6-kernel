#!/bin/bash
# R03 round 7 (macpro): image 2 test kernels with 0016-0018 (bA: on 0001-0013,
# bB: on 0001-0015). CONFIG_WERROR=y is in the configuration (round 6 has it too).
# Build values as round 6 m4_build.sh (D44), Android clang r596125 (D70).
set -uo pipefail
C=$HOME/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125
export PATH=$C/bin:$PATH
R=/mnt/ram/gt6_r7_gw
export KBUILD_BUILD_USER=gt6 KBUILD_BUILD_HOST=build
export KBUILD_BUILD_TIMESTAMP="Thu Dec 24 00:00:00 UTC 2026"
echo "=== toolchain"
clang --version | head -1
ld.lld --version
grep -E '^CONFIG_WERROR=' "$R/bA/.config" "$R/bB/.config"
for t in A B; do
	B=$R/b$t
	W=$R/wt$t
	O=$R/out_$t
	cd "$W" || exit 1
	date -u +"$t build start %FT%TZ"
	make O="$B" ARCH=arm64 LLVM=1 -j48 Image Image.gz > "$R/logs/w5_build_$t.log" 2>&1
	echo "$t make Image Image.gz rc=$?"
	date -u +"$t build end %FT%TZ"
	echo "$t warning: lines $(grep -c 'warning:' "$R/logs/w5_build_$t.log"), error: lines $(grep -c 'error:' "$R/logs/w5_build_$t.log")"
	rm -f "$B/drivers/soc/qcom/qcom_pd_mapper.o"
	make O="$B" ARCH=arm64 LLVM=1 W=1 drivers/soc/qcom/qcom_pd_mapper.o > "$R/logs/w5_w1_pd_mapper_$t.log" 2>&1
	echo "$t make W=1 drivers/soc/qcom/qcom_pd_mapper.o rc=$? warning: lines $(grep -c 'warning:' "$R/logs/w5_w1_pd_mapper_$t.log")"
	make O="$B" ARCH=arm64 LLVM=1 -j48 Image Image.gz > "$R/logs/w5_relink_$t.log" 2>&1
	echo "$t relink after the W=1 object rc=$?"
	make O="$B" ARCH=arm64 LLVM=1 W=1 qcom/sm6125-aucar-gt6.dtb > "$R/logs/w5_dtb_w1_$t.log" 2>&1
	echo "$t make W=1 dtb rc=$? warning: lines $(grep -c -i 'warning' "$R/logs/w5_dtb_w1_$t.log")"
	mkdir -p "$O"
	cp "$B/arch/arm64/boot/Image" "$B/arch/arm64/boot/Image.gz" "$B/vmlinux" "$B/System.map" "$B/arch/arm64/boot/dts/qcom/sm6125-aucar-gt6.dtb" "$O/"
	cp "$B/.config" "$O/kernel.config"
	llvm-objcopy --strip-debug "$O/vmlinux" "$O/vmlinux.nodebug"
	echo "$t llvm-objcopy --strip-debug rc=$?"
	(cd "$O" && sha256sum Image Image.gz vmlinux vmlinux.nodebug sm6125-aucar-gt6.dtb kernel.config && stat -c "%n %s" Image Image.gz vmlinux vmlinux.nodebug sm6125-aucar-gt6.dtb)
	strings -a "$O/Image" | grep -m1 "Linux version"
	if gzip -dc "$O/Image.gz" | cmp -s - "$O/Image"; then echo "$t gzip -dc Image.gz = Image"; else echo "$t gzip -dc Image.gz DIFFERS"; fi
	echo "$t built objects: $(for o in drivers/soc/qcom/qcom_pd_mapper.o drivers/gpu/drm/msm/adreno/a6xx_gpu.o drivers/clk/qcom/gpucc-sm6125.o drivers/net/wireless/ath/ath10k/snoc.o drivers/interconnect/qcom/sm6125.o drivers/gpu/drm/msm/disp/dpu1/dpu_kms.o; do [ -e "$B/$o" ] && printf '%s=yes ' "$o" || printf '%s=no ' "$o"; done)"
done
echo "w5 done"
