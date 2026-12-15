#!/bin/bash
# usage: mkcfg.sh <builddir> <y|m> [LLVM=1]
# Config for the W=1 build of the changed objects, with CONFIG_WERROR=y.
set -e
B=$1; V=$2; shift 2
S=~/kernel/review/fix2
mkdir -p $B
cd $S
make O=$B ARCH=arm64 "$@" defconfig >/dev/null
C="scripts/config --file $B/.config"
$C -e MEDIA_SUPPORT -e MEDIA_CAMERA_SUPPORT -e MEDIA_PLATFORM_SUPPORT -d MEDIA_SUBDRV_AUTOSELECT -e VIDEO_DEV -e VIDEO_CAMERA_SENSOR -e I2C -e INPUT -e INPUT_MISC -e GPIOLIB -e GPIOLIB_LEGACY -e OF_GPIO -e PM -e WERROR -d KVM
if [ $V = m ]; then
  $C -e MODULES -e MODULE_UNLOAD -m INPUT_ZXW_IO -m VIDEO_PR2000 -m VIDEO_LT8918
else
  $C -e INPUT_ZXW_IO -e VIDEO_PR2000 -e VIDEO_LT8918
fi
make O=$B ARCH=arm64 "$@" olddefconfig >/dev/null
for s in WERROR INPUT_ZXW_IO VIDEO_PR2000 VIDEO_LT8918 GPIOLIB_LEGACY PM PM_SLEEP CC_IS_CLANG CC_IS_GCC; do echo "$s=$($C -s $s)"; done
