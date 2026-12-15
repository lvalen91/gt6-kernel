#!/bin/bash
# Compare the sha256 list of the project with the baseline list.
# usage: sha_compare.sh <project dir> <scratch dir>
P=$1; S=$2
cd "$P" || exit 2
(find linux-6.18 boot re work/ste_audit -type f -not -name .DS_Store -print0 | sort -z | xargs -0 shasum -a 256
 shasum -a 256 HANDOFF.md AGENTS.md DECISIONS.md CLAUDE.md) > "$S/base/sha_after.txt"
echo "files before=$(wc -l < "$S/base/sha_before.txt" | tr -d ' ') after=$(wc -l < "$S/base/sha_after.txt" | tr -d ' ')"
echo "--- files with a different sha256 (or new, or removed)"
diff "$S/base/sha_before.txt" "$S/base/sha_after.txt" | grep '^[<>]' | awk '{print $3}' | sort | uniq -c
echo "--- count of changed files for each root"
for r in boot/ linux-6.18/0 linux-6.18/soc_camera linux-6.18/drivers linux-6.18/arch linux-6.18/Documentation linux-6.18/ re/ work/ste_audit/; do
	n=$(diff "$S/base/sha_before.txt" "$S/base/sha_after.txt" | grep '^>' | awk '{print $3}' | grep -c "^$r")
	echo "$r changed=$n"
done
echo "--- changed files that are not in the generator dir, by extension"
diff "$S/base/sha_before.txt" "$S/base/sha_after.txt" | grep '^>' | awk '{print $3}' | grep -v '/generator/' | sed 's/.*\.//' | sort | uniq -c
echo "--- patch 0003"
shasum -a 256 linux-6.18/0003-media-i2c-add-pr2000-and-lt8918.patch
echo "--- rule files and old audit TSVs"
for f in HANDOFF.md AGENTS.md DECISIONS.md CLAUDE.md work/ste_audit/platform_changes.tsv work/ste_audit/re_changes.tsv work/ste_audit/residual_changes.tsv work/ste_audit/linux618_changes.tsv work/ste_audit/docs_changes.tsv; do
	if [ "$(grep " $f\$" "$S/base/sha_before.txt")" = "$(grep " $f\$" "$S/base/sha_after.txt")" ]; then echo "EQUAL $f"; else echo "DIFFERENT $f"; fi
done
echo "--- .git dir in the project"
ls -d .git 2>&1 | sed 's/.*: //'
