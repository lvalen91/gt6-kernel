#!/bin/busybox sh
# TEST ONLY: /init of the GT6 simulation initramfs (busybox static).
# It mounts the 9p shares, sets up modules and runs /share/tests/<gt6test>.sh.
# The kernel argument gt6test=<name> selects the test script. Output goes to
# /share/results/<name>.out; the console (ttyAMA0) gets the kernel log.
/bin/busybox --install -s /bin
export PATH=/bin:/sbin
mkdir -p /proc /sys /dev /tmp /share /host /lib/modules
mount -t proc proc /proc
mount -t sysfs sys /sys
mount -t devtmpfs dev /dev
mount -t tmpfs tmp /tmp
mount -t debugfs none /sys/kernel/debug
mount -t configfs none /sys/kernel/config
mount -t 9p -o trans=virtio,version=9p2000.L,msize=262144 share /share
mount -t 9p -o trans=virtio,version=9p2000.L,msize=262144,ro hostroot /host
ln -s /share/modules/lib/modules/$(uname -r) /lib/modules/$(uname -r)
T=$(sed -n 's/.*gt6test=\([^ ]*\).*/\1/p' /proc/cmdline)
echo "gt6sim-init: test=$T kernel=$(uname -r)" > /dev/kmsg
mkdir -p /share/results
if [ -f /share/tests/$T.sh ]; then
	sh /share/tests/$T.sh > /share/results/$T.out 2>&1
	echo "gt6sim-init: test $T exit $?" > /dev/kmsg
else
	echo "gt6sim-init: no test $T" > /dev/kmsg
fi
dmesg > /share/results/$T.dmesg
sync
echo "gt6sim-init: poweroff" > /dev/kmsg
poweroff -f
