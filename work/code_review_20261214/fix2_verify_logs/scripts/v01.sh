#!/bin/bash
# V01: clean worktree at HEAD, git apply the 10 project patches, diff each source
set -u
T=~/kernel/trees/ack-6.18; W=~/kernel/review/verify3; IN=~/kernel/review/build-verify3/in/linux-6.18
echo "HEAD=$(git -C $T rev-parse HEAD)"
if [ ! -d $W ]; then git -C $T worktree add --detach $W HEAD; echo "worktree-add exit=$?"; fi
cd $W || exit 1
echo "WT_HEAD=$(git rev-parse HEAD) PORCELAIN_BEFORE=$(git status --porcelain | wc -l)"
for p in 0001-drm-bridge-add-lontium-lt8911exb.patch 0002-input-misc-add-zxw-io.patch 0003-media-i2c-add-pr2000-and-lt8918.patch soc_camera/0004-i2c-qcom-cci-add-sm6125.patch soc_camera/0005-media-qcom-camss-add-sm6125.patch soc_camera/0006-arm64-dts-qcom-sm6125-add-cci-and-camss.patch 0007-arm64-dts-qcom-sm6125-add-aucar-gt6.patch 0008-dt-bindings-vendor-prefixes-add-aucar.patch 0009-dt-bindings-arm-qcom-add-aucar-gt6-car.patch 0010-dt-bindings-watchdog-qcom-wdt-add-sm6125.patch; do
  git apply --check $IN/$p; c=$?; git apply $IN/$p; a=$?
  echo "APPLY $p check=$c apply=$a sha256=$(sha256sum $IN/$p | cut -c1-64)"
done
echo "PORCELAIN_AFTER=$(git status --porcelain | wc -l)"
echo "COMMITS_AFTER_HEAD=$(git rev-list --count 58e1a36bc54cdd07a88ad6196c92340ba2797a9f..HEAD)"
n=0; d=0
cd $IN
for f in $(find . -type f \( -name '*.c' -o -name '*.dts' -o -name '*.dtsi' -o -name '*.yaml' \) ! -path './drivers/media/i2c/generator/*' | sort); do
  n=$((n+1)); if cmp -s $f $W/$f; then echo "SAME $f"; else echo "DIFF $f"; d=$((d+1)); fi
done
echo "FILES=$n DIFFERENT=$d"
# fragments: compare Kconfig/Makefile fragment lines with the tree files
for fr in drivers/gpu/drm/bridge drivers/input/misc drivers/media/i2c; do
  for k in Kconfig Makefile; do
    miss=0; while IFS= read -r l; do [ -z "$l" ] && continue; grep -qxF -- "$l" $W/$fr/$k || miss=$((miss+1)); done < $fr/$k.fragment
    echo "FRAGMENT $fr/$k.fragment lines-not-in-tree=$miss"
  done
done
for c in gt6_camera.fragment gt6_minimal.fragment; do [ -e $W/arch/arm64/configs/$c ] && echo "CONFIG-FRAGMENT $c IN-TREE" || echo "CONFIG-FRAGMENT $c NOT-IN-TREE (not in a patch)"; done
