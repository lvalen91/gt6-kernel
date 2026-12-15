# TEST ONLY: smoke test. Load all harness modules and all drivers, list the result.
. /share/tests/common.sh
mark smoke
base_setup
modprobe gt6sim_cam; modprobe gt6sim_drm
modprobe pr2000; modprobe lt8918; modprobe lontium-lt8911exb; modprobe zxw-io
sleep 3
lsmod
ls -la /dev/v4l-subdev* /dev/media* /dev/dri/* /dev/zxw_io /dev/drm_dp_aux* 2>&1
cat /sys/kernel/debug/gt6sim_i2c/stats
ls /sys/bus/i2c/devices/ /sys/bus/i2c/drivers/*/
cat /sys/kernel/debug/devices_deferred
cat /proc/bus/input/devices
ls $SIMDEV
for i in 0 1 2 3 8 9 10 11 12 13 14 15 16 20 21; do echo "gpio$i=$(gpio_val $i)"; done
dmesg | grep -i "pr2000\|lt8918\|lt8911\|zxw\|gt6sim" | head -80
echo "sanitizer reports: $(san_count smoke)"
san_show smoke
