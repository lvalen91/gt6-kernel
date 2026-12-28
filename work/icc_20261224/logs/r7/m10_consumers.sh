#!/bin/bash
# Round 7 ICC check (R02), step 10: test of the proposed consumer votes (not a
# project patch). B1 = proposed_consumers_sm6125_dtsi.diff (UFS, USB in
# sm6125.dtsi); B2 = B1 + proposed_uart4_board_dts.diff (UART4 in the board DTS).
# For each: apply on the worktree (0001-0015), dtbs_check of the board DTB, list the
# consumer properties in the DTB; then reverse apply and check that the DTS files
# are equal to the linux-6.18 state again. Also a path check over sm6125.c.
set -uo pipefail
export PATH=/mnt/ram/gt6_r7_icc/venv/bin:~/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125/bin:$PATH
S=/mnt/ram/gt6_r7_icc
W=$S/wt
B=$S/build-gt6net-icc
P=$S/linux-6.18
DT=arch/arm64/boot/dts/qcom
cd "$W"
cp "$DT/sm6125.dtsi" "$S/sm6125.dtsi.before"
cp "$DT/sm6125-aucar-gt6.dts" "$S/board.dts.before"
echo "=== path check (BFS over the sm6125.c links)"
python3 -I "$S/icc_path_check.py" drivers/interconnect/qcom/sm6125.c \
	xm_ufs_mem ebi apps_proc qhs_ufs_mem_cfg xm_usb3_0 ebi apps_proc qhs_usb3 \
	qup0_core_master qup0_core_slave apps_proc qhs_qup0 qxm_mdp0 ebi
echo "path check rc=$?"
for v in B1 B2; do
	echo "=== variant $v"
	git apply --check "$S/proposed_consumers_sm6125_dtsi.diff" && git apply "$S/proposed_consumers_sm6125_dtsi.diff"
	echo "apply sm6125.dtsi diff rc=$?"
	if [ "$v" = B2 ]; then
		git apply --check "$S/proposed_uart4_board_dts.diff" && git apply "$S/proposed_uart4_board_dts.diff"
		echo "apply board DTS diff rc=$?"
	fi
	diff -u --label a/$DT/sm6125.dtsi --label b/$DT/sm6125.dtsi "$S/sm6125.dtsi.before" "$DT/sm6125.dtsi" > "$S/logs/${v}_sm6125_dtsi.udiff"
	diff -u --label a/$DT/sm6125-aucar-gt6.dts --label b/$DT/sm6125-aucar-gt6.dts "$S/board.dts.before" "$DT/sm6125-aucar-gt6.dts" > "$S/logs/${v}_board_dts.udiff"
	rm -f "$B/$DT/sm6125-aucar-gt6.dtb"
	make O="$B" ARCH=arm64 LLVM=1 -j48 W=1 CHECK_DTBS=y qcom/sm6125-aucar-gt6.dtb > "$S/logs/dtbs_check_$v.log" 2>&1
	echo "dtbs_check $v rc=$?"
	sed -E "s#$W/##; s#$B/##" "$S/logs/dtbs_check_$v.log" | grep -E 'Warning|warning|error|from schema|: ' | grep -v -E '^make|DTC|SCHEMA|gunyah-cma-mem.yaml: ignoring' | sed -E 's/sm6125\.dtsi:[0-9]+\.[0-9]+-[0-9]+\.[0-9]+:/sm6125.dtsi:L:/; s/sm6125-aucar-gt6\.dts:[0-9]+\.[0-9]+-[0-9]+\.[0-9]+:/sm6125-aucar-gt6.dts:L:/' | sort > "$S/logs/dtbs_$v.norm"
	echo "--- diff of normalized messages: with 0015 -> $v (empty = no new message)"
	diff "$S/logs/dtbs_with.norm" "$S/logs/dtbs_$v.norm"
	echo "diff rc=$?"
	"$B/scripts/dtc/dtc" -I dtb -O dts -q "$B/$DT/sm6125-aucar-gt6.dtb" > "$S/dtb_$v.dts"
	echo "--- consumers in the DTB"
	grep -n -B1 -A1 'interconnects = ' "$S/dtb_$v.dts" | grep -v -- '--'
	grep -n -A1 'interconnect-names' "$S/dtb_$v.dts"
	cp "$B/$DT/sm6125-aucar-gt6.dtb" "$S/sm6125-aucar-gt6_$v.dtb"
	if [ "$v" = B2 ]; then
		git apply -R "$S/proposed_uart4_board_dts.diff"; echo "reverse board DTS diff rc=$?"
	fi
	git apply -R "$S/proposed_consumers_sm6125_dtsi.diff"; echo "reverse sm6125.dtsi diff rc=$?"
	cmp "$DT/sm6125.dtsi" "$S/sm6125.dtsi.before" && echo "sm6125.dtsi equal to the state before the test"
	cmp "$DT/sm6125-aucar-gt6.dts" "$P/$DT/sm6125-aucar-gt6.dts" && echo "board DTS equal to linux-6.18 source"
done
echo "=== DTB rebuild without the proposal"
rm -f "$B/$DT/sm6125-aucar-gt6.dtb"
make O="$B" ARCH=arm64 LLVM=1 -j48 W=1 qcom/sm6125-aucar-gt6.dtb > /dev/null 2>&1
cmp "$B/$DT/sm6125-aucar-gt6.dtb" "$S/sm6125-aucar-gt6_with0015.dtb" && echo "DTB equal to the DTB with 0015"
sha256sum "$S"/sm6125-aucar-gt6_*.dtb
echo "m10 done"
