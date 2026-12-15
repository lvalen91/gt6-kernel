#!/bin/bash
# Generate the patch from staged files against the clean ACK tree, then
# restore the tree and re-apply the patch with git apply.
set -e
T=~/kernel/trees/ack-6.18
B=~/kernel/build-ack618-lt8911
S=$B/stage
P=$B/0001-drm-bridge-add-lontium-lt8911exb.patch
cd $T
git checkout -- drivers/gpu/drm/bridge/Kconfig drivers/gpu/drm/bridge/Makefile
rm -f drivers/gpu/drm/bridge/lontium-lt8911exb.c \
      Documentation/devicetree/bindings/display/bridge/lontium,lt8911exb.yaml \
      arch/arm64/boot/dts/qcom/gt6-lt8911exb-display.dtsi
git reset -q
test -z "$(git status --porcelain)"
cp $S/lontium-lt8911exb.c drivers/gpu/drm/bridge/
cp $S/lontium,lt8911exb.yaml Documentation/devicetree/bindings/display/bridge/
cp $S/gt6-lt8911exb-display.dtsi arch/arm64/boot/dts/qcom/
python3 - "$S" <<'PY'
import sys
s = sys.argv[1]
k = open('drivers/gpu/drm/bridge/Kconfig').read()
frag = open(s + '/Kconfig.fragment').read()
anchor = 'config DRM_LONTIUM_LT9211\n'
assert anchor in k
k = k.replace(anchor, frag + '\n' + anchor, 1)
open('drivers/gpu/drm/bridge/Kconfig', 'w').write(k)
m = open('drivers/gpu/drm/bridge/Makefile').read()
line = open(s + '/Makefile.fragment').read()
anchor = 'obj-$(CONFIG_DRM_LONTIUM_LT9211) += lontium-lt9211.o\n'
assert anchor in m
m = m.replace(anchor, line + anchor, 1)
open('drivers/gpu/drm/bridge/Makefile', 'w').write(m)
PY
git add -N drivers/gpu/drm/bridge/lontium-lt8911exb.c \
    Documentation/devicetree/bindings/display/bridge/lontium,lt8911exb.yaml \
    arch/arm64/boot/dts/qcom/gt6-lt8911exb-display.dtsi
BASE=$(git rev-parse HEAD)
{
  echo "From 0000000000000000000000000000000000000000 Mon Sep 17 00:00:00 2001"
  echo "From: GT6 Port Maintainer <gt6-port@example.org>"
  echo "Date: $(LC_ALL=C date -R)"
  echo "Subject: [PATCH] drm/bridge: add Lontium LT8911EXB DSI to eDP bridge driver"
  echo
  cat $S/commitmsg
  echo
  echo "Signed-off-by: GT6 Port Maintainer <gt6-port@example.org>"
  echo "---"
  git diff --stat=72 HEAD
  echo
  git diff HEAD
  echo "-- "
  echo "base-commit: $BASE"
} > $P
# restore and re-apply with git apply
git reset -q
git checkout -- drivers/gpu/drm/bridge/Kconfig drivers/gpu/drm/bridge/Makefile
rm -f drivers/gpu/drm/bridge/lontium-lt8911exb.c \
      Documentation/devicetree/bindings/display/bridge/lontium,lt8911exb.yaml \
      arch/arm64/boot/dts/qcom/gt6-lt8911exb-display.dtsi
git apply --check $P
git apply $P
git status --short
