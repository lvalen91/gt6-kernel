# TEST ONLY: minimal DT variant: no reset/enable GPIO, no supplies, aux-bus panel without driver.
. /share/tests/common.sh
base_setup
modprobe gt6sim_cam; modprobe gt6sim_drm kms=1
mark M01
modprobe pr2000; modprobe lt8918; sleep 1
bound pr2000 0-005c && bound lt8918 0-0020 && b=y || b=n
dmesg | sed -n '/gt6sim MARK M01$/,$p' | grep "0-005c\|0-0020" | cut -c16- | head
e=0; echo 1 > $(camdbg pr2000)/stream || e=1; echo 0 > $(camdbg pr2000)/stream
echo 1 > $(camdbg lt8918)/stream || e=1; echo 0 > $(camdbg lt8918)/stream
[ $b = y ] && [ $e = 0 ] && [ $(san_count M01) = 0 ] && res M01 PASS "PR2000 and LT8918 probe and stream with dummy supplies and no reset GPIO" || res M01 FAILED "b=$b e=$e san=$(san_count M01)"
mark M03
modprobe lontium-lt8911exb; sleep 2
bound lt8911exb 0-0029 && b=y || b=n
br=$(cat /sys/kernel/debug/devices_deferred | tr '\n' ' ')
dmesg | sed -n '/gt6sim MARK M03$/,$p' | grep "0-0029\|aux\|gt6sim-kms" | cut -c16- | head
echo "M03 bound=$b deferred=[$br] drm=$(ls /dev/dri 2>&1)"
[ $b = y ] && echo "$br" | grep -q display && res M03 PASS "aux-bus panel without driver: probe returns 0, bridge is not added, KMS stays deferred (expected by design)" || res M03 FAILED "b=$b deferred=$br"
rmmod lontium-lt8911exb; rmmod gt6sim_drm  # bridge first: the DSI host must go last (see lt8911 part 1)
mark M04
modprobe lontium-lt8911exb init_mode=gpio-reset; sleep 1
bound lt8911exb 0-0029 && b=y || b=n; m=$(dmesg | grep 0-0029 | tail -1 | cut -c16-)
echo "M04 bound=$b $m"; rmmod lontium-lt8911exb
[ $b = n ] && echo "$m" | grep -q "needs reset-gpios" && res M04 PASS "gpio-reset without reset-gpios: EINVAL" || res M04 FAILED "b=$b"
mark M05
modprobe zxw-io; sleep 2
s=""; for i in $(seq 1 12); do s="$s$(gpio_val 8)"; sleep 0.25; done
md=$(cat /sys/touch_type/mic_detect); up=$(cat /sys/touch_type/usb_power)
echo "M05 led=$s mic_detect=[$md] usb_power=[$up]"
/share/tools/zxwtest events 50 > /tmp/ev.txt 2>&1; rc=$?; grep "FAILED\|LATENCY" /tmp/ev.txt
[ -c /dev/zxw_io ] && [ "$md" = 0 ] && [ $rc = 0 ] && [ $(san_count M05) = 0 ] && res M05 PASS "stock GPIO set: probe ok, mic_detect 0 without GPIO, events ok, LED $s" || res M05 FAILED "md=$md rc=$rc"
echo "TOTAL sanitizer reports in this boot: $(dmesg | grep -c 'BUG: KASAN\|UBSAN:\|WARNING:\|possible circular\|BUG: sleeping\|ODEBUG:')"
