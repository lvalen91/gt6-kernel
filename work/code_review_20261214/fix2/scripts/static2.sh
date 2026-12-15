#!/bin/bash
# Static checks of the changed objects in ~/kernel/review/fix2. Logs: fix2-harness/q/logs/<id>.log
H=~/kernel/review/fix2-harness; R=$H/run.sh; F=$H/fixwork; S=~/kernel/review/fix2; BB=~/kernel/review/build-fix2
O="drivers/input/misc/zxw-io.o drivers/media/i2c/pr2000.o drivers/media/i2c/lt8918.o"
CF="drivers/input/misc/zxw-io.c drivers/media/i2c/pr2000.c drivers/media/i2c/lt8918.c"
$R G020 "bash $F/mkcfg.sh $BB/gcc-y y"
$R G021 "bash $F/mkcfg.sh $BB/gcc-m m"
$R G022 "bash $F/mkcfg.sh $BB/llvm-y y LLVM=1"
$R G023 "bash $F/mkcfg.sh $BB/llvm-m m LLVM=1"
$R G024 "bash $F/mkcfg.sh $BB/gcc-nosleep y && cd $S && scripts/config --file $BB/gcc-nosleep/.config -d SUSPEND -d HIBERNATION && make O=$BB/gcc-nosleep ARCH=arm64 olddefconfig >/dev/null && for s in PM PM_SLEEP SUSPEND HIBERNATION WERROR INPUT_ZXW_IO VIDEO_PR2000 VIDEO_LT8918; do echo \"final \$s=\$(scripts/config --file $BB/gcc-nosleep/.config -s \$s)\"; done"
$R G025 "bash $F/mkcfg.sh $BB/llvm-nosleep m LLVM=1 && cd $S && scripts/config --file $BB/llvm-nosleep/.config -d SUSPEND -d HIBERNATION && make O=$BB/llvm-nosleep ARCH=arm64 LLVM=1 olddefconfig >/dev/null && for s in PM PM_SLEEP SUSPEND HIBERNATION WERROR INPUT_ZXW_IO VIDEO_PR2000 VIDEO_LT8918; do echo \"final \$s=\$(scripts/config --file $BB/llvm-nosleep/.config -s \$s)\"; done"
b() { # id dir extra
  id=$1; d=$2; shift 2
  $R $id "cd $S && make O=$BB/$d ARCH=arm64 $* -j10 W=1 $O && ls -la \$(for o in $O; do echo $BB/$d/\$o; done | tr '\n' ' ') && echo WARNING_LINES=\$(grep -c 'warning:' $H/q/logs/$id.log) && grep -o -- '-DMODULE' $BB/$d/drivers/media/i2c/.lt8918.o.cmd | sort | uniq -c"
}
b G030 gcc-y
b G031 gcc-m
b G032 llvm-y LLVM=1
b G033 llvm-m LLVM=1
b G034 gcc-nosleep
b G035 llvm-nosleep LLVM=1
$R G036 "cd $S && sparse --version && make O=$BB/gcc-m ARCH=arm64 -j4 C=2 CF=-D__CHECK_ENDIAN__ $O"
$R G037 "cd $S && rm -f \$(for c in $CF; do echo \$c.smatch; done) && make O=$BB/gcc-m ARCH=arm64 -j4 C=2 CHECK=\"\$HOME/kernel/review/tools/smatch/smatch -p=kernel --file-output\" $O; rc=\$?; for c in $CF; do echo \"== $BB/gcc-m/\$c.smatch\"; ls -la $BB/gcc-m/\$c.smatch \$c.smatch 2>&1; cat $BB/gcc-m/\$c.smatch \$c.smatch 2>/dev/null; done; exit \$rc"
$R G038 "cd $S && ./scripts/checkpatch.pl --strict --no-signoff --show-types $F/out_new/0002-input-misc-add-zxw-io.patch"
$R G039 "cd $S && ./scripts/checkpatch.pl --strict --no-signoff --show-types $F/out_new/0003-media-i2c-add-pr2000-and-lt8918.patch"
$R G03A "bash $F/cocci.sh"
awk -F'\t' '$1 ~ /^G0[23]/ {print $1, $3}' $H/q/commands.tsv
