#!/bin/bash
# Round 7 ICC check (R02), step 7: dt_binding_check of the new binding, then
# dtbs_check (W=1 CHECK_DTBS=y) of the board DTB with 0015, and of the board DTB
# without 0015 (0015 reverse applied, then applied again) for a baseline.
set -uo pipefail
export PATH=/mnt/ram/gt6_r7_icc/venv/bin:~/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125/bin:$PATH
S=/mnt/ram/gt6_r7_icc
W=$S/wt
B=$S/build-gt6net-icc
P=$S/linux-6.18
cd "$W"
echo "=== dt_binding_check interconnect/qcom,sm6125.yaml"
make O="$S/build-dtcheck" ARCH=arm64 LLVM=1 -j48 dt_binding_check DT_SCHEMA_FILES=interconnect/qcom,sm6125.yaml > "$S/logs/dt_binding_check.log" 2>&1
echo "dt_binding_check rc=$?"
cat "$S/logs/dt_binding_check.log"
echo "=== dtbs_check with 0015"
rm -f "$B/arch/arm64/boot/dts/qcom/sm6125-aucar-gt6.dtb"
make O="$B" ARCH=arm64 LLVM=1 -j48 W=1 CHECK_DTBS=y qcom/sm6125-aucar-gt6.dtb > "$S/logs/dtbs_check_with0015.log" 2>&1
echo "dtbs_check with 0015 rc=$?"
cp "$B/arch/arm64/boot/dts/qcom/sm6125-aucar-gt6.dtb" "$S/sm6125-aucar-gt6_with0015.dtb"
echo "=== dtbs_check without 0015 (baseline)"
git apply -R --check "$P/soc_icc/0015-arm64-dts-qcom-sm6125-add-interconnect-nodes.patch"
git apply -R "$P/soc_icc/0015-arm64-dts-qcom-sm6125-add-interconnect-nodes.patch"
rm -f "$B/arch/arm64/boot/dts/qcom/sm6125-aucar-gt6.dtb"
make O="$B" ARCH=arm64 LLVM=1 -j48 W=1 CHECK_DTBS=y qcom/sm6125-aucar-gt6.dtb > "$S/logs/dtbs_check_without0015.log" 2>&1
echo "dtbs_check without 0015 rc=$?"
cp "$B/arch/arm64/boot/dts/qcom/sm6125-aucar-gt6.dtb" "$S/sm6125-aucar-gt6_without0015.dtb"
git apply "$P/soc_icc/0015-arm64-dts-qcom-sm6125-add-interconnect-nodes.patch"
echo "0015 applied again; worktree status of sm6125.dtsi: $(git status --porcelain arch/arm64/boot/dts/qcom/sm6125.dtsi)"
rm -f "$B/arch/arm64/boot/dts/qcom/sm6125-aucar-gt6.dtb"
make O="$B" ARCH=arm64 LLVM=1 -j48 W=1 qcom/sm6125-aucar-gt6.dtb > /dev/null 2>&1
cmp "$B/arch/arm64/boot/dts/qcom/sm6125-aucar-gt6.dtb" "$S/sm6125-aucar-gt6_with0015.dtb" && echo "rebuilt DTB equal to the DTB with 0015"
echo "=== warning and schema lines: with 0015 / without 0015"
strip() { sed -E "s#$W/##; s#$B/##" "$1" | grep -E 'Warning|warning|error|from schema|: ' | grep -v -E '^make|DTC|SCHEMA' | sort; }
strip "$S/logs/dtbs_check_with0015.log" > "$S/logs/dtbs_with.sorted"
strip "$S/logs/dtbs_check_without0015.log" > "$S/logs/dtbs_without.sorted"
wc -l "$S/logs/dtbs_with.sorted" "$S/logs/dtbs_without.sorted"
echo "--- diff without -> with (empty = 0015 adds no message)"
diff "$S/logs/dtbs_without.sorted" "$S/logs/dtbs_with.sorted"
echo "diff rc=$?"
grep -i interconnect "$S/logs/dtbs_check_with0015.log"
echo "grep interconnect in dtbs_check with 0015 rc=$?"
echo "=== DTB nodes with #interconnect-cells (with 0015)"
"$B/scripts/dtc/dtc" -I dtb -O dts -q "$S/sm6125-aucar-gt6_with0015.dtb" > "$S/dtb_with0015.dts"
grep -n -B3 '#interconnect-cells' "$S/dtb_with0015.dts" | grep -E 'interconnect@|interconnect-|compatible|reg = '
echo "nodes with #interconnect-cells: $(grep -c '#interconnect-cells' "$S/dtb_with0015.dts")"
echo "interconnects properties (consumers): $(grep -c 'interconnects = ' "$S/dtb_with0015.dts")"
"$B/scripts/dtc/dtc" -I dtb -O dts -q "$S/sm6125-aucar-gt6_without0015.dtb" > "$S/dtb_without0015.dts"
echo "without 0015: nodes with #interconnect-cells: $(grep -c '#interconnect-cells' "$S/dtb_without0015.dts")"
echo "=== negative control for the binding (as D03 of 2026-12-24)"
python3 -I - "$S/dtb_with0015.dts" "$S/neg.dts" <<'PY'
import sys
s = open(sys.argv[1]).read()
a = 'compatible = "qcom,sm6125-cnoc";'
assert s.count(a) == 1
s = s.replace(a, a + ' qcom,test-property = <0x01>;')
b = 'compatible = "qcom,sm6125-gpu-vert";'
assert s.count(b) == 1
s = s.replace(b, 'compatible = "qcom,sm6125-gpu-virt";')
open(sys.argv[2], "w").write(s)
PY
"$B/scripts/dtc/dtc" -I dts -O dtb -q -o "$S/neg.dtb" "$S/neg.dts"
"$B/scripts/dtc/dtc" -I dts -O dtb -q -o "$S/base.dtb" "$S/dtb_with0015.dts"
echo "--- base"
dt-validate -s "$B/Documentation/devicetree/bindings/processed-schema.json" "$S/base.dtb" 2>&1 | grep -i interconnect
echo "base grep interconnect rc=$? (1 = no message)"
echo "--- neg"
dt-validate -s "$B/Documentation/devicetree/bindings/processed-schema.json" "$S/neg.dtb" 2>&1 | grep -i -A2 interconnect
echo "neg grep interconnect rc=$? (0 = messages found)"
echo "m7 done"
