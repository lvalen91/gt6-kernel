#!/system/bin/sh
# Read-only hardware scan. Writes only under /data/local/tmp/hwscan. Uses /data/local/tmp/bin (busybox 1.37.0, toybox 0.8.12).
export PATH=/data/local/tmp/bin:$PATH
D=/data/local/tmp/hwscan; rm -rf $D; mkdir -p $D; cd $D
s(){ n=$1; shift; { echo "# cmd: $*"; date -u +%FT%TZ; sh -c "$*" 2>&1; echo "# exit: $?"; } > "$n.txt"; }
dumpdir(){ for f in $(find "$1" -maxdepth ${2:-1} -type f 2>/dev/null); do printf '%s=' "$f"; timeout 2 cat "$f" 2>&1 | head -c 400 | tr '\n\0' '  '; echo; done; }
s 00_identity 'uname -a; cat /proc/version; getprop | grep -iE "ro.product|ro.board|ro.hardware|ro.soc|ro.build.fingerprint|ro.boot.(hardware|platform|serialno|baseband|bootloader)|baseband|gsm.version"'
s 01_soc0 'for f in /sys/devices/soc0/*; do [ -f $f ] && echo "$(basename $f)=$(cat $f 2>&1)"; done'
s 02_cpu 'cat /proc/cpuinfo; for c in /sys/devices/system/cpu/cpu[0-9]*; do echo "$c $(cat $c/cpufreq/cpuinfo_min_freq 2>/dev/null) $(cat $c/cpufreq/cpuinfo_max_freq 2>/dev/null) $(cat $c/cpufreq/scaling_available_frequencies 2>/dev/null)"; done'
s 03_dt_model 'cat /proc/device-tree/model; echo; tr "\0" " " </proc/device-tree/compatible; echo; xxd /proc/device-tree/qcom,msm-id 2>/dev/null; xxd /proc/device-tree/qcom,board-id 2>/dev/null; xxd /proc/device-tree/qcom,pmic-id 2>/dev/null'
s 04_memory 'cat /proc/meminfo; cat /proc/iomem; cat /proc/cmdline'
s 05_fw_versions 'cat /vendor/firmware_mnt/verinfo/ver_info.txt 2>&1; ls -la /vendor/firmware_mnt/image 2>&1 | head -80'
s 06_ufs 'for d in /sys/bus/platform/drivers/ufshcd-qcom/*/; do echo "== $d"; for f in $(find $d/device_descriptor $d/string_descriptors $d/geometry_descriptor $d/health_descriptor -maxdepth 1 -type f 2>/dev/null); do echo "$f=$(timeout 2 cat $f 2>&1 | head -c 200)"; done; done; for b in /sys/block/sd?; do echo "$b size=$(cat $b/size) model=$(cat $b/device/model 2>/dev/null) vendor=$(cat $b/device/vendor 2>/dev/null) rev=$(cat $b/device/rev 2>/dev/null)"; done; cat /proc/partitions'
s 07_spmi_pmic 'ls /sys/bus/spmi/devices; for d in /sys/bus/spmi/devices/*; do echo "$d $(cat $d/uevent 2>/dev/null | tr "\n" " ")"; done; dmesg 2>/dev/null | grep -iE "pmic|revid|pm6125|pm8008|qpnp-revid" | head -40'
s 08_regulators 'for r in /sys/class/regulator/regulator.*; do echo "$(cat $r/name 2>/dev/null)|state=$(cat $r/state 2>/dev/null)|uV=$(cat $r/microvolts 2>/dev/null)|min=$(cat $r/min_microvolts 2>/dev/null)|max=$(cat $r/max_microvolts 2>/dev/null)|users=$(cat $r/num_users 2>/dev/null)|type=$(cat $r/type 2>/dev/null)"; done'
s 09_i2c_buses 'for b in /sys/bus/i2c/devices/i2c-*; do echo "$b name=$(cat $b/name) of=$(tr "\0" " " < $b/of_node/compatible 2>/dev/null)"; i2cdetect -F ${b##*-} 2>&1 | head -3; done; for d in /sys/bus/i2c/devices/*-*; do echo "$d name=$(cat $d/name) drv=$(basename $(readlink $d/driver) 2>/dev/null) of=$(tr "\0" " " < $d/of_node/compatible 2>/dev/null)"; done'
s 10_i2cdetect_all 'for b in 0 1; do echo "== bus $b read mode, all addresses"; i2cdetect -y -a -r $b; done'
s 11_i2c_regmap 'for r in /sys/kernel/debug/regmap/*; do echo "== $r name=$(cat $r/name 2>/dev/null)"; timeout 3 head -c 2000 $r/registers 2>&1 | head -40; done'
s 12_usb 'lsusb 2>&1; for d in /sys/bus/usb/devices/*; do [ -f $d/idVendor ] && echo "$d vid=$(cat $d/idVendor) pid=$(cat $d/idProduct) bcd=$(cat $d/bcdDevice) class=$(cat $d/bDeviceClass) speed=$(cat $d/speed) maxchild=$(cat $d/maxchild 2>/dev/null) mfr=$(cat $d/manufacturer 2>/dev/null) prod=$(cat $d/product 2>/dev/null) serial=$(cat $d/serial 2>/dev/null) ver=$(cat $d/version)"; done; for i in /sys/bus/usb/devices/*:*; do echo "$i class=$(cat $i/bInterfaceClass) sub=$(cat $i/bInterfaceSubClass) proto=$(cat $i/bInterfaceProtocol) drv=$(basename $(readlink $i/driver) 2>/dev/null)"; done; cat /sys/class/udc/*/state 2>/dev/null; ls /sys/class/udc'
s 13_pci 'lspci -k 2>&1; ls /sys/bus/pci/devices 2>&1'
s 14_input 'cat /proc/bus/input/devices; getevent -lp 2>&1 | head -200'
s 15_sound 'cat /proc/asound/cards /proc/asound/pcm /proc/asound/devices; for c in /proc/asound/card*/codec* /proc/asound/card*/id; do echo "== $c"; head -20 $c 2>/dev/null; done; ls /sys/class/sound'
s 16_video_media 'for v in /sys/class/video4linux/*; do echo "$v name=$(cat $v/name) idx=$(cat $v/index 2>/dev/null) dev=$(readlink -f $v/device)"; done; ls -l /dev/video* /dev/media* /dev/v4l-subdev* 2>&1; ls /sys/bus/media/devices 2>&1'
s 17_display 'for c in /sys/class/drm/card*-*; do echo "$c status=$(cat $c/status) modes=$(cat $c/modes | tr "\n" " ")"; done; for f in name modes virtual_size bits_per_pixel; do echo "fb0 $f=$(cat /sys/class/graphics/fb0/$f 2>/dev/null)"; done; cat /sys/class/kgsl/kgsl-3d0/gpu_model /sys/class/kgsl/kgsl-3d0/gpu_available_frequencies 2>/dev/null'
s 18_wireless 'for f in /sys/module/wlan/version /sys/module/wlan/parameters/*; do echo "$f=$(cat $f 2>/dev/null)"; done; cat /sys/kernel/debug/icnss/stats 2>&1 | head -60; ls /sys/class/net; for n in /sys/class/net/*; do echo "$n addr=$(cat $n/address) type=$(cat $n/type) drv=$(basename $(readlink $n/device/driver) 2>/dev/null)"; done; getprop | grep -iE "wlan|wifi|bluetooth|bt\.|wcn|gps|gnss|modem|ril|baseband"'
s 19_tty_serial 'ls -l /dev/tty* | grep -vE "tty[0-9]+$"; for t in /sys/class/tty/tty*; do [ -e $t/device ] && echo "$t drv=$(basename $(readlink $t/device/driver) 2>/dev/null) dev=$(readlink -f $t/device)"; done'
s 20_power_supply 'for p in /sys/class/power_supply/*; do echo "== $p"; cat $p/uevent 2>/dev/null; done'
s 21_thermal_sensors 'for z in /sys/class/thermal/thermal_zone*; do echo "$z $(cat $z/type) $(cat $z/temp)"; done; for h in /sys/class/hwmon/hwmon*; do echo "$h name=$(cat $h/name)"; done; ls /sys/bus/iio/devices 2>&1; for i in /sys/bus/iio/devices/*; do echo "$i name=$(cat $i/name 2>/dev/null)"; done'
s 22_clocks 'head -c 200000 /sys/kernel/debug/clk/clk_summary 2>&1'
s 23_gpio_pinctrl 'cat /sys/kernel/debug/gpio 2>&1 | head -300; for p in /sys/kernel/debug/pinctrl/*/pinmux-pins; do echo "== $p"; head -200 $p; done'
s 24_interrupts 'cat /proc/interrupts'
s 25_platform_devices 'for d in /sys/bus/platform/devices/*; do echo "$(basename $d) drv=$(basename $(readlink $d/driver) 2>/dev/null) of=$(tr "\0" " " < $d/of_node/compatible 2>/dev/null)"; done'
s 26_bound_drivers 'for b in /sys/bus/*; do for d in $b/drivers/*; do [ -d "$d" ] || continue; devs=$(ls $d 2>/dev/null | grep -vE "^(bind|unbind|uevent|new_id|remove_id|module)$" | tr "\n" " "); [ -n "$devs" ] && echo "$(basename $b) $(basename $d) -> $devs"; done; done'
s 27_modules 'cat /proc/modules; for m in /sys/module/*; do [ -f $m/version ] && echo "$(basename $m) version=$(cat $m/version)"; done; ls -l /vendor/lib/modules'
s 28_remoteproc_subsys 'for r in /sys/bus/msm_subsys/devices/*; do echo "$r name=$(cat $r/name 2>/dev/null) state=$(cat $r/state 2>/dev/null) fw=$(cat $r/firmware_name 2>/dev/null)"; done; for r in /sys/class/remoteproc/*; do echo "$r name=$(cat $r/name) state=$(cat $r/state) fw=$(cat $r/firmware)"; done 2>/dev/null'
s 29_mmc_sd 'for m in /sys/bus/mmc/devices/*; do echo "$m name=$(cat $m/name 2>/dev/null) manfid=$(cat $m/manfid 2>/dev/null) oemid=$(cat $m/oemid 2>/dev/null) type=$(cat $m/type 2>/dev/null)"; done'
s 30_sysinfo_misc 'cat /proc/cmdline | tr " " "\n" | grep -E "androidboot|zxw|msm"; getprop | grep -iE "zxw|mcu|canbus|persist.sys.(mcu|version)"'
busybox tar czf /data/local/tmp/hwscan.tgz -C /data/local/tmp hwscan 2>/dev/null
tar -tzf /data/local/tmp/hwscan.tgz 2>/dev/null | head -3
dt_tar(){ busybox tar czf /data/local/tmp/devicetree.tgz -C /proc device-tree 2>/dev/null; }; dt_tar
ls -l /data/local/tmp/hwscan.tgz /data/local/tmp/devicetree.tgz
