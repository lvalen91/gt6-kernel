#!/bin/bash
# Make 0004-0006 from the working tree (0001-0003 applied, uncommitted). No commit.
set -e
T=~/kernel/trees/ack-6.18; B=~/kernel/build-ack618-lt8911; S=/tmp/socam
OUTD=$B/socam_patches; mkdir -p $OUTD
P04="Documentation/devicetree/bindings/i2c/qcom,i2c-cci.yaml"
P05M="drivers/media/platform/qcom/camss/camss-csiphy-3ph-1-0.c drivers/media/platform/qcom/camss/camss-csiphy.c drivers/media/platform/qcom/camss/camss-ispif.c drivers/media/platform/qcom/camss/camss-vfe.c drivers/media/platform/qcom/camss/camss.c drivers/media/platform/qcom/camss/camss.h"
P05N="Documentation/devicetree/bindings/media/qcom,sm6125-camss.yaml"
P06M="arch/arm64/boot/dts/qcom/sm6125.dtsi"
G6="arch/arm64/boot/dts/qcom/gt6-camera-inputs.dtsi"
cd $T
mk() { # $1 header, $2 body file, $3 out
  { cat $1; git apply --stat $2 | sed 's/^/ /'; echo; cat $2; echo "-- "; echo "2.43.0"; echo; } > $3
}
git diff HEAD -- $P04 > $S/b04.diff
mk $S/patch/h0004.txt $S/b04.diff $OUTD/0004-i2c-qcom-cci-add-sm6125.patch
git add -N $P05N
git diff HEAD -- $P05N $P05M > $S/b05.diff
git reset -q -- $P05N
mk $S/patch/h0005.txt $S/b05.diff $OUTD/0005-media-qcom-camss-add-sm6125.patch
git diff HEAD -- $P06M > $S/b06a.diff
rm -rf $S/dr && mkdir -p $S/dr/a/$(dirname $G6) $S/dr/b/$(dirname $G6)
cp $S/base/$G6 $S/dr/a/$G6; cp $T/$G6 $S/dr/b/$G6
(cd $S/dr && git diff --no-index --src-prefix= --dst-prefix= a/$G6 b/$G6 > $S/b06b.diff || true)
sed -i "s|^index \([0-9a-f]*\)\.\.\([0-9a-f]*\) 100644|index \1..\2 100644|" $S/b06b.diff
cat $S/b06a.diff $S/b06b.diff > $S/b06.diff
mk $S/patch/h0006.txt $S/b06.diff $OUTD/0006-arm64-dts-qcom-sm6125-add-cci-and-camss.patch
# apply check on a clean worktree: HEAD + 0001..0003 + 0004..0006
rm -rf /tmp/socamwt; git worktree add -q --detach /tmp/socamwt HEAD
cd /tmp/socamwt
for p in $HOME/Desktop/GT6_capture_20261209/software/re_drivers/linux-6.18/000[123]-*.patch $OUTD/000[456]-*.patch; do
  git apply --check $p && git apply $p && echo "APPLY_OK $(basename $p)"
done
for f in $P04 $P05M $P05N $P06M $G6; do cmp -s $f $T/$f && echo "SAME $f" || echo "DIFF $f"; done
cd $T && git worktree remove --force /tmp/socamwt
git status --short | grep -c . 
ls -la $OUTD
