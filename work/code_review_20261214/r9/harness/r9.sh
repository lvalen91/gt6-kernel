# TEST ONLY: round 9 tests of pr2000 queries while the device streams (F-P01, F03).
# The I2C model prints each register access with trace=1. The tests count the
# transfers (stats) and the writes to page 0 register 0x11 (trace lines).
. /share/tests/common.sh
base_setup
modprobe gt6sim_cam; modprobe pr2000; modprobe lt8918; sleep 1
SD=$(subdev_of pr2000); D=$(camdbg pr2000)
# w11 <mark>: count of the trace lines "pr2000 W 0011" after the mark
# If the kernel log does not hold the mark, the result is NOMARK (the test fails).
w11() { dmesg | grep -q "gt6sim MARK $1\$" || { echo NOMARK; return; }; dmesg | sed -n "/gt6sim MARK $1\$/,\$p" | grep -c "gt6sim_i2c: pr2000 W 0011 = "; }
wall() { dmesg | grep -q "gt6sim MARK $1\$" || { echo NOMARK; return; }; dmesg | sed -n "/gt6sim MARK $1\$/,\$p" | grep -c "gt6sim_i2c: pr2000 W "; }
# Stream start and stop without trace lines (a start has about 250 writes).
stream() { echo 0 > $P/trace; echo $1 > $D/stream; r=$?; echo 1 > $P/trace; return $r; }
qstd() { hrun /host/usr/bin/v4l2-ctl -d $SD --get-detected-standard 2>&1 | tr '\n' ' '; }
qdv() { hrun /host/usr/bin/v4l2-ctl -d $SD --query-dv-timings 2>&1 | head -3 | tr '\n' ' '; }
echo 1 > $P/trace

# R9.1 (P13): QUERYSTD while not streaming gives the detected standard.
mark R9_1
echo 1 > $P/pr_signal; echo 0x01 > $P/pr_std
a=$(qstd)
echo 0x00 > $P/pr_std; stats_reset
b=$(qstd)
echo "R9.1 idle PAL: $a | idle NTSC (input changed): $b | stats: $(stats_line pr2000) | W 0011 lines=$(w11 R9_1)"
if echo "$a" | grep -q "Video Standard = 0x000000ff" && echo "$b" | grep -q "Video Standard = 0x0000b000" && [ $(san_count R9_1) = 0 ]; then
	res R9.1 PASS "QUERYSTD idle gives PAL 0x000000ff, then NTSC 0x0000b000; W 0011 lines=$(w11 R9_1)"
else res R9.1 FAILED "a=$a b=$b san=$(san_count R9_1)"; fi
echo 0x01 > $P/pr_std; qstd > /dev/null
wait_rpm 0-005c suspended

# R9.2: QUERYSTD while streaming gives EBUSY and no I2C transfer.
stream 1; e1=$?
mark R9_2
echo 0x00 > $P/pr_std
stats_reset
a=$(qstd)
x=$(stats_get pr2000 3); w=$(stats_get pr2000 7); n11=$(w11 R9_2); nw=$(wall R9_2)
echo "R9.2 streaming (start exit $e1), input changed PAL->NTSC: QUERYSTD: $a | stats: $(stats_line pr2000) | W lines=$nw | W 0011 lines=$n11"
if [ $e1 = 0 ] && echo "$a" | grep -q "VIDIOC_QUERYSTD: failed: Device or resource busy" && [ "$x" = 0 ] && [ "$w" = 0 ] && [ "$n11" = 0 ] && [ "$nw" = 0 ] && [ $(san_count R9_2) = 0 ]; then
	res R9.2 PASS "QUERYSTD while streaming: EBUSY, transfers=$x, register writes=$w, W 0011 lines=$n11"
else res R9.2 FAILED "out=$a xfers=$x reg_wr=$w w11=$n11 san=$(san_count R9_2)"; fi

# R9.3: g_input_status while streaming gives the last status and no I2C transfer.
mark R9_3
echo 0 > $P/pr_signal
stats_reset
a=$(cat $D/input_status)
x=$(stats_get pr2000 3); w=$(stats_get pr2000 7); n11=$(w11 R9_3); nw=$(wall R9_3)
echo "R9.3 streaming, signal removed in the model: input_status: $a | stats: $(stats_line pr2000) | W lines=$nw | W 0011 lines=$n11"
if [ "$a" = "ret=0 status=0x0" ] && [ "$x" = 0 ] && [ "$w" = 0 ] && [ "$n11" = 0 ] && [ "$nw" = 0 ] && [ $(san_count R9_3) = 0 ]; then
	res R9.3 PASS "g_input_status while streaming: last status ($a), transfers=$x, register writes=$w, W 0011 lines=$n11"
else res R9.3 FAILED "out=$a xfers=$x reg_wr=$w w11=$n11 san=$(san_count R9_3)"; fi

# R9.4: query_dv_timings while streaming uses the last status (PAL) and no I2C transfer.
mark R9_4
stats_reset
a=$(qdv)
x=$(stats_get pr2000 3); w=$(stats_get pr2000 7); n11=$(w11 R9_4)
echo "R9.4 streaming, last status PAL, model has no signal: query-dv-timings: $a | stats: $(stats_line pr2000) | W 0011 lines=$n11"
if echo "$a" | grep -q "Numerical result out of range" && [ "$x" = 0 ] && [ "$w" = 0 ] && [ "$n11" = 0 ] && [ $(san_count R9_4) = 0 ]; then
	res R9.4 PASS "query_dv_timings while streaming: ERANGE for the last status PAL (not ENOLINK), transfers=$x, W 0011 lines=$n11"
else res R9.4 FAILED "out=$a xfers=$x reg_wr=$w w11=$n11 san=$(san_count R9_4)"; fi

# R9.5: after stream stop, the queries detect again (control for R9.2-R9.4).
stream 0; e0=$?
mark R9_5
stats_reset
a=$(cat $D/input_status); x1=$(stats_get pr2000 3)
b=$(qstd); c=$(qdv)
echo "R9.5 idle (stop exit $e0), model has no signal: input_status: $a (transfers=$x1) | QUERYSTD: $b | dv: $c | W 0011 lines=$(w11 R9_5)"
if [ $e0 = 0 ] && [ "$a" = "ret=0 status=0x2" ] && [ "$x1" -gt 0 ] && echo "$b" | grep -q "Video Standard = 0x00000000" && echo "$c" | grep -q "Link has been severed" && [ "$(w11 R9_5)" != NOMARK ] && [ "$(w11 R9_5)" -gt 0 ] && [ $(san_count R9_5) = 0 ]; then
	res R9.5 PASS "after stream stop: detection runs again (status 0x2, ENOLINK, transfers=$x1, W 0011 lines=$(w11 R9_5))"
else res R9.5 FAILED "a=$a x1=$x1 b=$b c=$c san=$(san_count R9_5)"; fi

# R9.6: AHD 720p25 stream: query_dv_timings gives the timings of the last detection.
echo 1 > $P/pr_signal; echo 0x02 > $P/pr_std
t=$(hrun /host/usr/bin/v4l2-ctl -d $SD --set-dv-bt-timings query 2>&1 | tr '\n' ' ')
stream 1; e1=$?
mark R9_6
echo 0x01 > $P/pr_std
stats_reset
a=$(qdv); s=$(cat $D/input_status); q=$(qstd)
x=$(stats_get pr2000 3); n11=$(w11 R9_6)
echo "R9.6 set timings: $t | streaming 720p25 (start exit $e1), input changed to PAL: dv: $a | input_status: $s | QUERYSTD: $q | stats: $(stats_line pr2000) | W 0011 lines=$n11"
stream 0
if [ $e1 = 0 ] && echo "$a" | grep -q "Active width: 1280" && [ "$s" = "ret=0 status=0x0" ] && echo "$q" | grep -q "Device or resource busy" && [ "$x" = 0 ] && [ "$n11" = 0 ] && [ $(san_count R9_6) = 0 ]; then
	res R9.6 PASS "720p25 stream: query_dv_timings gives 1280x720 of the last detection, transfers=$x, W 0011 lines=$n11"
else res R9.6 FAILED "dv=$a s=$s q=$q xfers=$x w11=$n11 san=$(san_count R9_6)"; fi

# R9.7: concurrent queries during stream on/off (lockdep), then a kmemleak scan.
echo 0 > $P/trace
mark R9_7
( for i in $(seq 1 30); do hrun /host/usr/bin/v4l2-ctl -d $SD --get-detected-standard >/dev/null 2>&1; cat $D/input_status >/dev/null; done ) &
( for i in $(seq 1 30); do hrun /host/usr/bin/v4l2-ctl -d $SD --query-dv-timings >/dev/null 2>&1; done ) &
for i in $(seq 1 15); do echo 1 > $D/stream; echo 0 > $D/stream; done
wait
leak=$(leak_check)
echo "$leak" | head -40
nl=$(echo "$leak" | grep -c "unreferenced object")
if [ $(san_count R9_7) = 0 ] && [ $nl = 0 ]; then res R9.7 PASS "concurrent queries and 15 stream cycles: 0 sanitizer reports, kmemleak scan: 0 unreferenced objects"; else res R9.7 FAILED "san=$(san_count R9_7) leaks=$nl"; fi
echo "TOTAL sanitizer reports in this boot: $(dmesg | grep -c 'BUG: KASAN\|UBSAN:\|WARNING:\|possible circular\|BUG: sleeping\|ODEBUG:')"
