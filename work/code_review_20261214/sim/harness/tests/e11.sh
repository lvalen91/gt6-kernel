# TEST ONLY: E11 diagnostic. The debugfs register dump blocked in lt8911_part2 run 1.
# Output goes to the console; a background job dumps the blocked tasks (SysRq w)
# after 90 s if the dump does not end.
if [ "$GT6E11_TMP" != 1 ]; then
	cp /share/tests/common.sh /share/tests/e11.sh /tmp/; cp /share/tools/* /tmp/
	sed -i 's|/share/tools/|/tmp/|g; s|/share/tests/common.sh|/tmp/common.sh|' /tmp/common.sh /tmp/e11.sh
	GT6E11_TMP=1 exec sh /tmp/e11.sh > /dev/console 2>&1
fi
. /tmp/common.sh
base_setup
modprobe gt6sim_drm kms=1; modprobe lontium-lt8911exb; sleep 2
echo 1 > /proc/sys/kernel/sysrq
ls -R /sys/kernel/debug/dri/0 | head -40
R=$(ls /sys/kernel/debug/dri/*/*/lt8911exb_regs 2>/dev/null | head -1)
echo "E11 file=[$R]"
mark E11
( sleep 90; echo "E11 watchdog: dump blocked tasks" > /dev/kmsg; echo w > /proc/sysrq-trigger ) &
W=$!
stats_reset
t0=$(now_ns); cat $R > /tmp/regs.txt; rc=$?; t1=$(now_ns)
kill $W 2>/dev/null
echo "E11 rc=$rc lines=$(wc -l < /tmp/regs.txt) time_ns=$((t1-t0)) stats: $(stats_line lt8911exb)"
head -4 /tmp/regs.txt
[ $rc = 0 ] && [ $(wc -l < /tmp/regs.txt) -ge 140 ] && res E11 PASS "regs dump $(wc -l < /tmp/regs.txt) lines" || res E11 FAILED "rc=$rc"
poweroff -f
