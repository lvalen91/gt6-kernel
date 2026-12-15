#!/bin/bash
set -u
P=$1; S=$2; G=$P/linux-6.18/drivers/media/i2c/generator; I2C=$P/linux-6.18/drivers/media/i2c
T=$S/gt2; rm -rf "$T"; mkdir -p "$T"
setup() { rm -rf "$T/g" "$T/o" "$T/re"; mkdir -p "$T/g" "$T/o" "$T/re/kernel/pr2000" "$T/re/kernel/lt8918" "$T/re/vendor/ais_camera"; cp "$G/gen_cam_tables.py" "$G/pr2000.c.in" "$G/lt8918.c.in" "$G/comment_overrides.tsv" "$T/g/"; for f in kernel/pr2000/spec_registers.tsv kernel/lt8918/spec_registers.tsv vendor/ais_camera/register_tables.tsv; do cp "$P/re/$f" "$T/re/$f"; done; }
gen() { python3 -I "$T/g/gen_cam_tables.py" "$T/re" "$T/g/pr2000.c.in" "$T/o/pr2000.c" "$T/g/lt8918.c.in" "$T/o/lt8918.c" > "$T/o/gen_out.tsv"; echo "generator exit=$?"; echo "C files: $(ls "$T/o" | grep '\.c$' | tr '\n' ' ')"; }
# ed <step> <python expr using old>
ed() { python3 -I -c '
import sys
p,step,expr=sys.argv[1:4]
L=open(p,newline="",encoding="utf-8").read().split("\n"); h=L[0].split("\t"); ci=h.index("value/mask"); n=0
for i,l in enumerate(L[1:],1):
    c=l.split("\t")
    if c[0]==step:
        old=c[ci]; c[ci]=eval(expr,{"old":old}); print("step",step,"old",ascii(old),"new",ascii(c[ci])); L[i]="\t".join(c); n+=1
assert n==1
open(p,"w",newline="",encoding="utf-8").write("\n".join(L))' "$T/re/kernel/lt8918/spec_registers.tsv" "$1" "$2"; }
echo "=== V3 (redo) msleep with Arabic-Indic digits at step 6"; setup; ed 6 '"msleep(" + "".join(chr(0x660+int(d)) for d in old[7:-1]) + ")"'; gen
echo "=== V3c control: msleep(10) unchanged -> equal"; setup; ed 6 'old'; gen; cmp "$T/o/lt8918.c" "$I2C/lt8918.c"; echo "cmp exit=$?"
echo "=== V7 computed W cell with an inner newline before ';' at step 95"; setup; ed 95 '"W 0x10 if A\nB; x"'; gen
[ -f "$T/o/lt8918.c" ] && grep -n -A1 'LT8918_C(0x33, 95)' "$T/o/lt8918.c"
echo "=== V8 computed W cell with '*/' at a step without override (step 95 override removed)"; setup; printf 'device\tstep\tcomment text\tevidence\n' > "$T/g/comment_overrides.tsv"; ed 95 '"W 0x10 */ x"'; gen
[ -f "$T/o/lt8918.c" ] && grep -n 'LT8918_C(0x33, 95)' "$T/o/lt8918.c"
echo "=== V9 computed W cell with non-ASCII text, no override"; setup; printf 'device\tstep\tcomment text\tevidence\n' > "$T/g/comment_overrides.tsv"; ed 95 '"W 0x10 ٩"'; gen
[ -f "$T/o/lt8918.c" ] && LC_ALL=C grep -c '[^ -~	]' "$T/o/lt8918.c"
rm -rf "$T"
