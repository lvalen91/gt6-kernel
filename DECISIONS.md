<!-- tags: decisions, kernel -->
# Owner decisions (GT6-Kernel project)

This project holds the GT6 kernel work (stock-firmware RE and the Linux 6.18 port). The owner moved it out of GT6_capture_20261209 on 2026-12-14. The owner does not sync that old project to GitHub any more.

Earlier decisions D1-D24 are in source/project_rules/DECISIONS.md. The owner moved that file, AGENTS.md and CLAUDE.md from GT6_capture_20261209 on 2026-12-14. The project rules are in AGENTS.md and CLAUDE.md in this folder. These two files are local; they are not in the public repository (D42). D24 sets the kernel target: ACK android17-6.18 (non-GKI, header v2 boot image). D54 (boot header v4 layout) and D59 (GKI kernel) replace the header v2 and non-GKI parts of D24 for the long-term target; the Stage 1 test images stay non-GKI with header v2.

## D34 (owner, 2026-12-14)

| ID | Decision |
|---|---|
| D34 | All kernel work is in /Volumes/stuff/projects/GT6-Kernel. Move, do not copy. Do not make symlinks. This project must contain all files that the kernel work needs, because the owner will delete GT6_capture_20261209. Do not commit or push without an owner instruction. UPDATE 2026-12-23: GT6_capture_20261209 is not deleted. The owner approved only the 51 NEEDED items for this project (source/legacy_20261209/, work/legacy_restore_20261223.tsv). The other files stay in GT6_capture_20261209. |

## D25-D33: 6.18 port policy (owner, 2026-12-14)

The owner approved these proposals. The source analysis is in re/platform/ and linux-6.18/.

| ID | Decision |
|---|---|
| D25 | Do not port the stock TSENS monitor trips at 125 °C. Upstream tsens limits trips to 120000 mC (tsens-v2.c:58). |
| D26 | Map the stock "isolate CPU" cooling maps at 120 °C to cooling state 7 (lowest frequency). 6.18 has no isolation state. UPDATED 2026-12-23: for image 2, the trips of row "D49 thermal trips" replace this map (patch soc_thermal/0011 has no 120 °C trip). |
| D27 | Do not port the stock "-lowf" (5 °C floor) thermal zones at this time. 6.18 has no low_limits_floor governor. |
| D28 | Do not add an LMh node or cpufreq-hw interrupts. SPI 37 is a shared interrupt. Upstream does not request it as shared. |
| D29 | Camera flash thermistor (PM6125 ADC channel 0x52): no critical trip. The channel reads about 119.5 °C at runtime (INFERENCE, re/platform/06_wdt_adc/runtime_values.tsv RV.15: the input is near 0 V and does not follow a 100 kOhm NTC at board temperature). |
| D30 | APSS watchdog: timeout-sec = <15> (stock bark 15 s). |
| D31 | Backlight: give the pwm-backlight DT node a name that keeps the sysfs path /sys/class/backlight/panel0-backlight. |
| D32 | PR2000 camss endpoint: 2 data lanes (CVBS and 720p). Do not offer the 1080p AHD modes. |
| D33 | pr2000.c: CVBS/SD modes use field output (V4L2_FIELD_ALTERNATE, 720x240 NTSC / 720x288 PAL). Runtime evidence for PAL only (720x288 fields, capture provenance UNVERIFIED): linux-6.18/drivers/media/i2c/runtime_crosscheck.tsv row 2. NTSC 720x240 is INFERENCE from the same field mode. |

## D35-D37: remote processors (owner, 2026-12-14)

The owner selected option A for D35. The owner told Claude to make the decisions D36 and D37 from the evidence. Source analysis: re/platform/08_remoteprocs/.

| ID | Decision |
|---|---|
| D35 | Add the compatibles "qcom,sm6125-adsp-pas", "qcom,sm6125-cdsp-pas" and "qcom,sm6125-mpss-pas" with a "cx" proxy power domain. Stock votes VDD_CX for all three subsystems. |
| D36 | rmtfs: reserved-memory node "qcom,rmtfs-mem", reg = <0x0 0x5d000000 0x0 0x202000>, no-map, qcom,client-id = <1>, qcom,vmid = <QCOM_SCM_VMID_MSS_MSA>, qcom,use-guard-pages. |
| D36 basis | The range is in a stock memory hole after dfps_data (end 0x5d000000) and before qseecom (0x5e400000). The runtime iomem shows the range as System RAM. The large hole after gpu_mem (0x57117000-0x5c000000) stays in one piece. The size gives 2 MiB of usable memory after the guard pages, as in stock. The VMIDs are the same as in stock (HLOS and MSS_MSA, no NAV). |
| D36 risk | It is UNKNOWN if the modem or TZ limits the rmtfs address. If the modem does not accept the address, use 0x57117000 as the alternative base. |
| D37 | Firmware path: qcom/sm6125/AuCAR/GT6-CAR/<name>.mbn for adsp, cdsp, modem, a610_zap and venus. Make each .mbn from the stock split .mdt/.bNN files with pil-squasher. |
| D37 basis | The path uses the upstream form qcom/<soc>/<vendor>/<device>/ (for example qcom/sm6115/Fxtec/QX1050/). A squashed .mbn keeps the signed hash segment. The upstream mdt_loader also accepts the split .mdt files as an alternative. The modem loads wlanmdsp.mbn through its own TFTP client over QRTR (RAW 2026-12-24: work/gki_study_20261224/B_firmware_protocols.tsv item 2, modem strings tftp_client.c and the paths /readonly/vendor/firmware_mnt/image/wlanmdsp.mbn; this replaces "loader UNKNOWN" in re/platform/08_remoteprocs/subsystems.tsv S.07). Thus Linux needs no firmware path for it, but userspace must serve the file with a QRTR TFTP server (tqftpserv). |

## D38-D39: debug access and dtbo (owner, 2026-12-14)

| ID | Decision |
|---|---|
| D38 | A UART console is not available [VERIFIED-USER]. The suspected UART pads show 3.3 V. A UART adapter showed no activity, also during a power cycle. |
| D38 evidence | The stock DT enables the console UART qupv3_se4_2uart at 0x4a90000 on TLMM gpio16/gpio17 (function qup04) (re/inputs/base_dtb0.dts "qupv3_se4_2uart: qcom,qup_uart@0x4a90000"). The stock cmdline has console=ttyMSM0. The runtime tty list has no ttyMSM0 (source/captures/aucar_runtime/field_20261213_hwscan/hwscan/19_tty_serial.txt). INFERENCE: the stock kernel did not register a serial console. It is UNKNOWN if the probed pads connect to gpio16/gpio17. |
| D38 effect | First-boot logs must use other paths: the kernel console on the XBL splash framebuffer (simplefb + fbcon), a pstore/ramoops region that the 6.18 DT adds (stock has no ramoops region and no CONFIG_PSTORE), and logging over the USB device role (ACM shell, NCM network and netconsole to 10.77.0.1, D52). UPDATED 2026-12-23: the RTL8153 path is removed (D47 update, D52). |
| D38 note (2026-12-23) | The DBG_UART pads are identified: silkscreen TX_1.8 and RX_1.8 on GT6A-MV01, next to the SC138 edge (source/hardware/aucar_bench/board_photos/IMG_0507.jpg). The owner found no other location of DBG_UART than these pogo-type pads [VERIFIED-USER]. The 3.3 V pads of the D38 probe are a different pair (INFERENCE). A 1.8 V capture is NOT RUN. Source: re/hardware_spec/hw_spec.tsv Debug row, conflicts.tsv K53. |
| D38 note (2026-12-24) | A GKI kernel has no VT and no fbcon (work/gki_study_20261224/A_gki_build.tsv, HARD rows; V4 confirmed). GKI images must log through the GENI UART console (built into GKI), ramoops or the USB gadget. The 1.8 V debug UART capture becomes more important for the GKI stages. |
| D39 | A 6.18 kernel that boots from boot_a (normal boot) uses a custom dtbo_a made for the 6.18 DTB: the base DTB is built with dtc -@, and the overlay entry has /__fixups__ that reference only 6.18 labels and matches board-id 0x22 (subtype 0). Replace dtbo_a only after a 6.18 kernel boots from recovery_a, and only with a dtbo that passes work/work_abl/abl_contract_check.py. Slot _b and dtbo_b stay stock. UPDATE 2026-12-24: the D54 order (tests on abl_b) and D62 (partition removal test on slot _b) permit changes on slot _b; dtbo_b stays stock. D39 applies to the Stage 1 header v2 path with the stock ABL. |
| D39 basis | re/firmware/abl_boot/dtbo_handling.tsv and requirements_for_618.tsv R9, R11, R19. CAUTION: a DTB, DTBO or overlay failure sends ABL to fastboot without a slot mark, and fastboot is not reachable from a host on this unit. [2026-12-23] Superseded for fastboot access: ABL fastboot is reachable over the direct USB tap (D52). |

## D40 (owner, 2026-12-14)

| ID | Decision |
|---|---|
| D40 | The first 6.18 test images (boot/minimal_recovery_a/) do not contain tsens, the thermal zones or cpufreq-hw. These items are IMPORTANT for later testing. Add them in a later image only after a 6.18 kernel boots on the unit. Sources: re/platform/07_thermal_cpufreq/ (verified), decisions D25-D28. UPDATED 2026-12-22: image A booted on the unit; image 2 (boot/net_thermal_recovery_a/, D49, patches soc_thermal/0011 and 0012) adds tsens, the thermal zones and cpufreq-hw. Not tested on the unit. |
| D40 risk | Without tsens and thermal zones, the kernel has no thermal protection and no CPU frequency control. Keep each test run short (the init restarts after 120 s). Do not leave a test image running in a hot car. |

## D41-D47 (owner, 2026-12-14 and 2026-12-15)

| ID | Decision |
|---|---|
| D41 | ASD-STE100 applies to prose only: documents, prose table cells, comments, Kconfig help, binding descriptions and commit messages. It never applies to code, scripts, pseudo-code, formulas or data that a program reads. Kernel code follows Documentation/process/coding-style.rst and checkpatch. The earlier STE rewrites of pseudo-code and machine-read cells are reverted (work/ste_audit/revert_rule_1_1.tsv). |
| D42 | The project is the PUBLIC repository github.com/lvalen91/gt6-kernel (SHA-256 objects). Licence: GPL-2.0-only (the kernel licence); per-file SPDX lines apply. AGENTS.md, CLAUDE.md and HANDOFF.md stay local. No upstream submission: the patches stay in this repository, and the placeholder gt6-port@example.org stays. |
| D43 | Stock firmware and personal data: partition images and OTA packages are not uploaded now. A later upload may contain only the firmware set of partbackup_20261210 (boot chain, firmware and system images), as GitHub Release assets. Never publish privdata1/2, persist, keystore, frp, metadata, secdata, ssd, devinfo, modemst1/2, fsg, fsc, logdump, rawdump, logfs, misc, uefivarstore, spunvm or storsec. |
| D44 | Build hygiene: test kernels use KBUILD_BUILD_USER=gt6, KBUILD_BUILD_HOST=build and a fixed KBUILD_BUILD_TIMESTAMP. Extra copies of duplicate files are deleted (2026-12-15, work/dedup_20261215.tsv); a copy that a document cites by full path stays. |
| D45 | Interconnect: the stock CPP master (mas-qxm-cpp, qport 15) is SM6125_MASTER_CAMNOC_SF. The pairing with the qcm2290 name is a label only. The sm6125 provider draft keeps both stock nodes (CPP and JPEG) with their stock values (re/platform/05_interconnect/sm6125_icc_draft.tsv rows 15-16). |
| D46 | pr2000.c: while the device streams, querystd returns -EBUSY (as upstream adv7180.c), and g_input_status and query_dv_timings return the last result with no register write. LT8918 stream stop: no code change; the RE data has no TX disable register, and the stock stop table writes only a bank select. It is a known limit until a test on the unit (open_items.tsv O.16). |
| D47 | The RTL8153 USB Ethernet (0bda:8153) is an external adapter, not a part of the radio. It is the ADB access path [VERIFIED-USER]. |
| D47 update (2026-12-23) | Superseded for ADB access: the owner removed the hub (D52), the adapter no longer connects, and ADB runs over the direct SoC USB (D53). |

## D48 (owner, 2026-12-15): publication of source/captures

| ID | Decision |
|---|---|
| D48 | For a publication of source/captures: keep the time zone region names and abbreviations; keep the region (state) name in the weather path field; keep android_id (a unit identifier, as D21); keep the Bluetooth module address that the unit sets at boot (set_bt_config SetAddr), because it is the unit's own address (D21); publish the camera images (PNG and raw frames), because their low quality does not show the location. Redact the home city name and weather city ID (all city names and IDs, also the second weather city), the global IPv6 addresses and prefix, the Bluetooth address of the phone (all forms, also "key:lastaddr value:"), the Bluetooth LE local keys and metrics salt, persist.netd.stable_secret, and the Google (Play Store) account identifier. The PII scan is work/pii_captures_20261215/. |

## D49-D50 (owner, 2026-12-22): test image 2 and the restart rule

| ID | Decision |
|---|---|
| D49 | Test image 2 (boot/net_thermal_recovery_a/) adds network access and thermal protection to the gt6min image. Network: USB host on usb3 (dwc3, dr_mode host) and hsusb_phy1, the RTL8153 adapter (r8152), a fixed address 10.77.0.2/24, a busybox telnetd shell on port 23 and netconsole to 10.77.0.1 port 6666. Thermal: tsens0, the thermal zones of re/platform/07_thermal_cpufreq/upstream_618.tsv (D25-D28) and cpufreq-hw as the CPU cooling device. adbd follows in a later image with the AOSP ramdisk work. |
| D49 thermal trips | Owner decision 2026-12-23: keep the image 2 trips. cpuss0: 95 °C passive to all CPUs. cpuss1, cpuss2 and cpu4-cpu7: 110 °C passive to their CPUs. Each of the 15 tsens zones: 115 °C critical (hw_protection=reboot). These values replace the 120 °C map of D26 for image 2. The session of 2026-12-22/23 selected them after the owner instruction "add network access and thermal to image 2" and did not record a decision. Evidence: boot/net_thermal_recovery_a/verify.tsv V4.09; patch soc_thermal/0011. |
| D49 basis | Owner instruction 2026-12-22. Image A (gt6min) booted on the unit on 2026-12-22: the kernel, fbcon on the splash buffer and the init ran (VERIFIED-USER, field_20261222_gt6min_ra). The Ethernet link stayed up during the 6.18 run and dropped only at each restart (12_t4_link_watch.txt), INFERENCE (basis: the link watch): the hub and the adapter had power with no GPIO action by Linux. Image 2 does not drive TLMM 92 or TLMM 124. |
| D49 update (2026-12-23) | The network part of D49 (USB host, RTL8153, Ethernet telnetd and netconsole) is superseded by D52 (USB device mode with ACM and NCM). The thermal part stays. |
| D50 | Each test image must set a normal boot as the next boot before it restarts, so that a restart gives Android on the active slot and never a recovery loop. The DT gives the PM6125 PON reboot-mode the value mode-normal = <0x20>. The init restarts with no command (mode "normal"). The cmdline has panic=10 and hw_protection=reboot; /sbin/reboot and SIGTERM to the init give a forced restart with no command; CONFIG_THERMAL_EMERGENCY_POWEROFF_DELAY_MS=5000 gives kernel_restart(NULL) if the orderly reboot does not end. The image never writes misc, the slot metadata, boot_a/b or recovery_b. UPDATE: D51 and D52 permit one misc write: the BCB command clear at init start. |
| D50 basis | Image A gave a recovery loop on 2026-12-22 (VERIFIED-USER): each restart started recovery_a again. XBL ResetRuntimeDxe (sha256 cb639524...) reads the reason from the PM6125 PON spare register, bits 7:1 (fn 0x1291c), and writes it with mask 0xfe (fn 0x12b58). qcom-pon.c writes magic << 1 to PON_SOFT_RB_SPARE (0x8f). ABL handles reasons 0-7 and gives "defaulting to Normal Boot" for other values (work/work_abl/ll_decomp.c fn 0x15d8 switch). Linux reboot-mode cannot write 0, thus 0x20 is used. The cause of the loop is UNKNOWN: ABL calls the clear function on each boot, and the gt6min init wrote no reason. UPDATE 2026-12-23: the EDL misc read had "boot-recovery" at offset 0 (D51, D52 basis); ABL boots recovery for this command. The writer of the command is an INFERENCE. Other ABL recovery inputs are a misc "boot-recovery" command and a key code (ll_decomp.c:431-433, 22970). Image 2 prints the PON spare value at boot: ABL reads and clears it before Linux starts, thus a nonzero value shows that the clear did not work. |
| D50 limit | A kernel panic or a PID 1 exit restarts through emergency_restart(), with no reboot notifier. Then reboot-mode does not write 0x20, and the PON spare keeps the value that ABL left (boot/net_thermal_recovery_a/verify.tsv V5.06). |

## D51 (2026-12-22): misc BCB and the recovery loop

| ID | Decision |
|---|---|
| D51 | Likely cause of the image A loop (INFERENCE): "adb reboot recovery" in stock Android makes init write "boot-recovery" to the misc BCB. ABL boots recovery for that command on each start (ll_decomp.c:22970), and image A never clears it. Thus the loop continues after power cycles. D50 is changed: each test image must clear the BCB command field at its start, as a stock recovery does. It writes only the 32-byte command field of the BCB (misc offset 0, and the offset that ABL reads on UFS) when it holds "boot-recovery" (superseded by D52: the image writes 32 zero bytes at misc offset 0 only, when they are not zero; ABL reads offset 0, D52 basis). The test procedure must not depend on the BCB: after the image clears it, a restart gives a normal boot. |
| D51 basis | Stock init strings (extracts/bk_fs/system/system/bin/init: read_bootloader_message, write_bootloader_message, "boot-recovery", "reboot,recovery", "Failed to read bootloader message: "). Owner evidence 2026-12-11: "adb reboot fastboot" opened TWRP (field_20261211_reboot_fastboot/00_commands.txt), thus ABL acts on a BCB that Android init writes. The 2026-12-13 test left the loop only because ABL marked slot _a unbootable after a load failure and booted slot _b (INFERENCE: TWRP v4 then cleared the BCB; no misc read was captured on 2026-12-13) (field_20261213_mainline_v2_ra). NOT VERIFIED on the unit: the misc content after T3 was not read. CONFLICT to resolve: boot_flow.tsv row 9 says that ABL on UFS reads the BCB from the second block; Android writes it at offset 0. UPDATE 2026-12-23: D52 basis closes both items. The EDL misc read had "boot-recovery" at offset 0 (field_20261223_edl_restore/misc_pre_restore.bin). The writer of the command is still an INFERENCE (no capture shows the software that wrote it). |
| D51 recovery | Unit state 2026-12-22: image A boots on each start; no network, no adb. Exits: (1) ABL fastboot: hold PM6125 RESIN (volume down, SCAN_DOWN) at power on, then on a direct USB connection to the SoC: fastboot erase misc (or write a zero BCB), then fastboot reboot. (2) EDL over a direct USB connection: needs an EDL entry method and a firehose programmer that the PBL accepts; the secure-boot state is UNKNOWN (AGENTS.md section 6). Write only misc. Never write XBL or ABL. UPDATE 2026-12-23: EDL works (D52 recovery); D56 permits ABL and XBL writes with owner confirmation. The loop ended on 2026-12-23: recovery_a was restored and the misc command field is zero (results.tsv E6, E15). ABL fastboot getvar gives secure: no (E17). |


## D52 (2026-12-23): USB device mode in the test images, EDL as the recovery path

| ID | Decision |
|---|---|
| D52 | The owner removed the FE1.1s hub IC from the board. A host PC connects to the SoC USB D+/D- lines through the board-to-board header (VERIFIED-USER 2026-12-23). Thus each test image uses the SoC USB controller as a USB device: the DT sets &usb3_dwc3 dr_mode = "peripheral", the kernel has USB_DWC3_GADGET and the configfs ACM and NCM functions, and the init makes a gadget 1d6b:0104 ("GT6 test", class EF/02/01) with acm.gs0 (busybox setsid -c /bin/sh on ttyGS0; initramfs/init "setsid -c /bin/sh -i <>/dev/ttyGS0") and ncm.usb0 (usb0 = 10.77.0.2/24, udhcpd gives 10.77.0.1 to the host, telnetd port 23, httpd port 80, netconsole to 10.77.0.1:6666). The RTL8153 Ethernet path (r8152 driver; D47, D49) is removed, because the hub is gone. Each test image also clears the misc BCB command field at its start (D51): it finds the one partition with the GPT name misc, logs the old command, and writes 32 zero bytes at offset 0 only if they are not zero. |
| D52 basis | dwc3-qcom-legacy.c:806-810 (ack-6.18 58e1a36bc): usb_get_dr_mode() of the dwc3 child node, and dwc3_qcom_vbus_override_enable(qcom, true) for every mode other than host. Thus the QSCRATCH VBUS valid override is set, and the SoC needs no VBUS from the host (code reading, NOT VERIFIED on the unit). The misc backup read through EDL on 2026-12-23, while the unit was in the loop, had "boot-recovery" at offset 0 and zero bytes at 0x200, 0x800, 0x1000 and 0x4000 (field_20261223_edl_restore/misc_pre_restore.bin). Thus ABL acts on offset 0, and the boot_flow.tsv conflict in D51 is closed for the command field. |
| D52 recovery | EDL is the recovery path (VERIFIED 2026-12-23): bridge the PCB pads BOOT and M1.8V, power-cycle, and the unit enumerates 05c6:9008. A generic QCM6125 firehose (bkerler/Loaders qualcomm/model_generic/QCM6125) is accepted. That it is the local file with sha256 2a2123157b81d787... is UNVERIFIED (the field log gives no hash; source/firmware/edl_loader/README.tsv) (PK hash d40eee56..., origin UNKNOWN per re/firmware/abl_boot/custom_abl_study.tsv; OEM_ID 0). Then write a known-good image to recovery_a (TWRP v5, sha256 7aa19d9e...; v4 ae2290a2... is the older fallback file) and, if necessary, zero the misc BCB command field. Remove the bridge before a normal boot. Full backup without userdata: source/firmware/edl_backup_20261223 (MANIFEST.tsv). The rule "never write XBL or ABL" applied until D56 (owner, 2026-12-23) replaced it. |

## D53 (owner, 2026-12-23): stock Android device mode, TWRP v5 in both slots, test path for 6.18 images

| ID | Decision |
|---|---|
| D53 | Stock Android uses the USB device role: vendor_a init.target.rc writes "peripheral" (4 blocks written by EDL) and vbmeta_a has the hashtree-disabled flag. adb over the direct USB works (field_20261223_edl_restore E13-E16). Rollback files: source/firmware/stock_usb_device_patch_20261223. |
| D53 recovery slots | recovery_a and recovery_b hold TWRP v5 (twrp_gt6_fromsrc_twrp11_v5_usbdev.img, sha256 7aa19d9e...; owner instruction). TWRP v5 changes only gt6_net.rc (sys.usb.configfs 1, sys.usb.controller 4e00000.dwc3, mode peripheral). |
| D53 test path | 6.18 test images are tested from recovery_a only. With "fastboot boot", ABL stays in fastboot (E21, RUNTIME). INFERENCE (owner statement, not traced in the ABL code): the RAM boot takes the normal-boot route, and the stock dtbo_a overlay fails on the 6.18 DTB. "fastboot boot" is valid for TWRP (stock 4.14 kernel and DTB). |
| D53 basis | ABL: normal boot loads "boot" and "dtbo" (avb_unlocked.tsv row 4, bootimg_contract.tsv row 21); a DTBO/overlay error returns to fastboot (fastboot_fallback_paths.tsv P7, requirements_for_618.tsv R19). INFERENCE for the exact failing step: no ABL log is captured. |
| D53 next | Image 2 round 3 is NOT tested on the unit. Next: write it to recovery_a and start recovery. A debug UART (qupv3_se4, TLMM 16/17, SC138 pins 90 TX / 89 RX, 1.8 V) would give the kernel log; the owner found 1.8 V RX/TX test pads (identified 2026-12-23: D38 note). |

## D54 (owner, 2026-12-23): target AAOS 17+, with a custom ABL

| ID | Decision |
|---|---|
| D54 | The project target is AAOS 17 or later on the ACK android17-6.18 kernel, with the boot layout of a current Android launch: boot header v4 (generic kernel in boot), init_boot (generic ramdisk), vendor_boot v4 (vendor ramdisk and DTB), androidboot parameters through bootconfig, dynamic partitions with Virtual A/B, and AVB 2.0. The owner accepts a custom ABL for this, because EDL gives a recovery path. |
| D54 ABL | Base: CodeLinaro edk2 LA.UM.9.11.r1-05600-NICOBAR.QSSI12.0 (d109c3f), the closest public source of the stock ABL (custom_abl_study.tsv). Add from LA.VENDOR.1.0.r2-14600-WAIPIO: header v4 parsing, the vendor ramdisk table, bootconfig and init_boot. Re-implement only the needed Fibocom/ZXW patches. Also fix the overlay route: a normal boot must not fail on a DTB without __symbols__ (D23, E21). Sign with qtestsign and copy the stock MBN metadata (copy_oem_metadata.py). CORRECTED 2026-12-24 (row D54 correction): LA.VENDOR.1.0.r2-14600-WAIPIO has no init_boot code. The source of the v4 items is uefi.lnx.6.0.r51-rel (f5526d28a29c). The choice between a custom ABL and U-Boot is open (row D54 option). |
| D54 order | Each write needs an owner instruction. (1) EDL restore rehearsal: write the stock ABL to abl_b and read it back. (2) Re-signed stock ABL on abl_b, fastboot set_active b: tests only that XBL accepts the qtestsign format. (3) Clean CLO ABL on abl_b. (4) ABL with v4, bootconfig and init_boot on abl_b. (5) GPT plan for init_boot, vendor_boot and a resized super, written by EDL rawprogram/patch XML from edl_backup_20261223. (6) First AAOS boot. Slot _a keeps the stock ABL and Android until step 6 passes. UPDATE 2026-12-24: do the design study of row D54 option before step (1). |
| D54 risk | A bad ABL on the active slot stops the boot after XBL; the PBL is in ROM, thus EDL (BOOT-M1.8V bridge) stays available to restore abl_* and to set the active slot. The XBL checks for ABL with this PK hash are UNKNOWN (custom_abl_study.tsv). |
| D54 stock ABL facts (2026-12-24) | The stock ABL boots header v2, and by code reading v3 with vendor_boot (not tested on the unit). It has no init_boot load, no v4 vendor ramdisk table and no bootconfig (work/gki_study_20261224/C_boot_chain.tsv Q1.*; V4 confirmed). AOSP android17-qpr2 builds header v2 and v3; bootconfig needs vendor_boot v4 (V4: soong bootimg.go:423-426, 450-455). VtsBootconfigTest fails for first_api_level 34 or higher when /proc/cmdline holds androidboot (V4: bootable/libbootloader/vts/VtsBootconfigTest.cpp:24-45), and the stock ABL always puts androidboot.* on the cmdline. Thus a compliant v4 layout needs a new boot stage; a v2 or v3 bring-up does not. |
| D54 correction (2026-12-24) | LA.VENDOR.1.0.r2-14600-WAIPIO has no init_boot code in QcomModulePkg (work/prior_art_20261224/P2_chips_abl_userspace.tsv; V5 confirmed). Replace it as the source of the v4 items: CodeLinaro branch uefi.lnx.6.0.r51-rel (f5526d28a29c, BSD) has header v4, bootconfig, the vendor ramdisk table and init_boot in one tree. It is UNKNOWN if that code runs with the GT6 XBL (BOOT.XF.4.0). The newest NICOBAR tag (c25-02800) points to the same commit d109c3f as the D54 base. |
| D54 option (2026-12-24, not decided) | Alternative to a custom ABL: mainline U-Boot (branch main 904d52b8cc8a: clock-sm6125.c, pinctrl-sm6125.c, ufs-qcom, Android boot method with v4, vendor_boot, bootconfig, A/B and AVB; init_boot through abootimg) loaded by the stock ABL as an Android boot image. The stock ABL then keeps its tamper-fuse calls (D63), and U-Boot sets the kernel cmdline. Open design items: the partition that holds U-Boot (the stock ABL loads a kernel only from boot_a/_b or recovery_a/_b; C_boot_chain.tsv Q1.14; P2_chips_abl_userspace.tsv row 42), A/B OTA with update_engine, and AVB. A design study compares this option with the custom ABL before any ABL write. U-Boot as a signed ABL replacement does not make the stock tamper-fuse calls (INFERENCE, P2_chips_abl_userspace.tsv row 43), thus it conflicts with D63. |
| D54 study (2026-12-24, not decided) | Study work/boot_stage_study_20261224 (verified V7: 25 CONFIRMED, 3 PARTLY, 3 WRONG; corrections in S1_options.tsv) ranks: (1) stock ABL starts mainline U-Boot from recovery_a, U-Boot loads boot v4, init_boot and vendor_boot with their standard names; later a 4-byte patch of the stock LinuxLoader (PE 0x1a54) makes ABL always take the recovery route; (2) custom CLO ABL (7 commits, +1085/-105 lines, 26 conflict hunks on d109c3f; the full new tree links 5 GUIDs that the GT6 XBL lacks); (3) permanent BCB boot-recovery; (4) U-Boot in boot_a is not possible (AOSP 17 needs the GKI image in boot<slot>); (5) U-Boot or abl2esp as the ABL conflicts with D63. D63 holds in option 1: the stock fuse and keymaster code runs unchanged. Open risks: bootmeth_android accepts only MMC media (UFS needs abootimg + bootm or a U-Boot patch); the stock ABL still decrements the GPT retry count, so the slot needs its successful bit; keymaster receives the root of trust of the U-Boot image (effect on KeyMint UNKNOWN); XBL acceptance of a re-signed ABL is UNKNOWN until D54 step 2. Owner questions: S4_test_plan.tsv and the study report. |

## D55 (owner, 2026-12-23): stock Uconnect update file

| ID | Decision |
|---|---|
| D55 | Stock Uconnect 4C NAV 8.4 (VP4R) update file UCONNECT_UAQ_8.4_QR40.1_MY18-21.zip: its payloads cannot be decrypted, thus only its plaintext manifest is useful. The owner downloaded the zip again on 2026-12-23 and removes it. No project file depends on it. Owner-supplied VP4R material (the VP4R_Update folder and the third-party eMMC image) is permitted input; facts from the third-party image are INFERENCE for the owner's radio. |
| D55 basis | The manifest gives a per-segment IV and a 32-byte field EFWEK (64 hex characters) and a 256-byte field EXTENDEDEFWEK (512 hex characters); both are equal in QR39.6 and QR40.1. The role of these fields is UNKNOWN: the web source that an earlier document cited does not describe a wrapped key (work/audit_20261223/J3_scope_pii_vp4r_manifests.tsv); the manifest has no camera segment (re/hardware_spec/hw_spec.tsv row "stock radio (Uconnect 4C NAV 8.4, VP4R)"). |

## D56 (owner, 2026-12-23): ABL and XBL writes are permitted

| ID | Decision |
|---|---|
| D56 | ABL and XBL writes are permitted. EDL is the restore path: EDL gives a full backup and a restore after a soft brick. Each write needs a confirmation from the owner before it starts. This replaces the rule "never write XBL or ABL" in D51 recovery and D52 recovery. |
| D56 basis | Owner statement 2026-12-23: the access to EDL was the major result of the session of 2026-12-22/23, and it permits ABL and XBL writes. EDL entry (BOOT-M1.8V bridge) and the generic QCM6125 firehose work (D52 recovery, field_20261223_edl_restore/results.tsv). The full backup of LUN 0-5 without userdata is source/firmware/edl_backup_20261223 (MANIFEST.tsv). |
| D56 open | The D54 order stays: abl_b first, slot _a keeps the stock ABL and Android until step 6 passes. The fastboot getvar values "secure: no" and "unlocked: yes" are in source/captures/aucar_runtime/field_20261223_edl_restore/transcript_unit_outputs.log (saved from the session transcript on owner instruction). |

## D57 (owner, 2026-12-23): upstream kernel credit lines in logs

| ID | Decision |
|---|---|
| D57 | Upstream kernel credit lines in saved logs can stay. Examples are the boot messages of pps_core, sdhci and device-mapper. They show author names, e-mail addresses and list addresses from the public Linux source. They are public Linux patch credit, not personal data. The AGENTS.md section 4 name rule applies to other names. |

## D58 (owner, 2026-12-23): raw files in source/legacy_20261209

| ID | Decision |
|---|---|
| D58 | Raw photos and vendor manifests in source/legacy_20261209/ count as evidence. The owner did not decide on the certificate files and the bench logs. The documents in that folder and in re/vendor/canbox_fw/prior_20261209/ (written by earlier AI agents) are leads only; their errata are the J tables (work/audit_20261223/errata_index.tsv). |


## D59-D63 (owner, 2026-12-24): GKI study, partition policy, ABL fuse rule

Study: work/gki_study_20261224/ (tables A, B, C; independent verification V4_verify.tsv: 41 CONFIRMED, 3 PARTLY, 4 WRONG, corrected in the tables).

| ID | Decision |
|---|---|
| D59 | The kernel target is a GKI kernel. Stage 1 test images stay non-GKI (fbcon console). The prior-art research for the GKI path is done (row D59 prior art). The build source of the GKI Image is open (row D59 open). |
| D59 basis | All needed drivers build as vendor modules on gki_defconfig with patches 0001-0012, and vmlinux exports equal plain GKI (A_gki_build.tsv, V4 A:129). GKI-only limits: no VT/fbcon, no simpledrm (A_gki_build.tsv HARD rows). 8 imports (7 different symbols) of 6 modules are not in the GKI KMI lists (A_kmi_symbols.tsv). |
| D59 prior art (2026-12-24) | Qualcomm publishes a QCM6125 GKI android13-5.15 release: CodeLinaro LA.VENDOR.13.2.5.r1-07500-QCM6125.QSSI15.0 (manifest d03b9e4bda47; kernel tag AU_LINUX_KERNEL.PLATFORM.2.0.R23.00.00.00.044.040 = msm-5.15 15768568b6f1 with build.config.msm.trinket; device/qcom/trinket 0e0d9371e828). Its trinket vendor modules (audio-kernel, video-driver, graphics-kernel, dataipa, camera-kernel, securemsm-kernel) and the msm-5.15 interconnect provider trinket.c use downstream 5.15 APIs. They are register, ID and clock data for the 6.18 upstream-style drivers, not loadable modules (INFERENCE). Tables: work/prior_art_20261224/P1_soc_kernel.tsv, P2_chips_abl_userspace.tsv; verification V5_verify.tsv (52 CONFIRMED, 10 PARTLY, 0 WRONG; corrections applied). |
| D59 gaps (2026-12-24) | No public work covers: the sm6125 interconnect provider (vendor data only), a venus sm6125 entry (AR50 core), the sm6125 audio DT and sound card, PM6125 LPG data for leds-qcom-lpg, the CAN-box Vehicle HAL and an AOSP device tree for sm6115 or sm6125 on an upstream kernel (P1, P2). No other SC138/QCM6125 head unit has public kernel source (P2). |
| D59 open | Build source of the GKI Image: (a) built by the project from ACK with an extended symbol list (recommended, because 8 imports (7 different symbols) of 6 modules are not in the GKI KMI lists, A_kmi_symbols.tsv), or (b) the Google prebuilt GKI Image, which needs changes to zxw-io, pr2000 and lt8918 and to the imports of the upstream camss and pm8008 modules. DECIDED 2026-12-24 (row D59 build source). |
| D59 build source (owner, 2026-12-24) | The project builds the GKI Image itself from ACK android17-6.18 with gki_defconfig and an extended symbol list that adds the symbols its vendor modules need (now: 8 imports, 7 different symbols, 6 modules; A_kmi_symbols.tsv). The Google prebuilt GKI Image is not used. The vmlinux code stays plain GKI: no patch changes code that gki_defconfig builds into vmlinux. |
| D60 | Partition policy: EDL is the only limit. Partitions can be removed, changed, moved or added, if the change cannot stop the PBL EDL path or hard-brick the unit. privdata1 and privdata2 can move and be written again from source/firmware/edl_backup_20261223. Off-limits: QFPROM fuses, RPMB, UFS provisioning, and any change that can stop EDL entry (C_partition_policy.tsv). |
| D61 | A read-only firehose getstorageinfo read is permitted when the unit is on the bench. |
| D62 | A removal test of mdtp_b, dip, limits, spunvm, toolsfv, catefv, catecontentfv and cateloader is permitted, with EDL ready. Only mdtp has _a and _b; the other partitions have no slot. CAUTION: xbl_a holds the type GUID of cateloader (work/gki_study_20261224/C_partition_policy.tsv row 69): remove cateloader last, as a separate step. mdtpsecapp is not in the list. A re-signed XBL test is not done now. |
| D63 | A custom ABL must make the stock TZ tamper-fuse calls (TZ_HLOS_IMG_TAMPER_FUSE and TZ_HLOS_TAMPER_NOTIFY_FUSE in KeyMasterSetRotAndBootState, work/work_abl/ll_strings.tsv rows 244-245) exactly as the stock ABL does. Basis: it is UNKNOWN if the calls blow QFPROM bits, and EDL cannot restore fuses (C_partition_policy.tsv). |

## D64 (owner, 2026-12-24): scope of the PII rule

| ID | Decision |
|---|---|
| D64 | The PII rule applies to the owner only, until the owner decides otherwise. Protect the owner's personal data: the owner's name, account name, e-mail address, home location and GPS data, the owner's public IP addresses and the owner's Wi-Fi BSSIDs and SSIDs (D48 redactions of the owner's captures stay). Names, e-mail addresses, handles and credits of other people that come from a source (code, commits, patches, mailing lists, licences, documents, web pages, public software logs) stay exactly as the source gives them. Removing them discredits their authors and is forbidden (refined in row D64 scope). This replaces the person-name part of AGENTS.md section 4 and extends D57 to all sources. |
| D64 scope (owner, 2026-12-24) | Data from the owner's devices and logs that can lead back to the owner or to persons that the owner knows stays secret and is redacted: the owner's identity and location, and the contacts, names, phone numbers, e-mail addresses, device addresses (for example paired phones) and accounts of those persons in the captures, backups and logs of the owner's devices. Data gathered from online sources (the internet) is already public: it stays exactly as the source gives it. |
| D64 effect | The redaction of 2026-12-24 in work/prior_art_20261224/P1_logs, P2_logs, V5_logs and work/gki_study_20261224/V6_logs (commit 93e7a47, rows R-PII and R01) is wrong. The logs are made again from their sources with the names and e-mail addresses as the sources give them. |

## D65 (owner, 2026-12-24): use of external sources

| ID | Decision |
|---|---|
| D65 | The project uses external sources to raise the chance of success of the kernel, the AOSP/AAOS build and their functions: upstream Linux and linux-next, mailing lists, Qualcomm CodeLinaro releases (for example the QCM6125 GKI release LA.VENDOR.13.2.5.r1-07500-QCM6125.QSSI15.0), community trees (for example sm61x5), AOSP device trees (for example device/linaro/dragonboard), Mesa, U-Boot, vendor documents and datasheets. Before new code or new reverse engineering, search these sources and reuse or port what exists. Keep each licence and the author credits (D64). |
| D65 rules | External sources are full inputs for design, code, register and ID data, and test methods (AGENTS.md sections 2 and 3). Cite each source with URL, branch or tag and commit. For a fact about the hardware of this unit, the unit evidence decides when it conflicts with an external source, and the conflict is recorded. This replaces the rule that web and vendor sources are short cited facts only. |

