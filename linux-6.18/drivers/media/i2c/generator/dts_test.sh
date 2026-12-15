#!/bin/bash
# Build sm6125.dtsi and gt6-camera-inputs.dtsi with the nodes enabled. Then
# do the binding check. Run this script in the Lima VM gt6-dev.
#
# usage: dts_test.sh <review worktree> <review build dir> [processed schema]
#
# <review worktree>: a git worktree below ~/kernel/review/ with the patch
#   0003 applied and without the patch soc_camera/0006. That patch moves the
#   two device nodes to the CCI buses and removes the placeholder buses.
# <review build dir>: a build dir below ~/kernel/review/ that has
#   scripts/dtc/dtc. The script writes into <review build dir>/camtest only.
# [processed schema]: a processed-schema.json file. Without it, or without
#   dt-validate in PATH, the binding check does not run.
# The script does not write into ~/kernel/trees/ack-6.18 or into the worktree.
set -uo pipefail
[ $# -ge 2 ] || { sed -n '5p' "$0"; exit 2; }
T=$(cd "$1" && pwd -P) || exit 2
B=$(cd "$2" && pwd -P) || exit 2
S=${3:-}
# Examine the two paths before the script makes a dir or writes a file.
for p in "$T" "$B"; do
	case $p in
	"$HOME"/kernel/review/*) ;;
	*) echo "refused path (not below ~/kernel/review/): $p" >&2; exit 2;;
	esac
done
X=$B/camtest
mkdir -p "$X" || exit 2
cat > "$X/gt6-camtest.dts" <<'DTS'
/dts-v1/;
#include "sm6125.dtsi"
#include "gt6-camera-inputs.dtsi"
/ {
	model = "GT6 camera input test";
	compatible = "qcom,sm6125";
	chassis-type = "embedded";
};
&{/i2c-cci-master1} { status = "okay"; };
&{/i2c-cci-master0} { status = "okay"; };
&pr2000 { status = "okay"; };
&lt8918 { status = "okay"; };
DTS
cd "$T" || exit 2
cpp -nostdinc -undef -D__DTS__ -x assembler-with-cpp -I include -I arch/arm64/boot/dts/qcom -I scripts/dtc/include-prefixes "$X/gt6-camtest.dts" -o "$X/gt6-camtest.pre.dts" || { echo "cpp FAILED"; exit 1; }
"$B/scripts/dtc/dtc" -@ -I dts -O dtb -Wno-unique_unit_address -o "$X/gt6-camtest.dtb" "$X/gt6-camtest.pre.dts" > "$X/dtc.log" 2>&1
rc=$?
grep -i "cci-master\|pr2000\|lt8918\|5c\b\|bridge@20\|video-decoder\|gt6_pr2000\|error" "$X/dtc.log"
echo "dtc_exit=$rc"
[ $rc -eq 0 ] || exit 1
if [ -n "$S" ] && [ -f "$S" ] && command -v dt-validate > /dev/null; then
	dt-validate -s "$S" "$X/gt6-camtest.dtb" 2>&1 | grep -i "cci-master\|pr2000\|lt8918\|video-decoder\|bridge@20\|gt6-pr2000"
	echo validate_done
else
	echo "validate NOT RUN (no schema file or no dt-validate)"
fi
