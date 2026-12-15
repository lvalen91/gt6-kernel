#!/usr/bin/env bash
# Read-only UFS dump of the AuCar GT6-NA. Runs on the HOST; never writes to the unit.
#
# Modes:
#   --mode http (mainline RAM recovery, tools/mainline_recovery): unit at 172.16.42.1 over USB NCM.
#               Lists /cgi-bin/parts, streams /cgi-bin/dump?NAME. Size checked against the unit.
#   --mode adb  (a root recovery with adbd, e.g. TWRP): partitions from the unit's live by-name
#               table via `adb exec-out dd`. Size checked against `blockdev --getsize64`.
#   --mode edl  (Qualcomm EDL 05c6:9008, bkerler edl + Firehose loader): printgpt auth/GPT check,
#               then `rl --genxml` of all LUNs.
#
# Cabling: the unit's flash port is a USB device (UFP); the host must be USB host (DFP).
# A host USB-A port is always host (A<->A works). A host USB-C port with a captive C-to-A cable
# fails (the cable's Rp makes the host a device); use a C port forced to host (Rd on CC) or a hub.
#
# USAGE: tools/dump_ufs.sh OUTDIR --mode http|adb|edl [options]
#   http/adb: --userdata  include userdata (~106 GiB)  --whole-luns  also image whole LUNs (http: sd* listed by unit; adb: sdb..sdf); edl rl reads all LUNs regardless
#   http:    --host IP    (default 172.16.42.1)
#   adb:     --serial S   --verify (re-read on device, compare sha256)
#   edl:     --loader PATH (required)  --edl-py PATH  --reboot-edl  --sudo
set -euo pipefail

need_arg(){ [ $# -ge 2 ] || { echo "option $1 needs a value" >&2; exit 2; }; }
OUTDIR=""; MODE=""; SERIAL=(); USERDATA=0; WHOLE=0; VERIFY=0
HOST=172.16.42.1; REBOOT_EDL=0; LOADER=""; EDLPY=""; SUDO=""
while [ $# -gt 0 ]; do case "$1" in
  --mode) need_arg "$@"; MODE="$2"; shift 2;;
  --serial) need_arg "$@"; SERIAL=(-s "$2"); shift 2;;
  --host) need_arg "$@"; HOST="$2"; shift 2;;
  --userdata) USERDATA=1; shift;;
  --whole-luns) WHOLE=1; shift;;
  --verify) VERIFY=1; shift;;
  --reboot-edl) REBOOT_EDL=1; shift;;
  --loader) need_arg "$@"; LOADER="$2"; shift 2;;
  --edl-py) need_arg "$@"; EDLPY="$2"; shift 2;;
  --sudo) SUDO="sudo"; shift;;
  -*) echo "unknown option $1" >&2; exit 2;;
  *) OUTDIR="$1"; shift;;
esac; done
[ -n "$OUTDIR" ] && [ -n "$MODE" ] || { sed -n '2,22p' "$0"; exit 2; }
case "$MODE" in http|adb|edl) ;; *) echo "bad --mode $MODE" >&2; exit 2;; esac

if command -v shasum >/dev/null; then HASH="shasum -a 256"; else HASH="sha256sum"; fi
mkdir -p "$OUTDIR"
LOG="$OUTDIR/dump.log"; SUMS="$OUTDIR/SHA256SUMS"
log(){ echo "$(date -u +%FT%TZ) $*" | tee -a "$LOG"; }
fsize(){ wc -c <"$1" | tr -d ' '; }
FAIL=0

# Selection rule shared by http/adb: every named partition, except userdata unless --userdata.
want(){ [ "$1" = "userdata" ] && [ "$USERDATA" = "0" ] && return 1; return 0; }

# ============================== HTTP (mainline recovery) ==============================
if [ "$MODE" = "http" ]; then
  command -v curl >/dev/null || { echo "curl required"; exit 1; }
  curl -fsS --max-time 10 "http://$HOST/cgi-bin/parts" > "$OUTDIR/parts.txt" || { echo "no recovery httpd at $HOST (usb0 up? DHCP gives host 172.16.42.2)"; exit 1; }
  log "http mode: $(wc -l < "$OUTDIR/parts.txt" | tr -d ' ') block devices listed by $HOST"
  # order: whole LUNs last; userdata last of all
  while read -r name dev bytes; do
    case "$name" in sd[a-z]) [ "$WHOLE" = "1" ] || continue;; esac
    want "$name" || { log "skip $name (userdata; pass --userdata)"; continue; }
    out="$OUTDIR/$name.img"
    if [ -f "$out" ] && [ "$(fsize "$out")" = "$bytes" ]; then log "skip $name (complete)"; continue; fi
    log "pull $name ($dev, $bytes bytes)"
    curl -fsS "http://$HOST/cgi-bin/dump?$name" -o "$out.part" || { log "FAIL $name (transfer)"; FAIL=1; continue; }
    got=$(fsize "$out.part")
    [ "$got" = "$bytes" ] || { log "FAIL $name size $got != $bytes"; FAIL=1; continue; }
    mv "$out.part" "$out"
    h=$($HASH "$out" | awk '{print $1}'); echo "$h  $name.img" >> "$SUMS"; log "done $name sha256=$h"
  done < <(sort -k1,1 "$OUTDIR/parts.txt" | awk '{print ($1 ~ /^sd[a-z]$/ ? "2" : ($1=="userdata" ? "3" : "1")), $0}' | sort -k1,1n -s | cut -d' ' -f2-)
  [ "$FAIL" = "0" ] && log "=== http dump complete" || { log "=== http dump finished WITH FAILURES (re-run resumes)"; exit 1; }
  exit 0
fi

# ============================== EDL ==============================
if [ "$MODE" = "edl" ]; then
  [ -n "$LOADER" ] && [ -f "$LOADER" ] || { echo "edl mode needs --loader PATH (existing Firehose programmer)"; exit 2; }
  if [ -n "$EDLPY" ]; then [ -f "$EDLPY" ] || { echo "edl.py not found: $EDLPY"; exit 2; }; E=(python3 "$EDLPY")
  elif command -v edl >/dev/null; then E=(edl)
  else echo "bkerler edl not found: install it or pass --edl-py PATH/edl.py"; exit 2; fi
  [ -n "$SUDO" ] && E=("$SUDO" "${E[@]}")
  usb9008(){ # macOS: SPUSBHostDataType; Linux: lsusb
    if [ "$(uname)" = "Darwin" ]; then
      local t; t=$(system_profiler SPUSBHostDataType 2>/dev/null || true)
      grep -q "Product ID: 0x9008" <<<"$t" && grep -q "Vendor ID: 0x05c6" <<<"$t"
    else lsusb 2>/dev/null | grep -qi "05c6:9008"; fi
  }
  if [ "$REBOOT_EDL" = "1" ]; then
    if adb ${SERIAL[@]+"${SERIAL[@]}"} get-state >/dev/null 2>&1; then
      log "adb reboot edl (screen black-but-backlit = EDL)"; adb ${SERIAL[@]+"${SERIAL[@]}"} reboot edl || true
    else log "no adb device; assuming the unit is already in EDL"; fi
  fi
  ok=0; for i in $(seq 1 60); do usb9008 && { ok=1; break; }; sleep 1; done
  [ "$ok" = "1" ] && log "EDL device 05c6:9008 present" || { log "TIMEOUT: no 05c6:9008 after 60 s (port/cable/host role?)"; exit 1; }
  log "=== EDL 1: printgpt (writes nothing)"
  "${E[@]}" printgpt --loader="$LOADER" --memory=ufs > "$OUTDIR/_printgpt.txt" 2>&1 || true
  tail -20 "$OUTDIR/_printgpt.txt"
  grep -qE "\bboot_[ab]\b" "$OUTDIR/_printgpt.txt" || { log "printgpt did not return this unit's GPT (no boot_a/boot_b). Loader rejected or GPT read failed. STOP — nothing written."; exit 1; }
  log "GPT read OK"
  log "=== EDL 2: rl (all partitions, all LUNs) -> $OUTDIR"
  "${E[@]}" rl "$OUTDIR" --memory=ufs --loader="$LOADER" --genxml > "$OUTDIR/_dump.log" 2>&1 || log "edl rl returned non-zero (see _dump.log)"
  tail -30 "$OUTDIR/_dump.log"
  : > "$SUMS"
  ( cd "$OUTDIR" && find . -type f \( -name '*.bin' -o -name '*.xml' \) | sort | while read -r f; do $HASH "$f"; done ) >> "$SUMS"
  n=$(grep -c '\.bin$' "$SUMS" || true)
  [ "$n" -gt 0 ] || { log "FAIL: no .bin images found under $OUTDIR"; exit 1; }
  log "=== EDL read complete: $n images hashed in $SUMS. Compare names/sizes with _printgpt.txt."
  exit 0
fi

# ============================== ADB (root recovery with adbd) ==============================
ADB=(adb ${SERIAL[@]+"${SERIAL[@]}"})
SH(){ "${ADB[@]}" shell "$@" 2>/dev/null | tr -d '\r' || true; }
"${ADB[@]}" get-state >/dev/null 2>&1 || { echo "no adb device"; exit 1; }
[ "$(SH id -u)" = "0" ] || { echo "adb shell is not root: RAM-boot a root recovery first"; exit 1; }
BYNAME=$(SH 'for d in /dev/block/by-name /dev/block/bootdevice/by-name; do [ -d $d ] && { echo $d; break; }; done')
[ -n "$BYNAME" ] || { echo "no by-name directory on the unit"; exit 1; }
SH "ls $BYNAME" > "$OUTDIR/byname_list.txt"
log "adb mode: $(wc -l < "$OUTDIR/byname_list.txt" | tr -d ' ') partitions in $BYNAME"
pull(){ # $1 name, $2 device path on unit
  local name=$1 src=$2 out="$OUTDIR/$1.img" sz got h h2
  sz=$(SH "blockdev --getsize64 $src")
  case "$sz" in ''|*[!0-9]*) log "FAIL $name (cannot size $src)"; FAIL=1; return 0;; esac
  if [ -f "$out" ] && [ "$(fsize "$out")" = "$sz" ]; then log "skip $name (complete)"; return 0; fi
  log "pull $name $src $sz bytes"
  "${ADB[@]}" exec-out "dd if=$src bs=4M 2>/dev/null" > "$out.part" || true
  got=$(fsize "$out.part")
  [ "$got" = "$sz" ] || { log "FAIL $name size $got != $sz"; FAIL=1; return 0; }
  mv "$out.part" "$out"; h=$($HASH "$out" | awk '{print $1}'); echo "$h  $name.img" >> "$SUMS"; log "done $name sha256=$h"
  if [ "$VERIFY" = "1" ]; then
    h2=$(SH "sha256sum $src" | awk '{print $1}')
    [ "$h" = "$h2" ] && log "verify $name OK" || { log "VERIFY MISMATCH $name host=$h unit=$h2"; FAIL=1; }
  fi
}
while read -r name; do
  [ -n "$name" ] || continue
  want "$name" || { log "skip $name (userdata; pass --userdata)"; continue; }
  [ "$name" = "userdata" ] && continue   # pulled last
  pull "$name" "$BYNAME/$name"
done < "$OUTDIR/byname_list.txt"
if [ "$WHOLE" = "1" ]; then for l in sdb sdc sdd sde sdf; do pull "$l" "/dev/block/$l"; done; fi
[ "$USERDATA" = "1" ] && pull userdata "$BYNAME/userdata"
[ "$FAIL" = "0" ] && log "=== adb dump complete" || { log "=== adb dump finished WITH FAILURES (re-run resumes)"; exit 1; }
