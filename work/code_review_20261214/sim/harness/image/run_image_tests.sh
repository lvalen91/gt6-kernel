#!/bin/bash
# TEST ONLY: task 5 runs on QEMU virt (TCG) with the unchanged unit Image.
# Usage: run_image_tests.sh I01|I02|I03a|I03b
I=~/kernel/review/qemu/img; L=~/kernel/review/qemu/logs
cd $I
case $1 in
I01)	# 5a: unit Image + unit initramfs, standard -kernel load (QEMU places Image at a 2 MiB base)
	timeout 45 qemu-system-aarch64 -M virt -cpu cortex-a57 -smp 2 -m 1024 -nographic -no-reboot \
	  -kernel Image -initrd initramfs.cpio.gz -append "console=ttyAMA0 loglevel=7 printk.devkmsg=on panic=5" > $L/I01_console.log 2>&1
	echo "exit $? (124 = timeout after 45 s)";;
I02)	# 5b: unit /init logic with the wrap init; ramoops in RAM; QEMU reset keeps RAM
	timeout 600 qemu-system-aarch64 -M virt -cpu cortex-a57 -smp 2 -m 1024 -nographic \
	  -kernel Image -initrd wrap_initramfs.cpio.gz \
	  -append "console=ttyAMA0 loglevel=7 printk.devkmsg=on panic=5 mem=900M ramoops.mem_address=0x78400000 ramoops.mem_size=0x400000 ramoops.record_size=0x80000 ramoops.console_size=0x100000 ramoops.pmsg_size=0x200000" > $L/I02_console.log 2>&1
	echo "exit $?";;
I03a|I03b)	# 5c: K03, generic loader at 0x40080000 (a) or 0x40200000 (b). The stub is the
	# -bios flash image at 0x0 (CPU reset PC); it sets x0 = DTB and jumps to the kernel.
	# QEMU keeps its own DTB at 0x40000000; the stub copies the Image from 0x50000000.
	[ $1 = I03a ] && K=40080000 || K=40200000
	timeout 90 qemu-system-aarch64 -M virt,acpi=off -cpu cortex-a57 -smp 1 -m 1024 -nographic -no-reboot \
	  -bios stub_$K.bin \
	  -device loader,file=Image,addr=0x50000000,force-raw=on \
	  -device loader,file=k03.dtb,addr=0x48000000,force-raw=on \
	  -device loader,file=bb_initramfs.cpio.gz,addr=0x48200000,force-raw=on > $L/$1_console.log 2>&1
	echo "exit $?";;
esac
