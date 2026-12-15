# TEST ONLY: I2C fault injection and wrong chip ID for PR2000 and LT8918 (nominal DT).
# For each driver: count the transfers T of a clean probe, then make transfer N
# fail (N = 1..T) with EIO and with ETIMEDOUT. Then the same for stream on.
. /share/tests/common.sh
base_setup
modprobe gt6sim_cam
for drv in pr2000 lt8918; do
	case $drv in pr2000) id=0-005c; addr=0x5c; pfx=P;; lt8918) id=0-0020; addr=0x20; pfx=L;; esac
	echo $((addr)) > $P/fail_addr
	stats_reset; modprobe $drv; sleep 1; T=$(stats_get $drv 3); rmmod $drv
	echo "FI $drv probe transfers T=$T"
	for e in 5 110; do
		mark ${pfx}10_$e
		echo $e > $P/fail_errno
		fails=0; okafter=0
		for n in $(seq 1 $T); do
			stats_reset; echo $n > $P/fail_at
			modprobe $drv
			if bound $drv $id; then b=y; else b=n; fails=$((fails+1)); fi
			m=$(dmesg | tail -4 | grep "$id" | tail -1 | cut -c16-)
			echo "FI $drv errno=$e N=$n bound=$b faults=$(stats_get $drv 10) msg=$m"
			rmmod $drv
		done
		echo 0 > $P/fail_at
		modprobe $drv; bound $drv $id && okafter=1; rmmod $drv
		s=$(san_count ${pfx}10_$e)
		if [ $s = 0 ] && [ $okafter = 1 ]; then res ${pfx}10_$e PASS "N=1..$T errno $e: probe failed $fails/$T, clean probe after, 0 sanitizer"; else res ${pfx}10_$e FAILED "san=$s okafter=$okafter fails=$fails/$T"; fi
		san_show ${pfx}10_$e
	done
	# fault in stream on
	modprobe $drv; sleep 1
	D=$(camdbg $drv)
	stats_reset; echo 1 > $D/stream; Ts=$(stats_get $drv 3); echo 0 > $D/stream
	echo "FI $drv stream-on transfers T=$Ts"
	mark ${pfx}11
	echo 5 > $P/fail_errno
	fails=0
	for n in $(seq 1 $Ts); do
		stats_reset; echo $n > $P/fail_at
		if echo 1 > $D/stream 2>/dev/null; then echo 0 > $D/stream; else fails=$((fails+1)); fi
	done
	echo 0 > $P/fail_at
	echo 1 > $D/stream; ok=$?; echo 0 > $D/stream
	wait_rpm $id suspended; r=$(rpm_status $id)
	s=$(san_count ${pfx}11)
	echo "FI $drv stream-on faults: $fails/$Ts failed, clean start after rc=$ok, rpm=$r usage=$(cat /sys/bus/i2c/devices/$id/power/runtime_usage 2>/dev/null)"
	if [ $s = 0 ] && [ $ok = 0 ] && [ "$r" = suspended ]; then res ${pfx}11 PASS "stream-on N=1..$Ts EIO: $fails failed, rpm balanced (suspended), 0 sanitizer"; else res ${pfx}11 FAILED "san=$s ok=$ok rpm=$r"; fi
	rmmod $drv
	echo 0 > $P/fail_addr
done

# wrong chip ID
mark P07
echo 0x2001 > $P/pr_chipid; modprobe pr2000; sleep 1
bound pr2000 0-005c && b=y || b=n; m=$(dmesg | grep "0-005c" | tail -2 | tr '\n' ' ')
rmmod pr2000; echo 0x2000 > $P/pr_chipid
echo "P07 bound=$b msg=$m"
[ $b = n ] && echo "$m" | grep -q "unexpected chip ID" && [ $(san_count P07) = 0 ] && res P07 PASS "wrong ID 0x2001: probe fails (ENODEV)" || res P07 FAILED "bound=$b"
mark L07
echo 0x1604 > $P/lt18_chipid; modprobe lt8918; sleep 1
bound lt8918 0-0020 && b=y || b=n; m=$(dmesg | grep "0-0020" | tail -2 | tr '\n' ' ')
rmmod lt8918; echo 0x1603 > $P/lt18_chipid
echo "L07 bound=$b msg=$m"
[ $b = n ] && echo "$m" | grep -q "unexpected chip ID" && [ $(san_count L07) = 0 ] && res L07 PASS "wrong ID 0x1604: probe fails (ENODEV)" || res L07 FAILED "bound=$b"

# no signal at probe: PR2000 uses the first usable mode (pr2000.c:1578-1581)
mark P08
echo 0 > $P/pr_signal; modprobe pr2000; modprobe lt8918; sleep 1
SD=$(subdev_of pr2000)
f=$(hrun /host/usr/bin/v4l2-ctl -d $SD --get-subdev-fmt pad=0 2>&1 | grep "Width/Height" | tr -d '\t')
q=$(hrun /host/usr/bin/v4l2-ctl -d $SD --get-detected-standard 2>&1 | tr '\n' ' ')
echo "P08 fmt=$f std=$q"
rmmod pr2000; echo 1 > $P/pr_signal
echo "$f" | grep -q "720/240" && res P08 PASS "no signal: probe ok, NTSC field format 720x240" || res P08 FAILED "fmt=$f"
echo "TOTAL sanitizer reports in this boot: $(dmesg | grep -c 'BUG: KASAN\|UBSAN:\|WARNING:\|possible circular\|BUG: sleeping\|ODEBUG:')"
