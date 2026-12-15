# shellcheck shell=bash
# tools/field/lib.sh - shared helpers for the GT6-NA field kit. Sourced, not executed.
# Provides: adb target selection, timestamped capture dir + manifest.tsv, VIN redaction,
# remote/host capture wrappers with exit code + sha256 recording. bash 3.2 compatible (macOS /bin/bash).

FK_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
FK_ROOT="$(cd "$FK_DIR/../.." && pwd)"           # project root (GT6_capture_20261209)
FK_TIMEOUT="${FK_TIMEOUT:-180}"                  # per-command timeout, seconds
ADB_BIN="${ADB_BIN:-adb}"
SERIAL="${SERIAL:-${ANDROID_SERIAL:-}}"
ADB=()
OUT=""
MANIFEST=""

fk_e_off(){ FK_HAD_E=0; case $- in *e*) FK_HAD_E=1;; esac; set +e; }
fk_e_on(){ if [ "${FK_HAD_E:-0}" = "1" ]; then set -e; fi; }
fk_die(){ echo "ERROR: $*" >&2; exit 1; }
fk_log(){ echo "[$(date +%H:%M:%S)] $*" >&2; }

fk_sha(){ shasum -a 256 "$1" | awk '{print $1}'; }

# Mask 17-char VIN patterns (charset A-HJ-NPR-Z0-9, >=1 letter and >=1 digit, alnum boundaries): keep chars 1-11, replace chars 12-17 with X.
# IMEI values are not changed (DECISIONS.md D21). Line-buffered so it works in live pipes.
fk_redact(){
  perl -pe 'BEGIN{$|=1} s/\r//g;
    s/(?<![A-Za-z0-9])(?=[A-HJ-NPR-Z0-9]{17}(?![A-Za-z0-9]))(?=[A-HJ-NPR-Z0-9]*[A-HJ-NPR-Z])(?=[A-HJ-NPR-Z0-9]*[0-9])([A-HJ-NPR-Z0-9]{11})[A-HJ-NPR-Z0-9]{6}/${1}XXXXXX/g;'
}
# Exit 0 if file/stdin contains an unmasked VIN (binary-safe).
fk_has_sensitive(){
  perl -ne 'BEGIN{$f=0} if(/(?<![A-Za-z0-9])(?![A-HJ-NPR-Z0-9]{11}XXXXXX(?![A-Za-z0-9]))(?=[A-HJ-NPR-Z0-9]{17}(?![A-Za-z0-9]))(?=[A-HJ-NPR-Z0-9]*[A-HJ-NPR-Z])(?=[A-HJ-NPR-Z0-9]*[0-9])[A-HJ-NPR-Z0-9]{17}/){$f=1} END{exit($f?0:1)}' "$@"
}

# Run "$@" with a timeout (SIGALRM survives exec). Exit 142 on timeout.
fk_to(){ local t="$1"; shift; perl -e 'alarm shift; exec @ARGV or exit 127' "$t" "$@"; }

# Parse a common "-s SERIAL" option; sets REST_ARGS (remaining args).
fk_parse_serial(){
  REST_ARGS=()
  while [ $# -gt 0 ]; do
    case "$1" in
      -s) [ $# -ge 2 ] || fk_die "-s needs a value"; SERIAL="$2"; shift 2;;
      *) REST_ARGS+=("$1"); shift;;
    esac
  done
}

# Select the adb target: -s / $ANDROID_SERIAL, else exactly one attached device.
fk_adb_target(){
  command -v "$ADB_BIN" >/dev/null || fk_die "adb not found (Android platform-tools)"
  if [ -z "$SERIAL" ]; then
    local devs n
    devs=$("$ADB_BIN" devices | awk 'NR>1 && $2=="device"{print $1}')
    n=$(printf '%s\n' "$devs" | grep -c . || true)
    [ "$n" = "1" ] || fk_die "need exactly one adb device (found $n); pass -s <ip:port> or export ANDROID_SERIAL"
    SERIAL="$devs"
  fi
  ADB=("$ADB_BIN" -s "$SERIAL")
  fk_to 20 "${ADB[@]}" wait-for-device </dev/null || fk_die "adb target $SERIAL not reachable"
}

# One-line remote value (CR stripped, redacted). Never fails.
fk_sh1(){ fk_to "$FK_TIMEOUT" "${ADB[@]}" shell "$*" </dev/null 2>/dev/null | tr -d '\r' | fk_redact || true; }

fk_uid(){ fk_sh1 'id -u'; }

# Create captures/aucar_runtime/field_<YYYYMMDD_HHMMSS>/ with manifest.tsv. $1 = script name.
fk_init_out(){
  local ts; ts=$(date +%Y%m%d_%H%M%S)
  OUT="$FK_ROOT/captures/aucar_runtime/field_$ts"
  while [ -e "$OUT" ]; do sleep 1; ts=$(date +%Y%m%d_%H%M%S); OUT="$FK_ROOT/captures/aucar_runtime/field_$ts"; done
  mkdir -p "$OUT"
  MANIFEST="$OUT/manifest.tsv"
  printf 'command\texit_code\toutput_file\tsha256\n' > "$MANIFEST"
  {
    printf 'script\t%s\n' "$1"
    printf 'started_utc\t%s\n' "$(date -u +%FT%TZ)"
    printf 'adb_target\t%s\n' "${SERIAL:-none}"
    printf 'adb_version\t%s\n' "$("$ADB_BIN" version 2>/dev/null | head -1)"
    printf 'redaction\tVIN 17-char pattern masked (chars 12-17 -> X) in all text outputs; IMEI not changed (D21)\n'
  } > "$OUT/run.tsv"
  fk_log "output dir: $OUT"
}

# Append manifest row. $1 cmd, $2 rc, $3 file (relative to OUT or '-').
fk_manifest(){
  local cmd sha="-"
  cmd=$(printf '%s' "$1" | tr '\t\n\r' '   ')
  [ "$3" != "-" ] && [ -f "$OUT/$3" ] && sha=$(fk_sha "$OUT/$3")
  printf '%s\t%s\t%s\t%s\n' "$cmd" "$2" "$3" "$sha" >> "$MANIFEST"
}

# Remote text capture: fk_cap <outfile> <remote shell command>. Output redacted.
fk_cap(){
  local f="$1"; shift
  local cmd="$*" rc
  fk_e_off
  fk_to "$FK_TIMEOUT" "${ADB[@]}" shell "$cmd" </dev/null 2>&1 | tr -d '\r' | fk_redact > "$OUT/$f"
  rc=${PIPESTATUS[0]}
  fk_e_on
  fk_manifest "adb shell $cmd" "$rc" "$f"
  fk_log "rc=$rc $f"
  return 0
}

# Host (Mac) text capture: fk_hcap <outfile> <cmd> [args...]. Output redacted.
fk_hcap(){
  local f="$1"; shift
  local rc
  fk_e_off
  fk_to "$FK_TIMEOUT" "$@" </dev/null 2>&1 | fk_redact > "$OUT/$f"
  rc=${PIPESTATUS[0]}
  fk_e_on
  fk_manifest "$*" "$rc" "$f"
  fk_log "rc=$rc $f"
  return 0
}

# Remote binary capture via exec-out (no redaction; caller must scan). fk_bincap <outfile> <cmd>
fk_bincap(){
  local f="$1"; shift
  local cmd="$*" rc
  fk_e_off
  fk_to "$FK_TIMEOUT" "${ADB[@]}" exec-out "$cmd" </dev/null > "$OUT/$f" 2>"$OUT/$f.stderr"
  rc=$?
  fk_e_on
  fk_manifest "adb exec-out $cmd" "$rc" "$f"
  [ -s "$OUT/$f.stderr" ] || rm -f "$OUT/$f.stderr"
  fk_log "rc=$rc $f"
  return 0
}

fk_confirm(){ # $1 prompt; honours FK_YES=1
  [ "${FK_YES:-0}" = "1" ] && return 0
  local a; printf '%s [y/N] ' "$1" >&2; read -r a </dev/tty || a=""
  case "$a" in y|Y|yes|YES) return 0;; *) return 1;; esac
}
