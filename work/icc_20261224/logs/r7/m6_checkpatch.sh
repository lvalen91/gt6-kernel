#!/bin/bash
# Round 7 ICC check (R02), step 6: checkpatch --strict on 0014 and 0015. The venv
# gives python3 with ply and GitPython for scripts/spdxcheck.py.
set -uo pipefail
S=/mnt/ram/gt6_r7_icc
export PATH=$S/venv/bin:$PATH
cd "$S/wt"
for p in soc_icc/0014-interconnect-qcom-add-sm6125-provider.patch \
	soc_icc/0015-arm64-dts-qcom-sm6125-add-interconnect-nodes.patch; do
	echo "=== $p"
	./scripts/checkpatch.pl --strict "$S/linux-6.18/$p"
	echo "checkpatch rc=$?"
done
echo "=== checkpatch --strict -f on the new source files"
./scripts/checkpatch.pl --strict -f drivers/interconnect/qcom/sm6125.c include/dt-bindings/interconnect/qcom,sm6125.h Documentation/devicetree/bindings/interconnect/qcom,sm6125.yaml
echo "checkpatch -f rc=$?"
echo "=== spdxcheck.py on the new files"
python3 scripts/spdxcheck.py -v drivers/interconnect/qcom/sm6125.c include/dt-bindings/interconnect/qcom,sm6125.h Documentation/devicetree/bindings/interconnect/qcom,sm6125.yaml 2>&1 | tail -12
echo "m6 done"
