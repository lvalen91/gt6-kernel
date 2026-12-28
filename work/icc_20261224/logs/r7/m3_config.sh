#!/bin/bash
# Round 7 ICC check (R02), step 3: image 2 config = round 6 image 2 .config
# (/mnt/ram/gt6_r6/build-gt6net/.config) + CONFIG_INTERCONNECT_QCOM_SM6125=y,
# then olddefconfig with the Android clang r596125 (D70).
set -euo pipefail
export PATH=~/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125/bin:$PATH
S=/mnt/ram/gt6_r7_icc
W=$S/wt
B=$S/build-gt6net-icc
R6=/mnt/ram/gt6_r6/build-gt6net/.config
test ! -e "$B" || { echo "build dir $B exists; stop"; exit 1; }
mkdir -p "$B"
sha256sum "$R6"
cp "$R6" "$B/.config"
cp "$R6" "$S/r6_gt6net.config"
cd "$W"
scripts/config --file "$B/.config" --enable INTERCONNECT_QCOM_SM6125
make O="$B" ARCH=arm64 LLVM=1 olddefconfig
echo "--- diff round 6 .config -> round 7 icc .config (exit 1 = differs)"
diff "$S/r6_gt6net.config" "$B/.config" || true
grep -n -E '^(# )?CONFIG_(INTERCONNECT_QCOM_SM6125|INTERCONNECT_QCOM_SMD_RPM|INTERCONNECT_QCOM|QCOM_SMD_RPM|WERROR|MODULES)[= ]' "$B/.config"
sha256sum "$B/.config"
echo "m3 done rc=0"
