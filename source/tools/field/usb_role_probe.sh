#!/usr/bin/env bash
# usb_role_probe.sh - LIVE SoC USB device-port probe with automatic revert to host mode.
#
# USAGE: tools/field/usb_role_probe.sh [-s <ip:port>] [--seconds N] [--usb-config-adb] [--yes]
#        tools/field/usb_role_probe.sh --help
#   --seconds N        probe window (default 120)
#   --usb-config-adb   also `setprop sys.usb.config adb` while peripheral (original value restored on exit)
#   --yes              skip the confirmation prompt
# Sequence (unit over Wi-Fi adb, uid 2000):
#   1. record ssusb mode, sys.usb_debug, sys.usb_debug_gpio, sys.usb.config, gpio124
#   2. (a) setprop sys.usb_debug 1   (init.rc:1439-1456 -> sys.usb_debug_gpio 1 -> GPIO124=0, mode peripheral)
#      if mode != peripheral: (b) echo peripheral > /sys/devices/platform/soc/4e00000.ssusb/mode
#   3. every 2 s on the Mac: system_profiler SPUSBHostDataType (fallback SPUSBDataType) diff vs baseline,
#      vendor 0x18d1 / 0x05c6 flagged; adb devices -l. Owner moves the Mac cable across candidate connectors.
#   4. on exit / Ctrl-C / timeout / error (trap EXIT INT TERM): restore sys.usb.config, setprop sys.usb_debug 0,
#      echo host > mode if still not host, verify mode == host (3 attempts, adb reconnect between attempts).
# State written to the unit: sys.usb_debug, ssusb mode (and sys.usb.config with --usb-config-adb); all reverted.
# While peripheral: devices behind the on-board hub (USB storage, CarPlay/AA phone) drop; Wi-Fi adb stays up.
# Output: captures/aucar_runtime/field_<ts>/ (probe_log.txt, usb_diff_*.txt, before/after state, manifest.tsv).
set -euo pipefail
. "$(cd "$(dirname "$0")" && pwd)/lib.sh"
usage(){ awk 'NR>1 && /^#/{sub(/^# ?/,""); print; next} NR>1{exit}' "$0"; }
SECS=120; USBCFG=0
case "${1:-}" in -h|--help) usage; exit 0;; esac
fk_parse_serial "$@"; set -- ${REST_ARGS[@]+"${REST_ARGS[@]}"}
while [ $# -gt 0 ]; do case "$1" in
  --seconds) [ $# -ge 2 ] || fk_die "--seconds needs N"; SECS="$2"; shift 2;;
  --usb-config-adb) USBCFG=1; shift;;
  --yes) FK_YES=1; shift;;
  [0-9]*) SECS="$1"; shift;;
  *) usage; exit 2;;
esac; done
case "$SECS" in ''|*[!0-9]*) fk_die "bad seconds: $SECS";; esac

MODE=/sys/devices/platform/soc/4e00000.ssusb/mode
SPTYPE=SPUSBHostDataType
system_profiler -listDataTypes 2>/dev/null | grep -qx "$SPTYPE" || SPTYPE=SPUSBDataType

fk_adb_target
fk_init_out usb_role_probe.sh
LOG="$OUT/probe_log.txt"; : > "$LOG"
plog(){ echo "[$(date +%H:%M:%S)] $*" | tee -a "$LOG" >&2; }
getmode(){ fk_sh1 "cat $MODE" | tr -d ' \n'; }
state(){ # $1 file
  fk_cap "$1" "echo mode=\$(cat $MODE); ls -l $MODE; for p in sys.usb_debug sys.usb_debug_gpio sys.usb.config sys.usb.state sys.zxw_box; do echo \"\$p=[\$(getprop \$p)]\"; done; echo gpio124=\$(cat /sys/class/gpio/gpio124/value 2>&1)"
}
reconnect(){ case "$SERIAL" in *:*) "$ADB_BIN" connect "$SERIAL" >/dev/null 2>&1 || true;; esac; fk_to 15 "${ADB[@]}" wait-for-device </dev/null >/dev/null 2>&1 || true; }

[ "$(fk_uid)" = "2000" ] || [ "$(fk_uid)" = "0" ] || fk_die "unexpected uid"
state state_before.txt
MODE0=$(getmode); DBG0=$(fk_sh1 'getprop sys.usb_debug' | tr -d '\n'); CFG0=$(fk_sh1 'getprop sys.usb.config' | tr -d '\n')
plog "before: mode=$MODE0 sys.usb_debug=[$DBG0] sys.usb.config=[$CFG0]"
[ -n "$MODE0" ] || fk_die "cannot read $MODE"

cat >&2 <<W
WARNING: the unit's single SoC USB port will be switched to PERIPHERAL for $SECS s.
  - Everything behind the on-board hub (USB stick, CarPlay/Android Auto phone, media hub) disconnects.
  - Wi-Fi adb ($SERIAL) stays up. Revert to host runs automatically on exit, Ctrl-C or timeout.
W
fk_confirm "Proceed with live device-port probe?" || { plog "aborted by owner"; exit 1; }

USB_BASE="$OUT/usb_baseline.txt"
system_profiler "$SPTYPE" > "$USB_BASE" 2>&1 || true
fk_manifest "system_profiler $SPTYPE (baseline, Mac)" 0 usb_baseline.txt

ARMED=0; REVERTED=0; CFG_CHANGED=0; METHOD=none
revert(){
  [ "$ARMED" = "1" ] && [ "$REVERTED" = "0" ] || return 0
  REVERTED=1; trap "" INT TERM; set +e
  plog "REVERT: start"
  local i m
  for i in 1 2 3; do
    if [ "$CFG_CHANGED" = "1" ]; then fk_to 20 "${ADB[@]}" shell "setprop sys.usb.config '$CFG0'" </dev/null >/dev/null 2>&1; fi
    fk_to 20 "${ADB[@]}" shell 'setprop sys.usb_debug 0' </dev/null >/dev/null 2>&1
    sleep 2
    m=$(getmode)
    [ "$m" = "host" ] || { fk_to 20 "${ADB[@]}" shell "echo host > $MODE" </dev/null >/dev/null 2>&1; sleep 2; m=$(getmode); }
    plog "REVERT attempt $i: mode=[$m]"
    [ "$m" = "host" ] && break
    reconnect
  done
  state state_after.txt
  if [ "$m" = "host" ]; then plog "REVERT OK: mode=host"; else
    plog "REVERT FAILED: mode=[$m]. Manually: adb -s $SERIAL shell 'setprop sys.usb_debug 0; echo host > $MODE'  (a reboot also restores host: init.target.rc boot_completed)"; fi
  fk_manifest "revert: setprop sys.usb_debug 0 / echo host > mode; final mode=$m" "$([ "$m" = host ] && echo 0 || echo 1)" probe_log.txt
  set -e
}
on_exit(){ local rc=$?; revert; exit $rc; }
trap on_exit EXIT
trap 'plog "signal: reverting"; exit 130' INT TERM

ARMED=1
plog "(a) setprop sys.usb_debug 1"
set +e; fk_to 20 "${ADB[@]}" shell 'setprop sys.usb_debug 1' </dev/null 2>&1 | tee -a "$LOG"; rc=${PIPESTATUS[0]}; set -e
fk_manifest "adb shell setprop sys.usb_debug 1" "$rc" probe_log.txt
sleep 2; M=$(getmode); plog "after (a): mode=[$M]"
if [ "$M" = "peripheral" ]; then METHOD=a; else
  plog "(b) echo peripheral > $MODE"
  set +e; fk_to 20 "${ADB[@]}" shell "echo peripheral > $MODE" </dev/null 2>&1 | tee -a "$LOG"; rc=${PIPESTATUS[0]}; set -e
  fk_manifest "adb shell echo peripheral > $MODE" "$rc" probe_log.txt
  sleep 2; M=$(getmode); plog "after (b): mode=[$M]"
  [ "$M" = "peripheral" ] && METHOD=b
fi
[ "$METHOD" != "none" ] || { plog "peripheral mode not reached; reverting"; exit 3; }
if [ "$USBCFG" = "1" ]; then
  CFG_CHANGED=1; plog "setprop sys.usb.config adb (was [$CFG0])"
  set +e; fk_to 20 "${ADB[@]}" shell 'setprop sys.usb.config adb' </dev/null 2>&1 | tee -a "$LOG"; rc=${PIPESTATUS[0]}; set -e
  fk_manifest "adb shell setprop sys.usb.config adb" "$rc" probe_log.txt
fi
state state_peripheral.txt
fk_cap dmesg_hub_switch.txt "dmesg 2>&1 | grep -i -E 'set_usb_hub_switch|dwc3|msm-usb|ssusb|Permission' | tail -n 40"

plog "PROBE WINDOW ${SECS}s (method $METHOD). Move the Mac USB cable across candidate connectors now."
END=$(( $(date +%s) + SECS )); n=0
while [ "$(date +%s)" -lt "$END" ]; do
  n=$((n+1)); NOW="$OUT/.usb_now.txt"
  system_profiler "$SPTYPE" > "$NOW" 2>&1 || true
  ADD=$(diff "$USB_BASE" "$NOW" | sed -n 's/^> //p' | grep -v -E '^[[:space:]]*$' || true)
  HIT=$(printf '%s\n' "$ADD" | grep -i -E '0x18d1|0x05c6|18d1|05c6' || true)
  DEVS=$("$ADB_BIN" devices -l 2>/dev/null | sed 1d | grep -v '^$' || true)
  left=$(( END - $(date +%s) ))
  if [ -n "$ADD" ]; then
    f=$(printf 'usb_diff_%04d.txt' "$n"); printf '%s\n' "$ADD" > "$OUT/$f"
    fk_manifest "system_profiler $SPTYPE diff vs baseline (iteration $n)" 0 "$f"
    plog "t-${left}s NEW USB on Mac ($(printf '%s\n' "$ADD" | wc -l | tr -d ' ') lines) -> $f"
    [ -n "$HIT" ] && plog "*** vendor 18d1/05c6 seen: $(printf '%s' "$HIT" | tr '\n' ' ')"
  else
    plog "t-${left}s no new USB devices on Mac"
  fi
  printf '%s\n' "$DEVS" | sed 's/^/    adb: /' | tee -a "$LOG" >&2
  sleep 2
done
rm -f "$OUT/.usb_now.txt"
plog "probe window ended; reverting"
exit 0
