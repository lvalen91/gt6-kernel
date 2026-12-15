#!/bin/bash
set -u
BV=$HOME/kernel/review/build-verify6; SRC=$BV/in/linux-6.18; W=$HOME/kernel/review/verify6
cd "$W"; echo "HEAD=$(git rev-parse HEAD) status_lines=$(git status --short | wc -l)"
for p in 0001-drm-bridge-add-lontium-lt8911exb.patch 0002-input-misc-add-zxw-io.patch 0003-media-i2c-add-pr2000-and-lt8918.patch soc_camera/0004-i2c-qcom-cci-add-sm6125.patch soc_camera/0005-media-qcom-camss-add-sm6125.patch soc_camera/0006-arm64-dts-qcom-sm6125-add-cci-and-camss.patch 0007-arm64-dts-qcom-sm6125-add-aucar-gt6.patch 0008-dt-bindings-vendor-prefixes-add-aucar.patch 0009-dt-bindings-arm-qcom-add-aucar-gt6-car.patch 0010-dt-bindings-watchdog-qcom-wdt-add-sm6125.patch; do
  echo "$(sha256sum "$SRC/$p" | cut -c1-64) $p"
  git apply --check "$SRC/$p" && git apply "$SRC/$p"; echo "  APPLY rc=$?"
done
echo "commits after base: $(git rev-list --count HEAD ^58e1a36bc54cdd07a88ad6196c92340ba2797a9f)  staged: $(git diff --cached --name-only | wc -l)"
echo "# each linux-6.18 source file against the patched tree (same relative path)"
cd "$SRC"; n=0; d=0
for f in $(find . -type f \( -name '*.c' -o -name '*.h' -o -name '*.yaml' -o -name '*.dts' -o -name '*.dtsi' \) | sort); do
  f=${f#./}; n=$((n+1)); if cmp -s "$f" "$W/$f"; then echo "SAME $f"; else echo "DIFFERENT $f"; d=$((d+1)); fi; done
echo "files=$n different=$d"
echo "# fragments: each fragment line is in the tree file"
for fr in $(find . -name 'Kconfig.fragment' -o -name 'Makefile.fragment' | sort); do
  fr=${fr#./}; dir=$(dirname "$fr"); base=$(basename "$fr" .fragment); miss=0
  while IFS= read -r l; do [ -z "$l" ] && continue; grep -qxF -- "$l" "$W/$dir/$base" || miss=$((miss+1)); done < "$fr"
  echo "fragment $fr missing_lines=$miss"; done
echo "# config fragments are not tree files (arch/arm64/configs/*.fragment): skipped"
echo "# install_vm result (6 files) against the patched tree"
cd "$BV/inst_result"; for f in $(find . -type f | sort); do f=${f#./}; if cmp -s "$f" "$W/$f"; then echo "SAME-AS-PATCHED-TREE $f"; else echo "DIFFERENT $f"; diff "$f" "$W/$f" | head -10; fi; done
