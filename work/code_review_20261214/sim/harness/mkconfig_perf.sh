#!/bin/bash
# Make the performance kernel config in ~/kernel/review/build-sim/perf:
# the sanitizer config without KASAN, UBSAN, lockdep, kmemleak, debug objects, fault injection.
set -e
S=~/kernel/review/sim; O=~/kernel/review/build-sim/perf
mkdir -p $O; cp ~/kernel/review/build-sim/.config $O/.config
C="$S/scripts/config --file $O/.config"
$C -d KASAN -d UBSAN -d PROVE_LOCKING -d DEBUG_LOCKDEP -d DEBUG_ATOMIC_SLEEP -d DEBUG_OBJECTS -d DEBUG_KMEMLEAK \
   -d FAULT_INJECTION -d FAILSLAB -d DEBUG_LIST -d PROVE_RCU -d DEBUG_DEVRES -d DEBUG_INFO_DWARF5 -e DEBUG_INFO_NONE
make -C $S O=$O ARCH=arm64 olddefconfig
for o in KASAN UBSAN PROVE_LOCKING DEBUG_KMEMLEAK FAILSLAB DRM_LONTIUM_LT8911EXB INPUT_ZXW_IO VIDEO_PR2000 VIDEO_LT8918 GPIO_SIM 9P_FS INPUT_UINPUT; do printf "%s=%s\n" $o "$($C --state $o)"; done
make -C $S O=$O ARCH=arm64 -j8 Image modules
make -C $O M=$HOME/kernel/review/sim-harness/mod-perf ARCH=arm64 modules
