#!/bin/bash
# R03 round 7 (macpro): image 2 configuration for the test builds, as round 6
# m2_config.sh (defconfig, merge_config.sh -m, olddefconfig) plus the R03 test
# fragment. bA = wtA (0001-0013 + 0016-0018), bB = wtB (0001-0015 + 0016-0018).
# bA0/bB0 = baseline trees, used for dtbs_check only (round 6 fragments, no R03 fragment).
set -uo pipefail
export PATH=$HOME/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125/bin:$PATH
R=/mnt/ram/gt6_r7_gw
F=$R/linux-6.18/arch/arm64/configs
for t in A B A0 B0; do
	B=$R/b$t
	W=$R/wt$t
	if [ -e "$B" ]; then echo "build dir $B exists; stop"; exit 1; fi
	mkdir -p "$B"
	cp "$F/gt6_minimal.fragment" "$F/gt6_net_thermal.fragment" "$B/"
	frags="$B/gt6_minimal.fragment $B/gt6_net_thermal.fragment"
	case $t in A|B) cp "$R/scripts/gt6_gpu_wlan_test.fragment" "$B/"; frags="$frags $B/gt6_gpu_wlan_test.fragment";; esac
	cd "$W" || exit 1
	make O="$B" ARCH=arm64 LLVM=1 defconfig > "$R/logs/w3_defconfig_$t.log" 2>&1
	echo "$t defconfig rc=$?"
	# shellcheck disable=SC2086
	KCONFIG_CONFIG=$B/.config scripts/kconfig/merge_config.sh -m -O "$B" "$B/.config" $frags > "$R/logs/w3_merge_$t.log" 2>&1
	echo "$t merge rc=$?"
	make O="$B" ARCH=arm64 LLVM=1 olddefconfig > "$R/logs/w3_olddefconfig_$t.log" 2>&1
	echo "$t olddefconfig rc=$?"
	sha256sum "$B/.config"
done
echo "--- bA0 .config vs round 6 image 2 .config (expected equal: same fragments, 0016-0018 add no Kconfig symbol)"
cmp "$R/bA0/.config" /mnt/ram/gt6_r6/build-gt6net/.config; echo "cmp rc=$?"
echo "--- requested values of the R03 fragment that differ in bA/.config (merge_config check)"
for t in A B; do
	while IFS= read -r l; do
		case $l in CONFIG_*=*) s=${l%%=*}; if ! grep -qx -- "$l" "$R/b$t/.config"; then echo "$t NOT-SET-AS-REQUESTED $l -> $(grep -E "^(# )?$s[= ]" "$R/b$t/.config")"; fi;; esac
	done < "$R/scripts/gt6_gpu_wlan_test.fragment"
done
echo "--- symbols that change from round 6 image 2 to bA (=y/=n/strings)"
diff <(grep -E '^CONFIG_' /mnt/ram/gt6_r6/build-gt6net/.config | sort) <(grep -E '^CONFIG_' "$R/bA/.config" | sort) > "$R/logs/w3_symdiff_r6_to_A.txt"
echo "added lines $(grep -c '^>' "$R/logs/w3_symdiff_r6_to_A.txt") removed lines $(grep -c '^<' "$R/logs/w3_symdiff_r6_to_A.txt")"
echo "--- bA vs bB .config"
diff "$R/bA/.config" "$R/bB/.config"; echo "diff rc=$?"
echo "w3 done"
