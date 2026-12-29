#!/bin/bash
# Round 8 (macpro) checks after the build: the DTB items of build_r7_macpro/m9_post.sh, against the
# round 7 DTBs, the symbol lists, and the nvmem, mem.c and radio driver objects.
set -uo pipefail
export PATH=~/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125/bin:$PATH
S=/mnt/ram/gt6_r8
R7=/mnt/ram/gt6_r7
DTC=$S/build-r8a/scripts/dtc/dtc
rc=0
for p in "8a 7a" "8b 7b"; do
	set -- $p
	v=$1
	B=$S/build-r$v
	O=$S/out_r$v
	echo "=== r$v"
	if cmp "$O/sm6125-aucar-gt6.dtb" "$R7/out_r$2/sm6125-aucar-gt6.dtb"; then echo "DTB r$v = DTB r$2"; else echo "DTB r$v DIFFERS from r$2"; rc=1; fi
	"$DTC" -I dtb -O dts -q "$O/sm6125-aucar-gt6.dtb" > "$S/logs/dtb_r$v.dts" || rc=1
	echo "--- DTB nodes (dtc -I dtb): fuse, OTP, NVMEM, reboot-mode, PCIe, MTD, Amlogic"
	grep -inE 'qfprom|efuse|ocotp|otp|sdam|nvmem|reboot-mode|pcie|jedec,spi-nor|cfi-flash|spi-nand|amlogic|meson|nand-controller|qpic' "$S/logs/dtb_r$v.dts"
	echo "grep rc=$?"
	echo "__symbols__ nodes: $(grep -c "__symbols__ {" "$S/logs/dtb_r$v.dts")"
	grep -E "^\s+uart4 = " "$S/logs/dtb_r$v.dts"
	echo "--- llvm-nm"
	llvm-nm "$O/vmlinux" > "$O/nm_vmlinux.txt"
	r=$?; [ $r = 0 ] || rc=1
	echo "llvm-nm rc=$r lines $(wc -l < "$O/nm_vmlinux.txt") (r$2: $(wc -l < "$R7/out_r$2/nm_vmlinux.txt"))"
	find "$B" -name '*.o' ! -name '.*' | sed "s#^$B/##" | sort > "$S/logs/objects_r$v.lst"
	find "$R7/build-r$2" -name '*.o' ! -name '.*' | sed "s#^$R7/build-r$2/##" | sort > "$S/logs/objects_r$2.lst"
	echo "objects: r$2 $(wc -l < "$S/logs/objects_r$2.lst"), r$v $(wc -l < "$S/logs/objects_r$v.lst"), only r$2 $(comm -23 "$S/logs/objects_r$2.lst" "$S/logs/objects_r$v.lst" | wc -l), only r$v $(comm -13 "$S/logs/objects_r$2.lst" "$S/logs/objects_r$v.lst" | wc -l)"
	comm -13 "$S/logs/objects_r$2.lst" "$S/logs/objects_r$v.lst"
	echo "--- built objects in drivers/nvmem and drivers/power/reset (nvmem)"
	grep -E '^drivers/nvmem/|^drivers/power/reset/nvmem' "$S/logs/objects_r$v.lst"
	echo "--- defined text symbols of qfprom.o and sec-qfprom.o"
	for o in drivers/nvmem/qfprom.o drivers/nvmem/sec-qfprom.o; do
		llvm-nm --defined-only "$B/$o" | awk -v f="$o" '$2 ~ /^[Tt]$/ {print f "\t" $2 "\t" $3}'
	done
	echo "--- objects of the functions that the radio needs"
	for o in drivers/ufs/host/ufs-qcom.o drivers/scsi/sd.o drivers/usb/dwc3/gadget.o drivers/usb/gadget/function/f_acm.o \
		drivers/usb/gadget/function/f_ncm.o drivers/tty/serial/qcom_geni_serial.o fs/pstore/ram.o \
		drivers/thermal/qcom/tsens.o drivers/cpufreq/qcom-cpufreq-hw.o drivers/watchdog/qcom-wdt.o \
		drivers/power/reset/qcom-pon.o drivers/video/fbdev/simplefb.o drivers/soc/qcom/qcom_pd_mapper.o \
		drivers/interconnect/qcom/icc-rpm.o drivers/interconnect/qcom/sm6125.o drivers/clk/qcom/gpucc-sm6125.o \
		drivers/gpu/drm/msm/adreno/a6xx_gpu.o drivers/net/wireless/ath/ath10k/snoc.o drivers/remoteproc/qcom_q6v5_pas.o \
		drivers/firmware/qcom/qcom_scm.o drivers/firmware/qcom/qcom_tzmem.o; do
		if [ -f "$B/$o" ]; then echo "BUILT $o"; else echo "NOT-BUILT $o"; fi
	done
done
echo "m9 done rc=$rc"
exit $rc
