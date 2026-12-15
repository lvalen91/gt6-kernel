#!/bin/bash
# V1.5 host guards. Arguments are split by bash.
S=$1; G=$S/v4/cp/linux-6.18/drivers/media/i2c/generator
echo "== V1.5 host guards (copy of the generator outside the project), shell: bash $BASH_VERSION"
while read -r w b; do
  rm -rf "$S/v4/guard_out"
  bash "$G/rebuild.sh" "$S/v4/guard_out" "$w" "$b"; rc=$?
  echo "rebuild.sh <out> $w $b -> exit=$rc out_dir_created=$([ -d "$S/v4/guard_out" ] && echo yes || echo no)"
done <<'L'
kernel/trees/ack-6.18 kernel/review/build-verify4/x
kernel/review/verify4 kernel/build-ack618-lt8911
kernel/review/../trees/ack-6.18 kernel/review/build-verify4/x
/home/x/kernel/review/verify4 kernel/review/build-verify4/x
kernel/review/verify4 kernel/review/build-ack618-x
L
echo "-- rebuild.sh with 2 arguments (<out dir> <worktree>, no build dir)"
rm -rf "$S/v4/guard_out"; bash "$G/rebuild.sh" "$S/v4/guard_out" kernel/trees/ack-6.18; echo "exit=$? (the guard does not run with 2 arguments; the VM step does not run)"; rm -rf "$S/v4/guard_out"
while read -r w d; do
  bash "$G/patch_check.sh" "$w" "$d"; echo "patch_check.sh $w $d -> exit=$?"
done <<'L'
kernel/trees/ack-6.18 kernel/review/build-verify4/pc
kernel/review/verify4 kernel/build-ack618-lt8911
kernel/review/../trees/ack-6.18 kernel/review/build-verify4/pc
/home/x/kernel/review/verify4 kernel/review/build-verify4/pc
L
