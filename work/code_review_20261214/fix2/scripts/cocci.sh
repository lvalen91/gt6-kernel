#!/bin/bash
# coccicheck (report mode) on the changed files in ~/kernel/review/fix2. Method of ~/kernel/review/tools/cocci.sh.
cd ~/kernel/review/fix2
spatch --version | head -1
FILES="drivers/input/misc/zxw-io.c drivers/media/i2c/pr2000.c drivers/media/i2c/lt8918.c"
n=0; fail=0
for c in $(find scripts/coccinelle -name "*.cocci" | sort); do
  grep -q "virtual report" $c || { echo "SKIP(no report mode) $c"; continue; }
  for f in $FILES; do
    out=$(timeout 300 spatch -D report --no-show-diff --very-quiet --no-includes --include-headers -I arch/arm64/include -I include --cocci-file $c $f 2>&1); rc=$?
    n=$((n+1))
    [ $rc -ne 0 ] && { fail=$((fail+1)); echo "SPATCH_RC=$rc $c $f"; }
    [ -n "$out" ] && echo "$out" | sed "s#^#[$(basename $c)] #"
  done
done
echo "RUNS=$n FAILED_RUNS=$fail"
