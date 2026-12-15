#!/bin/bash
# Make patches 0002 and 0003 again without a commit.
# usage: gen.sh <old|new>   old = method check (old sources, old headers); new = new sources and new headers
# Method: worktree at HEAD; the index holds the tree before each patch (git add, no commit);
# git apply of the old patch, then copy of the new source; git diff (work tree against index) gives the body.
set -e
MODE=$1
F=~/kernel/review/fix2-harness/fixwork; P=$F/orig; N=$F/new; OUT=$F/out_$MODE; G=$F/gen
BASE=58e1a36bc54cdd07a88ad6196c92340ba2797a9f
git -C ~/kernel/trees/ack-6.18 worktree remove --force $G 2>/dev/null || true
git -C ~/kernel/trees/ack-6.18 worktree add --detach $G $BASE >/dev/null 2>&1
cd $G
rm -rf $OUT; mkdir -p $OUT/soc_camera
for p in 0001 0002 0003 soc_camera/0004 soc_camera/0005 soc_camera/0006 0007 0008 0009 0010; do
  o=$(ls $P/$p-*.patch); n=$OUT/${o#$P/}
  git apply --check $o; git apply $o
  case $p in
  0002|0003)
    if [ $MODE = new ]; then
      [ $p = 0002 ] && cp $N/zxw-io.c drivers/input/misc/zxw-io.c
      [ $p = 0003 ] && cp $N/lt8918.c drivers/media/i2c/lt8918.c
      cat $N/hdr$p.txt > $n
    else
      python3 -c "import sys; s=open(sys.argv[1]).read(); sys.stdout.write(s[:s.index('\n---\n')+5])" $o > $n
    fi
    git add -N .
    git diff --stat=72 --summary | grep -v "^ create mode " >> $n
    echo >> $n
    git diff >> $n
    python3 -c "import sys; s=open(sys.argv[1]).read(); sys.stdout.write(s[s.rindex('\n-- \n')+1:])" $o >> $n
    echo "REGEN $p";;
  *) cp $o $n; echo "KEEP $p";;
  esac
  git add -A .
done
echo "commits after BASE: $(git rev-list --count $BASE..HEAD); HEAD $(git rev-parse HEAD)"
cd $F; for f in $(cd $OUT && find . -name "*.patch" | sort); do cmp -s $OUT/$f $P/$f && echo "EQUALS-OLD $f" || echo "DIFFERS-FROM-OLD $f"; done
sha256sum $OUT/*.patch $OUT/soc_camera/*.patch
