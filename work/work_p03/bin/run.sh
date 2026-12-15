#!/bin/zsh
# usage: run.sh ID "command"
W=${SCRATCH}/2fd545a1-7f73-4e65-82d6-7797578ac23e/scratchpad/re/work_p03
id=$1; shift; cmd="$*"
out=$W/out/$id.out
zsh -c "$cmd" > $out 2>&1; rc=$?
printf '%s\t%s\t%s\t%s\n' "$id" "$(echo $cmd | tr '\t\n' '  ')" "$rc" "$out" >> $W/method_raw.tsv
echo "[$id rc=$rc lines=$(wc -l < $out)]"; head -c ${MAXOUT:-6000} $out
