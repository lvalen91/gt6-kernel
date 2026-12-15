#!/bin/bash
# usage: host_script_tests.sh <project dir> <dir with the fix3 generator files> <work dir>
# Tests of rebuild.sh (2 arguments, make jobs) and install_vm.sh (idx None).
# The tests use stubs for limactl, make and nproc. They do not use the VM.
P=$1; OLD=$2; X=$3
G=$P/linux-6.18/drivers/media/i2c/generator
rm -rf "$X"; mkdir -p "$X/stub" "$X/mirror_old/linux-6.18/drivers/media/i2c/generator" "$X/vmhome/kernel/review/wt" "$X/vmhome/kernel/review/bd"
# A mirror tree for the fix3 scripts. rebuild.sh finds re/ from its own path.
cp "$OLD"/* "$X/mirror_old/linux-6.18/drivers/media/i2c/generator/"
ln -s "$P/re" "$X/mirror_old/re"
GO=$X/mirror_old/linux-6.18/drivers/media/i2c/generator
cat > "$X/stub/limactl" <<'STUB'
#!/bin/bash
# Stub. "copy" prints its arguments. "shell" runs the script in a local shell.
if [ "$1" = copy ]; then echo "STUB limactl copy (no copy): $# arguments"; exit 0; fi
if [ "$1" = shell ]; then shift 5; s=$1; shift; HOME=$STUB_HOME bash -c "$s" "$@"; exit $?; fi
exit 9
STUB
cat > "$X/stub/make" <<'STUB'
#!/bin/bash
echo "STUB make called: $*" >> "$STUB_LOG"; exit 0
STUB
cat > "$X/stub/nproc" <<'STUB'
#!/bin/bash
echo "$STUB_NPROC"
STUB
chmod +x "$X/stub/"*
export STUB_HOME=$X/vmhome STUB_LOG=$X/make.log
echo "== V1.9 rebuild.sh with 2 arguments (<out dir> <worktree>)"
for v in old new; do
	[ $v = old ] && R=$GO/rebuild.sh || R=$G/rebuild.sh
	PATH=$X/stub:$PATH bash "$R" "$X/out_$v" kernel/review/wt > "$X/v19_$v.out" 2> "$X/v19_$v.err"
	echo "$v rebuild_2arg_exit=$? stdout_lines=$(wc -l < "$X/v19_$v.out" | tr -d ' ') stderr_lines=$(wc -l < "$X/v19_$v.err" | tr -d ' ') out_dir_made=$([ -d "$X/out_$v" ] && echo yes || echo no)"
	sed "s|$X|<work>|g; s/^/  stdout: /" "$X/v19_$v.out"; sed "s|$X|<work>|g; s/^/  stderr: /" "$X/v19_$v.err"
done
echo "== V1.9 rebuild.sh (new) with 1 argument and with 0 arguments"
bash "$G/rebuild.sh" "$X/out_one" > /dev/null; echo "new rebuild_1arg_exit=$?"
cmp "$X/out_one/lt8918.c" "$P/linux-6.18/drivers/media/i2c/lt8918.c"; echo "cmp_lt8918_exit=$?"
bash "$G/rebuild.sh" > /dev/null; echo "new rebuild_0arg_exit=$?"
echo "== V1.10 rebuild.sh make jobs (stub make; stub nproc gives 10, then 4)"
for n in 10 4; do
	for v in old new; do
		[ $v = old ] && R=$GO/rebuild.sh || R=$G/rebuild.sh
		: > "$STUB_LOG"
		STUB_NPROC=$n PATH=$X/stub:$PATH bash "$R" "$X/out_j" kernel/review/wt kernel/review/bd t > /dev/null 2>&1
		echo "$v nproc=$n rebuild_exit=$? $(sed "s|$X|<work>|g" "$STUB_LOG" | grep -o 'STUB make called.* -j[0-9]*')"
	done
done
echo "== V1.10 rebuild.sh guards (new): forbidden worktree, forbidden build dir"
PATH=$X/stub:$PATH bash "$G/rebuild.sh" "$X/out_g" kernel/trees/ack-6.18 kernel/review/bd; echo "guard1_exit=$? out_dir_made=$([ -d "$X/out_g" ] && echo yes || echo no)"
PATH=$X/stub:$PATH bash "$G/rebuild.sh" "$X/out_g" kernel/review/wt kernel/build-ack618-lt8911; echo "guard2_exit=$? out_dir_made=$([ -d "$X/out_g" ] && echo yes || echo no)"
echo "== V1.11 install_vm.sh with a Kconfig that has no later config name"
for v in old new; do
	[ $v = old ] && I=$GO/install_vm.sh || I=$G/install_vm.sh
	H=$X/home_$v; T=$H/kernel/review/t; mkdir -p "$T/drivers/media/i2c"
	git init -q "$T"
	printf 'menu "Video decoders"\n\nconfig VIDEO_AAA\n\ttristate "A"\n\nendmenu\n' > "$T/drivers/media/i2c/Kconfig"
	printf 'obj-$(CONFIG_VIDEO_AAA) += aaa.o\nobj-$(CONFIG_VIDEO_ZZZ) += zzz.o\n' > "$T/drivers/media/i2c/Makefile"
	cp "$T/drivers/media/i2c/Kconfig" "$X/kconfig_before_$v"
	HOME=$(cd "$H" && pwd -P) bash "$I" "$P/linux-6.18" "$T" > "$X/v111_$v.out" 2> "$X/v111_$v.err"
	echo "$v install_exit=$?"
	sed "s|$X|<work>|g; s/^/  stderr: /" "$X/v111_$v.err"
	if cmp -s "$T/drivers/media/i2c/Kconfig" "$X/kconfig_before_$v"; then echo "$v Kconfig NOT CHANGED"; else echo "$v Kconfig CHANGED: lines before=$(wc -l < "$X/kconfig_before_$v" | tr -d ' ') after=$(wc -l < "$T/drivers/media/i2c/Kconfig" | tr -d ' ') 'menu' lines after=$(grep -c '^menu' "$T/drivers/media/i2c/Kconfig") 'config VIDEO_AAA' lines after=$(grep -c '^config VIDEO_AAA' "$T/drivers/media/i2c/Kconfig") 'endmenu' lines after=$(grep -c '^endmenu' "$T/drivers/media/i2c/Kconfig")"; fi
done
echo "== V1.11 install_vm.sh with a Kconfig that has a later name for VIDEO_LT8918 only"
for v in old new; do
	[ $v = old ] && I=$GO/install_vm.sh || I=$G/install_vm.sh
	H=$X/home2_$v; T=$H/kernel/review/t; mkdir -p "$T/drivers/media/i2c"
	git init -q "$T"
	printf 'menu "Video decoders"\n\nconfig VIDEO_AAA\n\ttristate "A"\n\nconfig VIDEO_MMM\n\ttristate "M"\n\nendmenu\n' > "$T/drivers/media/i2c/Kconfig"
	printf 'obj-$(CONFIG_VIDEO_AAA) += aaa.o\nobj-$(CONFIG_VIDEO_ZZZ) += zzz.o\n' > "$T/drivers/media/i2c/Makefile"
	cp "$T/drivers/media/i2c/Kconfig" "$X/kconfig2_before_$v"
	HOME=$(cd "$H" && pwd -P) bash "$I" "$P/linux-6.18" "$T" > "$X/v111b_$v.out" 2> "$X/v111b_$v.err"
	echo "$v install_exit=$?"
	sed "s|$X|<work>|g; s/^/  stderr: /" "$X/v111b_$v.err"
	if cmp -s "$T/drivers/media/i2c/Kconfig" "$X/kconfig2_before_$v"; then echo "$v Kconfig NOT CHANGED"; else echo "$v Kconfig CHANGED: lines before=$(wc -l < "$X/kconfig2_before_$v" | tr -d ' ') after=$(wc -l < "$T/drivers/media/i2c/Kconfig" | tr -d ' ') 'menu' lines after=$(grep -c '^menu' "$T/drivers/media/i2c/Kconfig") 'config VIDEO_AAA' lines after=$(grep -c '^config VIDEO_AAA' "$T/drivers/media/i2c/Kconfig") 'endmenu' lines after=$(grep -c '^endmenu' "$T/drivers/media/i2c/Kconfig")"; grep -n '^menu\|^config\|^endmenu' "$T/drivers/media/i2c/Kconfig" | sed 's/^/  after: /'; fi
done
echo "== V1.11 install_vm.sh (new) with a Kconfig that has a later config name"
H=$X/home_pos; T=$H/kernel/review/t; mkdir -p "$T/drivers/media/i2c"; git init -q "$T"
printf 'menu "Video decoders"\n\nconfig VIDEO_AAA\n\ttristate "A"\n\nconfig VIDEO_ZZZ\n\ttristate "Z"\n\nendmenu\n' > "$T/drivers/media/i2c/Kconfig"
printf 'obj-$(CONFIG_VIDEO_AAA) += aaa.o\nobj-$(CONFIG_VIDEO_ZZZ) += zzz.o\n' > "$T/drivers/media/i2c/Makefile"
HOME=$(cd "$H" && pwd -P) bash "$G/install_vm.sh" "$P/linux-6.18" "$T" > /dev/null 2>&1; echo "new install_exit=$?"
grep -n '^menu\|^config\|^endmenu' "$T/drivers/media/i2c/Kconfig"
echo "== symlinks and new files in the project generator dir"
find "$G" -type l | wc -l | tr -d ' '; ls "$G" | wc -l | tr -d ' '
