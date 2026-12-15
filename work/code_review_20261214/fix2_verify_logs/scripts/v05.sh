#!/bin/bash
# V05: W=1 CONFIG_WERROR=y builds of zxw-io.o and lt8918.o (and pr2000.o); sparse C=2; checkpatch --strict
W=~/kernel/review/verify3; BB=~/kernel/review/build-verify3; L=$BB/logs
O="drivers/input/misc/zxw-io.o drivers/media/i2c/lt8918.o drivers/media/i2c/pr2000.o"
cfg() { # dir y|m nosleep(0/1) extra...
  d=$BB/$1; v=$2; ns=$3; shift 3; mkdir -p $d; cd $W
  make O=$d ARCH=arm64 "$@" defconfig >/dev/null 2>&1
  C="scripts/config --file $d/.config"
  $C -e MEDIA_SUPPORT -e MEDIA_CAMERA_SUPPORT -e MEDIA_PLATFORM_SUPPORT -d MEDIA_SUBDRV_AUTOSELECT -e VIDEO_DEV -e VIDEO_CAMERA_SENSOR -e I2C -e INPUT -e INPUT_MISC -e GPIOLIB -e GPIOLIB_LEGACY -e OF_GPIO -e PM -e WERROR
  if [ $v = m ]; then $C -e MODULES -m INPUT_ZXW_IO -m VIDEO_PR2000 -m VIDEO_LT8918; else $C -e INPUT_ZXW_IO -e VIDEO_PR2000 -e VIDEO_LT8918; fi
  if [ $ns = 1 ]; then $C -d SUSPEND -d HIBERNATION -d HIBERNATE_CALLBACKS; fi
  make O=$d ARCH=arm64 "$@" olddefconfig >/dev/null 2>&1
  for s in WERROR INPUT_ZXW_IO VIDEO_PR2000 VIDEO_LT8918 PM PM_SLEEP CC_IS_CLANG CC_IS_GCC; do echo "CFG $1 $s=$($C -s $s)"; done
}
bld() { # id dir extra...
  id=$1; d=$BB/$2; shift 2; cd $W
  make O=$d ARCH=arm64 "$@" -j8 W=1 $O > $L/$id.log 2>&1; e=$?
  echo "BUILD $id exit=$e warning_lines=$(grep -c 'warning:' $L/$id.log) error_lines=$(grep -c 'error:' $L/$id.log) CC_lines=$(grep -c ' CC ' $L/$id.log)"
}
cfg gcc-y y 0;           bld V05a gcc-y
cfg llvm-y y 0 LLVM=1;   bld V05b llvm-y LLVM=1
cfg llvm-m m 0 LLVM=1;   bld V05c llvm-m LLVM=1
cfg gcc-nosleep y 1;     bld V05d gcc-nosleep
# sparse C=2 on the gcc-y dir
cd $W; make O=$BB/gcc-y ARCH=arm64 -j8 W=1 C=2 CHECK=sparse $O > $L/V05e_sparse.log 2>&1; e=$?
echo "SPARSE exit=$e sparse_lines_for_3_files=$(grep -E 'zxw-io\.c|lt8918\.c|pr2000\.c' $L/V05e_sparse.log | grep -cE 'warning|error')"
for p in 0002-input-misc-add-zxw-io.patch 0003-media-i2c-add-pr2000-and-lt8918.patch; do
  ./scripts/checkpatch.pl --strict --no-tree $BB/in/linux-6.18/$p > $L/V05f_checkpatch_${p%%-*}.log 2>&1; e=$?
  echo "CHECKPATCH $p exit=$e $(tail -n 5 $L/V05f_checkpatch_${p%%-*}.log | grep -E 'total:')"
  grep -E '^(WARNING|ERROR|CHECK):' $L/V05f_checkpatch_${p%%-*}.log | cut -d: -f1-2 | sort | uniq -c
done
echo DONE
