#!/bin/bash
# Round 7 (macpro): the full W=1 build of m8 stops at the first upstream object that fails
# with -Werror. This step continues it with make -k (keep going) in the same W=1 build dirs,
# lists every object that fails, and checks the C files that the project patches change.
# Then it builds those objects alone with W=1 (V=1 shows -Werror and -Wextra).
set -uo pipefail
export PATH=~/gt6_work/kleaf/ws/prebuilts/clang/host/linux-x86/clang-r596125/bin:$PATH
S=/mnt/ram/gt6_r7
L=$S/logs
export KBUILD_BUILD_USER=gt6 KBUILD_BUILD_HOST=build
export KBUILD_BUILD_TIMESTAMP="Thu Dec 24 00:00:00 UTC 2026"
for v in 7a 7b; do
	B=$S/build-r$v-w1
	W=$S/wt$v
	cd "$W"
	date -u +"r$v W=1 -k start %FT%TZ"
	make -k O="$B" ARCH=arm64 LLVM=1 W=1 -j48 Image > "$L/build_w1k_r$v.log" 2>&1
	echo "r$v make -k W=1 Image rc=$?"
	date -u +"r$v W=1 -k end %FT%TZ"
	grep -oE '\[[^]]*Makefile.build:[0-9]+: [^]]+\.o\] Error' "$L/build_w1k_r$v.log" | sed -E 's/.*: ([^ ]+\.o)\] Error/\1/' | sort -u > "$L/w1_failed_objects_r$v.txt"
	echo "r$v W=1 objects that fail: $(wc -l < "$L/w1_failed_objects_r$v.txt")"
	cat "$L/w1_failed_objects_r$v.txt"
	echo "r$v W=1 diagnostics by flag:"
	grep -oE '\[-Werror,-W[a-z0-9-]+\]' "$L/build_w1k_r$v.log" | sort | uniq -c | sort -rn
	echo "r$v kernel-doc warning lines (W=1 checkdoc): $(grep -cE '^[^ ]+\.[ch]:[0-9]+: warning:' "$L/build_w1k_r$v.log")"
	echo "--- r$v C files of the project patches 0001-0019 in this build"
	for c in drivers/gpu/drm/bridge/lontium-lt8911exb.c drivers/input/misc/zxw-io.c drivers/media/i2c/pr2000.c \
		drivers/media/i2c/lt8918.c drivers/i2c/busses/i2c-qcom-cci.c drivers/media/platform/qcom/camss/camss.c \
		drivers/nvmem/qfprom.c drivers/interconnect/qcom/sm6125.c drivers/soc/qcom/qcom_pd_mapper.c; do
		o=${c%.c}.o
		if [ -f "$B/$o" ]; then st=BUILT; else st=NOT-BUILT; fi
		if grep -qx "$o" "$L/w1_failed_objects_r$v.txt"; then f=FAILED; else f=no-error; fi
		echo "$c	$st	$f	diagnostics: $(grep -c "$c:" "$L/build_w1k_r$v.log")"
	done
	echo "--- r$v W=1 single objects of patched files (V=1)"
	objs="drivers/soc/qcom/qcom_pd_mapper.o drivers/nvmem/qfprom.o"
	[ "$v" = 7b ] && objs="$objs drivers/interconnect/qcom/sm6125.o"
	for o in $objs; do
		rm -f "$B/$o"
		make O="$B" ARCH=arm64 LLVM=1 W=1 V=1 "$o" > "$L/w1_obj_r${v}_$(basename "$o" .o).log" 2>&1
		echo "r$v make W=1 $o rc=$? warnings $(grep -c 'warning:' "$L/w1_obj_r${v}_$(basename "$o" .o).log") errors $(grep -c 'error:' "$L/w1_obj_r${v}_$(basename "$o" .o).log")"
		grep -m1 -oE ' -Werror( |$)' "$L/w1_obj_r${v}_$(basename "$o" .o).log" | head -1 | sed 's/^/  flag:/'
		grep -m1 -oE ' -Wextra( |$)' "$L/w1_obj_r${v}_$(basename "$o" .o).log" | head -1 | sed 's/^/  flag:/'
	done
done
echo "m8b done"
