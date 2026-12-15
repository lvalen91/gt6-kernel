#!/bin/bash
# usage: sim_prep.sh   (run in the VM)
# Prepare the QEMU tests of the harness copy ~/kernel/review/fix3-harness.
# Add a kmemleak scan to the end of the tests pm.sh and ord.sh.
set -e
H=~/kernel/review/fix3-harness; B=~/kernel/review/build-fix3/sim
sha256sum ~/kernel/review/fix3/drivers/media/i2c/lt8918.c ~/kernel/review/fix3/drivers/media/i2c/pr2000.c ~/kernel/review/fix3/drivers/input/misc/zxw-io.c
make -C $B M=$H/mod ARCH=arm64 W=1 modules 2>&1 | tail -4
$H/dt/mkdtb.sh
$H/qemu/mkinitramfs.sh 2>&1 | tail -4
for t in pm ord; do
	python3 -I - "$H/tests/$t.sh" <<'PY'
import sys
p = sys.argv[1]
s = open(p).read()
add = ('echo "KMEMLEAK scan (echo scan > /sys/kernel/debug/kmemleak, 2 times):"\n'
       'leak_check > /tmp/kmemleak.txt 2>&1\n'
       'echo "KMEMLEAK unreferenced objects: $(grep -c unreferenced /tmp/kmemleak.txt)"\n'
       'head -80 /tmp/kmemleak.txt\n')
if 'KMEMLEAK scan' not in s:
    i = s.rindex('poweroff -f')
    s = s[:i] + add + s[i:]
    open(p, 'w').write(s)
PY
done
rm -rf $H/q/share/results; mkdir -p $H/q/share/results $H/q/logs
cp $H/tests/*.sh $H/q/share/tests/
tail -8 $H/q/share/tests/pm.sh
sha256sum $B/arch/arm64/boot/Image $(find $H/q/share/modules -name lt8918.ko -o -name pr2000.ko -o -name zxw-io.ko)
grep -n "tests\|gt6test" $H/qemu/init.sh | head
