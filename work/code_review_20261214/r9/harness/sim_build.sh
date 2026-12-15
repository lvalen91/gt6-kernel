#!/bin/bash
# usage: sim_build.sh   (run in the VM)
# Build the sanitizer kernel and the harness modules in r9-build/sim.
# The config comes from the harness script mkconfig.sh. Use 8 make jobs.
H=~/kernel/review/r9-harness; B=~/kernel/review/r9-build/sim; S=~/kernel/review/r9
mkdir -p "$B"
[ -f "$B"/.config ] && echo "the build dir has a .config: mkconfig.sh runs again"
bash "$H"/mkconfig.sh > "$B"/mkconfig.log 2>&1 || { echo "mkconfig FAILED"; tail -5 "$B"/mkconfig.log; exit 1; }
tail -24 "$B"/mkconfig.log
# The 5 options of fix/commands.tsv F007 and fix2/commands.tsv G002. The
# harness module gt6sim_drm needs the GEM shmem helper (DRM_VKMS selects it).
"$S"/scripts/config --file "$B"/.config -m DRM_VKMS -e INPUT_UINPUT -e DRM_DISPLAY_DP_AUX_CHARDEV -e DRM_FBDEV_EMULATION -e WERROR
make -C "$S" O="$B" ARCH=arm64 olddefconfig > /dev/null
for o in DRM_VKMS INPUT_UINPUT DRM_DISPLAY_DP_AUX_CHARDEV DRM_FBDEV_EMULATION WERROR DRM_GEM_SHMEM_HELPER; do
	printf '%s=%s\n' $o "$("$S"/scripts/config --file "$B"/.config --state $o)"
done
make -C "$S" O="$B" ARCH=arm64 -j8 Image modules > "$B"/build.log 2>&1
rc=$?
echo "kernel build exit=$rc warning_lines=$(grep -c 'warning:' "$B"/build.log) error_lines=$(grep -c 'error:' "$B"/build.log)"
[ $rc -eq 0 ] || { tail -20 "$B"/build.log; exit $rc; }
make -C "$B" M="$H"/mod ARCH=arm64 W=1 modules > "$B"/mod.log 2>&1
rc=$?
echo "harness modules exit=$rc warning_lines=$(grep -c 'warning:' "$B"/mod.log)"
tail -5 "$B"/mod.log
sha256sum "$B"/arch/arm64/boot/Image "$B"/drivers/media/i2c/pr2000.ko "$S"/drivers/media/i2c/pr2000.c
exit $rc
