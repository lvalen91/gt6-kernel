#!/bin/bash
# usage: run.sh <id> <command...> ; log: ~/gt6_work/icc/logs/<id>.log (host macpro)
id="$1"; shift
log="$HOME/gt6_work/icc/logs/$id.log"
cmd="$*"
bash -c "$cmd" >"$log" 2>&1
rc=$?
printf "%s\t[macpro] %s\t%s\tlogs/%s.log\n" "$id" "$cmd" "$rc" "$id" >> "$HOME/gt6_work/icc/commands.tsv"
echo "[$id rc=$rc]"
exit 0
