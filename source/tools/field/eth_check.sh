#!/usr/bin/env bash
# eth_check.sh - Mac side: bring up the Plugable USB-Ethernet adapter as 10.77.0.1/24 and reach the unit at 10.77.0.2.
#
# USAGE: tools/field/eth_check.sh [--mac 8c:ae:4c:dd:91:f2] [--no-sudo] [--yes]
#        tools/field/eth_check.sh --help
#   --mac M     adapter MAC (default 8c:ae:4c:dd:91:f2, Plugable)
#   --no-sudo   do not configure the interface (only detect, ping, adb connect)
#   --yes       do not prompt before sudo
# Steps: MAC -> enNN (ifconfig -a); prompt; sudo ipconfig set enNN MANUAL 10.77.0.1 255.255.255.0; ping -c 3 10.77.0.2;
#        adb connect 10.77.0.2:5555; getprop ro.boot.slot_suffix. Unit side: gt6_ethfallback.sh (update13_EAU) adds 10.77.0.2/24.
# Nothing is written to the unit. Output: captures/aucar_runtime/field_<ts>/ + manifest.tsv.
set -euo pipefail
. "$(cd "$(dirname "$0")" && pwd)/lib.sh"
usage(){ awk 'NR>1 && /^#/{sub(/^# ?/,""); print; next} NR>1{exit}' "$0"; }
MAC=8c:ae:4c:dd:91:f2; DOSUDO=1; UNIT=10.77.0.2; HOSTIP=10.77.0.1
while [ $# -gt 0 ]; do case "$1" in
  -h|--help) usage; exit 0;;
  --mac) [ $# -ge 2 ] || fk_die "--mac needs a value"; MAC=$(printf '%s' "$2" | tr 'A-F' 'a-f'); shift 2;;
  --no-sudo) DOSUDO=0; shift;;
  --yes) FK_YES=1; shift;;
  *) usage; exit 2;;
esac; done
fk_init_out eth_check.sh

fk_hcap ifconfig_a_before.txt ifconfig -a
IFN=$(ifconfig -a | awk -v m="$MAC" '/^[a-z0-9]+:/{i=$1; sub(":","",i)} $1=="ether" && tolower($2)==m {print i; exit}')
[ -n "$IFN" ] || fk_die "no interface with MAC $MAC (adapter plugged into the Mac?)"
fk_log "adapter $MAC = $IFN"
printf 'mac\t%s\ninterface\t%s\n' "$MAC" "$IFN" >> "$OUT/run.tsv"

if [ "$DOSUDO" = "1" ]; then
  if fk_confirm "Run: sudo ipconfig set $IFN MANUAL $HOSTIP 255.255.255.0 ?"; then
    set +e; sudo ipconfig set "$IFN" MANUAL "$HOSTIP" 255.255.255.0; rc=$?; set -e
    fk_manifest "sudo ipconfig set $IFN MANUAL $HOSTIP 255.255.255.0" "$rc" -
    sleep 2
  else
    fk_log "skipped sudo ipconfig"
  fi
fi
fk_hcap ifconfig_if.txt ifconfig "$IFN"
fk_hcap ping.txt ping -c 3 -t 10 "$UNIT"
fk_hcap adb_connect.txt "$ADB_BIN" connect "$UNIT:5555"
if fk_to 20 "$ADB_BIN" -s "$UNIT:5555" wait-for-device </dev/null 2>/dev/null; then
  SERIAL="$UNIT:5555"; ADB=("$ADB_BIN" -s "$SERIAL")
  fk_cap unit_identity.txt 'echo slot=$(getprop ro.boot.slot_suffix) uid=$(id -u); ip addr | grep -E "10\.77\.0\.|^[0-9]+: (eth|usb)"'
  echo "OK: export ANDROID_SERIAL=$UNIT:5555"
else
  fk_log "adb over ethernet not reachable"; fk_manifest "adb wait-for-device $UNIT:5555" 1 -
  exit 1
fi
