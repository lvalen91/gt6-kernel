#!/bin/bash
# Final host checks of the fix6 state. usage: final_checks.sh <scratch dir> <project dir>
# The script writes only into <scratch dir>.
set -u
S=$1; P=$2; L6=$P/linux-6.18; I2C=$L6/drivers/media/i2c; G=$I2C/generator
cd /
echo "# 1 check_equal.sh"
bash "$G/check_equal.sh" 2>&1 | sed "s#$P/##"; echo "check_equal_exit=${PIPESTATUS[0]}"
echo "# 2 xcheck.py <re> pr2000.c lt8918.c"
python3 -I "$G/xcheck.py" "$P/re" "$I2C/pr2000.c" "$I2C/lt8918.c"; echo "xcheck_exit=$?"
echo "# 3 bash -n of the 6 scripts ($(bash --version | head -1))"
for f in check_equal.sh dts_test.sh install_vm.sh mkpatch_vm.sh patch_check.sh rebuild.sh; do bash -n "$G/$f"; echo "$f bash_n_exit=$?"; done
echo "# 4 python3 -I py_compile ($(python3 --version)); the .pyc files go into the scratch dir"
mkdir -p "$S/pyc"
sed -n "/<<'PY'/,/^PY$/p" "$G/install_vm.sh" | sed '1d;$d' > "$S/pyc/emb.py"
for f in "$G/gen_cam_tables.py" "$G/xcheck.py" "$S/pyc/emb.py"; do
	python3 -I -c 'import py_compile,sys; py_compile.compile(sys.argv[1], cfile=sys.argv[2], doraise=True)' "$f" "$S/pyc/$(basename "$f")c"
	echo "$(basename "$f") py_compile_exit=$? lines=$(wc -l < "$f" | tr -d ' ')"
done
echo "emb.py = the lines between <<'PY' and PY of install_vm.sh"
find "$G" -name __pycache__; echo "find __pycache__ exit=$? (no line above = no dir)"
echo "# 5 shasum -a 256 -c SHA256SUMS.tsv"
(cd "$G" && shasum -a 256 -c SHA256SUMS.tsv); echo "shasum_c_exit=$?"
echo "files in the generator dir: $(ls "$G" | wc -l | tr -d ' '); lines in SHA256SUMS.tsv: $(grep -c . "$G/SHA256SUMS.tsv")"
echo "# 6 files that must not change (sha256 against the X00 state)"
shasum -a 256 "$I2C/pr2000.c" "$I2C/lt8918.c" | sed "s#$P/##"
for f in check_equal.sh comment_overrides.tsv dts_test.sh gen_out.tsv lt8918.c.in mkpatch_vm.sh pr2000.c.in rebuild.sh xcheck.py; do cmp "$S/old/$f" "$G/$f"; echo "cmp old $f exit=$?"; done
(cd "$L6" && shasum -a 256 ./*.patch soc_camera/*.patch)
echo "# 7 file modes"
ls -l "$G" | awk 'NR>1{print $1, $5, $NF}'
echo "# 8 symlinks and new .md/.txt files in the scope"
find "$G" "$P/work/code_review_20261214/fix6" -type l; echo "find -type l exit=$?"
find "$G" "$P/work/code_review_20261214/fix6" \( -name '*.md' -o -name '*.txt' \); echo "find md/txt exit=$?"
