#!/bin/bash
# Round 8 (macpro): the diff bodies of F0006 (row S2), F0007 (row S8) and F0008 (row S7) of
# work/fuse_audit_20261227/removal_list.tsv, made in a clean ACK worktree with F0001-F0004.
# No commit: each body is the diff of the file before and after the edit.
set -euo pipefail
T=~/gt6-gki-study/ack
S=/mnt/ram/gt6_r8
W=$S/wtf
git -C "$T" worktree add --detach "$W" 58e1a36bc54cdd07a88ad6196c92340ba2797a9f
cd "$W"
for p in "$S"/patches/F000[1-4]-*.patch; do
	git apply --check "$p"
	git apply "$p"
	echo "APPLY OK wtf $(basename "$p") $(sha256sum "$p" | cut -c1-16)"
done
mkdir -p "$S/fbody"
body() { # $1 row, $2 file, $3 patch number
	rm -rf "$S/fbody/$3"
	mkdir -p "$S/fbody/$3/a/$(dirname "$2")" "$S/fbody/$3/b/$(dirname "$2")"
	cp "$2" "$S/fbody/$3/a/$2"
	python3 -I "$S/f_edit.py" "$W" "$1"
	cp "$2" "$S/fbody/$3/b/$2"
	(cd "$S/fbody/$3" && { git diff --no-index --no-prefix --abbrev=12 "a/$2" "b/$2" || true; }) > "$S/fbody/$3.body"
	(cd "$S/fbody/$3" && { git diff --no-index --no-prefix --stat=80 "a/$2" "b/$2" || true; })
	echo "$3 body sha256 $(sha256sum "$S/fbody/$3.body" | cut -c1-16)"
}
body S2 drivers/gpu/drm/msm/adreno/a6xx_gpu.c F0006
body S8 drivers/scsi/scsi_ioctl.c F0007
body S7 fs/debugfs/file.c F0008
cat "$S"/fbody/F0006.body "$S"/fbody/F0007.body "$S"/fbody/F0008.body
echo "m2 done rc=0"
