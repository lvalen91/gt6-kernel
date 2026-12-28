#!/bin/bash
# R03 round 7: pristine ACK facts (git grep -n / git show HEAD:<path>) at 58e1a36bc54c.
# Read-only on the clean clone.
cd "$HOME/gt6-gki-study/ack" || exit 1
echo "# ACK HEAD $(git rev-parse HEAD); status lines $(git status --porcelain | wc -l)"
g() { echo "--- git grep -n -E '$1' HEAD -- $2"; git grep -n -E "$1" HEAD -- "$2"; echo "rc=$?"; }
s() { echo "--- git show HEAD:$1 | sed -n $2p (numbered)"; git show "HEAD:$1" | awk -v r="$2" 'BEGIN{split(r,a,",")} NR>=a[1] && NR<=a[2] {printf "%d\t%s\n", NR, $0}'; }
# pd-mapper
g 'sm6115_domains|qcom,sm6125|qcom,sm6115"|no support for the platform' drivers/soc/qcom/qcom_pd_mapper.c
# Adreno 610
g '0x06010000|a610_zap|ADRENO_QUIRK_ISDB_CPU_PREEMPT|gmu_wrapper|speedbins' drivers/gpu/drm/msm/adreno/a6xx_catalog.c
g 'ENOENT|adreno_read_speedbin|cx_mem|adreno_has_gmu_wrapper\(adreno_gpu\)\)' drivers/gpu/drm/msm/adreno/a6xx_gpu.c
g 'nvmem_cell|speed_bin|firmware-name|zap-shader|qcom_mdt_load|qcom_scm_pas|-ENODEV|ENOENT|zap_shader' drivers/gpu/drm/msm/adreno/adreno_gpu.c
g 'component_add|msm_gpu_probe|no_components|separate_gpu' drivers/gpu/drm/msm/adreno/adreno_device.c
g 'separate_gpu_kms|msm_gpu_no_components|aperture|remove_conflicting' drivers/gpu/drm/msm/msm_drv.c
g 'cx_dbgc' drivers/gpu/drm/msm/adreno/a6xx_gpu_state.c
g 'cx_mem|cx_dbgc|kgsl_3d0_reg_memory|adreno-610|adreno-gmu-wrapper|qcom,adreno-6\[0-9\]' Documentation/devicetree/bindings/display/msm/gpu.yaml
g 'sm6125-gpucc|qcom,sm6125' Documentation/devicetree/bindings/clock/qcom,sm6125-gpucc.yaml
g 'sm6125-smmu-500|adreno-smmu' Documentation/devicetree/bindings/iommu/arm,smmu.yaml
g 'config SM_GPUCC_6125|config DRM_MSM$|config DRM_MSM_GPU|depends on' drivers/clk/qcom/Kconfig
g 'config DRM_MSM|depends on|select ' drivers/gpu/drm/msm/Kconfig
# ath10k
g 'calibration-variant|qmi-board-id|qmi-chip-id|variant=|firmware-%d|ATH10K_FW_API_MAX|board-2.bin|fallback_boardname|board_name' drivers/net/wireless/ath/ath10k/core.c
g 'vdd-0.8-cx-mx|vdd-1.8-xo|vdd-1.3-rfa|vdd-3.3-ch0|msa-fixed-perm|qcom,snoc-host-cap|ath10k_modem_init|qcom_register_ssr_notifier|wifi-firmware|cxo_ref_clk_pin|qcom,wcn3990-wifi' drivers/net/wireless/ath/ath10k/snoc.c
g 'qcom_scm_assign_mem|msa_fixed_perm|WLFW_SERVICE_ID|qmi_add_lookup|wait_for|ath10k_qmi_event_server_arrive' drivers/net/wireless/ath/ath10k/qmi.c
g 'FW_DIR|WCN3990_HW_1_0_FW_DIR|WCN3990' drivers/net/wireless/ath/ath10k/hw.h
g 'calibration-variant|vdd-0.8-cx-mx|vdd-3.3-ch0|qcom,wcn3990-wifi|msa-fixed-perm|required' Documentation/devicetree/bindings/net/wireless/qcom,ath10k.yaml
# regulators and power levels
g 'pm6125|pm6125_' drivers/regulator/qcom_smd-regulator.c
g 'SM6125_VDDCX|RPM_SMD_LEVEL_(LOW_SVS|SVS|SVS_PLUS|NOM|NOM_PLUS|TURBO|TURBO_NO_CPR)\b' include/dt-bindings/power/qcom-rpmpd.h
# sm6125.dtsi anchors
g 'gpu_mem|wlan_msa_mem|rpmpd_opp_(low_svs|svs|svs_plus|nom|nom_plus|turbo|turbo_no_cpr)|mdss: |remoteproc|smp2p|rmtfs|apps_smmu: |qcom,sm6125"' arch/arm64/boot/dts/qcom/sm6125.dtsi
# remoteproc PAS compatibles
g 'qcom,sm6125|qcom,sm6115-mpss-pas|sm6115_mpss|qcom,sm6115-adsp' drivers/remoteproc/qcom_q6v5_pas.c
# sm6115 upstream reference nodes
g 'wifi: wifi@|qcom,wcn3990-wifi|msa-fixed-perm|calibration-variant|cx_mem|cx_dbgc|interconnects' arch/arm64/boot/dts/qcom/sm6115.dtsi
g 'calibration-variant|msa-fixed-perm|&wifi|vdd-.*-supply' arch/arm64/boot/dts/qcom/qrb4210-rb2.dts
