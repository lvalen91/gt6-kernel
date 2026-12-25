#!/bin/bash
REPO_ROOT=${REPO_ROOT:-$(cd "$(dirname "$0")/../../.." && pwd)}; O=$REPO_ROOT/captures/aucar_runtime/field_20261211_probe_07
cd "$O" || exit 1
run(){ f=$1; shift; { echo "\$ adb -s 10.77.0.2:5555 shell '$*'"; adb -s 10.77.0.2:5555 shell "$*" 2>&1; } > "$f"; }
run 01_cmdline.txt 'cat /proc/cmdline'
run 02_enforce.txt 'cat /sys/fs/selinux/enforce; echo; getenforce; cat /sys/fs/selinux/policyvers; echo; cat /sys/fs/selinux/checkreqprot; echo; ls -la /sys/fs/selinux/'
run 03_props.txt 'for p in ro.boot.selinux ro.build.selinux ro.build.selinux.enforce ro.debuggable ro.secure ro.adb.secure ro.build.type ro.build.fingerprint ro.boot.slot_suffix ro.boot.verifiedbootstate ro.boot.vbmeta.device_state ro.boot.veritymode ro.boot.flash.locked ro.force.debuggable ro.boot.force_normal_boot service.adb.root ro.build.version.release ro.product.first_api_level ro.treble.enabled; do echo "$p=[$(getprop $p)]"; done; echo ---; getprop | grep -i -e selinux -e debuggable -e permissive -e "ro.boot\."'
run 04_dmesg_selinux.txt 'echo ---UPTIME; cat /proc/uptime; echo ---DMESG_FIRST; dmesg | head -3; echo ---GREP; dmesg | grep -i -n -e selinux -e permissive -e "enforcing=" -e sepolicy -e "debug ramdisk" -e force_debuggable -e secilc | head -300'
run 05_logcat_selinux.txt 'logcat -d -b all | grep -i -n -e selinux -e permissive -e sepolicy | head -200'
run 06_debug_ramdisk.txt 'ls -la / ; echo ---; ls -la /debug_ramdisk /first_stage_ramdisk /system/etc/selinux /vendor/etc/selinux /odm/etc/selinux /system_ext/etc/selinux /product/etc/selinux 2>&1; echo ---; ls -la /userdebug_plat_sepolicy.cil /force_debuggable /adb_debug.prop /debug_ramdisk/adb_debug.prop /debug_ramdisk/userdebug_plat_sepolicy.cil /sepolicy /sys/fs/selinux/policy /dev/sepolicy* 2>&1; echo ---MOUNTS; cat /proc/mounts | grep -e debug -e " / " -e rootfs -e selinux; echo ---SHA; sha256sum /debug_ramdisk/* 2>&1'
run 07_init_hash.txt 'sha256sum /system/bin/init /init 2>&1; ls -laZ /system/bin/init /init; cat /proc/1/attr/current; echo; readlink /proc/1/exe; cat /proc/1/cmdline | tr "\0" " "; echo; echo ---ENV; cat /proc/1/environ | tr "\0" "\n"; echo ---PRECOMP; sha256sum /vendor/etc/selinux/precompiled_sepolicy /system/etc/selinux/plat_sepolicy.cil /sys/fs/selinux/policy 2>&1; for f in /vendor/etc/selinux/*.sha256 /system/etc/selinux/*.sha256 /system_ext/etc/selinux/*.sha256 /product/etc/selinux/*.sha256; do echo "$f: $(cat $f)"; done 2>&1'
run 08_ps_Z.txt 'ps -AZ | head -60'
shasum -a 256 *.txt > SHA256SUMS
wc -c *.txt
