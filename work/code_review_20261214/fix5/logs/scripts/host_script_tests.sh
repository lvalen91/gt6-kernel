#!/bin/bash
# usage: host_script_tests.sh <project dir> <dir with the fix4 generator files> <work dir>
# Tests of rebuild.sh (W5.5, W5.6) and install_vm.sh (W5.8, W5.9).
# The tests use stubs for limactl, make and nproc. They do not use the VM.
P=$1; OLD=$2; X=$3
G=$P/linux-6.18/drivers/media/i2c/generator
rm -rf "$X"; mkdir -p "$X/stub" "$X/mirror_old/linux-6.18/drivers/media/i2c/generator"
X=$(cd "$X" && pwd -P)
# A mirror tree for the fix4 scripts. rebuild.sh finds re/ from its own path.
# The mirror holds real copies of the 3 RE tables (no symlink).
cp "$OLD"/* "$X/mirror_old/linux-6.18/drivers/media/i2c/generator/"
for f in kernel/pr2000/spec_registers.tsv kernel/lt8918/spec_registers.tsv vendor/ais_camera/register_tables.tsv; do
	mkdir -p "$X/mirror_old/re/$(dirname $f)"; cp "$P/re/$f" "$X/mirror_old/re/$f"
done
GO=$X/mirror_old/linux-6.18/drivers/media/i2c/generator
cat > "$X/stub/limactl" <<'STUB'
#!/bin/bash
# Stub. "copy" prints its arguments. "shell" runs the script in a local shell.
if [ "$1" = copy ]; then echo "STUB limactl copy (no copy): last argument $(eval echo \${$#})" >> "$STUB_LOG"; exit 0; fi
if [ "$1" = shell ]; then shift 5; s=$1; shift; HOME=$STUB_HOME bash -c "$s" "$@"; exit $?; fi
exit 9
STUB
cat > "$X/stub/make" <<'STUB'
#!/bin/bash
echo "STUB make called: $*" >> "$STUB_LOG"; exit 0
STUB
cat > "$X/stub/nproc" <<'STUB'
#!/bin/bash
echo 10
STUB
chmod +x "$X/stub/"*
export STUB_LOG=$X/stub.log
reb() { # $1 old|new, $2 case name, then the arguments of rebuild.sh
	local v=$1 n=$2 R; shift 2
	[ "$v" = old ] && R=$GO/rebuild.sh || R=$G/rebuild.sh
	export STUB_HOME=$X/vmhome_${n}_$v
	rm -rf "$STUB_HOME" "$X/out"; mkdir -p "$STUB_HOME/kernel/review/wt/drivers/media/i2c" "$STUB_HOME/kernel/review/bd"
	: > "$STUB_LOG"
	PATH=$X/stub:$PATH bash "$R" "$@" > "$X/reb.out" 2> "$X/reb.err"
	echo "$v $n rebuild_exit=$? stdout_lines=$(wc -l < "$X/reb.out" | tr -d ' ') stderr_lines=$(wc -l < "$X/reb.err" | tr -d ' ') out_dir_made=$([ -d "$X/out" ] && echo yes || echo no) stub_calls=$(wc -l < "$STUB_LOG" | tr -d ' ') files_in_review_root=$(find "$STUB_HOME/kernel/review" -maxdepth 1 -type f | wc -l | tr -d ' ')"
	sed "s|$X|<work>|g; s/^/  stderr: /" "$X/reb.err"
	sed "s|$X|<work>|g; s/^/  stub: /" "$STUB_LOG"
}
echo "== W5.5 rebuild.sh with 5 arguments"
for v in old new; do reb $v w55 "$X/out" kernel/review/wt kernel/review/bd sfx EXTRA; done
echo "== W5.5 rebuild.sh (new) with 4 arguments and with 3 arguments (permitted)"
reb new four "$X/out" kernel/review/wt kernel/review/bd sfx
reb new three "$X/out" kernel/review/wt kernel/review/bd
echo "== W5.5 rebuild.sh (new) with 6 arguments, with 2 arguments, with 1 argument, with 0 arguments"
reb new six "$X/out" kernel/review/wt kernel/review/bd sfx E1 E2
reb new two "$X/out" kernel/review/wt
reb new one "$X/out"
cmp "$X/out/lt8918.c" "$P/linux-6.18/drivers/media/i2c/lt8918.c"; echo "one_argument_cmp_lt8918_exit=$?"
PATH=$X/stub:$PATH bash "$G/rebuild.sh" > /dev/null 2>&1; echo "new zero rebuild_exit=$?"
echo "== W5.6 rebuild.sh with the review root as worktree and build dir"
for v in old new; do reb $v w56 "$X/out" kernel/review/ kernel/review/ sfx; done
echo "== W5.6 rebuild.sh (new): other forms of the review root and the forbidden paths"
reb new root_wt "$X/out" kernel/review/ kernel/review/bd
reb new root_bd "$X/out" kernel/review/wt kernel/review/
reb new root_noslash "$X/out" kernel/review kernel/review/bd
reb new root_2slash "$X/out" kernel/review// kernel/review/bd
reb new root_dot "$X/out" kernel/review/. kernel/review/bd
reb new root_dotslash "$X/out" kernel/review/./ kernel/review/bd
reb new root_slash_sub "$X/out" kernel/review//wt kernel/review/bd
reb new trees "$X/out" kernel/trees/ack-6.18 kernel/review/bd
reb new protected_bd "$X/out" kernel/review/wt kernel/build-ack618-lt8911
reb new dotdot "$X/out" kernel/review/../trees/ack-6.18 kernel/review/bd

# ---- install_vm.sh
mk() { # $1 home dir, $2 Kconfig body, $3 Makefile body
	T=$1/kernel/review/t; rm -rf "$1"; mkdir -p "$T/drivers/media/i2c" "$T/Documentation"
	printf '%s' "$2" > "$T/drivers/media/i2c/Kconfig"; printf '%s' "$3" > "$T/drivers/media/i2c/Makefile"
	( cd "$T" && git init -q && git add drivers/media/i2c/Kconfig drivers/media/i2c/Makefile )
}
state() { ( cd "$1/kernel/review/t" && find . -path ./.git -prune -o \( -type f -o -type d \) -print | sort | while read -r f; do if [ -f "$f" ]; then echo "$(shasum -a 256 < "$f" | cut -c1-64) $f"; else echo "dir $f"; fi; done ); }
inst() { # $1 old|new, $2 case name, $3 Kconfig body, $4 Makefile body, [$5 src dir]
	local v=$1 n=$2 I H src=${5:-$P/linux-6.18}
	[ "$v" = old ] && I=$GO/install_vm.sh || I=$G/install_vm.sh
	H=$X/home_${n}_$v; mk "$H" "$3" "$4"
	state "$H" > "$X/state_before"
	( export HOME=$H; bash "$I" "$src" "$H/kernel/review/t" ) > "$X/inst.out" 2> "$X/inst.err"
	echo "$v $n install_exit=$? stderr_lines=$(wc -l < "$X/inst.err" | tr -d ' ')"
	sed "s|$X|<work>|g; s/^/  stderr: /" "$X/inst.err"
	state "$H" > "$X/state_after"
	if cmp -s "$X/state_before" "$X/state_after"; then echo "$v $n WORKTREE NOT CHANGED ($(wc -l < "$X/state_before" | tr -d ' ') entries, list and sha256 equal)"
	else echo "$v $n WORKTREE CHANGED:"; diff "$X/state_before" "$X/state_after" | grep '^[<>]' | sed 's/^/  /'; fi
	echo "$v $n config lines in Kconfig: $(grep -c 'config VIDEO_LT8918\|config VIDEO_PR2000' "$H/kernel/review/t/drivers/media/i2c/Kconfig"); obj lines in Makefile: $(grep 'LT8918\|PR2000' "$H/kernel/review/t/drivers/media/i2c/Makefile" | tr '\n' ';')"
}
KA=$'menu "Video decoders"\nconfig VIDEO_ADV7180\n\ttristate "a"\nendmenu\n'
KB=$'menu "Video decoders"\nconfig VIDEO_ADV7180\n\ttristate "a"\nconfig VIDEO_TVP5150\n\ttristate "t"\nendmenu\n'
KM=$'menu "Video decoders"\nconfig VIDEO_ADV7180\n\ttristate "a"\nconfig VIDEO_MMM\n\ttristate "m"\nendmenu\n'
KN=$'menu "Other"\nconfig VIDEO_ADV7180\n\ttristate "a"\nendmenu\n'
MA=$'obj-$(CONFIG_VIDEO_ADV7180) += adv7180.o\nobj-$(CONFIG_VIDEO_TVP5150) += tvp5150.o\n'
MB=$'obj-$(CONFIG_VIDEO_ADV7180) += adv7180.o\nobj-$(CONFIG_SDR_MAX2175) += max2175.o\n'
MC=$'obj-$(CONFIG_VIDEO_ADV7180) += adv7180.o\nobj-$(CONFIG_VIDEO_OV5640) += ov5640.o\n'
echo "== W5.8 case a: Kconfig with no config name after VIDEO_LT8918 (idx None)"
for v in old new; do inst $v a "$KA" "$MA"; done
echo "== W5.8 case a2: Kconfig with a later name for VIDEO_LT8918 only (idx None for VIDEO_PR2000)"
for v in old new; do inst $v a2 "$KM" "$MA"; done
echo "== W5.8 and W5.9 case b: Kconfig OK, Makefile with no VIDEO_ name after the 2 new names"
for v in old new; do inst $v b "$KB" "$MB"; done
echo "== W5.8 and W5.9 case c: Makefile with a later name for VIDEO_LT8918 only (OV5640)"
for v in old new; do inst $v c "$KB" "$MC"; done
echo "== W5.8 case e: Kconfig without the menu \"Video decoders\""
for v in old new; do inst $v e "$KN" "$MA"; done
echo "== W5.8 case f: <src dir> without lt8918.c"
mkdir -p "$X/src_f/drivers/media/i2c"; cp "$P/linux-6.18/drivers/media/i2c/pr2000.c" "$P/linux-6.18/drivers/media/i2c/Kconfig.fragment" "$X/src_f/drivers/media/i2c/"
for v in old new; do inst $v f "$KB" "$MA" "$X/src_f"; done
echo "== case d (positive): later names in Kconfig and Makefile"
for v in old new; do inst $v d "$KB" "$MA"; grep -n '^menu\|^config\|^endmenu' "$X/home_d_$v/kernel/review/t/drivers/media/i2c/Kconfig" | tr '\n' ';'; echo; done
cmp "$X/home_d_old/kernel/review/t/drivers/media/i2c/Kconfig" "$X/home_d_new/kernel/review/t/drivers/media/i2c/Kconfig"; echo "case_d_Kconfig_old_new_cmp_exit=$?"
cmp "$X/home_d_old/kernel/review/t/drivers/media/i2c/Makefile" "$X/home_d_new/kernel/review/t/drivers/media/i2c/Makefile"; echo "case_d_Makefile_old_new_cmp_exit=$?"
echo "== case d2 (new): second run on the result of case d"
H=$X/home_d_new; state "$H" > "$X/state_before"
( export HOME=$H; bash "$G/install_vm.sh" "$P/linux-6.18" "$H/kernel/review/t" ) 2>&1 | grep 'already'; echo "second_run_exit=${PIPESTATUS[0]}"
state "$H" > "$X/state_after"; cmp "$X/state_before" "$X/state_after"; echo "second_run_state_cmp_exit=$?"
echo "== install_vm.sh (new): the review root and a path that is not below the review root"
H=$X/home_d_new
( export HOME=$H; bash "$G/install_vm.sh" "$P/linux-6.18" "$H/kernel/review" ) 2>&1 | sed "s|$X|<work>|g"; echo "review_root_exit=${PIPESTATUS[0]}"
( export HOME=$H; bash "$G/install_vm.sh" "$P/linux-6.18" "$X/stub" ) 2>&1 | sed "s|$X|<work>|g"; echo "other_path_exit=${PIPESTATUS[0]}"
echo "== temporary dirs of install_vm.sh that stay: not measured (the script removes its dir with a trap)"
echo "== symlinks in the work dir: $(find "$X" -type l | wc -l | tr -d ' '); symlinks in the generator dir: $(find "$G" -type l | wc -l | tr -d ' '); files in the generator dir: $(ls "$G" | wc -l | tr -d ' ')"
