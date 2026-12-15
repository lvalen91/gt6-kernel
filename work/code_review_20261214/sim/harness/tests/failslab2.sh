# TEST ONLY: slab allocation failure during module load and probe, fixed range.
# For N = 1..250: the Nth fault-injection point in the modprobe task fails
# (/proc/self/fail-nth, failslab with ignore-gfp-wait=N). Allocations with
# __GFP_NOWARN fail without a message, so the loop does not stop early.
. /share/tests/common.sh
base_setup
modprobe gt6sim_cam
modprobe gt6sim_drm kms=0
echo N > /sys/kernel/debug/failslab/ignore-gfp-wait
echo 0 > /sys/kernel/debug/failslab/verbose
echo 0 > /sys/kernel/debug/failslab/probability
NMAX=250
for spec in "pr2000 pr2000 /sys/bus/i2c/drivers/pr2000/0-005c 0-005c" "lt8918 lt8918 /sys/bus/i2c/drivers/lt8918/0-0020 0-0020" \
            "lontium-lt8911exb lt8911exb /sys/bus/i2c/drivers/lt8911exb/0-0029 0-0029" "zxw-io zxw_io /dev/zxw_io zxw-io"; do
	set -- $spec; mod=$1; nm=$2; chk=$3; dev=$4
	mark FS2_$nm
	nb=0; nload=0; firstok=0
	for n in $(seq 1 $NMAX); do
		sh -c "echo $n > /proc/self/fail-nth; exec modprobe $mod" > /dev/null 2>&1 || nload=$((nload+1))
		if [ -e $chk ]; then [ $firstok = 0 ] && firstok=$n; else nb=$((nb+1)); fi
		rmmod $mod > /dev/null 2>&1
	done
	pf=$(dmesg | sed -n "/gt6sim MARK FS2_$nm\$/,\$p" | grep -c "$dev.*probe with driver.*failed\|$dev.*error -ENOMEM\|$dev.*: error -12")
	modprobe $mod; sleep 1; [ -e $chk ] && ok=1 || ok=0; rmmod $mod
	leak_scan; leak=$(leak_check); nl=$(echo "$leak" | grep -c "unreferenced object"); echo "$leak" | head -30
	s=$(san_count FS2_$nm)
	echo "FS2 $nm: N=1..$NMAX modprobe_failed=$nload not_bound=$nb probe_fail_msgs=$pf clean_probe_after=$ok sanitizer=$s kmemleak=$nl"
	dmesg | sed -n "/gt6sim MARK FS2_$nm\$/,\$p" | grep "$dev" | sort | uniq -c | sort -rn | head -8
	if [ $s = 0 ] && [ $ok = 1 ] && [ $nl = 0 ]; then res FS2_$nm PASS "fail-nth 1..$NMAX: probe failures $pf, 0 sanitizer, 0 kmemleak, clean probe after"; else res FS2_$nm FAILED "san=$s ok=$ok leaks=$nl"; fi
	san_show FS2_$nm
done
echo "TOTAL sanitizer reports in this boot: $(dmesg | grep -c 'BUG: KASAN\|UBSAN:\|WARNING:\|possible circular\|BUG: sleeping\|ODEBUG:')"
