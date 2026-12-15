<!-- tags: decisions, kernel -->
# Owner decisions (GT6-Kernel project)

This project holds the GT6 kernel work (stock-firmware RE and the Linux 6.18 port). The owner moved it out of GT6_capture_20261209 on 2026-12-14. The owner does not sync that old project to GitHub any more.

Earlier decisions D1-D24 are in source/project_rules/DECISIONS.md. The owner moved that file, AGENTS.md and CLAUDE.md from GT6_capture_20261209 on 2026-12-14. The project rules are in AGENTS.md and CLAUDE.md in this folder. These two files are local; they are not in the public repository (D42). D24 sets the kernel target: ACK android17-6.18 (non-GKI, header v2 boot image).

## D34 (owner, 2026-12-14)

| ID | Decision |
|---|---|
| D34 | All kernel work is in /Volumes/stuff/projects/GT6-Kernel. Move, do not copy. Do not make symlinks. This project must contain all files that the kernel work needs, because the owner will delete GT6_capture_20261209. Do not commit or push without an owner instruction. |

## D25-D33: 6.18 port policy (owner, 2026-12-14)

The owner approved these proposals. The source analysis is in re/platform/ and linux-6.18/.

| ID | Decision |
|---|---|
| D25 | Do not port the stock TSENS monitor trips at 125 °C. Upstream tsens limits trips to 120000 mC (tsens-v2.c:58). |
| D26 | Map the stock "isolate CPU" cooling maps at 120 °C to cooling state 7 (lowest frequency). 6.18 has no isolation state. |
| D27 | Do not port the stock "-lowf" (5 °C floor) thermal zones at this time. 6.18 has no low_limits_floor governor. |
| D28 | Do not add an LMh node or cpufreq-hw interrupts. SPI 37 is a shared interrupt. Upstream does not request it as shared. |
| D29 | Camera flash thermistor (PM6125 ADC channel 0x52): no critical trip. The channel reads about 119.5 °C at runtime (probably, no thermistor is installed). |
| D30 | APSS watchdog: timeout-sec = <15> (stock bark 15 s). |
| D31 | Backlight: give the pwm-backlight DT node a name that keeps the sysfs path /sys/class/backlight/panel0-backlight. |
| D32 | PR2000 camss endpoint: 2 data lanes (CVBS and 720p). Do not offer the 1080p AHD modes. |
| D33 | pr2000.c: CVBS/SD modes use field output (V4L2_FIELD_ALTERNATE, 720x240 NTSC / 720x288 PAL). Runtime evidence: linux-6.18/drivers/media/i2c/runtime_crosscheck.tsv. |

## D35-D37: remote processors (owner, 2026-12-14)

The owner selected option A for D35. The owner told Claude to make the decisions D36 and D37 from the evidence. Source analysis: re/platform/08_remoteprocs/.

| ID | Decision |
|---|---|
| D35 | Add the compatibles "qcom,sm6125-adsp-pas", "qcom,sm6125-cdsp-pas" and "qcom,sm6125-mpss-pas" with a "cx" proxy power domain. Stock votes VDD_CX for all three subsystems. |
| D36 | rmtfs: reserved-memory node "qcom,rmtfs-mem", reg = <0x0 0x5d000000 0x0 0x202000>, no-map, qcom,client-id = <1>, qcom,vmid = <QCOM_SCM_VMID_MSS_MSA>, qcom,use-guard-pages. |
| D36 basis | The range is in a stock memory hole after dfps_data (end 0x5d000000) and before qseecom (0x5e400000). The runtime iomem shows the range as System RAM. The large hole after gpu_mem (0x57117000-0x5c000000) stays in one piece. The size gives 2 MiB of usable memory after the guard pages, as in stock. The VMIDs are the same as in stock (HLOS and MSS_MSA, no NAV). |
| D36 risk | It is UNKNOWN if the modem or TZ limits the rmtfs address. If the modem does not accept the address, use 0x57117000 as the alternative base. |
| D37 | Firmware path: qcom/sm6125/AuCAR/GT6-CAR/<name>.mbn for adsp, cdsp, modem, a610_zap and venus. Make each .mbn from the stock split .mdt/.bNN files with pil-squasher. |
| D37 basis | The path uses the upstream form qcom/<soc>/<vendor>/<device>/ (for example qcom/sm6115/Fxtec/QX1050/). A squashed .mbn keeps the signed hash segment. The upstream mdt_loader also accepts the split .mdt files as an alternative. The modem loads wlanmdsp.mbn, thus Linux does not need a path for it. |

## D38-D39: debug access and dtbo (owner, 2026-12-14)

| ID | Decision |
|---|---|
| D38 | A UART console is not available [VERIFIED-USER]. The suspected UART pads show 3.3 V. A UART adapter showed no activity, also during a power cycle. |
| D38 evidence | The stock DT enables the console UART qupv3_se4_2uart at 0x4a90000 on TLMM gpio16/gpio17 (function qup04) (re/inputs/base_dtb0.dts "qupv3_se4_2uart: qcom,qup_uart@0x4a90000"). The stock cmdline has console=ttyMSM0. The runtime tty list has no ttyMSM0 (source/captures/aucar_runtime/field_20261213_hwscan/hwscan/19_tty_serial.txt). INFERENCE: the stock kernel did not register a serial console. It is UNKNOWN if the probed pads connect to gpio16/gpio17. |
| D38 effect | First-boot logs must use other paths: the kernel console on the XBL splash framebuffer (simplefb + fbcon), a pstore/ramoops region that the 6.18 DT adds (stock has no ramoops region and no CONFIG_PSTORE), and network or USB logging after the USB host and the RTL8153 work. |
| D39 | A 6.18 kernel that boots from boot_a (normal boot) uses a custom dtbo_a made for the 6.18 DTB: the base DTB is built with dtc -@, and the overlay entry has /__fixups__ that reference only 6.18 labels and matches board-id 0x22 (subtype 0). Replace dtbo_a only after a 6.18 kernel boots from recovery_a, and only with a dtbo that passes work/work_abl/abl_contract_check.py. Slot _b and dtbo_b stay stock. |
| D39 basis | re/firmware/abl_boot/dtbo_handling.tsv and requirements_for_618.tsv R9, R11, R19. CAUTION: a DTB, DTBO or overlay failure sends ABL to fastboot without a slot mark, and fastboot is not reachable from a host on this unit. |

## D40 (owner, 2026-12-14)

| ID | Decision |
|---|---|
| D40 | The first 6.18 test images (boot/minimal_recovery_a/) do not contain tsens, the thermal zones or cpufreq-hw. These items are IMPORTANT for later testing. Add them in a later image only after a 6.18 kernel boots on the unit. Sources: re/platform/07_thermal_cpufreq/ (verified), decisions D25-D28. |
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

## D48 (owner, 2026-12-15): publication of source/captures

| ID | Decision |
|---|---|
| D48 | For a publication of source/captures: keep the time zone region names and abbreviations; keep the region (state) name in the weather path field; keep android_id (a unit identifier, as D21); keep the Bluetooth module address that the unit sets at boot (set_bt_config SetAddr), because it is the unit's own address (D21); publish the camera images (PNG and raw frames), because their low quality does not show the location. Redact the home city name and weather city ID (all city names and IDs, also the second weather city), the global IPv6 addresses and prefix, the Bluetooth address of the phone (all forms, also "key:lastaddr value:"), the Bluetooth LE local keys and metrics salt, persist.netd.stable_secret, and the Google (Play Store) account identifier. The PII scan is work/pii_captures_20261215/. |
