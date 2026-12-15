#!/bin/bash
# usage: eq.sh <harness dir> <clean worktree> <build worktree>   (run in the VM)
# Apply the 10 patches on the two HEAD worktrees with git apply (no commit).
# Then compare each project source with the patched clean tree.
H=$1; C=$2; W=$3
fail=0
for t in "$C" "$W"; do
	echo "== git status lines before the apply in $t: $(git -C "$t" status --short | wc -l); HEAD $(git -C "$t" rev-parse HEAD)"
	bash "$H/apply10.sh" "$t" "$H/new" || fail=1
done
echo "== changed or new paths of the clean tree against the build tree"
n=0; d=0
while read -r f; do n=$((n+1)); cmp -s "$C/$f" "$W/$f" || { d=$((d+1)); echo "DIFFERENT $f"; }; done < <(cd "$C" && git status --short --untracked-files=all | cut -c4-)
echo "PATHS=$n DIFFERENT_FROM_BUILD_TREE=$d"; [ $d -eq 0 ] || fail=1
echo "== each project source (proj/) against the patched clean tree"
n=0; d=0
while read -r f; do
	n=$((n+1))
	if cmp -s "$H/proj/$f" "$C/$f"; then echo "SAME $f"; else d=$((d+1)); echo "DIFFERENT $f"; fi
done < <(cd "$H/proj" && find . -type f \( -name '*.c' -o -name '*.h' -o -name '*.yaml' -o -name '*.dts' -o -name '*.dtsi' \) | sort)
echo "FILES=$n DIFFERENT=$d"; [ $d -eq 0 ] || fail=1
echo "== files of proj/ that the check above does not compare"
(cd "$H/proj" && find . -type f ! \( -name '*.c' -o -name '*.h' -o -name '*.yaml' -o -name '*.dts' -o -name '*.dtsi' \) | sort | sed 's|/[^/]*$||' | sort | uniq -c)
echo "== Kconfig and Makefile fragments: each fragment must be a block of lines in the patched file"
while read -r f; do
	t=$C/$(dirname "$f")/$(basename "$f" .fragment)
	if python3 -I -c 'import sys
frag = open(sys.argv[1]).read().strip("\n"); full = open(sys.argv[2]).read()
blocks = [b for b in frag.split("\n\nconfig ")] if "config " in frag else frag.split("\n")
blocks = [b if i == 0 or "config " not in frag else "config " + b for i, b in enumerate(blocks)]
sys.exit(0 if all(("\n" + b + "\n") in ("\n" + full) for b in blocks) else 1)' "$H/proj/$f" "$t"; then echo "SAME $f"; else echo "DIFFERENT $f"; fail=1; fi
done < <(cd "$H/proj" && find . -name '*.fragment' -path './drivers/*' | sort)
echo "commits after base (clean): $(git -C "$C" rev-list --count 58e1a36bc54cdd07a88ad6196c92340ba2797a9f..HEAD)"
echo "RESULT fail=$fail"
exit $fail
