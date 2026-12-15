#!/bin/bash
# Make pr2000.c and lt8918.c again from the templates and the RE tables.
#
# usage: rebuild.sh <out dir>
#        rebuild.sh --install
#        rebuild.sh <out dir>|--install <VM worktree> <VM build dir> [log suffix]
#
# <out dir>: the script writes pr2000.c, lt8918.c and gen_out.tsv into it.
# --install: the script writes pr2000.c and lt8918.c into
#   linux-6.18/drivers/media/i2c/ and gen_out.tsv into the generator dir.
# <VM worktree>, <VM build dir>: paths in the Lima VM gt6-dev, relative to
#   the VM home dir. Each path must be a sub dir of kernel/review/.
#   The script refuses kernel/review/, the paths with //, /./, .. or
#   build-ack618-, and a /. end.
#   The worktree must have the patches 0001-0003 applied.
#   The build dir must have a .config with VIDEO_PR2000 and VIDEO_LT8918.
#   The script copies the two C files into the worktree. Then it builds the
#   two objects with W=1 and writes cam_build_<suffix>.log into the build dir.
#   The build uses 8 make jobs at most.
#
# The script does not write into ~/kernel/trees/ack-6.18.
# The script does not build in ~/kernel/build-ack618-*.
set -euo pipefail
G=$(cd "$(dirname "$0")" && pwd)
I2C=$(dirname "$G")
RE=$(cd "$G/../../../../../re" && pwd)
[ $# -ge 1 ] || { sed -n '2,6p' "$0"; exit 2; }
if [ $# -gt 4 ]; then
	echo "error: too many arguments ($#, the maximum is 4)" >&2
	sed -n '4,6p' "$0" >&2
	exit 2
fi
if [ $# -eq 2 ]; then
	echo "error: <VM worktree> without <VM build dir>" >&2
	sed -n '4,6p' "$0" >&2
	exit 2
fi
W=${2:-}; B=${3:-}; SFX=${4:-run}
if [ $# -ge 3 ]; then
	# Examine the VM paths before the script writes a file.
	for p in "$W" "$B"; do
		case $p in
		*..*|*build-ack618-*|kernel/trees/*) echo "refused path: $p" >&2; exit 2;;
		# The line above refuses each path with .. or build-ack618-, also below
		# kernel/review/.
		# Refuse the review root and the paths with //, /./ or a /. end.
		kernel/review/|*//*|*/./*|*/.)
			echo "refused path (not a sub dir of kernel/review/): $p" >&2; exit 2;;
		kernel/review/*) ;;
		*) echo "refused path (not below kernel/review/): $p" >&2; exit 2;;
		esac
	done
fi
if [ "$1" = "--install" ]; then
	O=$I2C; T=$G
else
	mkdir -p "$1"; O=$(cd "$1" && pwd); T=$O
fi
python3 -I "$G/gen_cam_tables.py" "$RE" "$G/pr2000.c.in" "$O/pr2000.c" \
	"$G/lt8918.c.in" "$O/lt8918.c" > "$T/gen_out.tsv"
echo "generated: $O/pr2000.c $O/lt8918.c $T/gen_out.tsv"
[ $# -ge 3 ] || exit 0
limactl copy "$O/pr2000.c" "$O/lt8918.c" "gt6-dev:$W/drivers/media/i2c/"
# shellcheck disable=SC2016 # The VM shell expands the variables.
limactl shell gt6-dev -- bash -lc '
W=$HOME/$1; B=$HOME/$2; L=$B/cam_build_$3.log
cd "$W" || exit 1
# Use 8 make jobs at most.
n=$(nproc)
make O="$B" ARCH=arm64 LLVM=1 -j"$(( n > 8 ? 8 : n ))" W=1 \
	drivers/media/i2c/pr2000.o drivers/media/i2c/lt8918.o > "$L" 2>&1
rc=$?
echo "exit=$rc"
echo "warning_lines=$(grep -c "warning:" "$L")"
grep -A3 "warning:\|error:" "$L" | head -60
exit $rc' rebuild "$W" "$B" "$SFX"
