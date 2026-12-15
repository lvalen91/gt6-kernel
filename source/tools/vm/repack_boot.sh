#!/usr/bin/env bash
# Repack a stock boot.img with a ramdisk overlay; AVB hash footer (stock salt/props/partition size); regenerate vbmeta (AOSP testkey_rsa4096).
#   repack_boot.sh STOCK_BOOT OVERLAY_DIR OUT_DIR
#   env STOCK_VBMETA      stock vbmeta.img (default: vbmeta.img next to STOCK_BOOT)
#       AVB_PROPS_DEDUP   1 (default): each footer prop once, as scripts/build_boot.sh (update13_EAU build); 0: stock list verbatim
#                         (stock update13-2 boot footer carries com.android.build.boot.security_patch twice)
#       RAMDISK_MANIFEST  cpio header manifest (ramdisk_overlay.py dump) for byte-exact reproduction of an earlier build
# Outputs: OUT_DIR/boot.img, OUT_DIR/vbmeta.img, OUT_DIR/work/
# Kernel, dtb, header fields, cmdline: taken unchanged from STOCK_BOOT (unpack_bootimg --format=mkbootimg).
set -euo pipefail
HERE=$(cd "$(dirname "$0")" && pwd); . "$HERE/env.sh"
[ $# -eq 3 ] || { sed -n 2,9p "$0"; exit 2; }
STOCK=$(readlink -f "$1"); OVL=$(readlink -f "$2"); OUT=$3
STOCK_VBMETA=${STOCK_VBMETA:-$(dirname "$STOCK")/vbmeta.img}
mkdir -p "$OUT/work"; OUT=$(readlink -f "$OUT"); W=$OUT/work
rm -rf "$W/unpack"
# 1. unpack; mkbootimg args (NUL separated) reproduce the stock header
unpack_bootimg --boot_img "$STOCK" --out "$W/unpack" --format=mkbootimg -0 > "$W/mkbootimg.args"
mapfile -d '' ARGS < "$W/mkbootimg.args"
# 2. ramdisk: gunzip, overlay, gzip -9 -n
gzip -dc "$W/unpack/ramdisk" > "$W/ramdisk.cpio"
python3 "$HERE/ramdisk_overlay.py" build "$W/ramdisk.cpio" "$OVL" "$W/new_ramdisk.cpio" ${RAMDISK_MANIFEST:+"$RAMDISK_MANIFEST"}
gzip -9 -n -c "$W/new_ramdisk.cpio" > "$W/new_ramdisk.gz"
for i in "${!ARGS[@]}"; do [ "${ARGS[$i]}" = "--ramdisk" ] && ARGS[$((i+1))]="$W/new_ramdisk.gz"; done
# 3. boot image
mkbootimg "${ARGS[@]}" --out "$OUT/boot.img"
# 4. AVB hash footer: partition size, salt and props from the stock footer; algorithm NONE (as stock)
INFO=$(avbtool info_image --image "$STOCK")
SALT=$(awk '/^ +Salt:/{print $2; exit}' <<<"$INFO")
PSIZE=$(stat -c %s "$STOCK")
PROPS=()
while IFS= read -r l; do PROPS+=(--prop "$l"); done < <(sed -n "s/^ *Prop: \(.*\) -> '\(.*\)'$/\1:\2/p" <<<"$INFO" | if [ "${AVB_PROPS_DEDUP:-1}" = 1 ]; then awk '!s[$0]++'; else cat; fi)
avbtool add_hash_footer --image "$OUT/boot.img" --partition_size "$PSIZE" --partition_name boot \
  --algorithm NONE --salt "$SALT" "${PROPS[@]}"
# 5. vbmeta: boot hash descriptor swapped, re-signed, flags/rollback/other descriptors as stock
python3 "$HERE/avb_resign.py" vbmeta "$STOCK_VBMETA" "$OUT/boot.img" "$OUT/vbmeta.img" "$(stat -c %s "$STOCK_VBMETA")"
avbtool info_image --image "$OUT/vbmeta.img" | grep -E "^(Algorithm|Rollback Index|Flags):"
(cd "$OUT" && sha256sum boot.img vbmeta.img)
