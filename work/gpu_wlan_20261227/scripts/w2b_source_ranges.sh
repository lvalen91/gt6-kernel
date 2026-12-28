#!/bin/bash
# R03 round 7: pristine ACK line ranges (git show HEAD:<path>) that the R03
# tables cite. Read-only on the clean clone at 58e1a36bc54c.
cd "$HOME/gt6-gki-study/ack" || exit 1
echo "# ACK HEAD $(git rev-parse HEAD); status lines $(git status --porcelain | wc -l)"
echo "# blob HEAD:drivers/soc/qcom/qcom_pd_mapper.c $(git rev-parse HEAD:drivers/soc/qcom/qcom_pd_mapper.c)"
s() { echo "--- $1:$2-$3"; git show "HEAD:$1" | awk -v a="$2" -v b="$3" 'NR>=a && NR<=b {printf "%d\t%s\n", NR, $0}'; }
s drivers/soc/qcom/qcom_pd_mapper.c 254 260
s drivers/soc/qcom/qcom_pd_mapper.c 353 360
s drivers/soc/qcom/qcom_pd_mapper.c 472 480
s drivers/soc/qcom/qcom_pd_mapper.c 572 580
s drivers/soc/qcom/qcom_pd_mapper.c 610 622
s drivers/gpu/drm/msm/adreno/a6xx_catalog.c 673 706
s drivers/gpu/drm/msm/adreno/a6xx_gpu.c 1476 1502
s drivers/gpu/drm/msm/adreno/a6xx_gpu.c 2050 2070
s drivers/gpu/drm/msm/adreno/a6xx_gpu.c 2503 2530
s drivers/gpu/drm/msm/adreno/a6xx_gpu.c 2700 2716
s drivers/gpu/drm/msm/adreno/adreno_gpu.c 518 540
s drivers/gpu/drm/msm/adreno/adreno_gpu.c 591 596
s drivers/gpu/drm/msm/adreno/adreno_device.c 270 277
s drivers/gpu/drm/msm/msm_drv.c 52 67
s drivers/gpu/drm/msm/msm_drv.c 200 211
s drivers/gpu/drm/msm/msm_drv.c 1042 1069
s drivers/gpu/drm/msm/msm_drv.c 1085 1105
s drivers/gpu/drm/msm/Kconfig 61 70
s Documentation/devicetree/bindings/display/msm/gpu.yaml 55 66
s Documentation/devicetree/bindings/display/msm/gpu.yaml 353 390
s drivers/regulator/qcom_smd-regulator.c 633 660
s drivers/regulator/qcom_smd-regulator.c 841 864
s include/dt-bindings/power/qcom-rpmpd.h 203 212
s arch/arm64/boot/dts/qcom/sm6125.dtsi 222 254
s arch/arm64/boot/dts/qcom/sm6125.dtsi 304 307
s arch/arm64/boot/dts/qcom/sm6125.dtsi 329 332
s arch/arm64/boot/dts/qcom/sm6115.dtsi 2999 3020
s drivers/net/wireless/ath/ath10k/snoc.c 44 56
s drivers/net/wireless/ath/ath10k/snoc.c 1076 1090
s drivers/net/wireless/ath/ath10k/snoc.c 1355 1372
s drivers/net/wireless/ath/ath10k/snoc.c 1529 1540
s drivers/net/wireless/ath/ath10k/snoc.c 1796 1820
s drivers/net/wireless/ath/ath10k/qmi.c 50 60
s drivers/net/wireless/ath/ath10k/qmi.c 88 96
s drivers/net/wireless/ath/ath10k/qmi.c 1080 1090
s drivers/net/wireless/ath/ath10k/core.c 1160 1180
s drivers/net/wireless/ath/ath10k/core.c 1562 1596
s drivers/net/wireless/ath/ath10k/core.c 1625 1658
s drivers/net/wireless/ath/ath10k/core.c 1676 1684
s drivers/net/wireless/ath/ath10k/core.c 2206 2232
s drivers/net/wireless/ath/ath10k/hw.h 123 126
s drivers/remoteproc/qcom_q6v5_pas.c 1490 1500
s drivers/iommu/arm/arm-smmu/arm-smmu-qcom.c 715 718
