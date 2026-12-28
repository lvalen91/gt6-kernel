#!/bin/bash
# Round 6 (macpro) checks after the build (as round 5 s7_post.sh): DTB nodes, llvm-nm listings,
# the built NVMEM objects, mem.o, and the MTD and Amlogic secure-monitor objects.
set -uo pipefail
export PATH=~/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125/bin:$PATH
S=/mnt/ram/gt6_r6
for t in gt6min gt6net; do
	B=$S/build-$t
	O=$S/out_$t
	echo "=== $t"
	echo "--- dtb_w1_$t.log"
	cat "$S/dtb_w1_$t.log"
	echo "--- DTB nodes (dtc -I dtb): fuse, OTP, NVMEM, reboot-mode, PCIe, MTD, Amlogic"
	"$B/scripts/dtc/dtc" -I dtb -O dts -q "$O/sm6125-aucar-gt6.dtb" > "$O/dtb.dts"
	grep -inE 'qfprom|efuse|ocotp|otp|sdam|nvmem|reboot-mode|pcie|jedec,spi-nor|cfi-flash|spi-nand|amlogic|meson|nand-controller|qpic' "$O/dtb.dts"
	echo "grep rc=$?"
	echo "--- llvm-nm"
	llvm-nm "$O/vmlinux" > "$O/nm_vmlinux.txt"
	echo "llvm-nm rc=$? lines $(wc -l < "$O/nm_vmlinux.txt")"
	echo "--- built objects in drivers/nvmem and drivers/power/reset (nvmem)"
	find "$B/drivers/nvmem" -name '*.o' | sed "s#^$B/##" | sort
	find "$B/drivers/power/reset" -name 'nvmem*.o' | sed "s#^$B/##" | sort
	echo "--- defined text symbols of qfprom.o and sec-qfprom.o"
	for o in "$B/drivers/nvmem/qfprom.o" "$B/drivers/nvmem/sec-qfprom.o"; do
		llvm-nm --defined-only "$o" | awk -v f="${o#"$B"/}" '$2 ~ /^[Tt]$/ {print f "\t" $2 "\t" $3}'
	done
	echo "--- drivers/char/mem.o: /dev/mem and /dev/port functions"
	llvm-nm --defined-only "$B/drivers/char/mem.o" | awk '{print $3}' | grep -E '^(read_mem|write_mem|mmap_mem|read_port|write_port)$'
	echo "--- MTD and Amlogic secure-monitor objects in the build dir (expected: 0)"
	find "$B/drivers/mtd" "$B/drivers/firmware/meson" -name '*.o' 2> /dev/null | wc -l
done
echo "m5 done"
