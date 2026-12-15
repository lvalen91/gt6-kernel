#!/bin/bash
# Static checks of the changed objects in ~/kernel/review/fix. Logs: fix-harness/q/logs/<id>.log
H=~/kernel/review/fix-harness; R=$H/run.sh; F=$H/fixwork; S=~/kernel/review/fix; BB=~/kernel/review/build-fix
O="drivers/input/misc/zxw-io.o drivers/media/i2c/pr2000.o drivers/media/i2c/lt8918.o"
K="drivers/input/misc/zxw-io.ko drivers/media/i2c/pr2000.ko drivers/media/i2c/lt8918.ko"
$R F010 "bash $F/mkcfg.sh $BB/gcc-y y"
$R F011 "bash $F/mkcfg.sh $BB/gcc-m m"
$R F012 "bash $F/mkcfg.sh $BB/llvm-y y LLVM=1"
$R F013 "bash $F/mkcfg.sh $BB/llvm-m m LLVM=1"
$R F020 "cd $S && make O=$BB/gcc-y ARCH=arm64 -j10 W=1 $O"
$R F021 "cd $S && make O=$BB/gcc-m ARCH=arm64 -j10 W=1 $O && make O=$BB/gcc-m ARCH=arm64 -j10 W=1 $K && ls -la $(for k in $K; do echo $BB/gcc-m/$k; done | tr '\n' ' ')"
$R F022 "cd $S && make O=$BB/llvm-y ARCH=arm64 LLVM=1 -j10 W=1 $O"
$R F023 "cd $S && make O=$BB/llvm-m ARCH=arm64 LLVM=1 -j10 W=1 $O && make O=$BB/llvm-m ARCH=arm64 LLVM=1 -j10 W=1 $K && ls -la $(for k in $K; do echo $BB/llvm-m/$k; done | tr '\n' ' ')"
$R F030 "cd $S && sparse --version && make O=$BB/gcc-m ARCH=arm64 -j4 C=2 CF=-D__CHECK_ENDIAN__ $O"
$R F031 "cd $S && make O=$BB/gcc-m ARCH=arm64 -j4 C=2 CHECK='/home/$USER/kernel/review/tools/smatch/smatch -p=kernel' $O"
$R F032 "cd $S && ./scripts/checkpatch.pl --strict --no-signoff --show-types $F/proj/0002-input-misc-add-zxw-io.patch"
$R F033 "cd $S && ./scripts/checkpatch.pl --strict --no-signoff --show-types $F/proj/0003-media-i2c-add-pr2000-and-lt8918.patch"
$R F034 "bash $F/cocci.sh"
tail -n +1 $H/q/commands.tsv | awk -F'\t' '{print $1, $3}'
