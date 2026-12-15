#!/bin/bash
# usage: objbuild.sh <source worktree> <build dir> <tag> [LLVM=1]
# Build lt8918.o and pr2000.o with W=1. Print the warning count and the hashes.
S=$1; B=$2; TAG=$3; shift 3
cd "$S" || exit 1
rm -f "$B/drivers/media/i2c/lt8918.o" "$B/drivers/media/i2c/pr2000.o"
make O="$B" ARCH=arm64 "$@" -j"$(nproc)" W=1 drivers/media/i2c/lt8918.o drivers/media/i2c/pr2000.o > "$B/build_$TAG.log" 2>&1
rc=$?
echo "BUILD $TAG exit=$rc warning_lines=$(grep -c 'warning:' "$B/build_$TAG.log") error_lines=$(grep -c 'error:' "$B/build_$TAG.log")"
grep -A3 'warning:\|error:' "$B/build_$TAG.log" | head -40
sha256sum drivers/media/i2c/lt8918.c drivers/media/i2c/pr2000.c
cd "$B" || exit 1
sha256sum drivers/media/i2c/lt8918.o drivers/media/i2c/pr2000.o | sed "s/^/OBJ $TAG /"
OC=objcopy; [ "$1" = "LLVM=1" ] && OC=llvm-objcopy
for s in .text .rodata .data .init.text .exit.text; do
	$OC -O binary --only-section=$s drivers/media/i2c/lt8918.o "$B/sec.bin" 2>/dev/null && echo "SEC $TAG lt8918.o $s $(stat -c %s "$B/sec.bin") $(sha256sum < "$B/sec.bin" | cut -c1-64)"
done
cp drivers/media/i2c/lt8918.o "$B/lt8918_$TAG.o"
exit $rc
