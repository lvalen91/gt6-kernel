#!/bin/bash
# R03 round 7 (macpro): checkpatch --strict, dt_binding_check and dtbs_check.
# Usage: w6_checks.sh venv | checkpatch | bindings | dtbs <t> [<t> ...]
set -uo pipefail
export PATH=$HOME/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125/bin:$PATH
R=/mnt/ram/gt6_r7_gw
P=$R/linux-6.18/soc_gpu_wlan
V=$R/venv
case $1 in
venv)
	python3 -m venv "$V" && "$V/bin/pip" install -q dtschema==2026.12 yamllint
	echo "venv rc=$?"
	"$V/bin/python3" -c "import dtschema, sys; print('dtschema', dtschema.__version__, 'python', sys.version.split()[0])"
	"$V/bin/yamllint" --version
	;;
checkpatch)
	cd "$R/wtA" || exit 1
	for p in "$P"/00*.patch; do
		perl scripts/checkpatch.pl --strict "$p" > "$R/logs/w6_checkpatch_$(basename "$p" .patch).log" 2>&1
		echo "checkpatch --strict $(basename "$p") rc=$? : $(tail -n 3 "$R/logs/w6_checkpatch_$(basename "$p" .patch).log" | grep -E 'total:')"
	done
	;;
bindings)
	cd "$R/wtA" || exit 1
	export PATH=$V/bin:$PATH
	sch=display/msm/gpu.yaml:display/msm/gmu.yaml:clock/qcom,sm6125-gpucc.yaml:iommu/arm,smmu.yaml:net/wireless/qcom,ath10k.yaml
	make O="$R/bA0" ARCH=arm64 LLVM=1 dt_binding_check DT_SCHEMA_FILES="$sch" > "$R/logs/w6_dt_binding_check.log" 2>&1
	echo "dt_binding_check DT_SCHEMA_FILES=$sch rc=$? warning/error lines: $(grep -ciE 'warning|error' "$R/logs/w6_dt_binding_check.log")"
	echo "new or changed binding files in 0016-0018: $(grep -h '^diff --git' "$P"/00*.patch | grep -c Documentation/devicetree/bindings)"
	;;
dtbs)
	shift
	export PATH=$V/bin:$PATH
	for t in "$@"; do
		cd "$R/wt$t" || exit 1
		rm -f "$R/b$t/arch/arm64/boot/dts/qcom/sm6125-aucar-gt6.dtb"
		make O="$R/b$t" ARCH=arm64 LLVM=1 W=1 CHECK_DTBS=y qcom/sm6125-aucar-gt6.dtb > "$R/logs/w6_dtbs_check_$t.log" 2>&1
		echo "$t dtbs_check W=1 qcom/sm6125-aucar-gt6.dtb rc=$? schema-lines(from schema): $(grep -c 'from schema' "$R/logs/w6_dtbs_check_$t.log") dtc-warnings: $(grep -c 'Warning (' "$R/logs/w6_dtbs_check_$t.log")"
		grep -E '\.dtb: ' "$R/logs/w6_dtbs_check_$t.log" | sed 's/^.*\.dtb: //' | sort > "$R/logs/w6_dtbs_check_${t}_findings.txt"
	done
	;;
esac
