#!/bin/bash
# independent generator tests (verify8). usage: gtest.sh <project> <scratch>
set -u
P=$1; S=$2; G=$P/linux-6.18/drivers/media/i2c/generator; I2C=$P/linux-6.18/drivers/media/i2c
T=$S/gt; rm -rf "$T"; mkdir -p "$T"
setup() { rm -rf "$T/g" "$T/o" "$T/re"; mkdir -p "$T/g" "$T/o"; cp "$G/gen_cam_tables.py" "$G/pr2000.c.in" "$G/lt8918.c.in" "$G/comment_overrides.tsv" "$T/g/"; cp -R "$P/re/kernel" "$T/re_k" 2>/dev/null; mkdir -p "$T/re/kernel/pr2000" "$T/re/kernel/lt8918" "$T/re/vendor/ais_camera"; for f in kernel/pr2000/spec_registers.tsv kernel/lt8918/spec_registers.tsv vendor/ais_camera/register_tables.tsv; do cp "$P/re/$f" "$T/re/$f"; done; rm -rf "$T/re_k"; }
gen() { python3 -I "$T/g/gen_cam_tables.py" "$T/re" "$T/g/pr2000.c.in" "$T/o/pr2000.c" "$T/g/lt8918.c.in" "$T/o/lt8918.c" > "$T/o/gen_out.tsv"; echo "generator exit=$?"; echo "files: $(ls "$T/o" | tr '\n' ' ')"; }
# edit a value/mask cell of lt8918 spec by step via python (raw tab split)
ed() { python3 -I -c '
import sys
p,step,new=sys.argv[1],sys.argv[2],sys.argv[3].encode().decode("unicode_escape")
L=open(p,newline="").read().split("\n"); h=L[0].split("\t"); ci=h.index("value/mask"); n=0
for i,l in enumerate(L[1:],1):
    c=l.split("\t")
    if c[0]==step: print("old",repr(c[ci]),"new",repr(new)); c[ci]=new; L[i]="\t".join(c); n+=1
assert n==1
open(p,"w",newline="").write("\n".join(L))' "$T/re/kernel/lt8918/spec_registers.tsv" "$1" "$2"; }
echo "=== V1 good run (copy of generator dir, copy of the 3 inputs)"; setup; gen
for f in pr2000.c lt8918.c; do cmp "$T/o/$f" "$I2C/$f"; echo "cmp $f exit=$?"; done; cmp "$T/o/gen_out.tsv" "$G/gen_out.tsv"; echo "cmp gen_out.tsv exit=$?"
echo "=== V2 override text with a newline at the end (quoted csv field)"; setup
printf 'device\tstep\tcomment text\tevidence\nlt8918\t95\t"step 95: 0x10 pattern mode, 0x0c normal\n"\tx\n' > "$T/g/comment_overrides.tsv"; gen
echo "=== V2b override text 'step 95: ' + 40 printable chars (control, must pass)"; setup
printf 'device\tstep\tcomment text\tevidence\nlt8918\t95\tstep 95: %s\tx\n' "abcdefghijabcdefghijabcdefghijabcdefghij" > "$T/g/comment_overrides.tsv"; gen
echo "=== V3 msleep with Arabic-Indic digits at step 6"; setup; grep -P '^6\t' "$T/re/kernel/lt8918/spec_registers.tsv" | cut -f5,6
ed 6 'msleep(١٠٠)'; gen
echo "=== V3b msleep with fullwidth digits at step 6"; setup; ed 6 'msleep(１０)'; gen
echo "=== V4 HEX8 cell with a newline at the end at step 7 (quoted field)"; setup; grep -P '^7\t' "$T/re/kernel/lt8918/spec_registers.tsv" | cut -f5,6
python3 -I -c '
import sys
p=sys.argv[1]; L=open(p,newline="").read().split("\n"); h=L[0].split("\t"); ci=h.index("value/mask")
for i,l in enumerate(L[1:],1):
    c=l.split("\t")
    if c[0]=="7": c[ci]="\""+c[ci]+"\n\""; L[i]="\t".join(c); print("new",repr(c[ci]))
open(p,"w",newline="").write("\n".join(L))' "$T/re/kernel/lt8918/spec_registers.tsv"; gen
echo "=== V5 PR2000 HEX8 reg with trailing space"; setup
python3 -I -c '
import sys
p=sys.argv[1]; L=open(p,newline="").read().split("\n"); h=L[0].split("\t"); ci=h.index("value/mask")
c=L[1].split("\t"); c[ci]=c[ci]+" "; L[1]="\t".join(c); print("row 2 new",repr(c[ci]))
open(p,"w",newline="").write("\n".join(L))' "$T/re/kernel/pr2000/spec_registers.tsv"; gen
echo "=== V6 WRITE cell 'W 0x10\n' (quoted) at step 95 should die or be computed, not emit a line break"; setup
python3 -I -c '
import sys
p=sys.argv[1]; L=open(p,newline="").read().split("\n"); h=L[0].split("\t"); ci=h.index("value/mask")
for i,l in enumerate(L[1:],1):
    c=l.split("\t")
    if c[0]=="7": c[ci]="\"W "+c[ci]+"\n\""; L[i]="\t".join(c); print("new",repr(c[ci]))
open(p,"w",newline="").write("\n".join(L))' "$T/re/kernel/lt8918/spec_registers.tsv"; gen
[ -f "$T/o/lt8918.c" ] && grep -n -A1 'step 7[ :]' "$T/o/lt8918.c" | head -3
rm -rf "$T"
