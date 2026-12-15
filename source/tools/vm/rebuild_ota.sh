#!/usr/bin/env bash
# Rebuild update13_EAU.zip in the gt6-dev VM from local inputs (no macpro).
#   rebuild_ota.sh [verify]        "verify" only re-runs step 7 on an existing OUT
# Inputs (env, defaults):
#   IMG   $GT6/firmware/update13-2/img        stock partition images (11)
#   META  $GT6/firmware/update13-2/meta       apex_info.pb care_map.pb META-INF/com/android/{metadata.pb,otacert}
#   SRC   $GT6/software/ota/update13_EAU/src         force_debuggable adb_debug.prop gt6_owner.rc gt6_ethfallback.sh android.hardware.ethernet.xml
#   REF   $GT6/software/ota/update13_EAU/SHA256SUMS  reference hashes (macpro build)
#   OUT   $GT6_SHARE/out/update13_EAU             WORK /var/tmp/gt6-ota (VM disk)        BSP EAU
#   REPRO 1 (default): reproduce the macpro build of 2026-12-10 byte-for-byte: RAMDISK_MANIFEST=boot_debug_ramdisk.manifest.tsv
#         (cpio inode/mtime fields of that build) and SOURCE_DATE_EPOCH=1796932575 (debugfs inode/superblock times of that build).
#         0: deterministic values (cpio mtime 0, renumbered inodes; SOURCE_DATE_EPOCH = max partition timestamp 1769044448).
# Fixed parameters: partition timestamps product:1744615654,system:1769044448,system_ext:1744615654,vendor:1744621314; max_timestamp 1769044448;
#   vbmeta flags 0 rollback 0 (testkey_rsa4096); vbmeta_system flags 0 rollback 1659657600 (testkey_rsa2048) (both read from stock, asserted below);
#   payload + package signed with AOSP testkey.
set -euo pipefail
HERE=$(cd "$(dirname "$0")" && pwd); . "$HERE/env.sh"
IMG=${IMG:-$GT6/firmware/update13-2/img}; META=${META:-$GT6/firmware/update13-2/meta}
SRC=${SRC:-$GT6/software/ota/update13_EAU/src};  REF=${REF:-$GT6/software/ota/update13_EAU/SHA256SUMS}
OUT=${OUT:-$GT6_SHARE/out/update13_EAU}; WORK=${WORK:-/var/tmp/gt6-ota}; BSP=${BSP:-EAU}; REPRO=${REPRO:-1}
KEYDIR=$OTATOOLS/build/make/target/product/security
PTS=product:1744615654,system:1769044448,system_ext:1744615654,vendor:1744621314; MAXTS=1769044448
ZIP=$OUT/update13_$BSP.zip
mkdir -p "$OUT" "$WORK"

verify() {
  echo "== 7. verify"
  openssl x509 -in "$KEYDIR/testkey.x509.pem" -pubkey -noout > "$WORK/testkey_pub.pem"
  rm -rf "$WORK/vz"; mkdir -p "$WORK/vz"; (cd "$WORK/vz" && unzip -q -o "$ZIP")
  r() { printf '%s\t%s\n' "$1" "$2" | tee -a "$OUT/verify.tsv"; }
  : > "$OUT/verify.tsv"
  if delta_generator --in_file="$WORK/vz/payload.bin" --public_key="$WORK/testkey_pub.pem" >"$WORK/v_dg.log" 2>&1; then r payload_sig_testkey PASS; else r payload_sig_testkey FAIL; fi
  if "$PY" "$OTATOOLS/releasetools_src/check_ota_package_signature.py" "$KEYDIR/testkey.x509.pem" "$ZIP" >"$WORK/v_pkg.log" 2>&1; then r package_and_payload_sig_check_ota_package_signature PASS; else r package_and_payload_sig_check_ota_package_signature FAIL; fi
  cmp -s "$WORK/vz/META-INF/com/android/otacert" "$KEYDIR/testkey.x509.pem" && r otacert_eq_testkey PASS || r otacert_eq_testkey FAIL
  grep -qx "BSP_SELECT=$BSP" "$WORK/vz/payload_properties.txt" && r bsp_select PASS || r bsp_select FAIL
  for v in vbmeta vbmeta_system; do
    f=$(avbtool info_image --image "$OUT/$v.img" | awk '/^Flags:/{print $2}'); rb=$(avbtool info_image --image "$OUT/$v.img" | awk '/^Rollback Index:/{print $3}')
    r "${v}_flags_rollback" "flags=$f rollback=$rb"
  done
  mkdir -p "$WORK/vimg"; for p in abl devcfg dtbo product system vendor xbl; do ln -sf "$IMG/$p.img" "$WORK/vimg/$p.img"; done
  for p in boot system_ext vbmeta vbmeta_system; do ln -sf "$OUT/$p.img" "$WORK/vimg/$p.img"; done
  # vbmeta: struct signature vs testkey_rsa4096 only (stock descriptor list includes recovery; no recovery image in the package -> descriptor walk not applicable)
  avbtool verify_image --image "$WORK/vimg/vbmeta.img" --key "$OTATOOLS/external/avb/test/data/testkey_rsa4096.pem" >"$WORK/v_avb.log" 2>&1 || true
  grep -q "Successfully verified SHA256_RSA4096 vbmeta struct" "$WORK/v_avb.log" && r avb_vbmeta_struct_sig_testkey_rsa4096 PASS || r avb_vbmeta_struct_sig_testkey_rsa4096 FAIL
  if avbtool verify_image --image "$OUT/boot.img" >"$WORK/v_avb3.log" 2>&1; then r avb_verify_image_boot_footer_hash PASS; else r avb_verify_image_boot_footer_hash FAIL; fi
  [ "$(avbtool info_image --image "$OUT/boot.img" | awk '/^ +Digest:/{print $2; exit}')" = "$(avbtool info_image --image "$OUT/vbmeta.img" | awk '/Partition Name: +boot$/{f=1} f&&/Digest:/{print $2; exit}')" ] && r boot_footer_digest_eq_vbmeta_descriptor PASS || r boot_footer_digest_eq_vbmeta_descriptor FAIL
  if avbtool verify_image --image "$WORK/vimg/vbmeta_system.img" --key "$OTATOOLS/external/avb/test/data/testkey_rsa2048.pem" >"$WORK/v_avb2.log" 2>&1; then r avb_verify_image_vbmeta_system_testkey_rsa2048_hashtrees PASS
  else r avb_verify_image_vbmeta_system_testkey_rsa2048_hashtrees "FAIL ($(tail -1 "$WORK/v_avb2.log"))"; fi
  "$PY" -B "$HERE/dump_manifest.py" "$WORK/vz/payload.bin" > "$OUT/manifest.txt"
  if [ -f "$REF" ]; then
    (cd "$OUT" && sha256sum boot.img system_ext.img vbmeta.img vbmeta_system.img) > "$WORK/got.sha"
    sha256sum "$WORK/vz/payload.bin" | sed "s| .*|  payload.bin|" >> "$WORK/got.sha"
    (cd "$OUT" && sha256sum "update13_$BSP.zip") >> "$WORK/got.sha"
    while read -r h n; do w=$(awk -v N="$n" '$2==N{print $1}' "$REF"); r "sha256_eq_ref:$n" "$([ "$h" = "$w" ] && echo IDENTICAL || echo "DIFFERENT got=$h ref=$w")"; done < "$WORK/got.sha"
  fi
  grep -q FAIL "$OUT/verify.tsv" && { echo "VERIFY: FAIL"; return 1; }; echo "VERIFY: no FAIL (see $OUT/verify.tsv)"
}
[ "${1:-}" = verify ] && { verify; exit; }

if [ "$REPRO" = 1 ]; then export RAMDISK_MANIFEST=$HERE/boot_debug_ramdisk.manifest.tsv SOURCE_DATE_EPOCH=1796932575
else unset RAMDISK_MANIFEST; export SOURCE_DATE_EPOCH=$MAXTS; fi

echo "== 1. boot + vbmeta"
rm -rf "$WORK/ovl"; mkdir -p "$WORK/ovl"
install -m 644 "$SRC/force_debuggable" "$SRC/adb_debug.prop" "$WORK/ovl/"
STOCK_VBMETA=$IMG/vbmeta.img "$HERE/repack_boot.sh" "$IMG/boot.img" "$WORK/ovl" "$WORK/boot"
cp "$WORK/boot/boot.img" "$WORK/boot/vbmeta.img" "$OUT/"

echo "== 2. system_ext (debugfs_static write + hashtree footer; stock salt/sizes)"
SE_INFO=$(avbtool info_image --image "$IMG/system_ext.img")
SALT=$(awk '/^ +Salt:/{print $2; exit}' <<<"$SE_INFO")
DATASZ=$(awk '/^ +Image Size:/{print $3; exit}' <<<"$SE_INFO")
PARTSZ=$(stat -c %s "$IMG/system_ext.img")
STOCKROOT=$(awk '/^ +Root Digest:/{print $3; exit}' <<<"$SE_INFO")
HT() { avbtool add_hashtree_footer --image "$1" --partition_size "$PARTSZ" --partition_name system_ext --hash_algorithm sha256 --salt "$SALT" --algorithm NONE --fec_num_roots 2; }
cp "$IMG/system_ext.img" "$WORK/se_sanity.img"; chmod u+w "$WORK/se_sanity.img"; truncate -s "$DATASZ" "$WORK/se_sanity.img"; HT "$WORK/se_sanity.img"
GOTROOT=$(avbtool info_image --image "$WORK/se_sanity.img" | awk '/^ +Root Digest:/{print $3; exit}')
[ "$GOTROOT" = "$STOCKROOT" ] || { echo "FATAL: hashtree regenerated on untouched system_ext: root $GOTROOT != stock $STOCKROOT"; exit 1; }
echo "sanity: hashtree regenerated on untouched data = stock root $STOCKROOT"; rm -f "$WORK/se_sanity.img"
cp "$IMG/system_ext.img" "$WORK/system_ext.img"; chmod u+w "$WORK/system_ext.img"; truncate -s "$DATASZ" "$WORK/system_ext.img"
add() { # src dir name mode gid
  cat <<E
cd $2
write $SRC/$1 $1
sif $2/$1 mode $3
sif $2/$1 uid 0
sif $2/$1 gid $4
ea_set $2/$1 security.selinux "u:object_r:system_file:s0\\000"
E
}
{ add gt6_owner.rc /etc/init 0100644 0; add gt6_ethfallback.sh /bin 0100755 2000; add android.hardware.ethernet.xml /etc/permissions 0100644 0; } > "$WORK/se_debugfs.cmd"
debugfs_static -w -f "$WORK/se_debugfs.cmd" "$WORK/system_ext.img" > "$WORK/se_debugfs.log" 2>&1
e2fsck -fn "$WORK/system_ext.img" 2>&1 | tail -1
HT "$WORK/system_ext.img"
cp "$WORK/system_ext.img" "$OUT/system_ext.img"

echo "== 3. vbmeta_system"
python3 "$HERE/avb_resign.py" vbmeta_system "$IMG/vbmeta_system.img" "$OUT/system_ext.img" "$OUT/vbmeta_system.img" "$(stat -c %s "$IMG/vbmeta_system.img")"
[ "$(avbtool info_image --image "$OUT/vbmeta_system.img" | awk '/^Rollback Index:/{print $3}')" = 1659657600 ] || { echo "FATAL: vbmeta_system rollback != 1659657600"; exit 1; }
[ "$(avbtool info_image --image "$OUT/vbmeta.img" | awk '/^Flags:/{print $2}')" = 0 ] || { echo "FATAL: vbmeta flags != 0"; exit 1; }

echo "== 4. payload (delta_generator, full, major 2)"
cat > "$WORK/dpi.txt" <<E
virtual_ab=true
super_partition_groups=qti_dynamic_partitions
super_qti_dynamic_partitions_group_size=6438256640
super_qti_dynamic_partitions_partition_list=product system system_ext vendor
E
PN=abl:boot:devcfg:dtbo:product:system:system_ext:vbmeta:vbmeta_system:vendor:xbl
NP=""; for p in ${PN//:/ }; do case $p in boot|system_ext|vbmeta|vbmeta_system) f=$OUT/$p.img;; *) f=$IMG/$p.img;; esac; NP=${NP:+$NP:}$f; done
openssl pkcs8 -inform DER -nocrypt -in "$KEYDIR/testkey.pk8" -out "$WORK/testkey.pem"
delta_generator --partition_names="$PN" --new_partitions="$NP" --dynamic_partition_info_file="$WORK/dpi.txt" \
  --major_version=2 --max_timestamp=$MAXTS --partition_timestamps=$PTS \
  --private_key="$WORK/testkey.pem" --out_file="$WORK/payload.bin" > "$WORK/payload_build.log" 2>&1 || { tail -20 "$WORK/payload_build.log"; exit 1; }
rm -f "$WORK/testkey.pem"

echo "== 5. payload properties"
delta_generator --in_file="$WORK/payload.bin" --properties_file="$WORK/payload_properties.txt" >/dev/null 2>&1
echo "BSP_SELECT=$BSP" >> "$WORK/payload_properties.txt"; cat "$WORK/payload_properties.txt"

echo "== 6. package (releasetools FinalizeMetadata + SignApk -w, testkey)"
OTA_PB_DIR=${OTA_PB_DIR:-$GT6/software/ota/update13_EAU/scripts/pb} "$PY" -B "$HERE/package_ota.py" "$META" "$WORK" "$ZIP"
cp "$WORK/payload_properties.txt" "$OUT/"; rm -f "$WORK/payload.bin"
verify
