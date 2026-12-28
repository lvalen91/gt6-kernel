#!/bin/bash
# Round 7 ICC check (R02), step 9: (a) dtbs_check messages with and without 0015
# with the line:column numbers removed; (b) vmlinux symbol names of round 7 (provider
# built in) against round 6 image 2 (/mnt/ram/gt6_r6/out_gt6net/vmlinux); (c) the
# object list of sm6125.o, and its undefined symbols.
set -uo pipefail
export PATH=~/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125/bin:$PATH
S=/mnt/ram/gt6_r7_icc
R6=/mnt/ram/gt6_r6/out_gt6net
O=$S/out_gt6net_icc
B=$S/build-gt6net-icc
echo "=== (a) dtbs_check messages, line:column removed, schema-processing note removed"
for f in with without; do
	sed -E 's/sm6125\.dtsi:[0-9]+\.[0-9]+-[0-9]+\.[0-9]+:/sm6125.dtsi:L:/' "$S/logs/dtbs_$f.sorted" | grep -v 'gunyah-cma-mem.yaml: ignoring' | sort > "$S/logs/dtbs_$f.norm"
done
diff "$S/logs/dtbs_without.norm" "$S/logs/dtbs_with.norm"
echo "normalized diff rc=$?"
cat "$S/logs/dtbs_with.norm"
echo "=== (b) vmlinux symbol names: round 6 -> round 7"
sha256sum "$R6/vmlinux" "$O/vmlinux"
llvm-nm --defined-only "$R6/vmlinux" | awk '{print $2, $3}' | sort > "$S/logs/nm_r6.txt"
llvm-nm --defined-only "$O/vmlinux" | awk '{print $2, $3}' | sort > "$S/logs/nm_r7.txt"
wc -l "$S/logs/nm_r6.txt" "$S/logs/nm_r7.txt"
diff "$S/logs/nm_r6.txt" "$S/logs/nm_r7.txt" > "$S/logs/nm_r6_r7.diff"
echo "diff rc=$?"
echo "removed: $(grep -c '^<' "$S/logs/nm_r6_r7.diff"), added: $(grep -c '^>' "$S/logs/nm_r6_r7.diff")"
grep '^<' "$S/logs/nm_r6_r7.diff"
echo "--- added symbols that are not defined in sm6125.o"
llvm-nm --defined-only "$B/drivers/interconnect/qcom/sm6125.o" | awk '{print $3}' | sort -u > "$S/logs/nm_sm6125_o.txt"
wc -l < "$S/logs/nm_sm6125_o.txt"
grep '^>' "$S/logs/nm_r6_r7.diff" | awk '{print $3}' | sort -u > "$S/logs/nm_added.txt"
comm -23 "$S/logs/nm_added.txt" "$S/logs/nm_sm6125_o.txt"
echo "--- global (T, D, R, B) symbols added"
grep '^>' "$S/logs/nm_r6_r7.diff" | awk '$2 ~ /^[TDRB]$/ {print $2, $3}'
echo "--- exported symbols (__ksymtab_) added or removed"
grep -E '__ksymtab_|__kstrtab_' "$S/logs/nm_r6_r7.diff"
echo "ksymtab grep rc=$? (1 = none)"
echo "=== (c) sm6125.o undefined symbols"
llvm-nm -u "$B/drivers/interconnect/qcom/sm6125.o"
echo "=== initcall entry of the provider"
grep -E 'qnoc_driver_init' "$O/System.map"
echo "m9 done"
