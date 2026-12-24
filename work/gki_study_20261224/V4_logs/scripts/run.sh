#!/bin/bash
# usage: run.sh ID HOST 'command'
ID=$1; HOST=$2; CMD=$3
D=/Volumes/stuff/projects/GT6-Kernel/work/gki_study_20261224/V4_logs
if [ "$HOST" = macpro ]; then
  ssh macpro "export GIT_NO_LAZY_FETCH=1; $CMD" > $D/$ID.log 2>&1; rc=$?
else
  (cd /Volumes/stuff/projects/GT6-Kernel && export GIT_NO_LAZY_FETCH=1 && bash -c "$CMD") > $D/$ID.log 2>&1; rc=$?
fi
# redact home paths
sed -i '' -E 's#/home/[A-Za-z0-9_.-]+#~#g; s#/Users/[A-Za-z0-9_.-]+#~#g' $D/$ID.log
printf '%s\t%s\t%s\t%s\t%s\n' "$ID" "$HOST" "$(echo "$CMD" | tr '\t\n' '  ')" "$rc" "work/gki_study_20261224/V4_logs/$ID.log" >> /private/tmp/claude-501/s/379569653391/scratchpad/v4cmds.tmp
echo "rc=$rc"; head -c 6000 $D/$ID.log
