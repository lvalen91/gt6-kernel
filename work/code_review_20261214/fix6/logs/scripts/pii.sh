#!/bin/bash
# PII scan of the fix6 output dir and the generator dir.
# usage: pii.sh <VM account name> <host user name>
# The script prints a match as file:line only. It does not print the names.
P=/Volumes/stuff/projects/GT6-Kernel; GR=/usr/bin/grep
R=("$P/work/code_review_20261214/fix6" "$P/linux-6.18/drivers/media/i2c/generator")
VMU=$1; HU=$2; T=$(mktemp -d); trap 'rm -rf "$T"' EXIT
echo "# Q01 PII scan. Roots: work/code_review_20261214/fix6 linux-6.18/drivers/media/i2c/generator"
echo "files searched: $(find "${R[@]}" -type f | wc -l | tr -d ' ')"
echo "grep exit code: 1 = no match, 0 = match, 2 = FAILED"
s(){ lbl=$1; shift; out=$($GR -rnI "$@" "${R[@]}" 2>&1); rc=$?; n=0; [ -n "$out" ] && n=$(printf '%s\n' "$out" | wc -l | tr -d ' ')
	echo "[$lbl] grep_exit=$rc matches=$n"; [ -n "$out" ] && printf '%s\n' "$out" | cut -d: -f1,2 | sed "s#$P/##" | head -20; }
s "1 VM account name (argument 1, ${#VMU} characters), grep -rnIw" -w -- "$VMU"
s "2 host user name (argument 2, ${#HU} characters), grep -rnIw" -w -- "$HU"
# The pattern has a bracket. Thus this script file gives no match.
s "3 the upstream person name of the task brief (8 characters), grep -rnIi" -i -- "g[i]ometti"
echo "[4 email addresses, grep -rIhoE, unique values]"
$GR -rIhoE "[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}" "${R[@]}" > "$T/q01" ; echo "grep_exit=$?"
sort "$T/q01" | uniq -c
$GR -v -x "gt6-port@example.org" "$T/q01"; echo "grep -v gt6-port@example.org exit=$? (1 = no other address)"
s "5 home dir paths /Users/<name> and /home/<name> (not <VM-USER>), grep -rnIE" -E -- "/Users/[A-Za-z]|/home/[a-z][a-z0-9_-]*[./]"
s "6 control: the placeholder <VM-USER>, grep -rnIF" -F -- "<VM-USER>"
