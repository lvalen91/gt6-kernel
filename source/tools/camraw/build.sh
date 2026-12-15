#!/bin/sh
# Build camraw for aarch64 Android (API 30). NDK path overridable via NDK=...
set -e
NDK="${NDK:-$HOME/Library/Android/sdk/ndk/30.0.15729638}"
CC="$NDK/toolchains/llvm/prebuilt/darwin-x86_64/bin/aarch64-linux-android30-clang"
cd "$(dirname "$0")"
"$CC" -O2 -Wall -o camraw camraw.c -ldl
file camraw
