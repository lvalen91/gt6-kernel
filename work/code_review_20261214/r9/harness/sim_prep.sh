#!/bin/bash
# usage: sim_prep.sh   (run in the VM)
# Prepare the QEMU tests of the harness copy ~/kernel/review/r9-harness: the
# test DTBs, the initramfs, the modules, the tools and the test scripts.
# Add a kmemleak scan to the end of the tests pm.sh and p14.sh.
# The method is fix3/scripts/sim_prep.sh with the r9 paths.
set -e
H=~/kernel/review/r9-harness; B=~/kernel/review/r9-build/sim; W=~/kernel/review/r9-work
"$H"/dt/mkdtb.sh
"$H"/qemu/mkinitramfs.sh 2>&1 | tail -4
gcc -static -O2 -Wall -o "$H"/q/share/tools/zxwtest "$H"/tools/zxwtest.c
gcc -static -O2 -Wall -o "$H"/q/share/tools/nsnow "$H"/tools/nsnow.c
cp "$W"/r9.sh "$H"/tests/r9.sh
python3 -I - "$H/tests/pm.sh" "$H/tests/p14.sh" <<'PY'
import sys
add = ('echo "KMEMLEAK scan (echo scan > /sys/kernel/debug/kmemleak, 2 times):"\n'
       'leak_check > /tmp/kmemleak.txt 2>&1\n'
       'echo "KMEMLEAK unreferenced objects: $(grep -c unreferenced /tmp/kmemleak.txt)"\n'
       'head -80 /tmp/kmemleak.txt\n')
for p in sys.argv[1:]:
    s = open(p).read()
    if 'KMEMLEAK scan' in s:
        continue
    if 'poweroff -f' in s:
        i = s.rindex('poweroff -f')
        s = s[:i] + add + s[i:]
    else:
        s += add
    open(p, 'w').write(s)
PY
rm -rf "$H"/q/share/results; mkdir -p "$H"/q/share/results "$H"/q/logs
cp "$H"/tests/*.sh "$H"/q/share/tests/
tail -6 "$H"/q/share/tests/pm.sh
sha256sum "$B"/arch/arm64/boot/Image
find "$H"/q/share/modules \( -name pr2000.ko -o -name lt8918.ko -o -name zxw-io.ko -o -name 'gt6sim*.ko' \) -exec sha256sum {} +
sha256sum ~/kernel/review/r9/drivers/media/i2c/pr2000.c "$H"/q/share/tests/r9.sh
