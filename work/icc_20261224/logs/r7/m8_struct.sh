#!/bin/bash
# Round 7 ICC check (R02), step 8: structure check of sm6125.c, the binding header
# and sm6125.dtsi (with 0015), then a negative control with 3 mutations.
set -uo pipefail
S=/mnt/ram/gt6_r7_icc
W=$S/wt
C=$S/icc_struct_check.py
sha256sum "$C"
python3 -I "$C" "$W/drivers/interconnect/qcom/sm6125.c" "$W/include/dt-bindings/interconnect/qcom,sm6125.h" "$W/arch/arm64/boot/dts/qcom/sm6125.dtsi"
echo "struct check rc=$?"
N=$S/neg_struct
rm -rf "$N"; mkdir -p "$N"
python3 -I - "$W" "$N" <<'PY'
import sys
w, n = sys.argv[1], sys.argv[2]
s = open(w + "/drivers/interconnect/qcom/sm6125.c").read()
a = "static const u16 apps_proc_links[] = {\n\tSM6125_SLAVE_EBI_CH0,"
assert s.count(a) == 1
s = s.replace(a, "static const u16 apps_proc_links[] = {\n\tSM6125_SLAVE_NOT_A_NODE,")
b = '{ .compatible = "qcom,sm6125-cnoc",'
assert s.count(b) == 1
s = s.replace(b, '{ .compatible = "qcom,sm6125-cnoc2",')
open(n + "/sm6125.c", "w").write(s)
h = open(w + "/include/dt-bindings/interconnect/qcom,sm6125.h").read()
c = "#define SLAVE_EBI_CH0\t\t\t\t6"
assert h.count(c) == 1
h = h.replace(c, "#define SLAVE_EBI_CH0\t\t\t\t5")
open(n + "/qcom,sm6125.h", "w").write(h)
PY
python3 -I "$C" "$N/sm6125.c" "$N/qcom,sm6125.h" "$W/arch/arm64/boot/dts/qcom/sm6125.dtsi" | grep -E "FINDING|findings"
echo "negative control rc=${PIPESTATUS[0]} (expected: 1, with C2, C4 and C6 findings)"
echo "m8 done"
