#!/bin/bash
# Make the GT6-CAR recovery_a test image 2 (header v2, D49, D50) on the host,
# then run the ABL contract checker and the extra checks.
# Usage: bash make_image.sh   (run in boot/net_thermal_recovery_a/)
# Inputs in this folder: Image, sm6125-aucar-gt6.dtb, initramfs.cpio.gz
# Tool: AOSP mkbootimg (~/.local/android-boot-tools/mkbootimg.py)
set -euo pipefail
cd "$(dirname "$0")"

ROOT=/Volumes/stuff/projects/GT6-Kernel
CHECK=$ROOT/work/work_abl/abl_contract_check.py

# Common items. console=tty0 is last, thus /dev/console is the framebuffer.
# panic=10 and hw_protection=reboot give a restart, and the PON reboot
# mode (mode-normal) makes it a normal boot (D50).
BASE="console=ttyMSM0,115200n8 console=tty0"
TAIL="clk_ignore_unused pd_ignore_unused fbcon=font:TER16x32 panic=10 hw_protection=reboot loglevel=7 printk.devkmsg=on"
CMD="$BASE earlycon=qcom_geni,0x4a90000 $TAIL"

# mkbootimg.py imports gki.generate_gki_certificate. Only header v4 uses it.
# Give a stub module in a temporary folder; it raises an error if it is called.
MKBOOTIMG=$HOME/.local/android-boot-tools/mkbootimg.py
STUB=$(mktemp -d)
trap 'rm -rf "$STUB"' EXIT
mkdir -p "$STUB/gki"
: > "$STUB/gki/__init__.py"
printf 'def generate_gki_certificate(*a, **k):\n    raise RuntimeError("GKI certificate is for header v4 only")\n' \
	> "$STUB/gki/generate_gki_certificate.py"

mk() {
	local out=$1 cmd=$2
	PYTHONPATH="$STUB" python3 "$MKBOOTIMG" --header_version 2 --pagesize 4096 \
		--base 0x40000000 --kernel_offset 0x00080000 \
		--ramdisk_offset 0x01000000 --tags_offset 0x00000100 \
		--dtb_offset 0x01f00000 \
		--os_version 11.0.0 --os_patch_level 2021-09 \
		--kernel Image --ramdisk initramfs.cpio.gz \
		--dtb sm6125-aucar-gt6.dtb \
		--cmdline "$cmd" -o "$out"
}

mk gt6net_recovery_a.img "$CMD"

python3 -I "$CHECK" gt6net_recovery_a gt6net_recovery_a.img
python3 -I ../minimal_recovery_a/extra_checks.py gt6net_recovery_a gt6net_recovery_a.img

# D66: no fuse-write path. The image strings are checked here. Kernel
# symbol names are compressed in Image, so the vmlinux of the same build
# must be given in VMLINUX; the image is not usable without this check.
D66=$ROOT/work/d66_check/scan_fuse_paths.py
python3 -I "$D66" gt6net_recovery_a.img
if [ -z "${VMLINUX:-}" ]; then
	echo "D66 check FAILED: set VMLINUX to the vmlinux of this build" >&2
	exit 1
fi
python3 -I "$D66" "$VMLINUX"
