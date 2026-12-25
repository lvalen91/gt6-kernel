# GT6-CAR (AuCAR) firmware analysis report

Date: 2026-12-13, with corrections of 2026-12-23 (secure boot, host access, USB). Writing standard: ASD-STE100.

## 0. Method and evidence labels

- [STATIC]: the command ran on a raw image in this session. The sources are `partbackup_20261210/*.img` (on-device dd) and `update13-2/img/*.img`.
- [RUNTIME]: a raw command capture in `captures/aucar_runtime/field_20261213_hwscan/hwscan/`. Its provenance is UNVERIFIED. When a [STATIC] check agrees with it, the label is [RUNTIME+STATIC].
- [WEB]: a fetched source. [CALC]: a calculation. INFERENCE: a conclusion, with its basis.
- This report does not use the project documents, `update13-2/extract/*`, `update13-2/fs/*`, or `/Volumes/stuff/cache` as evidence. Many project documents are deleted in the git work tree (`git status`). This analysis did not restore them.
- The original AuCAR `update13-2.zip` / `payload.bin` is not on the searched disks (FAILED search: `find / -xdev` and `find /Volumes/stuff` for `update13*.zip` and `payload.bin`). Thus, it is not possible to verify `update13-2/img/*` against the payload hash. Alternative check: each update image verifies against its AVB descriptors, or it is byte-identical to the on-device dd (section 4).
- `software/ota/update13_EAU/update13_EAU.zip` is NOT the original AuCAR package. Its payload (sha256 agrees with its own FILE_HASH; manifest 33,083 B) is different from the payload in `update13-2/meta` (FILE_SIZE 2,063,372,566; manifest 127,440 B). abl, xbl, devcfg, dtbo, vendor, product, and system are identical to update13-2.
- In the EAU zip, boot, vbmeta, vbmeta_system, and system_ext are different from update13-2. The EAU boot ramdisk adds `force_debuggable` and `adb_debug.prop`. The EAU system_ext contains the `GT6-NA owner additions` files. The same folder holds the files that make these changes: `scripts/build_boot.sh`, `scripts/avb_resign.py`, and `src/gt6_owner.rc` [STATIC]. INFERENCE: this zip is a local rebuild of update13-2.

## 1. Identity and versions

| Item | Value | Label |
|---|---|---|
| SoC | Qualcomm QCM6125 ("QCM_NICOBAR", IoT variant of the SM6125/"trinket" family), msm-id 0x1d3 (467) | [RUNTIME] soc0 chip_name; [STATIC] DTB qcom,msm-id <0x1d3 ...> |
| Module | Fibocom SC138 smart module (QCM6125). Vendor build product is `sc138`. The ABL build path is `Port_SC13X-Android13/qcm6125-android`. | [STATIC] ABL strings; [WEB https://www.fibocom.com/en/Products/LTE-SC138-W.html] |
| Board DT | "TRINKET IOT IDP Overlay + FIBO SC820 EVK" (dtbo index 2, board-id 0x22) | [STATIC] dtbo; [RUNTIME] ro.boot.dtbo_idx=2, /proc/device-tree/model |
| CPU / GPU | 8 cores, implementer 0x51: 4x part 0x801 (max 1.8048 GHz), 4x part 0x800 (max 2.016 GHz); Adreno 610v1 | [RUNTIME] |
| RAM / storage | 7.5 GiB MemTotal; Samsung UFS uMCP KM8V9001JM-B813, LUN sda = 120,217,600 KiB | [RUNTIME] |
| Kernel (boot_a = boot_b = update) | `4.14.190-perf #54 SMP PREEMPT Tue Jan 13 17:26:28 CST 2026`, clang 10.0.7, sha256 c9575f15... | [STATIC] |
| Kernel (recovery_a = recovery_b in the backup) | `4.14.190-perf #13 SMP PREEMPT Tue Jul 30 15:31:20 CST 2024` | [STATIC] |
| Boot image format | Header v2, page 4096, DTB in the boot image (944,778 B, 5 DTBs), os_version 11.0.0, patch 2021-09 | [STATIC] unpack_bootimg |
| system / system_ext | QSSI Android 13 (SDK 33), TKQ1.220807.001, built 2026-01-22, display id GT6-EAU-T16.00.050, security patch 2022-08-05 | [STATIC] build.prop |
| product | QSSI Android 13, built 2025-04-14 | [STATIC] vbmeta_system props; [RUNTIME] |
| vendor | Android 11 (SDK 30), `qti/sc138/sc138:11/RKQ1.211001.001`, built 2025-04-14, security patch 2021-09-05, VINTF target-level 5, VNDK 30 | [STATIC] vendor build.prop, manifest.xml |
| Qualcomm meta build | QCM6125.LA.2.0-00011-STD.PROD-2 (2024-07-23); apps LA.UM.9.11.1.r1-00700-QCM6125.0-1 | [RUNTIME+STATIC] modem_a verinfo/ver_info.txt |
| Firmware | BOOT.XF.4.0-00228, TZ.XF.5.1.1.2-00060, RPM.BF.1.10-00171, MPSS.AT.4.3.1-00417 (Fibocom), ADSP.VT.5.4-00305, CDSP.VT.2.4-00183, VIDEO.VE.5.4-00041, WLAN.HL.3.0.2-00854, BTFM.CHE.2.1.4-00589 | [RUNTIME+STATIC] |
| OTA | AB payload v2, post-build `SM6125/GT6-CAR/GT6-CAR:13/TKQ1.220807.001/eng.ubuntu.20260122.091410:userdebug`. Payload partitions: abl, boot, devcfg, dtbo, product, system, system_ext, vbmeta, vbmeta_system, vendor, xbl | [STATIC] META-INF/com/android/metadata |
| Runtime fingerprint | `ro.build.fingerprint` shows a spoofed value, `google/crosshatch/crosshatch:13/...` | [RUNTIME] |

## 2. Software stack structure

1. PBL (ROM) -> XBL (`xbl_a/b`, `xbl_config`) -> TZ / hyp / rpm / devcfg -> ABL (`abl_a/b`, LinuxLoader.efi, EDK2 DEBUG_CLANG35 build).
2. ABL selects a DTB from the boot image by msm-id/board-id. It applies the DTBO entry from `dtbo_a/b`. It verifies AVB. It boots the kernel with header v2.
3. Kernel 4.14.190 (CAF msm-4.14, non-GKI, monolithic plus 48 vendor .ko files in `/vendor/lib/modules`). The kernel contains these vendor-specific drivers as built-in code: `lht,lt8911`, `zxw,pr2000`, `zxw,xs9922b`, `zxw,lt8918`, `zxw,lt9211c(_csi)`, `zxw,zxw_io`, `zxw,gm8775`, `zxw,lt8912b`, `zxw,it6251`, `zxw,icn6202` [STATIC kernel strings].
4. First-stage ramdisk in `boot` (no vendor_boot or init_boot partition) -> dynamic partitions in `super`.
5. Treble split: Android 13 QSSI framework (system, system_ext, product) on an Android 11 vendor (HIDL HALs, VNDK 30).
6. Framework type: handheld Android 13 with an AuCAR "zxw" app layer. It is not AAOS. No `android.hardware.type.automotive` feature file exists. The vendor manifest declares no `android.hardware.automotive.*` HAL [STATIC grep of vendor/system; absence search exit codes: grep returned no match].

## 3. Partition layout

The UFS LUNs are sda-sdf [RUNTIME]. The on-device backup script wrote `MANIFEST.tsv`. The LUN of each partition comes from this file. The provenance of `MANIFEST.tsv` is UNVERIFIED. The partition names and sizes agree with the backup files [STATIC].

| LUN | Content |
|---|---|
| sda | ssd, persist, misc, keystore, frp, super (6 GiB), recovery_a/b (96 MiB each), vbmeta_system_a/b, metadata, privdata1/2, userdata (no dump) |
| sdb / sdc | xbl_a + xbl_config_a / xbl_b + xbl_config_b |
| sdd | ALIGN_TO_128K_1, cdt, ddr |
| sde | rpm, tz, hyp, modem, bluetooth, mdtpsecapp, mdtp, abl, dsp, keymaster, boot, cmnlib(64), devcfg, qupfw, vbmeta, dtbo, imagefv, uefisecapp (A/B for each), plus devinfo, dip, apdp, spunvm, splash, limits, toolsfv, logfs, cateloader, rawdump, logdump, storsec, multiimg*, uefivarstore, secdata, catefv, catecontentfv |
| sdf | ALIGN_TO_128K_2, modemst1/2, fsg, fsc |

Super (LP metadata v10.2, 3 metadata slots, block 4096, flag VIRTUAL_AB_DEVICE) [STATIC, own parser]:

| Partition | Size (bytes) | FS |
|---|---|---|
| product | 2,325,475,328 | ext4 |
| system | 1,144,471,552 (3 extents) | ext4 |
| system_ext | 589,864,960 | ext4 |
| vendor | 522,919,936 | ext4 |

- Metadata slot 0 (_a) and slot 1 (_b) map to the same extents. This is the state after a merged Virtual A/B update. `/metadata/ota/state` is empty. `/metadata/ota/snapshots/` is empty [STATIC].
- Some `*-cow` entries remain in the LP metadata. The image is a capture from a system that was in operation. Thus, this state is a snapshot, not proof of a stable state.
- No `vendor_boot`, `init_boot`, `vendor_dlkm`, `odm_dlkm`, or `system_dlkm` partition exists.

## 4. Backup compared with update13-2

| Image | Result | Label |
|---|---|---|
| abl, xbl, devcfg, dtbo, vendor, product | Byte-identical (update size prefix) | [STATIC] |
| boot | Same kernel and DTB. The ramdisk is different: the backup adds `force_debuggable`, `adb_debug.prop`, `userdebug_plat_sepolicy.cil` | [STATIC] |
| system | 3 bytes in `/system/bin/init` at file offset 0x119e10 changed from `LDRB w21,[x8,#0x48d]` to `MOV w21,#0`. The code then selects "1" for `ro.debuggable` | [STATIC] objdump |
| system_ext | Added `bin/gt6_ethfallback.sh`, `etc/init/gt6_owner.rc` (adb TCP 5555, static IP 10.77.0.2/24, `seclabel u:r:su:s0`), `etc/permissions/android.hardware.ethernet.xml` | [STATIC] |
| vbmeta_a/b | New signature with the AOSP test key; boot descriptor = 37,539,840 B (the modified boot). It verifies boot and dtbo. The recovery descriptor does NOT match recovery_a | [STATIC] avbtool |
| vbmeta_system_b | Verifies the modified system, system_ext, and product hashtrees | [STATIC] avbtool verify_image |
| vbmeta_system_a | Stale: it FAILS on system | [STATIC] |
| vendor hashtree | Root 0c3ff373... matches vbmeta | [CALC] own dm-verity calculation |
| update13-2 images | vbmeta_system verifies system/system_ext/product; vbmeta verifies boot and dtbo | [STATIC] |

Installed build [STATIC]: the owner build `update13_EAU_v4` (`/Volumes/stuff/projects/GT6-Kernel/source/software/ota/update13_EAU_v4/update13_EAU.zip`, sha256 d1e11b4a22c94122...) has a payload with a sha256 that agrees with its FILE_HASH. All 11 images in that payload are byte-identical to the backup: abl, xbl, devcfg, dtbo, boot, vbmeta (vs _a), vbmeta_system (vs _b), and system, system_ext, product, vendor (vs super). The owner selected v4 as the reference variant [VERIFIED-USER 2026-12-13].

INFERENCE: the backup unit runs the v4 build. This build is update13-2 plus local owner modifications (adb root, debug init, ethernet fallback). Basis: equal build incremental `eng.ubuntu.20260122.091410` and the exact file differences above. The active slot is _b ([RUNTIME] ro.boot.slot_suffix=_b; [STATIC] only vbmeta_system_b agrees with the data).

## 5. Security state and custom software support

| Item | Finding | Label |
|---|---|---|
| Bootloader lock | devinfo: is_unlocked=1, is_unlock_critical=1 | [STATIC] devinfo bytes 13-14; [RUNTIME] ro.boot.flash.locked=0, verifiedbootstate=orange |
| AVB keys | vbmeta = AOSP `testkey_rsa4096` (sha1 2597c218...). vbmeta_system = AOSP `testkey_rsa2048` (sha1 cdbb7717...) | [STATIC] + [WEB android.googlesource.com/platform/external/avb] |
| Boot chain signing | XBL and devcfg: root "Generated Test Root CA", OU "General Use Test Key (for testing only)". ABL: root "QCT Root CA 1", OU "General Use Test Key (for testing 13 only)" | [STATIC] DER scan; independent verifier with openssl |
| OTA signing | The otacert in the update13-2 metadata and in the EAU zip is CN=Android, Mountain View, sha256 A4:0D:A8:0A:...:F5:DC. This is equal to `otatools/keys/testkey.x509.pem` on this host (AOSP default testkey; provenance of the local copy is UNVERIFIED) | [STATIC] openssl |
| Secure boot fuse | PK_HASH d40eee56... (it is the Qualcomm test root secboot_sha2_pss_subca2 of bkerler/edl, for which edl prints "Possibly unfused device detected" (FACTS.tsv F012; work/fuse_study_20261224/V8_verify.tsv claim 4). It equals no root-cert hash of the ABL, XBL or firehose chains (re/firmware/abl_boot/custom_abl_study.tsv)), OEM_ID 0x0000, MSM_ID 0x001750e1. The PBL accepts a generic QCM6125 firehose signed with the test key. ABL fastboot reports "secure: no". No QFPROM read (the loader has no peek) | [RUNTIME 2026-12-23] EDL Sahara and firehose; fastboot getvar |
| Kernel modules | CONFIG_MODULE_SIG_FORCE=y with a per-build key. A new out-of-tree .ko does not load into kernel #54 | [STATIC] ikconfig |
| Build type | userdebug; ABL is a DEBUG build with `fastboot oem` commands and `flashing unlock` | [STATIC] |
| Host access | Before 2026-12-23: none (the only SoC USB went to a hub). After the hub removal and a direct USB tap: EDL 05c6:9008 (BOOT and M1.8V pads bridged), ABL fastboot 18d1:d00d (unlocked yes, secure no), adb in stock Android (vendor init patched to the peripheral role, vbmeta_a hashtree disabled) and in TWRP v5 | [RUNTIME 2026-12-23] source/captures/aucar_runtime/field_20261223_edl_restore/results.tsv |

Conclusion: the AVB level supports custom software. The device is unlocked. Both AVB keys are public test keys. Thus, you can sign and boot custom boot, dtbo, recovery, vendor, and system images (orange state). NOTE: recovery_a/b and vbmeta do not agree (section 4).

## 6. Hardware map (runtime, with DT/kernel cross-check)

| Function | Part / driver | Label |
|---|---|---|
| Display | DSI-1 1920x1080@60 -> Lontium LT8911EXB (DSI to eDP) at I2C 0-0029, driver `lt8911exb` | [RUNTIME] + [STATIC] kernel `lht,lt8911` |
| Other bridges in DT (no driver bound) | lt6911 0-002b, gm8775 0-002c, lt9211c 0-002d, lt8912b 0-0048 | [RUNTIME] |
| Touch | Goodix gt9xx 1-0014, FocalTech fts 1-0038 | [RUNTIME] |
| Camera / video in | Platform devices zxw_pr2000, zxw_xs9922b, lt8918, lt9211c_csi; legacy msm-cam V4L2 (CCI, CSIPHY, CSID, VFE, ISPIF) | [RUNTIME] |
| I2C PMIC | qcom,i2c-pmic at 0-0008/0-0009 (part not identified) | [RUNTIME] |
| PMIC | PM6125 on SPMI | [RUNTIME] |
| Audio | trinket-idp-snd-card, bolero (rx/tx/va/wsa macros), WCD937x modules | [RUNTIME] + [STATIC] .ko list |
| WLAN / BT | qca_cld3_wlan.ko 5.2.022.9L over ICNSS (integrated WCN3990-class); BTFM CHE 2.1.4 | [STATIC] + [RUNTIME] |
| USB | DWC3, role set by software (sysfs ssusb/mode). Stock vendor init writes host; since 2026-12-23 the patched vendor_a init writes peripheral. Stock chain: USB 2.0 hub 1a40:0101 (FE1.1s), Realtek RTL8153 (r8152), Unwired Technology hubs 2996:0134/0135 with Host-to-Host bridges 2996:0105. The hub was removed on 2026-12-23; the port now runs in the device role | [RUNTIME] |
| UARTs | ttyHS0 4c90000, ttyHS1 4c80000, ttyHS2 4a80000 (msm_geni_serial) | [RUNTIME] |
| Remote processors | modem, adsp, cdsp, ipa_fws, venus, a610_zap: ONLINE | [RUNTIME] |

## 7. Android Common Kernel 6.18 feasibility

### 7.1 What upstream provides (checked in source)

Source: `kernel/common` branch `android17-6.18` (head 58e1a36b, SUBLEVEL 6.18.39), fetched from android.googlesource.com [WEB].

| Block | State in android17-6.18 | Evidence |
|---|---|---|
| SoC dtsi | `sm6125.dtsi` present: RPM/rpmpd, TLMM, SDHCI, UFS + QMP PHY, GPI DMA, QUP, DWC3, MDSS/DPU/DSI + 14nm PHY, dispcc, SMMU, SPMI | [WEB] file fetched; grep |
| DPU catalog | `dpu_5_4_sm6125.h` present | [WEB] |
| GPU (A610) | A catalog entry exists. Its comment says "this matching table is only valid for bengal". sm6125.dtsi has no GPU node | [WEB] a6xx_catalog.c lines 692-697 |
| Remoteproc PAS | Only `sm6115-*-pas`; no sm6125 entry | [WEB] qcom_q6v5_pas.c 1496-1498 |
| Thermal, cpufreq, interconnect, audio (LPASS), camera (CAMSS), WLAN, BT, venus | No node in sm6125.dtsi (grep count 0) | [WEB] |
| LT8911EXB, PR2000, XS9922B, LT8918, zxw_io | No upstream driver | [WEB] research agent (no file at drivers/gpu/drm/bridge/lontium-lt8911exb.c) |

### 7.2 Boot constraints from this firmware

- ABL contains vendor_boot (header v3, magic VNDRBOOT) code. No vendor_boot partition exists. INFERENCE: header v2 with the DTB in the boot image is the usable path without a GPT change [STATIC ABL strings + partition list].
- ABL selects the DTB by qcom,msm-id/board-id. A new DTB needs `qcom,msm-id = <0x1d3 0x10000>` (or a match that the ABL accepts) and `qcom,board-id`. The DTBO overlay targets downstream labels (`mdss_mdp`, `soc`, `tlmm`, `pm6125_gpios`, ...). It does not apply to an upstream DTB. A 6.18 boot needs an empty or erased dtbo, or a new dtbo for the new DTB [STATIC ABL strings "Couldn't find the suitable DTB!", "Error: Dtb overlay failed"].
- The recovery slot uses the same header v2 path. It is a safe test target.

### 7.3 Userspace constraints

- The vendor manifest is target-level 5. In this system, `compatibility_matrix.5.xml` lists kernels 4.14.180, 4.19.110, 5.4.61 only. No matrix lists 6.x [STATIC].
- The Android 11 vendor HALs use downstream interfaces: KGSL (`CONFIG_QCOM_KGSL`), SDE display, msm-cam, ICNSS/cld3, Q6 ASoC. android17-6.18 does not supply these interfaces. INFERENCE: a 6.18 kernel needs a new vendor stack (for example, an Android 17 build with Mesa/freedreno or an out-of-tree KGSL, and new HALs). It cannot reuse this vendor partition.
- Android 17 lists android17-6.18 as a supported kernel [WEB https://source.android.com/docs/core/architecture/kernel/android-common].

### 7.4 Is this collection sufficient?

| Need | In the collection? |
|---|---|
| Exact SoC, board IDs, memory map, pinmux, regulators, panel timing, I2C map | YES: boot DTB, dtbo, devcfg, runtime scan |
| Full kernel configuration | YES: embedded IKCONFIG |
| Kernel symbols for reverse engineering | YES: CONFIG_KALLSYMS_ALL=y in the Image |
| Signed remote-processor firmware (modem, adsp, cdsp, venus, a610_zap, wlan, BT) | YES: modem_a, dsp_a, bluetooth_a, vendor/firmware |
| Bootloader behaviour (DTB select, header v2/v3) | YES: ABL binary |
| AVB signing ability | YES: public test keys |
| Source for vendor drivers (lt8911exb, pr2000, xs9922b, lt8918, lt9211c_csi, zxw_io) | NO: binary only. Needs GPL source from AuCAR or reverse engineering |
| Upstream SM6125 GPU, remoteproc, thermal, cpufreq, interconnect, audio, WLAN, camera support | NO: not in android17-6.18 |
| Serial console for early boot debug | UNKNOWN: earlycon is msm_geni_serial at 0x4a90000; physical access NOT VERIFIED |
| GPT tables (primary/backup per LUN) | YES (2026-12-23): source/firmware/edl_backup_20261223 (gpt_main and gpt_backup for LUN 0-5) |
| Secure-boot state | YES (RUNTIME 2026-12-23): PK_HASH d40eee56... (Qualcomm test root, FACTS.tsv F012), OEM_ID 0, generic firehose accepted, fastboot "secure: no". No QFPROM read |

Verdict:
1. The collection is sufficient to diagnose the platform and to define a 6.18 port.
2. A 6.18 kernel can be compiled for this target: the arm64 SoC base (CPU, clocks, pinctrl, UFS, USB, DSI/DPU) is upstream.
3. The collection is NOT sufficient for a feature-complete native 6.18 kernel. GPU, remote processors, audio, WLAN/BT, thermal/cpufreq, camera, and the AuCAR bridge/decoder drivers need new work. Also, the existing Android 11 vendor userspace cannot run on 6.18.

## 8. Independent check

A separate agent checked 12 claims again from raw images with its own parsers. It did not use project documents. Result: 11 CONFIRMED, 1 PARTLY REFUTED (the ABL certificate text). Section 5 now shows the correct text. Extra details from the verifier: LP metadata slot 2 is a stale factory layout. The recovery AVB footer uses algorithm NONE with an original size of 44,965,888 B.

## 9. Data that closes the gaps

1. GPL kernel source for `4.14.190-perf #54` from AuCAR or Fibocom (SC138 BSP). The local tree `/Volumes/stuff/tools/src/msm-4.14` is CAF 4.14.190 (HEAD 317b03c3, 2021-01-03, no git remote, modified work tree). A grep for `zxw,pr2000`, `zxw,xs9922b`, `lht,lt8911`, `zxw,zxw_io`, and `zxw,lt8918` in its .c/.dts/.dtsi files returned no match. Thus, it does not contain the AuCAR drivers.
2. GPT dumps of sda-sdf: DONE 2026-12-23 (source/firmware/edl_backup_20261223, gpt_main and gpt_backup per LUN).
3. A UART capture of ABL and early kernel output.
4. The original AuCAR `update13-2.zip` (payload FILE_HASH `3iOg6vMoFREFQrDV8wwXC7lhfGFN77OxBzaLexxZRKQ=`), to verify the `update13-2/img/` files against payload.bin.
