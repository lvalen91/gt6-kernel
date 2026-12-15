#!/bin/bash
# V07: defconfig + fragments with merge_config.sh -m, then olddefconfig. Check each fragment line.
W=~/kernel/review/verify3; FR=~/kernel/review/build-verify3/in/linux-6.18/arch/arm64/configs
run() { # label cc(gcc|llvm) fragments...
  lab=$1; cc=$2; shift 2; X=""; [ $cc = llvm ] && X="LLVM=1"
  B=~/kernel/review/build-verify3/cfg_$lab; rm -rf $B; mkdir -p $B; cd $W
  make O=$B ARCH=arm64 $X defconfig >/dev/null 2>&1; echo "[$lab] defconfig exit $?"
  ( cd $B && $W/scripts/kconfig/merge_config.sh -m -O $B $B/.config $(for f in "$@"; do echo $FR/$f; done) ) > $B/merge.log 2>&1; echo "[$lab] merge exit $?"
  grep -A1 "Value of\|redefined" $B/merge.log | grep -v "^--" | sed "s/^/[$lab] merge: /" | head -20
  make O=$B ARCH=arm64 $X olddefconfig >/dev/null 2>&1; echo "[$lab] olddefconfig exit $?"
  for f in "$@"; do ok=0; bad=0
    while IFS= read -r line; do
      case "$line" in
      "# CONFIG_"*" is not set") s=${line#\# CONFIG_}; s=${s% is not set}; want=n;;
      CONFIG_*=*) s=${line#CONFIG_}; want=${s#*=}; s=${s%%=*};;
      *) continue;; esac
      got=$(scripts/config --file $B/.config -s $s); [ "$got" = undef ] && got=n
      w=$(echo "$want" | sed 's/^"\(.*\)"$/\1/')
      if [ "$got" = "$w" ]; then ok=$((ok+1)); else bad=$((bad+1)); echo "[$lab] $f: $s want=$w got=$got MISMATCH"; fi
    done < $FR/$f
    echo "[$lab] $f: OK=$ok MISMATCH=$bad"
  done
  for s in MODULES MEDIA_SUBDRV_AUTOSELECT MEDIA_HIDE_ANCILLARY_SUBDRV VIDEO_PR2000 VIDEO_LT8918 VIDEO_QCOM_CAMSS I2C_QCOM_CCI MEDIA_SUPPORT V4L2_CCI_I2C FONTS FONT_8x16 FONT_TER16x32 FONT_SUPPORT FRAMEBUFFER_CONSOLE FB FB_CORE VT DRM CC_IS_CLANG; do echo "[$lab] RESULT $s=$(scripts/config --file $B/.config -s $s)"; done
}
run camera gcc gt6_camera.fragment
run min_camera gcc gt6_minimal.fragment gt6_camera.fragment
run min gcc gt6_minimal.fragment
run min_llvm llvm gt6_minimal.fragment
run min_camera_llvm llvm gt6_minimal.fragment gt6_camera.fragment
echo "== Kconfig of the fonts (HEAD)"; cd ~/kernel/trees/ack-6.18; git show HEAD:lib/fonts/Kconfig | grep -n -A6 "config FONT_TER16x32\|^config FONT_8x16\|^config FONTS$\|^config FONT_SUPPORT"
git show HEAD:drivers/media/i2c/Kconfig | sed -n 1080,1090p | nl -ba -v1080
git show HEAD:arch/arm64/configs/defconfig | grep -n "CONFIG_I2C_QCOM_CCI\|CONFIG_MEDIA_SUPPORT=\|CONFIG_MEDIA_CAMERA_SUPPORT\|CONFIG_MEDIA_PLATFORM_SUPPORT\|CONFIG_V4L_PLATFORM_DRIVERS\|CONFIG_VIDEO_QCOM_CAMSS\|FONT"
echo DONE
