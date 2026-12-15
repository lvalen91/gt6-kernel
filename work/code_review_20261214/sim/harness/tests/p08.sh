# TEST ONLY: P08 rerun. No signal at probe: PR2000 uses the first usable mode (pr2000.c:1578-1581).
# LT8918 is loaded too, so the camera host notifier completes and makes the subdev nodes.
. /share/tests/common.sh
base_setup
modprobe gt6sim_cam
mark P08
echo 0 > $P/pr_signal; modprobe pr2000; modprobe lt8918; sleep 1
SD=$(subdev_of pr2000)
f=$(hrun /host/usr/bin/v4l2-ctl -d $SD --get-subdev-fmt pad=0 2>&1 | grep "Width/Height\|Field" | tr -d '\t' | tr '\n' ' ')
q=$(hrun /host/usr/bin/v4l2-ctl -d $SD --get-standard 2>&1 | head -1)
st=$(cat $(camdbg pr2000)/input_status)
echo "P08 fmt=$f std=$q input_status=$st"
echo "$f" | grep -q "720/240" && echo "$q" | grep -qi "ntsc\|0000b000" && [ $(san_count P08) = 0 ] && res P08 PASS "no signal: probe ok, NTSC field format 720x240 ($q), $st" || res P08 FAILED "fmt=$f std=$q"
