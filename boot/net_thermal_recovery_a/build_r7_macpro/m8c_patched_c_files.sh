#!/bin/bash
# Round 7 (macpro): every .c file that patches 0001-0019 change, its object state in the
# W=1 build dirs of m8/m8b, and the W=1 diagnostics that name the file.
set -uo pipefail
S=/mnt/ram/gt6_r7
P=$S/linux-6.18
L=$S/logs
LIST=$(cat "$P"/0001-*.patch "$P"/0002-*.patch "$P"/0003-*.patch "$P"/soc_camera/*.patch "$P"/0007-*.patch \
	"$P"/0008-*.patch "$P"/0009-*.patch "$P"/0010-*.patch "$P"/soc_thermal/*.patch "$P"/0013-*.patch \
	"$P"/soc_icc/0014-*.patch "$P"/soc_icc/0015-*.patch "$P"/soc_gpu_wlan/*.patch "$P"/soc_icc/0019-*.patch |
	grep '^diff --git ' | awk '{print $3}' | sed 's#^a/##' | grep '\.c$' | sort -u)
echo "# .c files changed by 0001-0019: $(echo "$LIST" | wc -l)"
for v in 7a 7b; do
	B=$S/build-r$v-w1
	for c in $LIST; do
		o=${c%.c}.o
		if [ -f "$B/$o" ]; then st=BUILT; else st=NOT-BUILT; fi
		if grep -qx "$o" "$L/w1_failed_objects_r$v.txt"; then f=FAILED; else f=no-error; fi
		echo "r$v	$c	$st	$f	diagnostics: $(grep -c "$c:" "$L/build_w1k_r$v.log")"
	done
done
echo "--- kernel-doc lines (any case 'warning') that name a changed file"
for v in 7a 7b; do
	for c in $LIST; do grep -i "warning" "$L/build_w1k_r$v.log" | grep -F "$c" ; done
done | sort -u
echo "m8c done"
