# TEST ONLY: bad DT variant: wrong lane counts, bad tx-swing-level, GPIO out of range.
. /share/tests/common.sh
base_setup
modprobe gt6sim_cam; modprobe gt6sim_drm kms=0
chk() { # chk <id> <mod> <i2c id or path> <expected text>
	mark $1; modprobe $2; sleep 1
	if [ -e /sys/bus/i2c/devices/$3/driver ]; then b=y; else b=n; fi
	m=$(dmesg | sed -n "/gt6sim MARK $1\$/,\$p" | grep "$3" | tail -2 | cut -c16- | tr '\n' ' ')
	echo "$1 bound=$b msg=$m"
	[ $b = n ] && echo "$m" | grep -q "$4" && [ $(san_count $1) = 0 ] && res $1 PASS "probe refused: $4" || res $1 FAILED "b=$b m=$m"
}
chk B01 pr2000 0-005c "3 data lanes not supported"
chk B02 lt8918 0-0020 "4 data lanes not supported"
chk B03 lontium-lt8911exb 0-0029 "invalid tx-swing-level 13"
mark B04
modprobe zxw-io; sleep 1
m=$(dmesg | sed -n '/gt6sim MARK B04$/,$p' | grep zxw | cut -c16- | tr '\n' ' ')
echo "B04 $m"
[ -c /dev/zxw_io ] && [ $(san_count B04) = 0 ] && res B04 PASS "GPIO numbers out of range: probe continues, functions disabled" || res B04 FAILED "$m"
echo "TOTAL sanitizer reports in this boot: $(dmesg | grep -c 'BUG: KASAN\|UBSAN:\|WARNING:\|possible circular\|BUG: sleeping\|ODEBUG:')"
