#!/bin/bash
# R03 round 7 (macpro): DTB content checks of out_A/out_B, the qcom_scm users in
# vmlinux, and the node list that 0016-0018 add (A0 -> A, B0 -> B).
set -uo pipefail
export PATH=$HOME/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125/bin:$PATH
R=/mnt/ram/gt6_r7_gw
for t in A B A0 B0; do
	dtb=$R/b$t/arch/arm64/boot/dts/qcom/sm6125-aucar-gt6.dtb
	"$R/bA/scripts/dtc/dtc" -I dtb -O dts -q "$dtb" > "$R/logs/w7_dtb_$t.dts"
	echo "$t dtc -I dtb rc=$? sha256 $(sha256sum "$dtb" | cut -c1-64)"
done
echo "--- nodes of A and B (fdtget): compatible, status, reg"
for t in A B; do
	dtb=$R/b$t/arch/arm64/boot/dts/qcom/sm6125-aucar-gt6.dtb
	for n in /soc@0/gpu@5900000 /soc@0/gmu@596a000 /soc@0/clock-controller@5990000 /soc@0/iommu@59a0000 /soc@0/wifi@c800000 /soc@0/display-subsystem@5e00000 /soc@0/remoteproc@6080000; do
		c=$(fdtget -t s "$dtb" "$n" compatible 2>&1 | tr '\n' ' ')
		s=$(fdtget -t s "$dtb" "$n" status 2>&1)
		r=$(fdtget -t x "$dtb" "$n" reg 2>&1 | tr '\n' ' ')
		echo "$t $n compatible=[$c] status=[$s] reg=[$r]"
	done
	echo "$t /compatible=[$(fdtget -t s "$dtb" / compatible | tr '\n' ' ')]"
	echo "$t gpu zap-shader firmware-name=[$(fdtget -t s "$dtb" /soc@0/gpu@5900000/zap-shader firmware-name 2>&1)] memory-region phandle=[$(fdtget -t x "$dtb" /soc@0/gpu@5900000/zap-shader memory-region 2>&1)] gpu_mem phandle=[$(fdtget -t x "$dtb" /reserved-memory/memory@57115000 phandle 2>&1)]"
	echo "$t wifi memory-region=[$(fdtget -t x "$dtb" /soc@0/wifi@c800000 memory-region 2>&1)] wlan_msa_mem phandle=[$(fdtget -t x "$dtb" /reserved-memory/memory@53300000 phandle 2>&1)] calibration-variant=[$(fdtget -t s "$dtb" /soc@0/wifi@c800000 qcom,calibration-variant 2>&1)] interrupts(cells)=[$(fdtget -t u "$dtb" /soc@0/wifi@c800000 interrupts 2>&1 | wc -w)] iommus=[$(fdtget -t x "$dtb" /soc@0/wifi@c800000 iommus 2>&1)]"
	for l in l8 l16 l17 l23; do
		p=/soc@0/remoteproc/glink-edge/rpm-requests/regulators-0/$l
		echo "$t $l min=$(fdtget -t u "$dtb" "$p" regulator-min-microvolt 2>&1) max=$(fdtget -t u "$dtb" "$p" regulator-max-microvolt 2>&1)"
	done
	echo "$t msa-fixed-perm present: $(fdtget "$dtb" /soc@0/wifi@c800000 qcom,msa-fixed-perm > /dev/null 2>&1 && echo yes || echo no)"
done
echo "--- node paths added by 0016-0018 (A0 -> A) and (B0 -> B)"
for p in "A0 A" "B0 B"; do
	set -- $p
	diff <(fdtget -l -d "$R/b$1/arch/arm64/boot/dts/qcom/sm6125-aucar-gt6.dtb" / > /dev/null 2>&1; grep -E '^\s*[a-z].*\{$' "$R/logs/w7_dtb_$1.dts" | sed 's/^[[:space:]]*//' | sort) <(grep -E '^\s*[a-z].*\{$' "$R/logs/w7_dtb_$2.dts" | sed 's/^[[:space:]]*//' | sort) | grep '^[<>]'
	echo "($1 -> $2 done)"
done
echo "--- A vs B DTB source difference (lines)"
diff "$R/logs/w7_dtb_A.dts" "$R/logs/w7_dtb_B.dts" | grep -c '^[<>]'
echo "--- qcom_scm callers in the GPU, WLAN and pd-mapper objects (llvm-nm -u)"
for t in A B; do
	for o in drivers/gpu/drm/msm/msm.o drivers/net/wireless/ath/ath10k/ath10k_snoc.o drivers/net/wireless/ath/ath10k/ath10k_core.o drivers/soc/qcom/qcom_pd_mapper.o drivers/clk/qcom/gpucc-sm6125.o; do
		f=$R/b$t/$o
		if [ -e "$f" ]; then echo "$t $o: $(llvm-nm -u "$f" | awk '{print $NF}' | grep -E '^qcom_scm' | sort -u | tr '\n' ' ')"; else echo "$t $o: NOT BUILT"; fi
	done
done
echo "--- qcom_scm functions defined in vmlinux A"
llvm-nm "$R/out_A/vmlinux.nodebug" | awk '$2 ~ /^[Tt]$/ {print $3}' | grep -E '^qcom_scm_' | sort > "$R/logs/w7_scm_defined_A.txt"
wc -l < "$R/logs/w7_scm_defined_A.txt"
echo "w7 done"
