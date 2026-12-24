<!-- tags: rules, repo, pii, kernel, recovery -->
# Owner decisions (GT6-NA project)

Date of each decision: 2026-12-12, unless stated. A later decision replaces an earlier one where stated.

Scope: the repository, sync and archive rows (D1-D5, D11, D13-D20 and the "-" rows) apply to the old gt6-na repository. For GT6-Kernel, D42 and D43 in DECISIONS.md apply. No rows exist for D6 (replaced by D21), D12 (replaced by D19), D8 and D9 (content UNKNOWN; not in the moved file).

## Repository

| # | Decision |
|---|---|
| D18 | Remote: github.com/lvalen91/gt6-na, branch main. Base: initial commit 75e3e4c9 (LICENSE GPL-3.0, README.md). Pushed 2026-12-12 on owner instruction: 4 commits, main = ac82f23 (record: `GT6_underscore_folders_20261212.tar.gz: _local/push_record_20261212.txt`, local only). The remote uses SHA-256 object IDs. UPDATED 2026-12-24: origin/main of gt6-na is e9b0ebd (5 commits after 75e3e4c). The archive GT6_underscore_folders_20261212.tar.gz is not found on /Volumes/stuff or in the home folder. |
| D19 | The repository gt6-na is PUBLIC. (Replaces D12 "private first".) UPDATED 2026-12-24: gt6-na is PRIVATE (gh repo view). Its history holds partition images that D43 forbids to publish (persist, keystore, modemst1/2, devinfo and others). Keep it private. |
| D11, D13 | This folder is the working directory and the git work tree. gh syncs it. .gitignore decides which files sync. All other files stay local. UPDATED 2026-12-14: the owner does not sync this folder to GitHub any more; the kernel work is in GT6-Kernel (D34). |
| D15 | Gladiator file: .txt changed to docs/Gladiator_AuCar_GT6_Research_and_Tasks.md. |
| D14 | hardware/re_hw_support/live/dt_live/fs is kept as one tar file with its sha256. The folder stays local. |
| - | CLAUDE.md, AGENTS.md, DECISIONS.md stay local (.gitignore). UPDATED 2026-12-15: in GT6-Kernel, DECISIONS.md and this file are in the public repository; AGENTS.md, CLAUDE.md and HANDOFF.md stay local (D42). |

## Content: sync or keep local

| # | Decision |
|---|---|
| D1 | Sync the vendor binaries (APKs, camera libraries, .so files, vmlinux ELF, TWRP prebuilt Image). |
| D2 | Sync the decompiles of vendor firmware. |
| D3 | Keep third_party/community_ref/ local. Keep the source URLs and hashes. |
| D4 | Sync the GPL and reference sources unchanged, with their licence notices. |
| D5 | Sync *.img files up to 100 MB. |
| D17 | Keep files larger than 100 MB local (GitHub limit). Record name, size, and sha256 in manifests/EXCLUDED_FILES.tsv. |
| - | Keep partition dumps larger than 1 GB local. |
| D20 | Keep all kernel work and all TWRP code. Sync only the last tested-good TWRP image (v4, sha256 ae2290a2…). UPDATED 2026-12-23: the tested-good image is now v5 (twrp_gt6_fromsrc_twrp11_v5_usbdev.img, sha256 7aa19d9e…; adb over the direct USB). TWRP v1, v2, v3 and the graft images are in `GT6_underscore_folders_20261212.tar.gz: _local/superseded/` (local only; source/legacy_20261209/manifests/SUPERSEDED.tsv; the archive is not found on 2026-12-24). |
| - | Keep old/, .venv, PROJECT_TREE.txt, and GT6_underscore_folders_20261212.tar.gz local. The archive is not found on 2026-12-24 (search of /Volumes/stuff and the home folder). |

## PII

| # | Decision |
|---|---|
| PII | Replace GPS data, person names, public IP addresses, Wi-Fi BSSIDs and SSIDs, MAC addresses of other devices, and the login name. Placeholders: source/legacy_20261209/docs/PII.md (local). For source/captures, D48 (DECISIONS.md) adds rules. |
| VIN | Keep characters 1-11. Replace characters 12-17 with X. No full VIN in any file. |
| D21 | The IMEI is not PII for this project. Do not redact it. (Replaces D6.) |
| D7 | Keep the weather city data and settings_state.tgz. UPDATED 2026-12-15: for a publication of source/captures from GT6-Kernel, D48 replaces this: redact all city names and weather city IDs; settings_state.tgz is reviewed under D48. |
| D16 | Sync binary files that contain the IMEI unchanged. |
| D10 | Convert old placeholders to the new ones. [REDACTED-ALT] becomes <GPS-REDACTED>. |
| - | Keep 192.168.x.x addresses, serial numbers, and the unit's own MAC addresses. |
| - | Photos: JPG only, full resolution, orientation applied to the pixels, no metadata. |
| - | The unredacted originals stay in `GT6_underscore_folders_20261212.tar.gz: _local/originals/` (local only). The archive is not found on 2026-12-24. Unredacted GT6-Kernel captures: source/captures_unredacted_2026121*.tar.gz and source/captures_unredacted_20261223*.tar.gz (local only). |

## Open items

| Item | State |
|---|---|
| Kernel for the AAOS 26Q4 build (ACK 6.18 or mainline 7.x) | Decided 2026-12-13: ACK android17-6.18 (D24). Kernel type: GKI (D59, 2026-12-24). |
| Login name in the kernel banner of the 5 mainline binaries (software/mainline/*.img, *.gz) | Decided 2026-12-13: stop tracking the binaries in git (.gitignore); no history rewrite now. The 2 serial logs are redacted. State 2026-12-24: the 5 files are still in gt6-na main e9b0ebd; the .gitignore change is not committed; gt6-na is PRIVATE. GT6-Kernel does not track them. |
| TWRP v5: confirm before a wipe | Design only, not built. NOTE: the installed TWRP v5 (twrp11_v5_usbdev, 7aa19d9e…) is a different build: it adds adb over USB only. TWRP keeps the wipe request as a flag and shows a confirmation page. On cancel, TWRP stays open with adb over TCP 5555. Precondition: a test that a long RST press boots recovery. |
| TWRP as the recovery and install path | Proven: boot from recovery_b, mounts, exFAT USB, "Reboot System", adb TCP 5555, TWRP reboots into fastbootd with the correct command [VERIFIED-USER]; host access to fastboot was not possible until 2026-12-23 (the two USB-A ports did not expose device mode, D22 note); since the hub removal on 2026-12-23 the host reaches fastboot, EDL and adb on the direct USB. UNVERIFIED: install of a dynamic-partition AOSP build from TWRP. Conditions: the known-good TWRP on recovery_b (v5 since 2026-12-23; D22); recovery_a is the test slot; AOSP builds never write recovery_b; test one install first. |
| Commit and push to gt6-na | Done 2026-12-12 (D18). |

## D22: Recovery slot policy (owner, 2026-12-12)

| ID | Decision |
|---|---|
| D22 | recovery_b holds TWRP v4, the known-good recovery environment (sha256 ae2290a2aaa71f1c57d43e8938253cdc772362bb6907f9cab8a7608e6f51f2e3 = software/twrp/out/twrp_gt6_fromsrc_twrp11_v4.img; unit read-back 2026-12-13T02:37Z of the first 50499584 B of /dev/block/sda8 is equal). Do not write recovery_b again until a tested, stable TWRP exists and the owner approves it. recovery_a is the test slot. Write it through adb in Android or TWRP v5, ABL fastboot or EDL (D52, D53). UPDATED 2026-12-23 (owner instruction): recovery_a and recovery_b hold TWRP v5 (sha256 7aa19d9e71899420eaa6adc3d581293dd3c1baa03b8529ebd6c7f8a1ff34acb0). TWRP v4 is not on the unit; it stays in software/twrp/out and in source/firmware/edl_backup_20261223. Do not write recovery_b without an owner instruction. |
| D22 note | The only SoC USB goes to the internal USB hub. USB access to EDL, ABL fastboot, and the bootloader is not possible [VERIFIED-USER, owner 2026-12-12]. SUPERSEDED 2026-12-23: the owner removed the hub IC and connected the SoC D+/D- to a host; EDL, ABL fastboot and adb work (see DECISIONS.md D52 and source/captures/aucar_runtime/field_20261223_edl_restore/results.tsv). |

## D23-D24 (owner, 2026-12-13)

| ID | Decision |
|---|---|
| D23 | Mainline 7.3.8 v2 recovery image (software/mainline/proposed/gt6_recovery_mainline_7.3.8_v2.img, sha256 e957c37d85052d708f3048dd15eeabec0245aa03cda410c678e26523a07326e1) is defective. On the unit (recovery_a, slot _a, 2026-12-13T02:46Z) it did not boot; the ABL entered fastboot [VERIFIED-USER]; slot _a was marked unbootable; the unit returned on slot _b. No further work on v2. recovery_a keeps v2 until the owner decides. UPDATED: recovery_a later held image A (gt6min, 2026-12-22) and holds TWRP v5 since 2026-12-23. |
| D24 | Kernel target for the AAOS 26Q4 build: ACK android17-6.18 (non-GKI, header v2 boot image). UPDATED 2026-12-24: D54 sets the long-term boot layout (header v4, init_boot, vendor_boot v4, bootconfig) and D59 sets a GKI kernel. The Stage 1 test images stay non-GKI with header v2. |
| D24 note | adb root access: run `adb root` to restart adbd as root. |
