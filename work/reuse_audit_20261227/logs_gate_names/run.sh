#!/bin/bash
# run.sh ID CMD... : run CMD with bash, save stdout+stderr and the exit code
L=/Volumes/stuff/projects/GT6-Kernel/work/reuse_audit_20261227/logs_gate_names
U=$(id -un)
id="$1"; shift
[ -f $L/commands.tsv ] || printf 'command id\tcommand\texit code\toutput\n' > $L/commands.tsv
bash -o pipefail -c "$*" > "$L/$id.out" 2> "$L/$id.err"; rc=$?
[ -s "$L/$id.err" ] || rm -f "$L/$id.err"
sed -i '' "s#/home/$U#~#g; s#$HOME#~#g" "$L/$id.out"; [ -f "$L/$id.err" ] && sed -i '' "s#/home/$U#~#g; s#$HOME#~#g" "$L/$id.err"
c=$(printf '%s' "$*" | tr '\n\t' '  ' | sed "s#/home/$U#~#g; s#$HOME#~#g")
printf '%s\t%s\t%s\t%s\n' "$id" "$c" "$rc" "$id.out" >> $L/commands.tsv
echo "$id exit $rc, $(wc -l < $L/$id.out) lines"
