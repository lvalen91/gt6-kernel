#!/bin/bash
# PII search. usage: pii.sh <project dir>
# The account name pattern comes from $USER at run time.
# The script prints only counts. It does not print a name or a match.
P=$1
cd "$P" || exit 2
N=${USER:?}
T="work/code_review_20261214/fix8 linux-6.18/drivers/media/i2c/generator work/ste_audit/revert_rule_1_1.tsv re/platform/04_touch/stock_driver.tsv re/platform/07_thermal_cpufreq/tsens.tsv re/kernel/lt8911exb/spec_registers.tsv"
echo "targets: $T"
echo "pattern length: ${#N} characters"
echo "--- Q1 account name (fixed string, case ignored): count of files with a hit"
# shellcheck disable=SC2086 # The list holds paths without spaces.
grep -rIl -i -F -e "$N" $T | wc -l | tr -d ' '; echo "grep exit=${PIPESTATUS[0]}"
echo "--- Q2 home dir paths (/Users/ or /home/ and a name): count of files with a hit"
# shellcheck disable=SC2086
grep -rIl -E '/(Users|home)/[A-Za-z0-9._-]+' $T | wc -l | tr -d ' '; echo "grep exit=${PIPESTATUS[0]}"
echo "--- Q3 email addresses: count of hits"
# shellcheck disable=SC2086
grep -rIoh -E '[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\.[A-Za-z0-9-]+)*\.[A-Za-z]{2,}' $T | wc -l | tr -d ' '; echo "grep exit=${PIPESTATUS[0]}"
echo "--- Q4 control: the email pattern finds the placeholder address in patch 0003 (count of hits)"
grep -oh -E '[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\.[A-Za-z0-9-]+)*\.[A-Za-z]{2,}' linux-6.18/0003-media-i2c-add-pr2000-and-lt8918.patch | wc -l | tr -d ' '
echo "--- Q5 control: the account name pattern finds the name in the output of id -un (count)"
id -un | grep -c -i -F -e "$N"
