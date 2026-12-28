#!/bin/bash
# Round 6 (macpro) config checks before the build.
#   total:    round 5 (VM, clang 18) -> round 6 (macpro, clang r596125)
#   fragment: round 5 (VM) -> round 6 fragments built in the VM (clang 18): the MTD/MESON_SM effect
#   compiler: round 6 fragments, VM (clang 18) -> macpro (clang r596125): the toolchain effect
set -uo pipefail
S=/mnt/ram/gt6_r6
P=$S/linux-6.18/arch/arm64/configs
echo "=== fragment items against .config"
python3 -I "$S/frag_check.py" "$S/build-gt6min/.config" "$P/gt6_minimal.fragment" > "$S/frag_check_gt6min.tsv"
grep -v "	EQ$" "$S/frag_check_gt6min.tsv"
python3 -I "$S/frag_check.py" "$S/build-gt6net/.config" "$P/gt6_minimal.fragment" "$P/gt6_net_thermal.fragment" > "$S/frag_check_gt6net.tsv"
grep -v "	EQ$" "$S/frag_check_gt6net.tsv"
for t in gt6min gt6net; do
	new=$S/build-$t/.config
	python3 -I "$S/symdiff.py" "$S/r5_$t.config" "$new" > "$S/symdiff_total_$t.tsv"
	python3 -I "$S/symdiff.py" "$S/r5_$t.config" "$S/vm_r6_$t.config" > "$S/symdiff_fragment_$t.tsv"
	python3 -I "$S/symdiff.py" "$S/vm_r6_$t.config" "$new" > "$S/symdiff_compiler_$t.tsv"
	echo "=== $t: changed symbols: total $(wc -l < "$S/symdiff_total_$t.tsv"), fragment $(wc -l < "$S/symdiff_fragment_$t.tsv"), compiler $(wc -l < "$S/symdiff_compiler_$t.tsv")"
	echo "--- $t: compiler effect (VM clang 18 -> macpro clang r596125, same fragments)"
	cat "$S/symdiff_compiler_$t.tsv"
	echo "--- $t: total rows that are in neither the fragment list nor the compiler list"
	cut -f1 "$S/symdiff_fragment_$t.tsv" "$S/symdiff_compiler_$t.tsv" | sort -u > "$S/known_$t.txt"
	cut -f1 "$S/symdiff_total_$t.tsv" | sort -u | comm -23 - "$S/known_$t.txt"
	echo "--- $t: symbols that are y in round 5 and not y in round 6"
	awk -F'\t' '$2=="y" && $3!="y" {print $1}' "$S/symdiff_total_$t.tsv" | tr '\n' ' '
	echo
done
echo "=== items that the images need (round 5 VM value, round 6 macpro value)"
NEED="SCSI BLK_DEV_SD SCSI_UFSHCD SCSI_UFSHCD_PLATFORM SCSI_UFS_QCOM PHY_QCOM_QMP PHY_QCOM_QMP_UFS EFI_PARTITION PARTITION_ADVANCED EXT4_FS F2FS_FS BLK_DEV_INITRD RD_GZIP DEVTMPFS DEVTMPFS_MOUNT PSTORE PSTORE_RAM PSTORE_CONSOLE PSTORE_PMSG PSTORE_BLK MTD_PSTORE USB USB_GADGET USB_DWC3 USB_DWC3_GADGET USB_DWC3_QCOM USB_LIBCOMPOSITE USB_CONFIGFS USB_CONFIGFS_SERIAL USB_CONFIGFS_ACM USB_CONFIGFS_NCM USB_F_ACM USB_F_NCM USB_U_SERIAL PHY_QCOM_QUSB2 NETCONSOLE QCOM_TSENS ARM_QCOM_CPUFREQ_HW THERMAL_OF POWER_RESET_QCOM_PON REBOOT_MODE NVMEM NVMEM_QCOM_QFPROM NVMEM_QCOM_SEC_QFPROM NVMEM_SPMI_SDAM NVMEM_REBOOT_MODE NVMEM_RMEM QCOM_SCM QCOM_WDT SERIAL_QCOM_GENI SERIAL_QCOM_GENI_CONSOLE FB_SIMPLE FRAMEBUFFER_CONSOLE VT_CONSOLE PINCTRL_SM6125 SM_GCC_6125 QCOM_RPMPD QCOM_SMD_RPM REGULATOR_QCOM_SMD_RPM SPMI_MSM_PMIC_ARB RANDOMIZE_BASE RELOCATABLE DEVMEM DEVPORT MTD MESON_SM"
for t in gt6min gt6net; do
	echo "--- $t"
	for s in $NEED; do
		v=()
		for c in "$S/r5_$t.config" "$S/build-$t/.config"; do
			x=$(grep -E "^CONFIG_$s=" "$c" | cut -d= -f2-)
			[ -z "$x" ] && grep -qx "# CONFIG_$s is not set" "$c" && x=n
			v+=("${x:-absent}")
		done
		echo "$s	r5=${v[0]}	r6=${v[1]}	$([ "${v[0]}" = "${v[1]}" ] && echo SAME || echo CHANGED)"
	done
done
echo "m3 done"
