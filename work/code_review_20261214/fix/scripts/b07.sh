#!/bin/bash
# F-B07 config run: a product fragment that enables the two drivers, without and with the AUTOSELECT line.
S=~/kernel/review/fix; B=~/kernel/review/build-fix/cfg; F=~/kernel/review/fix-harness/fixwork
cd $S
printf 'CONFIG_MEDIA_SUPPORT=y\nCONFIG_MEDIA_CAMERA_SUPPORT=y\nCONFIG_VIDEO_DEV=y\nCONFIG_VIDEO_PR2000=y\nCONFIG_VIDEO_LT8918=y\n' > $F/b07_a.fragment
{ cat $F/b07_a.fragment; echo '# CONFIG_MEDIA_SUBDRV_AUTOSELECT is not set'; } > $F/b07_b.fragment
for v in a b; do
  rm -rf $B; mkdir -p $B
  make O=$B ARCH=arm64 defconfig >/dev/null
  KCONFIG_CONFIG=$B/.config scripts/kconfig/merge_config.sh -m -O $B $B/.config $F/b07_$v.fragment >/dev/null
  make O=$B ARCH=arm64 olddefconfig >/dev/null; rc=$?
  echo "== fragment b07_$v (olddefconfig exit $rc):"; cat $F/b07_$v.fragment | sed 's/^/   /'
  for s in MEDIA_SUBDRV_AUTOSELECT MEDIA_HIDE_ANCILLARY_SUBDRV EXPERT VIDEO_DEV VIDEO_PR2000 VIDEO_LT8918; do echo "RESULT_$v $s=$(scripts/config --file $B/.config -s $s)"; done
done
