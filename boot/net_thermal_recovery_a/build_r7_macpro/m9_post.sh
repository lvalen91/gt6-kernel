#!/bin/bash
# Round 7 (macpro) checks after the build (as round 6 m5_post.sh), and the round 7 DTB items:
# __symbols__ (ABL route), interconnect providers and votes, GPU and Wi-Fi nodes, msm-id and
# board-id, the node lists against the round 6 DTB.
set -uo pipefail
export PATH=~/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125/bin:$PATH
S=/mnt/ram/gt6_r7
R6=/mnt/ram/gt6_r6/out_gt6net
DTC=$S/build-r7a/scripts/dtc/dtc
"$DTC" -I dtb -O dts -q "$R6/sm6125-aucar-gt6.dtb" > "$S/logs/dtb_r6.dts"
sha256sum "$R6/sm6125-aucar-gt6.dtb"
nodes() { # $1 dts: full node paths
	python3 -I -c '
import sys
path = []
for line in open(sys.argv[1], encoding="utf-8"):
    s = line.strip()
    if s.endswith("{"):
        name = s[:-1].strip()
        if ":" in name:
            name = name.split(":")[-1].strip()
        path.append(name)
        print("/".join(path).replace("//", "/") or "/")
    elif s.startswith("};"):
        path.pop()
' "$1"
}
nodes "$S/logs/dtb_r6.dts" | sort > "$S/logs/nodes_r6.txt"
for v in 7a 7b; do
	B=$S/build-r$v
	O=$S/out_r$v
	echo "=== r$v"
	"$DTC" -I dtb -O dts -q "$O/sm6125-aucar-gt6.dtb" > "$S/logs/dtb_r$v.dts"
	echo "--- DTB nodes (dtc -I dtb): fuse, OTP, NVMEM, reboot-mode, PCIe, MTD, Amlogic"
	grep -inE 'qfprom|efuse|ocotp|otp|sdam|nvmem|reboot-mode|pcie|jedec,spi-nor|cfi-flash|spi-nand|amlogic|meson|nand-controller|qpic' "$S/logs/dtb_r$v.dts"
	echo "grep rc=$?"
	echo "--- __symbols__ node and uart4 label (ABL route, F265 overlay target)"
	grep -c "__symbols__ {" "$S/logs/dtb_r$v.dts"
	grep -E "^\s+uart4 = " "$S/logs/dtb_r$v.dts"
	echo "--- root qcom,msm-id and qcom,board-id (round 6, r$v)"
	grep -m2 -E "^\s+qcom,(msm-id|board-id) = " "$S/logs/dtb_r6.dts"
	grep -m2 -E "^\s+qcom,(msm-id|board-id) = " "$S/logs/dtb_r$v.dts"
	echo "--- interconnect providers (#interconnect-cells) and votes (interconnects)"
	echo "#interconnect-cells: $(grep -c '#interconnect-cells' "$S/logs/dtb_r$v.dts"), interconnects: $(grep -cE '^\s+interconnects = ' "$S/logs/dtb_r$v.dts")"
	grep -B1 -A0 -E '^\s+interconnect-names = ' "$S/logs/dtb_r$v.dts"
	echo "--- GPU, gpucc, Wi-Fi nodes and their status"
	for n in "gpu@5900000" "clock-controller@5990000" "wifi@c800000" "iommu@59a0000"; do
		awk -v n="$n" '$0 ~ "[ \t]"n" \\{" {f=1; d=0} f {print; if ($0 ~ /\{/) d++; if ($0 ~ /\};/) {d--; if (d==0) exit}}' "$S/logs/dtb_r$v.dts" | grep -E "$n|compatible|status" | head -4
	done
	echo "--- node list: added and removed against round 6"
	nodes "$S/logs/dtb_r$v.dts" | sort > "$S/logs/nodes_r$v.txt"
	echo "added:"; comm -13 "$S/logs/nodes_r6.txt" "$S/logs/nodes_r$v.txt"
	echo "removed:"; comm -23 "$S/logs/nodes_r6.txt" "$S/logs/nodes_r$v.txt"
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
	echo "--- built objects of the round 7 drivers"
	for o in drivers/soc/qcom/qcom_pd_mapper.o drivers/interconnect/qcom/sm6125.o drivers/interconnect/qcom/icc-rpm.o \
		drivers/clk/qcom/gpucc-sm6125.o drivers/gpu/drm/msm/adreno/a6xx_gpu.o drivers/net/wireless/ath/ath10k/snoc.o; do
		if [ -f "$B/$o" ]; then echo "BUILT $o"; else echo "NOT-BUILT $o"; fi
	done
done
echo "--- DTB r7a -> r7b: dtc listing diff"
diff "$S/logs/dtb_r7a.dts" "$S/logs/dtb_r7b.dts"
echo "diff rc=$?"
echo "m9 done"
