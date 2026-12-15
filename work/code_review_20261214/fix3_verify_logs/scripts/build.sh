#!/bin/bash
# usage: build.sh <tc: gcc|llvm>   (run in the VM)
# Config: defconfig + media + the 3 GT6 drivers =y + WERROR. Build lt8918.o and pr2000.o with W=1, 8 jobs.
set -u
TC=$1; W=~/kernel/review/verify4; B=~/kernel/review/build-verify4/$TC-y
L=""; [ "$TC" = llvm ] && L="LLVM=1"
mkdir -p $B; cd $W || exit 1
make O=$B ARCH=arm64 $L defconfig >/dev/null 2>&1 || { echo "defconfig FAILED"; exit 1; }
C="scripts/config --file $B/.config"
$C -e MEDIA_SUPPORT -e MEDIA_CAMERA_SUPPORT -e MEDIA_PLATFORM_SUPPORT -d MEDIA_SUBDRV_AUTOSELECT -e VIDEO_DEV -e VIDEO_CAMERA_SENSOR -e I2C -e GPIOLIB -e PM -e WERROR -e INPUT_MISC -e INPUT_ZXW_IO -e VIDEO_PR2000 -e VIDEO_LT8918
make O=$B ARCH=arm64 $L olddefconfig >/dev/null 2>&1
for s in WERROR VIDEO_PR2000 VIDEO_LT8918 PM PM_SLEEP CC_IS_CLANG CC_IS_GCC; do echo "CFG $TC $s=$($C -s $s)"; done
[ "$TC" = llvm ] && clang --version | head -1 || gcc --version | head -1
make O=$B ARCH=arm64 $L -j8 W=1 drivers/media/i2c/lt8918.o drivers/media/i2c/pr2000.o > $B/build.log 2>&1
rc=$?
echo "BUILD $TC exit=$rc warning_lines=$(grep -c 'warning:' $B/build.log) error_lines=$(grep -c 'error:' $B/build.log)"
grep -A3 'warning:\|error:' $B/build.log | head -20
sha256sum $W/drivers/media/i2c/lt8918.c | sed "s#$HOME#~#"
OC=objcopy; P=""; [ "$TC" = llvm ] && { OC=llvm-objcopy; P=llvm-; }
F=~/kernel/review/build-fix2/$TC-y/drivers/media/i2c/lt8918.o
for o in $B/drivers/media/i2c/lt8918.o $F; do
  for s in .text .rodata .data .init.text .exit.text; do
    $OC -O binary --only-section=$s $o $B/sec.bin 2>/dev/null && echo "SEC $(echo $o | sed "s#$HOME#~#") $s $(stat -c %s $B/sec.bin) $(sha256sum < $B/sec.bin | cut -c1-64)"
  done
done
rm -f $B/sec.bin
X=$B/cmp; rm -rf $X; mkdir -p $X
${P}objcopy --strip-debug $F $X/old.o; ${P}objcopy --strip-debug $B/drivers/media/i2c/lt8918.o $X/new.o
cmp -s $X/old.o $X/new.o && echo "STRIP-DEBUG EQUAL" || echo "STRIP-DEBUG DIFFERENT"
${P}objdump -s $X/old.o | tail -n +3 > $X/old.s; ${P}objdump -s $X/new.o | tail -n +3 > $X/new.s
diff $X/old.s $X/new.s; echo "section content diff exit=$?"
${P}objdump -d -r $X/old.o | tail -n +3 > $X/old.d; ${P}objdump -d -r $X/new.o | tail -n +3 > $X/new.d
diff $X/old.d $X/new.d >/dev/null; echo "disassembly+reloc diff exit=$? lines=$(wc -l < $X/new.d)"
diff <(${P}readelf -sW $X/old.o) <(${P}readelf -sW $X/new.o); echo "symbol diff exit=$?"
diff <(${P}readelf -rW $X/old.o) <(${P}readelf -rW $X/new.o) >/dev/null; echo "reloc diff exit=$?"
echo "section names differing (readelf -SW names+sizes):"; diff <(${P}readelf -SW $F | awk '{print $2,$6}') <(${P}readelf -SW $B/drivers/media/i2c/lt8918.o | awk '{print $2,$6}'); echo "section header diff exit=$?"
exit $rc
