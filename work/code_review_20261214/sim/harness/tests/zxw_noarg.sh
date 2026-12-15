# TEST ONLY: zxw-io without the zxw.config_addr= argument (run with NOZXW=1).
. /share/tests/common.sh
base_setup
mark Z16
modprobe zxw-io; sleep 1
m=$(dmesg | grep "zxw_io zxw-io" | cut -c16- | tr '\n' ' ')
echo "Z16 $m"
/share/tools/zxwtest events 20 > /tmp/ev.txt 2>&1; grep "CHECK abs\|FAILS" /tmp/ev.txt
echo "$m" | grep -q "no zxw.config_addr= argument" && echo "$m" | grep -q "range 1080x1920, swap 0" && [ $(san_count Z16) = 0 ] && res Z16 PASS "defaults: $m" || res Z16 FAILED "$m"
