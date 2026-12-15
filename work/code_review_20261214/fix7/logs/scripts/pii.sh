#!/bin/bash
# PII search. usage: pii.sh <project dir> <name pattern file>
# The pattern file holds the account names (one fixed string for each line).
# The script does not print the names.
P=$1; N=$2
cd "$P" || exit 2
T="work/code_review_20261214/fix7 linux-6.18/drivers/media/i2c/generator work/ste_audit/revert_rule_1_1.tsv HANDOFF.md $(sed 1d work/code_review_20261214/fix7/logs/A3_changed_cells.tsv | cut -f1 | sort -u | tr '\n' ' ')"
echo "targets: $T"
echo "--- Q1 account names (VM account name and host user name; the two names are equal), fixed strings, case ignored"
# shellcheck disable=SC2086 # The list holds paths without spaces.
grep -rIl -i -F -f "$N" $T; echo "exit=$?"
echo "--- Q2 the upstream person name, case ignored"
# shellcheck disable=SC2086
grep -rIn -i '<PERSON-REDACTED>' $T | grep -v 'logs/scripts/pii.sh\|logs/Q01_pii.log'; echo "exit=$?"
echo "--- Q3 email addresses other than gt6-port@example.org"
# shellcheck disable=SC2086
grep -rIno -E '[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\.[A-Za-z0-9-]+)*\.[A-Za-z]{2,}' $T | grep -v 'gt6-port@example\.org'; echo "exit=$?"
echo "--- Q4 control: the search finds the placeholder address in the project patch 0003"
grep -c 'gt6-port@example\.org' linux-6.18/0003-media-i2c-add-pr2000-and-lt8918.patch; echo "exit=$?"
