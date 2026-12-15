# TEST ONLY: shell helpers for the GT6 simulation tests (busybox sh).
# Each result line has the form: RESULT <test id> <PASS|FAILED|NOT_RUN> <text>
STATS=/sys/kernel/debug/gt6sim_i2c/stats
P=/sys/module/gt6sim_i2c/parameters
hrun() { /host/lib/ld-linux-aarch64.so.1 --library-path /host/lib/aarch64-linux-gnu:/host/usr/lib/aarch64-linux-gnu "$@"; }
res() { echo "RESULT $1 $2 $3"; echo "gt6sim RESULT $1 $2 $3" > /dev/kmsg; }
mark() { echo "gt6sim MARK $1" > /dev/kmsg; }
# Count sanitizer reports in the kernel log after "gt6sim MARK $1".
san_count() {
	dmesg | sed -n "/gt6sim MARK $1\$/,\$p" | grep -c "BUG: KASAN\|UBSAN:\|WARNING:\|possible circular locking\|possible recursive locking\|BUG: sleeping function\|ODEBUG:\|inconsistent lock state\|BUG: workqueue\|list_add corruption\|list_del corruption\|Kernel panic\|Unable to handle kernel"
}
san_show() { dmesg | sed -n "/gt6sim MARK $1\$/,\$p" | grep -A30 "BUG: KASAN\|UBSAN:\|WARNING:\|possible circular locking\|possible recursive locking\|BUG: sleeping function\|ODEBUG:\|inconsistent lock state\|Unable to handle" | head -120; }
stats_reset() { echo 1 > $STATS; }
# stats_get <name> <column>: columns 3 xfers 4 msgs 5 wr_bytes 6 rd_bytes 7 reg_wr 8 reg_rd 9 page_wr 10 faults
stats_get() { awk -v n="$1" -v c="$2" '$1==n {print $c}' $STATS; }
stats_line() { awk -v n="$1" '$1==n' $STATS; }
leak_scan() {
	echo clear > /sys/kernel/debug/kmemleak
}
leak_check() {
	echo scan > /sys/kernel/debug/kmemleak; sleep 6; echo scan > /sys/kernel/debug/kmemleak
	cat /sys/kernel/debug/kmemleak
}
simdev() { dirname $(find /sys/devices/platform -name sim_gpio0 -type d | head -1); }
gpio_val() { cat $(simdev)/sim_gpio$1/value 2>/dev/null; }
gpio_pull() { echo $2 > $(simdev)/sim_gpio$1/pull; }
now_ns() { /share/tools/nsnow; }
slab_total() { awk 'NR>2 {s+=$3*$4} END {print s}' /proc/slabinfo; }
mod_size() { awk -v m="$1" '$1==m {print $2}' /proc/modules; }
base_setup() {
	modprobe gpio-sim
	modprobe gt6sim_i2c
	sleep 1
}
# subdev node of an I2C sensor: subdev_of <name prefix>
subdev_of() { for d in /sys/class/video4linux/v4l-subdev*; do grep -q "^$1" $d/name 2>/dev/null && echo /dev/$(basename $d); done; }
bound() { [ -e /sys/bus/i2c/drivers/$1/$2 ]; }
rpm_status() { cat /sys/bus/i2c/devices/$1/power/runtime_status; }
wait_rpm() { i=0; while [ $i -lt 40 ]; do [ "$(rpm_status $1)" = "$2" ] && return 0; sleep 0.25; i=$((i+1)); done; return 1; }
camdbg() { echo /sys/kernel/debug/gt6sim_cam/$(ls /sys/kernel/debug/gt6sim_cam | grep "^$1"); }
