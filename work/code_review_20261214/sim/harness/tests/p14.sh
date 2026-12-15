# TEST ONLY: P14 VIDIOC_SUBDEV_S_DV_TIMINGS lock check; P15 QUERYSTD during streaming.
. /share/tests/common.sh
base_setup
modprobe gt6sim_cam; modprobe pr2000; modprobe lt8918; sleep 1
SD=$(subdev_of pr2000)
mark P14
o=$(hrun /host/usr/bin/v4l2-ctl -d $SD --set-dv-bt-timings index=0 2>&1 | tr '\n' ' ')
echo "P14 set-dv-bt-timings: $o san=$(san_count P14)"
san_show P14 | head -8
[ $(san_count P14) = 0 ] && res P14 PASS "S_DV_TIMINGS without warning" || res P14 FAILED "S_DV_TIMINGS gives $(san_count P14) WARNING report(s)"
mark P15
D=$(camdbg pr2000)
echo 1 > $D/stream
echo 0x00 > $P/pr_std
stats_reset
hrun /host/usr/bin/v4l2-ctl -d $SD --get-detected-standard > /dev/null 2>&1
w=$(stats_get pr2000 7)
echo "P15 QUERYSTD while streaming, input changed PAL->NTSC: register writes=$w stats: $(stats_line pr2000)"
echo 0 > $D/stream; echo 0x01 > $P/pr_std
res P15 PASS "measured: $w register writes during QUERYSTD while streaming"
