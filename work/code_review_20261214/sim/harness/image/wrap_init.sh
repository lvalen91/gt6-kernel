#!/bin/busybox sh
# TEST ONLY: wrapper /init for the gt6min logic test on QEMU virt (unit Image).
# Boot 1: start the unit /gt6min_init binary (unchanged) as a child, give it a
#   /dev/ttyMSM0 node with the ttyAMA0 numbers (QEMU has no GENI UART), save the
#   VT1 screen (/dev/vcs1) at 3 s, 60 s and 118 s to the console.
# Boot 2 (after its reboot call, pstore present): run it again for 8 s, show
#   the screen with the pstore tail of boot 1, then power off.
/bin/busybox --install -s /bin
export PATH=/bin
mkdir -p /proc /sys /dev /tmp
mount -t proc proc /proc; mount -t sysfs sys /sys; mount -t devtmpfs dev /dev
mkdir -p /sys/fs/pstore; mount -t pstore pstore /sys/fs/pstore
n=$(ls /sys/fs/pstore | wc -l)
umount /sys/fs/pstore
mknod /dev/ttyMSM0 c $(cut -d: -f1 /sys/class/tty/ttyAMA0/dev) $(cut -d: -f2 /sys/class/tty/ttyAMA0/dev)
screen() { echo "WRAP screen at $1:"; fold -w 80 /dev/vcs1 | sed 's/ *$//' | grep -v '^$' | sed 's/^/WRAP| /'; }
if [ "$n" = 0 ]; then
	echo "WRAP boot 1: pstore empty, start /gt6min_init" > /dev/kmsg
	/gt6min_init &
	sleep 3; screen 3s > /dev/console
	sleep 57; screen 60s > /dev/console
	sleep 58; screen 118s > /dev/console
	wait
	echo "WRAP gt6min_init returned (reboot failed?)" > /dev/kmsg
else
	echo "WRAP boot 2: pstore has $n files, start /gt6min_init for 8 s" > /dev/kmsg
	/gt6min_init &
	sleep 8; screen boot2-8s > /dev/console
	mount -t pstore pstore /sys/fs/pstore 2>/dev/null; ls -la /sys/fs/pstore > /dev/console
	grep -c "GT6-UART-TEST" /sys/fs/pstore/console-ramoops-0 > /dev/console 2>&1
	poweroff -f
fi
