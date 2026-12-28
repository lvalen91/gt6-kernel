#!/bin/bash
# Round 7 ICC check (R02), step 5: W=1 build of the provider with CONFIG_WERROR=y
# (the round 6 image 2 config has CONFIG_WERROR=y) in a separate build dir, so that
# the full image build dir stays as built. Then a negative control: one unused
# static variable in a temporary copy of sm6125.c must stop the W=1 build.
set -uo pipefail
export PATH=~/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125/bin:$PATH
S=/mnt/ram/gt6_r7_icc
W=$S/wt
B=$S/build-w1
P=$S/linux-6.18
export KBUILD_BUILD_USER=gt6 KBUILD_BUILD_HOST=build
export KBUILD_BUILD_TIMESTAMP="Thu Dec 24 00:00:00 UTC 2026"
test ! -e "$B" || { echo "build dir $B exists; stop"; exit 1; }
mkdir -p "$B"
cp "$S/build-gt6net-icc/.config" "$B/.config"
cd "$W"
make O="$B" ARCH=arm64 LLVM=1 olddefconfig > /dev/null
grep -n -E '^CONFIG_(WERROR|INTERCONNECT_QCOM_SM6125)=' "$B/.config"
cmp "$B/.config" "$S/build-gt6net-icc/.config" && echo "config equal to the image build config"
echo "=== W=1 drivers/interconnect/qcom/ (all objects of the directory)"
make O="$B" ARCH=arm64 LLVM=1 -j48 W=1 drivers/interconnect/qcom/ > "$S/logs/w1_dir.log" 2>&1
rc=$?
echo "make W=1 drivers/interconnect/qcom/ rc=$rc"
grep -E 'sm6125|warning:|error:' "$S/logs/w1_dir.log"
echo "warning: lines $(grep -c 'warning:' "$S/logs/w1_dir.log"), error: lines $(grep -c 'error:' "$S/logs/w1_dir.log")"
echo "=== W=1 rebuild of sm6125.o only (V=1 shows the flags)"
rm -f "$B/drivers/interconnect/qcom/sm6125.o"
make O="$B" ARCH=arm64 LLVM=1 W=1 V=1 drivers/interconnect/qcom/sm6125.o > "$S/logs/w1_obj.log" 2>&1
rc=$?
echo "make W=1 sm6125.o rc=$rc"
grep -o -E ' -Werror( |$)| -Wextra | -Wunused | -Wmissing-prototypes | -Wmissing-declarations ' "$S/logs/w1_obj.log" | sort | uniq -c
echo "warning: lines $(grep -c 'warning:' "$S/logs/w1_obj.log"), error: lines $(grep -c 'error:' "$S/logs/w1_obj.log")"
ls -la "$B/drivers/interconnect/qcom/sm6125.o"
echo "=== negative control: unused static variable"
cp "$W/drivers/interconnect/qcom/sm6125.c" "$S/sm6125.c.orig"
printf '\nstatic int gt6_w1_negative_control;\n' >> "$W/drivers/interconnect/qcom/sm6125.c"
make O="$B" ARCH=arm64 LLVM=1 W=1 drivers/interconnect/qcom/sm6125.o > "$S/logs/w1_neg.log" 2>&1
echo "make W=1 sm6125.o with the unused variable rc=$? (expected: not 0)"
grep -E 'warning:|error:' "$S/logs/w1_neg.log"
cp "$S/sm6125.c.orig" "$W/drivers/interconnect/qcom/sm6125.c"
cmp "$W/drivers/interconnect/qcom/sm6125.c" "$P/drivers/interconnect/qcom/sm6125.c" && echo "sm6125.c restored, equal to linux-6.18 source"
rm -f "$S/sm6125.c.orig"
make O="$B" ARCH=arm64 LLVM=1 W=1 drivers/interconnect/qcom/sm6125.o > "$S/logs/w1_obj2.log" 2>&1
echo "make W=1 sm6125.o after restore rc=$?"
echo "m5 done"
