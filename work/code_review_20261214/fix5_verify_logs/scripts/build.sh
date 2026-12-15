#!/bin/bash
set -u
W=$HOME/kernel/review/verify6; BV=$HOME/kernel/review/build-verify6
cd "$W"
for tc in gcc llvm; do
  O=$BV/$tc; mkdir -p "$O"
  if [ $tc = llvm ]; then X="LLVM=1"; else X=""; fi
  make O="$O" ARCH=arm64 $X defconfig > "$O/cfg.log" 2>&1; echo "$tc defconfig exit=$?"
  scripts/config --file "$O/.config" -e WERROR -e MEDIA_SUPPORT -e VIDEO_DEV -e I2C -e GPIOLIB -e PM -e VIDEO_PR2000 -e VIDEO_LT8918 -e MEDIA_CAMERA_SUPPORT -e VIDEO_CAMERA_SENSOR -d MEDIA_HIDE_ANCILLARY_SUBDRV -d MEDIA_SUBDRV_AUTOSELECT
  make O="$O" ARCH=arm64 $X olddefconfig >> "$O/cfg.log" 2>&1; echo "$tc olddefconfig exit=$?"
  for c in WERROR MEDIA_HIDE_ANCILLARY_SUBDRV VIDEO_PR2000 VIDEO_LT8918 CC_IS_GCC CC_IS_CLANG; do echo "  $c=$(grep -E "^CONFIG_$c=" "$O/.config" | cut -d= -f2)"; done
  make O="$O" ARCH=arm64 $X -j8 W=1 drivers/media/i2c/lt8918.o drivers/media/i2c/pr2000.o > "$O/build.log" 2>&1; rc=$?
  echo "BUILD $tc exit=$rc warning_lines=$(grep -c 'warning:' "$O/build.log") error_lines=$(grep -c 'error:' "$O/build.log")"
  grep -E "W=1|KBUILD_EXTRA_WARN" "$O/build.log" | head -2
  grep -A3 'warning:\|error:' "$O/build.log" | head -20
  sha256sum "$O/drivers/media/i2c/lt8918.o" | sed "s#$BV/##"
  # show the W=1 flag reached the compiler
  grep -o -- '-Wmissing-prototypes\|-Wextra\|-Werror' "$O/drivers/media/i2c/.lt8918.o.cmd" | sort | uniq -c
done
echo "lt8918.c sha256: $(sha256sum drivers/media/i2c/lt8918.c | cut -c1-64)"
