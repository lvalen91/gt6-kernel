#!/bin/bash
# Round 7 ICC check (R02), step 2: tool venv for checkpatch (spdxcheck.py needs
# ply and GitPython), dt_binding_check and dtbs_check (dtschema, yamllint).
set -euo pipefail
S=/mnt/ram/gt6_r7_icc
python3 --version
python3 -m venv "$S/venv"
"$S/venv/bin/pip" install --quiet dtschema yamllint ply GitPython
"$S/venv/bin/pip" list 2> /dev/null | grep -i -E '^(dtschema|yamllint|jsonschema|ruamel|ply|gitpython|pylibfdt|libfdt) '
"$S/venv/bin/dt-validate" --version || true
"$S/venv/bin/dt-doc-validate" --version || true
echo "m2 done rc=0"
