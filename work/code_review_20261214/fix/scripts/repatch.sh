#!/bin/bash
# Regenerate patches 0002 and 0003 from the commits in ~/kernel/review/fix (no change to the worktree).
set -e
W=~/kernel/review/fix; F=~/kernel/review/fix-harness/fixwork; P=$F/orig; OUT=$F/out
cd $W
rm -rf $OUT; mkdir -p $OUT/soc_camera
for p in 0001 0002 0003 soc_camera/0004 soc_camera/0005 soc_camera/0006 0007 0008 0009 0010; do
  o=$(ls $P/$p-*.patch); n=$OUT/${o#$P/}
  subj=$(sed -n 's/^Subject: \[PATCH[^]]*\] //p' $o | head -1)
  c=$(git log --format=%H --fixed-strings --grep="$subj" 58e1a36bc..HEAD | head -1)
  case $p in
  0002|0003)
    git format-patch -1 --stdout --no-signature $c > /tmp/fp.$$
    python3 - "$o" /tmp/fp.$$ "$n" <<'PY'
import sys
o=open(sys.argv[1]).read(); f=open(sys.argv[2]).read()
fl=f.split("\n",1)
assert fl[0].startswith("From ")
f=o.split("\n",1)[0]+"\n"+fl[1]
i=f.index("\ndiff --git")
f="\n".join(l for l in f[:i].split("\n") if not l.startswith(" create mode "))+f[i:]
t=o[o.rindex("\n-- \n")+1:]
f=f.rstrip("\n")+"\n"+t
open(sys.argv[3],"w").write(f)
PY
    rm -f /tmp/fp.$$; echo "REGEN $p from $c";;
  *) cp $o $n; echo "KEEP $p ($c)";;
  esac
done
for p in 0002 0003; do f=$(ls $P/$p-*.patch); echo "== header diff $p"; diff <(sed -n "1,/^diff --git/p" $f) <(sed -n "1,/^diff --git/p" $OUT/${f#$P/}) || true; diff <(tail -4 $f) <(tail -4 $OUT/${f#$P/}) && echo trailer-equal; done
