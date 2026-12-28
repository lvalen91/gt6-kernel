#!/bin/bash
# Round 7 (macpro): full W=1 kernel build of 7a and 7b with CONFIG_WERROR=y (from .config),
# in separate build dirs with a copy of the image .config. The image kernel of m7 is built
# without W=1, as in round 6; this build is the W=1 gate. Same KBUILD_BUILD_* values.
set -uo pipefail
export PATH=~/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125/bin:$PATH
S=/mnt/ram/gt6_r7
L=$S/logs
export KBUILD_BUILD_USER=gt6 KBUILD_BUILD_HOST=build
export KBUILD_BUILD_TIMESTAMP="Thu Dec 24 00:00:00 UTC 2026"
for v in 7a 7b; do
	B=$S/build-r$v-w1
	rm -rf "$B"
	mkdir -p "$B"
	cp "$S/build-r$v/.config" "$B/.config"
	cd "$S/wt$v"
	make O="$B" ARCH=arm64 LLVM=1 olddefconfig > /dev/null
	cmp "$B/.config" "$S/build-r$v/.config" && echo "r$v-w1 .config = image .config"
	date -u +"r$v W=1 build start %FT%TZ"
	make O="$B" ARCH=arm64 LLVM=1 W=1 -j48 Image > "$L/build_w1_r$v.log" 2>&1
	echo "r$v make W=1 Image rc=$?"
	date -u +"r$v W=1 build end %FT%TZ"
	echo "r$v W=1: 'warning:' lines $(grep -c 'warning:' "$L/build_w1_r$v.log"), 'error:' lines $(grep -c 'error:' "$L/build_w1_r$v.log")"
	echo "r$v W=1: compiler diagnostics with a [-W...] flag: $(grep -cE '(warning|error): .*\[-W' "$L/build_w1_r$v.log")"
	grep -E '(warning|error):' "$L/build_w1_r$v.log" | head -40
	if [ -f "$B/arch/arm64/boot/Image" ]; then
		sha256sum "$B/arch/arm64/boot/Image" "$S/out_r$v/Image"
		cmp -s "$B/arch/arm64/boot/Image" "$S/out_r$v/Image" && echo "r$v W=1 Image = image Image (m7)" || echo "r$v W=1 Image differs from the m7 Image"
	fi
done
echo "m8 done"
