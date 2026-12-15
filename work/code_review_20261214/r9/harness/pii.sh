#!/bin/bash
# PII search. usage: pii.sh <project dir>
# The account name pattern comes from $USER at run time. The VM account name
# comes from the Lima ssh.config file at run time.
# The script prints only counts. It does not print a name or a match.
P=$1
cd "$P" || exit 2
N=${USER:?}
V=$(awk '/^ *User /{print $2; exit}' "$HOME/.lima/gt6-dev/ssh.config" 2>/dev/null)
T="work/code_review_20261214/r9 linux-6.18/drivers/media/i2c/pr2000.c linux-6.18/0003-media-i2c-add-pr2000-and-lt8918.patch linux-6.18/drivers/media/i2c/generator linux-6.18/drivers/media/i2c/open_items.tsv re/platform/05_interconnect/upstream_compare.tsv"
echo "targets: $T"
echo "files in the targets: $(find $T -type f | wc -l | tr -d ' ')"
echo "host pattern length: ${#N} characters; VM pattern length: ${#V} characters"
echo "--- Q1 host account name (fixed string, case ignored): count of files with a hit"
# shellcheck disable=SC2086 # The list holds paths without spaces.
grep -rIl -i -F -e "$N" $T | wc -l | tr -d ' '; echo "grep exit=${PIPESTATUS[0]}"
echo "--- Q2 VM account name (fixed string, case ignored): count of files with a hit"
# shellcheck disable=SC2086
grep -rIl -i -F -e "${V:?}" $T | wc -l | tr -d ' '; echo "grep exit=${PIPESTATUS[0]}"
echo "--- Q3 home dir paths (/Users/ or /home/ and a name; <VM-USER> and <HOST-USER> are not a name): count of files with a hit"
# shellcheck disable=SC2086
grep -rIl -E '/(Users|home)/[A-Za-z0-9._-]+' $T | wc -l | tr -d ' '; echo "grep exit=${PIPESTATUS[0]}"
echo "--- Q4 email addresses other than gt6-port@example.org and noreply@anthropic.com: count of hits"
# shellcheck disable=SC2086
grep -rIoh -E '[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\.[A-Za-z0-9-]+)*\.[A-Za-z]{2,}' $T | grep -v -x -F -e 'gt6-port@example.org' -e 'noreply@anthropic.com' | wc -l | tr -d ' '
echo "--- Q5 all email address hits (count), and the count of the 2 permitted addresses"
# shellcheck disable=SC2086
grep -rIoh -E '[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\.[A-Za-z0-9-]+)*\.[A-Za-z]{2,}' $T | wc -l | tr -d ' '
# shellcheck disable=SC2086
grep -rIoh -E '[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\.[A-Za-z0-9-]+)*\.[A-Za-z]{2,}' $T | grep -c -x -F -e 'gt6-port@example.org' -e 'noreply@anthropic.com'
echo "--- Q6 kernel banner lines with Copyright and no company name and no <PERSON-REDACTED> (count of lines in the console logs)"
grep -h -i 'copyright' work/code_review_20261214/r9/logs/console_*.log | grep -v -c 'PERSON-REDACTED\|Corporation'
echo "--- Q7 <PERSON-REDACTED> lines in the console logs (count; 3 for each of the 4 logs)"
grep -h -c 'PERSON-REDACTED' work/code_review_20261214/r9/logs/console_*.log | tr '\n' ' '; echo
echo "--- Q8 control: the account name pattern finds the name in the output of id -un (count)"
id -un | grep -c -i -F -e "$N"
echo "--- Q9 control: the email pattern finds the placeholder address in patch 0003 (count of hits)"
grep -oh -E '[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\.[A-Za-z0-9-]+)*\.[A-Za-z]{2,}' linux-6.18/0003-media-i2c-add-pr2000-and-lt8918.patch | wc -l | tr -d ' '
