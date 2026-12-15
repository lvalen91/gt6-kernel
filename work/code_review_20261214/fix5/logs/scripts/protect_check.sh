#!/bin/bash
# usage: protect_check.sh "<start time>"   (run in the VM)
# Find new files in the protected dirs, new commits and stash entries.
T0=$1
date
echo "== files newer than $T0 in the working copy (without .git)"
find ~/kernel/trees/ack-6.18 -path ~/kernel/trees/ack-6.18/.git -prune -o -type f -newermt "$T0" -print | wc -l
echo "== files newer than $T0 in ~/kernel/build-ack618-*"
find ~/kernel/build-ack618-* -newermt "$T0" | wc -l
echo "== entries of ~/kernel/review and new files in the dirs that are not fix5*, build-fix5"
ls ~/kernel/review
for d in ~/kernel/review/*; do case $d in */fix5|*/fix5-*|*/build-fix5) continue;; esac; echo "$(find "$d" -newermt "$T0" | wc -l) $d"; done
echo "== HEAD of the repository and of each worktree"
git -C ~/kernel/trees/ack-6.18 worktree list
echo "== loose or pack files in .git/objects newer than $T0"
find ~/kernel/trees/ack-6.18/.git/objects -type f -newermt "$T0" | wc -l
find ~/kernel/trees/ack-6.18/.git/objects -type f -newermt "$T0" | head -5
echo "== stash entries"
git -C ~/kernel/trees/ack-6.18 stash list | wc -l
echo "== reflog entries of HEAD newer than $T0"
git -C ~/kernel/trees/ack-6.18 reflog --since="$T0" | wc -l
echo "== reflog entries of each fix5 worktree (the worktree add entry is 1)"
for w in fix5 fix5-gen fix5-clean; do echo "$w: $(git -C ~/kernel/review/$w reflog | wc -l) entries; commits after base: $(git -C ~/kernel/review/$w rev-list --count 58e1a36bc54cdd07a88ad6196c92340ba2797a9f..HEAD); staged paths: $(git -C ~/kernel/review/$w diff --cached --name-only | wc -l)"; done
echo "== status lines of the working copy"
git -C ~/kernel/trees/ack-6.18 status --short | wc -l
