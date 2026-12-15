# TEST ONLY: LT8911EXB performance on the non-sanitizer kernel (safe removal order:
# unbind the KMS device, unload the bridge, keep the DSI host bound).
. /share/tests/common.sh
base_setup
KMS=/sys/bus/platform/drivers/gt6sim-kms
modprobe gt6sim_drm kms=1; modprobe lontium-lt8911exb; sleep 2
CONN=$(hrun /host/usr/bin/modetest -M gt6sim -c 2>/dev/null | awk '/^[0-9]+\t/ && /connected/ {print $1; exit}')
for m in handoff soft-reset gpio-reset; do
	if [ $m != handoff ]; then echo display > $KMS/unbind; rmmod lontium-lt8911exb; modprobe lontium-lt8911exb init_mode=$m; sleep 1; echo display > $KMS/bind; sleep 1; fi
	for i in 1 2 3; do
		stats_reset; t0=$(now_ns); hrun /host/usr/bin/modetest -M gt6sim -s $CONN:1920x1080 < /dev/null > /dev/null 2>&1; t1=$(now_ns)
		echo "PERF lt8911exb modeset_$m ns=$((t1-t0)) stats: $(stats_line lt8911exb)"
	done
done
A=$(ls /dev/drm_dp_aux* | head -1)
for b in 1 16; do
	stats_reset; t0=$(now_ns); dd if=$A bs=$b count=1 of=/dev/null 2>/dev/null; t1=$(now_ns)
	echo "PERF lt8911exb aux_read_${b}B ns=$((t1-t0)) stats: $(stats_line lt8911exb)"
done
dmesg | grep "initcall .*\(pr2000\|lt8918\|lt8911\|zxw\)"
