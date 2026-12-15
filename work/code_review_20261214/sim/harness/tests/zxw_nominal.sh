# TEST ONLY: zxw-io tests (nominal DT, runtime zxw.config_addr of the unit).
. /share/tests/common.sh
base_setup
SIMDEV=$(dirname $(find /sys/devices/platform -name sim_gpio0 -type d | head -1))
echo "gpio-sim sysfs: $SIMDEV"
mark Z01
modprobe zxw-io; sleep 1
cfg=$(dmesg | grep "zxw_io zxw-io: touch type" | tail -1 | cut -c16-)
echo "Z01 $cfg"
if [ -c /dev/zxw_io ] && echo "$cfg" | grep -q "touch type 1 (gt9xx), range 1080x1920, swap 0, mirror 0/0, origin 0" && [ $(san_count Z01) = 0 ]; then res Z01 PASS "probe ok; $cfg"; else res Z01 FAILED "$cfg"; fi

# GPIO states after probe (raw values; DT flags ignored by design, zxw-io.c:1161-1166)
mark Z02
for g in 8 9 10 11 12 13 14 15 16; do echo "Z02 gpio$g=$(gpio_val $g)"; done
v="$(gpio_val 10)$(gpio_val 11)$(gpio_val 12)$(gpio_val 13)$(gpio_val 14)"
[ "$v" = "11101" ] && res Z02 PASS "cam1/2/3 reset high after pulse, usb-hub low, wakeup high" || res Z02 FAILED "cam1,cam2,cam3,hub,wakeup=$v"

# LED blink: led_delay 1000 ms default (zxw-io.c:1734); sample gpio8 each 250 ms for 4 s
mark Z07
s=""; for i in $(seq 1 16); do s="$s$(gpio_val 8)"; sleep 0.25; done
echo "Z07 led samples=$s"
echo "$s" | grep -q 0 && echo "$s" | grep -q 1 && res Z07 PASS "LED gpio toggles: $s" || res Z07 FAILED "$s"
echo 2 > /sys/touch_type/led_delay
s=""; for i in $(seq 1 16); do s="$s$(gpio_val 8)"; sleep 0.1; done
echo "Z07 led_delay=200ms samples=$s"

# sysfs ABI (abi_compat.tsv names)
mark Z05
miss=""
for f in /sys/touch_type/uevent_point /sys/touch_type/ts_debug /sys/touch_type/touch_type /sys/touch_type/led_delay /sys/touch_type/mic_detect /sys/touch_type/usb_power /sys/touch_type/ota_verify /sys/board_properties/virtualkeys.TouchScreenZXW /sys/board_properties/virtual_exchange; do [ -e $f ] || miss="$miss $f"; done
ls -la /sys/touch_type /sys/board_properties
for f in /sys/touch_type/* /sys/board_properties/*; do echo "Z05 $f=[$(cat $f 2>&1)]"; done
[ -z "$miss" ] && res Z05 PASS "all 9 vendor sysfs files exist" || res Z05 FAILED "missing:$miss"

# usb_power: probe leaves the line as is (zxw-io.c:1652-1655); write 1/0
mark Z06
a=$(cat /sys/touch_type/usb_power); echo 1 > /sys/touch_type/usb_power; b=$(cat /sys/touch_type/usb_power); g1=$(gpio_val 15)
echo 0 > /sys/touch_type/usb_power; c=$(cat /sys/touch_type/usb_power); g0=$(gpio_val 15)
gpio_pull 16 pull-down; m0=$(cat /sys/touch_type/mic_detect); gpio_pull 16 pull-up; m1=$(cat /sys/touch_type/mic_detect)
echo "Z06 usb_power initial=$a after1=$b gpio=$g1 after0=$c gpio=$g0 mic(pull-down)=$m0 mic(pull-up)=$m1"
[ "$b$g1$c$g0" = "1100" ] && [ "$m0$m1" = "10" ] && res Z06 PASS "usb_power drives gpio15; mic_detect is inverted gpio16" || res Z06 FAILED "usb=$b$g1$c$g0 mic=$m0$m1"

# events and latency through a uinput source
mark Z03
/share/tools/zxwtest events 500 > /tmp/ev.txt 2>&1; rc=$?
cat /tmp/ev.txt
grep "^LATENCY_NS\|^BURST" /tmp/ev.txt | sed 's/^/PERF zxw-io /'
[ $rc = 0 ] && [ $(san_count Z03) = 0 ] && res Z03 PASS "$(grep -c 'PASS' /tmp/ev.txt) checks pass" || res Z03 FAILED "rc=$rc fails: $(grep FAILED /tmp/ev.txt | tr '\n' ';') san=$(san_count Z03)"

mark Z04
/share/tools/zxwtest uevent > /tmp/ue.txt 2>&1; rc=$?
cat /tmp/ue.txt
[ $rc = 0 ] && res Z04 PASS "uevent KOBJ_CHANGE with the env; bad strings rejected" || res Z04 FAILED "$(grep FAILED /tmp/ue.txt | tr '\n' ';')"

# no unbind attribute (suppress_bind_attrs, zxw-io.c:1866-1867)
mark Z09
ls /sys/bus/platform/drivers/zxw_io/
[ ! -e /sys/bus/platform/drivers/zxw_io/unbind ] && res Z09 PASS "no bind/unbind files (suppress_bind_attrs)" || res Z09 FAILED "unbind file exists"

# rmmod while /dev/zxw_io is open
mark Z14
exec 7</dev/zxw_io
rmmod zxw-io 2>/tmp/rm.txt; r=$?
exec 7<&-
echo "Z14 rmmod with open file rc=$r $(cat /tmp/rm.txt)"
lsmod | grep -q zxw_io && [ $r != 0 ] && res Z14 PASS "rmmod refused while /dev/zxw_io is open (module reference)" || res Z14 FAILED "rc=$r"

# Z10 (system suspend) runs in pm.sh: the virtio-9p share stops the shell after a device suspend.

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
