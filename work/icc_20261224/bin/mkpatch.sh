#!/bin/bash
# SPDX-License-Identifier: GPL-2.0-only
# Make a mail-format patch from two trees, without a git commit.
# usage: mkpatch.sh <dir with a/ and b/> <subject line> <body file> <date> <out.patch>
set -euo pipefail
dir="$1"; subject="$2"; body="$3"; date="$4"; out="$5"
author="GT6 Port Maintainer <gt6-port@example.org>"
tmp="$(mktemp)"
(cd "$dir" && git diff --no-index --no-prefix --abbrev=12 a b > "$tmp") || true
# new files: git gives "diff --git b/x b/x"; use the normal "a/x b/x" form
sed -i.bak -E 's|^diff --git b/(.*) b/(.*)$|diff --git a/\1 b/\2|' "$tmp"
rm -f "$tmp.bak"
{
	echo "From 0000000000000000000000000000000000000000 Mon Sep 17 00:00:00 2001"
	echo "From: $author"
	echo "Date: $date"
	echo "Subject: $subject"
	echo
	cat "$body"
	echo
	echo "Signed-off-by: $author"
	echo "---"
	git apply --stat --summary "$tmp"
	echo
	cat "$tmp"
} > "$out"
rm -f "$tmp"
