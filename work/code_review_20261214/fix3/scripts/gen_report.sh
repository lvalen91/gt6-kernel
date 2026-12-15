#!/bin/bash
# usage: gen_report.sh <fixwork dir>
# Compare the new patch 0003 (pc/) with the old patch (pc/src/). No commit.
cd "$1" || exit 1
BASE=58e1a36bc54cdd07a88ad6196c92340ba2797a9f
echo "index entries staged in gen: $(git -C gen diff --cached --name-only | wc -l)"
echo "commits after base: $(git -C gen rev-list --count $BASE..HEAD)"
sha256sum pc/0003-*.patch pc/src/0003-*.patch
echo "== diff old patch, new patch"
diff pc/src/0003-*.patch pc/0003-*.patch; echo "diff_exit=$?"
echo "== git diff --stat=72 in gen with a temporary index (git read-tree HEAD; git add -N)"
cd gen || exit 1
GIT_INDEX_FILE=$(mktemp -u); export GIT_INDEX_FILE
git read-tree HEAD
git add -N drivers/media/i2c Documentation/devicetree/bindings/media/i2c arch/arm64/boot/dts/qcom/gt6-camera-inputs.dtsi
git diff --stat=72 HEAD
rm -f "$GIT_INDEX_FILE"
