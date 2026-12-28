#!/bin/bash
R=~/gt6_work/icc/run.sh
export KBUILD_BUILD_USER=gt6 KBUILD_BUILD_HOST=build KBUILD_BUILD_TIMESTAMP="Tue Dec 15 00:00:00 UTC 2026" OPENSSL_ENABLE_SHA1_SIGNATURES=1
W=~/gt6_work/icc/wt; O=~/gt6_work/icc/out; I=~/gt6_work/icc/in
$R B03 "cd $W && make O=$O ARCH=arm64 LLVM=1 gki_defconfig && KCONFIG_CONFIG=$O/.config scripts/kconfig/merge_config.sh -m -O $O $O/.config $I/gt6_gki_candidate.fragment $I/gt6_icc.fragment && make O=$O ARCH=arm64 LLVM=1 olddefconfig && grep -n -E \"^(# )?CONFIG_INTERCONNECT_QCOM(_SMD_RPM|_SM6125|_SM6115)?[= ]\" $O/.config"
$R B04 "cd $W && make O=$O ARCH=arm64 LLVM=1 -j46 Image modules dtbs"
echo ALLDONE > ~/gt6_work/icc/logs/build.done
