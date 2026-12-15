#!/bin/bash
# V2: apply the 10 project patches on the clean worktree verify4, then compare.
set -u
IN=~/kernel/review/build-verify4/in; W=~/kernel/review/verify4
cd $IN && rm -rf linux-6.18 && tar xf proj.tar
cd $W
echo "status lines before apply: $(git status --short | wc -l)"
echo "== sha256 of the patches"
sha256sum $IN/linux-6.18/*.patch $IN/linux-6.18/soc_camera/*.patch $IN/old0003.patch | sed "s#$IN/##"
for p in 0001 0002 0003 soc_camera/0004 soc_camera/0005 soc_camera/0006 0007 0008 0009 0010; do
  f=$(ls $IN/linux-6.18/$p-*.patch)
  git apply --check "$f"; c=$?
  git apply "$f"; a=$?
  echo "PATCH $p check_exit=$c apply_exit=$a"
done
echo "commits after base: $(git rev-list --count 58e1a36bc54cdd07a88ad6196c92340ba2797a9f..HEAD)"
echo "staged index entries: $(git diff --cached --name-only | wc -l)"
echo "status lines after apply: $(git status --short | wc -l)"
echo "== compare each linux-6.18 source file with the tree"
cd $IN/linux-6.18
n=0; d=0
for f in $(find . -type f \( -name '*.c' -o -name '*.h' -o -name '*.yaml' -o -name '*.dts' -o -name '*.dtsi' \) -not -path './drivers/media/i2c/generator/*' | sort); do
  n=$((n+1))
  if cmp -s "$f" "$W/$f"; then echo "SAME $f"; else echo "DIFFERENT $f"; d=$((d+1)); fi
done
echo "files=$n different=$d"
echo "== fragments: each Kconfig/Makefile fragment block must be in the tree file"
for fr in $(find . -name 'Kconfig.fragment' -o -name 'Makefile.fragment' | sort); do
  tgt=$W/$(dirname $fr)/$(basename $fr .fragment)
  python3 -I -c "import sys; a=open(sys.argv[1]).read().strip('\n'); b=open(sys.argv[2]).read(); print(('IN-TREE ' if a in b else 'NOT-IN-TREE ')+sys.argv[1])" "$fr" "$tgt"
done
echo "== gt6 config fragments in the tree (not in a patch?)"
for f in arch/arm64/configs/gt6_minimal.fragment arch/arm64/configs/gt6_camera.fragment; do [ -f $W/$f ] && (cmp -s $f $W/$f && echo "SAME $f" || echo "DIFFERENT $f") || echo "NOT IN TREE $f"; done
