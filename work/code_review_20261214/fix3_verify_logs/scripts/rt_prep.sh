#!/bin/bash
# Copy the fix3 QEMU inputs (initramfs, dtb, share) into build-verify4/harness. No write into fix3 dirs.
set -eu
H=~/kernel/review/fix3-harness; V=~/kernel/review/build-verify4/harness
rm -rf $V; mkdir -p $V/q/logs
cp -a $H/q/initramfs.cpio.gz $H/q/dtb $V/q/
cp -a $H/q/share $V/q/share
rm -rf $V/q/share/results; mkdir -p $V/q/share/results
sed -e "s#~/kernel/review/fix3-harness/q#$V/q#" -e 's#Q/logs/console#Q/logs/console#' $H/qemu/run_qemu.sh > $V/run_qemu.sh
grep -n "^Q=\|fix3" $V/run_qemu.sh | sed "s#$HOME#~#"
echo "== kernel Image (read only from build-fix3/sim)"; sha256sum ~/kernel/review/build-fix3/sim/arch/arm64/boot/Image | sed "s#$HOME#~#"
K=$(find $V/q/share/modules -name lt8918.ko); echo "lt8918.ko: ${K#$V/}"; sha256sum $K | cut -c1-64
echo "== DWARF decl_line of lt8918_i2c_driver_init and lt8918_complete in the module (new source: 1200 and 1163)"
for fn in lt8918_i2c_driver_init lt8918_complete; do readelf --debug-dump=info $K 2>/dev/null | grep -A4 "DW_AT_name.*: $fn\$" | grep -m1 decl_line | sed "s/^/$fn /"; done
echo "== lines in the project source"; grep -n "^module_i2c_driver\|^static void lt8918_complete" ~/kernel/review/build-verify4/in/linux-6.18/drivers/media/i2c/lt8918.c
echo "== lt8918.o of build-fix3/sim and the source of build-fix3 tree"
cmp ~/kernel/review/fix3/drivers/media/i2c/lt8918.c ~/kernel/review/build-verify4/in/linux-6.18/drivers/media/i2c/lt8918.c && echo "fix3 tree lt8918.c = project file"
cmp ~/kernel/review/fix3/drivers/input/misc/zxw-io.c ~/kernel/review/build-verify4/in/linux-6.18/drivers/input/misc/zxw-io.c && echo "fix3 tree zxw-io.c = project file"
cmp ~/kernel/review/fix3/drivers/media/i2c/pr2000.c ~/kernel/review/build-verify4/in/linux-6.18/drivers/media/i2c/pr2000.c && echo "fix3 tree pr2000.c = project file"
