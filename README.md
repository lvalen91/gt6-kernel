<!-- tags: readme -->
# GT6-Kernel

Linux 6.18 port for the AuCAR GT6-CAR head unit (Fibocom SC138 module, Qualcomm QCM6125 / SM6125, "QCM_NICOBAR", msm-id 0x1d3, board-id 0x22).

The unit is installed in a 2020 Jeep Gladiator (JT), in place of the stock Uconnect 4C NAV 8.4 radio (re/hardware_spec/vehicle_buildsheet.tsv). The stock unit runs kernel 4.14.190-perf #54 with Android 13 (QSSI system) and an Android 11 vendor stack. This project replaces the kernel with ACK android17-6.18 (6.18.39, non-GKI). The boot image uses header v2 (decision D24).

## Status

| Part | State |
|---|---|
| Stock firmware and platform RE (steps 1-8) | Done and verified |
| Drivers (patches 0001-0006) | Static analysis and QEMU simulation are done, and the review fixes are applied. Not tested on the unit |
| Board DTS and minimal recovery_a test image A (patches 0007-0010) | Tested on the unit 2026-12-22: Linux 6.18 boots, fbcon shows text, init runs. T7 FAILED: recovery loop from the misc BCB (D51) |
| Test image 2 (patches 0011, 0012; boot/net_thermal_recovery_a/) | tsens, thermal zones and cpufreq-hw; USB gadget (ACM shell + NCM network); misc BCB clear (D49, D52). Not tested on the unit |
| Interconnect, remoteprocs, audio, GPU, WLAN | Not in the images yet. Specs for several of them are in re/platform/ |
| Vehicle CAN database (re/can/) | Two DBC files (CAN IHS and CAN C) built from a third-party VP4R radio image and the owner CAN logs. The VP4R data is INFERENCE for this vehicle. Loads with cantools strict mode |
| Stock Android access | Since 2026-12-23: adb over the direct SoC USB (vendor init patch, D53); TWRP v5 in both recovery slots; EDL backup of LUN 0-5 (local only) |
| GKI study (work/gki_study_20261224/) | All needed drivers build as GKI vendor modules with patches 0001-0012; GKI limits: no fbcon, no simpledrm; stock firmware protocols against upstream drivers; boot chain and partition policy. Independently verified (V4). Decisions D59-D63 |
| Prior art (work/prior_art_20261224/) | Public kernels, vendor GKI sources, board-chip drivers, boot loaders and AOSP userspace that the port can reuse. Independently verified (V5) |
| Fuse guard (D66; work/d66_check/ and work/fuse_guard/) | No fuse-write path in any form: Claude Code PreToolUse hook (owner machine), build check of images, vmlinux and modules (scan_fuse_paths.py, run by make_image.sh), read-only QFPROM driver (patch 0013), EDL wrapper with an allowlist of commands and partitions |
| Audit of 2026-12-23 (work/audit_20261223/) | All files that changed on 2026-12-23 and the kept earlier documents were checked against raw data. The tables A-J list each claim with its verdict; the fix logs list each correction |

## Hardware (runtime evidence)

| Item | Part |
|---|---|
| SoC | QCM6125 / SM6125, 4 + 4 cores, Adreno 610 |
| RAM / storage | 8 GiB; Samsung UFS KM8V9001JM-B813 |
| PMICs | PM6125 (SPMI), PM8008 (I2C0 0x08/0x09) |
| Display | DSI (4 lanes) to LT8911EXB (I2C0 0x29) to an eDP panel, 1920x1080 at 60 Hz |
| Touch | Goodix GT9271 (I2C1 0x14) |
| Video inputs | Techpoint PR2000, Lontium LT8918 (camss and CCI) |
| Audio | WCD937x codec |
| CAN box | STM32F105RBT6 on the YD-603 board (board photo); firmware 603G20240818D (stock Android logcat) |
| USB | One DWC3 controller. Stock: host role to a hub (1a40:0101, FE1.1s). Since 2026-12-23: hub removed, direct host connection, device role (adb, fastboot, EDL) |

The full table with the evidence for each value is in re/hardware_spec/hw_spec.tsv.

## Layout

| Path | Content |
|---|---|
| FACTS.tsv | Register of verified facts. Each row gives the fact, its label, the raw evidence and the check that confirmed it. Start here |
| DECISIONS.md | Owner decisions D25-D68 (D1-D24 in source/project_rules/DECISIONS.md) |
| linux-6.18/ | Kernel patches and their source files, config fragments, binding files |
| linux-6.18/drivers/media/i2c/generator/ | Generator for the PR2000 and LT8918 register tables (from the RE data) |
| boot/minimal_recovery_a/ | Test image A, image build script, test procedure, risks |
| boot/net_thermal_recovery_a/ | Test image 2 (USB gadget ACM + NCM, thermal, misc BCB clear) |
| re/ | Reverse engineering of the stock firmware, kernel, vendor stack and platform |
| re/hardware_spec/ | Hardware specification and the list of conflicts with earlier documents |
| re/can/ | Vehicle CAN database: message and signal tables, DBC files (builder: work/can_db/) |
| re/vendor/canbox_fw/ | Earlier analysis of the CAN-box firmware (leads only) and its errata table |
| work/audit_20261223/ | Audit tables, fix logs and the errata index of 2026-12-23 |
| work/ | Scripts, verifier evidence, review records (work/code_review_20261214/) |
| source/ | Raw inputs: partition backups, OTA files, runtime captures. Only source/project_rules/ and source/tools/ are in the repository (see .gitignore) |

## Patches

Apply the patches in this order on ACK android17-6.18, HEAD 58e1a36b:

| # | File | Content |
|---|---|---|
| 0001 | linux-6.18/0001-drm-bridge-add-lontium-lt8911exb.patch | LT8911EXB MIPI DSI to eDP bridge |
| 0002 | linux-6.18/0002-input-misc-add-zxw-io.patch | zxw-io board I/O and virtual touchscreen |
| 0003 | linux-6.18/0003-media-i2c-add-pr2000-and-lt8918.patch | PR2000 decoder and LT8918 bridge |
| 0004 | linux-6.18/soc_camera/0004-i2c-qcom-cci-add-sm6125.patch | CCI binding for SM6125 |
| 0005 | linux-6.18/soc_camera/0005-media-qcom-camss-add-sm6125.patch | camss support for SM6125 |
| 0006 | linux-6.18/soc_camera/0006-arm64-dts-qcom-sm6125-add-cci-and-camss.patch | CCI and camss nodes in sm6125.dtsi |
| 0007 | linux-6.18/0007-arm64-dts-qcom-sm6125-add-aucar-gt6.patch | Board DTS sm6125-aucar-gt6.dts |
| 0008 | linux-6.18/0008-dt-bindings-vendor-prefixes-add-aucar.patch | "aucar" vendor prefix |
| 0009 | linux-6.18/0009-dt-bindings-arm-qcom-add-aucar-gt6-car.patch | Board binding |
| 0010 | linux-6.18/0010-dt-bindings-watchdog-qcom-wdt-add-sm6125.patch | Watchdog compatible |
| 0011 | linux-6.18/soc_thermal/0011-arm64-dts-qcom-sm6125-add-tsens-cpufreq-thermal.patch | tsens, cpufreq-hw and thermal zones in sm6125.dtsi |
| 0012 | linux-6.18/soc_thermal/0012-dt-bindings-add-sm6125-tsens-cpufreq-hw.patch | tsens and cpufreq-hw compatibles for SM6125 |
| 0013 | linux-6.18/0013-nvmem-qcom-make-the-fuse-driver-read-only.patch | QFPROM nvmem driver without fuse programming: read-only (D66) |

```sh
GT6=~/gt6-copy                   # a copy of this project in the VM
cd ack-6.18                      # clean worktree at 58e1a36b
for p in 0001 0002 0003 soc_camera/0004 soc_camera/0005 soc_camera/0006 \
         0007 0008 0009 0010 soc_thermal/0011 soc_thermal/0012 0013; do
	git apply "$GT6/linux-6.18/$p"-*.patch
done
```

The source files in linux-6.18/ must be equal to the patched tree. After a change, apply all patches on a clean worktree and compare.

## Build

The build runs in the Lima VM gt6-dev (aarch64). The project folder is not mounted in the VM; use `limactl copy`.

```sh
B=~/kernel/build-ack618-gt6min
export KBUILD_BUILD_USER=gt6 KBUILD_BUILD_HOST=build   # neutral banner
export KBUILD_BUILD_TIMESTAMP="Tue Dec 15 00:00:00 UTC 2026"
make O=$B ARCH=arm64 LLVM=1 defconfig
KCONFIG_CONFIG=$B/.config scripts/kconfig/merge_config.sh -m -O $B \
	$B/.config $B/gt6_minimal.fragment
make O=$B ARCH=arm64 LLVM=1 olddefconfig
make O=$B ARCH=arm64 LLVM=1 -j8 Image Image.gz
make O=$B ARCH=arm64 LLVM=1 W=1 CHECK_DTBS=y qcom/sm6125-aucar-gt6.dtb
```

Copy gt6_minimal.fragment into $B first. The static nolibc /init and the initramfs come from boot/minimal_recovery_a/init/build_init.sh. The commands that made the current images are in boot/minimal_recovery_a/build_log.tsv.

- gt6_minimal.fragment: the minimal recovery_a image (no modules, simplefb console, UFS, ramoops).
- gt6_camera.fragment: PR2000 and LT8918 as modules (MEDIA_SUBDRV_AUTOSELECT off).
- gt6_net_thermal.fragment: image 2 (USB gadget, thermal, cpufreq-hw).
- boot/minimal_recovery_a/make_image.sh makes the header v2 images with AOSP mkbootimg. Then it runs the ABL contract checker work/work_abl/abl_contract_check.py. Each image must give 0 FAIL.

Quality checks for each change: W=1 with CONFIG_WERROR=y (gcc and LLVM), sparse (C=2), smatch, checkpatch --strict, dt_binding_check and dtbs_check.

## Unit safety

NOTE (2026-12-23): The owner removed the USB hub IC and connected the SoC USB lines directly to a host. EDL (BOOT and M1.8V pads bridged at power-on), ABL fastboot and adb (stock Android with the vendor init patch, TWRP v5) now work from the host. Before that change the unit had no host USB path (decision D22 note).

- CAUTION: Write test images to recovery_a only. Do not write recovery_b without an owner instruction: it holds TWRP v5 (since 2026-12-23), the known-good recovery. `fastboot boot` (RAM only) works for TWRP but not for the 6.18 images: ABL then applies the stock dtbo_a overlay and stays in fastboot (results.tsv E21). Test 6.18 images from recovery_a.
- CAUTION: ABL and XBL writes are permitted only with a confirmation from the owner before each write; EDL is the restore path (D56).
- CAUTION: A long press of the RST button gives a factory reset (data wipe).
- CAUTION: The unit powers off about 30 min after the last ignition activity. Do an ignition cycle before each partition write. The CAN wake frame 0x122 gave LED activity on the radio, but it is NOT VERIFIED that it keeps the radio powered for more than 30 min (re/hardware_spec/hw_spec.tsv).
- Follow the test procedure of the image under test. For image 2, use boot/net_thermal_recovery_a/test_procedure.tsv.

## Rules

- Kernel code follows Documentation/process/coding-style.rst and checkpatch --strict.
- Documents use ASD-STE100 (Simplified Technical English) for prose only, never for code, pseudo-code or data that a program reads.
- Each claim in a document has evidence: a file:line, a command with its saved output, or a URL.
- Earlier AI documents are leads only. Only raw data (binaries, raw logs and captures, photos, datasheets, owner statements) confirms a claim.
- DECISIONS.md gives the owner decisions D25-D68. Decisions D1-D24 are in source/project_rules/DECISIONS.md.
- The working rules for agents and the session handoff (AGENTS.md, CLAUDE.md, HANDOFF.md) are local files. They are not in the repository.

## Licence

The repository is licensed under GPL-2.0-only (LICENSE, text from the Linux kernel LICENSES/preferred/GPL-2.0). This is the licence of the Linux kernel, and the patches are for the kernel.

- A file with an SPDX-License-Identifier line uses the licence in that line. The drivers use GPL-2.0-only. The device tree bindings use (GPL-2.0-only OR BSD-2-Clause). The board DTS files use BSD-3-Clause, as the upstream Qualcomm DTS files do.
- Vendor firmware, partition images and OTA packages are not in this repository and are not covered by this licence.
- Disassembly, decompiled code and RE tables of the stock firmware are for interoperability research. The rights to the original binaries stay with their owners.
