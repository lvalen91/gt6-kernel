#!/bin/bash
# Verifier copy of fix-harness/qemu/run_qemu.sh. Same QEMU command line and same kernel Image
# (build-fix/sim, read only). Outputs go only to ~/kernel/review/build-verify2/q.
# usage: vrunq.sh <test> <dtb variant> [extra kernel args]
Q=$HOME/kernel/review/build-verify2/q; B=$HOME/kernel/review/build-fix/sim; SH=$Q/share
T=$1; V=$2; shift 2
ZXW='zxw.config_addr=[zxw_Config]@lt6911_hdmi_mode=0@FrameRate=60@EDPDriveStrength=4@NDebug=1@ScreenBitDepth=0@PanelType=0@TW8836_YUV_TYPE=@ScreenHeight=1080@BootAnimation=0@isLandScreen=0@ScreenFreq=0@use_tw8836=0@ScreenChip=0@BackCarType=0@CameraConfig=0@ScreenWidth=1920@TouchType=1@use_8836_cvbs=1@ScreenOrigin=0@CameraChannel=4@'
APPEND="console=ttyAMA0 loglevel=7 gt6test=$T kasan_multi_shot kasan.fault=report panic_on_warn=0 no_hash_pointers $ZXW $*"
mkdir -p $Q/logs
timeout 1500 qemu-system-aarch64 -M virt -cpu cortex-a57 -smp 4 -m 3072 -accel tcg,thread=multi \
  -nographic -no-reboot -kernel $B/arch/arm64/boot/Image -initrd $Q/initramfs.cpio.gz \
  -dtb $Q/dtb/virt_$V.dtb -append "$APPEND" \
  -device virtio-9p-pci,fsdev=f0,mount_tag=share -fsdev local,id=f0,path=$SH,security_model=none \
  -device virtio-9p-pci,fsdev=f1,mount_tag=hostroot -fsdev local,id=f1,path=/,security_model=none,readonly=on \
  > $Q/logs/console_$T.log 2>&1
rc=$?
echo "TEST $T qemu exit $rc"
echo "TEST $T sanitizer/warn count: $(grep -c 'BUG: KASAN\|UBSAN:\|WARNING:\|possible circular\|BUG: sleeping\|unreferenced object\|Kernel panic\|ODEBUG\|Oops\|lockdep' $Q/logs/console_$T.log)"
grep '^RESULT' $Q/share/results/$T.out
exit $rc
