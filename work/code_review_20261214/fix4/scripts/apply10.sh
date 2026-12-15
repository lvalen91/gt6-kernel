#!/bin/bash
# usage: apply10.sh <worktree> <dir with the 10 patches>
# Apply the 10 patches in order with git apply. No commit.
BASE=58e1a36bc54cdd07a88ad6196c92340ba2797a9f
cd "$1" || exit 1
fail=0
for p in 0001 0002 0003 soc_camera/0004 soc_camera/0005 soc_camera/0006 0007 0008 0009 0010; do
	f=$(ls "$2"/$p-*.patch)
	if git apply --check "$f" && git apply "$f"; then echo "APPLIED $p $(sha256sum < "$f" | cut -c1-64)"; else echo "FAILED $p"; fail=1; fi
done
echo "commits after base: $(git rev-list --count $BASE..HEAD)"
echo "changed or new paths: $(git status --short --untracked-files=all | wc -l)"
exit $fail
