#!/usr/bin/env bash
# SPDX-License-Identifier: GPL-2.0-only
#
# Independent GPT parse with util-linux (sfdisk, fdisk) on sparse disk image
# files of the exact LUN size. Runs on a Linux host. It touches no device.
#
# Usage: sfdisk_check.sh <images dir> <base dir> <out dir>
#   <images dir>: boot/gpt_layout/images (lun0/lun4 primary and backup)
#   <base dir>:   folder with lun0/gpt_main0.bin and lun4/gpt_main4.bin
#   <out dir>:    folder for the outputs (json, verify, fdisk -x text)
set -euo pipefail

IMG="$1"
BASE="$2"
OUT="$3"
SS=4096
mkdir -p "$OUT"
WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT

{
	echo "host: $(uname -sr)"
	sfdisk --version
	fdisk --version
} > "$OUT/tools.log"

# lun:total_lbas (total = primary header alt_lba + 1, V9 claim 9a; LUN4 V4 row 32)
for spec in 0:30054400 4:1048576; do
	lun=${spec%%:*}
	total=${spec##*:}
	for form in new orig; do
		disk="$WORK/lun${lun}_${form}.img"
		truncate -s $((total * SS)) "$disk"
		if [ "$form" = new ]; then
			prim="$IMG/lun${lun}_gpt_primary.bin"
			back="$IMG/lun${lun}_gpt_backup.bin"
		else
			prim="$BASE/lun${lun}/gpt_main${lun}.bin"
			back="$IMG/lun${lun}_gpt_backup_orig.bin"
		fi
		dd if="$prim" of="$disk" bs=$SS seek=0 conv=notrunc status=none
		dd if="$back" of="$disk" bs=$SS seek=$((total - 5)) conv=notrunc status=none
		stat -c '%n %s bytes' "$disk" > "$OUT/lun${lun}_${form}_image.log"
		sfdisk --sector-size $SS --json "$disk" > "$OUT/lun${lun}_${form}.json" 2> "$OUT/lun${lun}_${form}_json.stderr" || echo "sfdisk --json exit $?" >> "$OUT/lun${lun}_${form}_json.stderr"
		set +e
		sfdisk --sector-size $SS --verify "$disk" > "$OUT/lun${lun}_${form}_verify.log" 2>&1
		echo "exit $?" >> "$OUT/lun${lun}_${form}_verify.log"
		fdisk -b $SS -l -x "$disk" > "$OUT/lun${lun}_${form}_fdisk_x.log" 2>&1
		echo "exit $?" >> "$OUT/lun${lun}_${form}_fdisk_x.log"
		set -e
	done
done
echo "done" > "$OUT/done.log"
