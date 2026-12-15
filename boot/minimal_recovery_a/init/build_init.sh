#!/bin/bash
# Build the static aarch64 /init (nolibc) and the initramfs for the
# GT6-CAR minimal recovery_a test image.
# Run in the Lima VM gt6-dev:
#   bash build_init.sh <init source dir> <out dir>
# Inputs: ~/kernel/trees/ack-6.18 (nolibc), ~/kernel/build-ack618-gt6min
# (kernel build: UAPI headers and usr/gen_init_cpio).
# No network access. No busybox.
set -euo pipefail

SRC_DIR=${1:?init source dir}
OUT=${2:?out dir}
KSRC=~/kernel/trees/ack-6.18
KBUILD=~/kernel/build-ack618-gt6min
HDR=$KBUILD/uapi-hdr

mkdir -p "$OUT"

# 1. UAPI headers for nolibc (arm64).
make -C "$KSRC" O="$KBUILD" ARCH=arm64 LLVM=1 headers_install INSTALL_HDR_PATH="$HDR" >/dev/null

# 2. Static init with nolibc. W flags: show all warnings.
clang --target=aarch64-linux-gnu -fuse-ld=lld -static -nostdlib -ffreestanding \
	-fno-stack-protector -fno-asynchronous-unwind-tables -Os -Wall -Wextra \
	-I "$KSRC/tools/include/nolibc" -I "$HDR/include" -include nolibc.h \
	-o "$OUT/init" "$SRC_DIR/gt6min_init.c"
llvm-strip "$OUT/init" 2>/dev/null || strip "$OUT/init" 2>/dev/null || true

# 3. initramfs list for the kernel tool gen_init_cpio (no root needed).
cat > "$OUT/initramfs.list" <<EOF
dir /dev 0755 0 0
nod /dev/console 0600 0 0 c 5 1
dir /proc 0755 0 0
dir /sys 0755 0 0
file /init $OUT/init 0755 0 0
EOF
"$KBUILD/usr/gen_init_cpio" -t 0 "$OUT/initramfs.list" > "$OUT/initramfs.cpio"
gzip -9 -n -c "$OUT/initramfs.cpio" > "$OUT/initramfs.cpio.gz"

file "$OUT/init"
sha256sum "$OUT/init" "$OUT/initramfs.cpio" "$OUT/initramfs.cpio.gz"
