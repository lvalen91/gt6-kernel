#!/bin/bash
# usage: gen_reset.sh <review worktree> [dir to remove]
# Put the paths of the patch 0003 back to the HEAD state. No commit.
cd "$1" || exit 1
B=Documentation/devicetree/bindings/media/i2c
git checkout -- drivers/media/i2c/Kconfig drivers/media/i2c/Makefile
rm -f drivers/media/i2c/pr2000.c drivers/media/i2c/lt8918.c "$B/techpoint,pr2000.yaml" "$B/lontium,lt8918.yaml" arch/arm64/boot/dts/qcom/gt6-camera-inputs.dtsi
echo "worktree status lines after reset: $(git status --short | wc -l)"
[ -n "$2" ] && rm -rf "$2"
exit 0
