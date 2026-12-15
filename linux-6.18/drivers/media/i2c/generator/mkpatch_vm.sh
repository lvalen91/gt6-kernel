#!/bin/bash
# Make the patch 0003 (camera input files only) without a commit.
# Run this script in the Lima VM gt6-dev.
#
# usage: mkpatch_vm.sh <review worktree> <old patch> <src dir> <out patch>
#
# <review worktree>: a git worktree below ~/kernel/review/. The paths of the
#   patch 0003 must be in the HEAD state (no changes, no new files).
# <old patch>: the current patch 0003. The script applies it with git apply.
#   The script copies the header (From, Date, Subject, message, trailers,
#   "---") and the end lines (git version) from this file.
# <src dir>: a copy of the project dir linux-6.18/. The script copies
#   pr2000.c, lt8918.c and the two binding files from it into the worktree.
# <out patch>: the new patch.
# Kconfig, Makefile and gt6-camera-inputs.dtsi come from the old patch. The
# project .dtsi file holds the state after the patch soc_camera/0006.
# The script uses a temporary git index. It does not change the index of the
# worktree. It does not make a commit.
# The script does not write into ~/kernel/trees/ack-6.18.
set -euo pipefail
[ $# -eq 4 ] || { sed -n '5p' "$0"; exit 2; }
T=$(cd "$1" && pwd -P); OLD=$2; SRC=$(cd "$3" && pwd); OUT=$4
case $T in
"$HOME"/kernel/review/*) ;;
*) echo "refused worktree (not below ~/kernel/review/): $T" >&2; exit 2;;
esac
B=Documentation/devicetree/bindings/media/i2c
NEW="drivers/media/i2c/pr2000.c drivers/media/i2c/lt8918.c $B/techpoint,pr2000.yaml $B/lontium,lt8918.yaml arch/arm64/boot/dts/qcom/gt6-camera-inputs.dtsi"
MOD="drivers/media/i2c/Kconfig drivers/media/i2c/Makefile"
cd "$T"
# shellcheck disable=SC2086 # The lists are words.
if [ -n "$(git status --short -- $MOD $NEW)" ]; then
	echo "refused: the paths of the patch 0003 are not in the HEAD state" >&2
	exit 2
fi
git apply "$OLD"
for f in drivers/media/i2c/pr2000.c drivers/media/i2c/lt8918.c "$B/techpoint,pr2000.yaml" "$B/lontium,lt8918.yaml"; do
	cp "$SRC/$f" "$T/$f"
done
X=$(mktemp -d)
trap 'rm -rf "$X"' EXIT
export GIT_INDEX_FILE=$X/index
git read-tree HEAD
# shellcheck disable=SC2086 # The lists are words.
git add -N $NEW
{
	python3 -I -c "import sys; s=open(sys.argv[1]).read(); sys.stdout.write(s[:s.index('\n---\n')+5])" "$OLD"
	# shellcheck disable=SC2086 # The lists are words.
	git diff --stat=72 HEAD -- $MOD $NEW
	echo
	# shellcheck disable=SC2086 # The lists are words.
	git diff HEAD -- $MOD $NEW
	python3 -I -c "import sys; s=open(sys.argv[1]).read(); sys.stdout.write(s[s.rindex('\n-- \n')+1:])" "$OLD"
} > "$OUT"
# Do the apply check against a second temporary index that holds HEAD.
export GIT_INDEX_FILE=$X/index_check
git read-tree HEAD
rc=0
git apply --check --cached "$OUT" && echo APPLY_CHECK_OK || rc=1
echo "patch: $OUT"
exit $rc
