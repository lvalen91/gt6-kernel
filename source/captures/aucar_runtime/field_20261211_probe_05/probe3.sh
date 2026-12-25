#!/bin/bash
# read-only capture part 3, item 05
O="$(cd "$(dirname "$0")" && pwd)"
cap(){ f=$1; shift; { echo "# cmd: adb -s 10.77.0.2:5555 shell '$1'"; echo "# host_time: $(date -u +%Y-%m-%dT%H:%M:%SZ)"; adb -s 10.77.0.2:5555 shell "$1" 2>&1; } > "$O/$f"; echo "$f $(wc -l < "$O/$f")"; }
cap 28_bt_text_files.txt 'for f in /data/blink/bt_conf.ini /data/vendor/bluetooth/bt_fw_version.txt /data/misc/bluedroid/bt_config.conf; do echo "== $f"; cat $f; echo; done; echo "== ls /data/blink"; ls -la /data/blink; echo "== sc_db.db strings"; strings /data/blink/sc_db.db 2>&1 | head -40'
cap 29_audio_flinger_clients.txt 'dumpsys media.audio_flinger | grep -n -E "^ *(1071|1187|4113|3964|2374) |Clients:|pid +uid|Notification Clients"; echo == sessions; dumpsys media.audio_flinger | grep -n -B2 -A12 "Global session refs"'
cap 30_uptime_end.txt 'uptime; date; cat /proc/interrupts | grep msm_serial_geni'
