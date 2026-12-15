#!/usr/bin/env bash
# capture_noroot.sh - read-only uid-2000 capture of everything earlier captures missed. Changes nothing on the unit
#                     (exception: `adb root` is attempted once as requested by the audit; stock refuses it).
#
# USAGE: tools/field/capture_noroot.sh [-s <ip:port>]      (or ANDROID_SERIAL)
#        tools/field/capture_noroot.sh --help
# Captures (captures/aucar_runtime/field_<ts>/, manifest.tsv = command | exit code | output file | sha256):
#   devicetree.tar (/proc/device-tree; tar via exec-out, fallback find+base64) -> devicetree.dts (dtc -I fs, if dtc on Mac)
#   usb_devices.tsv (/sys/bus/usb/devices/*: idVendor idProduct product manufacturer speed devpath bDeviceClass)
#   dumpsys display, dumpsys SurfaceFlinger --display-id (no screenshots), /proc/asound/cards, power_supply uevents
#   ssusb mode (ls -l + cat), getprop sys.usb_debug sys.usb.config persist.sys.usb.config sys.zxw_box sys.usb_debug_gpio
#   ls -lZ by-name (names only), init.rc 1430-1460 + ssusb lines, init.target.rc mode lines, getenforce, id
#   ip addr, ip rule, dmesg (if permitted), logcat -d -b all, pm features (ethernet|usb), cmd/dumpsys ethernet
#   audit re-captures: adb root, su 0 id, su -c id, ls -l xs9922b/driver, zxw_ais_camera/qcarcam logcat lines,
#   ls -l /dev/ttyHS1 (the MCU UART is NOT opened)
# All text output is VIN-pattern redacted. Device-tree raw tar is dropped if it contains an unmasked VIN pattern.
set -euo pipefail
. "$(cd "$(dirname "$0")" && pwd)/lib.sh"
usage(){ awk 'NR>1 && /^#/{sub(/^# ?/,""); print; next} NR>1{exit}' "$0"; }
case "${1:-}" in -h|--help) usage; exit 0;; esac
fk_parse_serial "$@"; [ ${#REST_ARGS[@]} -eq 0 ] || { usage; exit 2; }
fk_adb_target
fk_init_out capture_noroot.sh
SSUSB=/sys/devices/platform/soc/4e00000.ssusb

# --- identity / access
fk_cap id.txt 'id'
fk_cap getenforce.txt 'getenforce'
fk_cap su_0_id.txt 'su 0 id'
fk_cap su_c_id.txt 'su -c id'
fk_cap ls_su.txt 'ls -l /system/xbin/su /system/bin/su 2>&1'

# --- device tree
fk_bincap devicetree.tar 'tar -C /proc/device-tree -cf - .'
DT_OK=0
if [ -s "$OUT/devicetree.tar" ] && tar -tf "$OUT/devicetree.tar" >/dev/null 2>&1; then DT_OK=1; fi
if [ "$DT_OK" = "0" ]; then
  fk_log "tar via exec-out failed; fallback find + base64"
  rm -f "$OUT/devicetree.tar"
  fk_bincap devicetree_b64.txt 'cd /proc/device-tree && find . -type d | while read -r d; do echo "D $d"; done; find . -type f | while read -r f; do printf "F %s " "$f"; base64 < "$f" | tr -d "\n"; echo; done'
  DTD="$OUT/devicetree_fs"; mkdir -p "$DTD"
  while IFS= read -r line; do
    case "$line" in
      "D "*) mkdir -p "$DTD/${line#D }";;
      "F "*) rest=${line#F }; f=${rest%% *}; b=${rest#* }; [ "$b" = "$rest" ] && b=""
             mkdir -p "$DTD/$(dirname "$f")"; printf '%s' "$b" | base64 -D > "$DTD/$f" 2>/dev/null || :;;
    esac
  done < "$OUT/devicetree_b64.txt"
  tar -C "$DTD" -cf "$OUT/devicetree.tar" . && fk_manifest "host: rebuild tar from devicetree_b64.txt" 0 devicetree.tar
  rm -rf "$DTD"
fi
if [ -s "$OUT/devicetree.tar" ]; then
  DTD="$OUT/devicetree_fs"; mkdir -p "$DTD"; tar -C "$DTD" -xf "$OUT/devicetree.tar" 2>/dev/null || true
  if command -v dtc >/dev/null; then
    set +e; dtc -q -I fs -O dts -o "$OUT/devicetree.dts.raw" "$DTD" 2>"$OUT/dtc.log"; rc=$?; set -e
    fk_redact < "$OUT/devicetree.dts.raw" > "$OUT/devicetree.dts"; rm -f "$OUT/devicetree.dts.raw"
    fk_manifest "dtc -I fs -O dts devicetree_fs" "$rc" devicetree.dts
  else
    fk_manifest "dtc (not installed on Mac; skipped)" 127 -
  fi
  if fk_has_sensitive "$OUT/devicetree.tar"; then
    fk_log "VIN pattern inside device-tree tar: raw tar removed, only redacted dts kept"
    rm -f "$OUT/devicetree.tar"; [ -f "$OUT/devicetree_b64.txt" ] && rm -f "$OUT/devicetree_b64.txt"
    fk_manifest "devicetree.tar removed (VIN pattern present)" 0 -
  fi
  rm -rf "$DTD"
fi

# --- USB
fk_cap usb_devices.tsv 'printf "dev\tidVendor\tidProduct\tproduct\tmanufacturer\tspeed\tdevpath\tbDeviceClass\n"; for d in /sys/bus/usb/devices/*; do [ -e "$d/idVendor" ] || continue; printf "%s" "${d##*/}"; for a in idVendor idProduct product manufacturer speed devpath bDeviceClass; do v=$(cat "$d/$a" 2>/dev/null); printf "\t%s" "${v:--}"; done; echo; done'
fk_cap usb_devices_all_ls.txt 'ls -l /sys/bus/usb/devices/'
fk_cap ssusb_mode.txt "ls -l $SSUSB/mode; echo '--- cat'; cat $SSUSB/mode"
fk_cap usb_props.txt 'for p in sys.usb_debug sys.usb_debug_gpio sys.usb.config sys.usb.state persist.sys.usb.config persist.vendor.usb.config sys.zxw_box; do echo "$p=[$(getprop $p)]"; done'
fk_cap gpio124.txt 'ls -l /sys/class/gpio/ 2>&1; for a in direction value; do echo "gpio124/$a=$(cat /sys/class/gpio/gpio124/$a 2>&1)"; done'

# --- display / audio / power
fk_cap dumpsys_display.txt 'dumpsys display'
fk_cap dumpsys_sf_display_id.txt 'dumpsys SurfaceFlinger --display-id'
fk_cap asound_cards.txt 'cat /proc/asound/cards'
fk_cap power_supply.txt 'for f in /sys/class/power_supply/*/uevent; do echo "== $f"; cat "$f" 2>&1; done'

# --- partitions (names only) / init evidence
fk_cap byname_lsZ.txt 'ls -lZ /dev/block/by-name 2>&1; echo "--- bootdevice"; ls -lZ /dev/block/bootdevice/by-name 2>&1'
fk_cap init_rc_usb.txt "ls -lZ /system/etc/init/hw/init.rc; echo '--- lines 1430-1460'; sed -n '1430,1460p' /system/etc/init/hw/init.rc; echo '--- grep ssusb|usb_debug|zxw_box'; grep -n -E 'ssusb|usb_debug|zxw_box' /system/etc/init/hw/init.rc"
fk_cap init_target_rc_mode.txt "ls -lZ /vendor/etc/init/hw/init.target.rc; grep -n -E 'mode|ssusb' /vendor/etc/init/hw/init.target.rc"

# --- network
fk_cap ip_addr.txt 'ip addr'
fk_cap ip_rule.txt 'ip rule'
fk_cap ip_route_all.txt 'ip route show table all'
fk_cap pm_features_eth_usb.txt "pm list features | grep -i -E 'ethernet|usb'"
fk_cap cmd_ethernet.txt 'cmd ethernet 2>&1 || cmd ethernet help 2>&1'
fk_cap dumpsys_ethernet.txt 'dumpsys ethernet'

# --- logs
fk_cap dmesg.txt 'dmesg'
fk_cap logcat_all.txt 'logcat -d -b all -v threadtime'
set +e; grep -i -E 'zxw_ais_camera|qcarcam|ais_client|ais_server|CameraChannel' "$OUT/logcat_all.txt" > "$OUT/logcat_camera.txt"; rc=$?; set -e
fk_manifest "grep -iE 'zxw_ais_camera|qcarcam|ais_client|ais_server|CameraChannel' logcat_all.txt" "$rc" logcat_camera.txt
set +e; grep -o -i -E 'qcarcam[_ ]?id[^,;)]{0,16}|input[_ ]?id[ =:]+[0-9]+' "$OUT/logcat_camera.txt" | sort | uniq -c > "$OUT/qcarcam_ids.txt"; rc=$?; set -e
fk_manifest "grep -o qcarcamId/input id tokens logcat_camera.txt | uniq -c" "$rc" qcarcam_ids.txt

# --- audit re-captures
fk_cap xs9922b_driver.txt 'ls -l /sys/devices/platform/xs9922b/driver; ls -l /sys/devices/platform/xs9922b/'
fk_cap ttyHS1_ls.txt 'ls -lZ /dev/ttyHS1'
fk_hcap adb_root.txt "$ADB_BIN" -s "$SERIAL" root
sleep 3
case "$SERIAL" in *:*) "$ADB_BIN" connect "$SERIAL" >/dev/null 2>&1 || true;; esac
fk_to 30 "${ADB[@]}" wait-for-device </dev/null || fk_log "device not back after adb root"
fk_cap id_after_adb_root.txt 'id'

fk_log "done: $OUT"
column -t -s $'\t' "$MANIFEST" | cut -c1-200
