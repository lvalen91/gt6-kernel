# TEST ONLY: zxw-io tests part 2 (concurrency and probe/remove cycles).
. /share/tests/common.sh
base_setup
modprobe zxw-io; sleep 1
# concurrency: sysfs writes, /dev/zxw_io writes and events at the same time
mark C02
( for i in $(seq 1 200); do echo $((i%10)) > /sys/touch_type/touch_type; echo 3 > /sys/touch_type/ts_debug; echo 0 > /sys/touch_type/ts_debug; done ) &
( for i in $(seq 1 200); do printf '\x10\x00\x20\x00' > /dev/zxw_io; printf '\x00\x00\x00\x80' > /dev/zxw_io; done ) &
/share/tools/zxwtest events 300 > /tmp/ev2.txt 2>&1
wait
echo 0 > /sys/touch_type/touch_type
grep "^LATENCY\|FAILED" /tmp/ev2.txt
[ $(san_count C02) = 0 ] && res C02 PASS "concurrent sysfs, dev writes and events: 0 lockdep/KASAN" || res C02 FAILED "san=$(san_count C02)"

# 50 modprobe/rmmod cycles with a connected touch source
mark Z08
rmmod zxw-io
/share/tools/zxwtest source 40 > /dev/null 2>&1 &
sleep 0.5
leak_scan; sl0=$(slab_total); n=0
for i in $(seq 1 50); do modprobe zxw-io; [ -c /dev/zxw_io ] && n=$((n+1)); rmmod zxw-io; done
wait
sl1=$(slab_total); leak=$(leak_check); echo "$leak" | head -40; nl=$(echo "$leak" | grep -c "unreferenced object")
echo "PERF zxw-io slab_total before=$sl0 after50=$sl1 delta=$((sl1-sl0))"
[ $n = 50 ] && [ $(san_count Z08) = 0 ] && [ $nl = 0 ] && res Z08 PASS "50/50 probe+remove, 0 sanitizer, 0 kmemleak" || res Z08 FAILED "n=$n san=$(san_count Z08) leaks=$nl"

# cycles while a source device is connected the whole time (connect/disconnect paths)
mark Z11
/share/tools/zxwtest source 30 > /tmp/ev3.txt 2>&1 &
EP=$!
sleep 2
n=0; for i in $(seq 1 20); do modprobe zxw-io; [ -c /dev/zxw_io ] && n=$((n+1)); sleep 0.2; rmmod zxw-io; done
kill $EP 2>/dev/null; wait
[ $n = 20 ] && [ $(san_count Z11) = 0 ] && res Z11 PASS "20 probe/remove with an active event source, 0 sanitizer" || res Z11 FAILED "n=$n san=$(san_count Z11)"
san_show Z01
echo "TOTAL sanitizer reports in this boot: $(dmesg | grep -c 'BUG: KASAN\|UBSAN:\|WARNING:\|possible circular\|BUG: sleeping\|ODEBUG:')"
