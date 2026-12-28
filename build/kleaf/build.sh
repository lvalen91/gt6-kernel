#!/bin/bash
# SPDX-License-Identifier: GPL-2.0-only
#
# Reproducible Kleaf build of the GKI kernel (ACK android17-6.18,
# gki_defconfig) and of the GT6-CAR device package (in-tree vendor modules
# and DDK modules), decisions D59, D67 and D68.
#
# Run it on the build host (macpro: Fedora, x86_64). First copy these
# project folders to the host, for example:
#   rsync -a --relative build/kleaf linux-6.18 macpro:gt6_work/kleaf/in/
#
# Usage: build.sh STAGE...
#   sync      repo init and repo sync to gt6_kleaf_manifest_pinned.xml
#   verify    compare the checked-out commits with the pinned manifest
#   plain     plain GKI: ACK + K0001, //common:kernel_aarch64_dist
#   prepare   put all patches of patches.tsv, the public test key and the
#             GT6 package into the workspace (gt6 also does this)
#   symbols   make symbols/gt6 again with the Kleaf tool
#             (gt6_abi_update_symbol_list); do this after a driver change
#   gt6       GT6 GKI: ACK + all patches of patches.tsv, the D73 fragment
#             and the GT6 symbol list, //common:kernel_aarch64_dist
#   device    GT6 device package //devices/aucar/gt6:gt6_dist (needs gt6)
#   negative  control: gt6_aarch64 without the GT6 symbol list. modpost
#             must fail, because the trimmed GKI does not export the
#             GT6 symbols
#   checks    exports, built_with=DDK (VTS rule) and import checks of the
#             outputs (check_exports.py, check_built_with_ddk.py and the ACK
#             tool build/kernel/abi/check_buildtime_symbol_protection.py)
#             in $KLEAF_W/out/checks
#   all       sync verify plain gt6 device negative checks
#
# The D66 scan (work/d66_check/scan_fuse_paths.py) runs on the project
# host on a copy of vmlinux, the boot images and all modules.
#
# Environment:
#   GT6_IN             copy of the project (default $KLEAF_W/in)
#   KLEAF_W            work folder (default $HOME/gt6_work/kleaf)
#   AOSP_SECURITY_DIR  folder with the AOSP testkey.pk8 and testkey.x509.pem
#                      (default $HOME/aosp/aaos-26q4/build/make/target/product/security)
#
# To add patches (for example 0014-0019), add rows to patches.tsv. To add an
# out-of-tree driver, add a ddk_module() to BUILD.bazel and a row to DDK_SRCS.
# If new options build new in-tree modules, Kleaf lists them in an error;
# add them to gt6_modules.bzl.
#
# CAUTION: the build uses only public test keys (D68). The script does not
# make a private key. K0001 makes the GKI build copy certs/signing_key_provided.pem
# (the AOSP testkey and its certificate) to certs/signing_key.pem.

set -euo pipefail

KLEAF_W="${KLEAF_W:-$HOME/gt6_work/kleaf}"
GT6_IN="${GT6_IN:-$KLEAF_W/in}"
AOSP_SECURITY_DIR="${AOSP_SECURITY_DIR:-$HOME/aosp/aaos-26q4/build/make/target/product/security}"
WS="$KLEAF_W/ws"
OUT="$KLEAF_W/out"
LOGS="$KLEAF_W/logs"
PKG="devices/aucar/gt6"
PINNED="$GT6_IN/build/kleaf/gt6_kleaf_manifest_pinned.xml"
ACK_COMMIT=58e1a36bc54cdd07a88ad6196c92340ba2797a9f

# sha256 of the public AOSP test key files (build/make, target/product/security)
TESTKEY_PK8_SHA256=495675d32e89a149d5abe191f4e9c0e218b9068714e9b53a7c91e164a0741a23
TESTKEY_X509_SHA256=a4384ba815b9499a5ce349b4e33c1755278873fe2eac150a068823f526e6dbde

# Projects that the kernel build does not need (GBL, U-Boot, LTP, Pixel).
# Their Bazel modules are optional in build/kernel/kleaf/bzlmod/bazel.MODULE.bazel.
REPO_GROUPS="default"
for p in bootable/libbootloader external/arm-trusted-firmware external/boringssl \
	external/compiler-rt external/libufdt external/open-dice external/elfutils \
	external/googletest external/mtools external/rust/android-crates-io \
	prebuilts/fuchsia_sdk prebuilts/vmm \
	prebuilts/gcc/linux-x86/aarch64/aarch64-linux-android-4.9 \
	prebuilts/gcc/linux-x86/x86/x86_64-linux-android-4.9 \
	u-boot test/ltp devices/google/raviole; do
	REPO_GROUPS="$REPO_GROUPS,-path:$p"
done

# DDK module sources: project path (linux-6.18/...) = package path.
DDK_SRCS=(
	drivers/gpu/drm/bridge/lontium-lt8911exb.c
	drivers/input/misc/zxw-io.c
	drivers/media/i2c/pr2000.c
	drivers/media/i2c/lt8918.c
)

# Package files that build.sh copies to $WS/$PKG.
PKG_FILES=(
	BUILD.bazel
	gt6_modules.bzl
	Kconfig.ext
	gt6_device.fragment
	gt6_gki_d73_defconfig
	symbols/gt6
)

# The account name must not enter the binaries. Kleaf sets its own values
# (KBUILD_BUILD_USER=kleaf, KBUILD_BUILD_HOST=build-host) inside the actions.
export BUILD_NUMBER=gt6 KBUILD_BUILD_USER=gt6 KBUILD_BUILD_HOST=build

# D73: the fragment turns off GKI options with fuse code for other SoCs.
D73_FLAGS=(--config=release "--defconfig_fragment=//$PKG:gt6_gki_d73_defconfig")
GT6_FLAGS=("${D73_FLAGS[@]}" "--user_kmi_symbol_lists=//$PKG:gt6_kmi_symbol_list")

log() { printf '%s %s\n' "$(date -u +%FT%TZ)" "$*" | tee -a "$LOGS/build_sh.log"; }

timed() {
	# timed ID COMMAND...: run COMMAND, keep its output in $LOGS/ID.log and
	# its exit code and time in $LOGS/times.tsv.
	local id="$1"; shift
	local t0 t1 rc
	t0=$(date +%s)
	log "$id start: $*"
	set +e
	"$@" > "$LOGS/$id.log" 2>&1
	rc=$?
	set -e
	t1=$(date +%s)
	printf '%s\t%s\t%s\t%s\t%s\n' "$id" "$(date -u -d @"$t0" +%FT%TZ)" \
		"$((t1 - t0))" "$rc" "$*" >> "$LOGS/times.tsv"
	log "$id end: rc=$rc seconds=$((t1 - t0))"
	return "$rc"
}

stage_sync() {
	mkdir -p "$WS"
	cd "$WS"
	timed S01_repo_init repo init -u https://android.googlesource.com/kernel/manifest \
		-b common-android17-6.18 --no-use-superproject -g "$REPO_GROUPS"
	timed S01_repo_sync repo sync -m "$PINNED" --no-use-superproject -c -j16 \
		--no-tags --fail-fast
}

stage_verify() {
	cd "$WS"
	repo manifest -r -o "$LOGS/S02_repo_manifest_r.xml"
	python3 -I - "$PINNED" "$LOGS/S02_repo_manifest_r.xml" "$WS" <<'EOF'
import os, sys
import xml.etree.ElementTree as ET
pinned = {e.get("path"): e.get("revision")
          for e in ET.parse(sys.argv[1]).getroot().iter("project")}
actual = {e.get("path"): e.get("revision")
          for e in ET.parse(sys.argv[2]).getroot().iter("project")}
synced = [p for p in pinned if os.path.isdir(os.path.join(sys.argv[3], p))]
bad = [p for p in synced if actual.get(p) != pinned[p]]
print("pinned=%d synced=%d mismatch=%d %s" % (len(pinned), len(synced), len(bad), bad))
sys.exit(1 if bad else 0)
EOF
}

reset_common() {
	cd "$WS/common"
	git checkout -q -f "$ACK_COMMIT"
	git clean -q -f -d -x
	test "$(git rev-parse HEAD)" = "$ACK_COMMIT"
	test -z "$(git status --porcelain)"
}

apply_patch_rows() {
	# apply_patch_rows FILTER: apply the patches.tsv rows whose order matches FILTER.
	local filter="$1" order patch sha rest
	while IFS=$'\t' read -r order patch sha rest; do
		[ "$order" = "order" ] && continue
		[[ "$order" =~ $filter ]] || continue
		echo "$sha  $GT6_IN/$patch" | sha256sum -c --quiet -
		git -C "$WS/common" apply "$GT6_IN/$patch"
		log "applied $order $patch"
	done < "$GT6_IN/build/kleaf/patches.tsv"
}

install_test_key() {
	# Format conversion of the public AOSP test key (PKCS#8 DER to PEM) and
	# its certificate. No key is made.
	echo "$TESTKEY_PK8_SHA256  $AOSP_SECURITY_DIR/testkey.pk8" | sha256sum -c --quiet -
	echo "$TESTKEY_X509_SHA256  $AOSP_SECURITY_DIR/testkey.x509.pem" | sha256sum -c --quiet -
	local dst="$WS/common/certs/signing_key_provided.pem"
	openssl pkcs8 -inform DER -nocrypt -in "$AOSP_SECURITY_DIR/testkey.pk8" -out "$dst"
	cat "$AOSP_SECURITY_DIR/testkey.x509.pem" >> "$dst"
	# The key and the certificate must be one pair.
	test "$(openssl pkey -in "$dst" -pubout | sha256sum)" = \
		"$(openssl x509 -in "$AOSP_SECURITY_DIR/testkey.x509.pem" -pubkey -noout | sha256sum)"
	sha256sum "$dst" | sed "s#$HOME#~#" >> "$LOGS/testkey_sha256.txt"
}

install_package() {
	rm -rf "${WS:?}/$PKG"
	mkdir -p "$WS/$PKG/symbols"
	local f
	for f in "${PKG_FILES[@]}"; do
		cp "$GT6_IN/build/kleaf/$f" "$WS/$PKG/$f"
	done
	for f in "${DDK_SRCS[@]}"; do
		mkdir -p "$WS/$PKG/$(dirname "$f")"
		cp "$GT6_IN/linux-6.18/$f" "$WS/$PKG/$f"
		# The DDK source must be equal to the source in the patched tree.
		cmp "$WS/$PKG/$f" "$WS/common/$f"
	done
	log "package installed in $PKG"
}

dist() {
	# dist ID DESTDIR TARGET FLAGS...
	local id="$1" dest="$2" target="$3"; shift 3
	rm -rf "$dest"
	cd "$WS"
	timed "$id" tools/bazel run "$@" "$target" -- --destdir="$dest"
}

stage_plain() {
	reset_common
	apply_patch_rows '^K'
	install_test_key
	dist B01_gki_plain "$OUT/gki_plain/dist" //common:kernel_aarch64_dist --config=release
}

stage_prepare() {
	reset_common
	apply_patch_rows '.'
	install_test_key
	install_package
}

stage_symbols() {
	stage_prepare
	cd "$WS"
	timed B00_update_symbol_list tools/bazel run "${D73_FLAGS[@]}" \
		"//$PKG:gt6_abi_update_symbol_list"
	log "new list: $WS/$PKG/symbols/gt6; copy it to build/kleaf/symbols/gt6 of the project"
}

stage_gt6() {
	stage_prepare
	dist B02_gki_gt6 "$OUT/gki_gt6/dist" //common:kernel_aarch64_dist "${GT6_FLAGS[@]}"
}

stage_device() {
	install_package
	dist B03_gt6_device "$OUT/gt6/dist" "//$PKG:gt6_dist" "${GT6_FLAGS[@]}"
	# Modules with DWARF data, for the D73 check of the compiled sources.
	timed B03_unstripped tools/bazel build "${GT6_FLAGS[@]}" \
		"//$PKG:gt6_unstripped_modules_archive"
	mkdir -p "$OUT/gt6/unstripped"
	cp -f "bazel-bin/$PKG/gt6_unstripped_modules_archive/unstripped_modules.tar.gz" \
		"$OUT/gt6/unstripped/"
}

stage_negative() {
	cd "$WS"
	if timed B04_negative_no_gt6_list tools/bazel build "${D73_FLAGS[@]}" "//$PKG:gt6_aarch64"; then
		log "negative control FAILED: the build passed without the GT6 symbol list"
		return 1
	fi
	grep -E 'ERROR: modpost: .* undefined!' "$LOGS/B04_negative_no_gt6_list.log" \
		> "$LOGS/B04_undefined.txt" || true
	log "negative control: $(wc -l < "$LOGS/B04_undefined.txt") undefined-symbol errors"
}

stage_checks() {
	# Checks on the outputs of the plain, gt6 and device stages. The D66
	# scan (work/d66_check/scan_fuse_paths.py) runs on the project host.
	local clang nm xml c d m
	clang=$(sed -n 's/^CLANG_VERSION="*\([^"]*\)"*$/\1/p' "$WS/common/build.config.constants")
	nm="$WS/prebuilts/clang/host/linux-x86/clang-$clang/bin/llvm-nm"
	test -x "$nm"
	xml="${VTS_KERNEL_MODULES_XML:-$HOME/aosp/aaos-26q4/test/vts-testcase/security/avb/data/kernel-modules.xml}"
	c="$OUT/checks"
	rm -rf "$c"
	mkdir -p "$c/mods/gki" "$c/mods/vendor" "$c/mods/ddk"
	# Sort the device dist modules: GKI modules (in the GKI dist), the four
	# DDK modules, and the in-tree vendor modules.
	for m in "$OUT"/gt6/dist/*.ko; do
		case "$(basename "$m")" in
		lontium-lt8911exb.ko|zxw-io.ko|pr2000.ko|lt8918.ko) ln "$m" "$c/mods/ddk/" ;;
		*) if [ -e "$OUT/gki_gt6/dist/$(basename "$m")" ]; then
			ln "$m" "$c/mods/gki/"
		   else
			ln "$m" "$c/mods/vendor/"
		   fi ;;
		esac
	done
	ls "$c/mods/gki" | wc -l > "$c/C00_module_counts.txt"
	ls "$c/mods/vendor" | wc -l >> "$c/C00_module_counts.txt"
	ls "$c/mods/ddk" | wc -l >> "$c/C00_module_counts.txt"
	for d in gki_plain gki_gt6; do
		# awk reads all input: with pipefail, "grep -m1" ends the script (SIGPIPE).
		strings -a "$OUT/$d/dist/vmlinux" | awk '/^Linux version / && !n++' \
			> "$c/C01_banner_$d.txt"
	done
	set +e
	python3 -I "$GT6_IN/build/kleaf/check_exports.py" "$nm" "$OUT/gki_plain/dist" \
		"$OUT/gki_gt6/dist" "$WS/$PKG/symbols/gt6" \
		"$GT6_IN"/build/kleaf/patches/F0005-*.patch "$c/C02_exports.tsv" > "$c/C02.out" 2>&1
	echo "rc=$?" >> "$c/C02.out"
	python3 -I "$GT6_IN/build/kleaf/check_built_with_ddk.py" "$xml" "$c/C03_built_with_ddk.tsv" \
		gki="$c/mods/gki" vendor="$c/mods/vendor" ddk="$c/mods/ddk" > "$c/C03.out" 2>&1
	echo "rc=$?" >> "$c/C03.out"
	# Imports of the unsigned modules (vendor and DDK) against the symbol
	# list of the trimmed GKI. C05 is the control with the plain GKI list:
	# it must fail with the GT6 symbols.
	PATH="${nm%/*}:$PATH" python3 "$WS/build/kernel/abi/check_buildtime_symbol_protection.py" \
		--print-unsigned-modules \
		--abi-symbol-list "$OUT/gki_gt6/dist/abi_symbollist.raw" \
		"$c/mods" > "$c/C04.out" 2>&1
	echo "rc=$?" >> "$c/C04.out"
	PATH="${nm%/*}:$PATH" python3 "$WS/build/kernel/abi/check_buildtime_symbol_protection.py" \
		--abi-symbol-list "$OUT/gki_plain/dist/abi_symbollist.raw" \
		"$c/mods" > "$c/C05.out" 2>&1
	echo "rc=$?" >> "$c/C05.out"
	set -e
}

mkdir -p "$LOGS" "$OUT"
[ "$#" -gt 0 ] || { sed -n '2,45p' "$0"; exit 2; }
for s in "$@"; do
	case "$s" in
	all) set -- sync verify plain gt6 device negative checks ;;
	esac
done
for s in "$@"; do
	case "$s" in
	sync|verify|plain|prepare|symbols|gt6|device|negative|checks) "stage_$s" ;;
	*) echo "unknown stage: $s" >&2; exit 2 ;;
	esac
done
