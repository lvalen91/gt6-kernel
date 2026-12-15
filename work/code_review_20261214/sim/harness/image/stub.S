// SPDX-License-Identifier: GPL-2.0
// TEST ONLY: tiny arm64 boot stub for the K03 load-address test in QEMU virt.
// It runs from the QEMU -bios flash at 0x0 (CPU reset PC, EL1, MMU off).
// 1. It copies the kernel Image from the staging address to kernel_addr.
//    (QEMU keeps its own DTB at 0x40000000-0x40100000, so a direct ROM load
//    at 0x40080000 is refused; the copy runs after the ROM load.)
// 2. It sets x0 = DTB address, x1..x3 = 0 (Documentation/arch/arm64/booting.rst)
//    and jumps to kernel_addr. mk_image_tests.sh patches kernel_addr.
	.text
	.globl _start
_start:
	ldr	x5, stage_addr
	ldr	x6, kernel_addr
	ldr	x7, image_bytes
1:	ldr	x8, [x5], #8
	str	x8, [x6], #8
	subs	x7, x7, #8
	b.gt	1b
	ldr	x0, dtb_addr
	mov	x1, xzr
	mov	x2, xzr
	mov	x3, xzr
	ldr	x4, kernel_addr
	br	x4
	.balign 8
dtb_addr:	.quad 0x48000000
kernel_addr:	.quad 0x40080000
stage_addr:	.quad 0x50000000
image_bytes:	.quad 0x43b5200
