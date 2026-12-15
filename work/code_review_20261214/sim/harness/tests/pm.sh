# TEST ONLY: system suspend tests. The script copies itself and the tools to
# tmpfs and writes to the console only: the virtio-9p share stopped the test
# shell after a device suspend in run 1 (logs/console_sensors_nominal_run1.log).
if [ "$GT6PM_TMP" != 1 ]; then
	cp /share/tests/common.sh /share/tests/pm.sh /tmp/; cp /share/tools/* /tmp/
	sed -i 's|/share/tools/|/tmp/|g; s|/share/tests/common.sh|/tmp/common.sh|' /tmp/common.sh /tmp/pm.sh
	GT6PM_TMP=1 exec sh /tmp/pm.sh > /dev/console 2>&1
fi
. /tmp/common.sh
base_setup
modprobe gt6sim_cam; modprobe gt6sim_drm kms=0
modprobe pr2000; modprobe lt8918; modprobe lontium-lt8911exb; modprobe zxw-io
sleep 2
for mode in idle streaming; do
	mark S_$mode
	[ $mode = streaming ] && { echo 1 > $(camdbg pr2000)/stream; echo 1 > $(camdbg lt8918)/stream; }
	stats_reset
	echo devices > /sys/power/pm_test
	echo freeze > /sys/power/state; rc=$?
	echo none > /sys/power/pm_test
	echo "PM $mode rc=$rc pr2000: $(stats_line pr2000) | lt8918: $(stats_line lt8918) | rpm $(rpm_status 0-005c)/$(rpm_status 0-0020) | reset gpio $(gpio_val 0)/$(gpio_val 1) | zxw cam/hub $(gpio_val 10)$(gpio_val 11)$(gpio_val 12)$(gpio_val 13)"
	[ $mode = streaming ] && { stats_reset; echo 0 > $(camdbg pr2000)/stream; echo 0 > $(camdbg lt8918)/stream; echo "PM after-resume stream off: $(stats_line pr2000) | $(stats_line lt8918)"; }
	if [ $rc = 0 ] && [ $(san_count S_$mode) -eq 0 ]; then res PM_$mode PASS "freeze pm_test=devices rc=0, 0 sanitizer"; else res PM_$mode FAILED "rc=$rc san=$(san_count S_$mode)"; fi
	san_show S_$mode
done
# real s2idle with an RTC alarm wakeup (pl031)
mark S_rtc
rtcwake -m freeze -s 3; rc=$?
echo "PM rtcwake freeze rc=$rc"
[ $rc = 0 ] && [ $(san_count S_rtc) = 0 ] && res PM_rtc PASS "s2idle with RTC wakeup rc=0, 0 sanitizer" || res PM_rtc FAILED "rc=$rc san=$(san_count S_rtc)"
dmesg | grep -i "PM:\|pr2000\|lt8918\|lt8911\|zxw" | tail -30
echo "TOTAL sanitizer reports in this boot: $(dmesg | grep -c 'BUG: KASAN\|UBSAN:\|WARNING:\|possible circular\|BUG: sleeping\|ODEBUG:')"
poweroff -f
