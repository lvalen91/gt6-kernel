# TEST ONLY: slab allocation failure during probe (failslab with /proc/self/fail-nth).
# For N = 1, 2, ...: the Nth fault-injection point in the modprobe task fails.
# The loop stops when 3 runs in a row inject no fault (N is past the last call).
. /share/tests/common.sh
base_setup
modprobe gt6sim_cam
modprobe gt6sim_drm kms=0
echo N > /sys/kernel/debug/failslab/ignore-gfp-wait
echo 1 > /sys/kernel/debug/failslab/verbose
echo 0 > /sys/kernel/debug/failslab/verbose_ratelimit_interval_ms
echo 0 > /sys/kernel/debug/failslab/probability
for spec in "pr2000 pr2000 /sys/bus/i2c/drivers/pr2000/0-005c" "lt8918 lt8918 /sys/bus/i2c/drivers/lt8918/0-0020" \
            "lontium-lt8911exb lt8911exb /sys/bus/i2c/drivers/lt8911exb/0-0029" "zxw-io zxw_io /dev/zxw_io"; do
	set -- $spec; mod=$1; nm=$2; chk=$3
	mark FS_$nm
	n=1; quiet=0; inj=0; nb=0
	while [ $quiet -lt 3 ] && [ $n -le 1500 ]; do
		c0=$(dmesg | grep -c "FAULT_INJECTION: forcing a failure")
		sh -c "echo $n > /proc/self/fail-nth; exec modprobe $mod" > /dev/null 2>&1
		c1=$(dmesg | grep -c "FAULT_INJECTION: forcing a failure")
		if [ $c1 -gt $c0 ]; then inj=$((inj+1)); quiet=0; else quiet=$((quiet+1)); fi
		[ -e $chk ] || nb=$((nb+1))
		rmmod $mod > /dev/null 2>&1
		n=$((n+1))
	done
	modprobe $mod; sleep 1; [ -e $chk ] && ok=1 || ok=0; rmmod $mod
	leak_scan; leak=$(leak_check); nl=$(echo "$leak" | grep -c "unreferenced object")
	echo "$leak" | head -30
	s=$(san_count FS_$nm)
	echo "FS $nm: runs=$((n-1)) injected=$inj not_bound=$nb clean_probe_after=$ok sanitizer=$s kmemleak=$nl"
	if [ $s = 0 ] && [ $ok = 1 ] && [ $nl = 0 ]; then res FS_$nm PASS "fail-nth 1..$((n-1)): $inj injected, 0 sanitizer, 0 kmemleak, clean probe after"; else res FS_$nm FAILED "san=$s ok=$ok leaks=$nl"; fi
	san_show FS_$nm
done
echo "TOTAL sanitizer reports in this boot: $(dmesg | grep -c 'BUG: KASAN\|UBSAN:\|WARNING:\|possible circular\|BUG: sleeping\|ODEBUG:')"
