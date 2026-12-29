#!/bin/bash
# Round 8 (macpro) config checks before the build:
#   frag_check: each fragment item against the final .config (later fragments override)
#   absent: the symbols that rows T2, T6, T7, T16, T19, T20 and T21 of removal_list.tsv name
#   symdiff: 7a -> 8a, 7b -> 8b, 8a -> 8b
#   needed items: 7a, 7b, 8a, 8b; each CHANGED needed item is a STOP
#   not decided items (S9, S10 side): the final values for the report
set -uo pipefail
S=/mnt/ram/gt6_r8
P=$S/linux-6.18/arch/arm64/configs
R7=/mnt/ram/gt6_r7
rc=0
val() { # $1 symbol, $2 .config
	local x
	x=$(grep -E "^CONFIG_$1=" "$2" | cut -d= -f2-)
	[ -z "$x" ] && grep -qx "# CONFIG_$1 is not set" "$2" && x=n
	echo "${x:-absent}"
}
for v in 8a 8b; do
	F="$P/gt6_minimal.fragment $P/gt6_net_thermal.fragment $P/gt6_gpu_wlan.fragment"
	[ "$v" = 8b ] && F="$F $P/gt6_icc.fragment"
	F="$F $P/gt6_d74_removals.fragment"
	echo "=== r$v: fragment items against .config"
	python3 -I "$S/frag_check.py" "$S/build-r$v/.config" $F > "$S/logs/frag_check_r$v.tsv" || rc=1
	grep -v "	EQ$" "$S/logs/frag_check_r$v.tsv" && rc=1
	echo "=== r$v: symbols that must be off or absent"
	for s in ZYNQMP_FIRMWARE INTEL_STRATIX10_SERVICE RASPBERRYPI_FIRMWARE ARCH_BCM2835 ARCH_MXC ARCH_LAYERSCAPE \
		SND_SOC_WCD938X SND_SOC_WCD939X SND_SOC_WCD9335 SND_SOC_WCD934X SND_SOC_RT1011 SND_SOC_NAU8825 \
		SCSI_SAS_ATTRS SCSI_FC_ATTRS SCSI_ISCSI_ATTRS SCSI_SAS_LIBSAS BLK_DEV_BSGLIB BLK_DEV_BSG_COMMON \
		NVME_CORE NVME_TARGET TARGET_CORE KEXEC_CORE CRASH_DUMP OPTEE QCOMTEE ARM_TSTEE QCOM_QSEECOM; do
		x=$(val $s "$S/build-r$v/.config")
		if [ "$x" = n ] || [ "$x" = absent ]; then r=OK; else r=STILL-ON; rc=1; fi
		echo "$s	$x	$r"
	done
	echo "ARCH_ platform symbols of Kconfig.platforms that are y in r$v:"
	for s in $(awk '/^(menu)?config /{print $2}' "$S/wt$v/arch/arm64/Kconfig.platforms"); do
		[ "$(val "$s" "$S/build-r$v/.config")" = y ] && echo "$s"
	done
done
python3 -I "$S/symdiff.py" "$R7/build-r7a/.config" "$S/build-r8a/.config" > "$S/logs/symdiff_r7a_r8a.tsv"
python3 -I "$S/symdiff.py" "$R7/build-r7b/.config" "$S/build-r8b/.config" > "$S/logs/symdiff_r7b_r8b.tsv"
python3 -I "$S/symdiff.py" "$S/build-r8a/.config" "$S/build-r8b/.config" > "$S/logs/symdiff_r8a_r8b.tsv"
for d in r7a_r8a r7b_r8b r8a_r8b; do
	echo "=== symdiff $d: $(wc -l < "$S/logs/symdiff_$d.tsv") changed symbols"
	cut -f2,3 "$S/logs/symdiff_$d.tsv" | sort | uniq -c | sort -rn | head -12
done
echo "=== symbols that are new or changed to y, m or a value (7a -> 8a)"
awk -F'\t' '$3 != "n" && $3 != "absent"' "$S/logs/symdiff_r7a_r8a.tsv"
echo "=== items that the images need (7a, 7b, 8a, 8b)"
NEED="SCSI BLK_DEV_SD SCSI_UFSHCD SCSI_UFSHCD_PLATFORM SCSI_UFS_QCOM PHY_QCOM_QMP PHY_QCOM_QMP_UFS EFI_PARTITION PARTITION_ADVANCED EXT4_FS F2FS_FS BLK_DEV_INITRD RD_GZIP DEVTMPFS DEVTMPFS_MOUNT PSTORE PSTORE_RAM PSTORE_CONSOLE PSTORE_PMSG USB USB_GADGET USB_DWC3 USB_DWC3_GADGET USB_DWC3_QCOM USB_LIBCOMPOSITE USB_CONFIGFS USB_CONFIGFS_SERIAL USB_CONFIGFS_ACM USB_CONFIGFS_NCM USB_F_ACM USB_F_NCM USB_U_SERIAL PHY_QCOM_QUSB2 NETCONSOLE NETCONSOLE_DYNAMIC THERMAL THERMAL_OF THERMAL_GOV_STEP_WISE QCOM_TSENS CPU_FREQ CPU_FREQ_THERMAL ARM_QCOM_CPUFREQ_HW POWER_RESET POWER_RESET_QCOM_PON REBOOT_MODE THERMAL_EMERGENCY_POWEROFF_DELAY_MS NVMEM NVMEM_QCOM_QFPROM NVMEM_QCOM_SEC_QFPROM NVMEM_SPMI_SDAM NVMEM_REBOOT_MODE NVMEM_RMEM QCOM_SCM QCOM_TZMEM QCOM_WDT QCOM_GENI_SE SERIAL_QCOM_GENI SERIAL_QCOM_GENI_CONSOLE SERIAL_EARLYCON FB FB_SIMPLE FRAMEBUFFER_CONSOLE VT VT_CONSOLE PINCTRL_SM6125 SM_GCC_6125 QCOM_RPMPD QCOM_SMD_RPM QCOM_CLK_SMD_RPM REGULATOR_QCOM_SMD_RPM SPMI_MSM_PMIC_ARB ARM_SMMU ARM_SMMU_QCOM RANDOMIZE_BASE RELOCATABLE MODULES WERROR LOCALVERSION CMDLINE DEVMEM MTD MESON_SM INTERCONNECT INTERCONNECT_QCOM INTERCONNECT_QCOM_SMD_RPM INTERCONNECT_QCOM_SM6125 DRM DRM_MSM SM_GPUCC_6125 REMOTEPROC QCOM_Q6V5_PAS QCOM_PD_MAPPER QCOM_RMTFS_MEM QCOM_SYSMON QRTR QRTR_SMD CFG80211 MAC80211 ATH10K ATH10K_SNOC DEBUG_FS CONFIGFS_FS AUXILIARY_BUS I2C_QCOM_GENI GPIOLIB MFD_SPMI_PMIC REGMAP_SPMI QCOM_FASTRPC SWIOTLB MMC MMC_SDHCI_MSM"
nchg=0
for s in $NEED; do
	v=()
	for c in "$R7/build-r7a/.config" "$R7/build-r7b/.config" "$S/build-r8a/.config" "$S/build-r8b/.config"; do v+=("$(val "$s" "$c")"); done
	if [ "${v[0]}" = "${v[2]}" ] && [ "${v[1]}" = "${v[3]}" ]; then r=SAME; elif [ "$s" = MESON_SM ] && [ "${v[2]}${v[3]}" = absentabsent ]; then r="OFF (absent: ARCH_MESON is off)"; else r=CHANGED; nchg=$((nchg + 1)); rc=1; fi
	echo "$s	r7a=${v[0]}	r7b=${v[1]}	r8a=${v[2]}	r8b=${v[3]}	$r"
done
echo "# $(echo $NEED | wc -w) items, $nchg CHANGED"
echo "=== items that are not decided (no change in this round)"
for s in I2C_CHARDEV SPI_SPIDEV UIO VFIO DEVPORT KPROBES BPF_SYSCALL BPF_EVENTS FTRACE TRACING RPMSG_CHAR RPMSG_CTRL DEBUG_FS DEBUG_FS_ALLOW_ALL SECURITY_LOCKDOWN_LSM PROC_KCORE KGDB MAGIC_SYSRQ HIBERNATION MMC MMC_BLOCK CXL_BUS USB_STORAGE USB_UAS VIRTIO_BLK SCSI_VIRTIO MEGARAID_SAS ATA QCOM_FASTRPC QCOM_SCM IIO SPI_AMD; do
	echo "$s	r7a=$(val $s "$R7/build-r7a/.config")	r8a=$(val $s "$S/build-r8a/.config")	r8b=$(val $s "$S/build-r8b/.config")"
done
echo "m6 done rc=$rc"
exit $rc
