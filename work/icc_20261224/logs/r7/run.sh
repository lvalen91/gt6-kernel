#!/bin/bash
# usage: run.sh <id> <command...>
# Runs the command on macpro, saves stdout and stderr in logs/<id>.log and adds
# one row (id, command, exit code, log) to commands.tsv. Round 7 ICC check (R02).
S=/mnt/ram/gt6_r7_icc
id="$1"; shift
log="$S/logs/$id.log"
cmd="$*"
bash -c "$cmd" > "$log" 2>&1
rc=$?
printf "%s\t[macpro] %s\t%s\tlogs/%s.log\n" "$id" "$cmd" "$rc" "$id" >> "$S/logs/commands.tsv"
echo "[$id rc=$rc]"
exit 0
