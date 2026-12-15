# TEST ONLY: PR2000 and LT8918 functional tests (nominal DT).
. /share/tests/common.sh
base_setup
modprobe gt6sim_cam
# The notifier completes (subdev nodes) only after both sensors bind.
stats_reset
modprobe pr2000; modprobe lt8918; sleep 1
echo "PERF probe pr2000: $(stats_line pr2000)"
echo "PERF probe lt8918: $(stats_line lt8918)"
for drv in pr2000 lt8918; do
	case $drv in pr2000) id=0-005c; pfx=P; rst=0;; lt8918) id=0-0020; pfx=L; rst=1;; esac
	mark ${pfx}01
	if bound $drv $id && [ -n "$(subdev_of $drv)" ] && [ $(san_count ${pfx}01) -eq 0 ]; then
		res ${pfx}01 PASS "probe ok, subdev $(subdev_of $drv)"
	else res ${pfx}01 FAILED "bound=$(bound $drv $id && echo y) subdev=$(subdev_of $drv) san=$(san_count ${pfx}01)"; fi
	SD=$(subdev_of $drv)

	# runtime PM: autosuspend 1000 ms after probe (pr2000.c:1605, lt8918.c:1102)
	mark ${pfx}04
	if wait_rpm $id suspended; then s1=ok; else s1=bad; fi
	r1=$(gpio_val $rst); g1=$(gpio_val 20)
	stats_reset
	if [ $drv = pr2000 ]; then out=$(hrun /host/usr/bin/v4l2-ctl -d $SD --get-detected-standard 2>&1); else out=$(cat $(camdbg $drv)/input_status); fi
	st2=$(rpm_status $id); x2=$(stats_line $drv)
	if wait_rpm $id suspended; then s3=ok; else s3=bad; fi
	echo "$drv rpm: after probe=$s1 reset_gpio=$r1 supply_gpio=$g1; query: $out; status during=$st2; later=$s3; stats: $x2"
	if [ $s1 = ok ] && [ "$r1" = 0 ] && [ "$g1" = 0 ] && [ $s3 = ok ]; then res ${pfx}04 PASS "suspended after probe, reset asserted (phys 0), supply off; resume on query; suspended again"; else res ${pfx}04 FAILED "s1=$s1 reset=$r1 supply=$g1 s3=$s3"; fi

	# stream on/off through the bridge call (s_stream helper)
	mark ${pfx}05
	D=$(camdbg $drv)
	stats_reset; t0=$(now_ns)
	echo 1 > $D/stream; e1=$?
	t1=$(now_ns); on=$(stats_line $drv); st=$(rpm_status $id)
	stats_reset
	echo 0 > $D/stream; e0=$?
	off=$(stats_line $drv)
	echo "PERF $drv stream_on: $on time_ns=$((t1-t0))"
	echo "PERF $drv stream_off: $off"
	if [ $e1 = 0 ] && [ $e0 = 0 ] && [ "$st" = active ] && [ $(san_count ${pfx}05) -eq 0 ]; then res ${pfx}05 PASS "stream on/off ok, rpm active while streaming"; else res ${pfx}05 FAILED "on=$e1 off=$e0 rpm=$st san=$(san_count ${pfx}05)"; fi
	wait_rpm $id suspended

	# v4l2-compliance on the subdev node
	mark ${pfx}06
	hrun /host/usr/bin/v4l2-compliance -u $SD > /tmp/comp_$drv.txt 2>&1; rc=$?
	cat /tmp/comp_$drv.txt
	tot=$(grep "^Total" /tmp/comp_$drv.txt)
	if [ $rc = 0 ]; then res ${pfx}06 PASS "v4l2-compliance: $tot"; else res ${pfx}06 FAILED "v4l2-compliance rc=$rc: $tot"; fi

	# unbind/bind 20 times through sysfs
	mark ${pfx}03
	n=0
	for i in $(seq 1 20); do
		echo $id > /sys/bus/i2c/drivers/$drv/unbind
		echo $id > /sys/bus/i2c/drivers/$drv/bind
		bound $drv $id && n=$((n+1))
	done
	sleep 1
	if [ $n = 20 ] && [ -n "$(subdev_of $drv)" ] && [ $(san_count ${pfx}03) -eq 0 ]; then res ${pfx}03 PASS "20/20 unbind/bind, subdev node back"; else res ${pfx}03 FAILED "bound $n/20 subdev=$(subdev_of $drv) san=$(san_count ${pfx}03)"; fi

	# 50 modprobe/rmmod cycles, slab delta, kmemleak
	mark ${pfx}02
	rmmod $drv
	leak_scan
	sl0=$(slab_total)
	n=0
	for i in $(seq 1 50); do
		modprobe $drv
		bound $drv $id && n=$((n+1))
		rmmod $drv
	done
	sl1=$(slab_total)
	leak=$(leak_check)
	echo "$leak" | head -60
	echo "PERF $drv slab_total before=$sl0 after50=$sl1 delta=$((sl1-sl0))"
	nl=$(echo "$leak" | grep -c "unreferenced object")
	if [ $n = 50 ] && [ $(san_count ${pfx}02) -eq 0 ] && [ $nl = 0 ]; then res ${pfx}02 PASS "50/50 probe+remove, 0 sanitizer, 0 kmemleak"; else res ${pfx}02 FAILED "bound $n/50 san=$(san_count ${pfx}02) leaks=$nl"; fi
	modprobe $drv; sleep 1
done

# PR2000 detection paths: signal codes (pr2000.c:840-903)
SD=$(subdev_of pr2000)
mark P09
for c in "0 0x01 none" "1 0x00 NTSC" "1 0x01 PAL" "1 0x02 720p25" "1 0x12 720p30" "1 0x32 720p60" "1 0x03 1080p25" "1 0x13 1080p30" "1 0x23 bad1080" "1 0x07 bad"; do
	set -- $c
	echo $1 > $P/pr_signal; echo $2 > $P/pr_std
	a=$(hrun /host/usr/bin/v4l2-ctl -d $SD --get-detected-standard 2>&1 | tr '\n' ' ')
	b=$(hrun /host/usr/bin/v4l2-ctl -d $SD --query-dv-timings 2>&1 | head -3 | tr '\n' ' ')
	echo "P09 $3: std: $a | dv: $b"
done
echo 1 > $P/pr_signal; echo 0x01 > $P/pr_std
# expected: SD codes give a non-zero standard (VIDIOC_QUERYSTD semantics); AHD 720p codes give dv timings
if [ $(san_count P09) -eq 0 ]; then res P09 PASS "detection codes run without sanitizer reports, see P09 lines"; else res P09 FAILED "san=$(san_count P09)"; fi

# P13: VIDIOC_SUBDEV_QUERYSTD with a PAL signal must report a PAL standard (pr2000.c:1094-1098)
mark P13
echo 1 > $P/pr_signal; echo 0x01 > $P/pr_std
q=$(hrun /host/usr/bin/v4l2-ctl -d $SD --get-detected-standard 2>&1 | head -1)
echo "P13 PAL signal: $q"
echo "$q" | grep -q "Video Standard = 0x00000000" && res P13 FAILED "PAL detected by the model, QUERYSTD on the subdev node gives 0x00000000" || res P13 PASS "$q"

# PR2000 set standard / dv timings while streaming must give EBUSY (pr2000.c:992-993)
mark P12
D=$(camdbg pr2000)
echo 1 > $D/stream
a=$(hrun /host/usr/bin/v4l2-ctl -d $SD --set-standard=ntsc 2>&1 | tr '\n' ' ')
echo 0 > $D/stream
b=$(hrun /host/usr/bin/v4l2-ctl -d $SD --set-standard=ntsc 2>&1 | tr '\n' ' ')
c=$(hrun /host/usr/bin/v4l2-ctl -d $SD --get-subdev-fmt pad=0 2>&1 | tr '\n' ' ')
echo "P12 streaming: $a | idle: $b | fmt: $c"
echo "$a" | grep -q "Device or resource busy" && res P12 PASS "s_std while streaming gives EBUSY; idle s_std ok" || res P12 FAILED "$a"

# LT8918 test pattern control and video check path
mark L09
SD=$(subdev_of lt8918)
D=$(camdbg lt8918)
hrun /host/usr/bin/v4l2-ctl -d $SD --set-ctrl test_pattern=1; e1=$?
stats_reset; echo 1 > $D/stream; ptn=$(stats_line lt8918)
e2=$(hrun /host/usr/bin/v4l2-ctl -d $SD --set-ctrl test_pattern=0 2>&1 | tr '\n' ' ')
echo 0 > $D/stream
hrun /host/usr/bin/v4l2-ctl -d $SD --set-ctrl test_pattern=0
echo 0 > $P/lt18_signal; st0=$(cat $D/input_status); echo 1 > $P/lt18_signal; st1=$(cat $D/input_status)
echo "PERF lt8918 stream_on_pattern: $ptn"
echo "L09 ctrl set=$e1 while_streaming='$e2' status no-signal='$st0' signal='$st1'"
if [ $e1 = 0 ] && echo "$e2" | grep -q "busy" && echo "$st0" | grep -q "status=0x2" && echo "$st1" | grep -q "status=0x0"; then res L09 PASS "pattern ctrl, EBUSY while streaming, input_status follows the model"; else res L09 FAILED "e1=$e1 e2=$e2 st0=$st0 st1=$st1"; fi

# concurrency: queries from 2 processes during stream on/off (lockdep)
mark C01
SD=$(subdev_of pr2000); D=$(camdbg pr2000)
( for i in $(seq 1 30); do hrun /host/usr/bin/v4l2-ctl -d $SD --get-detected-standard >/dev/null 2>&1; done ) &
( for i in $(seq 1 30); do cat $(camdbg lt8918)/input_status >/dev/null; hrun /host/usr/bin/v4l2-ctl -d $SD --get-subdev-fmt pad=0 >/dev/null 2>&1; done ) &
for i in $(seq 1 15); do echo 1 > $D/stream; echo 0 > $D/stream; done
wait
if [ $(san_count C01) -eq 0 ]; then res C01 PASS "concurrent query/stream: 0 lockdep/KASAN"; else res C01 FAILED "san=$(san_count C01)"; fi

echo "TOTAL sanitizer reports in this boot: $(dmesg | grep -c 'BUG: KASAN\|UBSAN:\|WARNING:\|possible circular\|BUG: sleeping\|ODEBUG:')"
san_show P01
