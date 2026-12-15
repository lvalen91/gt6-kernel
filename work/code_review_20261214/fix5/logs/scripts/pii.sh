#!/bin/bash
# usage: pii.sh <project dir> <account name> <person name>
# PII search. The script prints the exit code of each grep. Exit code 1 = 0 lines found.
# The patterns come from the arguments, thus this file and its log do not hold them.
P=$1; A=$2; N=$3
cd "$P" || exit 2
ROOTS="work/code_review_20261214/fix5 linux-6.18/drivers/media/i2c/generator linux-6.18/drivers/media/i2c/lt8918.c linux-6.18/0003-media-i2c-add-pr2000-and-lt8918.patch"
echo "roots: $ROOTS"
echo "files searched: $(find $ROOTS -type f | wc -l | tr -d ' ')"
echo "== 1 grep -rn <account name> (host and VM account name, ${#A} characters)"
grep -rn -- "$A" $ROOTS; echo "grep_exit=$?"
echo "== 2 grep -rni <upstream person name> (${#N} characters)"
grep -rni -- "$N" $ROOTS; echo "grep_exit=$?"
echo "== 3 grep -rnoE of email addresses, then grep -v gt6-port@example.org"
grep -rnoE '[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}' $ROOTS > /private/tmp/claude-501/-Volumes-stuff-projects-GT6-Kernel/7d84070a-9a15-4468-a241-0dc3bdca6158/scratchpad/fix5/pii_mail.$$; echo "grep_exit=$? (all addresses: $(wc -l < /private/tmp/claude-501/-Volumes-stuff-projects-GT6-Kernel/7d84070a-9a15-4468-a241-0dc3bdca6158/scratchpad/fix5/pii_mail.$$ | tr -d ' ') lines)"
grep -v 'gt6-port@example.org' /private/tmp/claude-501/-Volumes-stuff-projects-GT6-Kernel/7d84070a-9a15-4468-a241-0dc3bdca6158/scratchpad/fix5/pii_mail.$$; echo "grep_v_exit=$? (1 = no other address)"
cut -d: -f3- /private/tmp/claude-501/-Volumes-stuff-projects-GT6-Kernel/7d84070a-9a15-4468-a241-0dc3bdca6158/scratchpad/fix5/pii_mail.$$ | sort | uniq -c
rm -f /private/tmp/claude-501/-Volumes-stuff-projects-GT6-Kernel/7d84070a-9a15-4468-a241-0dc3bdca6158/scratchpad/fix5/pii_mail.$$
echo "== 4 grep -rnE of /Users/ and /home/<name> paths that are not /home/<VM-USER>"
grep -rnE '/Users/[A-Za-z]|/home/[a-z]' $ROOTS; echo "grep_exit=$?"
echo "== 5 control: the search finds the placeholder <VM-USER>: $(grep -rc -- '<VM-USER>' work/code_review_20261214/fix5/logs | awk -F: '{s+=$2} END {print s}') lines"
