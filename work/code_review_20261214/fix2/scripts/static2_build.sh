H=~/kernel/review/fix2-harness; R=$H/run.sh; F=$H/fixwork; S=~/kernel/review/fix2; BB=~/kernel/review/build-fix2
O="drivers/input/misc/zxw-io.o drivers/media/i2c/pr2000.o drivers/media/i2c/lt8918.o"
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
