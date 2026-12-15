#!/bin/bash
# Copy the camera input drivers into a review worktree and add the Kconfig
# and Makefile entries. Run this script in the Lima VM gt6-dev.
#
# usage: install_vm.sh <src dir> <review worktree>
#
# <src dir>: a copy of the project dir linux-6.18/ in the VM.
# <review worktree>: a git worktree below ~/kernel/review/.
# The script writes only into the review worktree.
# The script does not write into ~/kernel/trees/ack-6.18.
# The script finds the Kconfig and Makefile positions before it copies a file.
# If it finds an error, it stops and does not change the worktree.
set -euo pipefail
[ $# -eq 2 ] || { sed -n '5p' "$0"; exit 2; }
SRC=$(cd "$1" && pwd)
T=$(cd "$2" && pwd -P)
case $T in
"$HOME"/kernel/review/*) ;;
*) echo "refused worktree (not below ~/kernel/review/): $T" >&2; exit 2;;
esac
# Examine the input files before the script writes a file.
for f in "$SRC/drivers/media/i2c/pr2000.c" "$SRC/drivers/media/i2c/lt8918.c" \
	"$SRC/drivers/media/i2c/Kconfig.fragment" \
	"$T/drivers/media/i2c/Kconfig" "$T/drivers/media/i2c/Makefile"; do
	if [ ! -f "$f" ] || [ ! -r "$f" ]; then echo "error: no file $f" >&2; exit 1; fi
done
# The Python part writes the new Kconfig and Makefile into a temporary dir.
# It does not write into the worktree. It stops when it finds no position.
X=$(mktemp -d)
trap 'rm -rf "$X"' EXIT
python3 -I - "$SRC/drivers/media/i2c/Kconfig.fragment" "$T/drivers/media/i2c/Kconfig" \
	"$T/drivers/media/i2c/Makefile" "$X/Kconfig" "$X/Makefile" <<'PY'
import re, sys
frag, kc, mk, kc_out, mk_out = sys.argv[1:]
blocks = {}
cur = None
for line in open(frag):
    m = re.match(r'config (\S+)', line)
    if m:
        cur = m.group(1); blocks[cur] = []
    blocks[cur].append(line)
k = open(kc).read().split('\n')
if any(l.startswith('config VIDEO_PR2000') for l in k):
    print('Kconfig already patched')
else:
    # Do not continue without the menu lines. Give a message, not a traceback.
    menu = 'menu "Video decoders"'
    if menu not in k:
        sys.exit('error: no line %s in %s' % (menu, kc))
    start = k.index(menu)
    if 'endmenu' not in k[start:]:
        sys.exit('error: no line endmenu after the line %s in %s' % (menu, kc))
    end = k.index('endmenu', start)
    for name, body in sorted(blocks.items()):
        body = ''.join(body).rstrip('\n').split('\n') + ['']
        idx = None
        for i in range(start, end):
            m = re.match(r'config (\S+)$', k[i])
            if m and m.group(1) > name:
                idx = i; break
        if idx is None:
            # Do not write the Kconfig file without a position for the block.
            sys.exit('error: no position for config %s in the menu "Video decoders" of %s' % (name, kc))
        k[idx:idx] = body
        end += len(body)
    open(kc_out, 'w').write('\n'.join(k))
m = open(mk).read().split('\n')
if any('CONFIG_VIDEO_PR2000' in l for l in m):
    print('Makefile already patched')
else:
    for name, obj in (('VIDEO_LT8918', 'lt8918.o'), ('VIDEO_PR2000', 'pr2000.o')):
        for i, l in enumerate(m):
            mm = re.match(r'obj-\$\(CONFIG_(\S+)\)', l)
            if mm and mm.group(1).startswith('VIDEO_') and mm.group(1) > name:
                m.insert(i, 'obj-$(CONFIG_%s) += %s' % (name, obj)); break
        else:
            # Do not write the Makefile without a position for the line.
            sys.exit('error: no position for the line obj-$(CONFIG_%s) in %s' % (name, mk))
    open(mk_out, 'w').write('\n'.join(m))
PY
# The positions are known. Copy the files into the worktree.
# The script does not copy gt6-camera-inputs.dtsi. The project file holds the
# state after the patch soc_camera/0006. It needs the nodes of that patch.
cp "$SRC/drivers/media/i2c/pr2000.c" "$SRC/drivers/media/i2c/lt8918.c" "$T/drivers/media/i2c/"
mkdir -p "$T/Documentation/devicetree/bindings/media/i2c"
for f in techpoint,pr2000.yaml lontium,lt8918.yaml; do
	if [ -f "$SRC/Documentation/devicetree/bindings/media/i2c/$f" ]; then
		cp "$SRC/Documentation/devicetree/bindings/media/i2c/$f" "$T/Documentation/devicetree/bindings/media/i2c/"
	fi
done
for f in Kconfig Makefile; do
	if [ -f "$X/$f" ]; then cp "$X/$f" "$T/drivers/media/i2c/$f"; fi
done
cd "$T" && git diff --stat drivers/media/i2c/Kconfig drivers/media/i2c/Makefile && git diff drivers/media/i2c/Makefile
