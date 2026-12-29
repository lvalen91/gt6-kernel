#!/bin/bash
# QEMU checks of test image 2 rounds 7 and 8 (no radio; kernels built on macpro), as build_log.tsv R2.03, R3.05, R3.06, R4.12, R5.08, R6.13, R7.22.
# Usage: R=r7a qemu_checks.sh <test>, R=r7b, R=r8a or R=r8b (round 8: S=~/gt6_r8_mp)
#   tests: bcb_net dummyhcd_gadget gadget_noudc restart_sbin_reboot restart_sigterm restart_gt6_reboot
#          debugfs_ro (round 8, patch F0008: each open for writing gives an error, reads work)
# Kernels: $S/out_$R/Image (image kernel), $S/out_${R}_qemu/Image (same config + USB_DUMMY_HCD,
# QEMU only). Round 6 used S=~/gt6_r6_mp, out_gt6net/, out_gt6net_qemu/, OUT=$S/qemu and R=r6.
# Round 5 used S=~/gt6_r5 and R=r5. Round 4 used S=~/gt6_img2_r4, out/, out_qemu/, initramfs.cpio.gz and R=r4.
set -u
R=${R:-r7a}
case "$R" in
r7a | r7b) S=$HOME/gt6_r7_mp ;;
r8a | r8b) S=$HOME/gt6_r8_mp ;;
*)
	echo "unknown R: $R"
	exit 2
	;;
esac
K_REAL=$S/out_$R/Image
K_QEMU=$S/out_${R}_qemu/Image
INITRD=$S/initramfs_gt6net.cpio.gz
OUT=$S/qemu_$R
mkdir -p "$OUT"
NET=(-device qemu-xhci -device usb-net,netdev=n0
	-netdev "user,id=n0,net=10.77.0.0/24,host=10.77.0.1,hostfwd=tcp:127.0.0.1:2323-10.77.0.2:23,hostfwd=tcp:127.0.0.1:8080-10.77.0.2:80")

# 16 MiB disk, GPT: partition 1 "dummy", partition 2 "misc". $2 = BCB command or empty.
mkdisk() {
	rm -f "$1"
	truncate -s 16M "$1"
	sgdisk -n1:2048:+4M -c1:dummy -n2:0:+1M -c2:misc "$1" > /dev/null
	local start
	start=$(sgdisk -i2 "$1" | sed -n 's/^First sector: \([0-9]*\).*/\1/p')
	if [ -n "$2" ]; then
		printf '%s' "$2" | dd of="$1" bs=512 seek="$start" conv=notrunc status=none
	fi
	echo "disk $1: misc first sector $start, first 32 bytes:"
	dd if="$1" bs=512 skip="$start" count=1 status=none | head -c 32 | od -c | head -2
}

qemu_start() { # $1 kernel, $2 append, $3 log, rest: extra QEMU arguments
	local k=$1 a=$2 l=$3
	shift 3
	rm -f "$l"
	qemu-system-aarch64 -M virt -cpu cortex-a57 -smp 2 -m 1024 -display none -monitor none \
		-serial file:"$l" -kernel "$k" -initrd "$INITRD" -append "$a" "$@" &
	QPID=$!
	echo "qemu pid $QPID: kernel $k append \"$a\" extra: $*"
}

count() { # $1 log, $2 pattern: number of matching lines (0 if no log yet)
	local n
	n=$(grep -ac "$2" "$1" 2> /dev/null)
	echo "${n:-0}"
}

wait_count() { # $1 log, $2 pattern, $3 count, $4 timeout s
	local i
	for i in $(seq 1 "$4"); do
		[ "$(count "$1" "$2")" -ge "$3" ] && return 0
		sleep 1
	done
	echo "TIMEOUT waiting for \"$2\" x$3 in $1"
	return 1
}

telnet_run() { # $1 out, $2 delay after each command, rest: commands
	local out=$1 d=$2
	shift 2
	{
		sleep 1
		for c in "$@"; do
			echo "$c"
			sleep "$d"
		done
		sleep 2
	} | telnet 127.0.0.1 2323 > "$out" 2>&1
	echo "telnet rc=$? -> $out"
}

stop_qemu() {
	kill "$QPID" 2> /dev/null
	wait "$QPID" 2> /dev/null
	echo "qemu stopped (kill)"
}

wait_exit() { # $1 timeout s
	local i
	for i in $(seq 1 "$1"); do
		if ! kill -0 "$QPID" 2> /dev/null; then
			wait "$QPID"
			echo "qemu exited by itself, rc=$?"
			return 0
		fi
		sleep 1
	done
	echo "TIMEOUT: qemu still runs after $1 s"
	stop_qemu
	return 1
}

t=${1:-}
case "$t" in
bcb_net)
	mkdisk "$OUT/disk_gadget.img" "boot-recovery"
	L=$OUT/qemu_${R}_bcb_net.log
	qemu_start "$K_QEMU" "console=ttyAMA0 panic=10 loglevel=7 gt6.netif=eth0" "$L" "${NET[@]}" \
		-drive if=none,format=raw,file="$OUT/disk_gadget.img",id=d0 -device virtio-blk-device,drive=d0
	wait_count "$L" "httpd on" 1 120
	sleep 3
	telnet_run "$OUT/qemu_${R}_bcb_net_telnet.log" 2 \
		"cat /tmp/udhcpd.conf" "ps" "ls /sys/kernel/config/usb_gadget" \
		"dd if=/dev/vda2 bs=32 count=1 2>/dev/null | od -c | head -2" \
		"cat /tmp/www/udc_state.txt" \
		"ls -l /dev/mem /dev/port 2>&1; grep -E '^ *1 ' /proc/devices" "gt6-reboot"
	wait_count "$L" "Run /init" 2 120
	wait_count "$L" "httpd on" 2 120
	sleep 5
	stop_qemu
	;;
dummyhcd_gadget)
	[ -f "$OUT/disk_gadget.img" ] || { echo "run bcb_net first"; exit 2; }
	L=$OUT/qemu_${R}_dummyhcd_gadget.log
	qemu_start "$K_QEMU" "console=ttyAMA0 panic=10 loglevel=7 gt6.netif=eth0" "$L" "${NET[@]}" \
		-drive if=none,format=raw,file="$OUT/disk_gadget.img",id=d0 -device virtio-blk-device,drive=d0
	wait_count "$L" "httpd on" 1 120
	wait_count "$L" "ttyACM0: USB ACM device" 1 30
	sleep 3
	telnet_run "$OUT/qemu_${R}_dummyhcd_gadget_telnet.log" 4 \
		'ps -o pid,ppid,stat,args | grep -E "sh -i|setsid" | grep -v grep' \
		'for P in $(ps -o pid,args | grep "sh -i" | grep -v grep | awk "{print \$1}"); do echo P=$P; ls -l /proc/$P/fd; done' \
		'stty -F /dev/ttyACM0 raw -echo' \
		'(timeout 6 cat /dev/ttyACM0 > /tmp/acm_out &) ; (sleep 1; echo "echo ACM_SHELL_OK > /tmp/acm_ok; uname -r"; sleep 3) > /dev/ttyACM0' \
		'sleep 3; cat /tmp/acm_ok; cat /tmp/acm_out' \
		'ps -o pid,args | grep -c "sh -i"' \
		'cat /tmp/www/udc_state.txt; for f in manufacturer product idVendor idProduct; do echo "$f=$(cat /sys/bus/usb/devices/3-1/$f)"; done' \
		'gt6-reboot'
	wait_count "$L" "Run /init" 2 120
	wait_count "$L" "httpd on" 2 120
	sleep 5
	stop_qemu
	;;
gadget_noudc)
	mkdisk "$OUT/disk_noudc.img" "boot-recovery"
	L=$OUT/qemu_${R}_gadget_noudc.log
	qemu_start "$K_REAL" "console=ttyAMA0 panic=10 loglevel=7 " "$L" "${NET[@]}" \
		-drive if=none,format=raw,file="$OUT/disk_noudc.img",id=d0 -device virtio-blk-device,drive=d0
	wait_count "$L" "usb0 not found after" 1 180
	sleep 3
	stop_qemu
	;;
debugfs_ro)
	mkdisk "$OUT/disk_debugfs.img" ""
	L=$OUT/qemu_${R}_debugfs_ro.log
	qemu_start "$K_REAL" "console=ttyAMA0 panic=10 loglevel=7 gt6.netif=eth0" "$L" "${NET[@]}" \
		-drive if=none,format=raw,file="$OUT/disk_debugfs.img",id=d0 -device virtio-blk-device,drive=d0
	wait_count "$L" "httpd on" 1 120
	sleep 2
	telnet_run "$OUT/qemu_${R}_debugfs_ro_telnet.log" 20 \
		'cd /sys/kernel/debug; find . -type f -perm -200 | wc -l' \
		'n=0; ok=0; for f in $(find . -type f -perm -200); do n=$((n+1)); if (: >> $f) 2>/dev/null; then ok=$((ok+1)); echo OPENED $f; fi; done; echo files=$n opened_for_write=$ok' \
		'F=$(find . -type f -perm -200 | head -1); echo F=$F; : >> $F' \
		'head -3 clk/clk_summary; ls regmap | head -3; head -2 gpio; echo read_rc=$?' \
		'ls /dev/sg* /dev/bsg /dev/mem /dev/tee* /dev/rpmb* 2>&1; ls -d /sys/kernel/kexec* 2>&1'
	stop_qemu
	;;
restart_sbin_reboot | restart_sigterm | restart_gt6_reboot)
	case "$t" in
	restart_sbin_reboot) cmd="/sbin/reboot" ;;
	restart_sigterm) cmd="kill -TERM 1" ;;
	restart_gt6_reboot) cmd="gt6-reboot" ;;
	esac
	mkdisk "$OUT/disk_restart.img" ""
	L=$OUT/qemu_${R}_$t.log
	qemu_start "$K_REAL" "console=ttyAMA0 loglevel=7 panic=10 hw_protection=reboot gt6.netif=eth0" "$L" \
		-no-reboot "${NET[@]}" \
		-drive if=none,format=raw,file="$OUT/disk_restart.img",id=d0 -device virtio-blk-device,drive=d0
	wait_count "$L" "httpd on" 1 120
	sleep 2
	telnet_run "$OUT/qemu_${R}_${t}_telnet.log" 2 "uname -a" "$cmd"
	wait_exit 60
	;;
*)
	echo "unknown test: $t"
	exit 2
	;;
esac
echo "end of $t"
