#!/bin/bash
# R03 round 7 (macpro): configuration 2 of the test builds. bA/bB of w3 (the R03
# test fragment with only "=y" lines) are kept as bA_w3.config/bB_w3.config.
# New bA/bB: round 6 fragments + the PROPOSED fragment (+ gt6_icc_test.fragment for B).
set -uo pipefail
export PATH=$HOME/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125/bin:$PATH
R=/mnt/ram/gt6_r7_gw
F=$R/linux-6.18/arch/arm64/configs
for t in A B; do
	B=$R/b$t
	[ -e "$R/logs/b${t}_w3.config" ] || cp "$B/.config" "$R/logs/b${t}_w3.config"
	rm -rf "$B"
	mkdir -p "$B"
	cp "$F/gt6_minimal.fragment" "$F/gt6_net_thermal.fragment" "$R/scripts/gt6_gpu_wlan_proposed.fragment" "$B/"
	frags="$B/gt6_minimal.fragment $B/gt6_net_thermal.fragment $B/gt6_gpu_wlan_proposed.fragment"
	if [ "$t" = B ]; then cp "$R/scripts/gt6_icc_test.fragment" "$B/"; frags="$frags $B/gt6_icc_test.fragment"; fi
	cd "$R/wt$t" || exit 1
	make O="$B" ARCH=arm64 LLVM=1 defconfig > "$R/logs/w4_defconfig_$t.log" 2>&1
	echo "$t defconfig rc=$?"
	# shellcheck disable=SC2086
	KCONFIG_CONFIG=$B/.config scripts/kconfig/merge_config.sh -m -O "$B" "$B/.config" $frags > "$R/logs/w4_merge_$t.log" 2>&1
	echo "$t merge rc=$?"
	make O="$B" ARCH=arm64 LLVM=1 olddefconfig > "$R/logs/w4_olddefconfig_$t.log" 2>&1
	echo "$t olddefconfig rc=$?"
	sha256sum "$B/.config"
	for f in $frags; do
		while IFS= read -r l; do
			case $l in
			CONFIG_*=*) grep -qx -- "$l" "$B/.config" || echo "$t NOT-AS-REQUESTED $l -> $(grep -E "^(# )?${l%%=*}[= ]" "$B/.config")";;
			"# CONFIG_"*" is not set") s=${l#\# }; s=${s%% *}; if grep -qE "^$s=" "$B/.config"; then echo "$t NOT-AS-REQUESTED $l -> $(grep -E "^$s=" "$B/.config")"; fi;;
			esac
		done < "$f"
	done
done
echo "--- round 6 image 2 -> new bA (lines)"
diff <(grep -E '^CONFIG_' /mnt/ram/gt6_r6/build-gt6net/.config | sort) <(grep -E '^CONFIG_' "$R/bA/.config" | sort) > "$R/logs/w4_symdiff_r6_to_A.txt"
grep '^[<>]' "$R/logs/w4_symdiff_r6_to_A.txt"
echo "--- bA vs bB"
diff "$R/bA/.config" "$R/bB/.config"
echo "w4 done"
