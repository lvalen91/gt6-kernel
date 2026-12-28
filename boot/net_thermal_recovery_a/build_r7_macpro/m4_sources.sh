#!/bin/bash
# Round 7 (macpro): compare the linux-6.18 source files with wt7a and wt7b, and list
# the files that patches 0014-0019 change, with the state of a linux-6.18 copy.
set -uo pipefail
S=/mnt/ram/gt6_r7
P=$S/linux-6.18
cd "$P"
for v in 7a 7b; do
	W=$S/wt$v
	echo "=== linux-6.18 sources vs wt$v"
	for f in $(find arch drivers Documentation include -type f \( -name "*.c" -o -name "*.h" -o -name "*.dts" -o -name "*.dtsi" -o -name "*.yaml" \) | sort); do
		if [ -f "$W/$f" ]; then
			if cmp -s "$f" "$W/$f"; then echo "EQ $f"; else echo "DIFF $f"; fi
		else
			echo "NOT-IN-WORKTREE $f"
		fi
	done
done
echo "=== files that 0014-0019 change, and the linux-6.18 copy"
for p in soc_icc/0014-*.patch soc_icc/0015-*.patch soc_gpu_wlan/0016-*.patch soc_gpu_wlan/0017-*.patch \
	soc_gpu_wlan/0018-*.patch soc_icc/0019-*.patch; do
	for f in $(grep '^diff --git ' "$p" | awk '{print $3}' | sed 's#^a/##'); do
		if [ -f "$P/$f" ]; then c=COPY; else c=NO-COPY; fi
		echo "${p%%-*}	$f	$c"
	done
done
echo "--- board DTS wt7a vs wt7b"
cmp "$S/wt7a/arch/arm64/boot/dts/qcom/sm6125-aucar-gt6.dts" "$S/wt7b/arch/arm64/boot/dts/qcom/sm6125-aucar-gt6.dts" && echo "board DTS equal in wt7a and wt7b"
sha256sum "$S/wt7b/arch/arm64/boot/dts/qcom/sm6125-aucar-gt6.dts" "$P/arch/arm64/boot/dts/qcom/sm6125-aucar-gt6.dts"
echo "--- git mailinfo of 0019"
git mailinfo /dev/null /dev/null < "$P/soc_icc/0019-arm64-dts-qcom-sm6125-add-interconnect-votes-for-ufs-and-usb.patch"
echo "m4 done"
