#!/bin/bash
# TEST ONLY: run one simulation test in QEMU virt (TCG, no KVM in the VM).
# Usage: run_qemu.sh <test name> <dtb variant: nominal|minimal|bad> [extra kernel args]
# The console log goes to ~/kernel/review/qemu/logs/console_<test>.log.
# KVARIANT=perf selects the non-sanitizer kernel (build-sim/perf) and share_perf.
Q=~/kernel/review/qemu; B=~/kernel/review/build-sim; SH=$Q/share
[ "$KVARIANT" = perf ] && { B=~/kernel/review/build-sim/perf; SH=$Q/share_perf; }
T=$1; V=$2; shift 2
ZXW='zxw.config_addr=[zxw_Config]@lt6911_hdmi_mode=0@FrameRate=60@EDPDriveStrength=4@NDebug=1@ScreenBitDepth=0@PanelType=0@TW8836_YUV_TYPE=@ScreenHeight=1080@BootAnimation=0@isLandScreen=0@ScreenFreq=0@use_tw8836=0@ScreenChip=0@BackCarType=0@CameraConfig=0@ScreenWidth=1920@TouchType=1@use_8836_cvbs=1@ScreenOrigin=0@CameraChannel=4@'
[ "$NOZXW" = 1 ] && ZXW=""
APPEND="console=ttyAMA0 loglevel=7 gt6test=$T kasan_multi_shot kasan.fault=report panic_on_warn=0 no_hash_pointers $ZXW $*"
timeout 7200 qemu-system-aarch64 -M virt -cpu cortex-a57 -smp 4 -m 3072 -accel tcg,thread=multi \
  -nographic -no-reboot -kernel $B/arch/arm64/boot/Image -initrd $Q/initramfs.cpio.gz \
  -dtb $Q/dtb/virt_$V.dtb -append "$APPEND" \
  -device virtio-9p-pci,fsdev=f0,mount_tag=share -fsdev local,id=f0,path=$SH,security_model=none \
  -device virtio-9p-pci,fsdev=f1,mount_tag=hostroot -fsdev local,id=f1,path=/,security_model=none,readonly=on \
  > $Q/logs/console_$T.log 2>&1
rc=$?
echo "qemu exit $rc"
grep -c "BUG: KASAN\|UBSAN:\|WARNING:\|possible circular\|BUG: sleeping\|unreferenced object\|Kernel panic\|ODEBUG" $Q/logs/console_$T.log
exit $rc
