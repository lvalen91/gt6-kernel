#!/bin/bash
# Round 7 (macpro): remove the two worktrees (no commit was made: HEAD stays 58e1a36bc).
# The build and out dirs stay in /mnt/ram/gt6_r7 for the verifier.
set -uo pipefail
T=~/gt6-gki-study/ack
S=/mnt/ram/gt6_r7
for v in 7a 7b; do
	W=$S/wt$v
	echo "wt$v HEAD $(git -C "$W" rev-parse HEAD), changed or new files $(git -C "$W" status --porcelain | wc -l)"
	git -C "$T" worktree remove --force "$W"
	echo "git worktree remove --force wt$v rc=$?"
done
git -C "$T" worktree list
echo "clone HEAD $(git -C "$T" rev-parse HEAD), status lines $(git -C "$T" status --porcelain | wc -l)"
du -sh "$S"
ls "$S"
echo "m11 done"
