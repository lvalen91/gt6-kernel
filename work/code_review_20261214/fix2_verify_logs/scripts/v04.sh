#!/bin/bash
# V04: disassemble reset_camera2 and zxw_io_resume in vmlinux54.elf; resolve bl targets with kallsyms
B=~/kernel/review/build-verify3/bin; E=$B/vmlinux54.elf; K=$B/kallsyms_54.map
echo "sha256 $(sha256sum $E | cut -c1-64)"
echo "== program headers"; aarch64-linux-gnu-readelf -lW $E | sed -n '1,30p'
echo "== section of 0xffffff80088b57e0"; aarch64-linux-gnu-readelf -SW $E | grep -E " \.text|\.head|Name"
dis() { # name start end
  echo "== $1 $2-$3"
  aarch64-linux-gnu-objdump -d --no-show-raw-insn --start-address=$2 --stop-address=$3 $E | grep -E '^ *ffff|^ffff' | while IFS= read -r l; do
    t=$(echo "$l" | grep -oE '\bbl\s+ffffff[0-9a-f]+' | awk '{print $2}')
    if [ -n "$t" ]; then s=$(grep -m1 "^$t " $K | awk '{print $3}'); echo "$l    ; -> ${s:-?}"; else echo "$l"; fi
  done
}
dis reset_camera2 0xffffff80088b57e0 0xffffff80088b5838
dis zxw_io_resume 0xffffff80088b6bc0 0xffffff80088b6c78
dis zxw_io_suspend 0xffffff80088b6ad0 0xffffff80088b6bc0
echo "== msleep calls in zxw_io_resume:"; aarch64-linux-gnu-objdump -d --start-address=0xffffff80088b6bc0 --stop-address=0xffffff80088b6c78 $E | grep -c "bl.*ffffff8008163100"
echo "== msleep calls in reset_camera2:"; aarch64-linux-gnu-objdump -d --start-address=0xffffff80088b57e0 --stop-address=0xffffff80088b5838 $E | grep -c "bl.*ffffff8008163100"
