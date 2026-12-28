#!/bin/bash
# Round 7 (macpro) config checks before the build:
#   frag_check: each fragment item against the final .config (later fragments override)
#   symdiff: round 6 image 2 (.config 42beb393...) -> 7a, round 6 -> 7b, 7a -> 7b
#   needed items: round 6, 7a and 7b values; any CHANGED needed item is a STOP
set -uo pipefail
S=/mnt/ram/gt6_r7
P=$S/linux-6.18/arch/arm64/configs
R6=/mnt/ram/gt6_r6/build-gt6net/.config
sha256sum "$R6"
for v in 7a 7b; do
	F="$P/gt6_minimal.fragment $P/gt6_net_thermal.fragment $P/gt6_gpu_wlan.fragment"
	[ "$v" = 7b ] && F="$F $P/gt6_icc.fragment"
	echo "=== r$v: fragment items against .config"
	python3 -I "$S/frag_check.py" "$S/build-r$v/.config" $F > "$S/logs/frag_check_r$v.tsv"
	grep -v "	EQ$" "$S/logs/frag_check_r$v.tsv"
done
python3 -I "$S/symdiff.py" "$R6" "$S/build-r7a/.config" > "$S/logs/symdiff_r6_r7a.tsv"
python3 -I "$S/symdiff.py" "$R6" "$S/build-r7b/.config" > "$S/logs/symdiff_r6_r7b.tsv"
python3 -I "$S/symdiff.py" "$S/build-r7a/.config" "$S/build-r7b/.config" > "$S/logs/symdiff_r7a_r7b.tsv"
for d in r6_r7a r6_r7b r7a_r7b; do
	echo "=== symdiff $d: $(wc -l < "$S/logs/symdiff_$d.tsv") changed symbols"
	cat "$S/logs/symdiff_$d.tsv"
done
echo "=== items that the images need (round 6, 7a, 7b)"
NEED="SCSI BLK_DEV_SD SCSI_UFSHCD SCSI_UFSHCD_PLATFORM SCSI_UFS_QCOM PHY_QCOM_QMP PHY_QCOM_QMP_UFS EFI_PARTITION PARTITION_ADVANCED EXT4_FS F2FS_FS BLK_DEV_INITRD RD_GZIP DEVTMPFS DEVTMPFS_MOUNT PSTORE PSTORE_RAM PSTORE_CONSOLE PSTORE_PMSG PSTORE_BLK USB USB_GADGET USB_DWC3 USB_DWC3_GADGET USB_DWC3_QCOM USB_LIBCOMPOSITE USB_CONFIGFS USB_CONFIGFS_SERIAL USB_CONFIGFS_ACM USB_CONFIGFS_NCM USB_F_ACM USB_F_NCM USB_U_SERIAL PHY_QCOM_QUSB2 NETCONSOLE NETCONSOLE_DYNAMIC THERMAL THERMAL_OF THERMAL_GOV_STEP_WISE QCOM_TSENS CPU_FREQ CPU_FREQ_THERMAL ARM_QCOM_CPUFREQ_HW POWER_RESET POWER_RESET_QCOM_PON REBOOT_MODE THERMAL_EMERGENCY_POWEROFF_DELAY_MS NVMEM NVMEM_QCOM_QFPROM NVMEM_QCOM_SEC_QFPROM NVMEM_SPMI_SDAM NVMEM_REBOOT_MODE NVMEM_RMEM QCOM_SCM QCOM_WDT QCOM_GENI_SE SERIAL_QCOM_GENI SERIAL_QCOM_GENI_CONSOLE SERIAL_EARLYCON FB FB_SIMPLE FRAMEBUFFER_CONSOLE VT VT_CONSOLE PINCTRL_SM6125 SM_GCC_6125 QCOM_RPMPD QCOM_SMD_RPM REGULATOR_QCOM_SMD_RPM SPMI_MSM_PMIC_ARB RANDOMIZE_BASE RELOCATABLE MODULES WERROR LOCALVERSION CMDLINE DEVMEM DEVPORT MTD MESON_SM NVMEM_BCM_OCOTP NVMEM_IMX_OCOTP NVMEM_IMX_OCOTP_ELE NVMEM_IMX_OCOTP_SCU NVMEM_LAYERSCAPE_SFP NVMEM_MAX77759 NVMEM_MESON_EFUSE NVMEM_MTK_EFUSE NVMEM_ROCKCHIP_EFUSE NVMEM_ROCKCHIP_OTP NVMEM_SNVS_LPGPR NVMEM_SUNXI_SID NVMEM_UNIPHIER_EFUSE NVMEM_LAYOUT_SL28_VPD INTERCONNECT INTERCONNECT_QCOM INTERCONNECT_QCOM_SMD_RPM INTERCONNECT_QCOM_SM6125 DRM_SIMPLEDRM SM_DISPCC_6125"
nchg=0
for s in $NEED; do
	v=()
	for c in "$R6" "$S/build-r7a/.config" "$S/build-r7b/.config"; do
		x=$(grep -E "^CONFIG_$s=" "$c" | cut -d= -f2-)
		[ -z "$x" ] && grep -qx "# CONFIG_$s is not set" "$c" && x=n
		v+=("${x:-absent}")
	done
	if [ "${v[0]}" = "${v[1]}" ] && [ "${v[0]}" = "${v[2]}" ]; then r=SAME; else r=CHANGED; nchg=$((nchg + 1)); fi
	echo "$s	r6=${v[0]}	r7a=${v[1]}	r7b=${v[2]}	$r"
done
echo "# $(echo $NEED | wc -w) items, $nchg CHANGED"
echo "m6 done"
