#!/bin/bash
# Usage: run.sh <command-id> <shell command...>
# Runs the command, saves stdout+stderr to ~/kernel/review/qemu/logs/<id>.log,
# and appends "id | command | exit code | log" to ~/kernel/review/qemu/commands.tsv.
id="$1"; shift
log=~/kernel/review/qemu/logs/$id.log
bash -c "$*" > "$log" 2>&1
rc=$?
printf "%s\t%s\t%s\tlogs/%s.log\n" "$id" "$*" "$rc" "$id" >> ~/kernel/review/qemu/commands.tsv
echo "rc=$rc log=$log"
exit $rc
