#!/bin/bash
# F-B07 config run. usage: cfgrun.sh <label> <fragment>...
# defconfig, merge_config.sh -m with the fragments in the given order, olddefconfig. Then check each line of each fragment.
S=~/kernel/review/fix2; F=~/kernel/review/fix2-harness/fixwork/cfg; L=$1; shift
B=~/kernel/review/build-fix2/cfg_$L
rm -rf $B; mkdir -p $B; cd $S
make O=$B ARCH=arm64 defconfig >/dev/null; echo "[$L] defconfig exit $?"
( cd $B && $S/scripts/kconfig/merge_config.sh -m -O $B $B/.config $(for f in "$@"; do echo $F/$f; done) ) 2>&1 | grep -v "^#\|^$" | sed "s/^/[$L] merge: /"
make O=$B ARCH=arm64 olddefconfig >/dev/null; echo "[$L] olddefconfig exit $?"
for f in "$@"; do
  ok=0; bad=0
  while IFS= read -r line; do
    case "$line" in
    "# CONFIG_"*" is not set") s=${line#\# CONFIG_}; s=${s% is not set}; want=n;;
    CONFIG_*=*) s=${line#CONFIG_}; want=${s#*=}; s=${s%%=*};;
    *) continue;;
    esac
    got=$(scripts/config --file $B/.config -s $s); [ "$got" = undef ] && got=n
    w=$(echo "$want" | sed 's/^"\(.*\)"$/\1/')
    if [ "$got" = "$w" ]; then ok=$((ok+1)); r=OK; else bad=$((bad+1)); r=MISMATCH; fi
    [ $r = MISMATCH ] || [ "$f" = gt6_camera.fragment ] && echo "[$L] $f: $s want=$w got=$got $r"
  done < $F/$f
  echo "[$L] $f: symbols OK=$ok MISMATCH=$bad"
done
for s in MODULES MEDIA_SUPPORT MEDIA_CAMERA_SUPPORT MEDIA_PLATFORM_SUPPORT V4L_PLATFORM_DRIVERS VIDEO_DEV MEDIA_SUBDRV_AUTOSELECT MEDIA_HIDE_ANCILLARY_SUBDRV VIDEO_PR2000 VIDEO_LT8918 VIDEO_QCOM_CAMSS I2C_QCOM_CCI V4L2_CCI_I2C V4L2_FWNODE MEDIA_CONTROLLER VIDEO_V4L2_SUBDEV_API PM GPIOLIB I2C ARCH_QCOM IOMMU_DMA SM_GCC_6125 VIDEO_IR_I2C; do echo "[$L] RESULT $s=$(scripts/config --file $B/.config -s $s)"; done
cp $B/.config $F/config_$L
