#!/bin/bash
# Build the CLO ABL (edk2 LinuxLoader) for trinket in the Lima VM gt6-dev.
# Usage (in the VM): build_abl_vm.sh <edk2_tree> <out_dir> [extra make args]
# Needs: ~/abl_study/bin (python -> python2.7.18, hostcc/hostcxx wrappers)
# and ~/abl_study/clangbin/clang (wrapper: /usr/bin/clang -Wno-error
# -fno-pie -fno-pic, T4_build_env.log).
# Note (audit fix 2026-12-23): builds 3 and 4 used CLANG_BIN=$HOME/abl_study/clangbin/
# (the VM copy of this script); build 2 used CLANG_BIN=/usr/bin/.
set -u
TREE=$1
OUT=$2
shift 2
export PATH=$HOME/abl_study/bin:$PATH
mkdir -p "$OUT"
cd "$TREE" || exit 1
make all \
	BOOTLOADER_OUT="$OUT/ABL_OBJ" \
	PREBUILT_HOST_TOOLS="CC=$HOME/abl_study/bin/hostcc CXX=$HOME/abl_study/bin/hostcxx" \
	PREBUILT_PYTHON_PATH=python2 \
	CLANG_BIN=$HOME/abl_study/clangbin/ \
	CLANG_PREFIX=aarch64-linux-gnu- \
	CLANG_GCC_TOOLCHAIN= \
	TARGET_ARCHITECTURE=AARCH64 \
	VERIFIED_BOOT=0 VERIFIED_BOOT_2=1 VERIFIED_BOOT_LE=0 \
	USER_BUILD_VARIANT=0 AB_RETRYCOUNT_DISABLE=0 \
	DYNAMIC_PARTITION_SUPPORT=1 VIRTUAL_AB_OTA=0 \
	BUILD_SYSTEM_ROOT_IMAGE=0 TARGET_BOARD_TYPE_AUTO=0 \
	BUILD_USES_RECOVERY_AS_BOOT=0 \
	ABL_USE_SDLLVM=false ABL_SAFESTACK=true SAFESTACK_SUPPORTED_CLANG_VERSION=6.0 \
	BOARD_BOOTLOADER_PRODUCT_NAME=trinket \
	USERDATAIMAGE_FILE_SYSTEM_TYPE=ext4 \
	"$@"
