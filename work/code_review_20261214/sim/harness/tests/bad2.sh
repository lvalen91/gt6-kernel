# TEST ONLY: B05 diagnostic. zxw-io with GPIO line numbers out of the bank range (bad DT).
. /share/tests/common.sh
base_setup
mark B05
modprobe zxw-io; sleep 2
d=$(cat /sys/kernel/debug/devices_deferred | tr '\t\n' '  ')
echo "B05 devices_deferred=[$d] dev=$(ls /dev/zxw_io 2>&1)"
echo "$d" | grep -q "zxw-io" && res B05 FAILED "zxw-io stays deferred (EPROBE_DEFER) with a bad GPIO specifier; device not created" || res B05 PASS "zxw-io not deferred: $d"
