#!/bin/bash
# read-only capture, item 05 (Bluetooth radio / HFP-A2DP path)
O="$(cd "$(dirname "$0")" && pwd)"
cap(){ f=$1; shift; { echo "# cmd: adb -s 10.77.0.2:5555 shell '$1'"; echo "# host_time: $(date -u +%Y-%m-%dT%H:%M:%SZ)"; adb -s 10.77.0.2:5555 shell "$1" 2>&1; } > "$O/$f"; echo "$f $(wc -l < "$O/$f")"; }
cap 01_id_slot_uptime.txt 'id; getprop ro.boot.slot_suffix; uname -a; uptime; date'
cap 02_ls_tty.txt 'ls -lZ /dev/ttyHS* /dev/BT_serial /dev/btpower /dev/bt* /dev/BT* 2>&1; echo == readlink; readlink -f /dev/BT_serial; ls -l /sys/class/tty/ | grep -i HS'
cap 03_fd_owners.txt 'for p in /proc/[0-9]*; do l=$(ls -l $p/fd 2>/dev/null | grep -E "ttyHS|BT_serial|btpower|rfkill|uhid|btfm|slim|ttyMSM"); if [ -n "$l" ]; then echo "== pid ${p#/proc/} comm=$(cat $p/comm) exe=$(readlink $p/exe) cmdline=$(tr "\000" " " < $p/cmdline)"; echo "$l"; fi; done'
cap 04_ps_A.txt 'ps -A -o PID,PPID,USER,LABEL,NAME,ARGS'
cap 05_ps_bt_filter.txt 'ps -A -o PID,PPID,USER,NAME,ARGS | grep -iE "blink|bluetooth|bt|easycom|zlink|hci|wcnss"'
cap 06_dumpsys_bluetooth_manager.txt 'dumpsys bluetooth_manager'
cap 07_settings_bt.txt 'echo bluetooth_on=$(settings get global bluetooth_on); echo airplane_mode_on=$(settings get global airplane_mode_on); echo bluetooth_name=$(settings get secure bluetooth_name); echo == global; settings list global | grep -i -E "bluetooth|bt_"; echo == secure; settings list secure | grep -i -E "bluetooth|bt_"; echo == system; settings list system | grep -i -E "bluetooth|bt_"'
cap 08_getprop_bt.txt 'getprop | grep -i -E "bt|bluetooth|blink|hfp|a2dp|sco|easycom"'
cap 09_hci_tools.txt 'for t in hciconfig btmgmt hcitool btmon hcidump bluetoothctl; do echo "$t: $(which $t 2>&1)"; done; echo == sys_class_bluetooth; ls -l /sys/class/bluetooth/ 2>&1; echo == rfkill; for r in /sys/class/rfkill/rfkill*; do echo "$r name=$(cat $r/name) type=$(cat $r/type) state=$(cat $r/state) soft=$(cat $r/soft) hard=$(cat $r/hard)"; done'
cap 10_asound.txt 'echo "== cards"; cat /proc/asound/cards; echo "== pcm"; cat /proc/asound/pcm; echo "== devices"; cat /proc/asound/devices'
cap 11_init_svc.txt 'getprop | grep -E "init.svc" | grep -i -E "blink|bt|bluetooth|easycom|zlink|hci|wcn|audio"'
cap 12_services_bt.txt 'service list | grep -i -E "bluetooth|bt|blink|zlink|audio"; echo == lshal; lshal 2>/dev/null | grep -i -E "bluetooth|btconfigstore|fm@"'
cap 13_logcat_all.txt 'logcat -d -b all -v threadtime'
cap 14_dmesg.txt 'dmesg'
cap 15_dumpsys_audio.txt 'dumpsys audio'
cap 16_dumpsys_media_audio_policy.txt 'dumpsys media.audio_policy'
cap 17_dumpsys_media_audio_flinger.txt 'dumpsys media.audio_flinger'
cap 18_pm_bt_packages.txt 'pm list packages -f | grep -i -E "bluetooth|bt|zlink|blink|easycom"; echo == disabled; pm list packages -d'
cap 19_stty.txt 'for t in /dev/ttyHS0 /dev/ttyHS2; do echo "== $t"; stty -a -F $t 2>&1; done'
