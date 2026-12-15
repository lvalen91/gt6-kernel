#!/bin/bash
# usage: vbuild.sh <tag> [LLVM=1]   (verify5 build of lt8918.o, W=1, CONFIG_WERROR=y, -j8)
S=$HOME/kernel/review/verify5; TAG=$1; shift; B=$HOME/kernel/review/build-verify5/$TAG
mkdir -p "$B"; cd "$S" || exit 1
make O="$B" ARCH=arm64 "$@" defconfig >/dev/null 2>&1 || { echo defconfig_failed; exit 1; }
C="scripts/config --file $B/.config"
$C -e MEDIA_SUPPORT -e MEDIA_CAMERA_SUPPORT -e MEDIA_PLATFORM_SUPPORT -d MEDIA_SUBDRV_AUTOSELECT -e VIDEO_DEV -e VIDEO_CAMERA_SENSOR -e I2C -e GPIOLIB -e OF_GPIO -e PM -e WERROR -e VIDEO_LT8918
make O="$B" ARCH=arm64 "$@" olddefconfig >/dev/null 2>&1
for s in WERROR VIDEO_LT8918 CC_IS_GCC CC_IS_CLANG; do echo "CFG $TAG $s=$($C -s $s)"; done
"${@:+true}" ; if [ "$1" = "LLVM=1" ]; then clang --version | head -1; else gcc --version | head -1; fi
make O="$B" ARCH=arm64 "$@" -j8 W=1 V=1 drivers/media/i2c/lt8918.o > "$B/build.log" 2>&1; rc=$?
echo "BUILD $TAG exit=$rc warning_lines=$(grep -c 'warning:' "$B/build.log") error_lines=$(grep -c 'error:' "$B/build.log")"
grep -m3 'warning:\|error:' "$B/build.log"
echo "compile lines for lt8918.c with -Werror and W=1 flags: $(grep 'lt8918.c' "$B/build.log" | grep -c -- '-Werror')"
grep 'lt8918.c' "$B/build.log" | grep -o -- '-Wextra\|-Werror\b\|-Wmissing-prototypes' | sort | uniq -c
ls -l "$B/drivers/media/i2c/lt8918.o" | awk '{print $5}'; sha256sum "$B/drivers/media/i2c/lt8918.o" | sed "s|$HOME|~|"
exit $rc
