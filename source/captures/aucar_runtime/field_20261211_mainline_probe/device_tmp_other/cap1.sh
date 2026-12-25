#!/system/bin/sh
O=/tmp/cap; mkdir -p $O; cd $O
mountpoint -q /sys/kernel/debug 2>/dev/null || grep -q " /sys/kernel/debug " /proc/mounts || mount -t debugfs none /sys/kernel/debug
for f in iomem meminfo cmdline interrupts version cpuinfo mounts partitions devices modules softirqs vmallocinfo zoneinfo misc consoles timer_list uptime; do cat /proc/$f > proc_$f.txt 2>&1; done
dmesg > dmesg.txt 2>&1
cp /sys/firmware/fdt fdt.dtb 2>fdt.err
(cd /proc && tar cf $O/proc_device-tree.tar device-tree) 2>dt_tar.err
getprop > getprop.txt 2>&1
ls -la /sys/kernel/debug > debugfs_ls.txt 2>&1
ls -laR /sys/kernel/debug 2>/dev/null | head -c 20000000 > debugfs_lsR.txt
D=/sys/kernel/debug
cat $D/gpio > dbg_gpio.txt 2>&1
mkdir -p pinctrl
for p in $D/pinctrl/*/; do n=$(basename $p); mkdir -p pinctrl/$n; for f in pins pinmux-pins pinconf-pins pinconf-groups pingroups pinmux-functions gpio-ranges; do [ -e $p/$f ] && timeout 20 cat $p/$f > pinctrl/$n/$f.txt 2>&1; done; done
cat $D/pinctrl/pinctrl-handles > pinctrl/pinctrl-handles.txt 2>&1
cat $D/pinctrl/pinctrl-maps > pinctrl/pinctrl-maps.txt 2>&1
cat $D/pinctrl/pinctrl-devices > pinctrl/pinctrl-devices.txt 2>&1
mkdir -p regulator
timeout 30 cat $D/regulator/regulator_summary > regulator/regulator_summary.txt 2>&1
cat $D/regulator/supply_map > regulator/supply_map.txt 2>&1
for r in $D/regulator/*/; do n=$(basename $r); for f in enable voltage min_uV max_uV mode use_count open_count bypass_count load consumers optimum_mode force_disable; do [ -f $r/$f ] && echo "$n/$f: $(timeout 5 cat $r/$f 2>&1 | tr '\n' ';')"; done; done > regulator/per_regulator.txt 2>&1
for r in /sys/class/regulator/*; do echo "== $r -> $(readlink $r)"; for f in name state microvolts min_microvolts max_microvolts microamps opmode num_users type status bypass requested_microamps suspend_mem_state; do [ -f $r/$f ] && echo "$f: $(cat $r/$f 2>&1)"; done; ls $r | tr '\n' ' '; echo; done > regulator/sysfs_class_regulator.txt 2>&1
mkdir -p clk
timeout 60 cat $D/clk/clk_summary > clk/clk_summary.txt 2>&1
for f in clk_enabled_list clk_orphan_summary clk_dump clk_orphan_dump trace_clocks; do [ -e $D/clk/$f ] && timeout 30 cat $D/clk/$f > clk/$f.txt 2>&1; done
ls $D/clk > clk/ls.txt 2>&1
echo done1 > stage1.done
