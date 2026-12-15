#!/bin/bash
# usage: PII_NAME=<account name> pii.sh <root>...   PII search with /usr/bin/grep. Prints the exit code of each grep (1 = no match).
G=/usr/bin/grep
run() { local name=$1; shift; echo "== $name"; "$@" > /tmp/.pii_out_$$ 2>&1; local rc=$?; cut -c1-220 /tmp/.pii_out_$$ | head -15; echo "grep_exit=$rc lines=$(wc -l < /tmp/.pii_out_$$)"; rm -f /tmp/.pii_out_$$; }
echo "roots: $*"
run "host or VM account name (case-insensitive, from the variable PII_NAME)" $G -rniI "${PII_NAME:?set PII_NAME}" "$@"
run "VM home suffix '.guest'" $G -rnI '\.guest' "$@"
run "'/Users/'" $G -rnI '/Users/' "$@"
run "'/private/tmp' or '/var/folders'" $G -rnIE '/private/tmp|/var/folders' "$@"
run "'GT6_capture_20261209'" $G -rnI 'GT6_capture_20261209' "$@"
run "emails other than gt6-port@example.org" bash -c "$G -rnoIE '[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\.[A-Za-z0-9-]+)*\.[A-Za-z]{2,}' \"\$@\" | $G -v 'gt6-port@example.org'" _ "$@"
run "IPv4 literals" $G -rnoIE '\b([0-9]{1,3}\.){3}[0-9]{1,3}\b' "$@"
run "GPS, SSID, BSSID words" $G -rniIE 'latitude|longitude|\bgps\b|\bssid\b|bssid' "$@"
run "MAC-like" $G -rnoIE '\b([0-9a-f]{2}:){5}[0-9a-f]{2}\b' "$@"
run "VIN-like 17-char tokens with letters and digits" bash -c "$G -rnoIE '\b[A-HJ-NPR-Z0-9]{17}\b' \"\$@\" | $G -E ':[^:]*[A-Z][^:]*\$' | $G -E ':[^:]*[0-9]'" _ "$@"
run "person-name lines (Signed-off-by, From:, Author:)" $G -rnIE 'Signed-off-by|^From: |Author:|Co-developed-by|Reported-by' "$@"
