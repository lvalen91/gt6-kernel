#!/bin/zsh
# usage: run.sh ID OUTFILE cmd...
W=${SCRATCH}/2fd545a1-7f73-4e65-82d6-7797578ac23e/scratchpad/re/work_lt8911exb
id=$1; out=$2; shift 2
eval "$*" > $out 2>&1; rc=$?
printf '%s\t%s\t%s\t%s\n' "$id" "$*" "$rc" "$out" >> $W/method_log.tsv
echo "rc=$rc"
