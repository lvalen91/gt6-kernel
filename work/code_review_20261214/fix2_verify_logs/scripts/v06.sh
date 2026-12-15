#!/bin/bash
# V06: run ORD, PM, B05E from the harness copy with the build-fix2 kernel and modules
H=~/kernel/review/build-verify3/harness
for t in "V06a ord gt6order fw_devlink=off" "V06b pm nominal" "V06c b05e nominal fw_devlink=off"; do
  set -- $t; id=$1; tn=$2; v=$3; shift 3
  start=$(date +%s)
  $H/run.sh $id "timeout 1500 $H/qemu/run_qemu.sh $tn $v $*; rc=\$?; pkill -f gt6test=$tn\ ; exit \$rc"
  echo "RUN $id test=$tn variant=$v args=$* secs=$(( $(date +%s) - start ))"
  grep "^RESULT" $H/q/share/results/$tn.out 2>/dev/null
done
echo DONE
