#!/bin/bash
# Round 7 (macpro): make the body of patch 0019 on wt7b (0001-0018 applied).
# The proposed diff (work/icc_20261224/logs/r7/proposed_consumers_sm6125_dtsi.diff)
# was made on 0001-0015. 0017 adds an include line in the context of its first hunk,
# thus a plain git apply --check fails on 0001-0018. git apply -C2 (2 context lines
# must match) puts the same added lines in place. The body is then made with
# git diff --no-index (dts diff driver, 12-digit index) of the file before and after.
set -uo pipefail
S=/mnt/ram/gt6_r7
W=$S/wt7b
F=arch/arm64/boot/dts/qcom/sm6125.dtsi
D=$S/proposed_consumers_sm6125_dtsi.diff
P19=$S/p19
rm -rf "$P19"
mkdir -p "$P19/pre/$(dirname $F)" "$P19/post/$(dirname $F)"
cp "$W/$F" "$P19/pre/$F"
cd "$W"
git apply --check "$D"
echo "git apply --check (full context) rc=$?"
git apply --check -C2 "$D"
echo "git apply --check -C2 rc=$?"
git apply -C2 "$D"
echo "git apply -C2 rc=$?"
cp "$W/$F" "$P19/post/$F"
cd "$P19"
printf '*.dtsi diff=dts\n' > attributes
git -c core.attributesFile="$P19/attributes" diff --no-index --abbrev=12 "pre/$F" "post/$F" > body_raw.diff
echo "git diff --no-index rc=$? (1 = files differ)"
sed -e "1s#^diff --git a/pre/$F b/post/$F\$#diff --git a/$F b/$F#" \
	-e "3s#^--- a/pre/$F\$#--- a/$F#" -e "4s#^+++ b/post/$F\$#+++ b/$F#" body_raw.diff > body.diff
head -4 body.diff
echo "--- added lines: proposed diff vs body"
grep '^+[^+]' "$D" > added_proposed.txt
grep '^+[^+]' body.diff > added_body.txt
cmp added_proposed.txt added_body.txt && echo "added lines EQUAL ($(wc -l < added_body.txt) lines)"
echo "--- removed lines in body: $(grep -c '^-[^-]' body.diff)"
git apply --stat --summary body.diff
sha256sum "pre/$F" "post/$F" body.diff
cat body.diff
echo "m2 done"
