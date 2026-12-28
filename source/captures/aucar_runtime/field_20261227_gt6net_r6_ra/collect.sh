#!/bin/sh
# Read-only state collection for test image 2 (runs on the radio).
W=/tmp/www/c
mkdir -p $W
dmesg > $W/dmesg.txt
cat /proc/cmdline > $W/cmdline.txt
cat /proc/interrupts > $W/interrupts.txt
cat /proc/iomem > $W/iomem.txt 2>&1
cat /proc/meminfo > $W/meminfo.txt
cat /proc/cpuinfo > $W/cpuinfo.txt
ls -l /sys/class/tty/ > $W/tty.txt 2>&1
cat /sys/kernel/debug/devices_deferred > $W/devices_deferred.txt 2>&1
cat /sys/kernel/debug/clk/clk_summary > $W/clk_summary.txt 2>&1
cat /sys/kernel/debug/regulator/regulator_summary > $W/regulator_summary.txt 2>&1
cat /sys/kernel/debug/pinctrl/*/pinmux-pins > $W/pinmux_pins.txt 2>&1
cat /sys/kernel/debug/gpio > $W/gpio.txt 2>&1
cat /sys/kernel/debug/interconnect/interconnect_summary > $W/icc.txt 2>&1
for z in /sys/class/thermal/thermal_zone*; do echo "$z $(cat $z/type) $(cat $z/temp)"; done > $W/thermal.txt 2>&1
for p in /sys/devices/system/cpu/cpufreq/policy*; do echo "$p cur=$(cat $p/scaling_cur_freq) avail=$(cat $p/scaling_available_frequencies) gov=$(cat $p/scaling_governor)"; done > $W/cpufreq.txt 2>&1
ls /sys/bus/platform/drivers/*/ 2>/dev/null > $W/platform_drivers.txt
for d in /sys/bus/platform/devices/*; do [ -e $d/driver ] && b=$(basename $(readlink $d/driver)) || b=-; echo "$(basename $d) $b"; done > $W/platform_bind.txt
ls /sys/bus/i2c/devices/ > $W/i2c_devices.txt 2>&1
ls /sys/class/remoteproc/ /sys/class/backlight/ /sys/class/drm/ /sys/class/input/ /sys/class/video4linux/ /sys/class/power_supply/ /sys/class/leds/ /sys/class/watchdog/ > $W/classes.txt 2>&1
cat /sys/firmware/devicetree/base/model > $W/dt_model.txt 2>&1
cat /proc/partitions > $W/partitions.txt
ls -l /dev/disk/by-partlabel/ > $W/by_partlabel.txt 2>&1
ls /sys/fs/pstore/ > $W/pstore.txt 2>&1
cat /sys/kernel/debug/usb/*/state /tmp/www/udc_state.txt > $W/udc.txt 2>&1
uptime > $W/uptime.txt
echo done > $W/DONE
