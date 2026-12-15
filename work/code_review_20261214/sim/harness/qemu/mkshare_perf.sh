#!/bin/bash
# TEST ONLY: make ~/kernel/review/qemu/share_perf for the non-sanitizer kernel
# (modules of build-sim/perf and mod-perf, copies of the tests and tools).
set -e
Q=~/kernel/review/qemu; B=~/kernel/review/build-sim/perf; H=~/kernel/review/sim-harness
rm -rf $Q/share_perf; mkdir -p $Q/share_perf/{modules,tests,tools,results}
make -s -C ~/kernel/review/sim O=$B ARCH=arm64 INSTALL_MOD_PATH=$Q/share_perf/modules modules_install
make -s -C $B M=$H/mod-perf ARCH=arm64 INSTALL_MOD_PATH=$Q/share_perf/modules modules_install
depmod -b $Q/share_perf/modules $(cat $B/include/config/kernel.release)
cp $Q/share/tests/* $Q/share_perf/tests/; cp $Q/share/tools/* $Q/share_perf/tools/
echo "krel=$(cat $B/include/config/kernel.release) modules=$(find $Q/share_perf/modules -name '*.ko' | wc -l)"
