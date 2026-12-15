#!/usr/bin/env bash
# post_install_verify.sh - verify the unit after rebooting into the update13_EAU slot (_a). Writes a PASS/FAIL table.
#
# USAGE: tools/field/post_install_verify.sh <ip[:port]>     (port default 5555 = adb_debug.prop / gt6_owner.rc)
#        tools/field/post_install_verify.sh --help
# Checks: ro.boot.slot_suffix=_a, ro.debuggable=1, ro.adb.secure=0, ro.force.debuggable=1, service.adb.tcp.port=5555,
#   `adb root` then id uid=0, /system_ext/etc/init/gt6_owner.rc + /system_ext/bin/gt6_ethfallback.sh +
#   /system_ext/etc/permissions/android.hardware.ethernet.xml present and sha256 = software/ota/update13_EAU/src/,
#   pm features android.hardware.ethernet, ip addr/ip rule (eth*/usb*, 10.77.0.2, rule pref 99), bootctl slot info,
#   snapshotctl dump (root), dmesg r8152|cdc_ncm|eth0.
# State change on the unit: `adb root` restarts adbd as root (runtime only). Nothing else is written.
# Output: captures/aucar_runtime/field_<ts>/results.tsv (check | expected | observed | result) + raw captures + manifest.tsv.
set -euo pipefail
. "$(cd "$(dirname "$0")" && pwd)/lib.sh"
usage(){ awk 'NR>1 && /^#/{sub(/^# ?/,""); print; next} NR>1{exit}' "$0"; }
case "${1:-}" in -h|--help) usage; exit 0;; "") usage; exit 2;; esac
T="$1"; case "$T" in *:*) ;; *) T="$T:5555";; esac
SRC="$FK_ROOT/software/ota/update13_EAU/src"
"$ADB_BIN" connect "$T" >/dev/null 2>&1 || true
SERIAL="$T"; fk_adb_target
fk_init_out post_install_verify.sh
R="$OUT/results.tsv"; printf 'check\texpected\tobserved\tresult\n' > "$R"
NF=0
res(){ # name expected observed [PASS|FAIL|INFO]
  local r="${4:-}"; if [ -z "$r" ]; then [ "$3" = "$2" ] && r=PASS || r=FAIL; fi
  [ "$r" = "FAIL" ] && NF=$((NF+1))
  printf '%s\t%s\t%s\t%s\n' "$1" "$2" "$(printf '%s' "$3" | tr '\t\n' '  ')" "$r" >> "$R"
}
gp(){ fk_sh1 "getprop $1" | head -1 | tr -d "\n"; }

res ro.boot.slot_suffix _a "$(gp ro.boot.slot_suffix)"
res ro.debuggable 1 "$(gp ro.debuggable)"
res ro.adb.secure 0 "$(gp ro.adb.secure)"
res ro.force.debuggable 1 "$(gp ro.force.debuggable)"
res service.adb.tcp.port 5555 "$(gp service.adb.tcp.port)"
res ro.boot.verifiedbootstate orange "$(gp ro.boot.verifiedbootstate)" INFO
res ro.build.display.id "-" "$(gp ro.build.display.id)" INFO

fk_hcap adb_root.txt "$ADB_BIN" -s "$SERIAL" root
sleep 3; "$ADB_BIN" connect "$SERIAL" >/dev/null 2>&1 || true
fk_to 40 "${ADB[@]}" wait-for-device </dev/null || true
res "adb root -> id -u" 0 "$(fk_uid | tr -d '\n')"
fk_cap id.txt 'id'
ROOT=0; [ "$(fk_uid | tr -d '\n')" = "0" ] && ROOT=1

for pair in "gt6_owner.rc:/system_ext/etc/init/gt6_owner.rc" \
            "gt6_ethfallback.sh:/system_ext/bin/gt6_ethfallback.sh" \
            "android.hardware.ethernet.xml:/system_ext/etc/permissions/android.hardware.ethernet.xml"; do
  loc=${pair%%:*}; dev=${pair#*:}
  ex=$(fk_sh1 "[ -f $dev ] && echo present || echo absent" | head -1 | tr -d '\n')
  res "exists $dev" present "$ex"
  want=$(fk_sha "$SRC/$loc")
  got=$(fk_sh1 "sha256sum $dev 2>/dev/null" | awk '{print $1}')
  res "sha256 $dev" "$want" "${got:-<none>}"
done
fk_cap system_ext_ls.txt 'ls -lZ /system_ext/etc/init/gt6_owner.rc /system_ext/bin/gt6_ethfallback.sh /system_ext/etc/permissions/android.hardware.ethernet.xml'
fk_cap init_svc_ethfallback.txt 'getprop init.svc.gt6_ethfallback; ps -A | grep -E "gt6_ethfallback|ethfallback" || true'
res init.svc.gt6_ethfallback running "$(gp init.svc.gt6_ethfallback)"

fk_cap pm_features_ethernet.txt 'pm list features | grep -i ethernet'
grep -q 'android.hardware.ethernet' "$OUT/pm_features_ethernet.txt" && f=present || f=absent
res "pm feature android.hardware.ethernet" present "$f"

fk_cap ip_addr.txt 'ip addr'
fk_cap ip_rule.txt 'ip rule'
IFS_ETH=$(grep -o -E '^[0-9]+: (eth|usb)[^:@]*' "$OUT/ip_addr.txt" | awk '{print $2}' | tr '\n' ' ' || true)
res "eth*/usb* interfaces" "(adapter plugged)" "${IFS_ETH:-none}" INFO
grep -q '10\.77\.0\.2/24' "$OUT/ip_addr.txt" && a=present || a=absent
res "10.77.0.2/24 on eth*/usb*" present "$a" "$([ "$a" = present ] && echo PASS || { [ -n "$IFS_ETH" ] && echo FAIL || echo INFO; })"
grep -q 'from 10.77.0.0/24 lookup main' "$OUT/ip_rule.txt" && b=present || b=absent
res "ip rule from 10.77.0.0/24 lookup main" present "$b" "$([ "$b" = present ] && echo PASS || { [ -n "$IFS_ETH" ] && echo FAIL || echo INFO; })"

fk_cap bootctl.txt 'echo "slot_suffix=$(getprop ro.boot.slot_suffix)"; for c in get-number-slots get-current-slot get-active-boot-slot "is-slot-marked-successful 0" "is-slot-marked-successful 1" "is-slot-bootable 0" "is-slot-bootable 1" get-snapshot-merge-status; do echo "bootctl $c: $(bootctl $c 2>&1)"; done'
res "bootctl get-current-slot" 0 "$(sed -n 's/^bootctl get-current-slot: //p' "$OUT/bootctl.txt" | tr -d '\n')"
if [ "$ROOT" = "1" ]; then
  fk_cap snapshotctl_dump.txt 'snapshotctl dump'
  res "snapshotctl dump" "-" "$(grep -i -m1 -E 'update state|state:' "$OUT/snapshotctl_dump.txt" || echo see_file)" INFO
else
  fk_manifest "snapshotctl dump (skipped: not root)" 1 -
  res "snapshotctl dump" root skipped FAIL
fi
fk_cap dmesg_eth.txt "dmesg | grep -i -E 'r8152|cdc_ncm|cdc_ether|ax88179|asix|eth0'"
res "dmesg r8152|cdc_ncm|eth0 lines" ">0 if adapter plugged" "$(grep -c . "$OUT/dmesg_eth.txt" | tr -d ' ')" INFO
fk_cap getprop_slot_ota.txt "getprop | grep -E 'slot|ota|update_engine|debuggable|adb'"

fk_manifest "results table" "$NF" results.tsv
column -t -s $'\t' "$R"
echo; [ "$NF" = "0" ] && echo "RESULT: all checks PASS" || echo "RESULT: $NF FAIL"
