#!/usr/bin/env bash
# Idempotent setup of the gt6-dev VM. Run inside the VM:  bash $REPO_ROOT/tools/vm/provision.sh
# Offline: apt steps are skipped when packages are present; pip installs from $SHARE/cache/pip-wheels; edl from $SHARE/cache/edl.
set -euo pipefail; REPO_ROOT=${REPO_ROOT:-$(cd "$(dirname "${BASH_SOURCE[0]}")/../.." && pwd)}
SHARE=${SHARE:-/Volumes/stuff/virtual-machines/gt6-dev-share}
CACHE=$SHARE/cache
WHEELS=$CACHE/pip-wheels
PKGS="build-essential clang lld llvm bc bison flex libssl-dev libelf-dev cpio kmod dwarves python3 python3-pip python3-venv
python3-protobuf protobuf-compiler xz-utils zstd lz4 e2fsprogs android-sdk-libsparse-utils device-tree-compiler git curl rsync
file u-boot-tools adb fastboot openssl zip unzip pigz bzip2 libusb-1.0-0 openjdk-21-jre-headless ca-certificates
cmake ninja-build python3-dev pkg-config libusb-1.0-0-dev liblzma-dev
libc6:amd64 libstdc++6:amd64 zlib1g:amd64"

# 1. amd64 multiarch (glibc for AOSP linux-x86 host tools under Rosetta)
if ! dpkg --print-foreign-architectures | grep -qx amd64; then
  sudo dpkg --add-architecture amd64
fi
if [ ! -f /etc/apt/sources.list.d/ubuntu-amd64.sources ]; then
  sudo sed -i '/^Architectures:/d; s/^Types: deb$/Types: deb\nArchitectures: arm64/' /etc/apt/sources.list.d/ubuntu.sources
  sudo tee /etc/apt/sources.list.d/ubuntu-amd64.sources >/dev/null <<'S'
Types: deb
Architectures: amd64
URIs: http://archive.ubuntu.com/ubuntu/
Suites: noble noble-updates noble-security
Components: main universe
Signed-By: /usr/share/keyrings/ubuntu-archive-keyring.gpg
S
fi

# 2. apt packages (only when something is missing)
MISSING=""
for p in $PKGS; do dpkg-query -W -f='${Status}' "$p" 2>/dev/null | grep -q "install ok installed" || MISSING="$MISSING $p"; done
if [ -n "$MISSING" ]; then
  sudo apt-get update -q
  sudo DEBIAN_FRONTEND=noninteractive apt-get install -y -q --no-install-recommends $MISSING
fi

# 3. python venv /opt/gt6-venv: protobuf runtime matching scripts/pb gencode (6.33.5); wheels cached for offline
mkdir -p "$WHEELS"
if [ ! -x /opt/gt6-venv/bin/python ]; then
  sudo python3 -m venv /opt/gt6-venv && sudo chown -R "$(id -u):$(id -g)" /opt/gt6-venv
fi
REQ_GT6="protobuf==6.33.5 six"   # six: system/update_engine/scripts (payload_info.py, paycheck.py)
if ! /opt/gt6-venv/bin/python -c "import six,google.protobuf as p,sys; sys.exit(p.__version__!='6.33.5')" 2>/dev/null; then
  ls "$WHEELS"/protobuf-6.33.5* "$WHEELS"/six-* >/dev/null 2>&1 || /opt/gt6-venv/bin/pip download -q -d "$WHEELS" $REQ_GT6
  /opt/gt6-venv/bin/pip install -q --no-index --find-links "$WHEELS" $REQ_GT6
fi

# 4. AOSP OTA host tools (linux-x86, run under Rosetta) -> /opt/otatools ; JDK (x86_64, AOSP prebuilt) -> /opt/otatools/jdk
OT=$SHARE/otatools
if [ -f "$OT/otatools.zip" ] && [ ! -f /opt/otatools/.stamp -o "$OT/otatools.zip" -nt /opt/otatools/.stamp ]; then
  sudo rm -rf /opt/otatools && sudo mkdir -p /opt/otatools && sudo chown "$(id -u):$(id -g)" /opt/otatools
  unzip -q -o "$OT/otatools.zip" -d /opt/otatools
  [ -d "$OT/extra" ] && rsync -a "$OT/extra/" /opt/otatools/
  [ -f "$OT/jdk21-linux-x86.tar.zst" ] && mkdir -p /opt/otatools/jdk && tar -C /opt/otatools/jdk --zstd -xf "$OT/jdk21-linux-x86.tar.zst"
  # Rosetta: HotSpot C2 crashes (SIGBUS) for this x86_64 JDK; C1-only wrapper. signapk needs the x86_64 JVM (libconscrypt_openjdk_jni.so is x86_64).
  mkdir -p /opt/otatools/javabin
  printf '#!/bin/sh\nexec /opt/otatools/jdk/linux-x86/bin/java -XX:TieredStopAtLevel=1 "$@"\n' > /opt/otatools/javabin/java
  chmod +x /opt/otatools/javabin/java
  touch /opt/otatools/.stamp
fi

# 5. bkerler edl: repo in $CACHE/edl (with submodules), venv /opt/edl-venv, launcher /usr/local/bin/edl
if [ ! -d "$CACHE/edl/.git" ]; then
  git clone --recurse-submodules https://github.com/bkerler/edl "$CACHE/edl"
fi
if [ ! -x /opt/edl-venv/bin/edl ]; then
  sudo rm -rf /opt/edl-venv; sudo python3 -m venv /opt/edl-venv && sudo chown -R "$(id -u):$(id -g)" /opt/edl-venv
  sudo rm -rf /opt/edl-src && sudo mkdir -p /opt/edl-src && sudo chown "$(id -u):$(id -g)" /opt/edl-src
  rsync -a --exclude .git "$CACHE/edl/" /opt/edl-src/
  # edl @2ce7cf2d: seriallib.py uses ModuleType (line 10) before its import (line 30) -> NameError at import
  f=/opt/edl-src/edlclient/Library/Connection/seriallib.py
  [ "$(grep -n ModuleType "$f" | head -1 | grep -c 'from types import')" = 1 ] || sed -i '0,/^import sys$/s//import sys\nfrom types import ModuleType/' "$f"
  if ! ls "$WHEELS"/.edl_done >/dev/null 2>&1; then
    /opt/edl-venv/bin/pip download -q -d "$WHEELS" -r /opt/edl-src/requirements.txt setuptools wheel pip
    /opt/edl-venv/bin/pip wheel -q -w "$WHEELS" --find-links "$WHEELS" -r /opt/edl-src/requirements.txt
    touch "$WHEELS/.edl_done"
  fi
  /opt/edl-venv/bin/pip install -q --no-index --find-links "$WHEELS" setuptools wheel
  /opt/edl-venv/bin/pip install -q --no-index --find-links "$WHEELS" -r /opt/edl-src/requirements.txt
  /opt/edl-venv/bin/pip install -q --no-index --find-links "$WHEELS" --no-deps --no-build-isolation /opt/edl-src
  sudo ln -sf /opt/edl-venv/bin/edl /usr/local/bin/edl
fi

# 6. environment for login shells
sudo tee /etc/profile.d/gt6-dev.sh >/dev/null <<S
export GT6=$REPO_ROOT
export GT6_SHARE=/Volumes/stuff/virtual-machines/gt6-dev-share
export OTATOOLS=/opt/otatools
S
echo "provision: OK"
