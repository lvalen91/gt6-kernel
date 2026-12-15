#!/bin/bash
# regenerate, install into the VM tree, build W=1; $1 = log suffix
W=${SCRATCH}/2fd545a1-7f73-4e65-82d6-7797578ac23e/scratchpad/re/work_cam_drv
P=/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers
O=$P/linux-6.18/drivers/media/i2c
cd $W && python3 -I gen_cam_tables.py $P pr2000.c.in $O/pr2000.c lt8918.c.in $O/lt8918.c > gen_out.tsv || exit 1
limactl shell gt6-dev -- bash -s < $W/install_vm.sh > /dev/null || exit 1
limactl shell gt6-dev -- bash -lc "B=~/kernel/build-ack618-lt8911; cd ~/kernel/trees/ack-6.18; make O=\$B ARCH=arm64 LLVM=1 -j10 W=1 drivers/media/i2c/pr2000.o drivers/media/i2c/lt8918.o > \$B/cam_build_$1.log 2>&1; echo exit=\$?; grep -c 'warning:' \$B/cam_build_$1.log; grep -A3 'warning:\|error:' \$B/cam_build_$1.log | head -60"
