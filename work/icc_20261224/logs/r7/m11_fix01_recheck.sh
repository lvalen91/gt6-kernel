#!/bin/bash
# Round 7 ICC check (R02), step 11: re-check after fix FIX-01 (the diffstat of 0014
# said "0 files changed"; it now gives the git apply --stat --summary output). The
# old 0014 is in $S/old/; the fixed 0014 is in linux-6.18/soc_icc/. Reverse apply
# 0015 and the old 0014, apply the fixed 0014 and 0015, compare the sources, and run
# checkpatch --strict on the fixed 0014.
set -uo pipefail
S=/mnt/ram/gt6_r7_icc
W=$S/wt
P=$S/linux-6.18
O=$S/old
export PATH=$S/venv/bin:$PATH
sha256sum "$O/0014-interconnect-qcom-add-sm6125-provider.patch" "$P/soc_icc/0014-interconnect-qcom-add-sm6125-provider.patch"
echo "--- diff old -> fixed 0014"
diff "$O/0014-interconnect-qcom-add-sm6125-provider.patch" "$P/soc_icc/0014-interconnect-qcom-add-sm6125-provider.patch"
echo "diff rc=$?"
cd "$W"
git apply -R "$P/soc_icc/0015-arm64-dts-qcom-sm6125-add-interconnect-nodes.patch" && echo "reverse 0015 rc=0"
git apply -R "$O/0014-interconnect-qcom-add-sm6125-provider.patch" && echo "reverse old 0014 rc=0"
echo "changed or new files after reverse: $(git status --porcelain | wc -l)"
git status --porcelain | grep -E 'interconnect|sm6125.dtsi'
echo "grep interconnect/sm6125.dtsi after reverse rc=$? (sm6125.dtsi stays M from 0006 and 0011)"
git apply --check "$P/soc_icc/0014-interconnect-qcom-add-sm6125-provider.patch" && git apply "$P/soc_icc/0014-interconnect-qcom-add-sm6125-provider.patch" && echo "APPLY OK fixed 0014"
git apply --check "$P/soc_icc/0015-arm64-dts-qcom-sm6125-add-interconnect-nodes.patch" && git apply "$P/soc_icc/0015-arm64-dts-qcom-sm6125-add-interconnect-nodes.patch" && echo "APPLY OK 0015"
echo "changed or new files after apply: $(git status --porcelain | wc -l)"
for f in drivers/interconnect/qcom/sm6125.c include/dt-bindings/interconnect/qcom,sm6125.h Documentation/devicetree/bindings/interconnect/qcom,sm6125.yaml arch/arm64/boot/dts/qcom/sm6125-aucar-gt6.dts; do
	cmp -s "$P/$f" "$W/$f" && echo "EQ $f" || echo "DIFF $f"
done
cmp -s arch/arm64/boot/dts/qcom/sm6125.dtsi "$S/sm6125.dtsi.before" && echo "EQ sm6125.dtsi (equal to the tested state with 0015)"
echo "=== checkpatch --strict fixed 0014"
./scripts/checkpatch.pl --strict "$P/soc_icc/0014-interconnect-qcom-add-sm6125-provider.patch"
echo "checkpatch rc=$?"
echo "m11 done"
