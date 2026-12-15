#!/bin/bash
W=${SCRATCH}/2fd545a1-7f73-4e65-82d6-7797578ac23e/scratchpad/re/work_cam_drv
L=/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/linux-6.18
cp $W/patch_header.txt $L/.patch_header.txt
limactl shell gt6-dev -- bash -s < $W/install_vm.sh > /dev/null
limactl shell gt6-dev -- bash -s < $W/mkpatch_vm.sh | grep -v "^ M\|^??"
rm -f $L/.patch_header.txt
limactl shell gt6-dev -- bash -lc "B=~/kernel/build-ack618-lt8911; cd ~/kernel/trees/ack-6.18; PATH=\$B/venv/bin:\$PATH scripts/checkpatch.pl --strict \$B/0003-media-i2c-add-pr2000-and-lt8918.patch > \$B/cam_checkpatch_$1.log 2>&1; echo checkpatch_exit=\$?; grep -A3 '^WARNING\|^ERROR\|^CHECK' \$B/cam_checkpatch_$1.log; tail -3 \$B/cam_checkpatch_$1.log"
