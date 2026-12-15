# TEST ONLY: ORD (resume order of lt8918 and zxw-io). Run with the DT variant gt6order and fw_devlink=off.
# Method: the PM core resumes the devices in the dpm_list order (drivers/base/power/main.c:1253-1255).
# device_pm_add() puts a new device at the list tail (main.c:161). A deferred probe retry moves the
# device to the list tail (drivers/base/dd.c:116-121). The script loads gt6sim_i2c first (this adds the
# I2C client 0-0020), then zxw-io without its GPIO provider (deferred), then gpio-sim (retry: zxw-io moves
# to the tail). Thus 0-0020 is before zxw-io in dpm_list and resumes first when pm_async is 0.
# The script writes to the console only (see pm.sh).
if [ "$GT6PM_TMP" != 1 ]; then
	cp /share/tests/common.sh /share/tests/ord.sh /tmp/; cp /share/tools/* /tmp/
	sed -i 's|/share/tools/|/tmp/|g; s|/share/tests/common.sh|/tmp/common.sh|' /tmp/common.sh /tmp/ord.sh
	GT6PM_TMP=1 exec sh /tmp/ord.sh > /dev/console 2>&1
fi
. /tmp/common.sh
T=/sys/kernel/tracing
mount -t tracefs nodev $T 2>/dev/null
modprobe gt6sim_i2c; sleep 1
modprobe gt6sim_cam
modprobe lt8918; sleep 1
echo "ORD setup: lt8918 bound=$(bound lt8918 0-0020 && echo y) reset-gpios in node=$(ls /sys/bus/i2c/devices/0-0020/of_node/ | grep -c reset-gpios)"
modprobe zxw-io; sleep 2
echo "ORD setup: before provider devices_deferred=[$(cat /sys/kernel/debug/devices_deferred | tr '\t\n' '  ')]"
modprobe gpio-sim; sleep 4
echo "ORD setup: after provider devices_deferred=[$(cat /sys/kernel/debug/devices_deferred | tr '\t\n' '  ')] dev=$(ls /dev/zxw_io 2>&1)"
modprobe pr2000; sleep 2
stats_reset
echo 1 > $(camdbg lt8918)/stream; e1=$?
on=$(stats_get lt8918 3)
echo "ORD setup: stream on rc=$e1 lt8918: $(stats_line lt8918) | cam2 reset gpio $(gpio_val 11)"
echo 1 > $T/events/power/device_pm_callback_start/enable
echo 1 > $T/events/power/device_pm_callback_end/enable
echo 'addr == 0x20' > $T/events/i2c/filter
echo 1 > $T/events/i2c/i2c_write/enable
for async in 0 1; do
	mark ORD$async
	echo $async > /sys/power/pm_async
	echo > $T/trace
	stats_reset
	echo devices > /sys/power/pm_test
	echo freeze > /sys/power/state; rc=$?
	echo none > /sys/power/pm_test
	after=$(stats_get lt8918 3)
	cat $T/trace > /tmp/trace_$async.txt
	echo "ORD$async rc=$rc pm_async=$(cat /sys/power/pm_async) lt8918 after resume: $(stats_line lt8918) | rpm $(rpm_status 0-0020) | cam2 reset gpio $(gpio_val 11)"
	echo "ORD$async trace (callbacks of zxw-io and 0-0020; first and last I2C write to 0x20):"
	grep "device_pm_callback" /tmp/trace_$async.txt | grep ": zxw_io zxw-io,\|: lt8918 0-0020," | sed "s/^/ORD$async TRACE /"
	grep "i2c_write" /tmp/trace_$async.txt | sed -n '1p;$p' | sed "s/^/ORD$async TRACE /"
	# times in microseconds
	awk -v tag="ORD$async" '
	function ts(   i, t) { for (i = 1; i <= NF; i++) if ($i ~ /^[0-9]+\.[0-9]+:$/) { t = $i; sub(":", "", t); return t * 1000000 } return -1 }
	/device_pm_callback_start: lt8918 0-0020,/ && /driver \[resume\]/ { lrs = ts(); cur = "lr" }
	/device_pm_callback_start: lt8918 0-0020,/ && /i2c-0, \[resume\]/ { lcs = ts(); cur = "lc" }
	/device_pm_callback_end: lt8918 0-0020,/ { if (cur == "lr") lre = ts(); if (cur == "lc") lce = ts(); cur = "" }
	/device_pm_callback_start: zxw_io zxw-io,/ && /bus \[resume\]/ { zrs = ts(); zcur = 1 }
	/device_pm_callback_end: zxw_io zxw-io,/ { if (zcur == 1) zre = ts(); zcur = 0 }
	/i2c_write/ { n++; t = ts(); w[n] = t; if (!first) first = t; last = t }
	END {
		for (i = 1; i <= n; i++) { if (w[i] >= lrs && w[i] <= lre) inres++; if (w[i] >= lcs && w[i] <= lce) incomp++; if (w[i] < zre) beforez++ }
		printf "%s TIMES_US lt8918_resume=%d..%d zxw_resume=%d..%d lt8918_complete=%d..%d i2c_first=%d i2c_last=%d\n", tag, lrs, lre, zrs, zre, lcs, lce, first, last
		printf "%s COUNTS i2c_writes=%d in_lt8918_resume=%d in_lt8918_complete=%d before_zxw_resume_end=%d\n", tag, n, inres, incomp, beforez
		printf "%s DERIVED lt8918_resume_before_zxw_resume=%s zxw_resume_ms=%d first_write_after_zxw_resume_end_ms=%d\n", tag, (lrs < zrs) ? "yes" : "no", (zre - zrs) / 1000, (first - zre) / 1000
	}' /tmp/trace_$async.txt > /tmp/ord_$async.txt
	cat /tmp/ord_$async.txt
	nres=$(sed -n 's/.* in_lt8918_resume=\([0-9]*\).*/\1/p' /tmp/ord_$async.txt)
	ncomp=$(sed -n 's/.* in_lt8918_complete=\([0-9]*\).*/\1/p' /tmp/ord_$async.txt)
	nbef=$(sed -n 's/.* before_zxw_resume_end=\([0-9]*\).*/\1/p' /tmp/ord_$async.txt)
	nwr=$(sed -n 's/.* i2c_writes=\([0-9]*\).*/\1/p' /tmp/ord_$async.txt)
	ltfirst=$(sed -n 's/.* lt8918_resume_before_zxw_resume=\([a-z]*\).*/\1/p' /tmp/ord_$async.txt)
	zms=$(sed -n 's/.* zxw_resume_ms=\([0-9-]*\).*/\1/p' /tmp/ord_$async.txt)
	gap=$(sed -n 's/.* first_write_after_zxw_resume_end_ms=\([0-9-]*\).*/\1/p' /tmp/ord_$async.txt)
	san=$(san_count ORD$async)
	ok=1
	[ "$rc" = 0 ] || ok=0
	[ "$async" = 1 ] || [ "$ltfirst" = yes ] || ok=0
	[ "$nres" = 0 ] || ok=0
	[ "$nbef" = 0 ] || ok=0
	[ "$nwr" -gt 0 ] && [ "$ncomp" = "$nwr" ] || ok=0
	[ "$zms" -ge 100 ] || ok=0
	[ "$gap" -ge 0 ] || ok=0
	[ "$after" = "$on" ] || ok=0
	[ "$(gpio_val 11)" = 1 ] || ok=0
	[ "$san" = 0 ] || ok=0
	if [ $ok = 1 ]; then res ORD$async PASS "lt8918 resume first=$ltfirst; $nwr I2C writes, all in complete; 0 before the zxw-io resume end; zxw-io resume $zms ms; transfers $after = stream-on $on"
	else res ORD$async FAILED "rc=$rc lt_first=$ltfirst writes=$nwr in_resume=$nres in_complete=$ncomp before_zxw_end=$nbef zxw_ms=$zms gap_ms=$gap transfers=$after stream_on=$on gpio11=$(gpio_val 11) san=$san"; fi
	san_show ORD$async
done
stats_reset; echo 0 > $(camdbg lt8918)/stream; echo "ORD after-resume stream off rc=$? $(stats_line lt8918)"
dmesg | grep -i "PM:\|lt8918\|zxw" | tail -20
echo "TOTAL sanitizer reports in this boot: $(dmesg | grep -c 'BUG: KASAN\|UBSAN:\|WARNING:\|possible circular\|BUG: sleeping\|ODEBUG:')"
poweroff -f
