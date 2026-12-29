#!/bin/bash
# Round 8 (macpro): proof that the code of each removal row is gone from the vmlinux files.
# For each row: the number of objects (path pattern) and of llvm-nm symbols (name pattern) in the
# round 7 build (control) and in the round 8 build. GONE = control > 0 and round 8 = 0.
# KEPT-OFF = 0 in both. LEFT = round 8 > 0: the script prints the names and gives exit 1.
# The patterns are extended regular expressions; the name pattern must match the full name.
set -uo pipefail
export PATH=~/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125/bin:$PATH
S=/mnt/ram/gt6_r8
R7=/mnt/ram/gt6_r7
rc=0
# Exact names that the wide patterns also match and that are not code of the row. Source read
# on 2026-12-28 (left.log): no fuse, OTP or lock write in these files.
#   pcie-tegra194-acpi.o  ACPI PCI quirk, built for CONFIG_ARM64 (dwc/Makefile:54)
#   clk-vexpress-osc.o, phy-samsung-usb2.o  drivers with their own Kconfig symbol
#   wcd939x_usbss_*       USB-C audio switch (drivers/usb/typec/mux/wcd939x-usbss.c), not the codec
#   wcd934x_* (14 names)  MFD core (drivers/mfd/wcd934x.c), not the codec
#   rpmb_rw_size_show     read of a UFS descriptor field (drivers/ufs/core/ufs-sysfs.c:1246)
#   nvme_disable_and_flr  PCI reset quirk (drivers/pci/quirks.c:4076)
#   kimage_limit, kimage_vaddr, kimage_voffset  addresses of the running kernel
#   machine_kexec_mask_interrupts  no caller without KEXEC_CORE (kernel/irq/kexec.c:10)
#   elfcore.o             core dump of a process (CONFIG_ELF_CORE)
KNOWN='drivers/pci/controller/dwc/pcie-tegra194-acpi\.o|drivers/clk/versatile/clk-vexpress-osc\.o|drivers/phy/samsung/phy-samsung-usb2\.o|arch/arm64/kernel/elfcore\.o|wcd939x_usbss_(driver|driver_exit|driver_init|mux_set|probe|probe\.__key|ranges|regmap_config|remove|set|switch_set)|wcd934x_(config_regs|devices|irqs|is_volatile_register|ranges|regmap_config|regmap_irq_chip|slim_driver|slim_driver_exit|slim_driver_init|slim_probe|slim_remove|slim_status|slim_status_up)|rpmb_rw_size_show|nvme_disable_and_flr|kimage_(limit|vaddr|voffset)|machine_kexec_mask_interrupts'
names() { awk '{print $NF}' "$1"; }
row() { # $1 row, $2 object pattern or -, $3 symbol pattern or -
	local n=() x v
	for v in 7a 8a 7b 8b; do
		if [ "$2" = - ]; then x=-; else x=$(grep -E "^($2)\$" "$S/logs/objects_r$v.lst" | grep -vcE "^($KNOWN)\$"); fi
		n+=("$x")
		if [ "$3" = - ]; then x=-; else x=$(grep -E "^($3)\$" "$S/logs/names_r$v.lst" | grep -vcE "^($KNOWN)\$"); fi
		n+=("$x")
	done
	local st=KEPT-OFF
	[ "${n[0]}" != 0 ] && [ "${n[0]}" != - ] && st=GONE
	[ "${n[1]}" != 0 ] && [ "${n[1]}" != - ] && st=GONE
	for x in "${n[2]}" "${n[3]}" "${n[6]}" "${n[7]}"; do
		[ "$x" != 0 ] && [ "$x" != - ] && st=LEFT
	done
	[ $st = LEFT ] && rc=1
	echo "$1	objects 7a=${n[0]} 8a=${n[2]} 7b=${n[4]} 8b=${n[6]}	symbols 7a=${n[1]} 8a=${n[3]} 7b=${n[5]} 8b=${n[7]}	$st	$2	$3"
	if [ $st = LEFT ]; then
		grep -E "^($2)\$" "$S/logs/objects_r8b.lst" | sed 's/^/	LEFT object /'
		grep -E "^($3)\$" "$S/logs/names_r8b.lst" | sort -u | head -40 | sed 's/^/	LEFT symbol /'
	fi
}
for v in 7a 7b; do names "$R7/out_r$v/nm_vmlinux.txt" > "$S/logs/names_r$v.lst"; done
for v in 8a 8b; do names "$S/out_r$v/nm_vmlinux.txt" > "$S/logs/names_r$v.lst"; done
wc -l "$S"/logs/names_r??.lst
echo "row	objects	symbols	state	object pattern	symbol pattern"
row T1 'drivers/net/usb/lan78xx\.o' 'lan78xx_.*'
row "T2 zynqmp" 'drivers/firmware/xilinx/.*\.o' '(__)?zynqmp_pm_.*|zynqmp_firmware_.*'
row "T2 stratix10" 'drivers/firmware/stratix10-.*\.o' 'stratix10_svc_.*|svc_.*smc.*'
row "T2 raspberrypi" 'drivers/firmware/raspberrypi\.o' 'rpi_firmware_.*'
row "T2 tegra" 'drivers/(soc|clk|pci/controller|firmware|gpu/host1x|memory|phy|usb/phy)/?.*tegra.*\.o|drivers/soc/tegra/.*\.o' 'tegra_.*fuse.*|tegra_periph_clk_init|tegra_pcie_.*|tegra_sku_info'
row "T2 imx" 'drivers/(pmdomain|firmware|soc|clk|reset)/imx/.*\.o|drivers/media/platform/verisilicon/.*\.o' 'imx8mp?_blk_.*|imx_scu_.*|hantro_.*'
row "T2 mediatek" 'drivers/phy/mediatek/.*\.o|drivers/soc/mediatek/.*\.o' 'mtk_tphy_.*|mtk_phy_.*efuse.*'
row "T2 rockchip, samsung, marvell, airoha" 'drivers/(soc|firmware|phy|clk|pinctrl)/(rockchip|samsung|marvell|mvebu|airoha|sunxi|renesas|hisilicon|sprd|amlogic|meson|ti|microchip|st|stm32|realtek|bcm|broadcom|berlin|actions|apple|socionext|uniphier|xilinx|versatile|intel|socfpga)/.*\.o' 'rockchip_.*sip.*|exynos_smc.*|mvebu_.*'
row T3 'drivers/net/usb/ax88179_178a\.o' 'ax88179_.*'
row T4 'drivers/net/wireless/ath/ath1[12]k/.*\.o' 'ath1[12]k_.*'
row T5 'drivers/remoteproc/qcom_q6v5_adsp\.o' 'qcom_adsp_shutdown|qcom_adsp_pil_ops|adsp_pil_init_.*|qcom_adsp_pil_driver'
row T6 'sound/soc/codecs/.*wcd93[89]x.*\.o' 'wcd93[89]x_.*'
row T7 'sound/soc/codecs/.*(wcd9335|wcd934x|rt1011|nau8825).*\.o' '(wcd9335|wcd934x|rt1011|nau8825)_.*'
row T8 'drivers/net/ethernet/realtek/.*\.o|drivers/net/usb/r8152\.o' 'rtl8168d_efuse_read|rtl8169_.*|r8169_.*|rtl8152_.*|r8152_.*|r8168_.*'
row "T9 (qfprom.o stays, read-only)" - 'qfprom_(reg_write|blow|disable_fuse|enable_fuse|reg_set).*'
row "T10 mtd" 'drivers/mtd/.*\.o' '.*_otp_(write|lock|erase).*'
row "T10 meson" 'drivers/firmware/meson/.*\.o' 'meson_sm_.*'
row "T10 nvmem" 'drivers/nvmem/.*(bcm-ocotp|imx-ocotp|layerscape-sfp|max77759|meson|mtk-efuse|rockchip|snvs|sunxi|uniphier|sl28).*\.o' '(bcm_otpc|imx_ocotp|imx_scu_ocotp|meson_efuse|rockchip_(efuse|otp)|sunxi_sid|uniphier_nvmem|snvs_lpgpr)_.*'
row "T10 devmem" - 'read_mem|write_mem|mmap_mem|mem_fops'
row T11 'drivers/nvmem/.*(sprd|stm32|lan9662).*\.o' '(sprd_efuse|stm32_romem|stm32_bsec|lan9662_otp)_.*'
row T12 'drivers/misc/mchp_pci1xxxx/.*\.o|drivers/net/ethernet/microchip/lan743x.*\.o|drivers/net/wireless/realtek/.*\.o|drivers/misc/ad525x.*\.o|drivers/nfc/fdp/.*\.o|drivers/iio/pressure/.*bmp280.*\.o|drivers/platform/mellanox/.*\.o' '(lan743x|ad525x|fdp_nci|bmp280|mlxbf|rtl_efuse|pci1xxxx_otp)_.*'
row "T13 ath10k debug" - 'ath10k_(write_reg_value|write_mem_value|read_reg_value|read_mem_value|debug_register|debug_create)|fops_(reg|mem)_value|fops_reg_addr'
row "T13 testmode" 'drivers/net/wireless/ath/ath10k/testmode\.o' 'ath10k_tm_cmd.*|nl80211_testmode_.*'
row T14 'drivers/ufs/core/ufs_bsg\.o' 'ufs_bsg_.*'
row T15 'block/bsg.*\.o|drivers/scsi/scsi_bsg\.o' 'bsg_.*|scsi_bsg_.*'
row T16 'drivers/scsi/(sg|st|scsi_transport_(sas|fc|iscsi))\.o|drivers/scsi/(libsas|hisi_sas|mpt3sas|mpi3mr|smartpqi)/.*\.o' 'sg_(open|ioctl|write|new_write|fops)|st_(ioctl|open|fops)|sas_(smp_handler|bsg_.*|host_setup|rphy_add)|fc_bsg_.*|iscsi_bsg_.*'
row T17 'block/sed-opal\.o' 'sed_ioctl|init_opal_dev|sd_sec_submit|opal_.*'
row T18 'drivers/mmc/core/(block|queue|mmc_test)\.o|drivers/misc/rpmb-core\.o' 'mmc_blk_.*|mmc_rpmb_.*|rpmb_.*'
row T19 'drivers/nvme/.*\.o|drivers/target/.*\.o' 'nvme_.*|nvmet_.*|target_core_.*'
row T20 'kernel/(kexec.*|crash_core.*|crash_dump.*|liveupdate/kexec.*)\.o|arch/arm64/kernel/(machine_kexec.*|kexec_image|relocate_kernel|crash_dump|elfcore)\.o' 'do_kexec_load|kernel_kexec|machine_kexec.*|kimage_.*|kexec_(load|image|file|core|crash).*|crash_kexec|__crash_kexec'
row "T21 tee" 'drivers/tee/.*\.o' 'optee_.*|tee_(client|shm|device|ioctl|dev|open|bnxt).*|qcomtee_.*'
row "T21 qseecom" 'drivers/firmware/qcom/qcom_qseecom.*\.o' '.*qseecom.*|qcuefi_.*'
row "S1 (F0001)" - 'a7xx_cx_mem_init.*'
row "S2 (F0006)" - 'a7xx_sw_fuse_violation_irq.*'
row "S3 (F0002)" - 'qcom_scm_gpu_init_regs|__ksymtab_qcom_scm_gpu_init_regs|__kstrtab_qcom_scm_gpu_init_regs'
row "S4 (F0003, codec not compiled)" 'sound/soc/codecs/.*wcd937x.*\.o' 'wcd937x_.*'
row "S5 (F0004)" - 'set_command|set_command_(type|fops).*|set_start_address.*|set_num_bytes.*|cmd_go.*|do_bpt_sequence|read_buffer_(show|fops|open)|firmware_file'
echo "--- KNOWN names in 8b (counted as not of the row)"
grep -hE "^($KNOWN)\$" "$S/logs/objects_r8b.lst" "$S/logs/names_r8b.lst" | sort -u
echo "--- strings of the removed code in vmlinux (controls in 7a)"
for p in "poking fuse register" "SW fuse violation" "interface to send|start_address" "UFS_BSG|ufs-bsg" "firmware %s: firmware size"; do
	for f in "$R7/out_r7a" "$S/out_r8a" "$S/out_r8b"; do echo "$(basename "$f")	\"$p\"	$(strings -a "$f/vmlinux.nodebug" | grep -cE "$p")"; done
done
echo "--- S7 (F0008): the open functions of fs/debugfs/file.o"
for v in 8a 8b; do
	for f in open_proxy_open full_proxy_open_regular full_proxy_open_short debugfs_locked_down; do
		echo "== r$v $f"
		llvm-objdump -d --no-show-raw-insn --disassemble-symbols=$f "$S/out_r$v/vmlinux" | sed -n '7,60p'
	done
done > "$S/logs/disasm_debugfs.log"
echo "objdump rc=$?"
echo "--- S8 (F0007): scsi_cmd_allowed"
for f in "$R7/out_r7a" "$S/out_r8a" "$S/out_r8b"; do
	echo "== $(basename "$f")"
	llvm-objdump -d --no-show-raw-insn --disassemble-symbols=scsi_cmd_allowed "$f/vmlinux"
done > "$S/logs/disasm_scsi_cmd_allowed.log"
echo "objdump rc=$?"
for f in r7a r8a r8b; do
	echo "$f scsi_cmd_allowed: instructions $(awk -v f="== out_$f" '$0==f{p=1;next} /^== /{p=0} p' "$S/logs/disasm_scsi_cmd_allowed.log" | grep -cE '^ffff'), calls to capable: $(awk -v f="== out_$f" '$0==f{p=1;next} /^== /{p=0} p' "$S/logs/disasm_scsi_cmd_allowed.log" | grep -cE 'bl?\s.*<capable')"
done
echo "m9b done rc=$rc"
exit $rc
