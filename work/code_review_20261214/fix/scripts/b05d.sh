# TEST ONLY (added for the F06 fix): B05D. zxw-io is loaded before the GPIO provider (gpio-sim).
# The device must stay deferred. After the provider is loaded, the device must probe.
. /share/tests/common.sh
mark B05D
modprobe zxw-io; sleep 2
d=$(cat /sys/kernel/debug/devices_deferred | tr '\t\n' '  ')
e1=$(ls /dev/zxw_io 2>&1)
echo "B05D before provider: devices_deferred=[$d] dev=$e1"
modprobe gpio-sim; sleep 4
d2=$(cat /sys/kernel/debug/devices_deferred | tr '\t\n' '  ')
e2=$(ls /dev/zxw_io 2>&1)
echo "B05D after provider: devices_deferred=[$d2] dev=$e2 san=$(san_count B05D)"
dmesg | grep -i "zxw" | tail -8
if echo "$d" | grep -q "zxw" && [ "$e2" = /dev/zxw_io ] && [ $(san_count B05D) = 0 ]; then res B05D PASS "deferred without the provider, probed after the provider"; else res B05D FAILED "before=[$d] after=[$d2] dev=$e2"; fi
