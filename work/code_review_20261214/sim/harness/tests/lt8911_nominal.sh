# TEST ONLY: LT8911EXB tests (nominal DT): probe cycles, faults, KMS enable, AUX.
. /share/tests/common.sh
base_setup
id=0-0029; drv=lt8911exb; mod=lontium-lt8911exb
modprobe gt6sim_drm kms=0
mark E01
stats_reset; modprobe $mod; sleep 1
if bound $drv $id && dmesg | grep -q "attach lt8911exb: lanes 4 format 0 mode_flags 0x801" && [ $(san_count E01) = 0 ]; then res E01 PASS "probe ok, DSI attach 4 lanes RGB888 flags 0x801, stats: $(stats_line lt8911exb)"; else res E01 FAILED "bound=$(bound $drv $id && echo y)"; fi
echo "PERF lt8911exb probe: $(stats_line lt8911exb)"
mark E03
n=0; for i in $(seq 1 20); do echo $id > /sys/bus/i2c/drivers/$drv/unbind; echo $id > /sys/bus/i2c/drivers/$drv/bind; bound $drv $id && n=$((n+1)); done
[ $n = 20 ] && [ $(san_count E03) = 0 ] && res E03 PASS "20/20 unbind/bind" || res E03 FAILED "n=$n san=$(san_count E03)"
mark E02
rmmod $mod; leak_scan; sl0=$(slab_total); n=0
for i in $(seq 1 50); do modprobe $mod; bound $drv $id && n=$((n+1)); rmmod $mod; done
sl1=$(slab_total); leak=$(leak_check); echo "$leak" | head -40; nl=$(echo "$leak" | grep -c "unreferenced object")
echo "PERF lt8911exb slab_total before=$sl0 after50=$sl1 delta=$((sl1-sl0))"
[ $n = 50 ] && [ $(san_count E02) = 0 ] && [ $nl = 0 ] && res E02 PASS "50/50 probe+remove, 0 sanitizer, 0 kmemleak" || res E02 FAILED "n=$n san=$(san_count E02) leaks=$nl"

mark E04
echo 0x123456 > $P/lt11_chipid; modprobe $mod; sleep 1
bound $drv $id && b=y || b=n; m=$(dmesg | grep "$id" | grep -i "chip id" | tail -1)
rmmod $mod; echo 0x1705e0 > $P/lt11_chipid
echo "E04 bound=$b msg=$m"
[ $b = y ] && echo "$m" | grep -q "unexpected chip id 12 34 56" && res E04 PASS "wrong ID: warning only, probe continues (design D.005)" || res E04 FAILED "bound=$b"

# I2C faults during probe
echo $((0x29)) > $P/fail_addr
stats_reset; modprobe $mod; sleep 1; T=$(stats_get lt8911exb 3); rmmod $mod
echo "FI lt8911exb probe transfers T=$T"
for e in 5 110; do
	mark E05_$e; echo $e > $P/fail_errno; fails=0
	for n in $(seq 1 $T); do
		stats_reset; echo $n > $P/fail_at; modprobe $mod
		bound $drv $id && b=y || { b=n; fails=$((fails+1)); }
		m=$(dmesg | tail -3 | grep "$id" | tail -1 | cut -c16-)
		echo "FI lt8911exb errno=$e N=$n bound=$b faults=$(stats_get lt8911exb 10) msg=$m"
		rmmod $mod
	done
	echo 0 > $P/fail_at
	[ $(san_count E05_$e) = 0 ] && res E05_$e PASS "N=1..$T errno $e: probe failed $fails/$T, 0 sanitizer" || res E05_$e FAILED "san=$(san_count E05_$e)"
done
echo 0 > $P/fail_addr

# bad module parameters and gpio-reset without reset-gpios is in the minimal suite
mark E13
modprobe $mod init_mode=bogus; sleep 1; bound $drv $id && b=y || b=n; m=$(dmesg | grep "$id" | tail -1); rmmod $mod
echo "E13 bound=$b msg=$m"
[ $b = n ] && echo "$m" | grep -q "invalid init mode" && res E13 PASS "init_mode=bogus: probe fails EINVAL" || res E13 FAILED "bound=$b"

# KMS path
rmmod gt6sim_drm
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
	soft-reset|gpio-reset) rmmod gt6sim_drm; rmmod $mod; modprobe $mod init_mode=$m; modprobe gt6sim_drm kms=1; sleep 2;;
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

# I2C faults during atomic_enable (soft-reset mode is loaded now: gpio-reset)
rmmod gt6sim_drm; rmmod $mod; modprobe $mod init_mode=soft-reset; modprobe gt6sim_drm kms=1; sleep 2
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
