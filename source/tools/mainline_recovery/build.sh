#!/usr/bin/env bash
# Build the GT6-NA mainline RAM recovery boot images on the build host (macpro).
#   KVER   kernel version (default 7.3.8); tarball cached in ~/kernel/src, verified against kernel.org sha256sums
#   STOCK  header-v2 template (default $HERE/stock_boot_gt6na.img, not shipped: copy firmware/update13-2/img/boot.img, sha256 aaf53fc8..., or set STOCK=)
# Optional env (defaults = macpro layout; used by tools/vm/build_recovery.sh in the gt6-dev VM):
#   KSRC_CACHE tarball/apk cache (~/kernel/src)   KTREES source+object trees (~/kernel/trees)   KOUT output dir (~/kernel/out/gt6na-recovery-$KVER)
#   KSCRATCH scratch dir (/mnt/ram/kernel)        KOFFLINE=1 verify the tarball against $KSRC_CACHE/want.sha instead of kernel.org sha256sums.asc
# All cores; sources/objects on disk (~/kernel/trees) for fast incremental rebuilds; scratch in /mnt/ram. Outputs in ~/kernel/out/gt6na-recovery-$KVER:
#   boot-gt6na-recovery.img      raw Image   (update13-2 ABL: UNCOMPRESSED_IMG path, extract/abl/boot_header_dtb_kernel.tsv:12 [STATIC])
#   boot-gt6na-recovery-gz.img   Image.gz    fallback (stock update13-2 payload is a raw Image; ABL accepts raw or gzip, no lz4)
set -euo pipefail
HERE=$(cd "$(dirname "$0")" && pwd)
KVER=${KVER:-7.3.8}
STOCK=${STOCK:-$HERE/stock_boot_gt6na.img}
JOBS=$(nproc)
KSRC_CACHE=${KSRC_CACHE:-$HOME/kernel/src}
KTREES=${KTREES:-$HOME/kernel/trees}
KSCRATCH=${KSCRATCH:-/mnt/ram/kernel}
SRC=$KTREES/linux-$KVER
O=$KTREES/build-$KVER
OUT=${KOUT:-$HOME/kernel/out/gt6na-recovery-$KVER}
DTBREL=qcom/sm6125-aucar-gt6na-recovery.dtb
DTB=$(basename $DTBREL)
ALP=https://dl-cdn.alpinelinux.org/alpine/latest-stable/main/aarch64
LOCK=$HERE/userland.lock          # pinned Alpine versions + sha256 (trust-on-first-use)

# 0. preflight
for t in clang ld.lld cpio gzip file python3 curl tar sha256sum awk; do command -v $t >/dev/null || { echo "missing tool: $t"; exit 1; }; done
[ -f "$STOCK" ] || { echo "missing STOCK boot.img: $STOCK"; exit 1; }
mkdir -p "$KSRC_CACHE" "$KTREES" "$KSCRATCH" "$OUT"

# 1. kernel source (verified; extract via temp dir so an interrupted run never leaves a partial tree)
if [ ! -d "$SRC" ]; then
  cd "$KSRC_CACHE"
  T=linux-$KVER.tar.xz
  [ -f $T ] || curl -fsSLO https://cdn.kernel.org/pub/linux/kernel/v${KVER%%.*}.x/$T
  if [ -n "${KOFFLINE:-}" ]; then
    grep " $T\$" want.sha | sha256sum -c - || { echo "kernel tarball hash mismatch vs want.sha (kept)"; exit 1; }
  elif ! curl -fsSL https://cdn.kernel.org/pub/linux/kernel/v${KVER%%.*}.x/sha256sums.asc | grep " $T\$" | sha256sum -c -; then
    rm -f $T; echo "kernel tarball hash mismatch (deleted)"; exit 1; fi
  X=$(mktemp -d "$KTREES/x.XXXX"); tar -C "$X" -xf $T; mv "$X/linux-$KVER" "$SRC"; rmdir "$X"
fi

# 2. board DTS + config fragment
cp "$HERE/sm6125-aucar-gt6na-recovery.dts" "$SRC/arch/arm64/boot/dts/qcom/"
grep -q "$DTB" "$SRC/arch/arm64/boot/dts/qcom/Makefile" || \
  echo "dtb-\$(CONFIG_ARCH_QCOM) += $DTB" >> "$SRC/arch/arm64/boot/dts/qcom/Makefile"
cp "$HERE/gt6na-recovery.config" "$SRC/arch/arm64/configs/"

# 3. kernel + DTB (clang/lld, all cores). defconfig + fragment merge runs olddefconfig itself.
M="make -C $SRC ARCH=arm64 LLVM=1 O=$O -j$JOBS"
$M defconfig gt6na-recovery.config
: > "$OUT/config-warnings.txt"
grep -E '^CONFIG_[A-Z0-9_]+=y' "$HERE/gt6na-recovery.config" | while IFS== read -r k v; do
  grep -q "^$k=y" "$O/.config" || echo "WARN: $k not =y" >> "$OUT/config-warnings.txt"
done
MUST="SCSI_UFS_QCOM PHY_QCOM_QMP_UFS USB_DWC3_QCOM PHY_QCOM_QUSB2 USB_CONFIGFS_ACM USB_CONFIGFS_NCM SERIAL_QCOM_GENI_CONSOLE PINCTRL_SM6125 SM_GCC_6125 REGULATOR_QCOM_SMD_RPM QCOM_SMD_RPM BLK_DEV_INITRD DEVTMPFS VFAT_FS EXFAT_FS NLS_CODEPAGE_437 NLS_UTF8"
for s in $MUST; do grep -q "^CONFIG_$s=y" "$O/.config" || { echo "FATAL: CONFIG_$s not built in"; exit 1; }; done
$M Image Image.gz $DTBREL
cp "$O/arch/arm64/boot/Image" "$O/arch/arm64/boot/Image.gz" "$O/arch/arm64/boot/dts/$DTBREL" "$O/.config" "$OUT/"
DTC=$O/scripts/dtc/dtc

# 4. userland from Alpine aarch64: busybox-static (PID1 toolbox), busybox-extras (telnetd/udhcpd/httpd, dynamic) + musl loader
fetch_apk() { # $1 package  -> prints extracted dir
  local p=$1 v want got f d
  v=$(awk -v P="$p" '$1=="pkg"&&$2==P{print $3}' "$LOCK" 2>/dev/null || true)
  if [ -z "$v" ]; then
    v=$(curl -fsSL "$ALP/APKINDEX.tar.gz" | tar -xzO APKINDEX | awk -v P="P:$p" '$0==P{f=1} f&&/^V:/{print substr($0,3); exit}')
  fi
  f=$KSRC_CACHE/$p-$v.apk
  [ -f "$f" ] || curl -fsSL "$ALP/$p-$v.apk" -o "$f"
  got=$(sha256sum "$f" | awk '{print $1}')
  want=$(awk -v P="$p" '$1=="pkg"&&$2==P{print $4}' "$LOCK" 2>/dev/null || true)
  if [ -z "$want" ]; then echo "pkg $p $v $got" >> "$LOCK"; echo "LOCKED (first use): $p $v $got" >&2
  elif [ "$want" != "$got" ]; then echo "FATAL: $p $v sha256 $got != locked $want" >&2; exit 1; fi
  d=$KSCRATCH/apk-$p; rm -rf "$d"; mkdir -p "$d"; tar -xzf "$f" -C "$d"
  echo "$d"
}
BBD=$(fetch_apk busybox-static); XD=$(fetch_apk busybox-extras); MD=$(fetch_apk musl)
file "$BBD/bin/busybox.static" | grep -q "ARM aarch64" || { echo "busybox-static not aarch64"; exit 1; }
file "$XD/bin/busybox-extras" | grep -q "ARM aarch64" || { echo "busybox-extras not aarch64"; exit 1; }

R=$KSCRATCH/initramfs-gt6na; rm -rf "$R"; mkdir -p "$R"/{bin,lib,dev,proc,sys,tmp,mnt,etc,www/cgi-bin}
install -m 755 "$BBD/bin/busybox.static" "$R/bin/busybox"
install -m 755 "$XD/bin/busybox-extras" "$R/bin/busybox-extras"
install -m 755 "$MD/lib/ld-musl-aarch64.so.1" "$R/lib/ld-musl-aarch64.so.1"
install -m 755 "$HERE/init" "$R/init"
install -m 755 "$HERE/www/cgi-bin/parts" "$HERE/www/cgi-bin/dump" "$R/www/cgi-bin/"
(cd "$R" && find . | sort | cpio -o -H newc -R 0:0 --quiet | gzip -9) > "$OUT/initramfs.cpio.gz"

# 5. header-v2 boot images from the GT6-NA stock template
CMDLINE="console=tty0 console=ttyMSM0,115200n8 earlycon=qcom_geni,0x4a90000 clk_ignore_unused pd_ignore_unused regulator_ignore_unused panic=30 loglevel=7 rdinit=/init"
python3 "$HERE/mkboot_v2.py" "$STOCK" "$OUT/Image"    "$OUT/initramfs.cpio.gz" "$OUT/$DTB" "$CMDLINE" "$OUT/boot-gt6na-recovery.img"
python3 "$HERE/mkboot_v2.py" "$STOCK" "$OUT/Image.gz" "$OUT/initramfs.cpio.gz" "$OUT/$DTB" "$CMDLINE" "$OUT/boot-gt6na-recovery-gz.img"
"$DTC" -I dtb -O dts -q "$OUT/$DTB" | grep -E "msm-id|board-id" || { echo "FATAL: ABL ids missing from DTB"; exit 1; }
(cd "$OUT" && sha256sum Image Image.gz "$DTB" initramfs.cpio.gz boot-gt6na-recovery.img boot-gt6na-recovery-gz.img > SHA256SUMS)
ls -l "$OUT"
echo "RAM boot (nothing flashed):  fastboot boot $OUT/boot-gt6na-recovery.img   (fallback: boot-gt6na-recovery-gz.img)"
