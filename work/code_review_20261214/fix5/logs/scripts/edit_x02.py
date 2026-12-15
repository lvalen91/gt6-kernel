"""Edit lt8918.c, rebuild.sh and install_vm.sh. Each old text must occur once."""
import sys


def edit(p, pairs):
    s = open(p).read()
    for old, new in pairs:
        assert s.count(old) == 1, (p, old)
        s = s.replace(old, new)
    open(p, "w").write(s)


g = sys.argv[1]
edit(g + "/../lt8918.c", [("/* step 95: 0x10 if FlagNormalMode */", "/* step 95: 0x10 pattern mode, 0x0c normal */")])

edit(g + "/rebuild.sh", [
('''# <VM worktree>, <VM build dir>: paths in the Lima VM gt6-dev, relative to
#   the VM home dir. Each path must start with kernel/review/.
''', '''# <VM worktree>, <VM build dir>: paths in the Lima VM gt6-dev, relative to
#   the VM home dir. Each path must be a sub dir of kernel/review/.
#   The script refuses kernel/review/ itself.
'''),
('''[ $# -ge 1 ] || { sed -n '2,6p' "$0"; exit 2; }
''', '''[ $# -ge 1 ] || { sed -n '2,6p' "$0"; exit 2; }
if [ $# -gt 4 ]; then
	echo "error: too many arguments ($#, the maximum is 4)" >&2
	sed -n '4,6p' "$0" >&2
	exit 2
fi
'''),
('''		*..*|*build-ack618-*|kernel/trees/*) echo "refused path: $p" >&2; exit 2;;
		kernel/review/*) ;;
''', '''		*..*|*build-ack618-*|kernel/trees/*) echo "refused path: $p" >&2; exit 2;;
		# Refuse the review root: a path without a sub dir name.
		kernel/review/|*//*|*/./*|*/.)
			echo "refused path (not a sub dir of kernel/review/): $p" >&2; exit 2;;
		kernel/review/*) ;;
'''),
])

edit(g + "/install_vm.sh", [
('''# The script writes only into the review worktree.
# The script does not write into ~/kernel/trees/ack-6.18.
set -euo pipefail
''', '''# The script writes only into the review worktree.
# The script does not write into ~/kernel/trees/ack-6.18.
# The script finds the Kconfig and Makefile positions before it copies a file.
# If it finds an error, it stops and does not change the worktree.
set -euo pipefail
'''),
('''cp "$SRC/drivers/media/i2c/pr2000.c" "$SRC/drivers/media/i2c/lt8918.c" "$T/drivers/media/i2c/"
mkdir -p "$T/Documentation/devicetree/bindings/media/i2c"
for f in techpoint,pr2000.yaml lontium,lt8918.yaml; do
	if [ -f "$SRC/Documentation/devicetree/bindings/media/i2c/$f" ]; then
		cp "$SRC/Documentation/devicetree/bindings/media/i2c/$f" "$T/Documentation/devicetree/bindings/media/i2c/"
	fi
done
# The script does not copy gt6-camera-inputs.dtsi. The project file holds the
# state after the patch soc_camera/0006. It needs the nodes of that patch.
python3 -I - "$SRC/drivers/media/i2c/Kconfig.fragment" "$T/drivers/media/i2c/Kconfig" "$T/drivers/media/i2c/Makefile" <<'PY'
import re, sys
frag, kc, mk = sys.argv[1:]
''', '''# Examine the input files before the script writes a file.
for f in "$SRC/drivers/media/i2c/pr2000.c" "$SRC/drivers/media/i2c/lt8918.c" \\
	"$SRC/drivers/media/i2c/Kconfig.fragment" \\
	"$T/drivers/media/i2c/Kconfig" "$T/drivers/media/i2c/Makefile"; do
	if [ ! -f "$f" ] || [ ! -r "$f" ]; then echo "error: no file $f" >&2; exit 1; fi
done
# The Python part writes the new Kconfig and Makefile into a temporary dir.
# It does not write into the worktree. It stops when it finds no position.
X=$(mktemp -d)
trap 'rm -rf "$X"' EXIT
python3 -I - "$SRC/drivers/media/i2c/Kconfig.fragment" "$T/drivers/media/i2c/Kconfig" \\
	"$T/drivers/media/i2c/Makefile" "$X/Kconfig" "$X/Makefile" <<'PY'
import re, sys
frag, kc, mk, kc_out, mk_out = sys.argv[1:]
'''),
('''        k[idx:idx] = body
        end += len(body)
    open(kc, 'w').write('\\n'.join(k))
''', '''        k[idx:idx] = body
        end += len(body)
    open(kc_out, 'w').write('\\n'.join(k))
'''),
('''            if mm and mm.group(1).startswith('VIDEO_') and mm.group(1) > name:
                m.insert(i, 'obj-$(CONFIG_%s) += %s' % (name, obj)); break
    open(mk, 'w').write('\\n'.join(m))
PY
''', '''            if mm and mm.group(1).startswith('VIDEO_') and mm.group(1) > name:
                m.insert(i, 'obj-$(CONFIG_%s) += %s' % (name, obj)); break
        else:
            # Do not write the Makefile without a position for the line.
            sys.exit('error: no position for the line obj-$(CONFIG_%s) in %s' % (name, mk))
    open(mk_out, 'w').write('\\n'.join(m))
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
'''),
])
