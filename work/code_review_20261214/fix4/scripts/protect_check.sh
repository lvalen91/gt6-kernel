#!/bin/bash
# usage: protect_check.sh "<start time>"   (run in the VM)
# Find new files in the protected dirs, new commits and stash entries.
T0=$1
date
echo "== files newer than $T0 in the working copy (without .git)"
find ~/kernel/trees/ack-6.18 -path ~/kernel/trees/ack-6.18/.git -prune -o -type f -newermt "$T0" -print | wc -l
echo "== files newer than $T0 in ~/kernel/build-ack618-*"
find ~/kernel/build-ack618-* -newermt "$T0" | wc -l
echo "== files newer in the other review dirs (not fix4, build-fix4, fix4-harness)"
for d in ~/kernel/review/*; do case $d in */fix4|*/build-fix4|*/fix4-harness) continue;; esac; echo "$(find "$d" -newermt "$T0" | wc -l) $d"; done
echo "== HEAD of the repository and of each worktree"
git -C ~/kernel/trees/ack-6.18 worktree list
echo "== loose or pack files in .git/objects newer than $T0"
find ~/kernel/trees/ack-6.18/.git/objects -type f -newermt "$T0" | wc -l
find ~/kernel/trees/ack-6.18/.git/objects -type f -newermt "$T0" | head -5
echo "== stash entries"
git -C ~/kernel/trees/ack-6.18 stash list | wc -l
echo "== reflog entries of HEAD newer than $T0"
git -C ~/kernel/trees/ack-6.18 reflog --since="$T0" | wc -l
echo "== status lines of the working copy"
git -C ~/kernel/trees/ack-6.18 status --short | wc -l
