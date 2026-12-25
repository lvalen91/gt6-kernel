#!/system/bin/sh
O=/tmp/cap; cd $O
D=/sys/kernel/debug
(cd /sys/firmware/devicetree && tar cf $O/proc_device-tree.tar base) 2>dt_tar.err
rd() { # dir out : dump all readable regular files, small
  for f in $(find $1 -maxdepth ${3:-3} -type f 2>/dev/null | head -2000); do echo "### $f"; timeout 5 head -c 65536 $f 2>&1; echo; done > $2 2>&1; }
# platform devices + drivers
for d in /sys/bus/platform/devices/*; do echo "$(basename $d) -> $(readlink $d) driver=$(basename "$(readlink $d/driver 2>/dev/null)")"; done > platform_devices.txt 2>&1
ls -la /sys/bus/platform/drivers > platform_drivers.txt 2>&1
for b in i2c spi usb scsi mmc sdio spmi soc mdio_bus mipi-dsi rpmsg glink amba hid; do [ -d /sys/bus/$b/devices ] && for d in /sys/bus/$b/devices/*; do echo "$b: $(basename $d) -> $(readlink $d) driver=$(basename "$(readlink $d/driver 2>/dev/null)") name=$(cat $d/name 2>/dev/null) modalias=$(cat $d/modalias 2>/dev/null)"; done; done > bus_devices.txt 2>&1
# gpio class
ls -la /sys/class/gpio > sys_class_gpio.txt 2>&1
for g in /sys/class/gpio/gpiochip*; do echo "$g -> $(readlink $g) base=$(cat $g/base) ngpio=$(cat $g/ngpio) label=$(cat $g/label)"; done >> sys_class_gpio.txt 2>&1
for g in /sys/class/gpio/gpio[0-9]*; do [ -d $g ] && echo "$g dir=$(cat $g/direction) val=$(cat $g/value)"; done >> sys_class_gpio.txt 2>&1
# usb
for d in /sys/bus/usb/devices/*; do echo "== $d -> $(readlink $d)"; for f in idVendor idProduct speed manufacturer product serial bDeviceClass bMaxPower version maxchild busnum devnum bInterfaceClass bInterfaceSubClass bInterfaceProtocol removable authorized; do [ -f $d/$f ] && echo "$f: $(cat $d/$f 2>&1)"; done; [ -e $d/driver ] && echo "driver: $(basename $(readlink $d/driver))"; done > usb_devices_sysfs.txt 2>&1
timeout 10 cat $D/usb/devices > usb_debug_devices.txt 2>&1
ls -laR $D/usb > usb_debug_lsR.txt 2>&1
rd /sys/devices/platform/soc/4e00000.ssusb ssusb_sysfs.txt 2
ls -laR /sys/devices/platform/soc/4e00000.ssusb > ssusb_lsR.txt 2>&1
for x in $D/4e00000.dwc3 $D/*dwc3* ; do [ -d $x ] && for f in mode link_state testmode; do echo "### $x/$f"; timeout 5 cat $x/$f 2>&1; done; done > dwc3_debug.txt 2>&1
for t in /sys/class/typec/* /sys/class/extcon/* /sys/class/power_supply/* /sys/class/usb_role/* /sys/class/udc/* /sys/class/dual_role_usb/*; do [ -e $t ] && { echo "== $t -> $(readlink $t)"; for f in $(find $t/ -maxdepth 1 -type f); do echo "$(basename $f): $(timeout 3 cat $f 2>&1 | tr '\n' ';')"; done; }; done > usb_typec_extcon_psy.txt 2>&1
# net
for n in /sys/class/net/*; do echo "== $n -> $(readlink $n)"; for f in address operstate carrier speed duplex mtu type flags ifindex; do echo "$f: $(cat $n/$f 2>&1)"; done; echo "driver: $(basename $(readlink $n/device/driver 2>/dev/null))"; done > net_sysfs.txt 2>&1
ip addr > ip_addr.txt 2>&1; ip route > ip_route.txt 2>&1; ifconfig -a > ifconfig.txt 2>&1
# UFS
rd /sys/devices/platform/soc/4804000.ufshc ufshc_sysfs.txt 2
ls -laR /sys/devices/platform/soc/4804000.ufshc 2>/dev/null | head -c 2000000 > ufshc_lsR.txt
for u in $D/ufshcd* $D/ufs* $D/*ufs*; do [ -d $u ] && { echo "##### $u"; for f in $(find $u -type f | grep -v -e inject -e reset -e err_state); do echo "### $f"; timeout 5 head -c 65536 $f 2>&1; echo; done; }; done > ufs_debug.txt 2>&1
for s in /sys/class/scsi_disk/* /sys/class/scsi_device/* /sys/class/scsi_host/*; do echo "== $s -> $(readlink $s)"; for f in $(find $s/ $s/device/ -maxdepth 1 -type f 2>/dev/null | grep -v -e rescan -e delete -e scan); do echo "$(basename $f): $(timeout 3 cat $f 2>&1 | tr '\n' ';')"; done; done > scsi_sysfs.txt 2>&1
ls -la /sys/block /dev/block/by-name /dev/block/bootdevice/by-name > block_ls.txt 2>&1
for b in /sys/block/sd*; do echo "$b size=$(cat $b/size) model=$(cat $b/device/model 2>/dev/null) rev=$(cat $b/device/rev 2>/dev/null)"; done >> block_ls.txt 2>&1
# misc debugfs
for f in pm_qos suspend_stats wakeup_sources sleep_time devices_deferred shrinker extfrag/unusable_index memblock/memory memblock/reserved memblock/physmem dma_buf/bufinfo cma; do [ -f $D/$f ] && { mkdir -p dbg/$(dirname $f); timeout 10 cat $D/$f > dbg/$f.txt 2>&1; }; done
for dd in interconnect msm-bus-dbg msm_bus rpm_stats rpm_master_stats rpm_log system_stats iommu arm-smmu smmu rpm-smd rpmh clk/trace_clocks soc_sleep_stats lpm_stats qcom_smem smem ion kgsl mdp dsi_dual drm tlmm msm_gpio spmi regmap/1c40000.qcom,spmi-0 ; do [ -e $D/$dd ] && ls -laR $D/$dd > dbg_ls_$(echo $dd|tr '/' '_').txt 2>&1; done
for f in $D/rpm_stats $D/rpm_master_stats $D/system_stats $D/soc_sleep_stats $D/lpm_stats/stats /sys/power/rpm_stats/* /sys/power/system_sleep/* /sys/power/soc_sleep/*; do [ -f $f ] && { echo "### $f"; timeout 5 cat $f 2>&1; }; done > rpm_stats.txt 2>&1
for dd in interconnect msm-bus-dbg iommu ; do [ -d $D/$dd ] && rd $D/$dd dbg_$dd.txt 3; done
# cpufreq thermal watchdog psci
for c in /sys/devices/system/cpu/cpufreq/policy*; do echo "== $c"; for f in scaling_driver scaling_governor scaling_available_frequencies scaling_cur_freq cpuinfo_min_freq cpuinfo_max_freq related_cpus cpuinfo_cur_freq; do echo "$f: $(cat $c/$f 2>&1)"; done; done > cpufreq.txt 2>&1
for f in online possible present offline kernel_max isolated; do echo "$f: $(cat /sys/devices/system/cpu/$f 2>&1)"; done > cpu.txt
for c in /sys/devices/system/cpu/cpu[0-9]*; do echo "$c online=$(cat $c/online 2>/dev/null) cap=$(cat $c/cpu_capacity 2>/dev/null) idle=$(ls $c/cpuidle 2>/dev/null|tr '\n' ' ') $(cat $c/cpuidle/state*/name 2>/dev/null|tr '\n' ' ')"; done >> cpu.txt 2>&1
for t in /sys/class/thermal/thermal_zone*; do echo "$(basename $t) type=$(cat $t/type) temp=$(cat $t/temp 2>&1) mode=$(cat $t/mode 2>&1)"; done > thermal.txt 2>&1
for t in /sys/class/thermal/cooling_device*; do echo "$(basename $t) type=$(cat $t/type) cur=$(cat $t/cur_state 2>&1) max=$(cat $t/max_state 2>&1)"; done >> thermal.txt 2>&1
ls -la /sys/class/watchdog /dev/watchdog* /sys/bus/platform/devices/*wdog* /sys/bus/platform/devices/*wdt* > watchdog.txt 2>&1
for w in /sys/bus/platform/devices/*wdog* /sys/bus/platform/devices/*wdt* /sys/class/watchdog/*; do [ -e $w ] && for f in $(find $w/ -maxdepth 1 -type f); do echo "$f: $(timeout 3 cat $f 2>&1|tr '\n' ';')"; done; done >> watchdog.txt 2>&1
cat /sys/devices/system/clocksource/clocksource0/current_clocksource /sys/devices/system/clocksource/clocksource0/available_clocksource > clocksource.txt 2>&1
cat /sys/devices/system/clockevents/*/current_device >> clocksource.txt 2>&1
for s in /sys/devices/soc0/*; do [ -f $s ] && echo "$(basename $s): $(cat $s 2>&1)"; done > soc0.txt 2>&1
ls -la /sys/class > sys_class_ls.txt 2>&1
ls -laR /sys/class/drm /sys/class/graphics /sys/class/backlight /sys/class/leds /sys/class/input /sys/class/i2c-dev /sys/class/i2c-adapter /sys/class/spi_master /sys/class/tty /sys/class/mmc_host /sys/class/rtc /sys/class/power_supply /sys/class/extcon /sys/class/misc 2>&1 | head -c 3000000 > sys_class_lsR.txt
for f in /sys/class/graphics/fb*/* /sys/class/backlight/*/* /sys/class/drm/card*/* /sys/class/drm/card*/*/*; do [ -f $f ] && echo "$f: $(timeout 3 head -c 2048 $f 2>&1|tr '\n' ';')"; done > display_sysfs.txt 2>&1
for dd in $D/dri/0 $D/mdp $D/dsi* $D/sde* $D/*dsi* $D/qcom,mdss* ; do [ -e $dd ] && ls -laR $dd; done > display_debug_lsR.txt 2>&1
for f in $D/dri/0/name $D/dri/0/state $D/dri/0/framebuffer $D/dri/0/clients $D/dri/0/gem_names $D/dri/0/debug/dump $D/dri/0/*/status $D/dri/0/*/misr_data $D/dri/*/debug/core_perf/* ; do [ -f $f ] && { echo "### $f"; timeout 5 head -c 200000 $f 2>&1; echo; }; done > display_debug.txt 2>&1
# i2c devices
for a in /sys/bus/i2c/devices/*; do echo "$(basename $a) name=$(cat $a/name 2>/dev/null) of=$(readlink $a/of_node) drv=$(basename "$(readlink $a/driver 2>/dev/null)")"; done > i2c_devices.txt 2>&1
# irq
ls /proc/irq > proc_irq_ls.txt 2>&1
for i in /sys/kernel/irq/*; do echo "$(basename $i) chip=$(cat $i/chip_name 2>/dev/null) hwirq=$(cat $i/hwirq 2>/dev/null) type=$(cat $i/type 2>/dev/null) name=$(cat $i/name 2>/dev/null) actions=$(cat $i/actions 2>/dev/null)"; done > sys_kernel_irq.txt 2>&1
cat /proc/pagetypeinfo > proc_pagetypeinfo.txt 2>&1; cat /proc/buddyinfo > proc_buddyinfo.txt 2>&1; cat /proc/slabinfo > proc_slabinfo.txt 2>&1
ps -A -o pid,ppid,user,args > ps.txt 2>&1
ls -la / /tmp /dev /dev/block > ls_root_dev.txt 2>&1
cat /proc/bootconfig > proc_bootconfig.txt 2>&1
zcat /proc/config.gz > kernel_config.txt 2>config.err
cat /proc/kallsyms 2>/dev/null | head -c 12000000 > kallsyms.txt
dmesg > dmesg_end.txt 2>&1
echo done2 > stage2.done
