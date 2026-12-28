#!/bin/bash
# R03 round 7 (macpro): addendum to w7_post.sh with the correct regulator node
# path and the built-in object names (=y builds have no msm.o or ath10k_*.o).
set -uo pipefail
export PATH=$HOME/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125/bin:$PATH
R=/mnt/ram/gt6_r7_gw
for t in A B; do
	dtb=$R/b$t/arch/arm64/boot/dts/qcom/sm6125-aucar-gt6.dtb
	for l in l8 l16 l17 l23; do
		p=/remoteproc/glink-edge/rpm-requests/regulators-0/$l
		echo "$t $l min=$(fdtget -t u "$dtb" "$p" regulator-min-microvolt 2>&1) max=$(fdtget -t u "$dtb" "$p" regulator-max-microvolt 2>&1) allow-set-load=$(fdtget "$dtb" "$p" regulator-allow-set-load > /dev/null 2>&1 && echo yes || echo no)"
	done
	echo "$t wifi supplies: $(for s in vdd-0.8-cx-mx-supply vdd-1.8-xo-supply vdd-1.3-rfa-supply vdd-3.3-ch0-supply; do printf '%s=%s ' "$s" "$(fdtget -t x "$dtb" /soc@0/wifi@c800000 "$s" 2>&1)"; done)"
	echo "$t regulator phandles: $(for l in l8 l16 l17 l23; do printf '%s=%s ' "$l" "$(fdtget -t x "$dtb" /remoteproc/glink-edge/rpm-requests/regulators-0/$l phandle 2>&1)"; done)"
	for o in drivers/gpu/drm/msm/adreno/adreno_gpu.o drivers/gpu/drm/msm/adreno/a6xx_gpu.o drivers/gpu/drm/msm/adreno/a5xx_gpu.o drivers/gpu/drm/msm/hdmi/hdmi_hdcp.o drivers/net/wireless/ath/ath10k/qmi.o drivers/net/wireless/ath/ath10k/snoc.o drivers/soc/qcom/qcom_pd_mapper.o drivers/clk/qcom/gpucc-sm6125.o; do
		f=$R/b$t/$o
		if [ -e "$f" ]; then echo "$t $o: $(llvm-nm -u "$f" | awk '{print $NF}' | grep -E '^qcom_scm' | sort -u | tr '\n' ' ')"; else echo "$t $o: NOT BUILT"; fi
	done
done
echo "w7b done"
