#!/bin/bash
# Equality check of the generator output and the project drivers.
#
# usage: check_equal.sh [template dir]
#
# The script runs gen_cam_tables.py into a temporary dir. Then it compares
# the output with linux-6.18/drivers/media/i2c/pr2000.c and lt8918.c, and
# with generator/gen_out.tsv. It writes only into the temporary dir.
# [template dir]: a dir with pr2000.c.in and lt8918.c.in. The default is the
#   generator dir.
# Exit code 0: all files are equal. Exit code 1: a file is different.
set -uo pipefail
G=$(cd "$(dirname "$0")" && pwd)
I2C=$(dirname "$G")
RE=$(cd "$G/../../../../../re" && pwd) || exit 2
TPL=${1:-$G}
D=$(mktemp -d) || exit 2
trap 'rm -rf "$D"' EXIT
python3 -I "$G/gen_cam_tables.py" "$RE" "$TPL/pr2000.c.in" "$D/pr2000.c" \
	"$TPL/lt8918.c.in" "$D/lt8918.c" > "$D/gen_out.tsv" || { echo "GENERATOR FAILED"; exit 2; }
rc=0
for f in pr2000.c lt8918.c; do
	if cmp "$D/$f" "$I2C/$f"; then echo "EQUAL $f"; else echo "DIFFERENT $f"; rc=1; fi
done
if cmp "$D/gen_out.tsv" "$G/gen_out.tsv"; then echo "EQUAL gen_out.tsv"; else echo "DIFFERENT gen_out.tsv"; rc=1; fi
echo "templates=$TPL result=$rc"
exit $rc
