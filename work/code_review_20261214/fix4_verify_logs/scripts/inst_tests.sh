#!/bin/bash
V5=$1; G=$V5/tree/linux-6.18/drivers/media/i2c/generator; SRC=$V5/src618/linux-6.18
FH=$V5/fakehome2; rm -rf "$FH"; mkdir -p "$FH/kernel/review"
mk() { # $1 name, $2 kconfig body, $3 makefile body
  T=$FH/kernel/review/$1; mkdir -p "$T/drivers/media/i2c"; printf '%s' "$2" > "$T/drivers/media/i2c/Kconfig"; printf '%s' "$3" > "$T/drivers/media/i2c/Makefile"
  ( cd "$T" && git init -q && git add drivers/media/i2c/Kconfig drivers/media/i2c/Makefile ); }
state() { T=$FH/kernel/review/$1; echo "Kconfig sha=$(shasum -a 256 < "$T/drivers/media/i2c/Kconfig" | cut -c1-16) Makefile sha=$(shasum -a 256 < "$T/drivers/media/i2c/Makefile" | cut -c1-16)"; echo "files in worktree: $(cd "$T" && find . -path ./.git -prune -o -type f -print | sort | tr '\n' ' ')"; }
KA=$'menu "Video decoders"\nconfig VIDEO_ADV7180\n\ttristate "a"\nendmenu\n'
KB=$'menu "Video decoders"\nconfig VIDEO_ADV7180\n\ttristate "a"\nconfig VIDEO_TVP5150\n\ttristate "t"\nendmenu\n'
MA=$'obj-$(CONFIG_VIDEO_ADV7180) += adv7180.o\nobj-$(CONFIG_VIDEO_TVP5150) += tvp5150.o\n'
MB=$'obj-$(CONFIG_VIDEO_ADV7180) += adv7180.o\nobj-$(CONFIG_SDR_MAX2175) += max2175.o\n'
MC=$'obj-$(CONFIG_VIDEO_ADV7180) += adv7180.o\nobj-$(CONFIG_VIDEO_OV5640) += ov5640.o\n'
echo "## T5.4a idx None: Kconfig menu with no config name after VIDEO_LT8918"
mk a "$KA" "$MA"; echo "before: $(state a)"
( export HOME=$FH; bash "$G/install_vm.sh" "$SRC" "$FH/kernel/review/a" ); echo "exit=$?"
echo "after: $(state a)"
echo "## T5.4b Kconfig OK, Makefile with no VIDEO_ name after VIDEO_LT8918 and VIDEO_PR2000"
mk b "$KB" "$MB"; echo "before: $(state b)"
( export HOME=$FH; bash "$G/install_vm.sh" "$SRC" "$FH/kernel/review/b" ); echo "exit=$?"
echo "after: $(state b)"; echo "obj lines for LT8918/PR2000 in Makefile: $(grep -c 'LT8918\|PR2000' "$FH/kernel/review/b/drivers/media/i2c/Makefile")"; echo "config lines in Kconfig: $(grep -c 'config VIDEO_LT8918\|config VIDEO_PR2000' "$FH/kernel/review/b/drivers/media/i2c/Kconfig")"
echo "## T5.4c Makefile with a later name for VIDEO_LT8918 only (OV5640 < PR2000)"
mk c "$KB" "$MC"
( export HOME=$FH; bash "$G/install_vm.sh" "$SRC" "$FH/kernel/review/c" >/dev/null ); echo "exit=$?"
echo "obj lines: $(grep 'LT8918\|PR2000' "$FH/kernel/review/c/drivers/media/i2c/Makefile" | tr '\n' ';')"
echo "## T5.4d positive: later names in Kconfig and Makefile"
mk d "$KB" "$MA"
( export HOME=$FH; bash "$G/install_vm.sh" "$SRC" "$FH/kernel/review/d" >/dev/null ); echo "exit=$?"
echo "obj lines: $(grep 'LT8918\|PR2000' "$FH/kernel/review/d/drivers/media/i2c/Makefile" | tr '\n' ';')"; echo "config lines: $(grep -n '^config' "$FH/kernel/review/d/drivers/media/i2c/Kconfig" | tr '\n' ';')"
