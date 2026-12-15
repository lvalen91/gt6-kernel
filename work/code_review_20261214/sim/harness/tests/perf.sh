# TEST ONLY: performance numbers on the non-sanitizer kernel (KVARIANT=perf, initcall_debug).
. /share/tests/common.sh
base_setup
modprobe gt6sim_cam; modprobe gt6sim_drm kms=0
for spec in "pr2000 pr2000 0-005c" "lt8918 lt8918 0-0020" "lontium-lt8911exb lt8911exb 0-0029"; do
	set -- $spec; mod=$1; drv=$2; id=$3
	sl0=$(slab_total); stats_reset; t0=$(now_ns); modprobe $mod; t1=$(now_ns); sl1=$(slab_total)
	echo "PERF $drv modprobe_ns=$((t1-t0)) slab_delta_load_probe=$((sl1-sl0)) module_size=$(mod_size $(echo $mod | tr - _)) stats: $(stats_line $drv)"
done
sleep 2
for spec in "pr2000 0-005c" "lt8918 0-0020" "lt8911exb 0-0029"; do
	set -- $spec; drv=$1; id=$2
	tl=""; sl=""
	for i in 1 2 3 4 5 6 7 8 9 10; do
		echo $id > /sys/bus/i2c/drivers/$drv/unbind; sleep 0.3
		s0=$(slab_total); t0=$(now_ns); echo $id > /sys/bus/i2c/drivers/$drv/bind; t1=$(now_ns); s1=$(slab_total)
		tl="$tl $((t1-t0))"; sl="$sl $((s1-s0))"
	done
	echo "PERF $drv bind_probe_ns:$tl"
	echo "PERF $drv bind_slab_delta_bytes:$sl"
done
sleep 2
for drv in pr2000 lt8918; do
	D=$(camdbg $drv); id=$(ls /sys/bus/i2c/drivers/$drv | grep 0-00)
	wait_rpm $id suspended
	tl=""; for i in 1 2 3 4 5; do t0=$(now_ns); echo 1 > $D/stream; t1=$(now_ns); echo 0 > $D/stream; t2=$(now_ns); tl="$tl on=$((t1-t0)),off=$((t2-t1))"; wait_rpm $id suspended; done
	echo "PERF $drv stream_ns (from runtime suspend):$tl"
	echo 1 > $D/stream; echo 0 > $D/stream
	tl=""; for i in 1 2 3; do t0=$(now_ns); echo 1 > $D/stream; t1=$(now_ns); echo 0 > $D/stream; tl="$tl on=$((t1-t0))"; done
	echo "PERF $drv stream_ns (runtime active, within 1 s autosuspend):$tl"
done
modprobe zxw-io; sleep 1
echo "PERF zxw-io module_size=$(mod_size zxw_io)"
/share/tools/zxwtest events 2000 | grep "LATENCY\|BURST\|FAILS" | sed 's/^/PERF zxw-io /'
# lt8911exb enable through KMS
rmmod gt6sim_drm; modprobe gt6sim_drm kms=1; sleep 2
CONN=$(hrun /host/usr/bin/modetest -M gt6sim -c 2>/dev/null | awk '/^[0-9]+\t/ && /connected/ {print $1; exit}')
for m in handoff soft-reset; do
	if [ $m = soft-reset ]; then rmmod gt6sim_drm; rmmod lontium-lt8911exb; modprobe lontium-lt8911exb init_mode=soft-reset; modprobe gt6sim_drm kms=1; sleep 2; fi
	stats_reset; t0=$(now_ns); hrun /host/usr/bin/modetest -M gt6sim -s $CONN:1920x1080 < /dev/null > /dev/null 2>&1; t1=$(now_ns)
	echo "PERF lt8911exb modeset_$m ns=$((t1-t0)) stats: $(stats_line lt8911exb)"
done
A=$(ls /dev/drm_dp_aux* | head -1)
stats_reset; t0=$(now_ns); dd if=$A bs=16 count=1 of=/dev/null 2>/dev/null; t1=$(now_ns)
echo "PERF lt8911exb aux_read_16B ns=$((t1-t0)) stats: $(stats_line lt8911exb)"
stats_reset; t0=$(now_ns); dd if=$A bs=1 count=1 of=/dev/null 2>/dev/null; t1=$(now_ns)
echo "PERF lt8911exb aux_read_1B ns=$((t1-t0)) stats: $(stats_line lt8911exb)"
dmesg | grep "initcall .*\(pr2000\|lt8918\|lt8911\|zxw\)" 
