#!/usr/bin/env bash
# Build the mainline RAM recovery boot images natively in the gt6-dev VM (arm64, LLVM=1), offline.
#   build_recovery.sh            env KVER (default 7.3.8)
# Inputs : $GT6_SHARE/src/kernel/{linux-$KVER.tar.xz,want.sha,*.apk}  tools/mainline_recovery/{userland.lock,*.dts,*.config,init,www}
# Trees  : ~/kernel/trees (VM disk)        Outputs: $GT6_SHARE/out/gt6na-recovery-$KVER/
set -euo pipefail
umask 022   # macpro umask; Ubuntu default 002 gives 0775 initramfs dirs
HERE=$(cd "$(dirname "$0")" && pwd)
REPO_ROOT=${REPO_ROOT:-$(cd "$HERE/../.." && pwd)}; GT6=${GT6:-$REPO_ROOT}; GT6_SHARE=${GT6_SHARE:-/Volumes/stuff/virtual-machines/gt6-dev-share}
export KVER=${KVER:-7.3.8}
export KSRC_CACHE=$GT6_SHARE/src/kernel KTREES=$HOME/kernel/trees KSCRATCH=/var/tmp/gt6-kernel-scratch
export KOUT=$GT6_SHARE/out/gt6na-recovery-$KVER KOFFLINE=1
export STOCK=${STOCK:-$GT6/firmware/update13-2/img/boot.img}
bash "$HERE/../mainline_recovery/build.sh"
REF=$GT6_SHARE/ref/kernel_out/SHA256SUMS
if [ -f "$REF" ]; then
  echo "== vs macpro build ($REF)"
  join -j 2 <(sort -k2 "$REF") <(sort -k2 "$KOUT/SHA256SUMS") | awk '{print $1 "\t" ($2==$3?"IDENTICAL":"DIFFERENT")}'
fi
