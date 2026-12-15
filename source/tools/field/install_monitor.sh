#!/usr/bin/env bash
# install_monitor.sh - monitor an owner-initiated OTA install (radio UI: USB stick or /sdcard/update13_EAU.zip).
#                      Read-only: never starts, cancels or reboots anything.
#
# USAGE: tools/field/install_monitor.sh [-s <ip:port>] [--interval S] [--new-only]
#        tools/field/install_monitor.sh --help
#   --interval S   poll period (default 10 s)
#   --new-only     start logcat at the current end of the buffer (default: whole buffer, then follow)
# Streams (redacted) `logcat -v time -s update_engine UpdateManager UpdateService PrepareUpdateService BSPSelect
#   UpdateReceiver SystemUpdaterSample update_verifier` to logcat_update.txt + console; every S s appends
#   `dumpsys <update_engine service>` (if registered) and `getprop | grep -E 'ota|update_engine|slot'` to poll.txt.
# Decodes: UpdateManager onStatusUpdate status (UpdateEngine.UpdateStatusConstants), onPayloadApplicationComplete
#   errorCode and update_engine "ErrorCode::k*" (table below), BSP guard error 57 (UpdateManager.java:266-279).
# On UPDATED_NEED_REBOOT it prints the reboot command for the owner. Stop with Ctrl-C.
# Output: captures/aucar_runtime/field_<ts>/ (logcat_update.txt, poll.txt, events.tsv, manifest.tsv).
set -euo pipefail
. "$(cd "$(dirname "$0")" && pwd)/lib.sh"
usage(){ awk 'NR>1 && /^#/{sub(/^# ?/,""); print; next} NR>1{exit}' "$0"; }
INTERVAL=10; NEWONLY=0
case "${1:-}" in -h|--help) usage; exit 0;; esac
fk_parse_serial "$@"; set -- ${REST_ARGS[@]+"${REST_ARGS[@]}"}
while [ $# -gt 0 ]; do case "$1" in
  --interval) [ $# -ge 2 ] || fk_die "--interval needs S"; INTERVAL="$2"; shift 2;;
  --new-only) NEWONLY=1; shift;;
  *) usage; exit 2;;
esac; done

# update_engine ErrorCode values. Source: AOSP system/update_engine/common/error_code.h
# (https://android.googlesource.com/platform/system/update_engine/+/refs/heads/main/common/error_code.h).
# Names 0-63 cross-checked against "ErrorCode::k*" strings of update13-2 /system/bin/update_engine
# (firmware/update13-2/fs/system/system/bin/update_engine); 64-65 are absent from that binary (newer AOSP).
ue_err(){ case "$1" in
  0) echo kSuccess;; 1) echo kError;; 2) echo kOmahaRequestError;; 3) echo kOmahaResponseHandlerError;;
  4) echo kFilesystemCopierError;; 5) echo kPostinstallRunnerError;; 6) echo kPayloadMismatchedType;;
  7) echo kInstallDeviceOpenError;; 8) echo kKernelDeviceOpenError;; 9) echo kDownloadTransferError;;
  10) echo kPayloadHashMismatchError;; 11) echo kPayloadSizeMismatchError;; 12) echo kDownloadPayloadVerificationError;;
  13) echo kDownloadNewPartitionInfoError;; 14) echo kDownloadWriteError;; 15) echo kNewRootfsVerificationError;;
  16) echo kNewKernelVerificationError;; 17) echo kSignedDeltaPayloadExpectedError;;
  18) echo kDownloadPayloadPubKeyVerificationError;; 19) echo kPostinstallBootedFromFirmwareB;;
  20) echo kDownloadStateInitializationError;; 21) echo kDownloadInvalidMetadataMagicString;;
  22) echo kDownloadSignatureMissingInManifest;; 23) echo kDownloadManifestParseError;;
  24) echo kDownloadMetadataSignatureError;; 25) echo kDownloadMetadataSignatureVerificationError;;
  26) echo kDownloadMetadataSignatureMismatch;; 27) echo kDownloadOperationHashVerificationError;;
  28) echo kDownloadOperationExecutionError;; 29) echo kDownloadOperationHashMismatch;;
  30) echo kOmahaRequestEmptyResponseError;; 31) echo kOmahaRequestXMLParseError;; 32) echo kDownloadInvalidMetadataSize;;
  33) echo kDownloadInvalidMetadataSignature;; 34) echo kOmahaResponseInvalid;; 35) echo kOmahaUpdateIgnoredPerPolicy;;
  36) echo kOmahaUpdateDeferredPerPolicy;; 37) echo kOmahaErrorInHTTPResponse;; 38) echo kDownloadOperationHashMissingError;;
  39) echo kDownloadMetadataSignatureMissingError;; 40) echo kOmahaUpdateDeferredForBackoff;;
  41) echo kPostinstallPowerwashError;; 42) echo kUpdateCanceledByChannelChange;; 43) echo kPostinstallFirmwareRONotUpdatable;;
  44) echo kUnsupportedMajorPayloadVersion;; 45) echo kUnsupportedMinorPayloadVersion;; 46) echo kOmahaRequestXMLHasEntityDecl;;
  47) echo kFilesystemVerifierError;; 48) echo kUserCanceled;; 49) echo kNonCriticalUpdateInOOBE;;
  50) echo kOmahaUpdateIgnoredOverCellular;; 51) echo kPayloadTimestampError;; 52) echo kUpdatedButNotActive;;
  53) echo kNoUpdate;; 54) echo kRollbackNotPossible;; 55) echo kFirstActiveOmahaPingSentPersistenceError;;
  56) echo kVerityCalculationError;; 57) echo kInternalLibCurlError;; 58) echo kUnresolvedHostError;;
  59) echo kUnresolvedHostRecovered;; 60) echo kNotEnoughSpace;; 61) echo kDeviceCorrupted;;
  62) echo kPackageExcludedFromUpdate;; 63) echo kPostInstallMountError;; 64) echo kOverlayfsenabledError;;
  65) echo kUpdateProcessing;; *) echo "unknown($1)";;
esac; }
# android.os.UpdateEngine.UpdateStatusConstants (AOSP frameworks/base/core/java/android/os/UpdateEngine.java)
ue_status(){ case "$1" in
  0) echo IDLE;; 1) echo CHECKING_FOR_UPDATE;; 2) echo UPDATE_AVAILABLE;; 3) echo DOWNLOADING;; 4) echo VERIFYING;;
  5) echo FINALIZING;; 6) echo UPDATED_NEED_REBOOT;; 7) echo REPORTING_ERROR_EVENT;; 8) echo ATTEMPTING_ROLLBACK;;
  9) echo DISABLED;; 10) echo NEED_PERMISSION_TO_UPDATE;; 11) echo CLEANUP_PREVIOUS_UPDATE;; *) echo "unknown($1)";;
esac; }

fk_adb_target
fk_init_out install_monitor.sh
LOGF="$OUT/logcat_update.txt"; POLL="$OUT/poll.txt"; EV="$OUT/events.tsv"
: > "$LOGF"; : > "$POLL"; printf 'time\tevent\tdetail\n' > "$EV"
ev(){ printf '%s\t%s\t%s\n' "$(date +%H:%M:%S)" "$1" "$2" >> "$EV"; echo ">>> $1: $2" >&2; }

UE_SVC=$(fk_sh1 'dumpsys -l' | grep -i -E 'update_engine|UpdateEngine' | head -1 | tr -d ' \n' || true)
fk_log "update_engine dumpsys service: ${UE_SVC:-<none registered>}"
TAGS="update_engine UpdateManager UpdateService PrepareUpdateService BSPSelect UpdateReceiver SystemUpdaterSample update_verifier"
LCARGS=(logcat -v time); [ "$NEWONLY" = "1" ] && LCARGS+=(-T 1)
LCARGS+=(-s); for t in $TAGS; do LCARGS+=("$t"); done

( "${ADB[@]}" "${LCARGS[@]}" </dev/null 2>&1 | fk_redact >> "$LOGF" ) &
LC_PID=$!
cleanup(){
  local rc=$?
  pkill -P "$LC_PID" 2>/dev/null || true; kill "$LC_PID" 2>/dev/null || true
  fk_manifest "adb ${LCARGS[*]}" 0 logcat_update.txt
  fk_manifest "poll: dumpsys ${UE_SVC:-<none>}; getprop | grep -E 'ota|update_engine|slot' (every ${INTERVAL}s)" 0 poll.txt
  fk_manifest "decoded events" 0 events.tsv
  fk_log "stopped; output $OUT"
  exit "$rc"
}
trap cleanup EXIT
trap 'exit 130' INT TERM

fk_log "monitoring (Ctrl-C to stop). Start the install from the radio UI now."
SEEN=0; NEED_REBOOT=0; BSP57=0
while true; do
  {
    echo "===== $(date -u +%FT%TZ)"
    if [ -n "$UE_SVC" ]; then fk_sh1 "dumpsys $UE_SVC"; fi
    fk_sh1 "getprop | grep -E 'ota|update_engine|slot'"
  } >> "$POLL"
  total=$(wc -l < "$LOGF" | tr -d ' ')
  if [ "$total" -gt "$SEEN" ]; then
    sed -n "$((SEEN+1)),${total}p" "$LOGF" | while IFS= read -r L; do
      echo "$L"
      if [[ "$L" =~ onStatusUpdate\ invoked,\ status=([0-9]+) ]]; then
        s=${BASH_REMATCH[1]}; ev status "$s $(ue_status "$s")"
      fi
      if [[ "$L" =~ onPayloadApplicationComplete\ invoked,\ errorCode=([0-9]+) ]]; then
        c=${BASH_REMATCH[1]}; ev payload_complete "errorCode=$c $(ue_err "$c") (57 from UpdateManager after a BSP line = app BSP_SELECT guard, not update_engine)"
      fi
      if [[ "$L" =~ BSP\ .*is\ detected\ from\ ota\ package\ but ]]; then ev BSP_ERROR_57 "UpdateManager BSP_SELECT guard: ${L##*: }"; fi
      if [[ "$L" =~ PrepareUpdateService\ failed,\ result\ code\ is\ ([0-9-]+) ]]; then ev prepare_failed "result=${BASH_REMATCH[1]}"; fi
      if [[ "$L" =~ (ErrorCode::k[A-Za-z]+) ]]; then ev update_engine_code "${BASH_REMATCH[1]}"; fi
      if [[ "$L" =~ UPDATED_NEED_REBOOT|waiting\ to\ reboot ]]; then ev need_reboot "${L##*: }"; fi
      if [[ "$L" =~ verification\ failed|Public\ key\ verification ]]; then ev verify_fail "${L##*: }"; fi
    done
    SEEN=$total
  fi
  if grep -q -E 'status=6([^0-9]|$)|UPDATED_NEED_REBOOT|waiting to reboot' "$LOGF" 2>/dev/null && [ "$NEED_REBOOT" = "0" ]; then
    NEED_REBOOT=1
    cat >&2 <<R

=== UPDATED_NEED_REBOOT detected. This script does NOT reboot. When ready (owner action):
      adb -s $SERIAL reboot
    then: tools/field/post_install_verify.sh <ip>     (expected slot _a)
R
  fi
  if grep -q 'is detected from ota package but' "$LOGF" 2>/dev/null && [ "$BSP57" = "0" ]; then
    BSP57=1; echo "=== BSP guard error 57: payload BSP_SELECT does not match device BSP (no applyPayload)." >&2
  fi
  kill -0 "$LC_PID" 2>/dev/null || { fk_log "logcat stream ended (adb disconnected?)"; exit 1; }
  sleep "$INTERVAL"
done
