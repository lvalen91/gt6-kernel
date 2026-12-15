#!/bin/bash
# Verification 2 in the gt6-dev VM. No commits.
set -u
IN=/tmp/ste_in
TREE=~/kernel/trees/ack-6.18
BUILD=~/kernel/build-ack618-lt8911
WT=/tmp/ste_wt
OUT=/tmp/ste_out
PATCHES="0001-drm-bridge-add-lontium-lt8911exb.patch 0002-input-misc-add-zxw-io.patch
0003-media-i2c-add-pr2000-and-lt8918.patch 0004-i2c-qcom-cci-add-sm6125.patch
0005-media-qcom-camss-add-sm6125.patch 0006-arm64-dts-qcom-sm6125-add-cci-and-camss.patch"
MK="make -s ARCH=arm64 LLVM=1"
OBJS="drivers/gpu/drm/bridge/lontium-lt8911exb.o drivers/input/misc/zxw-io.o
drivers/media/i2c/pr2000.o drivers/media/i2c/lt8918.o drivers/media/platform/qcom/camss/
drivers/i2c/busses/i2c-qcom-cci.o"
YAMLS="Documentation/devicetree/bindings/display/bridge/lontium,lt8911exb.yaml
Documentation/devicetree/bindings/input/zxw,zxw-io.yaml
Documentation/devicetree/bindings/media/i2c/techpoint,pr2000.yaml
Documentation/devicetree/bindings/media/i2c/lontium,lt8918.yaml
Documentation/devicetree/bindings/media/qcom,sm6125-camss.yaml
Documentation/devicetree/bindings/i2c/qcom,i2c-cci.yaml"

step=${1:-all}

echo "== 0. main tree equals HEAD + old patches"
cd $TREE && sha256sum -c --quiet $IN/old_sha.txt; OLDSTATE=$?; echo "main_tree_old_state rc=$OLDSTATE"

echo "== 1. worktree + git apply --index"
rm -rf $WT $OUT
git -C $TREE worktree add -q --detach $WT HEAD; echo "worktree_add rc=$?"
cd $WT
cp $IN/new/*.patch $WT/
arc=0
for p in $PATCHES; do git apply --index $p; r=$?; echo "apply $p rc=$r"; arc=$((arc|r)); done
echo "apply_all rc=$arc"

echo "== 2. sha256 compare with edited sources"
ncmp=0; nbad=0
for f in $(git diff --cached --name-only HEAD); do
	case $f in *.patch) continue;; esac
	src=""
	[ -f $IN/src/$f ] && src=$IN/src/$f
	[ -f $IN/edit6/$f ] && src=$IN/edit6/$f
	if [ -z "$src" ]; then echo "no source (Kconfig/Makefile): $f"; continue; fi
	a=$(sha256sum < $f); b=$(sha256sum < $src); ncmp=$((ncmp+1))
	if [ "$a" = "$b" ]; then echo "SHA EQ  $f"; else echo "SHA DIFF $f"; nbad=$((nbad+1)); fi
done
# camera dtsi: source tree holds the 0003 stage; check that stage too
git show HEAD:arch/arm64/boot/dts/qcom/gt6-camera-inputs.dtsi >/dev/null 2>&1 || {
	tmp=$(mktemp -d); git -C $TREE worktree add -q --detach $tmp HEAD
	for p in 0001 0002 0003; do git -C $tmp apply $WT/$p-*.patch; done
	cmp -s $tmp/arch/arm64/boot/dts/qcom/gt6-camera-inputs.dtsi $IN/src/arch/arm64/boot/dts/qcom/gt6-camera-inputs.dtsi \
		&& echo "SHA EQ  gt6-camera-inputs.dtsi at 0003 stage" || { echo "SHA DIFF gt6-camera-inputs.dtsi at 0003 stage"; nbad=$((nbad+1)); }
	git -C $TREE worktree remove --force $tmp; rm -rf $tmp
}
for d in drivers/gpu/drm/bridge drivers/input/misc drivers/media/i2c; do
	python3 - $d/Kconfig $IN/src/$d/Kconfig.fragment <<'EOF'
import re, sys
k = open(sys.argv[1]).read(); fr = open(sys.argv[2]).read()
bl = [b.rstrip('\n') + '\n' for b in re.split(r'(?m)^(?=config )', fr) if b.strip()]
ok = all(k.count(b) == 1 for b in bl)
print(('FRAG EQ  ' if ok else 'FRAG DIFF ') + sys.argv[1])
sys.exit(0 if ok else 1)
EOF
	nbad=$((nbad+$?))
	python3 - $d/Makefile $IN/src/$d/Makefile.fragment <<'EOF'
import sys
k = open(sys.argv[1]).read().split('\n'); fr = [l for l in open(sys.argv[2]).read().split('\n') if l]
ok = all(l in k for l in fr)
print(('FRAG EQ  ' if ok else 'FRAG DIFF ') + sys.argv[1])
sys.exit(0 if ok else 1)
EOF
	nbad=$((nbad+$?))
done
echo "compare files=$ncmp mismatches=$nbad"

echo "== 3. build W=1"
mkdir -p $OUT && cp $BUILD/.config $OUT/.config
$MK O=$OUT olddefconfig >/dev/null 2>&1; echo "olddefconfig rc=$?"
$MK O=$OUT -j$(nproc) modules_prepare > /tmp/ste_prep.log 2>&1; echo "modules_prepare rc=$?"
$MK O=$OUT -j$(nproc) W=1 $OBJS > /tmp/ste_build.log 2>&1; echo "build_W1 rc=$?"
echo "warnings: $(grep -c -E 'warning:' /tmp/ste_build.log)  errors: $(grep -c -E 'error:' /tmp/ste_build.log)"
grep -E 'warning:|error:' /tmp/ste_build.log | head -20
for o in $OBJS; do case $o in */) ls $OUT/$o*.o >/dev/null 2>&1 && echo "built $o";; *) [ -f $OUT/$o ] && echo "built $o";; esac; done

echo "== 4. checkpatch --strict (new, then old for reference)"
for p in $PATCHES; do
	./scripts/checkpatch.pl --strict --no-color --terse --show-types $IN/new/$p > /tmp/cp_new_$p.log 2>&1; rn=$?
	./scripts/checkpatch.pl --strict --no-color --terse --show-types $IN/old/$p > /tmp/cp_old_$p.log 2>&1; ro=$?
	echo "checkpatch $p new rc=$rn ($(tail -1 /tmp/cp_new_$p.log)) | old rc=$ro ($(tail -1 /tmp/cp_old_$p.log))"
	grep -oE '(WARNING|CHECK|ERROR):[A-Z_]+' /tmp/cp_new_$p.log | sort | uniq -c | sed 's/^/   new /'
	diff <(grep -oE '(WARNING|CHECK|ERROR):[A-Z_]+' /tmp/cp_old_$p.log | sort) \
	     <(grep -oE '(WARNING|CHECK|ERROR):[A-Z_]+' /tmp/cp_new_$p.log | sort) >/dev/null \
		&& echo "   same warning types as old patch" || echo "   WARNING SET DIFFERS from old patch"
done

echo "== 5. dt_binding_check"
if [ -x $BUILD/venv/bin/dt-validate ]; then
	export PATH=$BUILD/venv/bin:$PATH
	for y in $YAMLS; do
		$MK O=$OUT dt_binding_check DT_SCHEMA_FILES=$y > /tmp/ste_dtb.log 2>&1; r=$?
		n=$(grep -cE 'warning|error' /tmp/ste_dtb.log)
		echo "dt_binding_check $(basename $y) rc=$r warnings/errors=$n"
		[ $n -gt 0 ] && grep -E 'warning|error' /tmp/ste_dtb.log | head -5
	done
else
	echo "dt_binding_check NOT RUN (no venv)"
fi

echo "== 6. sync main tree, rebuild in $BUILD"
if [ $OLDSTATE -eq 0 ] && [ $arc -eq 0 ]; then
for f in $(git diff --cached --name-only HEAD); do
	case $f in *.patch) continue;; esac
	cp $WT/$f $TREE/$f
done
cd $TREE
for f in $(git -C $WT diff --cached --name-only HEAD); do case $f in *.patch) continue;; esac; cmp -s $WT/$f $TREE/$f || echo "SYNC DIFF $f"; done
echo "main tree status:"; git status --short | wc -l
$MK O=$BUILD -j$(nproc) W=1 $OBJS > /tmp/ste_build_main.log 2>&1; echo "main build_W1 rc=$?"
echo "main warnings: $(grep -c 'warning:' /tmp/ste_build_main.log) errors: $(grep -c 'error:' /tmp/ste_build_main.log)"
grep -E 'warning:|error:' /tmp/ste_build_main.log | head
else echo "SYNC SKIPPED"; cd $TREE; fi

echo "== 7. cleanup"
git -C $TREE worktree remove --force $WT; echo "worktree_remove rc=$?"
rm -rf $OUT; echo "out_remove rc=$?"
git -C $TREE worktree prune
git -C $TREE worktree list
git -C $TREE log --oneline -1
