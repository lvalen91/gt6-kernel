#!/bin/bash
# Round 8 (macpro): the W=1 -Werror gate for the files that the project patches change (D72).
# Separate build dirs with the image .config; make W=1 V=1 (CONFIG_WERROR=y) of the object or, for
# the msm driver, of its directory (the generated register headers need the msm Makefile).
# D72: a W=1 error in an upstream file that no project patch changes is not a gate failure.
set -uo pipefail
export PATH=~/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125/bin:$PATH
S=/mnt/ram/gt6_r8
P=$S/linux-6.18
L=$S/logs
rc=0
export KBUILD_BUILD_USER=gt6 KBUILD_BUILD_HOST=build
export KBUILD_BUILD_TIMESTAMP="Thu Dec 24 00:00:00 UTC 2026"
for v in 8a 8b; do
	ICC=""
	[ "$v" = 8b ] && ICC="$P/soc_icc/0014-*.patch $P/soc_icc/0015-*.patch $P/soc_icc/0019-*.patch"
	LIST=$(cat "$P"/0001-*.patch "$P"/0002-*.patch "$P"/0003-*.patch "$P"/soc_camera/*.patch "$P"/0007-*.patch \
		"$P"/0008-*.patch "$P"/0009-*.patch "$P"/0010-*.patch "$P"/soc_thermal/*.patch "$P"/0013-*.patch \
		"$P"/soc_gpu_wlan/*.patch $ICC "$S"/patches/F000[1-4]-*.patch "$S"/patches/F000[678]-*.patch |
		grep '^diff --git ' | awk '{print $3}' | sed 's#^a/##' | grep '\.c$' | sort -u)
	echo "=== r$v: $(echo "$LIST" | wc -l) .c files that the patches change"
	B=$S/build-r$v-w1
	rm -rf "$B"
	mkdir -p "$B"
	cp "$S/build-r$v/.config" "$B/.config"
	cd "$S/wt$v" || exit 1
	make O="$B" ARCH=arm64 LLVM=1 olddefconfig > /dev/null
	cmp "$B/.config" "$S/build-r$v/.config" && echo "r$v-w1 .config = image .config"
	for c in $LIST; do
		o=${c%.c}.o
		if [ ! -f "$S/build-r$v/$o" ]; then
			echo "r$v	$c	NOT-COMPILED in the image kernel"
			continue
		fi
		case "$c" in
		drivers/gpu/drm/msm/*) t=drivers/gpu/drm/msm/ ;;
		*) t=$o ;;
		esac
		log=$L/w1_r${v}_$(echo "${c%.c}" | tr / _).log
		make -k O="$B" ARCH=arm64 LLVM=1 W=1 V=1 -j48 "$t" > "$log" 2>&1
		r=$?
		if [ -f "$B/$o" ]; then b=BUILT; else b=NOT-BUILT; rc=1; fi
		n=$(grep -cE "(^|/)$c:[0-9]+:[0-9]*:? (warning|error):" "$log")
		[ "$n" = 0 ] || rc=1
		k=$(grep -iE "warning" "$log" | grep -vE "(warning|error): .*\[-W" | grep -cF "$c:")
		f=$(grep -F "$c" "$log" | grep -m1 -E " -c " | grep -oE " -(Werror|Wextra)( |$)" | tr -d ' ' | sort -u | paste -sd, -)
		echo "r$v	$c	make rc=$r	$b	diagnostics for this file: $n	kernel-doc lines: $k	flags: $f"
	done
done
echo "m8 done rc=$rc"
exit $rc
