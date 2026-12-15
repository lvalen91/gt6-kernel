#!/bin/bash
P=/Volumes/stuff/projects/GT6-Kernel; W=$P/work/code_review_20261214; L=$W/fix5_verify_logs; G=$P/linux-6.18/drivers/media/i2c/generator
VMU=$1; HU=$2; PN=$3; GR=/usr/bin/grep
R=("$W/fix5" "$G" "$L" "$W/fix5_verify.tsv")
echo "# V8 PII scan (bash, /usr/bin/grep). Roots: work/code_review_20261214/fix5, linux-6.18/drivers/media/i2c/generator, work/code_review_20261214/fix5_verify_logs. Matches are given as file:line only. The first run under zsh FAILED (root list not split); this is the final run; it also covers fix5_verify.tsv and all logs."
s(){ lbl=$1; shift; out=$($GR -rnI "$@" "${R[@]}" 2>&1); rc=$?; n=0; [ -n "$out" ] && n=$(printf '%s\n' "$out" | wc -l | tr -d ' '); echo "[$lbl] grep exit=$rc matches=$n"; [ -n "$out" ] && printf '%s\n' "$out" | cut -d: -f1,2 | sed "s#$P/##" | head -20; }
s VM_account_name -w -- "$VMU"
s host_user_name -w -- "$HU"
s upstream_person_name -i -- "$PN"
s home_paths -E -- "/Users/[A-Za-z]|/home/[a-z][a-z0-9_-]*/"
echo "  (email unique values)"; $GR -rIhoE "[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}" "${R[@]}" | sort | uniq -c; echo "  email grep exit=${PIPESTATUS[0]}"
echo "  (ipv4 unique values)"; $GR -rIhoE "\b([0-9]{1,3}\.){3}[0-9]{1,3}\b" "${R[@]}" | sort | uniq -c; echo "  ipv4 grep exit=${PIPESTATUS[0]}"
s gps_coords -E -- "-?[0-9]{1,3}\.[0-9]{5,},[ ]?-?[0-9]{1,3}\.[0-9]{5,}"
s gps_words -i -E -- "latitude|longitude|\bgps\b|\bnmea\b"
s ssid_bssid -i -E -- "ssid|bssid"
s mac_like -i -E -- "\b([0-9a-f]{2}:){5}[0-9a-f]{2}\b"
s vin_17 -E -- "\b[A-HJ-NPR-Z0-9]{17}\b"
s person_trailers -E -- "Signed-off-by|^Author:|Co-developed-by"
