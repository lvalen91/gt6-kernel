#!/bin/bash
# VM tests of the fix6 changes. Run this script in the Lima VM gt6-dev.
# The script writes only into ~/kernel/review/fix6-harness and ~/kernel/review/fix6-wt.
# The script makes no commit. It removes the worktree fix6-wt at the end.
set -u
R=$HOME/kernel/review; H=$R/fix6-harness; ACK=$HOME/kernel/trees/ack-6.18; WT=$R/fix6-wt
SRC=$H/in/linux-6.18; I=drivers/media/i2c
cd "$H" || exit 1
echo "# PART A: state before"
echo "ack_head=$(git -C "$ACK" rev-parse HEAD)"
git -C "$ACK" status --porcelain > "$H/ack_status_before"; echo "ack_status_exit=$? lines=$(wc -l < "$H/ack_status_before") sha256=$(sha256sum < "$H/ack_status_before" | cut -c1-16)"
git -C "$ACK" diff HEAD | sha256sum | cut -c1-16 | sed 's/^/ack_diff_head_sha256=/'
git -C "$ACK" worktree list; ls "$R"
echo "# PART B: worktree (git worktree add --detach, no commit)"
git -C "$ACK" worktree add --detach "$WT" HEAD > "$H/wt_add.log" 2>&1; echo "worktree_add_exit=$?"
echo "wt_head=$(git -C "$WT" rev-parse HEAD) wt_status_lines=$(git -C "$WT" status --porcelain | wc -l)"
snap(){ (cd "$WT" && find . -path ./.git -prune -o -type f -print | LC_ALL=C sort | xargs -d '\n' sha256sum) > "$1"; }
run(){ # $1 old|new  $2 label
	bash "$H/$1/install_vm.sh" "$SRC" "$WT" > "$H/o.txt" 2> "$H/e.txt"; rc=$?
	tb=no; grep -q Traceback "$H/e.txt" && tb=yes
	echo "[$2 $1] exit=$rc traceback=$tb"
	echo "    stdout=$(tr '\n' '|' < "$H/o.txt" | cut -c1-400)"; echo "    stderr=$(tr '\n' '|' < "$H/e.txt" | cut -c1-400)"; }
reset_wt(){ git -C "$WT" checkout -q -- $I/Kconfig $I/Makefile; rm -f "$WT/$I/pr2000.c" "$WT/$I/lt8918.c" \
	"$WT/Documentation/devicetree/bindings/media/i2c/techpoint,pr2000.yaml" "$WT/Documentation/devicetree/bindings/media/i2c/lontium,lt8918.yaml"
	echo "reset: wt_status_lines=$(git -C "$WT" status --porcelain | wc -l)"; }
echo "# PART C: N1 in the real worktree. The Kconfig has no line menu \"Video decoders\"."
sed -i 's/^menu "Video decoders"$/menu "Video decoderz"/' "$WT/$I/Kconfig"; echo "menu_lines=$(grep -c '^menu "Video decoders"$' "$WT/$I/Kconfig")"
snap "$H/snap0"; echo "snap0: files=$(wc -l < "$H/snap0") sha256=$(sha256sum < "$H/snap0" | cut -c1-64)"
run old N1_no_menu; snap "$H/snap1"; cmp "$H/snap0" "$H/snap1"; echo "    file list and sha256 after old: cmp exit=$? files=$(wc -l < "$H/snap1") sha256=$(sha256sum < "$H/snap1" | cut -c1-64)"
run new N1_no_menu; snap "$H/snap2"; cmp "$H/snap0" "$H/snap2"; echo "    file list and sha256 after new: cmp exit=$? files=$(wc -l < "$H/snap2") sha256=$(sha256sum < "$H/snap2" | cut -c1-64)"
git -C "$WT" status --porcelain
reset_wt
echo "# PART D: good run in the real worktree, old script and new script"
for v in new old; do
	run $v G1_good
	git -C "$WT" status --porcelain | sed 's/^/    status: /'
	(cd "$WT" && sha256sum $I/Kconfig $I/Makefile $I/pr2000.c $I/lt8918.c Documentation/devicetree/bindings/media/i2c/techpoint,pr2000.yaml Documentation/devicetree/bindings/media/i2c/lontium,lt8918.yaml) > "$H/good_$v.sums"; echo "    sums_exit=$?"
	git -C "$WT" diff > "$H/good_$v.diff"
	if [ $v = new ]; then run new G1_second_run; git -C "$WT" diff | cmp - "$H/good_new.diff"; echo "    diff after the second run against the first run: cmp exit=$?"; fi
	reset_wt
done
cmp "$H/good_old.sums" "$H/good_new.sums"; echo "cmp good_old.sums good_new.sums exit=$?"
cmp "$H/good_old.diff" "$H/good_new.diff"; echo "cmp good_old.diff good_new.diff exit=$? diff_lines=$(wc -l < "$H/good_new.diff")"
sed 's/^/    /' "$H/good_new.sums"
echo "# PART E: shellcheck and bash -n of the 6 scripts (fix6 state)"
shellcheck --version | sed -n '2p'
for f in check_equal.sh dts_test.sh install_vm.sh mkpatch_vm.sh patch_check.sh rebuild.sh; do
	shellcheck "$H/new/$f"; a=$?; bash -n "$H/new/$f"; b=$?; echo "$f shellcheck_exit=$a bash_n_exit=$b sha256=$(sha256sum < "$H/new/$f" | cut -c1-64)"
done
sed -n "/<<'PY'/,/^PY$/p" "$H/new/install_vm.sh" | sed '1d;$d' > "$H/emb.py"
python3 -I -c 'import py_compile,sys; py_compile.compile(sys.argv[1], cfile=sys.argv[2], doraise=True)' "$H/emb.py" "$H/emb.pyc"; echo "embedded python py_compile_exit=$? lines=$(wc -l < "$H/emb.py") ($(python3 --version))"
python3 -I -c 'import py_compile,sys; py_compile.compile(sys.argv[1], cfile=sys.argv[2], doraise=True)' "$H/new/gen_cam_tables.py" "$H/gen.pyc"; echo "gen_cam_tables.py py_compile_exit=$?"
echo "# PART F: cleanup and state after"
git -C "$ACK" worktree remove --force "$WT"; echo "worktree_remove_exit=$?"
git -C "$ACK" worktree prune; echo "worktree_prune_exit=$?"
git -C "$ACK" status --porcelain > "$H/ack_status_after"; cmp "$H/ack_status_before" "$H/ack_status_after"; echo "ack status before against after: cmp exit=$?"
git -C "$ACK" diff HEAD | sha256sum | cut -c1-16 | sed 's/^/ack_diff_head_sha256=/'
echo "ack_head=$(git -C "$ACK" rev-parse HEAD)"
echo "commits: git -C ack log -1 --format=%H_%ct: $(git -C "$ACK" log -1 --format=%H_%ct); reflog lines with the date of today: $(git -C "$ACK" reflog --date=short | grep -c "$(date +%Y-%m-%d)")"
[ -e "$WT" ] && echo "fix6-wt: PRESENT" || echo "fix6-wt: removed"
git -C "$ACK" worktree list
