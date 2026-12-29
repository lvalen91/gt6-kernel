#!/bin/bash
# Round 8 (VM gt6-dev): run the six QEMU checks of qemu_checks.sh for 8a, then for 8b,
# one after the other. Each test writes its own logs; this file records the order and rc.
cd "$HOME/gt6_r8_mp" || exit 1
for R in r8a r8b; do
	for t in bcb_net dummyhcd_gadget gadget_noudc restart_sbin_reboot restart_sigterm restart_gt6_reboot; do
		date -u +"$R $t start %FT%TZ"
		R=$R bash qemu_checks.sh "$t"
		echo "$R $t rc=$?"
	done
done
echo "qemu_run_all done"
