#!/bin/bash
# Build the old lt8918.c (fix2 state) with the verify4 configs. Compare with the new objects. Restore the new source.
set -u
W=~/kernel/review/verify4; IN=~/kernel/review/build-verify4/in
OLD=~/kernel/review/fix3-harness/fixwork/vmin/lt8918_old.c
echo "old source blob: $(git hash-object $OLD) (old patch 0003 index line: $(grep -m1 -A3 'b/drivers/media/i2c/lt8918.c' $IN/old0003.patch | grep '^index'))"
cp $W/drivers/media/i2c/lt8918.c $IN/lt8918_new_saved.c
for TC in gcc llvm; do
  B=~/kernel/review/build-verify4/$TC-y; L=""; P=""; [ $TC = llvm ] && { L="LLVM=1"; P=llvm-; }
  cp $B/drivers/media/i2c/lt8918.o $B/lt8918_new.o
  cp $OLD $W/drivers/media/i2c/lt8918.c
  (cd $W && make O=$B ARCH=arm64 $L -j8 W=1 drivers/media/i2c/lt8918.o > $B/build_old.log 2>&1); echo "OLD BUILD $TC exit=$? warning_lines=$(grep -c warning: $B/build_old.log)"
  cp $B/drivers/media/i2c/lt8918.o $B/lt8918_old.o
  cp $IN/lt8918_new_saved.c $W/drivers/media/i2c/lt8918.c
  X=$B/cmp2; rm -rf $X; mkdir -p $X
  cmp -s $B/lt8918_old.o $B/lt8918_new.o && echo "$TC FILE EQUAL" || echo "$TC FILE DIFFERENT"
  for s in .text .rodata .data .init.text .exit.text; do
    a=$(${P}objcopy -O binary --only-section=$s $B/lt8918_old.o /dev/stdout | sha256sum | cut -c1-16); b=$(${P}objcopy -O binary --only-section=$s $B/lt8918_new.o /dev/stdout | sha256sum | cut -c1-16)
    [ "$a" = "$b" ] && echo "$TC SEC $s EQUAL $a" || echo "$TC SEC $s DIFFERENT $a $b"
  done
  ${P}objcopy --strip-debug $B/lt8918_old.o $X/a.o; ${P}objcopy --strip-debug $B/lt8918_new.o $X/b.o
  diff <(${P}objdump -s $X/a.o | tail -n +3) <(${P}objdump -s $X/b.o | tail -n +3); echo "$TC section content diff exit=$?"
  diff <(${P}objdump -d -r $X/a.o | tail -n +3) <(${P}objdump -d -r $X/b.o | tail -n +3) > /dev/null; echo "$TC disasm+reloc diff exit=$?"
  diff <(${P}readelf -sW $X/a.o) <(${P}readelf -sW $X/b.o); echo "$TC symbol diff exit=$?"
  diff <(${P}readelf -rW $X/a.o) <(${P}readelf -rW $X/b.o) > /dev/null; echo "$TC reloc diff exit=$?"
  rm -rf $X
done
cmp $W/drivers/media/i2c/lt8918.c $IN/linux-6.18/drivers/media/i2c/lt8918.c && echo "verify4 lt8918.c restored = project file"
