#!/bin/bash
# Make the patch 0003 in a review worktree in the VM and run checkpatch.
#
# usage: patch_check.sh <VM worktree> <VM work dir> [log suffix]
#
# <VM worktree>, <VM work dir>: paths in the Lima VM gt6-dev, relative to the
#   VM home dir. Each path must be a sub dir of kernel/review/.
#   The script refuses kernel/review/, the paths with //, /./, .. or
#   build-ack618-, and a /. end.
#   The worktree must be a git worktree of the ACK tree. The paths of the
#   patch 0003 must be in the HEAD state.
# The script copies the project sources into <VM work dir>/src. It writes the
# new patch and the checkpatch log into <VM work dir>.
# The script does not change the project patch. Copy the new patch by hand.
# The script does not write into ~/kernel/trees/ack-6.18.
set -euo pipefail
G=$(cd "$(dirname "$0")" && pwd)
L=$(cd "$G/../../../.." && pwd)
[ $# -ge 2 ] || { sed -n '4p' "$0"; exit 2; }
W=$1; D=$2; SFX=${3:-run}
# Examine the VM paths before the script writes a file or calls limactl.
for p in "$W" "$D"; do
	case $p in
	*..*|*build-ack618-*|kernel/trees/*) echo "refused path: $p" >&2; exit 2;;
	# The line above refuses each path with .. or build-ack618-, also below
	# kernel/review/.
	# Refuse the review root and the paths with //, /./ or a /. end.
	kernel/review/|*//*|*/./*|*/.)
		echo "refused path (not a sub dir of kernel/review/): $p" >&2; exit 2;;
	kernel/review/*) ;;
	*) echo "refused path (not below kernel/review/): $p" >&2; exit 2;;
	esac
done
P=0003-media-i2c-add-pr2000-and-lt8918.patch
X=$(mktemp -d)
trap 'rm -rf "$X"' EXIT
COPYFILE_DISABLE=1 tar -C "$L" -cf "$X/src.tar" "$P" drivers/media/i2c/pr2000.c \
	drivers/media/i2c/lt8918.c Documentation/devicetree/bindings/media/i2c
cp "$G/mkpatch_vm.sh" "$X/"
# shellcheck disable=SC2016 # The VM shell expands the variables.
limactl shell gt6-dev -- bash -lc 'mkdir -p "$HOME/$1/src"' mk "$D"
limactl copy "$X/src.tar" "$X/mkpatch_vm.sh" "gt6-dev:$D/"
# shellcheck disable=SC2016 # The VM shell expands the variables.
limactl shell gt6-dev -- bash -lc '
W=$HOME/$1; D=$HOME/$2; P=$3; SFX=$4
set -e
tar -C "$D/src" -xf "$D/src.tar"
bash "$D/mkpatch_vm.sh" "$W" "$D/src/$P" "$D/src" "$D/$P"
set +e
cd "$W" && scripts/checkpatch.pl --strict "$D/$P" > "$D/cam_checkpatch_$SFX.log" 2>&1
echo "checkpatch_exit=$?"
grep -A3 "^WARNING\|^ERROR\|^CHECK" "$D/cam_checkpatch_$SFX.log"
tail -3 "$D/cam_checkpatch_$SFX.log"' pc "$W" "$D" "$P" "$SFX"
