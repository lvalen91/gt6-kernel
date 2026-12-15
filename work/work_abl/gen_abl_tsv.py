#!/usr/bin/env python3
# Write the ABL boot-contract TSV tables into re/firmware/abl_boot/.
# Usage: python3 -I gen_abl_tsv.py <outdir>
import sys, os
OUT = sys.argv[1]
LL = 'LL'  # see method.tsv: work/work_abl/x/LinuxLoader_pe0.efi sha256 76f01bac83e3d59b146130bfb5679561fab361a5912e426e2219ce4567c6b75f; file offset = code address
D = 'work/work_abl/ll_decomp.c'
H = ['claim', 'label', 'evidence', 'command id']

def w(name, rows, header=H):
    with open(os.path.join(OUT, name), 'w') as f:
        f.write('\t'.join(header) + '\n')
        for r in rows:
            assert len(r) == len(header), (name, r)
            for c in r:
                assert '\t' not in c and '\n' not in c, (name, r)
            f.write('\t'.join(r) + '\n')

# ---------------------------------------------------------------- extraction
w('extraction.tsv', [
 ['The input abl_a.img is 1048576 bytes with sha256 db64328239e3b043f54417511dd16c9899f2b2ad7e1315b533fd9f1ae12a0fa4. This value is equal to the MANIFEST value for abl_a and abl_b.', 'RAW', 'work/work_abl/C01_extract.log:1; source/firmware/partbackup_20261210/MANIFEST.tsv:4-5', 'C01'],
 ['abl_a.img is an ELF32 ARM file with 3 program headers. The PT_LOAD segment is at file offset 0x3000, vaddr 0x9fa00000, size 0x22000, and it starts with a firmware volume (_FVH).', 'RAW', 'work/work_abl/C01_extract.log:2-5', 'C01'],
 ['The outer FV holds file 9e21fd93-9c72-4c15-8c4b-e77f1db2d792 (type 0x0b) with one GUID-defined section ee4e5898-3914-4259-9d6e-dc7bd79403cf (LZMA). The section decompresses to 463048 bytes, sha256 34d99052390cbae0635659eba70dafaab3ccf10f89787bb2b21574e844ea697e.', 'RAW', 'work/work_abl/C01_extract.log:6-9', 'C01'],
 ['The inner FV holds file f536d559-459f-48fa-8bbc-43b554ecae8d with UI name "LinuxLoader" and one PE32 section of 462848 bytes, sha256 76f01bac83e3d59b146130bfb5679561fab361a5912e426e2219ce4567c6b75f.', 'RAW', 'work/work_abl/C01_extract.log:12-19; output file work/work_abl/x/LinuxLoader_pe0.efi', 'C01'],
 ['The earlier copies work/gpio124/abl_pe_b8.efi, work/gpio124/abl_LinuxLoader.efi and source/firmware/update13-2/extract/abl/LinuxLoader.efi have the same sha256 (76f01bac...). The bytes are equal. The annotations of the earlier AI extraction were not used as evidence.', 'RAW', 'shasum output in this session (C01 step 2)', 'C01'],
 ['LinuxLoader is PE32+ for AArch64 (machine 0xaa64), image base 0, entry 0x1000. .text is RVA 0x1000-0x54000, .data 0x54000, .reloc 0x70000. Raw offset equals RVA, so a code address is also a file offset.', 'RAW', 'work/work_abl/C01b_pe_header.log:1-7', 'C01b'],
 ['The build path in the binary is "/home/ubuntu/Port_SC13X-Android13/qcm6125-android/out/target/product/sc138/obj/ABL_OBJ/Build/DEBUG_CLANG35/AARCH64/QcomModulePkg/Application/LinuxLoader/...". The ABL is a QcomModulePkg LinuxLoader from an Android 13 port tree.', 'RAW', 'LL+0x41a05; work/work_abl/ll_strings.tsv:55', 'C11'],
 ['Ghidra 12.2 headless (own project work/work_abl/gproj) decompiled 1074 functions to ll_decomp.c (sha256 5aca7fd7...). llvm-objdump 23.1.7 disassembled .text to text.dis (sha256 eb943dd2...).', 'RAW', 'work/work_abl/C02_ghidra.log; work/work_abl/C08_disasm_excerpts.log', 'C02, C08'],
 ['Function names in these tables (LinuxLoaderEntry, LoadImageAndAuth, BootLinux, GetSocDtb, GetBoardDtb, ApplyOverlay, UpdateDeviceTree, UpdateCmdLine, FindBootableSlot, HandleActiveSlotUnbootable) are labels from upstream QcomModulePkg knowledge. The binary has no symbols. Each label is matched to the binary by its log strings.', 'INFERENCE', 'basis: unique log strings in each function, for example "Launching fastboot" in 0x15d8, "BootLinux: invalid parameter Info" in 0x12030', 'C02'],
])

# ---------------------------------------------------------------- boot flow
w('boot_flow.tsv', [
 ['LinuxLoaderEntry is 0x15d8. Order: device info init (0x25040), partition enumeration (0x214a0), multislot test (0x1fc58 L"boot"), key read (0x1da48), reboot reason (0x1b38), misc BCB read (0x1e408), board init (0x114b8), then LoadImageAndAuth (0x4f2c) and BootLinux (0x12030), then fastboot (0x2f15c).', 'RAW', D + ':380-545 (fn 0x15d8)', 'C02'],
 ['Multislot boot is on when partition "boot" has slot suffixes. Then LoadImageAndAuth uses FindBootableSlot (0x23608) and appends the slot suffix to the partition name.', 'RAW', D + ':412-418, 4604-4666; LL+0x41c65 "Multi Slot boot is supported"', 'C02'],
 ['Normal boot loads partition "boot"+suffix (log "Booting Into Mission Mode"). Recovery boot loads "recovery"+suffix (log "Booting Into Recovery Mode"), because build flag function 0x13b38 returns 1 and 0x13b40 returns 0.', 'RAW', D + ':4614-4666; work/work_abl/C08_disasm_excerpts.log range 0x13b38-0x13b48 (mov w0,#1 / mov w0,wzr)', 'C02, C08'],
 ['On this unit recovery is A/B: recovery_a (sda7) and recovery_b (sda8), each 100663296 bytes. A recovery boot uses the recovery partition of the current slot.', 'RAW', 'source/firmware/partbackup_20261210/MANIFEST.tsv (recovery_a, recovery_b rows); ' + D + ':4651', 'C02'],
 ['BootIntoRecovery is set by: key code 1 (SCAN_UP), reboot reason 1, or misc BCB command "boot-recovery" or "boot-fastboot". BootIntoFastboot is set by key code 2 (SCAN_DOWN) or reboot reason 2.', 'RAW', D + ':432-440 (keys), 449-458 (reason), 22970-22983 (BCB, fn 0x1e408)', 'C02'],
 ['Reboot reason values handled: 0 normal, 1 recovery, 2 fastboot, 3 alarm boot, 4 and 5 dm-verity mode set (0x24ac0), 6 dm-verity key clear (0x1bcd0), 7 vendor "FiboEraseModemST12" (erase modemst1 and modemst2). Other values give "Boot reason: 0x%x not handled, defaulting to Normal Boot".', 'RAW', D + ':449-497', 'C02'],
 ['Key code 0x17 (SCAN_ESC) at entry resets with EfiResetPlatformSpecific and data L"EDL".', 'RAW', D + ':435-436; fn 0x10480 (' + D + ':14141-14147); LL+0x479e8 = UTF-16 "EDL"', 'C02'],
 ['The misc BCB is read by fn 0x1e408. On UFS (device type 2) the function reads 2 blocks and uses the second block as the BCB start; else it uses offset 0. Only "boot-recovery" and "boot-fastboot" are tested. "bootonce-bootloader" is not in the binary.', 'RAW', D + ':22940-22983; work/work_abl/C09_absence.log ("bootonce-bootloader" exit=1)', 'C02, C09'],
 ['The misc backup of 2026-12-10 has zero bytes at offsets 0x0 and 0x1000 (no BCB command) and a virtual A/B message at 0x8000 (02 b0 0a 74 56 ...). ABL code for the 0x8000 message was not traced.', 'RAW', 'work/work_abl/C12_misc_devinfo.log:2-12', 'C12'],
 ['Slot choice (FindBootableSlot 0x23608): attribute bits are in the high word of the boot_<slot> GPT entry: bit 54 successful (0x400000), bit 55 unbootable (0x800000), bits 51-53 retry count. A slot that is successful and not unbootable boots. A slot that is not successful, not unbootable and has retry>0 boots, and in a normal boot ABL decrements the retry count.', 'RAW', D + ':26296-26304, 26476-26489', 'C02'],
 ['The retry count is decremented only when fn 0x1540 is true: not BootIntoRecovery and not BootIntoFastboot. A recovery boot does not decrement the retry count.', 'RAW', D + ':311-340 (fn 0x1540), 26476-26493', 'C02'],
 ['A slot with retry 0 and not successful, or with the unbootable bit, gives "Slot %s is unbootable, trying alternate slot" and calls HandleActiveSlotUnbootable (0x23210).', 'RAW', D + ':26498-26509', 'C02'],
 ['HandleActiveSlotUnbootable sets bit 55 (unbootable) on the current slot and writes the GPT (0x207d0). Exception: first boot flag DAT_00067990. Then, if the other slot is successful and not unbootable, it sets that slot active and resets (gRT->ResetSystem). If not, it returns an error.', 'RAW', D + ':26105-26157', 'C02'],
 ['Only fn 0x23210 sets the unbootable bit. Its only callers are LoadImageAndAuth (0x4f2c, error path) and FindBootableSlot (0x23608). BootLinux (0x12030) does not call it.', 'RAW', 'grep "| 0x800000" and "FUN_00023210()" in ' + D + ': lines 4855, 26119, 26503', 'C02'],
 ['After FindBootableSlot, ValidateSlotGuids compares the boot LUN with the slot (_a: LUN 1, _b: LUN 2 for UFS) and logs "Boot lun: %x and BootableSlot: %s do not match" on a mismatch.', 'RAW', D + ':26305-26408', 'C02'],
 ['LoadImageAndAuth success leads to BootLinux. BootLinux ends with ExitBootServices (0x102a8) and a jump to the kernel entry with x0 = DT load address (64-bit). A 32-bit kernel uses another call path.', 'RAW', D + ':525-527, 15940-15990', 'C02'],
 ['If LoadImageAndAuth or BootLinux returns, LinuxLoaderEntry logs "Launching fastboot" and starts the fastboot app (0x2f15c).', 'RAW', D + ':525-545', 'C02'],
 ['devinfo backup: magic "ANDROID-BOOT!", byte 13 = 1, byte 14 = 1, byte 0x90 = 1. With the upstream struct layout this is is_unlocked=1, is_unlock_critical=1, verity_mode=1.', 'INFERENCE', 'work/work_abl/C12_misc_devinfo.log:14-23; basis: upstream device_info layout (not verified in this binary)', 'C12'],
 ['The unit runs in the unlocked (orange) state.', 'RUNTIME', 'source/captures/aucar_runtime/field_20261211_probe_07/01_cmdline.txt:2 "androidboot.verifiedbootstate=orange ... androidboot.vbmeta.device_state=unlocked"', '-'],
])

# ---------------------------------------------------------------- fastboot paths
w('fastboot_fallback_paths.tsv', [
 ['P1: key code 2 (SCAN_DOWN) at entry sets BootIntoFastboot. LoadImageAndAuth and BootLinux are not called. Result: fastboot.', 'RAW', D + ':438-440, 519-537', 'C02'],
 ['P2: reboot reason 2 (FASTBOOT_MODE) sets BootIntoFastboot. Result: fastboot.', 'RAW', D + ':457-459', 'C02'],
 ['P3: multislot and no bootable slot (empty suffix): "No bootable slot". LoadImageAndAuth returns an error without the unbootable mark. Result: fastboot.', 'RAW', D + ':4605-4613', 'C02'],
 ['P4: LoadImageAndAuth error after slot choice (AVB fatal result, missing loaded partition, invalid boot image header, header size < 0x660, keymaster or rollback errors). The error path calls HandleActiveSlotUnbootable: the current slot gets the unbootable bit. If the other slot is successful, ABL sets it active and resets (no fastboot). If not, "No bootable slots found enter fastboot mode" and fastboot.', 'RAW', D + ':4828-4862, 5099-5122, 5318-5340', 'C02'],
 ['P5: AVB result in the unlocked state. OK, ERROR_VERIFICATION, ERROR_ROLLBACK_INDEX and ERROR_PUBLIC_KEY_REJECTED continue. ERROR_OOM, ERROR_IO, ERROR_INVALID_METADATA, ERROR_UNSUPPORTED_VERSION and ERROR_INVALID_ARGUMENT go to path P4. In the locked state every non-OK result goes to P4.', 'RAW', 'fn 0x6b98: mov w8,#1; mov w9,#0x39; lsl; tst (mask bits 0,3,4,5); C08 range 0x6b98-0x6bac; ' + D + ':4935-4965', 'C08'],
 ['P6: header check fn 0x13b48 fails: magic not "ANDROID!", kernel size 0, page size > 4096 and not 4096, integer overflow, recovery v2 header_size not 0x67c (v1: not 0x670), recovery_dtbo aligned size > 0x1800000. Result: path P4.', 'RAW', D + ':16305-16640', 'C02'],
 ['P7: BootLinux errors return to LinuxLoaderEntry and give fastboot directly. They do not set the unbootable bit. The errors are: GetImage failed, base memory not found, "Not Enough space left to load kernel image", decompression errors, "DTB offset goes beyond kernel size", "DTB header can get corrupted due to runtime kernel size", DTB not found, "Error: Board Dtbo blob not found", "Error: Dtb overlay failed", "Error updating cmdline", "Device Tree update failed", ramdisk or kernel over the limit, ExitBootServices failure.', 'RAW', D + ':15398-16215 (fn 0x12030)', 'C02'],
 ['P8: DTB selection failure. With a valid DTBO: no SoC DTB with msm-id low 16 bits 0x1d3 gives "Error: Appended Soc Device Tree blob not found"; no overlay with platform type and subtype match gives "Error: Board Dtbo blob not found". Result: fastboot (P7).', 'RAW', D + ':16026-16068', 'C02'],
 ['P9: overlay apply failure. ufdt_overlay_apply (0x282b8) requires /__symbols__ in the base DTB ("Bad main_symbols in ufdt_overlay_do_fixups") and /__fixups__ in the overlay ("Bad overlay_fixups in ufdt_overlay_do_fixups"). Each failure returns -1, then "ApplyOverlay: ufdt apply overlay failed" and "Error: Dtb overlay failed". Result: fastboot (P7).', 'RAW', 'C08 ranges 0x28510-0x28560, 0x285c0-0x285e0, 0x287ac-0x287d0, 0x289e0-0x28a24; strings LL+0x4e769 "/__symbols__", LL+0x4e776 "/__fixups__", LL+0x4e799, LL+0x4e7c5; ' + D + ':16190-16212', 'C08'],
 ['P10: UpdateDeviceTree (0x18608) failure is fatal for: invalid DT header, fdt resize failure, no /memory node, root #address-cells or #size-cells missing, different or not 1 or 2, RAM partition read failure, no /chosen node, bootargs write failure, initrd property write failure, partial-goods failure. Result: fastboot (P7).', 'RAW', D + ':19378-19470, 19884-19900, 20022-20090', 'C02'],
 ['P11: missing /reserved-memory/splash_region, rng-seed or kaslr-seed write failure, missing mem-offline node, DDR info errors and missing user_dtbo partition are logged only. They do not stop the boot.', 'RAW', D + ':19772-19842, 19912-19985, 18460 (fn 0x17010 user_dtbo)', 'C02'],
 ['P12: a size limit for a 64-bit raw kernel exists only as the free space check: the Image header image_size must be <= DT load address - kernel load address. No fixed maximum kernel size is checked for a 64-bit kernel.', 'RAW', D + ':15693-15699 (64-bit), 15927-15934 (32-bit only: "Kernel size is over the limit")', 'C02'],
 ['P13: BCB "boot-recovery" or "boot-fastboot" does not give ABL fastboot. Both give a recovery partition boot.', 'RAW', D + ':22970-22983', 'C02'],
])

# ---------------------------------------------------------------- bootimg contract
w('bootimg_contract.tsv', [
 ['Magic "ANDROID!" at offset 0 is required.', 'RAW', D + ':16305-16318 (fn 0x13b48)', 'C02'],
 ['Header version < 3 uses the boot image only. Version >= 3 needs a vendor_boot ("VNDRBOOT"); this unit has no vendor_boot partition, so a v3/v4 image cannot work.', 'RAW', D + ':16320-16346, 15442-15495; work/work_abl/C09_absence.log (MANIFEST has no vendor_boot)', 'C02, C09'],
 ['For a header v2 recovery boot, header_size (offset 0x66c) must be 0x67c (1660). For v1 it must be 0x670.', 'RAW', D + ':16588-16596, 16502-16504 (fn 0x13b48); fn 0x23da8 ' + D + ':26558-26560', 'C02'],
 ['Page size must be <= 4096 (a larger value is rejected unless it equals 4096). All controls use 4096.', 'RAW', D + ':16396-16410; work/work_abl/C03_unpack.log (page size: 4096)', 'C02, C03'],
 ['kernel_size must be > 0. ramdisk_size, second_size and dtb_size can be 0 (only overflow checks).', 'RAW', D + ':16380-16470', 'C02'],
 ['recovery_dtbo size aligned to the page must be <= 0x1800000 (24 MiB). recovery_dtbo_offset + aligned size must be <= the image size.', 'RAW', D + ':16505-16522, 26571-26600', 'C02'],
 ['ABL reads these header fields: +0x8 kernel_size, +0x10 ramdisk_size, +0x18 second_size, +0x24 page_size, +0x28 header_version, +0x2c os_version, +0x40 cmdline, +0x660 recovery_dtbo_size, +0x664 recovery_dtbo_offset, +0x66c header_size, +0x670 dtb_size.', 'RAW', D + ':15532-15537, 16320-16326, 16451, 5166-5170', 'C02'],
 ['ABL does not use kernel_addr, ramdisk_addr, second_addr, tags_addr or dtb_addr from the header. Load addresses come from KernelBaseAddr/KernelSize.', 'INFERENCE', 'basis: no read of header offsets +0xc, +0x14, +0x1c, +0x20, +0x674 in fns 0x12030, 0x13b48, 0x23da8', 'C02'],
 ['ABL puts a NUL at header+0x23f. The cmdline is max 511 characters. extra_cmdline (+0x240) is not used for header version < 3.', 'RAW', D + ':15537', 'C02'],
 ['The DTB offset for v2 is (1 + pages(kernel) + pages(ramdisk) + pages(second) + pages(recovery_dtbo)) * page_size. Image size = DTB offset + dtb_size.', 'RAW', D + ':15766-15791', 'C02'],
 ['Kernel format: a raw arm64 Image ("ARMd" at +0x38) is copied to the load address. A gzip kernel is decompressed with zlib 1.2.8 to the load address. "UNCOMPRESSED_IMG" + 20-byte header is accepted. A kernel without "ARMd" is treated as 32-bit.', 'RAW', D + ':15544-15557, 15620-15660, 15664-15690; LL+0x48e9b "1.2.8"', 'C02'],
 ['For header v2 the DTB comes from the dtb section of the image, not from the kernel tail. An appended DTB after the kernel is used only for header v0/v1.', 'RAW', D + ':15766-15791 (v<2 uses the kernel end; v2 uses the dtb section), 16026-16028', 'C02'],
 ['Kernel load address = KernelBaseAddr + 0x80000 (64-bit) or + 0x8000 (32-bit), from UEFI variables L"KernelBaseAddr" and L"KernelSize". Fallback: BaseMemory | 0x80000 and size 0x05600000 (constants at LL+0x41ae8).', 'RAW', D + ':15565-15590; LL+0x41ae8: 00000800 00006005 0000c003 00800000', 'C02'],
 ['On this unit KernelBaseAddr = 0x40000000 and KernelBaseAddr + KernelSize = 0x45700000.', 'CALC', 'stock 4.14 "40080000-41bfffff : Kernel code" (source/captures/aucar_runtime/field_20261211_mainline_probe/proc_iomem.txt:230); initrd-start 0x449a7000 (proc_device-tree.dts:20661) + align(13991254,4096) + 4096 = 0x45700000', 'C06'],
 ['Ramdisk load address = KernelEnd - (align(ramdisk_size, page) + page). DT load address = ramdisk load address - (page + 0x200000).', 'RAW', D + ':15596-15606', 'C02'],
 ['The check "DTB header can get corrupted due to runtime kernel size" requires Image header image_size (+0x10) <= DT load address - kernel load address. For a 4096 page: limit = 0x547e000 - align(ramdisk_size, 4096).', 'RAW + CALC', D + ':15693-15699; formula CALC from 0x45700000', 'C02, C06'],
 ['The merged DTB (after overlay) must fit in 0x201000 bytes (ramdisk load address - DT load address).', 'RAW', D + ':16127-16160 "ApplyOverlay: After overlay DTB size exceeded than supported"', 'C02'],
 ['os_version and os_patch_level (+0x2c) go to KeyMaster as boot OS version and patch level. When the vbmeta property com.android.build.boot.security_patch is used, its date replaces the patch level.', 'RAW', D + ':5160-5205', 'C02'],
 ['For a header v1/v2 recovery boot, ABL uses recovery_dtbo inside the recovery image as the DTBO. The dtbo partition is not loaded and not verified for that boot.', 'RAW', D + ':4966-4990 and C08 range 0x5b5c-0x5bc8 (AVB requests only "recovery" for header v1/v2), ' + D + ':26548-26600 (fn 0x23da8)', 'C02, C08'],
 ['For a normal boot, AVB requests "boot" and "dtbo" (and "vendor_boot" for header >= 3) and BootLinux gets the DTBO from the loaded "dtbo" partition.', 'RAW', 'C08 ranges 0x58a8-0x5960 (0x592c-0x594c adds index 0 boot and 1 dtbo), 0x5b5c-0x5c80 (index 4 vendor_boot if header >= 3); table LL+0x43650 (0 boot, 1 dtbo, 2 vbmeta, 3 recovery, 4 vendor_boot)', 'C08'],
])

# ---------------------------------------------------------------- dtb selection
w('dtb_selection.tsv', [
 ['If the DTBO is valid, GetSocDtb (0x16020) walks all DTBs in the dtb section. Each must pass fdt_check_header and a size check (0x18028). It runs the match function 0x162c0 with required bit 53 (SoC match).', 'RAW', D + ':17887-17931', 'C02'],
 ['If no valid DTBO exists, ABL uses the legacy matcher 0x14a40 (model, qcom,msm-id, qcom,board-id, qcom,pmic-id). If that finds none and the dtb section has exactly one DTB, ABL uses it ("Single appended DTB found"). If a second valid DTB follows, "Not the single appended DTB" and fastboot.', 'RAW', D + ':15803-15870, 16966-17170', 'C02'],
 ['The legacy matcher rules (fn 0x14a40) were not fully decoded.', 'UNKNOWN', 'fn 0x14a40 partly read (' + D + ':16966-17170)', 'C02'],
 ['qcom,msm-id: the property length must be > 0 and a multiple of 8 (pairs of cells). Cell 0 low 16 bits = chip id (match sets bit 53). Cell 1 = SoC revision: equal sets bit 14, lower sets bit 13. Cell 0 bits 16-23 = foundry: equal sets bit 16, 0 sets bit 15, other values reject the entry.', 'RAW', D + ':18008-18013, 18283-18380', 'C02'],
 ['qcom,board-id: length must be > 0 and a multiple of 8. Cell 0 low byte = platform type (equal sets bit 52; DT value 0 is accepted without bit 52; other values reject). Cell 0 bits 16-23 = major (bits 12/11), bits 8-15 = minor (bits 10/9). Cell 1 low byte = subtype; if cell 1 is 0 the subtype is cell 0 >> 24.', 'RAW', D + ':18016-18074', 'C02'],
 ['A subtype mismatch rejects the entry ("subtype-id doesnot match" then "Board dt prop search failed."). A subtype match sets bit 50. Vendor addition: if (DDR field ^ board-id cell 1) & 0x700 == 0, bit 51 is set, else "ddr size does not match" (not a reject).', 'RAW', D + ':18080-18123; strings "fibo PLATFORM_SUBTYPE_MASK = %d", "ddr size does not match"', 'C02'],
 ['qcom,pmic-id (optional) with qcom,pmic-id-size (default 4): each cell low byte = PMIC model, upper bits = revision. A model mismatch with a non-zero DT model rejects that pmic entry.', 'RAW', D + ':18132-18270', 'C02'],
 ['Best entry = highest match value with the required bit. Equal values are broken by higher SoC revision, board major/minor and PMIC revisions. The index is passed as androidboot.dtb_idx.', 'RAW', D + ':18393-18406, 17902-17905', 'C02'],
 ['If all bits in mask 0x35555555550000 are set (exact match), ABL logs "Exact DTB match found. DTBO search is not required" and does not apply a DTBO.', 'RAW', D + ':17914-17920, fn 0x14a28 (C08 range 0x14a28-0x14a40)', 'C02, C08'],
 ['Board info getters read a struct at LL data 0x592e4: +0x0 platform type, +0x8 subtype, +0x10 chip id, +0x24 chip version, +0x28 foundry, +0x2c DDR field.', 'RAW', 'text.dis fns 0x11db8, 0x11dc8, 0x11dd8, 0x11df8, 0x11e08, 0x11f80', 'C08'],
 ['Unit chip id = 0x1d3.', 'CALC', 'runtime androidboot.dtb_idx=0 (field_20261211_probe_07/01_cmdline.txt:2) and stock dtb idx0 msm-id <0x1d3 0x0> (work/work_abl/C04_dtb_tables.log)', 'C04'],
 ['Unit platform type = 0x22 and subtype = 0.', 'CALC', 'runtime androidboot.dtbo_idx=2 (field_20261211_probe_07/01_cmdline.txt:2); dtbo entries 0/1/2 have board-id <0x22 0x1>/<0x22 0x2>/<0x22 0x0> (C05); only subtype 0 matches entry 2; androidboot.bid=0', 'C05'],
 ['The selected stock DT after overlay has qcom,msm-id <0x1d3 0x10000>, qcom,board-id <0x22 0x00>, qcom,pmic-name "pm6125".', 'RUNTIME', 'source/captures/aucar_runtime/field_20261211_mainline_probe/proc_device-tree.dts:6-12', '-'],
 ['Unit SoC revision, foundry id, PMIC ids and the DDR field value.', 'UNKNOWN', 'no runtime log of ABL; stock DTBs have no qcom,pmic-id (C04, C05)', 'C04, C05'],
 ['Stock dtb section (boot_a, recovery_a, TWRP v4): 5 DTBs. idx0 msm-id <0x1d3 0x0> board-id <0x0 0x0>; idx1 board-id <0x0 0x1>; idx3 board-id <0x0 0x2>; idx2 and idx4 are 173-byte RTIC DTBs (qcom,rtic-id, MP_DATA). ABL selects idx0.', 'RAW + RUNTIME', 'work/work_abl/C04_dtb_tables.log; runtime androidboot.dtb_idx=0', 'C04'],
 ['Mainline 7.3.8 v2 dtb section: 1 DTB, msm-id <0x1d3 0x0>, board-id <0x0 0x0>, no pmic-id. GetSocDtb selects it with the same match value as stock idx0.', 'RAW + CALC', 'work/work_abl/C04_dtb_tables.log; work/work_abl/C06_contract_check.tsv (ml_v2 T2)', 'C04, C06'],
 ['No SoC match: "No match found for Soc Dtb type", then "Error: Appended Soc Device Tree blob not found", then fastboot.', 'RAW', D + ':17932-17936, 16028-16040', 'C02'],
])

# ---------------------------------------------------------------- dtbo
w('dtbo_handling.tsv', [
 ['Recovery boot, header v1/v2: DTBO buffer = image + recovery_dtbo_offset, size = align(recovery_dtbo_size, page). Normal boot: DTBO = loaded "dtbo" partition (GetImage).', 'RAW', D + ':26548-26622 (fn 0x23da8)', 'C02'],
 ['DTBO table checks: magic 0xd7b7ab1e, DTBO size <= 0x1800000, total_size 1..0x1800000, header_size 32, dt_entry_size 32, dt_entries_offset <= 0x1800000, entries inside the buffer.', 'RAW', D + ':26624-26712', 'C02'],
 ['If a DTBO check fails (also magic mismatch from an erased or zero dtbo), fn 0x23da8 returns 0. BootLinux then uses the legacy DTB path without an overlay. This is not a fastboot path by itself.', 'RAW', D + ':26627-26633, 15803-15870', 'C02'],
 ['If GetImage("dtbo") fails, "BootLinux: failed to get dtbo image" and the same legacy path.', 'RAW', D + ':26611-26622', 'C02'],
 ['recovery_dtbo_size = 0: the buffer points to the boot image header, the magic check fails, and ABL uses the legacy DTB path.', 'CALC', 'from ' + D + ':26571-26586 with size 0 and offset 0', 'C02'],
 ['GetBoardDtb (0x17390) walks DTBO entries, checks each DT header, and runs match fn 0x162c0 with required bit 52 (platform type match). The best index becomes androidboot.dtbo_idx.', 'RAW', D + ':18624-18666', 'C02'],
 ['No overlay with platform type match: "Unable to find the Board Dtb", then "Error: Board Dtbo blob not found", then fastboot.', 'RAW', D + ':18660-18666, 16044-16068', 'C02'],
 ['ApplyOverlay: ufdt_install_blob (0x281d0) on the SoC DTB, then ufdt_apply_multi_overlay (0x28b48) with the board overlay, optional hyp overlays and an optional user_dtbo override. The result is copied to the DT load address.', 'RAW', D + ':16114-16212', 'C02'],
 ['ufdt_overlay_apply (0x282b8) runs local fixups (a missing /__local_fixups__ is accepted, fn 0x28dd8 returns 0), then fixups. Fixups need /__symbols__ in the base and /__fixups__ in the overlay. A missing node in either returns -1. An overlay without /__fixups__ is not accepted.', 'RAW', 'C08 ranges 0x28510-0x28560, 0x285c0-0x285e0, 0x287ac-0x287d0, 0x289e0-0x28a24, 0x28dfc-0x28e00, 0x28fc8-0x28fcc', 'C08'],
 ['A fixup label that is not in the base /__symbols__ gives "Failed one fixup in ufdt_do_one_fixup" and the apply fails.', 'INFERENCE', 'basis: string LL+0x4e83f in the same fixup function; libufdt behaviour; control flow not traced in full', 'C11'],
 ['A fragment target-path that is not in the base gives "failed to find target-path %s".', 'RAW', 'string LL+0x4e97f; fn ufdt_apply_fragment', 'C11'],
 ['Stock dtbo_a/_b (sha256 77af2838...): 3 entries with board-id <0x22 0x1>, <0x22 0x2>, <0x22 0x0>, msm-id <0x1d3 0x10000>. Entry 2 has 119 /__fixups__ labels. All 119 are in the stock base /__symbols__ (1013 labels). None are in the mainline v2 DTB (no /__symbols__).', 'RAW', 'work/work_abl/C05_dtbo_tables.log; work/work_abl/C07_fixups_symbols.log', 'C05, C07'],
 ['Stock recovery_a and TWRP v4 carry the same recovery_dtbo (471399 bytes, 3 entries, entry 2 selected at runtime).', 'RAW + RUNTIME', 'work/work_abl/C05_dtbo_tables.log (cmp equal); field_20261211_twrp_v2_boot/state.txt:70 androidboot.dtbo_idx=2', 'C05'],
 ['The user_dtbo override reads partition "user_dtbo". This unit has no user_dtbo partition, so the override is skipped with a log line.', 'RAW', D + ':18460 (fn 0x17010); work/work_abl/C09_absence.log', 'C02, C09'],
 ['An erased or zero dtbo_a for a normal boot: AVB gives ERROR_VERIFICATION (accepted when unlocked), the DTBO magic check fails, and ABL uses the legacy DTB path.', 'INFERENCE', 'basis: P5 and fn 0x23da8 rows above; not tested on the unit', 'C02'],
])

# ---------------------------------------------------------------- dt fixups
w('dt_fixups.tsv', [
 ['UpdateDeviceTree (0x18608) checks the DT header, resizes the fdt in place, and finds "/memory" (a node named memory@... matches).', 'RAW', D + ':19378-19405', 'C02'],
 ['ABL adds the RAM partitions as reg entries to /memory. Root #address-cells and #size-cells must exist, be equal, and be 1 or 2.', 'RAW', D + ':19408-19516', 'C02'],
 ['ABL updates property "granule" in /mem-offline if the node exists (missing node: INFO log).', 'RAW', D + ':19519-19558', 'C02'],
 ['ABL adds ddr_device_type, ddr_device_rank_ch%d and ddr_device_hbb_ch%d_rank%d to /memory (DDR info protocol). Errors are logged only.', 'RAW', D + ':19561-19758', 'C02'],
 ['ABL updates /reserved-memory/splash_region reg from UEFI variable DisplaySplashBufferInfo. A missing node or wrong reg size is logged only.', 'RAW', D + ':19762-19842', 'C02'],
 ['ABL updates /reserved-memory/demura_region_0/1 and /soc/qcom,dsi-display-primary/secondary only if UEFI variable DisplayDemuraInfo is present.', 'RAW', D + ':19860-19882', 'C02'],
 ['/chosen must exist ("ERROR: Could not find chosen node ..." is fatal).', 'RAW', D + ':19884-19892', 'C02'],
 ['bootargs: if /chosen/bootargs exists, ABL replaces its NUL with a space and appends the ABL command line (fn 0x3ac18). Else it creates bootargs. A write failure is fatal.', 'RAW', D + ':43736-43775 (fn 0x3ac18), 19893-19910', 'C02'],
 ['The stock base DTB has /chosen/bootargs "rcupdate.rcu_expedited=1 rcu_nocbs=0-7". This explains the runtime cmdline prefix. The string is not in LinuxLoader.', 'RAW + RUNTIME', 'work/work_abl/C06_contract_check.tsv (T8); C09 (rcu_nocbs exit=1); field_20261211_mainline_probe/proc_cmdline.txt:1', 'C06, C09'],
 ['rng-seed: ABL appends 8 random bytes 64 times (512 bytes). kaslr-seed: 8 random bytes. Errors are logged only.', 'RAW + RUNTIME', D + ':19912-19985; proc_device-tree.dts:20659,20663 (kaslr-seed <0x00 0x00> after kernel use, rng-seed 128 cells)', 'C02'],
 ['linux,initrd-start and linux,initrd-end (64-bit values) are written when the ramdisk size is > 0. A write failure is fatal.', 'RAW + RUNTIME', D + ':20024-20070; proc_device-tree.dts:20661-20662', 'C02'],
 ['The fstab node update (0x19f38) and partial goods (0x25c58) run last. Partial goods disables nodes only if defective parts are reported. A partial goods error is fatal.', 'RAW', D + ':19989-20022, 27688-27791', 'C02'],
 ['ABL does not require a display node, a serial node or a cont_splash node for the boot to continue.', 'INFERENCE', 'basis: in fn 0x18608 only /memory, /chosen and root cells give a fatal return; display nodes are optional', 'C02'],
])

# ---------------------------------------------------------------- cmdline
w('cmdline.tsv', [
 ['Order of the final command line (fn 0x1ca40): [existing DT /chosen/bootargs] + header cmdline + VB cmdline + androidboot.bootdevice + androidboot.fstab_suffix + androidboot.boot_devices + androidboot.serialno + androidboot.bid + [androidboot.mode/charger/alarmboot] + androidboot.baseband + DisplayPanelConfiguration text + androidboot.slot_suffix + rootwait ro init=/init + androidboot.dtbo_idx + androidboot.dtb_idx + panel_size.', 'RAW + RUNTIME', D + ':22374-22470; field_20261211_probe_07/01_cmdline.txt:2', 'C02'],
 ['ABL copies the owner text (header cmdline) first and unchanged. ABL does not remove owner text.', 'RAW', D + ':22376-22378 (copy of param_1 first)', 'C02'],
 ['VB cmdline (from LoadImageAndAuth and the vendor libavb): androidboot.verifiedbootstate=<green|orange|yellow>, androidboot.keymaster=1, then the libavb text: androidboot.vbmeta.device, androidboot.vbmeta.avb_version, zxw.config_addr, zxw.config_mipi_chip, ro.sf.hwrotation, ZXWNoDebug, CameraConfig, androidboot.vbmeta.device_state, androidboot.vbmeta.hash_alg/size/digest, androidboot.vbmeta.invalidate_on_error, androidboot.veritymode, no_console_suspend.', 'RAW + RUNTIME', D + ':5133-5140, 7300-7470 (fn 0x7fb4); field_20261211_probe_07/01_cmdline.txt:2', 'C02'],
 ['zxw.config_addr = first 4096 bytes of partition privdata2, with each newline changed to "@".', 'RAW', D + ':7004-7016 (fn 0x7e30 L"privdata2"), 7318-7326', 'C02'],
 ['zxw.config_mipi_chip = UEFI variable MipiConventerChip. ro.sf.hwrotation = variable ScreenRotation * 90 mod 360 (only if non-zero). ZXWNoDebug = variable NDebug. CameraConfig = UEFI variable CameraConfig (only if present).', 'RAW', D + ':7329-7363', 'C02'],
 ['On the unit, CameraConfig is not a separate item. "CameraConfig=0" is inside zxw.config_addr (privdata2 text).', 'RUNTIME', 'field_20261211_probe_07/01_cmdline.txt:2', '-'],
 ['androidboot.veritymode = enforcing, logging, eio or disabled (hashtree mode). no_console_suspend is always appended after it.', 'RAW + RUNTIME', D + ':7408-7470', 'C02'],
 ['msm_drm.dsi_display0=... is not in LinuxLoader. ABL copies UEFI variable DisplayPanelConfiguration (max 0x180 bytes) into the cmdline. The text comes from XBL DisplayDxe.', 'RAW', D + ':22273-22290, 22423; C09 (msm_drm.dsi_display0 not in LL, exit=1); re/firmware/xbl_displaydxe/DisplayDxe.efi offset 317796 "msm_drm.dsi_display0=" (sha256 450d9e03...)', 'C02, C09'],
 ['console=, earlycon= and androidboot.selinux= are not in LinuxLoader. They come only from the header cmdline.', 'RAW', 'work/work_abl/C09_absence.log (exit=1 for each)', 'C09'],
 [' skip_initramfs is never added: the condition needs build flag fn 0x13b38 = 0, but it returns 1.', 'RAW', D + ':22453-22456; C08 range 0x13b38', 'C02, C08'],
 ['androidboot.force_normal_boot=1 is never added on this unit: it needs fn 0x13b40 = 1, or a non-multislot boot with header version > 2.', 'RAW', D + ':22462-22469', 'C02'],
 ['androidboot.dtbo_idx and androidboot.dtb_idx are the indices of the selected overlay and SoC DTB. panel_size=0x0 follows dtb_idx (format "%a%d%a%dx%d").', 'RAW + RUNTIME', D + ':22298-22337; runtime "androidboot.dtbo_idx=2 androidboot.dtb_idx=0 panel_size=0x0"', 'C02'],
 ['A root= text in the header cmdline sets a flag (DAT_00059328) that stops the retry count update and the slot suffix item.', 'RAW', D + ':15757-15759, 22427', 'C02'],
 ['ABL has no explicit total cmdline length limit. The buffer size is calculated from the parts.', 'INFERENCE', 'basis: no length error string except "DisplayCmdLine, too large!" (fastboot) in ll_strings.tsv', 'C11'],
])

# ---------------------------------------------------------------- avb
w('avb_unlocked.tsv', [
 ['ABL uses libavb (avb_slot_verify, fn 0x7fb4) with flag ALLOW_VERIFICATION_ERROR when the device is unlocked (fn 0x24818). Multislot boots read vbmeta_<slot>; flag NO_VBMETA_PARTITION (4) is used only for a non-multislot recovery boot.', 'RAW', 'C08 range 0x58a8-0x5960 (orr w9,w10,#0x4; csel eq on MultiSlotBoot)', 'C08'],
 ['Recovery boot with header v1/v2: requested partitions = "recovery" only. Header v0 or >= 3: "recovery" and "dtbo".', 'RAW', 'C08 ranges 0x58a8-0x58cc (index 3 recovery), 0x5b7c-0x5bc8 (index 1 dtbo added unless header version is 1 or 2); ' + D + ':4966-4990', 'C08'],
 ['Normal boot: requested partitions = "boot" and "dtbo" (+ "vendor_boot" when it exists and header >= 3).', 'RAW', 'C08 ranges 0x58a8-0x5960, 0x5b5c-0x5c80', 'C08'],
 ['Unlocked: results OK, VERIFICATION, ROLLBACK_INDEX and PUBLIC_KEY_REJECTED continue ("State: Unlocked, AvbSlotVerify returned %a, continue boot"). A hash mismatch only warns.', 'RAW', 'fn 0x6b98 mask 0x39; LL+0x43288', 'C08'],
 ['Every requested partition must be in the loaded list from libavb, else "ERROR: AvbSlotVerify slot data error: num of loaded partitions %d, requested %d" (fatal, path P4).', 'RAW', D + ':5323-5330', 'C02'],
 ['vbmeta_a and vbmeta_b (equal, sha256 e1711e60...) contain hash descriptors for boot (37539840), dtbo (479622) and recovery (45002752), a chain descriptor vbmeta_system and a hashtree descriptor for vendor.', 'RAW', 'work/work_abl/C10_avbtool.log', 'C10'],
 ['The image does not need an AVB footer: vbmeta has the recovery hash descriptor. TWRP v4 and the mainline v2 image have no footer.', 'RAW + RUNTIME', 'C10 ("Given image does not look like a vbmeta image" for both); D22 TWRP v4 boots from recovery_b', 'C10'],
 ['Stock recovery_a (footer original size 44965888) does not match the vbmeta recovery descriptor (image size 45002752, other digest). The unit boots recovery with this mismatch.', 'RAW + RUNTIME', 'C10; runtime TWRP and recovery boots (field_20261211_twrp_v2_boot/state.txt)', 'C10'],
 ['When unlocked, libavb reads the full partition for a hash descriptor ("Loading entire partition."). TWRP v4 (50499584 bytes) is larger than the descriptor size (45002752) and boots.', 'INFERENCE', 'basis: upstream libavb behaviour, string LL+0x44846, RUNTIME boot of TWRP v4 (D22)', 'C11'],
 ['Boot state: unlocked = 1 (orange); locked = 0 (green) or 2 (yellow, user key); error = 3 (red).', 'RAW + RUNTIME', D + ':5124-5129; strings LL+0x431a4..0x431b1; runtime verifiedbootstate=orange', 'C02'],
 ['dm-verity: ABL adds androidboot.veritymode and androidboot.vbmeta.invalidate_on_error=yes. The unit reports veritymode=enforcing. The hashtree applies to vendor only; it does not affect a recovery or boot image.', 'RAW + RUNTIME', D + ':7408-7470; C10 (hashtree descriptor vendor); runtime cmdline', 'C02, C10'],
 ['Rollback index update is skipped when the current slot is unbootable.', 'RAW', D + ':10324', 'C02'],
])

# ---------------------------------------------------------------- negative control
w('negative_control_7.3.8_v2.tsv', [
 ['Image sha256 e957c37d85052d708f3048dd15eeabec0245aa03cda410c678e26523a07326e1, 58376192 bytes. Header v2, page 4096, header_size 1660, kernel 44341760, ramdisk 13991254, second 0, recovery_dtbo 2048 at 0x37a3000, dtb 30505.', 'RAW', 'work/work_abl/C03_unpack.log (ml_v2); C10', 'C03'],
 ['Kernel = raw arm64 Image ("ARMd"), text_offset 0x0, image_size 0x2b20000 (45219840), not gzip.', 'RAW', 'work/work_abl/C06_contract_check.tsv (ml_v2 K1, K2)', 'C06'],
 ['Header checks (magic, version, header_size, page size, sizes, recovery_dtbo limit) pass.', 'CALC', 'C06 ml_v2 H1-H8', 'C06'],
 ['Kernel space check passes: available 0x4726000 >= image_size 0x2b20000.', 'CALC', 'C06 ml_v2 K5', 'C06'],
 ['AVB: same path as TWRP v4 (hash descriptor for recovery, no footer, hash mismatch accepted when unlocked).', 'INFERENCE', 'basis: avb_unlocked.tsv rows; C10', 'C10'],
 ['recovery_dtbo table is valid (magic 0xd7b7ab1e, 1 entry, header 32, entry 32). So ABL takes the DTBO path, not the legacy path.', 'CALC', 'C06 ml_v2 D1; C05', 'C05, C06'],
 ['dtb section: 1 DTB, msm-id <0x1d3 0x0>, board-id <0x0 0x0>. GetSocDtb selects it (SoC match, not exact).', 'CALC', 'C04; C06 ml_v2 T2, T3', 'C04, C06'],
 ['The only overlay ("AuCar GT6 mainline no-op overlay", msm-id <0x1d3 0x10000>, board-id <0x22 0x0>, fragment@0 target-path "/", empty __overlay__) matches platform type 0x22 and subtype 0. GetBoardDtb selects it.', 'CALC', 'C05; C06 ml_v2 O1; dtc output of work/work_abl/ml_v2_overlay0.dtbo (sha256 1ad469ef...)', 'C05, C06'],
 ['The base DTB has no /__symbols__ and the overlay has no /__fixups__.', 'RAW', 'work/work_abl/C07_fixups_symbols.log (FDT_ERR_NOTFOUND, rc=1 for both)', 'C07'],
 ['CAUSE (code path): ufdt_overlay_apply (0x282b8) returns -1 at "Bad main_symbols in ufdt_overlay_do_fixups" (base without /__symbols__). The overlay without /__fixups__ fails the next check too. BootLinux logs "ApplyOverlay: ufdt apply overlay failed" and "Error: Dtb overlay failed", returns, and LinuxLoaderEntry starts fastboot.', 'RAW + CALC', 'C08 ranges 0x28510-0x28560, 0x285c0-0x285e0, 0x287ac-0x287d0, 0x289e0-0x28a24; ' + D + ':16190-16212, 525-545; C07', 'C07, C08'],
 ['This cause agrees with the owner observation "the ABL entered fastboot". The ABL log itself was not captured (no UART capture of this attempt).', 'INFERENCE', 'basis: source/project_rules/DECISIONS.md D23 [VERIFIED-USER]; no ABL log file found in field_20261213_mainline_v2_ra (11 files listed)', '-'],
 ['Two independent defects exist. Fix of only the base (__symbols__) is not sufficient while the no-op overlay has no /__fixups__.', 'RAW', 'C08 range 0x28528-0x28560: both nodes are tested, each null pointer branches to an error', 'C08'],
 ['The BootLinux overlay failure path does not set the unbootable bit. The reported unbootable state of slot _a has another origin.', 'RAW', 'boot_flow.tsv row "Only fn 0x23210 sets the unbootable bit"', 'C02'],
 ['Origin of the slot _a unbootable mark.', 'UNKNOWN', 'possible ABL mechanisms: P4 (LoadImageAndAuth error) or FindBootableSlot with retry 0; no capture of the boots between 02:46:08Z and 02:53:29Z', '-'],
 ['Runtime before the attempt: active slot _b, recovery_b = TWRP v4 (ae2290a2...), boot_a = boot_b (5914dc77...). recovery_a was written with the v2 image and read back equal.', 'RUNTIME', 'source/captures/aucar_runtime/field_20261213_mainline_v2_ra/01_pre_slots_and_hashes.txt:2-11; 03_dd_recovery_a.txt:3-9', '-'],
 ['Slot _a was set active; slot _a bootable_rc=0, successful_rc=70; slot _b bootable_rc=0, successful_rc=0.', 'RUNTIME', 'field_20261213_mainline_v2_ra/04_verify_and_set_slot_a.txt:5-8', '-'],
 ['After the failed boot: slot suffix _b; boot reason lines "bootloader", "bootloader", "bootloader,20", "recovery,104", "reboot,20", "reboot,22"; slot 0 bootable_rc=70.', 'RUNTIME', 'field_20261213_mainline_v2_ra/05_state_after_failed_boot.txt:4-12', '-'],
 ['The capture does not record the command that started the recovery boot, the command that produced lines 5-10 of 05_state_after_failed_boot.txt, or how the unit left fastboot.', 'UNKNOWN', 'field_20261213_mainline_v2_ra/ (no command file); 09_pstore_reset_reason.txt:3 "adb: device offline"', '-'],
 ['Kernel-side risk (not the cause of the fastboot entry): ABL loads the kernel at 0x40080000, which is not 2 MiB aligned, and the v2 Image has text_offset 0.', 'INFERENCE', 'C06 ml_v2 K2, K6; arm64 boot protocol rule not verified against the ACK tree in this task', 'C06'],
 ['The v2 DTS has no PMIC PON reboot-mode node, so the mainline kernel cannot set the reboot reason that ABL reads.', 'RAW', 'source/software/mainline/proposed/sm6125-aucar-gt6.dts (grep "mode-|reboot|pon" gave no node match)', '-'],
])

# ---------------------------------------------------------------- positive controls
PH = ['contract item', 'stock boot_a (4515f71b...)', 'stock recovery_a (e3f9e3e9...)', 'TWRP v4 (ae2290a2...)', 'mainline 7.3.8 v2 (e957c37d...)', 'label', 'evidence', 'command id']
w('positive_controls.tsv', [
 ['magic ANDROID!', 'PASS', 'PASS', 'PASS', 'PASS', 'RAW', 'C06 H1', 'C06'],
 ['header version 2', 'PASS (2)', 'PASS (2)', 'PASS (2)', 'PASS (2)', 'RAW', 'C06 H2', 'C06'],
 ['header_size 1660', 'PASS', 'PASS', 'PASS', 'PASS', 'RAW', 'C06 H3', 'C06'],
 ['page size 4096', 'PASS', 'PASS', 'PASS', 'PASS', 'RAW', 'C06 H4', 'C06'],
 ['cmdline length <= 511', 'PASS (327)', 'PASS (327)', 'PASS (358)', 'PASS (401)', 'RAW', 'C06 H9', 'C06'],
 ['raw arm64 Image', 'PASS (text_offset 0x80000)', 'PASS (0x80000)', 'PASS (0x80000)', 'PASS (0x0)', 'RAW', 'C06 K1, K2', 'C06'],
 ['image_size <= DT addr - 0x40080000', 'PASS (0x22bc000 <= 0x5315000)', 'PASS (0x22b4000 <= 0x4c6d000)', 'PASS (0x22b4000 <= 0x4726000)', 'PASS (0x2b20000 <= 0x4726000)', 'CALC', 'C06 K5', 'C06'],
 ['recovery_dtbo valid table (recovery boot)', 'n/a (size 0; normal boot uses dtbo_a)', 'PASS (3 entries)', 'PASS (3 entries)', 'PASS (1 entry)', 'RAW', 'C06 D1; C05', 'C05, C06'],
 ['SoC DTB match msm-id 0x1d3', 'PASS (idx0)', 'PASS (idx0)', 'PASS (idx0)', 'PASS (idx0)', 'CALC', 'C06 T2', 'C06'],
 ['board overlay match 0x22 / subtype 0', 'PASS (dtbo_a idx2)', 'PASS (idx2)', 'PASS (idx2)', 'PASS (idx0)', 'CALC + RUNTIME', 'C06 O1; C05; runtime androidboot.dtbo_idx=2', 'C05, C06'],
 ['base DTB has /__symbols__', 'PASS (1013 labels)', 'PASS', 'PASS', 'FAIL', 'RAW', 'C06 T4; C07', 'C06, C07'],
 ['overlay has /__fixups__', 'PASS (119)', 'PASS', 'PASS', 'FAIL', 'RAW', 'C06 O2; C07', 'C06, C07'],
 ['all fixup labels in base __symbols__', 'PASS (0 missing)', 'PASS (0 missing)', 'PASS (0 missing)', 'n/a (no __fixups__)', 'RAW', 'C06 O3; C07', 'C06, C07'],
 ['/chosen and /memory in base', 'PASS', 'PASS', 'PASS', 'PASS', 'RAW', 'C06 T5, T6', 'C06'],
 ['root #address-cells = #size-cells in {1,2}', 'PASS (2/2)', 'PASS (2/2)', 'PASS (2/2)', 'PASS (2/2)', 'RAW', 'C06 T7', 'C06'],
 ['vbmeta hash descriptor for the partition', 'PASS (boot)', 'PASS (recovery)', 'PASS (recovery)', 'PASS (recovery)', 'RAW', 'C10', 'C10'],
 ['hash equal to vbmeta', 'PASS', 'FAIL (accepted when unlocked)', 'FAIL (accepted when unlocked)', 'FAIL (accepted when unlocked)', 'RAW', 'C10 digests and sizes', 'C10'],
 ['boots on the unit', 'YES', 'YES (recovery boot before TWRP)', 'YES (recovery_b, D22)', 'NO (fastboot, D23)', 'RUNTIME', 'field_20261211_probe_07/01_cmdline.txt; DECISIONS.md D22, D23; field_20261211_twrp_v2_boot/state.txt:70', '-'],
 ['contract result', 'consistent', 'consistent', 'consistent', 'consistent: fails __symbols__ / __fixups__', 'CALC', 'rows above', 'C06'],
], header=PH)

# ---------------------------------------------------------------- requirements
RH = ['requirement', 'how to meet it', 'evidence', 'label']
w('requirements_for_618.tsv', [
 ['R1 Use boot image header v2 (or v1/v0). Do not use v3/v4.', 'mkbootimg --header_version 2. The unit has no vendor_boot partition.', 'bootimg_contract.tsv row 2; C09', 'RAW'],
 ['R2 header_size must be 1660 for v2.', 'Use AOSP mkbootimg for v2; it writes 1660.', 'fn 0x13b48 ' + D + ':16595', 'RAW'],
 ['R3 page size 4096.', 'mkbootimg --pagesize 4096.', D + ':16396-16410', 'RAW'],
 ['R4 Kernel: raw arm64 Image or gzip Image. No appended DTB is needed for v2.', 'Put arch/arm64/boot/Image (or Image.gz) as --kernel. Put DTBs in --dtb.', D + ':15544-15690, 15770-15800', 'RAW'],
 ['R5 Image header image_size <= 0x547e000 - align(ramdisk_size, 4096).', 'Keep kernel image_size + aligned ramdisk below 88.5 MiB. Example: ramdisk 13.4 MiB allows image_size up to 0x4726000 (74.6 MiB).', D + ':15693-15699; CALC with KernelEnd 0x45700000', 'CALC'],
 ['R6 Expect the kernel at physical 0x40080000 (base 0x40000000 + 0x80000) for any text_offset.', 'Build with CONFIG_RELOCATABLE and confirm 6.18 boots from a non-2-MiB-aligned address; else the kernel can fail after ABL.', D + ':15565-15590; stock iomem "40080000-41bfffff : Kernel code"', 'RAW + INFERENCE'],
 ['R7 dtb section: at least one DTB with qcom,msm-id whose low 16 bits are 0x1d3, in pairs of cells.', 'qcom,msm-id = <0x1d3 0x0> (or 0x10000) in the 6.18 board DTS.', 'dtb_selection.tsv rows 4, 11', 'RAW + CALC'],
 ['R8 qcom,board-id = <platform subtype> in pairs; platform low byte 0 or 0x22; subtype must be 0 (cell1 = 0 and cell0 bits 24-31 = 0, or cell1 low byte = 0).', 'qcom,board-id = <0x22 0x0> or <0x0 0x0>.', 'dtb_selection.tsv rows 5, 6, 12', 'RAW + CALC'],
 ['R9 Overlay route (a valid recovery_dtbo or dtbo): the base DTB must have /__symbols__ and each overlay must have /__fixups__; every fixup label must exist in the base /__symbols__.', 'Build the base DTB with dtc -@ (DTC_FLAGS += -@). Build each overlay with /plugin/ and at least one label reference so that dtc writes /__fixups__.', 'fn 0x282b8 (C08); C07', 'RAW'],
 ['R10 No-overlay route (recommended for the first 6.18 test): no valid DTBO table and exactly one DTB in the dtb section.', 'Recovery image: omit --recovery_dtbo (size 0). Then ABL logs "Dtbo hdr magic mismatch" and uses the legacy matcher or "Single appended DTB found". Not tested on the unit.', D + ':26571-26633, 15803-15870', 'RAW + CALC'],
 ['R11 Normal boot from boot_a with 6.18: the stock dtbo_a overlays (119 fixups) need the stock labels.', 'Replace dtbo_a with a DTBO made for the 6.18 DTB, or with a dtbo that fails the table check (for example zero bytes). Unlocked AVB accepts the hash mismatch. Not tested on the unit.', 'C07; dtbo_handling.tsv rows 3, 12, 15', 'RAW + INFERENCE'],
 ['R12 The DTB must have /chosen, a /memory (or memory@...) node, and root #address-cells = #size-cells = 1 or 2.', 'Keep chosen {} and memory@40000000 with device_type "memory"; use #address-cells = <2>, #size-cells = <2>.', D + ':19396-19466, 19884-19892', 'RAW'],
 ['R13 The merged DTB must be <= 0x201000 bytes.', 'Keep the 6.18 DTB small (30 KB in v2).', D + ':16127-16160', 'RAW'],
 ['R14 Header cmdline <= 511 characters. ABL appends about 1.4 kB.', 'Put only owner items in --cmdline. Do not depend on extra_cmdline.', D + ':15537; runtime cmdline length', 'RAW + RUNTIME'],
 ['R15 Accept the ABL items in the cmdline (androidboot.*, zxw.config_addr, msm_drm.dsi_display0=..., ro.sf.hwrotation, ZXWNoDebug, rootwait ro init=/init, no_console_suspend).', 'The 6.18 kernel ignores unknown parameters or passes them to init. Do not rely on console= from ABL; set console/earlycon in the header cmdline.', 'cmdline.tsv', 'RAW'],
 ['R16 vbmeta_<slot> must stay valid. The image needs no AVB footer. The unit must stay unlocked.', 'Do not write vbmeta. A hash mismatch is accepted when unlocked.', 'avb_unlocked.tsv', 'RAW'],
 ['R17 Recovery size: ramdisk and kernel fit in recovery_a (100663296 bytes).', 'Keep the image < 96 MiB.', 'MANIFEST.tsv recovery_a', 'RAW'],
 ['R18 Expect DT fixups by ABL: /memory reg and ddr_* properties, /chosen bootargs, rng-seed (512 bytes), kaslr-seed, linux,initrd-start/end, splash_region reg if the node exists.', 'Do not mark these properties as fixed in the 6.18 DTS. A splash_region node is optional.', 'dt_fixups.tsv', 'RAW'],
 ['R19 A failure in DTB/DTBO/overlay/DT update gives ABL fastboot, which is not reachable from the host (D22 note). A failure in LoadImageAndAuth marks the slot unbootable.', 'Before each test, run abl_contract_check.py on the image and get PASS for every item. Keep recovery_b (TWRP v4) unchanged.', 'fastboot_fallback_paths.tsv; work/work_abl/abl_contract_check.py', 'RAW'],
])

# ---------------------------------------------------------------- method
MH = ['command id', 'command', 'output file', 'note']
w('method.tsv', [
 ['LL', 'definition', 'work/work_abl/x/LinuxLoader_pe0.efi', 'sha256 76f01bac83e3d59b146130bfb5679561fab361a5912e426e2219ce4567c6b75f. "LL+0xN" is a file offset; "fn 0xN" is a function entry address; file offset = RVA.'],
 ['C01', 'python3 -I work/work_abl/extract_abl.py source/firmware/partbackup_20261210/abl_a.img work/work_abl/x; shasum -a 256 work/gpio124/abl_pe_b8.efi work/gpio124/abl_LinuxLoader.efi source/firmware/update13-2/extract/abl/LinuxLoader.efi', 'work/work_abl/C01_extract.log', 'exit 0. All three copies have sha256 76f01bac...'],
 ['C01b', 'python3 -I (PE header parse of LL)', 'work/work_abl/C01b_pe_header.log', 'exit 0'],
 ['C02', 'analyzeHeadless work/work_abl/gproj abl -import x/LinuxLoader_pe0.efi -postScript AblDecomp.java ll_decomp.c (Ghidra 12.2)', 'work/work_abl/C02_ghidra.log; work/work_abl/ll_decomp.c (sha256 5aca7fd7adf8146fca61d060b5538d400f4f7a7fcbb2ac52bf5b68fdb7366967)', 'exit 0, 1074 functions. Helpers: show.py, funcof.py.'],
 ['C03', 'unpack_bootimg --boot_img <image> --out work/work_abl/unpack/<name> (boot_a, recovery_a, twrp_v4, ml_v2)', 'work/work_abl/C03_unpack.log', 'exit 0 for all four'],
 ['C04', 'python3 -I work/work_abl/dtbinfo.py dtb unpack/<name>/dtb', 'work/work_abl/C04_dtb_tables.log', 'exit 0'],
 ['C05', 'python3 -I work/work_abl/dtbinfo.py dtbo unpack/<name>/recovery_dtbo and dtbo_a.img; cmp recovery_a vs twrp_v4 recovery_dtbo', 'work/work_abl/C05_dtbo_tables.log', 'exit 0; cmp equal'],
 ['C06', 'python3 -I work/work_abl/abl_contract_check.py <label> <image> (4 images)', 'work/work_abl/C06_contract_check.tsv', 'exit 0 for all four. Emulates the ABL checks; constants KernelBase 0x40000000, KernelEnd 0x45700000, platform 0x22, subtype 0, chip 0x1d3 are CALC from runtime.'],
 ['C07', 'fdtget -p on dtbo_a entry 2 /__fixups__, boot_a dtb idx0 /__symbols__, ml_v2 dtb /__symbols__, ml_v2 overlay /__fixups__; per-label lookup', 'work/work_abl/C07_fixups_symbols.log', 'ml_v2 lookups: FDT_ERR_NOTFOUND rc=1'],
 ['C08', 'llvm-objdump -d (text.elf from .text) ; python3 -I range print', 'work/work_abl/text.dis (sha256 eb943dd2...); work/work_abl/C08_disasm_excerpts.log', 'exit 0'],
 ['C09', 'grep -c -a <string> x/LinuxLoader_pe0.efi for rcu_nocbs, msm_drm.dsi_display0, bootonce-bootloader, selinux, earlycon, console=; grep MANIFEST for user_dtbo, privdata, vendor_boot', 'work/work_abl/C09_absence.log', 'each LL search exit=1 (no match); MANIFEST: privdata1, privdata2 only. Root: LL file and MANIFEST.tsv only.'],
 ['C10', 'avbtool info_image --image <file> (vbmeta_a, vbmeta_b, boot_a, recovery_a, TWRP v4, ml_v2)', 'work/work_abl/C10_avbtool.log', 'exit 0 for 4; exit 1 for TWRP v4 and ml_v2 (no footer)'],
 ['C11', 'python3 -I work/work_abl/strings_tsv.py x/LinuxLoader_pe0.efi', 'work/work_abl/ll_strings.tsv (sha256 7261822e...)', '1960 strings with file offsets'],
 ['C12', 'xxd of misc.img (0x0, 0x1000, 0x8000) and devinfo.img', 'work/work_abl/C12_misc_devinfo.log', 'exit 0'],
 ['-', 'Runtime sources read (raw command output)', 'source/captures/aucar_runtime/field_20261213_mainline_v2_ra/*; field_20261211_mainline_probe/{proc_cmdline.txt,proc_iomem.txt,proc_device-tree.dts,dmesg.txt}; field_20261211_probe_07/01_cmdline.txt; field_20261211_twrp_v2_boot/state.txt; field_20261211_reboot_fastboot/*', 'no device access in this task'],
 ['-', 'Untrusted leads not used as evidence', 'source/firmware/update13-2/extract/abl/*.tsv; source/hardware/re_hw_support/abl/; work/abl/*.c (upstream-like source copies of unknown origin)', 'function names from upstream knowledge are INFERENCE'],
 ['V1', 'Independent verification agent: re-extraction, own disassembly of 0x282b8/0x28dd8/0x6b98, unpack and fdtget of ml_v2 and recovery_a, re-run of abl_contract_check.py, 7 file:line spot checks', 'agent report (not saved in the project)', 'All 7 items CONFIRMED. NOT RUN: AVB mask check at the 0x5bb8 call site. The 0x5c70 call site uses the same test (C08 range 0x5b5c-0x5c80: cmp w24,#5; bl 0x6b98).'],
 ['-', 'Not done', 'Full decode of the legacy DTB matcher fn 0x14a40; trace of fastboot app 0x2f15c; ABL UART log of the D23 attempt', 'UNKNOWN items in the tables'],
], header=MH)
print('ok')
