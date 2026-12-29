#!/bin/bash
# Round 8 (macpro): Python venv for dt-validate (CHECK_DTBS) and checkpatch spdxcheck.
set -euo pipefail
V=/mnt/ram/gt6_r8/venv
python3 -m venv "$V"
"$V/bin/pip" install -q dtschema==2026.12 yamllint ply GitPython
"$V/bin/python" --version
"$V/bin/pip" list 2> /dev/null | grep -iE "^(dtschema|jsonschema|pylibfdt|yamllint|ply|GitPython|ruamel.yaml) "
command -v "$V/bin/dt-validate"
echo "m0 done"
