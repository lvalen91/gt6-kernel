#!/bin/bash
set -u
BV=$HOME/kernel/review/build-verify6; SRC=$BV/in/linux-6.18; W=$HOME/kernel/review/verify6
cd "$W"; echo "HEAD=$(git rev-parse HEAD) status_lines_before=$(git status --short | wc -l)"
bash "$SRC/drivers/media/i2c/generator/install_vm.sh" "$SRC" "$W" > "$BV/inst_real.out" 2>&1; echo "install_vm exit=$?"; head -5 "$BV/inst_real.out"
git status --short
mkdir -p "$BV/inst_result"
for f in drivers/media/i2c/Kconfig drivers/media/i2c/Makefile drivers/media/i2c/pr2000.c drivers/media/i2c/lt8918.c Documentation/devicetree/bindings/media/i2c/techpoint,pr2000.yaml Documentation/devicetree/bindings/media/i2c/lontium,lt8918.yaml; do
  mkdir -p "$BV/inst_result/$(dirname "$f")"; cp "$f" "$BV/inst_result/$f"; done
# restore verify6 to HEAD
git checkout -- drivers/media/i2c/Kconfig drivers/media/i2c/Makefile
rm -f drivers/media/i2c/pr2000.c drivers/media/i2c/lt8918.c Documentation/devicetree/bindings/media/i2c/techpoint,pr2000.yaml Documentation/devicetree/bindings/media/i2c/lontium,lt8918.yaml
echo "status_lines_after_restore=$(git status --short | wc -l)"
