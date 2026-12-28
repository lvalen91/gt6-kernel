#!/bin/bash
R=~/gt6_work/icc/run.sh
export KBUILD_BUILD_USER=gt6 KBUILD_BUILD_HOST=build KBUILD_BUILD_TIMESTAMP="Tue Dec 15 00:00:00 UTC 2026" OPENSSL_ENABLE_SHA1_SIGNATURES=1
A=~/gt6-gki-study/ack; W=~/gt6_work/icc/wt2; I=~/gt6_work/icc/in; F=~/gt6_work/icc/out-f; G=~/gt6_work/icc/out-g
VP="PATH=~/gt6_work/icc/venv/bin:\$PATH"
$R F01 "cd $A && git worktree add --detach $W HEAD && cd $W && git rev-parse HEAD && git status --short | wc -l && for p in 0001 0002 0003 0004 0005 0006 0007 0008 0009 0010 0011 0012 0013 0014; do echo == \$p; git apply $I/\$p-*.patch || exit 1; done && sha256sum $I/00*.patch && git status --short"
$R F02 "cd $W && make O=$F ARCH=arm64 LLVM=1 gki_defconfig && KCONFIG_CONFIG=$F/.config scripts/kconfig/merge_config.sh -m -O $F $F/.config $I/gt6_gki_candidate.fragment $I/gt6_icc.fragment && make O=$F ARCH=arm64 LLVM=1 olddefconfig && grep -n -E \"^(# )?CONFIG_(INTERCONNECT_QCOM(_SMD_RPM|_SM6125|_SM6115)?|DRM_SIMPLEDRM|APERTURE_HELPERS)[= ]\" $F/.config"
$R F03 "cd $W && $VP make O=$F ARCH=arm64 LLVM=1 -j46 W=1 CHECK_DTBS=y qcom/sm6125-aucar-gt6.dtb"
$R F04 "cd $W && git apply $I/0015-*.patch && git status --short arch/arm64/boot/dts/qcom/sm6125.dtsi && rm -f $F/arch/arm64/boot/dts/qcom/sm6125-aucar-gt6.dtb && $VP make O=$F ARCH=arm64 LLVM=1 -j46 W=1 CHECK_DTBS=y qcom/sm6125-aucar-gt6.dtb"
$R F05 "cd $W && make O=$F ARCH=arm64 LLVM=1 -j46 Image modules dtbs"
$R F06 "cd $W && make O=$F ARCH=arm64 LLVM=1 -j46 W=1 drivers/interconnect/qcom/sm6125.o"
$R F07 "cd $W && make O=$F ARCH=arm64 LLVM=1 -j46 modules && ls -la $F/drivers/interconnect/qcom/qnoc-sm6125.ko && sha256sum $F/drivers/interconnect/qcom/qnoc-sm6125.ko $F/vmlinux $F/arch/arm64/boot/Image $F/arch/arm64/boot/dts/qcom/sm6125-aucar-gt6.dtb"
$R F08 "cd $W && make O=$G ARCH=arm64 LLVM=1 gki_defconfig && KCONFIG_CONFIG=$G/.config scripts/kconfig/merge_config.sh -m -O $G $G/.config $I/gt6_gki_candidate_nosimpledrm.fragment $I/gt6_icc.fragment && make O=$G ARCH=arm64 LLVM=1 olddefconfig && grep -n -E \"^(# )?CONFIG_(INTERCONNECT_QCOM_SM6125|DRM_SIMPLEDRM|APERTURE_HELPERS)[= ]\" $G/.config && make O=$G ARCH=arm64 LLVM=1 -j46 Image modules"
echo ALLDONE > ~/gt6_work/icc/logs/final.done
