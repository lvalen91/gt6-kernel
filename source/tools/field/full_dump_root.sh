#!/usr/bin/env bash
# full_dump_root.sh - read-only partition dump over root adb, wrapping tools/dump_ufs.sh --mode adb.
#
# USAGE: tools/field/full_dump_root.sh <OUTDIR> [-s <ip:port>] [--userdata] [--whole-luns] [--verify] [--yes]
#        tools/field/full_dump_root.sh --help
#   OUTDIR        destination for raw images; must be OUTSIDE the project tree (raw partitions are not redactable
#                 and may hold VIN/IMEI data, e.g. privdata/persist; project rule: no VIN in the repo)
#   --userdata    include userdata (excluded by default; ~106 GiB)
#   --whole-luns  also image whole LUNs sdb..sdf (dump_ufs.sh option)
#   --verify      re-read each partition on the unit and compare sha256 (dump_ufs.sh option)
# Preconditions: adb uid 0 (after update13_EAU: `adb root`; this script calls `adb root` once if uid != 0).
#   Free space on OUTDIR >= sum of selected partition sizes (+2% margin), computed from the unit's by-name table.
# Partitions are read with dd while Android runs; mounted read-write filesystems (userdata, metadata, persist, cache)
#   are not crash-consistent snapshots. Nothing is written to the unit.
# Log/manifest: captures/aucar_runtime/field_<ts>/ (size plan, dump_ufs output, SHA256SUMS copy).
set -euo pipefail
. "$(cd "$(dirname "$0")" && pwd)/lib.sh"
usage(){ awk 'NR>1 && /^#/{sub(/^# ?/,""); print; next} NR>1{exit}' "$0"; }
case "${1:-}" in -h|--help) usage; exit 0;; "") usage; exit 2;; esac
fk_parse_serial "$@"; set -- ${REST_ARGS[@]+"${REST_ARGS[@]}"}
DST=""; PASS=(); USERDATA=0; WHOLE=0
while [ $# -gt 0 ]; do case "$1" in
  --userdata) USERDATA=1; PASS+=(--userdata); shift;;
  --whole-luns) WHOLE=1; PASS+=(--whole-luns); shift;;
  --verify) PASS+=(--verify); shift;;
  --yes) FK_YES=1; shift;;
  -*) usage; exit 2;;
  *) DST="$1"; shift;;
esac; done
[ -n "$DST" ] || { usage; exit 2; }
DUMP="$FK_ROOT/tools/dump_ufs.sh"; [ -x "$DUMP" ] || [ -f "$DUMP" ] || fk_die "missing $DUMP"
mkdir -p "$DST"; DST=$(cd "$DST" && pwd -P)
case "$DST/" in "$(cd "$FK_ROOT" && pwd -P)/"*) fk_die "OUTDIR is inside the project tree; choose an external path";; esac

fk_adb_target
fk_init_out full_dump_root.sh
printf 'outdir\t%s\n' "$DST" >> "$OUT/run.tsv"
if [ "$(fk_uid | tr -d '\n')" != "0" ]; then
  fk_hcap adb_root.txt "$ADB_BIN" -s "$SERIAL" root
  sleep 3; case "$SERIAL" in *:*) "$ADB_BIN" connect "$SERIAL" >/dev/null 2>&1 || true;; esac
  fk_to 40 "${ADB[@]}" wait-for-device </dev/null || true
fi
[ "$(fk_uid | tr -d '\n')" = "0" ] || fk_die "adb shell is not uid 0; root route not available"

# size plan from the unit (names + sizes only)
fk_cap size_plan.tsv 'B=/dev/block/by-name; [ -d $B ] || B=/dev/block/bootdevice/by-name; for p in $B/*; do n=${p##*/}; s=$(blockdev --getsize64 $(readlink -f $p) 2>/dev/null); printf "%s\t%s\n" "$n" "${s:-0}"; done; for l in sdb sdc sdd sde sdf; do printf "LUN:%s\t%s\n" "$l" "$(blockdev --getsize64 /dev/block/$l 2>/dev/null || echo 0)"; done'
NEED=$(awk -F'\t' -v u="$USERDATA" -v w="$WHOLE" '
  $1 ~ /^LUN:/ { if (w=="1") s+=$2; next }
  $1=="userdata" { if (u=="1") s+=$2; next }
  { s+=$2 } END { printf "%.0f", s*1.02 }' "$OUT/size_plan.tsv")
AVAIL=$(df -k "$DST" | awk 'NR==2{printf "%.0f", $4*1024}')
fk_log "need $(( NEED / 1048576 )) MiB (incl. 2% margin), available $(( AVAIL / 1048576 )) MiB on $DST"
printf 'need_bytes\t%s\navail_bytes\t%s\n' "$NEED" "$AVAIL" >> "$OUT/run.tsv"
[ "$NEED" -gt 0 ] || fk_die "size plan empty (see size_plan.tsv)"
[ "$AVAIL" -ge "$NEED" ] || fk_die "not enough free space on $DST"
fk_confirm "Start read-only dump to $DST (userdata=$USERDATA whole-luns=$WHOLE)?" || exit 1

set +e
bash "$DUMP" "$DST" --mode adb --serial "$SERIAL" ${PASS[@]+"${PASS[@]}"} 2>&1 | tee "$OUT/dump_ufs_console.txt"
rc=${PIPESTATUS[0]}
set -e
fk_manifest "tools/dump_ufs.sh $DST --mode adb --serial $SERIAL ${PASS[*]:-}" "$rc" dump_ufs_console.txt
for f in SHA256SUMS dump.log byname_list.txt; do
  [ -f "$DST/$f" ] && cp "$DST/$f" "$OUT/dump_$f" && fk_manifest "copy $DST/$f" 0 "dump_$f"
done
fk_log "dump_ufs rc=$rc; images in $DST"
exit "$rc"
