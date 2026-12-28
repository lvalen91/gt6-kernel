#!/bin/bash
# Round 7 ICC check (R02), step 4: full image 2 build (Image, Image.gz, vmlinux) with
# the provider built in, D44 build values as round 6, Android clang r596125 (D70).
set -uo pipefail
C=~/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125
export PATH=$C/bin:$PATH
S=/mnt/ram/gt6_r7_icc
W=$S/wt
B=$S/build-gt6net-icc
O=$S/out_gt6net_icc
export KBUILD_BUILD_USER=gt6 KBUILD_BUILD_HOST=build
export KBUILD_BUILD_TIMESTAMP="Thu Dec 24 00:00:00 UTC 2026"
clang --version | head -1
ld.lld --version
cd "$W"
date -u +"build start %FT%TZ"
make O="$B" ARCH=arm64 LLVM=1 -j48 Image Image.gz > "$S/logs/build_gt6net_icc.log" 2>&1
rc=$?
echo "make Image Image.gz rc=$rc"
date -u +"build end %FT%TZ"
echo "warning: lines $(grep -c 'warning:' "$S/logs/build_gt6net_icc.log"), error: lines $(grep -c 'error:' "$S/logs/build_gt6net_icc.log")"
test "$rc" = 0 || exit "$rc"
mkdir -p "$O"
cp "$B/arch/arm64/boot/Image" "$B/arch/arm64/boot/Image.gz" "$B/vmlinux" "$B/System.map" "$O/"
cp "$B/.config" "$O/kernel.config"
llvm-objcopy --strip-debug "$O/vmlinux" "$O/vmlinux.nodebug"
echo "llvm-objcopy --strip-debug rc=$?"
(cd "$O" && sha256sum Image Image.gz vmlinux vmlinux.nodebug kernel.config && stat -c "%n %s" Image Image.gz vmlinux vmlinux.nodebug kernel.config)
strings -a "$O/Image" | grep -m1 "Linux version"
echo "--- built objects in drivers/interconnect/qcom"
find "$B/drivers/interconnect/qcom" -name '*.o' | sed "s#^$B/##" | sort
echo "m4 done"
