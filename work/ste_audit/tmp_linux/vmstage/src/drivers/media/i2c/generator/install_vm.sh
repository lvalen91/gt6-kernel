#!/bin/bash
# Copy the camera input drivers into the ACK tree and hook Kconfig/Makefile.
set -euo pipefail
SRC=$HOME/Desktop/GT6_capture_20261209/software/re_drivers/linux-6.18
T=~/kernel/trees/ack-6.18
cp $SRC/drivers/media/i2c/pr2000.c $SRC/drivers/media/i2c/lt8918.c $T/drivers/media/i2c/
mkdir -p $T/Documentation/devicetree/bindings/media/i2c
for f in techpoint,pr2000.yaml lontium,lt8918.yaml; do
  [ -f $SRC/Documentation/devicetree/bindings/media/i2c/$f ] && cp $SRC/Documentation/devicetree/bindings/media/i2c/$f $T/Documentation/devicetree/bindings/media/i2c/
done
[ -f $SRC/arch/arm64/boot/dts/qcom/gt6-camera-inputs.dtsi ] && cp $SRC/arch/arm64/boot/dts/qcom/gt6-camera-inputs.dtsi $T/arch/arm64/boot/dts/qcom/
python3 - "$SRC/drivers/media/i2c/Kconfig.fragment" "$T/drivers/media/i2c/Kconfig" "$T/drivers/media/i2c/Makefile" <<'PY'
import re, sys
frag, kc, mk = sys.argv[1:]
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
    start = k.index('menu "Video decoders"'); end = k.index('endmenu', start)
    for name, body in sorted(blocks.items()):
        body = ''.join(body).rstrip('\n').split('\n') + ['']
        idx = None
        for i in range(start, end):
            m = re.match(r'config (\S+)$', k[i])
            if m and m.group(1) > name:
                idx = i; break
        k[idx:idx] = body
        end += len(body)
    open(kc, 'w').write('\n'.join(k))
m = open(mk).read().split('\n')
if any('CONFIG_VIDEO_PR2000' in l for l in m):
    print('Makefile already patched')
else:
    for name, obj in (('VIDEO_LT8918', 'lt8918.o'), ('VIDEO_PR2000', 'pr2000.o')):
        for i, l in enumerate(m):
            mm = re.match(r'obj-\$\(CONFIG_(\S+)\)', l)
            if mm and mm.group(1).startswith('VIDEO_') and mm.group(1) > name:
                m.insert(i, 'obj-$(CONFIG_%s) += %s' % (name, obj)); break
    open(mk, 'w').write('\n'.join(m))
PY
cd $T && git diff --stat drivers/media/i2c/Kconfig drivers/media/i2c/Makefile && git diff drivers/media/i2c/Makefile
