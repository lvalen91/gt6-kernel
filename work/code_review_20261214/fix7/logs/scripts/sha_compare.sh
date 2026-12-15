#!/bin/bash
# Compare the sha256 lists before and after the changes.
# usage: sha_compare.sh <project dir> <scratch dir>
# <scratch dir>/base/sha_before.txt is the baseline list.
# <scratch dir>/changed_files.txt lists the TSVs of logs/A3_changed_cells.tsv.
P=$1; S=$2
cd "$P" || exit 2
B=$S/base/sha_before.txt; A=$S/base/sha_after.txt
G=linux-6.18/drivers/media/i2c/generator
{ find linux-6.18 boot re -type f ! -name .DS_Store -print0 | sort -z | xargs -0 shasum -a 256
  shasum -a 256 HANDOFF.md AGENTS.md CLAUDE.md DECISIONS.md work/ste_audit/*.tsv; } > "$A"
echo "# T5: sha256 before and after (linux-6.18/, boot/, re/, HANDOFF.md, AGENTS.md, CLAUDE.md, DECISIONS.md, work/ste_audit/*.tsv)"
echo "files before: $(wc -l < "$B" | tr -d ' ') files after: $(wc -l < "$A" | tr -d ' ')"
echo "## section 1: changed or new files (after values)"
diff "$B" "$A" | grep '^>'
echo "## section 2: changed files outside the permitted set"
diff "$B" "$A" | grep '^>' | awk '{print $3}' | grep -v -x -F -f "$S/changed_files.txt" |
	grep -v -x -e "$G/gen_cam_tables.py" -e "$G/patch_check.sh" -e "$G/rebuild.sh" \
		-e "$G/SHA256SUMS.tsv" -e HANDOFF.md -e work/ste_audit/revert_rule_1_1.tsv
echo "grep exit=$? (1 = no file outside the set)"
echo "## section 3: changed kernel source, patch, template, Kconfig or boot/ files"
diff "$B" "$A" | grep '^[<>]' | grep -E '\.(c|h|dts|dtsi|yaml|patch|in|fragment|img|cfg)$|  boot/|Kconfig|Makefile'
echo "grep exit=$? (1 = none)"
echo "## section 4: boot/ files in the before list: $(grep -c '  boot/' "$B"); boot/ lines in the diff: $(diff "$B" "$A" | grep -c '  boot/')"
echo "## patch 0003"
grep -h '0003-media' "$B" "$A"
echo "## old audit TSVs and rule files"
for f in AGENTS.md CLAUDE.md DECISIONS.md work/ste_audit/docs_changes.tsv work/ste_audit/linux618_changes.tsv \
	work/ste_audit/platform_changes.tsv work/ste_audit/re_changes.tsv work/ste_audit/residual_changes.tsv \
	$G/comment_overrides.tsv linux-6.18/drivers/media/i2c/pr2000.c linux-6.18/drivers/media/i2c/lt8918.c; do
	b=$(grep "  $f\$" "$B" | cut -c1-64); a=$(grep "  $f\$" "$A" | cut -c1-64)
	if [ -n "$a" ] && [ "$a" = "$b" ]; then echo "EQUAL $f $a"; else echo "DIFFERENT $f"; fi
done
