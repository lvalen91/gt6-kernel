#!/bin/bash
# usage: eq.sh <fixwork dir> <build worktree>
# Apply the 10 project patches (proj/) on a clean HEAD worktree (clean/).
# Compare each project source with the patched tree. No commit.
F=$1; BT=$2
BASE=58e1a36bc54cdd07a88ad6196c92340ba2797a9f
cd "$F" || exit 1
rm -rf proj; mkdir proj; tar -C proj -xf proj.tar
sha256sum proj.tar
git -C ~/kernel/trees/ack-6.18 worktree add --detach "$F/clean" $BASE 2>&1 | tail -1
cd "$F/clean" || exit 1
fail=0
for p in 0001 0002 0003 soc_camera/0004 soc_camera/0005 soc_camera/0006 0007 0008 0009 0010; do
	f=$(ls "$F"/proj/$p-*.patch)
	if git apply --check "$f" && git apply "$f"; then echo "APPLIED $p $(sha256sum < "$f" | cut -c1-64)"; else echo "FAILED $p"; fail=1; fi
done
echo "commits after base: $(git rev-list --count $BASE..HEAD)"
echo "changed or new paths: $(git status --short --untracked-files=all | wc -l)"
n=0; d=0
for f in $(git status --short --untracked-files=all | awk '{print $2}'); do
	n=$((n+1)); cmp -s "$f" "$BT/$f" || { echo "DIFFERENT-FROM-BUILD-TREE $f"; d=$((d+1)); }
done
echo "PATHS=$n DIFFERENT_FROM_BUILD_TREE=$d"
[ $d -eq 0 ] || fail=1
cd "$F/proj" || exit 1
n=0; d=0
for f in $(find . -type f \( -name '*.c' -o -name '*.h' -o -name '*.yaml' -o -name '*.dts' -o -name '*.dtsi' \) | sort); do
	t=$F/clean/${f#./}; n=$((n+1))
	if [ -f "$t" ]; then
		if cmp -s "$t" "$f"; then echo "SAME $f"; else echo "DIFF $f"; d=$((d+1)); fi
	else echo "MISSING-IN-TREE $f"; d=$((d+1)); fi
done
echo "FILES=$n DIFFERENT=$d"
[ $d -eq 0 ] || fail=1
for dir in drivers/gpu/drm/bridge drivers/input/misc drivers/media/i2c; do
	for k in Kconfig Makefile; do
		a=$(git -C "$F/clean" diff $BASE -- $dir/$k | grep '^+' | grep -v '^+++' | sed 's/^+//' | grep -v '^$')
		b=$(grep -v '^$' "$F/proj/$dir/$k.fragment")
		if [ "$a" = "$b" ]; then echo "SAME $dir/$k.fragment"; else echo "DIFF $dir/$k.fragment"; fail=1; fi
	done
done
echo "RESULT fail=$fail"
exit $fail
