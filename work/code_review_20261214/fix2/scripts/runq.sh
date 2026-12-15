#!/bin/bash
# usage: runq.sh <id> <test> <dtb variant> [extra kernel args]
# Runs one QEMU test of the harness copy with a 25 min limit. Logs: q/logs/<id>.log, q/logs/console_<test>.log
H=~/kernel/review/fix2-harness
id=$1; t=$2; v=$3; shift 3
$H/run.sh $id "timeout 1500 $H/qemu/run_qemu.sh $t $v $*; rc=\$?; pkill -f gt6test=$t\ ; exit \$rc"
grep "^RESULT" $H/q/share/results/$t.out 2>/dev/null
