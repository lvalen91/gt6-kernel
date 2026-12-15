# TEST ONLY: LT8911EXB tests part 2 (KMS enable paths, AUX, debugfs, faults in enable).
# Removal order: unbind the KMS device, then unload the bridge module. The DSI host
# stays bound (part 1 showed a KASAN use-after-free when the host goes first).
. /share/tests/common.sh
base_setup
id=0-0029; drv=lt8911exb; mod=lontium-lt8911exb
KMS=/sys/bus/platform/drivers/gt6sim-kms
reload_lt() { echo display > $KMS/unbind 2>/dev/null; rmmod $mod; modprobe $mod $1; sleep 1; echo display > $KMS/bind; sleep 1; }
# KMS path
modprobe gt6sim_drm kms=1
modprobe $mod; sleep 2
ls /dev/dri; hrun /host/usr/bin/modetest -M gt6sim -c 2>&1 | head -20
CONN=$(hrun /host/usr/bin/modetest -M gt6sim -c 2>/dev/null | awk '/^[0-9]+\t/ && /connected/ {print $1; exit}')
echo "connector=$CONN"
setmode() { stats_reset; t0=$(now_ns); hrun /host/usr/bin/modetest -M gt6sim -s $CONN:1920x1080 < /dev/null > /tmp/mt.txt 2>&1; rc=$?; t1=$(now_ns); echo "modetest rc=$rc time_ns=$((t1-t0)) stats: $(stats_line lt8911exb)"; }
for m in handoff handoff_fail soft-reset gpio-reset; do
	mark E06_$m
	case $m in
	handoff) ;;
	handoff_fail) echo 0 > $P/lt11_pll_lock ;;
	soft-reset|gpio-reset) reload_lt init_mode=$m;;
	esac
	setmode
	echo "PERF lt8911exb enable_$m: $(stats_line lt8911exb) time_ns=$((t1-t0))"
	dmesg | sed -n "/gt6sim MARK E06_$m\$/,\$p" | grep "$id\|gt6sim" | cut -c16- | head -30
	echo 1 > $P/lt11_pll_lock
	ok=0
	case $m in
	handoff) dmesg | sed -n "/gt6sim MARK E06_$m\$/,\$p" | grep -q "handoff: kept boot firmware setup" && ok=1;;
	handoff_fail) dmesg | sed -n "/gt6sim MARK E06_$m\$/,\$p" | grep -q "handoff failed" && dmesg | sed -n "/gt6sim MARK E06_$m\$/,\$p" | grep -q "TX PLL not locked" && ok=1;;
	*) dmesg | sed -n "/gt6sim MARK E06_$m\$/,\$p" | grep -q "eDP link up" && ok=1;;
	esac
	if [ $rc = 0 ] && [ $ok = 1 ] && [ $(san_count E06_$m) = 0 ]; then res E06_$m PASS "atomic_enable path $m ran, 0 sanitizer"; else res E06_$m FAILED "rc=$rc ok=$ok san=$(san_count E06_$m)"; cat /tmp/mt.txt | tail -5; fi
done

# AUX channel through /dev/drm_dp_aux0
mark E10
A=$(ls /dev/drm_dp_aux* | head -1)
stats_reset; t0=$(now_ns); d=$(dd if=$A bs=1 count=16 2>/dev/null | hexdump -C | head -2); t1=$(now_ns)
echo "E10 aux read: $d time_ns=$((t1-t0)) stats: $(stats_line lt8911exb)"
echo "PERF lt8911exb aux_read16: $(stats_line lt8911exb) time_ns=$((t1-t0))"
echo 0 > $P/lt11_aux_ok
t0=$(now_ns); dd if=$A bs=1 count=1 of=/dev/null 2>/tmp/dd.txt; r=$?; t1=$(now_ns); echo 1 > $P/lt11_aux_ok
echo "E10 aux dead: rc=$r $(cat /tmp/dd.txt | head -1) time_ns=$((t1-t0))"
echo "$d" | grep -q "12 0a 82" && [ $r != 0 ] && [ $(san_count E10) = 0 ] && res E10 PASS "DPCD read 12 0a 82 from model; dead AUX gives an error" || res E10 FAILED "d=$d r=$r"

# debugfs register dump
mark E11
R=$(find /sys/kernel/debug/dri -name lt8911exb_regs | head -1)
stats_reset; cat $R > /tmp/regs.txt; echo "E11 file=$R lines=$(wc -l < /tmp/regs.txt) stats: $(stats_line lt8911exb)"; head -3 /tmp/regs.txt
[ -n "$R" ] && [ $(wc -l < /tmp/regs.txt) -ge 140 ] && res E11 PASS "regs dump $(wc -l < /tmp/regs.txt) lines" || res E11 FAILED "R=$R"

# two consecutive I2C faults in probe: the chip ID retry (2 tries) cannot hide them
mark E05b
echo display > $KMS/unbind; rmmod $mod
echo $((0x29)) > $P/fail_addr; echo 5 > $P/fail_errno; echo 2 > $P/fail_count; fails=0
for n in 1 2 3 4; do stats_reset; echo $n > $P/fail_at; modprobe $mod; bound $drv $id || fails=$((fails+1)); echo "FI lt8911exb 2-fault N=$n bound=$(bound $drv $id && echo y || echo n) msg=$(dmesg | grep $id | tail -1 | cut -c16-)"; rmmod $mod; done
echo 0 > $P/fail_at; echo 1 > $P/fail_count; echo 0 > $P/fail_addr
[ $(san_count E05b) = 0 ] && res E05b PASS "2 consecutive faults N=1..4: probe failed $fails/4, 0 sanitizer" || res E05b FAILED "san=$(san_count E05b)"
modprobe $mod; sleep 1; echo display > $KMS/bind; sleep 1

# I2C faults during atomic_enable (soft-reset mode is loaded now: gpio-reset)
reload_lt init_mode=soft-reset
echo $((0x29)) > $P/fail_addr; echo 5 > $P/fail_errno
setmode; Te=$(stats_get lt8911exb 3); echo "FI lt8911exb enable transfers T=$Te"
step=$(( (Te + 39) / 40 )); [ $step -lt 1 ] && step=1
mark E12
cnt=0; failmsg=0
n=1; while [ $n -le $Te ]; do
	stats_reset; echo $n > $P/fail_at
	hrun /host/usr/bin/modetest -M gt6sim -s $CONN:1920x1080 < /dev/null > /dev/null 2>&1
	dmesg | tail -20 | grep -q "configuration failed\|read failed\|write .* failed\|sequence failed\|DPCD" && failmsg=$((failmsg+1))
	cnt=$((cnt+1)); n=$((n+step))
done
echo 0 > $P/fail_at; echo 0 > $P/fail_addr
echo "FI lt8911exb enable: $cnt runs (step $step), runs with an error message: $failmsg"
[ $(san_count E12) = 0 ] && res E12 PASS "enable faults N=1..$Te step $step: $cnt runs, 0 sanitizer" || res E12 FAILED "san=$(san_count E12)"
san_show E12

# remove the bridge driver while the KMS device holds the bridge (framework limit test)
mark E14
rmmod $mod; r=$?
echo "E14 rmmod while KMS bound rc=$r"
lsmod | grep lt8911
hrun /host/usr/bin/modetest -M gt6sim -c > /dev/null 2>&1
rmmod gt6sim_drm
echo "E14 sanitizer: $(san_count E14)"
san_show E14
[ $(san_count E14) = 0 ] && res E14 PASS "rmmod rc=$r, 0 sanitizer" || res E14 FAILED "rmmod rc=$r, sanitizer reports=$(san_count E14)"
echo "TOTAL sanitizer reports in this boot: $(dmesg | grep -c 'BUG: KASAN\|UBSAN:\|WARNING:\|possible circular\|BUG: sleeping\|ODEBUG:')"
