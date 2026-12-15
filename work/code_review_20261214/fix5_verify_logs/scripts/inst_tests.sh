#!/bin/bash
# NOTE: the test e-mail address of the throwaway repos is replaced by <TEST-EMAIL> in this copy.
# install_vm.sh tests. All writes are below ~/kernel/review/build-verify6 and ~/kernel/review/verify6.
set -u
BV=$HOME/kernel/review/build-verify6
SRC=$BV/in/linux-6.18
IV=$SRC/drivers/media/i2c/generator/install_vm.sh
ACK=$HOME/kernel/review/verify6
snap(){ (cd "$1" && find . -path ./.git -prune -o -print | LC_ALL=C sort | while read -r f; do if [ -f "$f" ]; then echo "$(sha256sum < "$f" | cut -c1-64) $f"; else echo "dir $f"; fi; done) | sha256sum | cut -c1-64; }
mkfake(){ # $1 case name -> fake HOME with a worktree copy of drivers/media/i2c Kconfig+Makefile
  FH=$BV/fakehome_$1; rm -rf "$FH"; W=$FH/kernel/review/wt; mkdir -p "$W/drivers/media/i2c"
  (cd "$ACK" && git show HEAD:drivers/media/i2c/Kconfig) > "$W/drivers/media/i2c/Kconfig"
  (cd "$ACK" && git show HEAD:drivers/media/i2c/Makefile) > "$W/drivers/media/i2c/Makefile"
  (cd "$W" && git init -q . && git add -A && git -c user.name=t -c user.email=<TEST-EMAIL> commit -qm base) ; }
run(){ # $1 label
  before=$(snap "$W"); HOME=$FH bash "$IV" "$SRC" "$W" > "$BV/o.txt" 2> "$BV/e.txt"; rc=$?; after=$(snap "$W")
  echo "[$1] exit=$rc worktree=$([ "$before" = "$after" ] && echo UNCHANGED || echo CHANGED) snap_before=${before:0:16} snap_after=${after:0:16}"
  echo "  stdout: $(tr '\n' '|' < "$BV/o.txt" | cut -c1-300)"; echo "  stderr: $(tr '\n' '|' < "$BV/e.txt" | cut -c1-400)"; }
echo "# K1 Kconfig idx None: remove all config VIDEO_ names after VIDEO_LT8918 in the menu (rename them to AAA_)"
mkfake k1; python3 -I - "$W/drivers/media/i2c/Kconfig" <<'PY'
import sys,re
p=sys.argv[1]; k=open(p).read().split('\n'); s=k.index('menu "Video decoders"'); e=k.index('endmenu',s)
for i in range(s,e):
    m=re.match(r'config (\S+)$',k[i])
    if m and m.group(1)>'VIDEO_LT8918': k[i]='config AAA_'+m.group(1)
open(p,'w').write('\n'.join(k))
PY
(cd "$W" && git add -A && git -c user.name=t -c user.email=<TEST-EMAIL> commit -qm k1); run K1_kconfig_none
echo "# K2 Kconfig idx None for VIDEO_PR2000 only"
mkfake k2; python3 -I - "$W/drivers/media/i2c/Kconfig" <<'PY'
import sys,re
p=sys.argv[1]; k=open(p).read().split('\n'); s=k.index('menu "Video decoders"'); e=k.index('endmenu',s)
for i in range(s,e):
    m=re.match(r'config (\S+)$',k[i])
    if m and m.group(1)>'VIDEO_PR2000': k[i]='config AAA_'+m.group(1)
open(p,'w').write('\n'.join(k))
PY
run K2_kconfig_none_pr2000
echo "# M1 Makefile None: no obj line with a VIDEO_ name"
mkfake m1; sed -i '/obj-\$(CONFIG_VIDEO_/d' "$W/drivers/media/i2c/Makefile"; run M1_makefile_none
echo "# M2 Makefile None for VIDEO_PR2000 only (remove VIDEO_ names > VIDEO_PR2000)"
mkfake m2; python3 -I - "$W/drivers/media/i2c/Makefile" <<'PY'
import sys,re
p=sys.argv[1]; m=open(p).read().split('\n')
m=[l for l in m if not (re.match(r'obj-\$\(CONFIG_(\S+)\)',l) and re.match(r'obj-\$\(CONFIG_(\S+)\)',l).group(1).startswith('VIDEO_') and re.match(r'obj-\$\(CONFIG_(\S+)\)',l).group(1)>'VIDEO_PR2000')]
open(p,'w').write('\n'.join(m))
PY
run M2_makefile_none_pr2000
echo "# N1 Kconfig without the line menu \"Video decoders\""
mkfake n1; sed -i 's/^menu "Video decoders"$/menu "Video decoderz"/' "$W/drivers/media/i2c/Kconfig"; grep -c '^menu "Video decoders"$' "$W/drivers/media/i2c/Kconfig"; run N1_no_menu
echo "# N1b Kconfig with menu but without endmenu after it is not possible to make simply; skipped"
echo "# S1 review root refused"
mkfake s1; HOME=$FH bash "$IV" "$SRC" "$FH/kernel/review" > /dev/null 2> "$BV/e.txt"; echo "[S1_review_root] exit=$? stderr: $(cat "$BV/e.txt")"
echo "# G1 good run on the fake worktree, then a second run"
mkfake g1; run G1_good; run G1_second
(cd "$W" && git diff --stat)
