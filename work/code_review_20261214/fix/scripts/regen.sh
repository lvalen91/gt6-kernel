#!/bin/bash
# Rebuild the commit chain in ~/kernel/review/fix and regenerate patches 0002 and 0003.
set -e
export GIT_COMMITTER_NAME="GT6 Port Maintainer" GIT_COMMITTER_EMAIL=gt6-port@example.org
W=~/kernel/review/fix; P=~/kernel/review/fix-in/orig; N=~/kernel/review/fix-in/new; OUT=~/kernel/review/fix-in/out
BASE=58e1a36bc54cdd07a88ad6196c92340ba2797a9f
cd $W
git am --abort 2>/dev/null || true
git checkout -q --detach $BASE
git clean -fdq
rm -rf $OUT; mkdir -p $OUT/soc_camera
amend() { # $1 = msg addition file; inserts it before the Signed-off-by line
  git log -1 --format=%B > /tmp/fixmsg.$$
  python3 - "$1" /tmp/fixmsg.$$ <<'PY'
import sys
add=open(sys.argv[1]).read(); m=open(sys.argv[2]).read()
i=m.index("Signed-off-by:")
open(sys.argv[2],"w").write(m[:i]+add+m[i:])
PY
  git commit -q -a --amend -F /tmp/fixmsg.$$; rm -f /tmp/fixmsg.$$
}
regen() { # $1 = original patch
  o=$1; n=$OUT/${o#$P/}
  git format-patch -1 --stdout --no-signature --stat=200 --stat-name-width=60 HEAD > /tmp/fp.$$
  python3 - "$o" /tmp/fp.$$ "$n" <<'PY'
import sys
o=open(sys.argv[1]).read(); f=open(sys.argv[2]).read()
fl=f.split("\n",1)
assert fl[0].startswith("From ")
f=o.split("\n",1)[0]+"\n"+fl[1]
# keep the trailer of the original patch
t=o[o.rindex("\n-- \n")+1:]
f=f.rstrip("\n")+"\n"+t
open(sys.argv[3],"w").write(f)
PY
  rm -f /tmp/fp.$$
}
for p in 0001 0002 0003 soc_camera/0004 soc_camera/0005 soc_camera/0006 0007 0008 0009 0010; do
  f=$(ls $P/$p-*.patch)
  git apply --check $f
  git am -q $f
  case $p in
    0002) cp $N/zxw-io.c drivers/input/misc/zxw-io.c; amend $N/msg0002.add; regen $f;;
    0003) cp $N/pr2000.c $N/lt8918.c drivers/media/i2c/; amend $N/msg0003.add; regen $f;;
    *) cp $f $OUT/${f#$P/};;
  esac
done
git log --oneline | head -11
git status --short | wc -l
for p in 0002 0003; do f=$(ls $P/$p-*.patch); echo "== diff $p"; diff <(sed -n "1,/^diff --git/p" $f) <(sed -n "1,/^diff --git/p" $OUT/${f#$P/}) || true; diff <(tail -4 $f) <(tail -4 $OUT/${f#$P/}) && echo trailer-equal; done
