#!/bin/bash
# Round 7 (macpro): apply the final patch 0019 on wt7b. First put back the
# sm6125.dtsi of the state after 0018 (saved by m2), then git apply --check and
# git apply, then cmp with the m2 result. checkpatch.pl --strict of 0019.
set -euo pipefail
S=/mnt/ram/gt6_r7
W=$S/wt7b
F=arch/arm64/boot/dts/qcom/sm6125.dtsi
P19=$S/linux-6.18/soc_icc/0019-arm64-dts-qcom-sm6125-add-interconnect-votes-for-ufs-and-usb.patch
sha256sum "$P19"
cp "$S/p19/pre/$F" "$W/$F"
cd "$W"
sha256sum "$F"
git apply --check "$P19"
git apply "$P19"
echo "APPLY OK wt7b soc_icc/0019 $(sha256sum "$P19" | cut -c1-16)"
cmp "$W/$F" "$S/p19/post/$F" && echo "sm6125.dtsi after 0019 = m2 post file"
echo "wt7b changed or new files after 0001-0019: $(git status --porcelain | wc -l)"
echo "--- checkpatch.pl --strict 0019"
set +e
./scripts/checkpatch.pl --strict "$P19"
echo "checkpatch rc=$?"
echo "m3 done"
