#!/usr/bin/env bash
# connect.sh - adb-connect the GT6-NA over Wi-Fi/Ethernet and print its identity. Read-only.
#
# USAGE: tools/field/connect.sh <ip[:port]>      (port default 5555; stock Wi-Fi adb may use another, e.g. 41581)
#        tools/field/connect.sh --help
# Prints: ro.product.model, ro.build.display.id, ro.boot.slot_suffix, ro.boot.verifiedbootstate,
#         ro.debuggable, ro.secure, ro.adb.secure, SELinux (getenforce), ro.virtual_ab.enabled, uid (2000|0).
# Writes: captures/aucar_runtime/field_<ts>/identity.tsv + manifest.tsv. Never reads full getprop (VIN-bearing props avoided).
# Next:   export ANDROID_SERIAL=<ip:port>   (all other field scripts honour it, or take -s)
set -euo pipefail
. "$(cd "$(dirname "$0")" && pwd)/lib.sh"
usage(){ awk 'NR>1 && /^#/{sub(/^# ?/,""); print; next} NR>1{exit}' "$0"; }
case "${1:-}" in -h|--help) usage; exit 0;; "") usage; exit 2;; esac

T="$1"; case "$T" in *:*) ;; *) T="$T:5555";; esac
command -v "$ADB_BIN" >/dev/null || fk_die "adb not found"
"$ADB_BIN" connect "$T" | fk_redact
SERIAL="$T"; fk_adb_target
fk_init_out connect.sh

fk_hcap adb_devices.txt "$ADB_BIN" devices -l

printf 'item\tvalue\n' > "$OUT/identity.tsv"
for p in ro.product.model ro.build.display.id ro.boot.slot_suffix ro.boot.verifiedbootstate \
         ro.debuggable ro.secure ro.adb.secure ro.boot.selinux ro.virtual_ab.enabled service.adb.tcp.port; do
  v=$(fk_sh1 "getprop $p" | head -1); printf '%s\t%s\n' "$p" "${v:-<unset>}" >> "$OUT/identity.tsv"
done
printf 'getenforce\t%s\n' "$(fk_sh1 getenforce)" >> "$OUT/identity.tsv"
U=$(fk_uid)
case "$U" in 0) US="0 (root)";; 2000) US="2000 (shell)";; *) US="$U (unexpected)";; esac
printf 'uid\t%s\n' "$US" >> "$OUT/identity.tsv"
printf 'id\t%s\n' "$(fk_sh1 id)" >> "$OUT/identity.tsv"
fk_manifest "getprop <list>; getenforce; id" 0 identity.tsv
column -t -s $'\t' "$OUT/identity.tsv"
echo
echo "export ANDROID_SERIAL=$T"
