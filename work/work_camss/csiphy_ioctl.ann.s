
/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs/vmlinux54.elf:	file format elf64-littleaarch64

Disassembly of section .kernel:

ffffff8008b9ad10 <msm_csiphy_subdev_ioctl>:
ffffff8008b9ad10:      	stp	x29, x30, [sp, #-0x60]!
ffffff8008b9ad14:      	stp	x28, x27, [sp, #0x10]
ffffff8008b9ad18:      	mov	x29, sp
ffffff8008b9ad1c:      	stp	x26, x25, [sp, #0x20]
ffffff8008b9ad20:      	stp	x24, x23, [sp, #0x30]
ffffff8008b9ad24:      	stp	x22, x21, [sp, #0x40]
ffffff8008b9ad28:      	stp	x20, x19, [sp, #0x50]
ffffff8008b9ad2c:      	sub	sp, sp, #0x3f0
ffffff8008b9ad30:      	adrp	x8, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008b9ad34:      	ldr	x8, [x8, #0xf08] ; [ffffff800a00df08 __stack_chk_guard]
ffffff8008b9ad38:      	stur	x8, [x29, #-0x10]
ffffff8008b9ad3c:      	ldr	x20, [x0, #0xe8]
ffffff8008b9ad40:      	cbz	x20, 0xffffff8008b9ad98 <msm_csiphy_subdev_ioctl+0x88>
ffffff8008b9ad44:      	add	x19, x20, #0x2a8
ffffff8008b9ad48:      	mov	x21, x2
ffffff8008b9ad4c:      	mov	x0, x19
ffffff8008b9ad50:      	mov	w22, w1
ffffff8008b9ad54:      	bl	0xffffff80091f1388 <mutex_lock> ; mutex_lock
ffffff8008b9ad58:      	mov	w8, #0xa937     // =43319
ffffff8008b9ad5c:      	movk	w8, #0x3ff7, lsl #16
ffffff8008b9ad60:      	add	w8, w22, w8
ffffff8008b9ad64:      	cmp	w8, #0x16
ffffff8008b9ad68:      	b.hi	0xffffff8008b9adb8 <msm_csiphy_subdev_ioctl+0xa8>
ffffff8008b9ad6c:      	adrp	x9, 0xffffff80095fa000 <camera_v4l2_ioctl_ops+0x258>
ffffff8008b9ad70:      	add	x9, x9, #0x410 ; =ffffff80095fa410 msm_cci_internal_ops+0xa8 ''
ffffff8008b9ad74:      	adr	x10, 0xffffff8008b9ad84 <msm_csiphy_subdev_ioctl+0x74>
ffffff8008b9ad78:      	ldrb	w11, [x9, x8]
ffffff8008b9ad7c:      	add	x10, x10, x11, lsl #2
ffffff8008b9ad80:      	br	x10
ffffff8008b9ad84:      	mov	x0, x20
ffffff8008b9ad88:      	mov	x1, x21
ffffff8008b9ad8c:      	bl	0xffffff8008b9c720 <msm_csiphy_release> ; msm_csiphy_release
ffffff8008b9ad90:      	mov	w22, w0
ffffff8008b9ad94:      	b	0xffffff8008b9b128 <msm_csiphy_subdev_ioctl+0x418>
ffffff8008b9ad98:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9ad9c:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9ada0:      	add	x0, x0, #0xb2 ; =ffffff8009a2c0b2 statistics_mode+0x716a ''
ffffff8008b9ada4:      	mov	w2, #0x86a      // =2154
ffffff8008b9ada8:      	add	x1, x1, #0x44f ; =ffffff8009a2c44f statistics_mode+0x7507 'msm_csiphy_subdev_ioctl'
ffffff8008b9adac:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9adb0:      	mov	x0, #-0x16      // =-22
ffffff8008b9adb4:      	b	0xffffff8008b9b134 <msm_csiphy_subdev_ioctl+0x424>
ffffff8008b9adb8:      	mov	w8, #0x56c4     // =22212
ffffff8008b9adbc:      	movk	w8, #0xc010, lsl #16
ffffff8008b9adc0:      	cmp	w22, w8
ffffff8008b9adc4:      	b.eq	0xffffff8008b9ae74 <msm_csiphy_subdev_ioctl+0x164>
ffffff8008b9adc8:      	mov	w8, #0x56c3     // =22211
ffffff8008b9adcc:      	movk	w8, #0xc004, lsl #16
ffffff8008b9add0:      	cmp	w22, w8
ffffff8008b9add4:      	b.ne	0xffffff8008b9adf0 <msm_csiphy_subdev_ioctl+0xe0>
ffffff8008b9add8:      	cbz	x21, 0xffffff8008b9af8c <msm_csiphy_subdev_ioctl+0x27c>
ffffff8008b9addc:      	ldr	x8, [x20]
ffffff8008b9ade0:      	mov	w22, wzr
ffffff8008b9ade4:      	ldr	w8, [x8, #0x8] ; [ffffff800a00d008 nf_conntrack_locks+0x588]
ffffff8008b9ade8:      	str	w8, [x21]
ffffff8008b9adec:      	b	0xffffff8008b9b128 <msm_csiphy_subdev_ioctl+0x418>
ffffff8008b9adf0:      	adrp	x0, 0xffffff800a14a000 <msm_camera_tz_reg_ctrl+0x8>
ffffff8008b9adf4:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9adf8:      	add	x0, x0, #0x648 ; =ffffff800a14a648 msm_csiphy_subdev_ioctl._rs ''
ffffff8008b9adfc:      	add	x1, x1, #0x44f ; =ffffff8009a2c44f statistics_mode+0x7507 'msm_csiphy_subdev_ioctl'
ffffff8008b9ae00:      	bl	0xffffff80091e11f8 <___ratelimit> ; ___ratelimit
ffffff8008b9ae04:      	cbz	w0, 0xffffff8008b9b124 <msm_csiphy_subdev_ioctl+0x414>
ffffff8008b9ae08:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9ae0c:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9ae10:      	add	x0, x0, #0x467 ; =ffffff8009a2c467 statistics_mode+0x751f ''
ffffff8008b9ae14:      	add	x1, x1, #0x44f ; =ffffff8009a2c44f statistics_mode+0x7507 'msm_csiphy_subdev_ioctl'
ffffff8008b9ae18:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9ae1c:      	b	0xffffff8008b9b124 <msm_csiphy_subdev_ioctl+0x414>
ffffff8008b9ae20:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9ae24:      	cbz	x8, 0xffffff8008b9b124 <msm_csiphy_subdev_ioctl+0x414>
ffffff8008b9ae28:      	ldr	w8, [x20, #0x544]
ffffff8008b9ae2c:      	cbz	w8, 0xffffff8008b9b124 <msm_csiphy_subdev_ioctl+0x414>
ffffff8008b9ae30:      	ldr	w8, [x20, #0x560]
ffffff8008b9ae34:      	cbnz	w8, 0xffffff8008b9b124 <msm_csiphy_subdev_ioctl+0x414>
ffffff8008b9ae38:      	mov	w8, #0x1        // =1
ffffff8008b9ae3c:      	ldr	x0, [x20, #0x290]
ffffff8008b9ae40:      	mov	w1, #0x1        // =1
ffffff8008b9ae44:      	str	w8, [x20, #0x560]
ffffff8008b9ae48:      	b	0xffffff8008b9ae68 <msm_csiphy_subdev_ioctl+0x158>
ffffff8008b9ae4c:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9ae50:      	cbz	x8, 0xffffff8008b9b124 <msm_csiphy_subdev_ioctl+0x414>
ffffff8008b9ae54:      	ldr	w8, [x20, #0x544]
ffffff8008b9ae58:      	cbz	w8, 0xffffff8008b9b124 <msm_csiphy_subdev_ioctl+0x414>
ffffff8008b9ae5c:      	ldr	x0, [x20, #0x290]
ffffff8008b9ae60:      	mov	w1, wzr
ffffff8008b9ae64:      	str	wzr, [x20, #0x560]
ffffff8008b9ae68:      	bl	0xffffff8008b891f0 <msm_camera_enable_irq> ; msm_camera_enable_irq
ffffff8008b9ae6c:      	mov	w22, w0
ffffff8008b9ae70:      	b	0xffffff8008b9b128 <msm_csiphy_subdev_ioctl+0x418>
ffffff8008b9ae74:      	cbz	x21, 0xffffff8008b9afac <msm_csiphy_subdev_ioctl+0x29c>
ffffff8008b9ae78:      	ldr	w8, [x21]
ffffff8008b9ae7c:      	cmp	w8, #0x2
ffffff8008b9ae80:      	b.eq	0xffffff8008b9afc8 <msm_csiphy_subdev_ioctl+0x2b8>
ffffff8008b9ae84:      	cmp	w8, #0x1
ffffff8008b9ae88:      	b.eq	0xffffff8008b9b038 <msm_csiphy_subdev_ioctl+0x328>
ffffff8008b9ae8c:      	cbnz	w8, 0xffffff8008b9b10c <msm_csiphy_subdev_ioctl+0x3fc>
ffffff8008b9ae90:      	ldr	w8, [x20, #0x544]
ffffff8008b9ae94:      	mov	w22, wzr
ffffff8008b9ae98:      	str	wzr, [x20, #0x564]
ffffff8008b9ae9c:      	add	w9, w8, #0x1
ffffff8008b9aea0:      	str	w9, [x20, #0x544]
ffffff8008b9aea4:      	cbnz	w8, 0xffffff8008b9b128 <msm_csiphy_subdev_ioctl+0x418>
ffffff8008b9aea8:      	ldr	w8, [x20, #0x2d0]
ffffff8008b9aeac:      	cbnz	w8, 0xffffff8008b9aec8 <msm_csiphy_subdev_ioctl+0x1b8>
ffffff8008b9aeb0:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9aeb4:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9aeb8:      	add	x0, x0, #0x4cf ; =ffffff8009a2c4cf statistics_mode+0x7587 ''
ffffff8008b9aebc:      	add	x1, x1, #0x4bf ; =ffffff8009a2c4bf statistics_mode+0x7577 'msm_csiphy_init'
ffffff8008b9aec0:      	mov	w2, wzr
ffffff8008b9aec4:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9aec8:      	mov	x0, xzr
ffffff8008b9aecc:      	mov	x1, xzr
ffffff8008b9aed0:      	mov	w2, wzr
ffffff8008b9aed4:      	mov	w3, #0x1        // =1
ffffff8008b9aed8:      	bl	0xffffff8008b87a40 <cam_config_ahb_clk> ; cam_config_ahb_clk
ffffff8008b9aedc:      	tbnz	w0, #0x1f, 0xffffff8008b9b20c <msm_csiphy_subdev_ioctl+0x4fc>
ffffff8008b9aee0:      	ldr	x8, [x20]
ffffff8008b9aee4:      	add	x21, x20, #0x570
ffffff8008b9aee8:      	ldr	x1, [x20, #0x568]
ffffff8008b9aeec:      	mov	x3, xzr
ffffff8008b9aef0:      	ldr	w2, [x20, #0x598]
ffffff8008b9aef4:      	mov	w4, wzr
ffffff8008b9aef8:      	mov	x5, x21
ffffff8008b9aefc:      	mov	w6, #0x1        // =1
ffffff8008b9af00:      	add	x0, x8, #0x10 ; =ffffff800a00d010 nf_conntrack_locks+0x590 ''
ffffff8008b9af04:      	bl	0xffffff8008b82fb0 <msm_camera_config_vreg> ; msm_camera_config_vreg
ffffff8008b9af08:      	tbnz	w0, #0x1f, 0xffffff8008b9b234 <msm_csiphy_subdev_ioctl+0x524>
ffffff8008b9af0c:      	ldr	x8, [x20]
ffffff8008b9af10:      	mov	x3, xzr
ffffff8008b9af14:      	ldr	x1, [x20, #0x568]
ffffff8008b9af18:      	mov	w4, wzr
ffffff8008b9af1c:      	ldr	w2, [x20, #0x598]
ffffff8008b9af20:      	mov	x5, x21
ffffff8008b9af24:      	mov	w6, #0x1        // =1
ffffff8008b9af28:      	add	x0, x8, #0x10 ; =ffffff800a00d010 nf_conntrack_locks+0x590 ''
ffffff8008b9af2c:      	bl	0xffffff8008b83380 <msm_camera_enable_vreg> ; msm_camera_enable_vreg
ffffff8008b9af30:      	tbnz	w0, #0x1f, 0xffffff8008b9b2a8 <msm_csiphy_subdev_ioctl+0x598>
ffffff8008b9af34:      	ldr	x8, [x20]
ffffff8008b9af38:      	add	x1, x20, #0x380
ffffff8008b9af3c:      	ldr	w3, [x20, #0x2f8]
ffffff8008b9af40:      	add	x2, x20, #0x300
ffffff8008b9af44:      	mov	w4, #0x1        // =1
ffffff8008b9af48:      	add	x0, x8, #0x10 ; =ffffff800a00d010 nf_conntrack_locks+0x590 ''
ffffff8008b9af4c:      	bl	0xffffff8008b88570 <msm_camera_clk_enable> ; msm_camera_clk_enable
ffffff8008b9af50:      	tbnz	w0, #0x1f, 0xffffff8008b9b2d4 <msm_csiphy_subdev_ioctl+0x5c4>
ffffff8008b9af54:      	ldrb	w8, [x20, #0x59c]
ffffff8008b9af58:      	cbz	w8, 0xffffff8008b9b370 <msm_csiphy_subdev_ioctl+0x660>
ffffff8008b9af5c:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9af60:      	mov	w0, #0x1        // =1
ffffff8008b9af64:      	ldr	x9, [x20, #0x298]
ffffff8008b9af68:      	ldr	w8, [x8, #0x34] ; [ffffff800a00d034 nf_conntrack_locks+0x5b4]
ffffff8008b9af6c:      	add	x1, x9, x8
ffffff8008b9af70:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9af74:      	mov	w0, #0x1388     // =5000
ffffff8008b9af78:      	mov	w1, #0x1f40     // =8000
ffffff8008b9af7c:      	bl	0xffffff80091f4a48 <usleep_range> ; usleep_range
ffffff8008b9af80:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9af84:      	add	x8, x8, #0x34 ; =ffffff800a00d034 nf_conntrack_locks+0x5b4 ''
ffffff8008b9af88:      	b	0xffffff8008b9b448 <msm_csiphy_subdev_ioctl+0x738>
ffffff8008b9af8c:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9af90:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9af94:      	add	x0, x0, #0xb2 ; =ffffff8009a2c0b2 statistics_mode+0x716a ''
ffffff8008b9af98:      	mov	w2, #0x85b      // =2139
ffffff8008b9af9c:      	add	x1, x1, #0x480 ; =ffffff8009a2c480 statistics_mode+0x7538 'msm_csiphy_get_subdev_id'
ffffff8008b9afa0:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9afa4:      	mov	w22, #-0x16     // =-22
ffffff8008b9afa8:      	b	0xffffff8008b9b128 <msm_csiphy_subdev_ioctl+0x418>
ffffff8008b9afac:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9afb0:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9afb4:      	add	x0, x0, #0x499 ; =ffffff8009a2c499 statistics_mode+0x7551 ''
ffffff8008b9afb8:      	add	x1, x1, #0x4b0 ; =ffffff8009a2c4b0 statistics_mode+0x7568 'msm_csiphy_cmd'
ffffff8008b9afbc:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9afc0:      	mov	w22, #-0x16     // =-22
ffffff8008b9afc4:      	b	0xffffff8008b9b128 <msm_csiphy_subdev_ioctl+0x418>
ffffff8008b9afc8:      	ldr	x8, [x21, #0x8]
ffffff8008b9afcc:      	mrs	x9, SP_EL0
ffffff8008b9afd0:      	ldrb	w12, [x9, #0x6e] ; [ffffff80095fa47e msm_csiphy_dt_match+0x56]
ffffff8008b9afd4:      	ldr	x11, [x9, #0x40] ; [ffffff80095fa450 msm_csiphy_dt_match+0x28]
ffffff8008b9afd8:      	lsl	x10, x8, #8
ffffff8008b9afdc:      	tbnz	w12, #0x5, 0xffffff8008b9afec <msm_csiphy_subdev_ioctl+0x2dc>
ffffff8008b9afe0:      	ldr	x13, [x9]
ffffff8008b9afe4:      	mov	x12, x8
ffffff8008b9afe8:      	tbz	w13, #0x18, 0xffffff8008b9aff0 <msm_csiphy_subdev_ioctl+0x2e0>
ffffff8008b9afec:      	and	x12, x8, x10, asr #8
ffffff8008b9aff0:      	adds	x12, x12, #0x4
ffffff8008b9aff4:      	csel	x11, xzr, x11, hi
ffffff8008b9aff8:      	csinv	x12, x12, xzr, lo
ffffff8008b9affc:      	sbcs	xzr, x12, x11
ffffff8008b9b000:      	cset	x12, ls
ffffff8008b9b004:      	cbz	x12, 0xffffff8008b9c68c <msm_csiphy_subdev_ioctl+0x197c>
ffffff8008b9b008:      	add	x0, sp, #0x20
ffffff8008b9b00c:      	mov	w2, #0x4        // =4
ffffff8008b9b010:      	ldr	x9, [x9, #0x40] ; [ffffff80095fa450 msm_csiphy_dt_match+0x28]
ffffff8008b9b014:      	and	x10, x8, x10, asr #8
ffffff8008b9b018:      	bics	xzr, x10, x9
ffffff8008b9b01c:      	csel	x1, x8, xzr, eq
ffffff8008b9b020:      	csdb
ffffff8008b9b024:      	bl	0xffffff80091d3d80 <__arch_copy_from_user> ; __arch_copy_from_user
ffffff8008b9b028:      	cbnz	x0, 0xffffff8008b9c694 <msm_csiphy_subdev_ioctl+0x1984>
ffffff8008b9b02c:      	add	x1, sp, #0x20
ffffff8008b9b030:      	mov	x0, x20
ffffff8008b9b034:      	b	0xffffff8008b9ad8c <msm_csiphy_subdev_ioctl+0x7c>
ffffff8008b9b038:      	ldr	x8, [x21, #0x8]
ffffff8008b9b03c:      	mrs	x9, SP_EL0
ffffff8008b9b040:      	ldrb	w12, [x9, #0x6e] ; [ffffff80095fa47e msm_csiphy_dt_match+0x56]
ffffff8008b9b044:      	ldr	x11, [x9, #0x40] ; [ffffff80095fa450 msm_csiphy_dt_match+0x28]
ffffff8008b9b048:      	lsl	x10, x8, #8
ffffff8008b9b04c:      	tbnz	w12, #0x5, 0xffffff8008b9b05c <msm_csiphy_subdev_ioctl+0x34c>
ffffff8008b9b050:      	ldr	x13, [x9]
ffffff8008b9b054:      	mov	x12, x8
ffffff8008b9b058:      	tbz	w13, #0x18, 0xffffff8008b9b060 <msm_csiphy_subdev_ioctl+0x350>
ffffff8008b9b05c:      	and	x12, x8, x10, asr #8
ffffff8008b9b060:      	adds	x12, x12, #0x18
ffffff8008b9b064:      	csel	x11, xzr, x11, hi
ffffff8008b9b068:      	csinv	x12, x12, xzr, lo
ffffff8008b9b06c:      	sbcs	xzr, x12, x11
ffffff8008b9b070:      	cset	x12, ls
ffffff8008b9b074:      	cbz	x12, 0xffffff8008b9c6b8 <msm_csiphy_subdev_ioctl+0x19a8>
ffffff8008b9b078:      	add	x0, sp, #0x8
ffffff8008b9b07c:      	mov	w2, #0x18       // =24
ffffff8008b9b080:      	ldr	x9, [x9, #0x40] ; [ffffff80095fa450 msm_csiphy_dt_match+0x28]
ffffff8008b9b084:      	and	x10, x8, x10, asr #8
ffffff8008b9b088:      	bics	xzr, x10, x9
ffffff8008b9b08c:      	csel	x1, x8, xzr, eq
ffffff8008b9b090:      	csdb
ffffff8008b9b094:      	bl	0xffffff80091d3d80 <__arch_copy_from_user> ; __arch_copy_from_user
ffffff8008b9b098:      	cbnz	x0, 0xffffff8008b9c6c0 <msm_csiphy_subdev_ioctl+0x19b0>
ffffff8008b9b09c:      	ldr	w8, [x20, #0x560]
ffffff8008b9b0a0:      	cmp	w8, #0x1
ffffff8008b9b0a4:      	b.ne	0xffffff8008b9b0b8 <msm_csiphy_subdev_ioctl+0x3a8>
ffffff8008b9b0a8:      	ldr	x0, [x20, #0x290]
ffffff8008b9b0ac:      	mov	w1, wzr
ffffff8008b9b0b0:      	str	wzr, [x20, #0x560]
ffffff8008b9b0b4:      	bl	0xffffff8008b891f0 <msm_camera_enable_irq> ; msm_camera_enable_irq
ffffff8008b9b0b8:      	ldr	x25, [x20, #0x298]
ffffff8008b9b0bc:      	cbz	x25, 0xffffff8008b9b168 <msm_csiphy_subdev_ioctl+0x458>
ffffff8008b9b0c0:      	ldr	x8, [x20]
ffffff8008b9b0c4:      	ldrh	w10, [sp, #0xa]
ffffff8008b9b0c8:      	ldrb	w9, [x8, #0x8] ; [ffffff800a00d03c nf_conntrack_locks+0x5bc]
ffffff8008b9b0cc:      	add	x9, x20, x9, lsl #1
ffffff8008b9b0d0:      	ldrh	w11, [x9, #0x548] ; [ffffff80095fa958 csiphy_v3_4_2_3ph+0x110]
ffffff8008b9b0d4:      	orr	w23, w11, w10
ffffff8008b9b0d8:      	strh	w23, [x9, #0x548]
ffffff8008b9b0dc:      	ldrb	w21, [sp, #0x8]
ffffff8008b9b0e0:      	sub	w9, w21, #0x1
ffffff8008b9b0e4:      	cmp	w9, #0x4
ffffff8008b9b0e8:      	b.lo	0xffffff8008b9b17c <msm_csiphy_subdev_ioctl+0x46c>
ffffff8008b9b0ec:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9b0f0:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9b0f4:      	add	x0, x0, #0x582 ; =ffffff8009a2c582 statistics_mode+0x763a ''
ffffff8008b9b0f8:      	add	x1, x1, #0x56b ; =ffffff8009a2c56b statistics_mode+0x7623 'msm_csiphy_lane_config'
ffffff8008b9b0fc:      	mov	w2, w21
ffffff8008b9b100:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9b104:      	mov	w22, wzr
ffffff8008b9b108:      	b	0xffffff8008b9b128 <msm_csiphy_subdev_ioctl+0x418>
ffffff8008b9b10c:      	adrp	x0, 0xffffff8009a2a000 <statistics_mode+0x50b8>
ffffff8008b9b110:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9b114:      	add	x0, x0, #0xaa9 ; =ffffff8009a2aaa9 statistics_mode+0x5b61 ''
ffffff8008b9b118:      	mov	w2, #0x84e      // =2126
ffffff8008b9b11c:      	add	x1, x1, #0x4b0 ; =ffffff8009a2c4b0 statistics_mode+0x7568 'msm_csiphy_cmd'
ffffff8008b9b120:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9b124:      	mov	w22, #-0x203    // =-515
ffffff8008b9b128:      	mov	x0, x19
ffffff8008b9b12c:      	bl	0xffffff80091f13d8 <mutex_unlock> ; mutex_unlock
ffffff8008b9b130:      	sxtw	x0, w22
ffffff8008b9b134:      	adrp	x9, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008b9b138:      	ldur	x8, [x29, #-0x10]
ffffff8008b9b13c:      	ldr	x9, [x9, #0xf08] ; [ffffff800a00df08 __stack_chk_guard]
ffffff8008b9b140:      	cmp	x9, x8
ffffff8008b9b144:      	b.ne	0xffffff8008b9c71c <msm_csiphy_subdev_ioctl+0x1a0c>
ffffff8008b9b148:      	add	sp, sp, #0x3f0
ffffff8008b9b14c:      	ldp	x20, x19, [sp, #0x50]
ffffff8008b9b150:      	ldp	x22, x21, [sp, #0x40]
ffffff8008b9b154:      	ldp	x24, x23, [sp, #0x30]
ffffff8008b9b158:      	ldp	x26, x25, [sp, #0x20]
ffffff8008b9b15c:      	ldp	x28, x27, [sp, #0x10]
ffffff8008b9b160:      	ldp	x29, x30, [sp], #0x60
ffffff8008b9b164:      	ret
ffffff8008b9b168:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9b16c:      	add	x0, x0, #0x554 ; =ffffff8009a2c554 statistics_mode+0x760c ''
ffffff8008b9b170:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9b174:      	add	x1, x1, #0x56b ; =ffffff8009a2c56b statistics_mode+0x7623 'msm_csiphy_lane_config'
ffffff8008b9b178:      	b	0xffffff8008b9afbc <msm_csiphy_subdev_ioctl+0x2ac>
ffffff8008b9b17c:      	ldr	w9, [x20, #0x554]
ffffff8008b9b180:      	add	x0, x8, #0x10 ; =ffffff800a00d044 nf_conntrack_locks+0x5c4 ''
ffffff8008b9b184:      	ldr	w2, [x20, #0x558]
ffffff8008b9b188:      	add	x9, x20, x9, lsl #3
ffffff8008b9b18c:      	ldr	x1, [x9, #0x300] ; [ffffff800a00d300 nf_conntrack_locks+0x880]
ffffff8008b9b190:      	bl	0xffffff8008b88780 <msm_camera_clk_set_rate> ; msm_camera_clk_set_rate
ffffff8008b9b194:      	tbnz	x0, #0x3f, 0xffffff8008b9b220 <msm_csiphy_subdev_ioctl+0x510>
ffffff8008b9b198:      	cbz	x0, 0xffffff8008b9b1b8 <msm_csiphy_subdev_ioctl+0x4a8>
ffffff8008b9b19c:      	ldr	w8, [x20, #0x558]
ffffff8008b9b1a0:      	cmp	x0, x8
ffffff8008b9b1a4:      	b.ge	0xffffff8008b9b1b8 <msm_csiphy_subdev_ioctl+0x4a8>
ffffff8008b9b1a8:      	ldrb	w9, [sp, #0x9]
ffffff8008b9b1ac:      	udiv	x8, x8, x0
ffffff8008b9b1b0:      	sdiv	w8, w9, w8
ffffff8008b9b1b4:      	strb	w8, [sp, #0x9]
ffffff8008b9b1b8:      	ldrb	w8, [x20, #0x59c]
ffffff8008b9b1bc:      	cbz	w8, 0xffffff8008b9b254 <msm_csiphy_subdev_ioctl+0x544>
ffffff8008b9b1c0:      	ldr	x0, [x20, #0x2a0]
ffffff8008b9b1c4:      	cbz	x0, 0xffffff8008b9b2c8 <msm_csiphy_subdev_ioctl+0x5b8>
ffffff8008b9b1c8:      	ldr	x23, [x20, #0x298]
ffffff8008b9b1cc:      	bl	0xffffff8008b82628 <msm_camera_io_r> ; msm_camera_io_r
ffffff8008b9b1d0:      	ldrh	w8, [sp, #0xa]
ffffff8008b9b1d4:      	mov	w21, w0
ffffff8008b9b1d8:      	and	w8, w8, #0x3f
ffffff8008b9b1dc:      	cmp	w8, #0x13
ffffff8008b9b1e0:      	b.eq	0xffffff8008b9b3ac <msm_csiphy_subdev_ioctl+0x69c>
ffffff8008b9b1e4:      	cmp	w8, #0x1f
ffffff8008b9b1e8:      	b.eq	0xffffff8008b9b3c4 <msm_csiphy_subdev_ioctl+0x6b4>
ffffff8008b9b1ec:      	cmp	w8, #0x2c
ffffff8008b9b1f0:      	b.ne	0xffffff8008b9b408 <msm_csiphy_subdev_ioctl+0x6f8>
ffffff8008b9b1f4:      	ldr	w8, [x20, #0x5a0]
ffffff8008b9b1f8:      	cmp	w8, #0x2
ffffff8008b9b1fc:      	b.eq	0xffffff8008b9bdd8 <msm_csiphy_subdev_ioctl+0x10c8>
ffffff8008b9b200:      	cbnz	w8, 0xffffff8008b9bde4 <msm_csiphy_subdev_ioctl+0x10d4>
ffffff8008b9b204:      	mov	w8, #0x3        // =3
ffffff8008b9b208:      	b	0xffffff8008b9bddc <msm_csiphy_subdev_ioctl+0x10cc>
ffffff8008b9b20c:      	ldr	w8, [x20, #0x544]
ffffff8008b9b210:      	mov	w22, w0
ffffff8008b9b214:      	sub	w8, w8, #0x1
ffffff8008b9b218:      	str	w8, [x20, #0x544]
ffffff8008b9b21c:      	b	0xffffff8008b9b358 <msm_csiphy_subdev_ioctl+0x648>
ffffff8008b9b220:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9b224:      	add	x0, x0, #0x5a1 ; =ffffff8009a2c5a1 statistics_mode+0x7659 ''
ffffff8008b9b228:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9b22c:      	mov	w22, #-0x16     // =-22
ffffff8008b9b230:      	b	0xffffff8008b9b128 <msm_csiphy_subdev_ioctl+0x418>
ffffff8008b9b234:      	mov	w22, w0
ffffff8008b9b238:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9b23c:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9b240:      	add	x0, x0, #0x4ee ; =ffffff8009a2c4ee statistics_mode+0x75a6 ''
ffffff8008b9b244:      	mov	w2, #0x6de      // =1758
ffffff8008b9b248:      	add	x1, x1, #0x4bf ; =ffffff8009a2c4bf statistics_mode+0x7577 'msm_csiphy_init'
ffffff8008b9b24c:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9b250:      	b	0xffffff8008b9b340 <msm_csiphy_subdev_ioctl+0x630>
ffffff8008b9b254:      	ldr	w8, [x20, #0x2c8]
ffffff8008b9b258:      	cmp	w8, #0x10
ffffff8008b9b25c:      	b.lo	0xffffff8008b9b4b0 <msm_csiphy_subdev_ioctl+0x7a0>
ffffff8008b9b260:      	ldr	x0, [x20, #0x2a0]
ffffff8008b9b264:      	cbz	x0, 0xffffff8008b9b4b0 <msm_csiphy_subdev_ioctl+0x7a0>
ffffff8008b9b268:      	mov	w9, #0x3421     // =13345
ffffff8008b9b26c:      	cmp	w8, w9
ffffff8008b9b270:      	b.eq	0xffffff8008b9b27c <msm_csiphy_subdev_ioctl+0x56c>
ffffff8008b9b274:      	cmp	w8, #0x4ff
ffffff8008b9b278:      	b.hi	0xffffff8008b9b4b0 <msm_csiphy_subdev_ioctl+0x7a0>
ffffff8008b9b27c:      	bl	0xffffff8008b82628 <msm_camera_io_r> ; msm_camera_io_r
ffffff8008b9b280:      	ldrb	w8, [sp, #0xc]
ffffff8008b9b284:      	cbz	w8, 0xffffff8008b9b498 <msm_csiphy_subdev_ioctl+0x788>
ffffff8008b9b288:      	ldrh	w8, [sp, #0xa]
ffffff8008b9b28c:      	mvn	w8, w8
ffffff8008b9b290:      	tst	w8, #0x18
ffffff8008b9b294:      	b.ne	0xffffff8008b9b498 <msm_csiphy_subdev_ioctl+0x788>
ffffff8008b9b298:      	ldrb	w8, [sp, #0xd]
ffffff8008b9b29c:      	and	w9, w0, #0xffffff0f
ffffff8008b9b2a0:      	orr	w0, w9, w8, lsl #4
ffffff8008b9b2a4:      	b	0xffffff8008b9b4a4 <msm_csiphy_subdev_ioctl+0x794>
ffffff8008b9b2a8:      	mov	w22, w0
ffffff8008b9b2ac:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9b2b0:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9b2b4:      	add	x0, x0, #0x511 ; =ffffff8009a2c511 statistics_mode+0x75c9 ''
ffffff8008b9b2b8:      	mov	w2, #0x6e7      // =1767
ffffff8008b9b2bc:      	add	x1, x1, #0x4bf ; =ffffff8009a2c4bf statistics_mode+0x7577 'msm_csiphy_init'
ffffff8008b9b2c0:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9b2c4:      	b	0xffffff8008b9b31c <msm_csiphy_subdev_ioctl+0x60c>
ffffff8008b9b2c8:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9b2cc:      	add	x0, x0, #0x61b ; =ffffff8009a2c61b statistics_mode+0x76d3 ''
ffffff8008b9b2d0:      	b	0xffffff8008b9b410 <msm_csiphy_subdev_ioctl+0x700>
ffffff8008b9b2d4:      	mov	w22, w0
ffffff8008b9b2d8:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9b2dc:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9b2e0:      	add	x0, x0, #0x534 ; =ffffff8009a2c534 statistics_mode+0x75ec ''
ffffff8008b9b2e4:      	add	x1, x1, #0x4bf ; =ffffff8009a2c4bf statistics_mode+0x7577 'msm_csiphy_init'
ffffff8008b9b2e8:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9b2ec:      	ldr	w8, [x20, #0x544]
ffffff8008b9b2f0:      	mov	x3, xzr
ffffff8008b9b2f4:      	ldr	x9, [x20]
ffffff8008b9b2f8:      	mov	w4, wzr
ffffff8008b9b2fc:      	ldr	x1, [x20, #0x568]
ffffff8008b9b300:      	mov	x5, x21
ffffff8008b9b304:      	ldr	w2, [x20, #0x598]
ffffff8008b9b308:      	mov	w6, wzr
ffffff8008b9b30c:      	sub	w8, w8, #0x1
ffffff8008b9b310:      	add	x0, x9, #0x10 ; =ffffff800a00d010 nf_conntrack_locks+0x590 ''
ffffff8008b9b314:      	str	w8, [x20, #0x544]
ffffff8008b9b318:      	bl	0xffffff8008b83380 <msm_camera_enable_vreg> ; msm_camera_enable_vreg
ffffff8008b9b31c:      	ldr	x8, [x20]
ffffff8008b9b320:      	mov	x3, xzr
ffffff8008b9b324:      	ldr	x1, [x20, #0x568]
ffffff8008b9b328:      	mov	w4, wzr
ffffff8008b9b32c:      	ldr	w2, [x20, #0x598]
ffffff8008b9b330:      	mov	x5, x21
ffffff8008b9b334:      	mov	w6, wzr
ffffff8008b9b338:      	add	x0, x8, #0x10 ; =ffffff800a00d044 nf_conntrack_locks+0x5c4 ''
ffffff8008b9b33c:      	bl	0xffffff8008b82fb0 <msm_camera_config_vreg> ; msm_camera_config_vreg
ffffff8008b9b340:      	mov	x0, xzr
ffffff8008b9b344:      	mov	x1, xzr
ffffff8008b9b348:      	mov	w2, wzr
ffffff8008b9b34c:      	mov	w3, wzr
ffffff8008b9b350:      	bl	0xffffff8008b87a40 <cam_config_ahb_clk> ; cam_config_ahb_clk
ffffff8008b9b354:      	tbz	w0, #0x1f, 0xffffff8008b9b128 <msm_csiphy_subdev_ioctl+0x418>
ffffff8008b9b358:      	adrp	x0, 0xffffff8009a2a000 <statistics_mode+0x50b8>
ffffff8008b9b35c:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9b360:      	add	x0, x0, #0x2a5 ; =ffffff8009a2a2a5 statistics_mode+0x535d ''
ffffff8008b9b364:      	add	x1, x1, #0x4bf ; =ffffff8009a2c4bf statistics_mode+0x7577 'msm_csiphy_init'
ffffff8008b9b368:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9b36c:      	b	0xffffff8008b9b128 <msm_csiphy_subdev_ioctl+0x418>
ffffff8008b9b370:      	ldrb	w10, [x20, #0x55c]
ffffff8008b9b374:      	ldr	x8, [x20, #0x298]
ffffff8008b9b378:      	ldr	x9, [x20, #0x2d8]
ffffff8008b9b37c:      	cmp	w10, #0x1
ffffff8008b9b380:      	b.ne	0xffffff8008b9b424 <msm_csiphy_subdev_ioctl+0x714>
ffffff8008b9b384:      	ldr	w9, [x9, #0x1f8] ; [ffffff800a00d1f8 nf_conntrack_locks+0x778]
ffffff8008b9b388:      	mov	w0, #0x1        // =1
ffffff8008b9b38c:      	add	x1, x8, x9
ffffff8008b9b390:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b394:      	mov	w0, #0x1388     // =5000
ffffff8008b9b398:      	mov	w1, #0x1f40     // =8000
ffffff8008b9b39c:      	bl	0xffffff80091f4a48 <usleep_range> ; usleep_range
ffffff8008b9b3a0:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b3a4:      	add	x8, x8, #0x1f8 ; =ffffff800a00d22c nf_conntrack_locks+0x7ac ''
ffffff8008b9b3a8:      	b	0xffffff8008b9b448 <msm_csiphy_subdev_ioctl+0x738>
ffffff8008b9b3ac:      	ldr	w8, [x20, #0x5a0]
ffffff8008b9b3b0:      	cmp	w8, #0x3
ffffff8008b9b3b4:      	b.eq	0xffffff8008b9be18 <msm_csiphy_subdev_ioctl+0x1108>
ffffff8008b9b3b8:      	cbnz	w8, 0xffffff8008b9be24 <msm_csiphy_subdev_ioctl+0x1114>
ffffff8008b9b3bc:      	mov	w8, #0x2        // =2
ffffff8008b9b3c0:      	b	0xffffff8008b9be1c <msm_csiphy_subdev_ioctl+0x110c>
ffffff8008b9b3c4:      	ldr	w8, [x20, #0x5a0]
ffffff8008b9b3c8:      	cbz	w8, 0xffffff8008b9b3e8 <msm_csiphy_subdev_ioctl+0x6d8>
ffffff8008b9b3cc:      	ldr	x8, [x20, #0x5a8]
ffffff8008b9b3d0:      	ldr	x9, [sp, #0x18]
ffffff8008b9b3d4:      	cmp	x8, x9
ffffff8008b9b3d8:      	b.eq	0xffffff8008b9c4bc <msm_csiphy_subdev_ioctl+0x17ac>
ffffff8008b9b3dc:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9b3e0:      	add	x0, x0, #0x653 ; =ffffff8009a2c653 statistics_mode+0x770b ''
ffffff8008b9b3e4:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9b3e8:      	ldrb	w8, [sp, #0xd]
ffffff8008b9b3ec:      	mov	w10, #0x1       // =1
ffffff8008b9b3f0:      	and	w9, w21, #0xffffff00
ffffff8008b9b3f4:      	mov	w24, wzr
ffffff8008b9b3f8:      	mov	w21, #0x4       // =4
ffffff8008b9b3fc:      	str	w10, [x20, #0x5a0]
ffffff8008b9b400:      	orr	w9, w9, w8
ffffff8008b9b404:      	b	0xffffff8008b9be10 <msm_csiphy_subdev_ioctl+0x1100>
ffffff8008b9b408:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9b40c:      	add	x0, x0, #0x66c ; =ffffff8009a2c66c statistics_mode+0x7724 ''
ffffff8008b9b410:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9b414:      	add	x1, x1, #0x637 ; =ffffff8009a2c637 statistics_mode+0x76ef 'msm_csiphy_snps_lane_config'
ffffff8008b9b418:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9b41c:      	mov	w22, #-0x16     // =-22
ffffff8008b9b420:      	b	0xffffff8008b9c02c <msm_csiphy_subdev_ioctl+0x131c>
ffffff8008b9b424:      	ldr	w9, [x9, #0x2c] ; [ffffff800a00d02c nf_conntrack_locks+0x5ac]
ffffff8008b9b428:      	mov	w0, #0x1        // =1
ffffff8008b9b42c:      	add	x1, x8, x9
ffffff8008b9b430:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b434:      	mov	w0, #0x1388     // =5000
ffffff8008b9b438:      	mov	w1, #0x1f40     // =8000
ffffff8008b9b43c:      	bl	0xffffff80091f4a48 <usleep_range> ; usleep_range
ffffff8008b9b440:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b444:      	add	x8, x8, #0x2c ; =ffffff800a00d258 nf_conntrack_locks+0x7d8 ''
ffffff8008b9b448:      	ldr	x9, [x20, #0x298]
ffffff8008b9b44c:      	mov	w0, wzr
ffffff8008b9b450:      	ldr	w8, [x8]
ffffff8008b9b454:      	add	x1, x9, x8
ffffff8008b9b458:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b45c:      	ldr	w0, [x20, #0x2cc]
ffffff8008b9b460:      	cmp	w0, #0x10
ffffff8008b9b464:      	b.ne	0xffffff8008b9b47c <msm_csiphy_subdev_ioctl+0x76c>
ffffff8008b9b468:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b46c:      	ldr	x9, [x20, #0x298]
ffffff8008b9b470:      	ldr	w8, [x8, #0x38] ; [ffffff800a00d290 nf_conntrack_locks+0x810]
ffffff8008b9b474:      	add	x0, x9, x8
ffffff8008b9b478:      	bl	0xffffff8008b82628 <msm_camera_io_r> ; msm_camera_io_r
ffffff8008b9b47c:      	mov	w22, wzr
ffffff8008b9b480:      	str	w0, [x20, #0x2c8]
ffffff8008b9b484:      	str	wzr, [x20, #0x560]
ffffff8008b9b488:      	str	wzr, [x20, #0x2d0]
ffffff8008b9b48c:      	str	wzr, [x20, #0x5a0]
ffffff8008b9b490:      	str	xzr, [x20, #0x5a8]
ffffff8008b9b494:      	b	0xffffff8008b9b128 <msm_csiphy_subdev_ioctl+0x418>
ffffff8008b9b498:      	ldrb	w8, [sp, #0xd]
ffffff8008b9b49c:      	and	w9, w0, #0xfffffff0
ffffff8008b9b4a0:      	orr	w0, w9, w8
ffffff8008b9b4a4:      	ldr	x1, [x20, #0x2a0]
ffffff8008b9b4a8:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b4ac:      	dsb	sy
ffffff8008b9b4b0:      	ldrb	w9, [x20, #0x55c]
ffffff8008b9b4b4:      	ldrb	w8, [sp, #0x14]
ffffff8008b9b4b8:      	cmp	w9, #0x1
ffffff8008b9b4bc:      	strb	w8, [x20, #0x540]
ffffff8008b9b4c0:      	b.ne	0xffffff8008b9b73c <msm_csiphy_subdev_ioctl+0xa2c>
ffffff8008b9b4c4:      	cmp	w8, #0x1
ffffff8008b9b4c8:      	b.ne	0xffffff8008b9b7d8 <msm_csiphy_subdev_ioctl+0xac8>
ffffff8008b9b4cc:      	ldr	x8, [x20]
ffffff8008b9b4d0:      	add	x1, x20, #0x510
ffffff8008b9b4d4:      	add	x2, x20, #0x500
ffffff8008b9b4d8:      	mov	w3, #0x2        // =2
ffffff8008b9b4dc:      	mov	w4, #0x1        // =1
ffffff8008b9b4e0:      	add	x0, x8, #0x10 ; =ffffff800a00d268 nf_conntrack_locks+0x7e8 ''
ffffff8008b9b4e4:      	bl	0xffffff8008b88570 <msm_camera_clk_enable> ; msm_camera_clk_enable
ffffff8008b9b4e8:      	ldr	w8, [x20, #0x2cc]
ffffff8008b9b4ec:      	ldr	x21, [x20, #0x298]
ffffff8008b9b4f0:      	cmp	w8, #0x500
ffffff8008b9b4f4:      	b.lo	0xffffff8008b9ba2c <msm_csiphy_subdev_ioctl+0xd1c>
ffffff8008b9b4f8:      	ldrh	w8, [sp, #0xa]
ffffff8008b9b4fc:      	mov	w0, wzr
ffffff8008b9b500:      	ands	w8, w8, #0x7
ffffff8008b9b504:      	b.eq	0xffffff8008b9b53c <msm_csiphy_subdev_ioctl+0x82c>
ffffff8008b9b508:      	clz	w9, w8
ffffff8008b9b50c:      	mov	w10, #0x20      // =32
ffffff8008b9b510:      	sub	w9, w10, w9
ffffff8008b9b514:      	mov	w10, #0x1       // =1
ffffff8008b9b518:      	and	w11, w8, #0x1
ffffff8008b9b51c:      	sub	w9, w9, #0x1
ffffff8008b9b520:      	lsl	w11, w11, w10
ffffff8008b9b524:      	add	w10, w10, #0x2
ffffff8008b9b528:      	and	w11, w11, #0xffff
ffffff8008b9b52c:      	ubfx	w8, w8, #1, #15
ffffff8008b9b530:      	orr	w0, w11, w0
ffffff8008b9b534:      	tst	w9, #0xffff
ffffff8008b9b538:      	b.ne	0xffffff8008b9b518 <msm_csiphy_subdev_ioctl+0x808>
ffffff8008b9b53c:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b540:      	ldr	w8, [x8, #0x70] ; [ffffff800a00d2c8 nf_conntrack_locks+0x848]
ffffff8008b9b544:      	add	x1, x21, x8
ffffff8008b9b548:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b54c:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b550:      	ldp	w9, w0, [x8, #0x78]
ffffff8008b9b554:      	add	x1, x21, x9
ffffff8008b9b558:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b55c:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b560:      	ldr	w9, [x8, #0x2b0] ; [ffffff800a00d508 nf_conntrack_locks+0xa88]
ffffff8008b9b564:      	ldr	w0, [x8, #0x2b4] ; [ffffff800a00d50c nf_conntrack_locks+0xa8c]
ffffff8008b9b568:      	add	x1, x21, x9
ffffff8008b9b56c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b570:      	ldrh	w8, [sp, #0xa]
ffffff8008b9b574:      	ands	w8, w8, #0x7
ffffff8008b9b578:      	b.eq	0xffffff8008b9bdbc <msm_csiphy_subdev_ioctl+0x10ac>
ffffff8008b9b57c:      	mov	w22, wzr
ffffff8008b9b580:      	mov	w23, w8
ffffff8008b9b584:      	b	0xffffff8008b9b59c <msm_csiphy_subdev_ioctl+0x88c>
ffffff8008b9b588:      	ubfx	w8, w23, #1, #15
ffffff8008b9b58c:      	add	w22, w22, #0x1
ffffff8008b9b590:      	ubfx	w9, w23, #1, #3
ffffff8008b9b594:      	mov	w23, w8
ffffff8008b9b598:      	cbz	w9, 0xffffff8008b9bdbc <msm_csiphy_subdev_ioctl+0x10ac>
ffffff8008b9b59c:      	tbz	w8, #0x0, 0xffffff8008b9b588 <msm_csiphy_subdev_ioctl+0x878>
ffffff8008b9b5a0:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b5a4:      	ldr	w9, [x8, #0x130] ; [ffffff800a00d388 nf_conntrack_locks+0x908]
ffffff8008b9b5a8:      	ldr	w0, [x8, #0x134] ; [ffffff800a00d38c nf_conntrack_locks+0x90c]
ffffff8008b9b5ac:      	add	x8, x21, x9
ffffff8008b9b5b0:      	and	x9, x22, #0xff
ffffff8008b9b5b4:      	lsl	x24, x9, #9
ffffff8008b9b5b8:      	add	x1, x8, x24
ffffff8008b9b5bc:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b5c0:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b5c4:      	ldr	w9, [x8, #0x148] ; [ffffff800a00d3a0 nf_conntrack_locks+0x920]
ffffff8008b9b5c8:      	ldr	w0, [x8, #0x14c] ; [ffffff800a00d3a4 nf_conntrack_locks+0x924]
ffffff8008b9b5cc:      	add	x8, x21, x9
ffffff8008b9b5d0:      	add	x1, x8, x24
ffffff8008b9b5d4:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b5d8:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b5dc:      	ldr	w9, [x8, #0x150] ; [ffffff800a00d3a8 nf_conntrack_locks+0x928]
ffffff8008b9b5e0:      	ldr	w0, [x8, #0x154] ; [ffffff800a00d3ac nf_conntrack_locks+0x92c]
ffffff8008b9b5e4:      	add	x8, x21, x9
ffffff8008b9b5e8:      	add	x1, x8, x24
ffffff8008b9b5ec:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b5f0:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b5f4:      	ldp	w9, w0, [x8, #0x98]
ffffff8008b9b5f8:      	add	x8, x21, x9
ffffff8008b9b5fc:      	add	x1, x8, x24
ffffff8008b9b600:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b604:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b608:      	ldrb	w0, [sp, #0x9]
ffffff8008b9b60c:      	ldr	w8, [x8, #0xa8] ; [ffffff800a00d300 nf_conntrack_locks+0x880]
ffffff8008b9b610:      	add	x8, x21, x8
ffffff8008b9b614:      	add	x1, x8, x24
ffffff8008b9b618:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b61c:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b620:      	mov	w0, wzr
ffffff8008b9b624:      	ldr	w8, [x8, #0xa0] ; [ffffff800a00d2f8 nf_conntrack_locks+0x878]
ffffff8008b9b628:      	add	x8, x21, x8
ffffff8008b9b62c:      	add	x1, x8, x24
ffffff8008b9b630:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b634:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b638:      	ldp	w9, w0, [x8, #0xb0]
ffffff8008b9b63c:      	add	x8, x21, x9
ffffff8008b9b640:      	add	x1, x8, x24
ffffff8008b9b644:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b648:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b64c:      	mov	w0, wzr
ffffff8008b9b650:      	ldr	w8, [x8, #0x270] ; [ffffff800a00d4c8 nf_conntrack_locks+0xa48]
ffffff8008b9b654:      	add	x8, x21, x8
ffffff8008b9b658:      	add	x1, x8, x24
ffffff8008b9b65c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b660:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b664:      	ldp	w9, w0, [x8, #0xb8]
ffffff8008b9b668:      	add	x8, x21, x9
ffffff8008b9b66c:      	add	x1, x8, x24
ffffff8008b9b670:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b674:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b678:      	ldp	w9, w0, [x8, #0xc0]
ffffff8008b9b67c:      	add	x8, x21, x9
ffffff8008b9b680:      	add	x1, x8, x24
ffffff8008b9b684:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b688:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b68c:      	ldp	w9, w0, [x8, #0xc8]
ffffff8008b9b690:      	add	x8, x21, x9
ffffff8008b9b694:      	add	x1, x8, x24
ffffff8008b9b698:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b69c:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b6a0:      	ldp	w9, w0, [x8, #0xd0]
ffffff8008b9b6a4:      	add	x8, x21, x9
ffffff8008b9b6a8:      	add	x1, x8, x24
ffffff8008b9b6ac:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b6b0:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b6b4:      	ldp	w9, w0, [x8, #0xd8]
ffffff8008b9b6b8:      	add	x8, x21, x9
ffffff8008b9b6bc:      	add	x1, x8, x24
ffffff8008b9b6c0:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b6c4:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b6c8:      	ldp	w9, w0, [x8, #0xe0]
ffffff8008b9b6cc:      	add	x8, x21, x9
ffffff8008b9b6d0:      	add	x1, x8, x24
ffffff8008b9b6d4:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b6d8:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b6dc:      	ldr	w9, [x8, #0x110] ; [ffffff800a00d368 nf_conntrack_locks+0x8e8]
ffffff8008b9b6e0:      	ldr	w0, [x8, #0x114] ; [ffffff800a00d36c nf_conntrack_locks+0x8ec]
ffffff8008b9b6e4:      	add	x8, x21, x9
ffffff8008b9b6e8:      	add	x1, x8, x24
ffffff8008b9b6ec:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b6f0:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b6f4:      	ldr	w9, [x8, #0x138] ; [ffffff800a00d390 nf_conntrack_locks+0x910]
ffffff8008b9b6f8:      	ldr	w0, [x8, #0x13c] ; [ffffff800a00d394 nf_conntrack_locks+0x914]
ffffff8008b9b6fc:      	add	x8, x21, x9
ffffff8008b9b700:      	add	x1, x8, x24
ffffff8008b9b704:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b708:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b70c:      	ldr	w9, [x8, #0x140] ; [ffffff800a00d398 nf_conntrack_locks+0x918]
ffffff8008b9b710:      	ldr	w0, [x8, #0x144] ; [ffffff800a00d39c nf_conntrack_locks+0x91c]
ffffff8008b9b714:      	add	x8, x21, x9
ffffff8008b9b718:      	add	x1, x8, x24
ffffff8008b9b71c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b720:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b724:      	ldr	w9, [x8, #0x278] ; [ffffff800a00d4d0 nf_conntrack_locks+0xa50]
ffffff8008b9b728:      	ldr	w0, [x8, #0x27c] ; [ffffff800a00d4d4 nf_conntrack_locks+0xa54]
ffffff8008b9b72c:      	add	x8, x21, x9
ffffff8008b9b730:      	add	x1, x8, x24
ffffff8008b9b734:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b738:      	b	0xffffff8008b9b588 <msm_csiphy_subdev_ioctl+0x878>
ffffff8008b9b73c:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b740:      	mov	w0, #0x1        // =1
ffffff8008b9b744:      	mov	w22, #0x1       // =1
ffffff8008b9b748:      	ldr	w8, [x8, #0x58] ; [ffffff800a00d2b0 nf_conntrack_locks+0x830]
ffffff8008b9b74c:      	add	x1, x25, x8
ffffff8008b9b750:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b754:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b758:      	mov	w0, #0x1        // =1
ffffff8008b9b75c:      	ldr	w8, [x8, #0x5c] ; [ffffff800a00d2b4 nf_conntrack_locks+0x834]
ffffff8008b9b760:      	add	x1, x25, x8
ffffff8008b9b764:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b768:      	ldr	w8, [x20, #0x2c8]
ffffff8008b9b76c:      	cmp	w8, #0xf
ffffff8008b9b770:      	b.hi	0xffffff8008b9b888 <msm_csiphy_subdev_ioctl+0xb78>
ffffff8008b9b774:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b778:      	mov	w0, #0x3        // =3
ffffff8008b9b77c:      	bfi	w0, w23, #2, #16
ffffff8008b9b780:      	ldr	w8, [x8, #0x30] ; [ffffff800a00d288 nf_conntrack_locks+0x808]
ffffff8008b9b784:      	add	x1, x25, x8
ffffff8008b9b788:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b78c:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b790:      	mov	w0, #0x10       // =16
ffffff8008b9b794:      	ldr	w8, [x8, #0x18] ; [ffffff800a00d270 nf_conntrack_locks+0x7f0]
ffffff8008b9b798:      	add	x1, x25, x8
ffffff8008b9b79c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b7a0:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b7a4:      	ldrb	w0, [sp, #0x9]
ffffff8008b9b7a8:      	ldr	w8, [x8, #0x1c] ; [ffffff800a00d274 nf_conntrack_locks+0x7f4]
ffffff8008b9b7ac:      	add	x1, x25, x8
ffffff8008b9b7b0:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b7b4:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b7b8:      	mov	w22, #0x24      // =36
ffffff8008b9b7bc:      	mov	w0, w22
ffffff8008b9b7c0:      	ldr	w8, [x8, #0x40] ; [ffffff800a00d298 nf_conntrack_locks+0x818]
ffffff8008b9b7c4:      	add	x1, x25, x8
ffffff8008b9b7c8:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b7cc:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b7d0:      	add	x8, x8, #0x4c ; =ffffff800a00d2a4 nf_conntrack_locks+0x824 ''
ffffff8008b9b7d4:      	b	0xffffff8008b9b8b4 <msm_csiphy_subdev_ioctl+0xba4>
ffffff8008b9b7d8:      	ldr	w8, [x20, #0x2cc]
ffffff8008b9b7dc:      	mov	w9, #0x3421     // =13345
ffffff8008b9b7e0:      	cmp	w8, w9
ffffff8008b9b7e4:      	b.eq	0xffffff8008b9ba14 <msm_csiphy_subdev_ioctl+0xd04>
ffffff8008b9b7e8:      	cmp	w8, #0x500
ffffff8008b9b7ec:      	b.lo	0xffffff8008b9ba14 <msm_csiphy_subdev_ioctl+0xd04>
ffffff8008b9b7f0:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b7f4:      	ldr	x22, [x20, #0x298]
ffffff8008b9b7f8:      	ldrh	w9, [sp, #0xa]
ffffff8008b9b7fc:      	ldr	w8, [x8, #0x70] ; [ffffff800a00d314 nf_conntrack_locks+0x894]
ffffff8008b9b800:      	and	w23, w9, #0x1f
ffffff8008b9b804:      	add	x0, x22, x8
ffffff8008b9b808:      	bl	0xffffff8008b82628 <msm_camera_io_r> ; msm_camera_io_r
ffffff8008b9b80c:      	mov	w21, w0
ffffff8008b9b810:      	mov	w8, wzr
ffffff8008b9b814:      	mov	w24, wzr
ffffff8008b9b818:      	mov	w25, #0x1       // =1
ffffff8008b9b81c:      	mov	w26, #0x1       // =1
ffffff8008b9b820:      	b	0xffffff8008b9b854 <msm_csiphy_subdev_ioctl+0xb44>
ffffff8008b9b824:      	ldr	x10, [x20, #0x2d8]
ffffff8008b9b828:      	orr	w21, w9, w21
ffffff8008b9b82c:      	ldrb	w0, [sp, #0x9]
ffffff8008b9b830:      	ldr	w10, [x10, #0x208]
ffffff8008b9b834:      	add	x10, x22, x10
ffffff8008b9b838:      	add	x1, x10, w8, uxth
ffffff8008b9b83c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b840:      	add	w24, w24, #0x1
ffffff8008b9b844:      	lsl	w26, w26, #1
ffffff8008b9b848:      	and	w8, w24, #0xffff
ffffff8008b9b84c:      	cmp	w8, #0x4
ffffff8008b9b850:      	b.hs	0xffffff8008b9c048 <msm_csiphy_subdev_ioctl+0x1338>
ffffff8008b9b854:      	and	w9, w26, w23
ffffff8008b9b858:      	cmp	w26, #0x2
ffffff8008b9b85c:      	b.ne	0xffffff8008b9b874 <msm_csiphy_subdev_ioctl+0xb64>
ffffff8008b9b860:      	sub	w24, w24, #0x1
ffffff8008b9b864:      	cbz	w9, 0xffffff8008b9b840 <msm_csiphy_subdev_ioctl+0xb30>
ffffff8008b9b868:      	mov	w8, #0x700      // =1792
ffffff8008b9b86c:      	mov	w9, #0x80       // =128
ffffff8008b9b870:      	b	0xffffff8008b9b824 <msm_csiphy_subdev_ioctl+0xb14>
ffffff8008b9b874:      	cbz	w9, 0xffffff8008b9b840 <msm_csiphy_subdev_ioctl+0xb30>
ffffff8008b9b878:      	lsl	w8, w8, #1
ffffff8008b9b87c:      	lsl	w9, w25, w8
ffffff8008b9b880:      	lsl	w8, w24, #9
ffffff8008b9b884:      	b	0xffffff8008b9b824 <msm_csiphy_subdev_ioctl+0xb14>
ffffff8008b9b888:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b88c:      	bfi	w22, w23, #1, #16
ffffff8008b9b890:      	mov	w0, w22
ffffff8008b9b894:      	ldr	w8, [x8, #0x30] ; [ffffff800a00d2d4 nf_conntrack_locks+0x854]
ffffff8008b9b898:      	add	x1, x25, x8
ffffff8008b9b89c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b8a0:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b8a4:      	ldrb	w9, [sp, #0xc]
ffffff8008b9b8a8:      	ldr	w10, [x8, #0x54] ; [ffffff800a00d2f8 nf_conntrack_locks+0x878]
ffffff8008b9b8ac:      	add	x8, x8, #0x2c ; =ffffff800a00d2d0 nf_conntrack_locks+0x850 ''
ffffff8008b9b8b0:      	lsl	w22, w9, w10
ffffff8008b9b8b4:      	ldr	w8, [x8]
ffffff8008b9b8b8:      	mov	w0, w22
ffffff8008b9b8bc:      	add	x1, x25, x8
ffffff8008b9b8c0:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b8c4:      	ands	w8, w23, #0x1f
ffffff8008b9b8c8:      	b.eq	0xffffff8008b9ba24 <msm_csiphy_subdev_ioctl+0xd14>
ffffff8008b9b8cc:      	mov	w26, wzr
ffffff8008b9b8d0:      	mov	w24, wzr
ffffff8008b9b8d4:      	mov	w27, wzr
ffffff8008b9b8d8:      	mov	w23, w8
ffffff8008b9b8dc:      	lsl	w28, w26, #2
ffffff8008b9b8e0:      	lsl	w9, w26, #6
ffffff8008b9b8e4:      	tbnz	w8, #0x0, 0xffffff8008b9b90c <msm_csiphy_subdev_ioctl+0xbfc>
ffffff8008b9b8e8:      	mov	w22, wzr
ffffff8008b9b8ec:      	add	w26, w26, #0x1
ffffff8008b9b8f0:      	ubfx	w8, w23, #1, #15
ffffff8008b9b8f4:      	ubfx	w10, w23, #1, #5
ffffff8008b9b8f8:      	add	w28, w28, #0x4
ffffff8008b9b8fc:      	add	w9, w9, #0x40
ffffff8008b9b900:      	mov	w23, w8
ffffff8008b9b904:      	cbnz	w10, 0xffffff8008b9b8e4 <msm_csiphy_subdev_ioctl+0xbd4>
ffffff8008b9b908:      	b	0xffffff8008b9b128 <msm_csiphy_subdev_ioctl+0x418>
ffffff8008b9b90c:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b910:      	sxtw	x22, w9
ffffff8008b9b914:      	mov	w0, #0x10       // =16
ffffff8008b9b918:      	ldr	w8, [x8, #0x4] ; [ffffff800a00d2d4 nf_conntrack_locks+0x854]
ffffff8008b9b91c:      	add	x8, x25, x8
ffffff8008b9b920:      	add	x1, x8, x22
ffffff8008b9b924:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b928:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b92c:      	ldrb	w0, [sp, #0x9]
ffffff8008b9b930:      	ldr	w8, [x8, #0x8] ; [ffffff800a00d2d8 nf_conntrack_locks+0x858]
ffffff8008b9b934:      	add	x8, x25, x8
ffffff8008b9b938:      	add	x1, x8, x22
ffffff8008b9b93c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b940:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b944:      	sxtw	x28, w28
ffffff8008b9b948:      	ldp	w0, w9, [x8, #0x44]
ffffff8008b9b94c:      	add	x8, x25, x9
ffffff8008b9b950:      	add	x1, x8, x28
ffffff8008b9b954:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b958:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b95c:      	ldr	w9, [x8, #0x50] ; [ffffff800a00d320 nf_conntrack_locks+0x8a0]
ffffff8008b9b960:      	ldr	w0, [x8, #0x44] ; [ffffff800a00d314 nf_conntrack_locks+0x894]
ffffff8008b9b964:      	add	x8, x25, x9
ffffff8008b9b968:      	add	x1, x8, x28
ffffff8008b9b96c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b970:      	ldr	w8, [x20, #0x550]
ffffff8008b9b974:      	cmp	w8, #0x1
ffffff8008b9b978:      	b.ne	0xffffff8008b9b9fc <msm_csiphy_subdev_ioctl+0xcec>
ffffff8008b9b97c:      	cmp	w26, #0x2
ffffff8008b9b980:      	b.lt	0xffffff8008b9b99c <msm_csiphy_subdev_ioctl+0xc8c>
ffffff8008b9b984:      	cmp	w27, w21
ffffff8008b9b988:      	b.gt	0xffffff8008b9c710 <msm_csiphy_subdev_ioctl+0x1a00>
ffffff8008b9b98c:      	sub	w9, w21, w27
ffffff8008b9b990:      	mov	w8, #0x8        // =8
ffffff8008b9b994:      	bfi	w8, w9, #4, #28
ffffff8008b9b998:      	b	0xffffff8008b9b9a8 <msm_csiphy_subdev_ioctl+0xc98>
ffffff8008b9b99c:      	cmp	w26, #0x1
ffffff8008b9b9a0:      	mov	w8, #0x4        // =4
ffffff8008b9b9a4:      	csel	w8, w8, w24, eq
ffffff8008b9b9a8:      	ldrh	w9, [sp, #0xa]
ffffff8008b9b9ac:      	mov	w12, #0x18      // =24
ffffff8008b9b9b0:      	ldrb	w10, [sp, #0xc]
ffffff8008b9b9b4:      	ldr	x11, [x20, #0x2d8]
ffffff8008b9b9b8:      	bics	wzr, w12, w9
ffffff8008b9b9bc:      	ccmp	w10, #0x1, #0x0, eq
ffffff8008b9b9c0:      	mov	w10, #0x4       // =4
ffffff8008b9b9c4:      	ldr	w9, [x11, #0x28]
ffffff8008b9b9c8:      	ccmp	w27, #0x0, #0x0, eq
ffffff8008b9b9cc:      	add	x9, x25, x9
ffffff8008b9b9d0:      	csel	w24, w10, w8, eq
ffffff8008b9b9d4:      	add	x1, x9, x22
ffffff8008b9b9d8:      	mov	w0, w24
ffffff8008b9b9dc:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b9e0:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9b9e4:      	mov	w0, #0x17       // =23
ffffff8008b9b9e8:      	ldr	w8, [x8, #0x24] ; [ffffff800a00d2f4 nf_conntrack_locks+0x874]
ffffff8008b9b9ec:      	add	x8, x25, x8
ffffff8008b9b9f0:      	add	x1, x8, x22
ffffff8008b9b9f4:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9b9f8:      	add	w27, w27, #0x1
ffffff8008b9b9fc:      	mov	w22, wzr
ffffff8008b9ba00:      	add	w26, w26, #0x1
ffffff8008b9ba04:      	ubfx	w9, w23, #1, #5
ffffff8008b9ba08:      	ubfx	w8, w23, #1, #15
ffffff8008b9ba0c:      	cbnz	w9, 0xffffff8008b9b8d8 <msm_csiphy_subdev_ioctl+0xbc8>
ffffff8008b9ba10:      	b	0xffffff8008b9b128 <msm_csiphy_subdev_ioctl+0x418>
ffffff8008b9ba14:      	add	x1, sp, #0x8
ffffff8008b9ba18:      	mov	x0, x20
ffffff8008b9ba1c:      	bl	0xffffff8008b9ca68 <msm_csiphy_2phase_lane_config> ; msm_csiphy_2phase_lane_config
ffffff8008b9ba20:      	b	0xffffff8008b9c0b8 <msm_csiphy_subdev_ioctl+0x13a8>
ffffff8008b9ba24:      	mov	w22, wzr
ffffff8008b9ba28:      	b	0xffffff8008b9b128 <msm_csiphy_subdev_ioctl+0x418>
ffffff8008b9ba2c:      	ldrh	w8, [sp, #0xa]
ffffff8008b9ba30:      	mov	w0, wzr
ffffff8008b9ba34:      	ldrb	w23, [sp, #0x8]
ffffff8008b9ba38:      	ands	w8, w8, #0x7
ffffff8008b9ba3c:      	b.eq	0xffffff8008b9ba74 <msm_csiphy_subdev_ioctl+0xd64>
ffffff8008b9ba40:      	clz	w9, w8
ffffff8008b9ba44:      	mov	w10, #0x20      // =32
ffffff8008b9ba48:      	sub	w9, w10, w9
ffffff8008b9ba4c:      	mov	w10, #0x1       // =1
ffffff8008b9ba50:      	and	w11, w8, #0x1
ffffff8008b9ba54:      	sub	w9, w9, #0x1
ffffff8008b9ba58:      	lsl	w11, w11, w10
ffffff8008b9ba5c:      	add	w10, w10, #0x2
ffffff8008b9ba60:      	and	w11, w11, #0xffff
ffffff8008b9ba64:      	ubfx	w8, w8, #1, #15
ffffff8008b9ba68:      	orr	w0, w11, w0
ffffff8008b9ba6c:      	tst	w9, #0xffff
ffffff8008b9ba70:      	b.ne	0xffffff8008b9ba50 <msm_csiphy_subdev_ioctl+0xd40>
ffffff8008b9ba74:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9ba78:      	ldr	w8, [x8, #0x70] ; [ffffff800a00d340 nf_conntrack_locks+0x8c0]
ffffff8008b9ba7c:      	add	x1, x21, x8
ffffff8008b9ba80:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9ba84:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9ba88:      	ldp	w9, w0, [x8, #0x78]
ffffff8008b9ba8c:      	add	x1, x21, x9
ffffff8008b9ba90:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9ba94:      	ldrh	w8, [sp, #0xa]
ffffff8008b9ba98:      	ands	w8, w8, #0x7
ffffff8008b9ba9c:      	b.eq	0xffffff8008b9bd98 <msm_csiphy_subdev_ioctl+0x1088>
ffffff8008b9baa0:      	mov	w9, #0x9400     // =37888
ffffff8008b9baa4:      	mov	w22, wzr
ffffff8008b9baa8:      	movk	w9, #0x7735, lsl #16
ffffff8008b9baac:      	mov	w24, w8
ffffff8008b9bab0:      	mul	x23, x23, x9
ffffff8008b9bab4:      	b	0xffffff8008b9bae0 <msm_csiphy_subdev_ioctl+0xdd0>
ffffff8008b9bab8:      	ldr	w0, [x8, #0x144] ; [ffffff800a00d414 nf_conntrack_locks+0x994]
ffffff8008b9babc:      	ldr	w8, [x8, #0x140] ; [ffffff800a00d410 nf_conntrack_locks+0x990]
ffffff8008b9bac0:      	add	x8, x21, x8
ffffff8008b9bac4:      	add	x1, x8, x25
ffffff8008b9bac8:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bacc:      	ubfx	w8, w24, #1, #15
ffffff8008b9bad0:      	add	w22, w22, #0x1
ffffff8008b9bad4:      	ubfx	w9, w24, #1, #3
ffffff8008b9bad8:      	mov	w24, w8
ffffff8008b9badc:      	cbz	w9, 0xffffff8008b9bd98 <msm_csiphy_subdev_ioctl+0x1088>
ffffff8008b9bae0:      	tbz	w8, #0x0, 0xffffff8008b9bacc <msm_csiphy_subdev_ioctl+0xdbc>
ffffff8008b9bae4:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bae8:      	ldr	w9, [x8, #0x128] ; [ffffff800a00d3f8 nf_conntrack_locks+0x978]
ffffff8008b9baec:      	ldr	w0, [x8, #0x12c] ; [ffffff800a00d3fc nf_conntrack_locks+0x97c]
ffffff8008b9baf0:      	add	x8, x21, x9
ffffff8008b9baf4:      	and	x9, x22, #0xff
ffffff8008b9baf8:      	lsl	x25, x9, #9
ffffff8008b9bafc:      	add	x1, x8, x25
ffffff8008b9bb00:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bb04:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bb08:      	ldr	w9, [x8, #0x130] ; [ffffff800a00d400 nf_conntrack_locks+0x980]
ffffff8008b9bb0c:      	ldr	w0, [x8, #0x134] ; [ffffff800a00d404 nf_conntrack_locks+0x984]
ffffff8008b9bb10:      	add	x8, x21, x9
ffffff8008b9bb14:      	add	x1, x8, x25
ffffff8008b9bb18:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bb1c:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bb20:      	ldr	w9, [x8, #0x148] ; [ffffff800a00d418 nf_conntrack_locks+0x998]
ffffff8008b9bb24:      	ldr	w0, [x8, #0x14c] ; [ffffff800a00d41c nf_conntrack_locks+0x99c]
ffffff8008b9bb28:      	add	x8, x21, x9
ffffff8008b9bb2c:      	add	x1, x8, x25
ffffff8008b9bb30:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bb34:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bb38:      	ldr	w9, [x8, #0x150] ; [ffffff800a00d420 nf_conntrack_locks+0x9a0]
ffffff8008b9bb3c:      	ldr	w0, [x8, #0x154] ; [ffffff800a00d424 nf_conntrack_locks+0x9a4]
ffffff8008b9bb40:      	add	x8, x21, x9
ffffff8008b9bb44:      	add	x1, x8, x25
ffffff8008b9bb48:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bb4c:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bb50:      	ldp	w9, w0, [x8, #0x98]
ffffff8008b9bb54:      	add	x8, x21, x9
ffffff8008b9bb58:      	add	x1, x8, x25
ffffff8008b9bb5c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bb60:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bb64:      	mov	w0, wzr
ffffff8008b9bb68:      	ldr	w8, [x8, #0xa0] ; [ffffff800a00d370 nf_conntrack_locks+0x8f0]
ffffff8008b9bb6c:      	add	x8, x21, x8
ffffff8008b9bb70:      	add	x1, x8, x25
ffffff8008b9bb74:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bb78:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bb7c:      	ldrb	w0, [sp, #0x9]
ffffff8008b9bb80:      	ldr	w8, [x8, #0xa8] ; [ffffff800a00d378 nf_conntrack_locks+0x8f8]
ffffff8008b9bb84:      	add	x8, x21, x8
ffffff8008b9bb88:      	add	x1, x8, x25
ffffff8008b9bb8c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bb90:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bb94:      	ldp	w9, w0, [x8, #0xb0]
ffffff8008b9bb98:      	add	x8, x21, x9
ffffff8008b9bb9c:      	add	x1, x8, x25
ffffff8008b9bba0:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bba4:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bba8:      	ldp	w9, w0, [x8, #0xb8]
ffffff8008b9bbac:      	add	x8, x21, x9
ffffff8008b9bbb0:      	add	x1, x8, x25
ffffff8008b9bbb4:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bbb8:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bbbc:      	ldp	w9, w0, [x8, #0xc0]
ffffff8008b9bbc0:      	add	x8, x21, x9
ffffff8008b9bbc4:      	add	x1, x8, x25
ffffff8008b9bbc8:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bbcc:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bbd0:      	ldp	w9, w0, [x8, #0xc8]
ffffff8008b9bbd4:      	add	x8, x21, x9
ffffff8008b9bbd8:      	add	x1, x8, x25
ffffff8008b9bbdc:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bbe0:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bbe4:      	ldp	w9, w0, [x8, #0xd0]
ffffff8008b9bbe8:      	add	x8, x21, x9
ffffff8008b9bbec:      	add	x1, x8, x25
ffffff8008b9bbf0:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bbf4:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bbf8:      	ldp	w9, w0, [x8, #0xd8]
ffffff8008b9bbfc:      	add	x8, x21, x9
ffffff8008b9bc00:      	add	x1, x8, x25
ffffff8008b9bc04:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bc08:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bc0c:      	ldp	w9, w0, [x8, #0xe0]
ffffff8008b9bc10:      	add	x8, x21, x9
ffffff8008b9bc14:      	add	x1, x8, x25
ffffff8008b9bc18:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bc1c:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bc20:      	ldp	w9, w0, [x8, #0xe8]
ffffff8008b9bc24:      	add	x8, x21, x9
ffffff8008b9bc28:      	add	x1, x8, x25
ffffff8008b9bc2c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bc30:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bc34:      	ldr	w9, [x8, #0x100] ; [ffffff800a00d3d0 nf_conntrack_locks+0x950]
ffffff8008b9bc38:      	ldr	w0, [x8, #0x104] ; [ffffff800a00d3d4 nf_conntrack_locks+0x954]
ffffff8008b9bc3c:      	add	x8, x21, x9
ffffff8008b9bc40:      	add	x1, x8, x25
ffffff8008b9bc44:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bc48:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bc4c:      	ldr	w9, [x8, #0x108] ; [ffffff800a00d3d8 nf_conntrack_locks+0x958]
ffffff8008b9bc50:      	ldr	w0, [x8, #0x10c] ; [ffffff800a00d3dc nf_conntrack_locks+0x95c]
ffffff8008b9bc54:      	add	x8, x21, x9
ffffff8008b9bc58:      	add	x1, x8, x25
ffffff8008b9bc5c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bc60:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bc64:      	ldr	w9, [x8, #0x110] ; [ffffff800a00d3e0 nf_conntrack_locks+0x960]
ffffff8008b9bc68:      	ldr	w0, [x8, #0x114] ; [ffffff800a00d3e4 nf_conntrack_locks+0x964]
ffffff8008b9bc6c:      	add	x8, x21, x9
ffffff8008b9bc70:      	add	x1, x8, x25
ffffff8008b9bc74:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bc78:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bc7c:      	ldr	w9, [x8, #0x118] ; [ffffff800a00d3e8 nf_conntrack_locks+0x968]
ffffff8008b9bc80:      	ldr	w0, [x8, #0x11c] ; [ffffff800a00d3ec nf_conntrack_locks+0x96c]
ffffff8008b9bc84:      	add	x8, x21, x9
ffffff8008b9bc88:      	add	x1, x8, x25
ffffff8008b9bc8c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bc90:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bc94:      	ldr	w9, [x8, #0x120] ; [ffffff800a00d3f0 nf_conntrack_locks+0x970]
ffffff8008b9bc98:      	ldr	w0, [x8, #0x124] ; [ffffff800a00d3f4 nf_conntrack_locks+0x974]
ffffff8008b9bc9c:      	add	x8, x21, x9
ffffff8008b9bca0:      	add	x1, x8, x25
ffffff8008b9bca4:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bca8:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bcac:      	ldr	w9, [x8, #0x130] ; [ffffff800a00d400 nf_conntrack_locks+0x980]
ffffff8008b9bcb0:      	ldr	w0, [x8, #0x134] ; [ffffff800a00d404 nf_conntrack_locks+0x984]
ffffff8008b9bcb4:      	add	x8, x21, x9
ffffff8008b9bcb8:      	add	x1, x8, x25
ffffff8008b9bcbc:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bcc0:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bcc4:      	ldr	w9, [x8, #0x138] ; [ffffff800a00d408 nf_conntrack_locks+0x988]
ffffff8008b9bcc8:      	ldr	w0, [x8, #0x13c] ; [ffffff800a00d40c nf_conntrack_locks+0x98c]
ffffff8008b9bccc:      	add	x8, x21, x9
ffffff8008b9bcd0:      	add	x1, x8, x25
ffffff8008b9bcd4:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bcd8:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bcdc:      	ldr	w9, [x8, #0x158] ; [ffffff800a00d428 nf_conntrack_locks+0x9a8]
ffffff8008b9bce0:      	ldr	w0, [x8, #0x15c] ; [ffffff800a00d42c nf_conntrack_locks+0x9ac]
ffffff8008b9bce4:      	add	x8, x21, x9
ffffff8008b9bce8:      	add	x1, x8, x25
ffffff8008b9bcec:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bcf0:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bcf4:      	ldr	w9, [x8, #0x160] ; [ffffff800a00d430 nf_conntrack_locks+0x9b0]
ffffff8008b9bcf8:      	ldr	w0, [x8, #0x164] ; [ffffff800a00d434 nf_conntrack_locks+0x9b4]
ffffff8008b9bcfc:      	add	x8, x21, x9
ffffff8008b9bd00:      	add	x1, x8, x25
ffffff8008b9bd04:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bd08:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bd0c:      	ldr	w9, [x8, #0x168] ; [ffffff800a00d438 nf_conntrack_locks+0x9b8]
ffffff8008b9bd10:      	ldr	w0, [x8, #0x16c] ; [ffffff800a00d43c nf_conntrack_locks+0x9bc]
ffffff8008b9bd14:      	add	x8, x21, x9
ffffff8008b9bd18:      	add	x1, x8, x25
ffffff8008b9bd1c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bd20:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bd24:      	ldr	w9, [x8, #0x180] ; [ffffff800a00d450 nf_conntrack_locks+0x9d0]
ffffff8008b9bd28:      	ldr	w0, [x8, #0x184] ; [ffffff800a00d454 nf_conntrack_locks+0x9d4]
ffffff8008b9bd2c:      	add	x8, x21, x9
ffffff8008b9bd30:      	add	x1, x8, x25
ffffff8008b9bd34:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bd38:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bd3c:      	ldp	w9, w0, [x8, #0x80]
ffffff8008b9bd40:      	add	x8, x21, x9
ffffff8008b9bd44:      	add	x1, x8, x25
ffffff8008b9bd48:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bd4c:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bd50:      	ldp	w9, w0, [x8, #0x88]
ffffff8008b9bd54:      	add	x8, x21, x9
ffffff8008b9bd58:      	add	x1, x8, x25
ffffff8008b9bd5c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bd60:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bd64:      	ldp	w9, w0, [x8, #0x90]
ffffff8008b9bd68:      	add	x8, x21, x9
ffffff8008b9bd6c:      	add	x1, x8, x25
ffffff8008b9bd70:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bd74:      	ldr	w9, [x20, #0x2c8]
ffffff8008b9bd78:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bd7c:      	cmp	w9, #0x35
ffffff8008b9bd80:      	b.ne	0xffffff8008b9bab8 <msm_csiphy_subdev_ioctl+0xda8>
ffffff8008b9bd84:      	ldr	x9, [sp, #0x18]
ffffff8008b9bd88:      	cmp	x9, x23
ffffff8008b9bd8c:      	b.ls	0xffffff8008b9bab8 <msm_csiphy_subdev_ioctl+0xda8>
ffffff8008b9bd90:      	mov	w0, #0x40       // =64
ffffff8008b9bd94:      	b	0xffffff8008b9babc <msm_csiphy_subdev_ioctl+0xdac>
ffffff8008b9bd98:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bd9c:      	mov	w10, #0x2       // =2
ffffff8008b9bda0:      	ldrb	w9, [sp, #0xc]
ffffff8008b9bda4:      	ldr	w8, [x8, #0x190] ; [ffffff800a00d460 nf_conntrack_locks+0x9e0]
ffffff8008b9bda8:      	cmp	w9, #0x1
ffffff8008b9bdac:      	mov	w9, #0x6        // =6
ffffff8008b9bdb0:      	csel	w0, w10, w9, eq
ffffff8008b9bdb4:      	add	x1, x21, x8
ffffff8008b9bdb8:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bdbc:      	mov	w0, #0xa        // =10
ffffff8008b9bdc0:      	mov	w1, #0xf        // =15
ffffff8008b9bdc4:      	bl	0xffffff80091f4a48 <usleep_range> ; usleep_range
ffffff8008b9bdc8:      	mov	x0, x20
ffffff8008b9bdcc:      	bl	0xffffff8008b9d008 <msm_csiphy_cphy_irq_config> ; msm_csiphy_cphy_irq_config
ffffff8008b9bdd0:      	mov	w8, #0x14       // =20
ffffff8008b9bdd4:      	b	0xffffff8008b9c0bc <msm_csiphy_subdev_ioctl+0x13ac>
ffffff8008b9bdd8:      	mov	w8, #0x4        // =4
ffffff8008b9bddc:      	str	w8, [x20, #0x5a0]
ffffff8008b9bde0:      	b	0xffffff8008b9be00 <msm_csiphy_subdev_ioctl+0x10f0>
ffffff8008b9bde4:      	ldr	x8, [x20, #0x5a8]
ffffff8008b9bde8:      	ldr	x9, [sp, #0x18]
ffffff8008b9bdec:      	cmp	x8, x9
ffffff8008b9bdf0:      	b.eq	0xffffff8008b9c4bc <msm_csiphy_subdev_ioctl+0x17ac>
ffffff8008b9bdf4:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9bdf8:      	add	x0, x0, #0x653 ; =ffffff8009a2c653 statistics_mode+0x770b ''
ffffff8008b9bdfc:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9be00:      	ldrb	w8, [sp, #0xd]
ffffff8008b9be04:      	and	w9, w21, #0xffffff0f
ffffff8008b9be08:      	mov	w24, #0x2       // =2
ffffff8008b9be0c:      	mov	w21, #0x2       // =2
ffffff8008b9be10:      	orr	w0, w9, w8, lsl #4
ffffff8008b9be14:      	b	0xffffff8008b9be54 <msm_csiphy_subdev_ioctl+0x1144>
ffffff8008b9be18:      	mov	w8, #0x4        // =4
ffffff8008b9be1c:      	str	w8, [x20, #0x5a0]
ffffff8008b9be20:      	b	0xffffff8008b9be40 <msm_csiphy_subdev_ioctl+0x1130>
ffffff8008b9be24:      	ldr	x8, [x20, #0x5a8]
ffffff8008b9be28:      	ldr	x9, [sp, #0x18]
ffffff8008b9be2c:      	cmp	x8, x9
ffffff8008b9be30:      	b.eq	0xffffff8008b9c4bc <msm_csiphy_subdev_ioctl+0x17ac>
ffffff8008b9be34:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9be38:      	add	x0, x0, #0x653 ; =ffffff8009a2c653 statistics_mode+0x770b ''
ffffff8008b9be3c:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9be40:      	ldrb	w8, [sp, #0xd]
ffffff8008b9be44:      	and	w9, w21, #0xfffffff0
ffffff8008b9be48:      	mov	w21, #0x2       // =2
ffffff8008b9be4c:      	mov	w24, #0x1       // =1
ffffff8008b9be50:      	orr	w0, w9, w8
ffffff8008b9be54:      	ldr	x1, [x20, #0x2a0]
ffffff8008b9be58:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9be5c:      	dsb	sy
ffffff8008b9be60:      	cmp	w24, #0x1
ffffff8008b9be64:      	b.hi	0xffffff8008b9bf18 <msm_csiphy_subdev_ioctl+0x1208>
ffffff8008b9be68:      	add	x1, sp, #0x8
ffffff8008b9be6c:      	mov	x0, x20
ffffff8008b9be70:      	mov	w2, #0x1        // =1
ffffff8008b9be74:      	mov	w3, w21
ffffff8008b9be78:      	bl	0xffffff8008b9cde0 <msm_csiphy_snps_2_lane_config> ; msm_csiphy_snps_2_lane_config
ffffff8008b9be7c:      	tbnz	w0, #0x1f, 0xffffff8008b9c010 <msm_csiphy_subdev_ioctl+0x1300>
ffffff8008b9be80:      	cbz	w24, 0xffffff8008b9bf18 <msm_csiphy_subdev_ioctl+0x1208>
ffffff8008b9be84:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9be88:      	ldr	x22, [x20, #0x298]
ffffff8008b9be8c:      	ldr	w9, [x8, #0x6e0] ; [ffffff800a00d9b0 nf_conntrack_locks+0xf30]
ffffff8008b9be90:      	ldrh	w21, [x8, #0x6e4] ; [ffffff800a00d9b4 nf_conntrack_locks+0xf34]
ffffff8008b9be94:      	add	x1, x22, x9
ffffff8008b9be98:      	mov	w0, w21
ffffff8008b9be9c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bea0:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bea4:      	mov	w0, w21
ffffff8008b9bea8:      	ldr	w8, [x8, #0x6e0] ; [ffffff800a00d9b0 nf_conntrack_locks+0xf30]
ffffff8008b9beac:      	add	x8, x22, x8
ffffff8008b9beb0:      	add	x1, x8, #0x4 ; =ffffff800a00d2d4 nf_conntrack_locks+0x854 ''
ffffff8008b9beb4:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9beb8:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bebc:      	mov	w0, w21
ffffff8008b9bec0:      	ldr	w8, [x8, #0x6e0] ; [ffffff800a00d9b0 nf_conntrack_locks+0xf30]
ffffff8008b9bec4:      	add	x8, x22, x8
ffffff8008b9bec8:      	add	x1, x8, #0x8 ; =ffffff800a00d2d8 nf_conntrack_locks+0x858 ''
ffffff8008b9becc:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bed0:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bed4:      	mov	w0, w21
ffffff8008b9bed8:      	ldr	w8, [x8, #0x6e0] ; [ffffff800a00d9b0 nf_conntrack_locks+0xf30]
ffffff8008b9bedc:      	add	x8, x22, x8
ffffff8008b9bee0:      	add	x1, x8, #0xc ; =ffffff800a00d2dc nf_conntrack_locks+0x85c ''
ffffff8008b9bee4:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bee8:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9beec:      	mov	w0, w21
ffffff8008b9bef0:      	ldr	w8, [x8, #0x6e8] ; [ffffff800a00d9b8 nf_conntrack_locks+0xf38]
ffffff8008b9bef4:      	add	x1, x22, x8
ffffff8008b9bef8:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9befc:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bf00:      	mov	w0, w21
ffffff8008b9bf04:      	ldr	w8, [x8, #0x6e8] ; [ffffff800a00d9b8 nf_conntrack_locks+0xf38]
ffffff8008b9bf08:      	add	x8, x22, x8
ffffff8008b9bf0c:      	add	x1, x8, #0x4 ; =ffffff800a00d2d4 nf_conntrack_locks+0x854 ''
ffffff8008b9bf10:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bf14:      	b	0xffffff8008b9bfd0 <msm_csiphy_subdev_ioctl+0x12c0>
ffffff8008b9bf18:      	add	x1, sp, #0x8
ffffff8008b9bf1c:      	mov	x0, x20
ffffff8008b9bf20:      	mov	w2, #0x2        // =2
ffffff8008b9bf24:      	mov	w3, w21
ffffff8008b9bf28:      	bl	0xffffff8008b9cde0 <msm_csiphy_snps_2_lane_config> ; msm_csiphy_snps_2_lane_config
ffffff8008b9bf2c:      	tbnz	w0, #0x1f, 0xffffff8008b9bfe8 <msm_csiphy_subdev_ioctl+0x12d8>
ffffff8008b9bf30:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bf34:      	add	x22, x20, #0x2d8
ffffff8008b9bf38:      	ldr	x25, [x20, #0x298]
ffffff8008b9bf3c:      	ldr	w9, [x8, #0x6e0] ; [ffffff800a00d9b0 nf_conntrack_locks+0xf30]
ffffff8008b9bf40:      	ldrh	w21, [x8, #0x6e4] ; [ffffff800a00d9b4 nf_conntrack_locks+0xf34]
ffffff8008b9bf44:      	add	x1, x25, x9
ffffff8008b9bf48:      	mov	w0, w21
ffffff8008b9bf4c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bf50:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bf54:      	mov	w0, w21
ffffff8008b9bf58:      	ldr	w8, [x8, #0x6e0] ; [ffffff800a00d9b0 nf_conntrack_locks+0xf30]
ffffff8008b9bf5c:      	add	x8, x25, x8
ffffff8008b9bf60:      	add	x1, x8, #0x4 ; =ffffff800a00d2d4 nf_conntrack_locks+0x854 ''
ffffff8008b9bf64:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bf68:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bf6c:      	mov	w0, w21
ffffff8008b9bf70:      	ldr	w8, [x8, #0x6e0] ; [ffffff800a00d9b0 nf_conntrack_locks+0xf30]
ffffff8008b9bf74:      	add	x8, x25, x8
ffffff8008b9bf78:      	add	x1, x8, #0x8 ; =ffffff800a00d2d8 nf_conntrack_locks+0x858 ''
ffffff8008b9bf7c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bf80:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bf84:      	mov	w0, w21
ffffff8008b9bf88:      	ldr	w8, [x8, #0x6e0] ; [ffffff800a00d9b0 nf_conntrack_locks+0xf30]
ffffff8008b9bf8c:      	add	x8, x25, x8
ffffff8008b9bf90:      	add	x1, x8, #0xc ; =ffffff800a00d2dc nf_conntrack_locks+0x85c ''
ffffff8008b9bf94:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bf98:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bf9c:      	mov	w0, w21
ffffff8008b9bfa0:      	ldr	w8, [x8, #0x6e8] ; [ffffff800a00d9b8 nf_conntrack_locks+0xf38]
ffffff8008b9bfa4:      	add	x1, x25, x8
ffffff8008b9bfa8:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bfac:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bfb0:      	mov	w0, w21
ffffff8008b9bfb4:      	ldr	w8, [x8, #0x6e8] ; [ffffff800a00d9b8 nf_conntrack_locks+0xf38]
ffffff8008b9bfb8:      	add	x8, x25, x8
ffffff8008b9bfbc:      	add	x1, x8, #0x4 ; =ffffff800a00d2d4 nf_conntrack_locks+0x854 ''
ffffff8008b9bfc0:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9bfc4:      	cmp	w24, #0x2
ffffff8008b9bfc8:      	b.hs	0xffffff8008b9bffc <msm_csiphy_subdev_ioctl+0x12ec>
ffffff8008b9bfcc:      	cbz	w24, 0xffffff8008b9c0c8 <msm_csiphy_subdev_ioctl+0x13b8>
ffffff8008b9bfd0:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9bfd4:      	add	x22, x20, #0x2d8
ffffff8008b9bfd8:      	mov	w0, #0x3        // =3
ffffff8008b9bfdc:      	mov	w21, #0x3       // =3
ffffff8008b9bfe0:      	add	x8, x8, #0x6d0 ; =ffffff800a00d9a0 nf_conntrack_locks+0xf20 ''
ffffff8008b9bfe4:      	b	0xffffff8008b9c308 <msm_csiphy_subdev_ioctl+0x15f8>
ffffff8008b9bfe8:      	mov	w22, w0
ffffff8008b9bfec:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9bff0:      	add	x0, x0, #0x5bf ; =ffffff8009a2c5bf statistics_mode+0x7677 ''
ffffff8008b9bff4:      	mov	w2, #0x197      // =407
ffffff8008b9bff8:      	b	0xffffff8008b9c020 <msm_csiphy_subdev_ioctl+0x1310>
ffffff8008b9bffc:      	ldr	x8, [x22]
ffffff8008b9c000:      	mov	w0, #0xc        // =12
ffffff8008b9c004:      	mov	w21, #0xc       // =12
ffffff8008b9c008:      	add	x8, x8, #0x6d0 ; =ffffff800a00e070 noirqdebug ''
ffffff8008b9c00c:      	b	0xffffff8008b9c308 <msm_csiphy_subdev_ioctl+0x15f8>
ffffff8008b9c010:      	mov	w22, w0
ffffff8008b9c014:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9c018:      	add	x0, x0, #0x5bf ; =ffffff8009a2c5bf statistics_mode+0x7677 ''
ffffff8008b9c01c:      	mov	w2, #0x18d      // =397
ffffff8008b9c020:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9c024:      	add	x1, x1, #0x637 ; =ffffff8009a2c637 statistics_mode+0x76ef 'msm_csiphy_snps_lane_config'
ffffff8008b9c028:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9c02c:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9c030:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9c034:      	add	x0, x0, #0x5bf ; =ffffff8009a2c5bf statistics_mode+0x7677 ''
ffffff8008b9c038:      	mov	w2, #0x515      // =1301
ffffff8008b9c03c:      	add	x1, x1, #0x56b ; =ffffff8009a2c56b statistics_mode+0x7623 'msm_csiphy_lane_config'
ffffff8008b9c040:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9c044:      	b	0xffffff8008b9c4c0 <msm_csiphy_subdev_ioctl+0x17b0>
ffffff8008b9c048:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9c04c:      	mov	w0, w21
ffffff8008b9c050:      	ldr	w8, [x8, #0x70] ; [ffffff800a00e0e0 __futex_data.0]
ffffff8008b9c054:      	add	x1, x22, x8
ffffff8008b9c058:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c05c:      	ldrb	w9, [sp, #0xc]
ffffff8008b9c060:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9c064:      	cmp	w9, #0x1
ffffff8008b9c068:      	b.ne	0xffffff8008b9c4d4 <msm_csiphy_subdev_ioctl+0x17c4>
ffffff8008b9c06c:      	add	x1, x8, #0x2d0 ; =ffffff800a00e340 event_hash+0x1f0 ''
ffffff8008b9c070:      	add	x0, sp, #0x20
ffffff8008b9c074:      	mov	w2, #0x3c0      // =960
ffffff8008b9c078:      	add	x22, sp, #0x20
ffffff8008b9c07c:      	bl	0xffffff80091d4a00 <memcpy> ; memcpy
ffffff8008b9c080:      	mov	x21, xzr
ffffff8008b9c084:      	orr	x22, x22, #0x4
ffffff8008b9c088:      	ldp	w8, w0, [x22, #-0x4]
ffffff8008b9c08c:      	orr	w9, w8, w0
ffffff8008b9c090:      	cbz	w9, 0xffffff8008b9c0b0 <msm_csiphy_subdev_ioctl+0x13a0>
ffffff8008b9c094:      	ldr	x9, [x20, #0x298]
ffffff8008b9c098:      	add	x1, x9, x8
ffffff8008b9c09c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c0a0:      	add	x21, x21, #0x1
ffffff8008b9c0a4:      	add	x22, x22, #0x8
ffffff8008b9c0a8:      	cmp	x21, #0x78
ffffff8008b9c0ac:      	b.ne	0xffffff8008b9c088 <msm_csiphy_subdev_ioctl+0x1378>
ffffff8008b9c0b0:      	mov	x0, x20
ffffff8008b9c0b4:      	bl	0xffffff8008b9d008 <msm_csiphy_cphy_irq_config> ; msm_csiphy_cphy_irq_config
ffffff8008b9c0b8:      	mov	w8, #0xb        // =11
ffffff8008b9c0bc:      	mov	w22, wzr
ffffff8008b9c0c0:      	strb	w8, [x20, #0x55d]
ffffff8008b9c0c4:      	b	0xffffff8008b9b128 <msm_csiphy_subdev_ioctl+0x418>
ffffff8008b9c0c8:      	ldr	x8, [x22]
ffffff8008b9c0cc:      	mov	w0, #0xf        // =15
ffffff8008b9c0d0:      	mov	w21, #0xf       // =15
ffffff8008b9c0d4:      	ldr	w8, [x8, #0x6d0] ; [ffffff800a00e740 fault_around_bytes]
ffffff8008b9c0d8:      	add	x1, x23, x8
ffffff8008b9c0dc:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c0e0:      	ldr	x8, [x22]
ffffff8008b9c0e4:      	ldr	w9, [x8, #0x740] ; [ffffff800a00e7b0 nr_swapper_spaces+0x54]
ffffff8008b9c0e8:      	ldr	w0, [x8, #0x744] ; [ffffff800a00e7b4 nr_swapper_spaces+0x58]
ffffff8008b9c0ec:      	add	x1, x23, x9
ffffff8008b9c0f0:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c0f4:      	ldr	x8, [x22]
ffffff8008b9c0f8:      	ldr	w9, [x8, #0x744] ; [ffffff800a00e7b4 nr_swapper_spaces+0x58]
ffffff8008b9c0fc:      	ldr	w8, [x8, #0x740] ; [ffffff800a00e7b0 nr_swapper_spaces+0x54]
ffffff8008b9c100:      	cmp	w9, #0x0
ffffff8008b9c104:      	add	x8, x23, x8
ffffff8008b9c108:      	cset	w0, eq
ffffff8008b9c10c:      	add	x1, x8, #0x800 ; =ffffff800a00e870 swapper_spaces+0x98 ''
ffffff8008b9c110:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c114:      	ldr	x8, [x22]
ffffff8008b9c118:      	ldr	w8, [x8, #0x760] ; [ffffff800a00e7d0 nr_swapper_spaces+0x74]
ffffff8008b9c11c:      	add	x0, x23, x8
ffffff8008b9c120:      	bl	0xffffff8008b82628 <msm_camera_io_r> ; msm_camera_io_r
ffffff8008b9c124:      	ldr	x8, [x22]
ffffff8008b9c128:      	orr	w0, w0, #0x20
ffffff8008b9c12c:      	ldr	w8, [x8, #0x760] ; [ffffff800a00e7d0 nr_swapper_spaces+0x74]
ffffff8008b9c130:      	add	x1, x23, x8
ffffff8008b9c134:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c138:      	ldr	x8, [x22]
ffffff8008b9c13c:      	ldr	w8, [x8, #0x760] ; [ffffff800a00e7d0 nr_swapper_spaces+0x74]
ffffff8008b9c140:      	add	x8, x23, x8
ffffff8008b9c144:      	add	x0, x8, #0x800 ; =ffffff800a00e870 swapper_spaces+0x98 ''
ffffff8008b9c148:      	bl	0xffffff8008b82628 <msm_camera_io_r> ; msm_camera_io_r
ffffff8008b9c14c:      	ldr	x8, [x22]
ffffff8008b9c150:      	orr	w0, w0, #0x20
ffffff8008b9c154:      	ldr	w8, [x8, #0x760] ; [ffffff800a00e7d0 nr_swapper_spaces+0x74]
ffffff8008b9c158:      	add	x8, x23, x8
ffffff8008b9c15c:      	add	x1, x8, #0x800 ; =ffffff800a00e870 swapper_spaces+0x98 ''
ffffff8008b9c160:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c164:      	ldr	x8, [x22]
ffffff8008b9c168:      	ldr	w8, [x8, #0x768] ; [ffffff800a00e7d8 swapper_spaces]
ffffff8008b9c16c:      	add	x0, x23, x8
ffffff8008b9c170:      	bl	0xffffff8008b82628 <msm_camera_io_r> ; msm_camera_io_r
ffffff8008b9c174:      	ldr	x8, [x22]
ffffff8008b9c178:      	orr	w0, w0, #0x20
ffffff8008b9c17c:      	ldr	w8, [x8, #0x768] ; [ffffff800a00e7d8 swapper_spaces]
ffffff8008b9c180:      	add	x1, x23, x8
ffffff8008b9c184:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c188:      	ldr	x8, [x22]
ffffff8008b9c18c:      	ldr	w8, [x8, #0x768] ; [ffffff800a00e7d8 swapper_spaces]
ffffff8008b9c190:      	add	x8, x23, x8
ffffff8008b9c194:      	add	x0, x8, #0x800 ; =ffffff800a00e870 swapper_spaces+0x98 ''
ffffff8008b9c198:      	bl	0xffffff8008b82628 <msm_camera_io_r> ; msm_camera_io_r
ffffff8008b9c19c:      	ldr	x8, [x22]
ffffff8008b9c1a0:      	orr	w0, w0, #0x20
ffffff8008b9c1a4:      	ldr	w8, [x8, #0x768] ; [ffffff800a00e7d8 swapper_spaces]
ffffff8008b9c1a8:      	add	x8, x23, x8
ffffff8008b9c1ac:      	add	x1, x8, #0x800 ; =ffffff800a00e870 swapper_spaces+0x98 ''
ffffff8008b9c1b0:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c1b4:      	ldr	x8, [x22]
ffffff8008b9c1b8:      	mov	x25, x22
ffffff8008b9c1bc:      	ldr	w9, [x8, #0x770] ; [ffffff800a00e7e0 swapper_spaces+0x8]
ffffff8008b9c1c0:      	ldr	w22, [x8, #0x774] ; [ffffff800a00e7e4 swapper_spaces+0xc]
ffffff8008b9c1c4:      	add	x1, x23, x9
ffffff8008b9c1c8:      	mov	w0, w22
ffffff8008b9c1cc:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c1d0:      	ldr	x8, [x25]
ffffff8008b9c1d4:      	orr	w0, w22, #0x8
ffffff8008b9c1d8:      	mov	x22, x25
ffffff8008b9c1dc:      	ldr	w8, [x8, #0x770] ; [ffffff800a00e7e0 swapper_spaces+0x8]
ffffff8008b9c1e0:      	add	x8, x23, x8
ffffff8008b9c1e4:      	add	x1, x8, #0x800 ; =ffffff800a00e870 swapper_spaces+0x98 ''
ffffff8008b9c1e8:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c1ec:      	ldr	x8, [x25]
ffffff8008b9c1f0:      	ldr	w8, [x8, #0x700] ; [ffffff800a00e770 nr_swapper_spaces+0x14]
ffffff8008b9c1f4:      	add	x8, x23, x8
ffffff8008b9c1f8:      	add	x0, x8, #0x800 ; =ffffff800a00e870 swapper_spaces+0x98 ''
ffffff8008b9c1fc:      	bl	0xffffff8008b82628 <msm_camera_io_r> ; msm_camera_io_r
ffffff8008b9c200:      	ldr	x8, [x25]
ffffff8008b9c204:      	orr	w0, w0, #0x3
ffffff8008b9c208:      	ldr	w8, [x8, #0x700] ; [ffffff800a00e770 nr_swapper_spaces+0x14]
ffffff8008b9c20c:      	add	x8, x23, x8
ffffff8008b9c210:      	add	x1, x8, #0x800 ; =ffffff800a00e870 swapper_spaces+0x98 ''
ffffff8008b9c214:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c218:      	ldr	x8, [x25]
ffffff8008b9c21c:      	ldr	w8, [x8, #0x708] ; [ffffff800a00e778 nr_swapper_spaces+0x1c]
ffffff8008b9c220:      	add	x8, x23, x8
ffffff8008b9c224:      	add	x0, x8, #0x800 ; =ffffff800a00e870 swapper_spaces+0x98 ''
ffffff8008b9c228:      	bl	0xffffff8008b82628 <msm_camera_io_r> ; msm_camera_io_r
ffffff8008b9c22c:      	ldr	x8, [x25]
ffffff8008b9c230:      	and	w9, w0, #0xfffffffc
ffffff8008b9c234:      	orr	w0, w9, #0x2
ffffff8008b9c238:      	ldr	w8, [x8, #0x708] ; [ffffff800a00e778 nr_swapper_spaces+0x1c]
ffffff8008b9c23c:      	add	x8, x23, x8
ffffff8008b9c240:      	add	x1, x8, #0x800 ; =ffffff800a00e870 swapper_spaces+0x98 ''
ffffff8008b9c244:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c248:      	ldr	x8, [x25]
ffffff8008b9c24c:      	ldr	w8, [x8, #0x758] ; [ffffff800a00e7c8 nr_swapper_spaces+0x6c]
ffffff8008b9c250:      	add	x0, x23, x8
ffffff8008b9c254:      	bl	0xffffff8008b82628 <msm_camera_io_r> ; msm_camera_io_r
ffffff8008b9c258:      	ldr	x8, [x25]
ffffff8008b9c25c:      	orr	w0, w0, #0x4
ffffff8008b9c260:      	ldr	w8, [x8, #0x758] ; [ffffff800a00e7c8 nr_swapper_spaces+0x6c]
ffffff8008b9c264:      	add	x1, x23, x8
ffffff8008b9c268:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c26c:      	ldr	x8, [x25]
ffffff8008b9c270:      	ldr	w8, [x8, #0x758] ; [ffffff800a00e7c8 nr_swapper_spaces+0x6c]
ffffff8008b9c274:      	add	x8, x23, x8
ffffff8008b9c278:      	add	x0, x8, #0x800 ; =ffffff800a00e870 swapper_spaces+0x98 ''
ffffff8008b9c27c:      	bl	0xffffff8008b82628 <msm_camera_io_r> ; msm_camera_io_r
ffffff8008b9c280:      	ldr	x8, [x25]
ffffff8008b9c284:      	and	w9, w0, #0xfffffff3
ffffff8008b9c288:      	mov	w10, #0x88      // =136
ffffff8008b9c28c:      	orr	w0, w9, w10
ffffff8008b9c290:      	ldr	w8, [x8, #0x758] ; [ffffff800a00e7c8 nr_swapper_spaces+0x6c]
ffffff8008b9c294:      	add	x8, x23, x8
ffffff8008b9c298:      	add	x1, x8, #0x800 ; =ffffff800a00e870 swapper_spaces+0x98 ''
ffffff8008b9c29c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c2a0:      	ldr	x8, [x25]
ffffff8008b9c2a4:      	ldr	w8, [x8, #0x748] ; [ffffff800a00e7b8 nr_swapper_spaces+0x5c]
ffffff8008b9c2a8:      	add	x8, x23, x8
ffffff8008b9c2ac:      	add	x0, x8, #0x800 ; =ffffff800a00e870 swapper_spaces+0x98 ''
ffffff8008b9c2b0:      	bl	0xffffff8008b82628 <msm_camera_io_r> ; msm_camera_io_r
ffffff8008b9c2b4:      	ldr	x8, [x25]
ffffff8008b9c2b8:      	orr	w0, w0, #0x80
ffffff8008b9c2bc:      	ldr	w8, [x8, #0x748] ; [ffffff800a00e7b8 nr_swapper_spaces+0x5c]
ffffff8008b9c2c0:      	add	x8, x23, x8
ffffff8008b9c2c4:      	add	x1, x8, #0x800 ; =ffffff800a00e870 swapper_spaces+0x98 ''
ffffff8008b9c2c8:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c2cc:      	ldr	x8, [x25]
ffffff8008b9c2d0:      	ldr	w9, [x8, #0x750] ; [ffffff800a00e7c0 nr_swapper_spaces+0x64]
ffffff8008b9c2d4:      	ldr	w0, [x8, #0x754] ; [ffffff800a00e7c4 nr_swapper_spaces+0x68]
ffffff8008b9c2d8:      	add	x8, x23, x9
ffffff8008b9c2dc:      	add	x1, x8, #0x800 ; =ffffff800a00e870 swapper_spaces+0x98 ''
ffffff8008b9c2e0:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c2e4:      	ldr	x8, [x25]
ffffff8008b9c2e8:      	ldr	w25, [x8, #0x6bc] ; [ffffff800a00e72c randomize_va_space+0x4]
ffffff8008b9c2ec:      	ldr	w8, [x8, #0x6b8] ; [ffffff800a00e728 randomize_va_space]
ffffff8008b9c2f0:      	and	w0, w25, #0xfffffffe
ffffff8008b9c2f4:      	add	x1, x23, x8
ffffff8008b9c2f8:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c2fc:      	ldr	x8, [x22]
ffffff8008b9c300:      	orr	w0, w25, #0x1
ffffff8008b9c304:      	add	x8, x8, #0x6b8 ; =ffffff800a00e728 randomize_va_space ''
ffffff8008b9c308:      	ldr	w8, [x8]
ffffff8008b9c30c:      	add	x1, x23, x8
ffffff8008b9c310:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c314:      	ldr	x8, [x22]
ffffff8008b9c318:      	mov	w0, w21
ffffff8008b9c31c:      	ldr	w8, [x8, #0x6c0] ; [ffffff800a00ede8 gic_data+0x220]
ffffff8008b9c320:      	add	x1, x23, x8
ffffff8008b9c324:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c328:      	cmp	w24, #0x1
ffffff8008b9c32c:      	b.hi	0xffffff8008b9c33c <msm_csiphy_subdev_ioctl+0x162c>
ffffff8008b9c330:      	cbz	w24, 0xffffff8008b9c344 <msm_csiphy_subdev_ioctl+0x1634>
ffffff8008b9c334:      	mov	w0, #0x1        // =1
ffffff8008b9c338:      	b	0xffffff8008b9c348 <msm_csiphy_subdev_ioctl+0x1638>
ffffff8008b9c33c:      	mov	w0, #0x2        // =2
ffffff8008b9c340:      	b	0xffffff8008b9c348 <msm_csiphy_subdev_ioctl+0x1638>
ffffff8008b9c344:      	mov	w0, #0x3        // =3
ffffff8008b9c348:      	ldr	x8, [x22]
ffffff8008b9c34c:      	ldr	w8, [x8, #0x6c8] ; [ffffff800a00edf0 gic_data+0x228]
ffffff8008b9c350:      	add	x1, x23, x8
ffffff8008b9c354:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c358:      	cmp	w24, #0x1
ffffff8008b9c35c:      	b.hi	0xffffff8008b9c36c <msm_csiphy_subdev_ioctl+0x165c>
ffffff8008b9c360:      	cbz	w24, 0xffffff8008b9c374 <msm_csiphy_subdev_ioctl+0x1664>
ffffff8008b9c364:      	mov	w0, #0x1        // =1
ffffff8008b9c368:      	b	0xffffff8008b9c378 <msm_csiphy_subdev_ioctl+0x1668>
ffffff8008b9c36c:      	mov	w0, #0x2        // =2
ffffff8008b9c370:      	b	0xffffff8008b9c378 <msm_csiphy_subdev_ioctl+0x1668>
ffffff8008b9c374:      	mov	w0, #0x3        // =3
ffffff8008b9c378:      	ldr	x8, [x22]
ffffff8008b9c37c:      	ldr	w8, [x8, #0x6d8] ; [ffffff800a00ee00 gic_data+0x238]
ffffff8008b9c380:      	add	x1, x23, x8
ffffff8008b9c384:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c388:      	cmp	w24, #0x1
ffffff8008b9c38c:      	b.hi	0xffffff8008b9c39c <msm_csiphy_subdev_ioctl+0x168c>
ffffff8008b9c390:      	cbz	w24, 0xffffff8008b9c3a4 <msm_csiphy_subdev_ioctl+0x1694>
ffffff8008b9c394:      	mov	w0, #0x5        // =5
ffffff8008b9c398:      	b	0xffffff8008b9c3a8 <msm_csiphy_subdev_ioctl+0x1698>
ffffff8008b9c39c:      	mov	w0, #0xa        // =10
ffffff8008b9c3a0:      	b	0xffffff8008b9c3a8 <msm_csiphy_subdev_ioctl+0x1698>
ffffff8008b9c3a4:      	mov	w0, #0xf        // =15
ffffff8008b9c3a8:      	ldr	x8, [x22]
ffffff8008b9c3ac:      	cmp	w24, #0x1
ffffff8008b9c3b0:      	cset	w21, hi
ffffff8008b9c3b4:      	ldr	w8, [x8, #0x6a0] ; [ffffff800a00edc8 gic_data+0x200]
ffffff8008b9c3b8:      	add	x1, x23, x8
ffffff8008b9c3bc:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c3c0:      	ldr	x8, [x22]
ffffff8008b9c3c4:      	add	x21, x23, x21, lsl #11
ffffff8008b9c3c8:      	ldr	w8, [x8, #0x730] ; [ffffff800a00ee58 gic_data+0x290]
ffffff8008b9c3cc:      	add	x0, x21, x8
ffffff8008b9c3d0:      	bl	0xffffff8008b82628 <msm_camera_io_r> ; msm_camera_io_r
ffffff8008b9c3d4:      	orr	w8, w0, #0x10
ffffff8008b9c3d8:      	cmp	w8, w0
ffffff8008b9c3dc:      	b.eq	0xffffff8008b9c4a8 <msm_csiphy_subdev_ioctl+0x1798>
ffffff8008b9c3e0:      	mov	w0, #0x64       // =100
ffffff8008b9c3e4:      	mov	w1, #0x96       // =150
ffffff8008b9c3e8:      	bl	0xffffff80091f4a48 <usleep_range> ; usleep_range
ffffff8008b9c3ec:      	ldr	x8, [x22]
ffffff8008b9c3f0:      	ldr	w8, [x8, #0x730] ; [ffffff800a00ee58 gic_data+0x290]
ffffff8008b9c3f4:      	add	x0, x21, x8
ffffff8008b9c3f8:      	bl	0xffffff8008b82628 <msm_camera_io_r> ; msm_camera_io_r
ffffff8008b9c3fc:      	orr	w8, w0, #0x10
ffffff8008b9c400:      	cmp	w8, w0
ffffff8008b9c404:      	b.eq	0xffffff8008b9c4a8 <msm_csiphy_subdev_ioctl+0x1798>
ffffff8008b9c408:      	mov	w0, #0x64       // =100
ffffff8008b9c40c:      	mov	w1, #0x96       // =150
ffffff8008b9c410:      	bl	0xffffff80091f4a48 <usleep_range> ; usleep_range
ffffff8008b9c414:      	ldr	x8, [x22]
ffffff8008b9c418:      	ldr	w8, [x8, #0x730] ; [ffffff800a00ee58 gic_data+0x290]
ffffff8008b9c41c:      	add	x0, x21, x8
ffffff8008b9c420:      	bl	0xffffff8008b82628 <msm_camera_io_r> ; msm_camera_io_r
ffffff8008b9c424:      	orr	w8, w0, #0x10
ffffff8008b9c428:      	cmp	w8, w0
ffffff8008b9c42c:      	b.eq	0xffffff8008b9c4a8 <msm_csiphy_subdev_ioctl+0x1798>
ffffff8008b9c430:      	mov	w0, #0x64       // =100
ffffff8008b9c434:      	mov	w1, #0x96       // =150
ffffff8008b9c438:      	bl	0xffffff80091f4a48 <usleep_range> ; usleep_range
ffffff8008b9c43c:      	ldr	x8, [x22]
ffffff8008b9c440:      	ldr	w8, [x8, #0x730] ; [ffffff800a00ee58 gic_data+0x290]
ffffff8008b9c444:      	add	x0, x21, x8
ffffff8008b9c448:      	bl	0xffffff8008b82628 <msm_camera_io_r> ; msm_camera_io_r
ffffff8008b9c44c:      	orr	w8, w0, #0x10
ffffff8008b9c450:      	cmp	w8, w0
ffffff8008b9c454:      	b.eq	0xffffff8008b9c4a8 <msm_csiphy_subdev_ioctl+0x1798>
ffffff8008b9c458:      	mov	w0, #0x64       // =100
ffffff8008b9c45c:      	mov	w1, #0x96       // =150
ffffff8008b9c460:      	bl	0xffffff80091f4a48 <usleep_range> ; usleep_range
ffffff8008b9c464:      	ldr	x8, [x22]
ffffff8008b9c468:      	ldr	w8, [x8, #0x730] ; [ffffff800a00ee58 gic_data+0x290]
ffffff8008b9c46c:      	add	x0, x21, x8
ffffff8008b9c470:      	bl	0xffffff8008b82628 <msm_camera_io_r> ; msm_camera_io_r
ffffff8008b9c474:      	orr	w8, w0, #0x10
ffffff8008b9c478:      	cmp	w8, w0
ffffff8008b9c47c:      	b.eq	0xffffff8008b9c4a8 <msm_csiphy_subdev_ioctl+0x1798>
ffffff8008b9c480:      	mov	w0, #0x64       // =100
ffffff8008b9c484:      	mov	w1, #0x96       // =150
ffffff8008b9c488:      	bl	0xffffff80091f4a48 <usleep_range> ; usleep_range
ffffff8008b9c48c:      	ldr	x8, [x22]
ffffff8008b9c490:      	ldr	w8, [x8, #0x730] ; [ffffff800a00ee58 gic_data+0x290]
ffffff8008b9c494:      	add	x0, x21, x8
ffffff8008b9c498:      	bl	0xffffff8008b82628 <msm_camera_io_r> ; msm_camera_io_r
ffffff8008b9c49c:      	orr	w8, w0, #0x10
ffffff8008b9c4a0:      	cmp	w8, w0
ffffff8008b9c4a4:      	b.ne	0xffffff8008b9c6f8 <msm_csiphy_subdev_ioctl+0x19e8>
ffffff8008b9c4a8:      	ldr	x8, [x22]
ffffff8008b9c4ac:      	ldr	w9, [x8, #0x6d0] ; [ffffff800a00edf8 gic_data+0x230]
ffffff8008b9c4b0:      	ldr	w0, [x8, #0x6d4] ; [ffffff800a00edfc gic_data+0x234]
ffffff8008b9c4b4:      	add	x1, x23, x9
ffffff8008b9c4b8:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c4bc:      	mov	w22, wzr
ffffff8008b9c4c0:      	mov	w8, #0x4        // =4
ffffff8008b9c4c4:      	mov	w9, #0x2        // =2
ffffff8008b9c4c8:      	strb	w8, [x20, #0x55d]
ffffff8008b9c4cc:      	strb	w9, [x20, #0x5a4]
ffffff8008b9c4d0:      	b	0xffffff8008b9b128 <msm_csiphy_subdev_ioctl+0x418>
ffffff8008b9c4d4:      	ldp	w9, w0, [x8, #0x78]
ffffff8008b9c4d8:      	add	x1, x22, x9
ffffff8008b9c4dc:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c4e0:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9c4e4:      	ldr	w9, [x8, #0x190] ; [ffffff800a00e8b8 swapper_spaces+0xe0]
ffffff8008b9c4e8:      	ldr	w0, [x8, #0x194] ; [ffffff800a00e8bc swapper_spaces+0xe4]
ffffff8008b9c4ec:      	add	x1, x22, x9
ffffff8008b9c4f0:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c4f4:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9c4f8:      	ldr	w9, [x8, #0x290] ; [ffffff800a00e9b8 do_swap_account]
ffffff8008b9c4fc:      	ldr	w0, [x8, #0x294] ; [ffffff800a00e9bc do_swap_account+0x4]
ffffff8008b9c500:      	add	x1, x22, x9
ffffff8008b9c504:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c508:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9c50c:      	ldr	w9, [x8, #0x2a0] ; [ffffff800a00e9c8 filp_cachep]
ffffff8008b9c510:      	ldr	w0, [x8, #0x2a4] ; [ffffff800a00e9cc filp_cachep+0x4]
ffffff8008b9c514:      	add	x1, x22, x9
ffffff8008b9c518:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c51c:      	mov	w26, wzr
ffffff8008b9c520:      	mov	w21, #0x1       // =1
ffffff8008b9c524:      	mov	w24, #0x700     // =1792
ffffff8008b9c528:      	b	0xffffff8008b9c548 <msm_csiphy_subdev_ioctl+0x1838>
ffffff8008b9c52c:      	cmp	w21, #0x2
ffffff8008b9c530:      	csel	w26, w27, w26, eq
ffffff8008b9c534:      	add	w26, w26, #0x1
ffffff8008b9c538:      	lsl	w21, w21, #1
ffffff8008b9c53c:      	and	w8, w26, #0xffff
ffffff8008b9c540:      	cmp	w8, #0x4
ffffff8008b9c544:      	b.hs	0xffffff8008b9c0b0 <msm_csiphy_subdev_ioctl+0x13a0>
ffffff8008b9c548:      	and	w8, w21, w23
ffffff8008b9c54c:      	sub	w27, w26, #0x1
ffffff8008b9c550:      	cbz	w8, 0xffffff8008b9c52c <msm_csiphy_subdev_ioctl+0x181c>
ffffff8008b9c554:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9c558:      	lsl	w10, w26, #9
ffffff8008b9c55c:      	cmp	w21, #0x2
ffffff8008b9c560:      	ldr	w9, [x8, #0x280] ; [ffffff800a00e9a8 memory_cgrp_subsys+0xd8]
ffffff8008b9c564:      	ldr	w0, [x8, #0x284] ; [ffffff800a00e9ac memory_cgrp_subsys+0xdc]
ffffff8008b9c568:      	and	x8, x10, #0xfe00
ffffff8008b9c56c:      	csel	x25, x24, x8, eq
ffffff8008b9c570:      	add	x9, x22, x9
ffffff8008b9c574:      	add	x1, x9, x25
ffffff8008b9c578:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c57c:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9c580:      	ldr	w9, [x8, #0x288] ; [ffffff800a00e9b0 root_mem_cgroup]
ffffff8008b9c584:      	ldr	w0, [x8, #0x28c] ; [ffffff800a00e9b4 root_mem_cgroup+0x4]
ffffff8008b9c588:      	add	x8, x22, x9
ffffff8008b9c58c:      	add	x1, x8, x25
ffffff8008b9c590:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c594:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9c598:      	ldr	w9, [x8, #0x230] ; [ffffff800a00e958 memory_cgrp_subsys+0x88]
ffffff8008b9c59c:      	ldr	w0, [x8, #0x234] ; [ffffff800a00e95c memory_cgrp_subsys+0x8c]
ffffff8008b9c5a0:      	add	x8, x22, x9
ffffff8008b9c5a4:      	add	x1, x8, x25
ffffff8008b9c5a8:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c5ac:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9c5b0:      	ldr	w9, [x8, #0x220] ; [ffffff800a00e948 memory_cgrp_subsys+0x78]
ffffff8008b9c5b4:      	ldr	w0, [x8, #0x224] ; [ffffff800a00e94c memory_cgrp_subsys+0x7c]
ffffff8008b9c5b8:      	add	x8, x22, x9
ffffff8008b9c5bc:      	add	x1, x8, x25
ffffff8008b9c5c0:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c5c4:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9c5c8:      	ldr	w9, [x8, #0x248] ; [ffffff800a00e970 memory_cgrp_subsys+0xa0]
ffffff8008b9c5cc:      	ldr	w0, [x8, #0x24c] ; [ffffff800a00e974 memory_cgrp_subsys+0xa4]
ffffff8008b9c5d0:      	add	x8, x22, x9
ffffff8008b9c5d4:      	add	x1, x8, x25
ffffff8008b9c5d8:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c5dc:      	cmp	w21, #0x2
ffffff8008b9c5e0:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9c5e4:      	csel	w26, w27, w26, eq
ffffff8008b9c5e8:      	b.ne	0xffffff8008b9c610 <msm_csiphy_subdev_ioctl+0x1900>
ffffff8008b9c5ec:      	ldr	w9, [x8, #0x2b8] ; [ffffff800a00e9e0 sysctl_protected_fifos]
ffffff8008b9c5f0:      	ldr	w0, [x8, #0x2bc] ; [ffffff800a00e9e4 sysctl_protected_regular]
ffffff8008b9c5f4:      	add	x1, x22, x9
ffffff8008b9c5f8:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c5fc:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9c600:      	ldr	w9, [x8, #0x2c0] ; [ffffff800a00e9e8 fasync_cache]
ffffff8008b9c604:      	add	x8, x8, #0x2c4 ; =ffffff800a00e9ec fasync_cache+0x4 ''
ffffff8008b9c608:      	add	x1, x22, x9
ffffff8008b9c60c:      	b	0xffffff8008b9c638 <msm_csiphy_subdev_ioctl+0x1928>
ffffff8008b9c610:      	ldr	w9, [x8, #0x298] ; [ffffff800a00ec84 gic_data+0xbc]
ffffff8008b9c614:      	ldr	w0, [x8, #0x29c] ; [ffffff800a00ec88 gic_data+0xc0]
ffffff8008b9c618:      	add	x8, x22, x9
ffffff8008b9c61c:      	add	x1, x8, x25
ffffff8008b9c620:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c624:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9c628:      	ldr	w9, [x8, #0x2c8] ; [ffffff800a00ecb4 gic_data+0xec]
ffffff8008b9c62c:      	add	x8, x8, #0x2cc ; =ffffff800a00ecb8 gic_data+0xf0 ''
ffffff8008b9c630:      	add	x9, x22, x9
ffffff8008b9c634:      	add	x1, x9, x25
ffffff8008b9c638:      	ldr	w0, [x8]
ffffff8008b9c63c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c640:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9c644:      	ldr	w9, [x8, #0x200] ; [ffffff800a00eeb8 gic_data+0x2f0]
ffffff8008b9c648:      	ldr	w0, [x8, #0x204] ; [ffffff800a00eebc gic_data+0x2f4]
ffffff8008b9c64c:      	add	x8, x22, x9
ffffff8008b9c650:      	add	x1, x8, x25
ffffff8008b9c654:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c658:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9c65c:      	ldr	w9, [x8, #0x218] ; [ffffff800a00eed0 gic_data+0x308]
ffffff8008b9c660:      	ldr	w0, [x8, #0x21c] ; [ffffff800a00eed4 gic_data+0x30c]
ffffff8008b9c664:      	add	x8, x22, x9
ffffff8008b9c668:      	add	x1, x8, x25
ffffff8008b9c66c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c670:      	ldr	x8, [x20, #0x2d8]
ffffff8008b9c674:      	ldr	w9, [x8, #0x2a8] ; [ffffff800a00ef60 gic_data+0x398]
ffffff8008b9c678:      	ldr	w0, [x8, #0x2ac] ; [ffffff800a00ef64 gic_data+0x39c]
ffffff8008b9c67c:      	add	x8, x22, x9
ffffff8008b9c680:      	add	x1, x8, x25
ffffff8008b9c684:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c688:      	b	0xffffff8008b9c534 <msm_csiphy_subdev_ioctl+0x1824>
ffffff8008b9c68c:      	mov	w2, #0x4        // =4
ffffff8008b9c690:      	b	0xffffff8008b9c698 <msm_csiphy_subdev_ioctl+0x1988>
ffffff8008b9c694:      	mov	x2, x0
ffffff8008b9c698:      	add	x8, sp, #0x20
ffffff8008b9c69c:      	mov	w1, wzr
ffffff8008b9c6a0:      	sub	x8, x8, x2
ffffff8008b9c6a4:      	add	x0, x8, #0x4 ; =ffffff800a00ecbc gic_data+0xf4 ''
ffffff8008b9c6a8:      	bl	0xffffff80091d4d00 <memset> ; memset
ffffff8008b9c6ac:      	adrp	x0, 0xffffff8009a2a000 <statistics_mode+0x50b8>
ffffff8008b9c6b0:      	mov	w2, #0x847      // =2119
ffffff8008b9c6b4:      	b	0xffffff8008b9c6e0 <msm_csiphy_subdev_ioctl+0x19d0>
ffffff8008b9c6b8:      	mov	w2, #0x18       // =24
ffffff8008b9c6bc:      	b	0xffffff8008b9c6c4 <msm_csiphy_subdev_ioctl+0x19b4>
ffffff8008b9c6c0:      	mov	x2, x0
ffffff8008b9c6c4:      	add	x8, sp, #0x8
ffffff8008b9c6c8:      	mov	w1, wzr
ffffff8008b9c6cc:      	sub	x8, x8, x2
ffffff8008b9c6d0:      	add	x0, x8, #0x18 ; =ffffff800a00ecd0 gic_data+0x108 ''
ffffff8008b9c6d4:      	bl	0xffffff80091d4d00 <memset> ; memset
ffffff8008b9c6d8:      	adrp	x0, 0xffffff8009a2a000 <statistics_mode+0x50b8>
ffffff8008b9c6dc:      	mov	w2, #0x839      // =2105
ffffff8008b9c6e0:      	add	x0, x0, #0xaa9 ; =ffffff8009a2aaa9 statistics_mode+0x5b61 ''
ffffff8008b9c6e4:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9c6e8:      	add	x1, x1, #0x4b0 ; =ffffff8009a2c4b0 statistics_mode+0x7568 'msm_csiphy_cmd'
ffffff8008b9c6ec:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9c6f0:      	mov	w22, #-0xe      // =-14
ffffff8008b9c6f4:      	b	0xffffff8008b9b128 <msm_csiphy_subdev_ioctl+0x418>
ffffff8008b9c6f8:      	mov	w0, #0x64       // =100
ffffff8008b9c6fc:      	mov	w1, #0x96       // =150
ffffff8008b9c700:      	bl	0xffffff80091f4a48 <usleep_range> ; usleep_range
ffffff8008b9c704:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9c708:      	add	x0, x0, #0x693 ; =ffffff8009a2c693 statistics_mode+0x774b ''
ffffff8008b9c70c:      	b	0xffffff8008b9b410 <msm_csiphy_subdev_ioctl+0x700>
ffffff8008b9c710:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9c714:      	add	x0, x0, #0x5ed ; =ffffff8009a2c5ed statistics_mode+0x76a5 ''
ffffff8008b9c718:      	b	0xffffff8008b9b170 <msm_csiphy_subdev_ioctl+0x460>
ffffff8008b9c71c:      	bl	0xffffff80080bd628 <__stack_chk_fail> ; __stack_chk_fail

ffffff8008b9c720 <msm_csiphy_release>:
ffffff8008b9c720:      	stp	x29, x30, [sp, #-0x30]!
ffffff8008b9c724:      	str	x21, [sp, #0x10]
ffffff8008b9c728:      	mov	x29, sp
ffffff8008b9c72c:      	stp	x20, x19, [sp, #0x20]
ffffff8008b9c730:      	cbz	x0, 0xffffff8008b9c764 <msm_csiphy_release+0x44>
ffffff8008b9c734:      	ldr	w8, [x0, #0x544] ; [ffffff8009a2cb31 statistics_mode+0x7be9]
ffffff8008b9c738:      	mov	x19, x0
ffffff8008b9c73c:      	cbz	w8, 0xffffff8008b9c764 <msm_csiphy_release+0x44>
ffffff8008b9c740:      	ldr	w2, [x19, #0x2d0]
ffffff8008b9c744:      	cbz	w2, 0xffffff8008b9c78c <msm_csiphy_release+0x6c>
ffffff8008b9c748:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9c74c:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9c750:      	add	x0, x0, #0x704 ; =ffffff8009a2c704 statistics_mode+0x77bc ''
ffffff8008b9c754:      	add	x1, x1, #0x6f1 ; =ffffff8009a2c6f1 statistics_mode+0x77a9 'msm_csiphy_release'
ffffff8008b9c758:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9c75c:      	mov	w0, #-0x16      // =-22
ffffff8008b9c760:      	b	0xffffff8008b9c77c <msm_csiphy_release+0x5c>
ffffff8008b9c764:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9c768:      	add	x0, x0, #0x6ca ; =ffffff8009a2c6ca statistics_mode+0x7782 ''
ffffff8008b9c76c:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9c770:      	add	x1, x1, #0x6f1 ; =ffffff8009a2c6f1 statistics_mode+0x77a9 'msm_csiphy_release'
ffffff8008b9c774:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9c778:      	mov	w0, wzr
ffffff8008b9c77c:      	ldp	x20, x19, [sp, #0x20]
ffffff8008b9c780:      	ldr	x21, [sp, #0x10]
ffffff8008b9c784:      	ldp	x29, x30, [sp], #0x30
ffffff8008b9c788:      	ret
ffffff8008b9c78c:      	subs	w8, w8, #0x1
ffffff8008b9c790:      	str	w8, [x19, #0x544]
ffffff8008b9c794:      	b.ne	0xffffff8008b9c778 <msm_csiphy_release+0x58>
ffffff8008b9c798:      	ldrb	w8, [x19, #0x55c]
ffffff8008b9c79c:      	cmp	w8, #0x1
ffffff8008b9c7a0:      	b.ne	0xffffff8008b9c7f0 <msm_csiphy_release+0xd0>
ffffff8008b9c7a4:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9c7a8:      	mov	w0, wzr
ffffff8008b9c7ac:      	ldr	x9, [x19, #0x298]
ffffff8008b9c7b0:      	ldr	w8, [x8, #0x70] ; [ffffff800a00ed28 gic_data+0x160]
ffffff8008b9c7b4:      	add	x1, x9, x8
ffffff8008b9c7b8:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c7bc:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9c7c0:      	mov	w0, wzr
ffffff8008b9c7c4:      	ldr	x9, [x19, #0x298]
ffffff8008b9c7c8:      	ldr	w8, [x8, #0x78] ; [ffffff800a00ed30 gic_data+0x168]
ffffff8008b9c7cc:      	add	x1, x9, x8
ffffff8008b9c7d0:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c7d4:      	ldr	w8, [x19, #0x2cc]
ffffff8008b9c7d8:      	cmp	w8, #0x500
ffffff8008b9c7dc:      	b.lo	0xffffff8008b9c8a8 <msm_csiphy_release+0x188>
ffffff8008b9c7e0:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9c7e4:      	ldr	x9, [x19, #0x298]
ffffff8008b9c7e8:      	ldr	w8, [x8, #0x190] ; [ffffff800a00ee48 gic_data+0x280]
ffffff8008b9c7ec:      	b	0xffffff8008b9c89c <msm_csiphy_release+0x17c>
ffffff8008b9c7f0:      	ldr	w8, [x19, #0x2c8]
ffffff8008b9c7f4:      	cmp	w8, #0xf
ffffff8008b9c7f8:      	b.hi	0xffffff8008b9c998 <msm_csiphy_release+0x278>
ffffff8008b9c7fc:      	ldr	x8, [x19]
ffffff8008b9c800:      	mov	w0, wzr
ffffff8008b9c804:      	ldrsw	x8, [x8, #0x8]
ffffff8008b9c808:      	add	x8, x19, x8, lsl #1
ffffff8008b9c80c:      	strh	wzr, [x8, #0x548]
ffffff8008b9c810:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9c814:      	ldr	x9, [x19, #0x298]
ffffff8008b9c818:      	ldr	w8, [x8, #0x4] ; [ffffff800a00ecbc gic_data+0xf4]
ffffff8008b9c81c:      	add	x1, x9, x8
ffffff8008b9c820:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c824:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9c828:      	mov	w0, wzr
ffffff8008b9c82c:      	ldr	x9, [x19, #0x298]
ffffff8008b9c830:      	ldr	w8, [x8, #0x4] ; [ffffff800a00ecbc gic_data+0xf4]
ffffff8008b9c834:      	add	x8, x9, x8
ffffff8008b9c838:      	add	x1, x8, #0x40 ; =ffffff800a00ecf8 gic_data+0x130 ''
ffffff8008b9c83c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c840:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9c844:      	mov	w0, wzr
ffffff8008b9c848:      	ldr	x9, [x19, #0x298]
ffffff8008b9c84c:      	ldr	w8, [x8, #0x4] ; [ffffff800a00ecbc gic_data+0xf4]
ffffff8008b9c850:      	add	x8, x9, x8
ffffff8008b9c854:      	add	x1, x8, #0x80 ; =ffffff800a00ed38 gic_data+0x170 ''
ffffff8008b9c858:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c85c:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9c860:      	mov	w0, wzr
ffffff8008b9c864:      	ldr	x9, [x19, #0x298]
ffffff8008b9c868:      	ldr	w8, [x8, #0x4] ; [ffffff800a00ecbc gic_data+0xf4]
ffffff8008b9c86c:      	add	x8, x9, x8
ffffff8008b9c870:      	add	x1, x8, #0xc0 ; =ffffff800a00ed78 gic_data+0x1b0 ''
ffffff8008b9c874:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c878:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9c87c:      	mov	w0, wzr
ffffff8008b9c880:      	ldr	x9, [x19, #0x298]
ffffff8008b9c884:      	ldr	w8, [x8, #0x18] ; [ffffff800a00ecd0 gic_data+0x108]
ffffff8008b9c888:      	add	x1, x9, x8
ffffff8008b9c88c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c890:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9c894:      	ldr	x9, [x19, #0x298]
ffffff8008b9c898:      	ldr	w8, [x8, #0x30] ; [ffffff800a00ece8 gic_data+0x120]
ffffff8008b9c89c:      	add	x1, x9, x8
ffffff8008b9c8a0:      	mov	w0, wzr
ffffff8008b9c8a4:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9c8a8:      	ldr	w8, [x19, #0x560]
ffffff8008b9c8ac:      	cmp	w8, #0x1
ffffff8008b9c8b0:      	b.ne	0xffffff8008b9c8c0 <msm_csiphy_release+0x1a0>
ffffff8008b9c8b4:      	ldr	x0, [x19, #0x290]
ffffff8008b9c8b8:      	mov	w1, wzr
ffffff8008b9c8bc:      	bl	0xffffff8008b891f0 <msm_camera_enable_irq> ; msm_camera_enable_irq
ffffff8008b9c8c0:      	ldr	x8, [x19]
ffffff8008b9c8c4:      	add	x1, x19, #0x380
ffffff8008b9c8c8:      	ldr	w3, [x19, #0x2f8]
ffffff8008b9c8cc:      	add	x2, x19, #0x300
ffffff8008b9c8d0:      	mov	w4, wzr
ffffff8008b9c8d4:      	add	x0, x8, #0x10 ; =ffffff800a00ecc8 gic_data+0x100 ''
ffffff8008b9c8d8:      	bl	0xffffff8008b88570 <msm_camera_clk_enable> ; msm_camera_clk_enable
ffffff8008b9c8dc:      	ldrb	w8, [x19, #0x55c]
ffffff8008b9c8e0:      	cmp	w8, #0x1
ffffff8008b9c8e4:      	b.ne	0xffffff8008b9c910 <msm_csiphy_release+0x1f0>
ffffff8008b9c8e8:      	ldrb	w8, [x19, #0x540]
ffffff8008b9c8ec:      	cmp	w8, #0x1
ffffff8008b9c8f0:      	b.ne	0xffffff8008b9c910 <msm_csiphy_release+0x1f0>
ffffff8008b9c8f4:      	ldr	x8, [x19]
ffffff8008b9c8f8:      	add	x1, x19, #0x510
ffffff8008b9c8fc:      	add	x2, x19, #0x500
ffffff8008b9c900:      	mov	w3, #0x2        // =2
ffffff8008b9c904:      	mov	w4, wzr
ffffff8008b9c908:      	add	x0, x8, #0x10 ; =ffffff800a00ecc8 gic_data+0x100 ''
ffffff8008b9c90c:      	bl	0xffffff8008b88570 <msm_camera_clk_enable> ; msm_camera_clk_enable
ffffff8008b9c910:      	ldr	x8, [x19]
ffffff8008b9c914:      	add	x20, x19, #0x570
ffffff8008b9c918:      	ldr	x1, [x19, #0x568]
ffffff8008b9c91c:      	mov	x3, xzr
ffffff8008b9c920:      	ldr	w2, [x19, #0x598]
ffffff8008b9c924:      	mov	w4, wzr
ffffff8008b9c928:      	mov	x5, x20
ffffff8008b9c92c:      	mov	w6, wzr
ffffff8008b9c930:      	add	x0, x8, #0x10 ; =ffffff800a00ecc8 gic_data+0x100 ''
ffffff8008b9c934:      	bl	0xffffff8008b83380 <msm_camera_enable_vreg> ; msm_camera_enable_vreg
ffffff8008b9c938:      	ldr	x8, [x19]
ffffff8008b9c93c:      	mov	x3, xzr
ffffff8008b9c940:      	ldr	x1, [x19, #0x568]
ffffff8008b9c944:      	mov	w4, wzr
ffffff8008b9c948:      	ldr	w2, [x19, #0x598]
ffffff8008b9c94c:      	mov	x5, x20
ffffff8008b9c950:      	mov	w6, wzr
ffffff8008b9c954:      	add	x0, x8, #0x10 ; =ffffff800a00ecc8 gic_data+0x100 ''
ffffff8008b9c958:      	bl	0xffffff8008b82fb0 <msm_camera_config_vreg> ; msm_camera_config_vreg
ffffff8008b9c95c:      	mov	w8, #0x1        // =1
ffffff8008b9c960:      	mov	x0, xzr
ffffff8008b9c964:      	mov	x1, xzr
ffffff8008b9c968:      	mov	w2, wzr
ffffff8008b9c96c:      	mov	w3, wzr
ffffff8008b9c970:      	str	wzr, [x19, #0x5a0]
ffffff8008b9c974:      	str	w8, [x19, #0x2d0]
ffffff8008b9c978:      	str	xzr, [x19, #0x5a8]
ffffff8008b9c97c:      	bl	0xffffff8008b87a40 <cam_config_ahb_clk> ; cam_config_ahb_clk
ffffff8008b9c980:      	mov	w8, w0
ffffff8008b9c984:      	mov	w0, wzr
ffffff8008b9c988:      	tbz	w8, #0x1f, 0xffffff8008b9c77c <msm_csiphy_release+0x5c>
ffffff8008b9c98c:      	adrp	x0, 0xffffff8009a2a000 <statistics_mode+0x50b8>
ffffff8008b9c990:      	add	x0, x0, #0x426 ; =ffffff8009a2a426 statistics_mode+0x54de ''
ffffff8008b9c994:      	b	0xffffff8008b9c76c <msm_csiphy_release+0x4c>
ffffff8008b9c998:      	cbz	x1, 0xffffff8008b9ca40 <msm_csiphy_release+0x320>
ffffff8008b9c99c:      	ldr	x8, [x19]
ffffff8008b9c9a0:      	ldrh	w9, [x1, #0x2] ; [ffffff800a00ed7a gic_data+0x1b2]
ffffff8008b9c9a4:      	ldrsw	x8, [x8, #0x8]
ffffff8008b9c9a8:      	and	w11, w9, #0x1f
ffffff8008b9c9ac:      	tst	w9, #0x1f
ffffff8008b9c9b0:      	mov	w9, #0x1f       // =31
ffffff8008b9c9b4:      	csel	w20, w9, w11, eq
ffffff8008b9c9b8:      	add	x8, x19, x8, lsl #1
ffffff8008b9c9bc:      	ldrh	w10, [x8, #0x548] ; [ffffff800a00f200 gic_data+0x638]
ffffff8008b9c9c0:      	bic	w9, w10, w20
ffffff8008b9c9c4:      	strh	w9, [x8, #0x548]
ffffff8008b9c9c8:      	ldrb	w8, [x19, #0x59c]
ffffff8008b9c9cc:      	cbnz	w8, 0xffffff8008b9c8a8 <msm_csiphy_release+0x188>
ffffff8008b9c9d0:      	mov	x21, xzr
ffffff8008b9c9d4:      	b	0xffffff8008b9c9e4 <msm_csiphy_release+0x2c4>
ffffff8008b9c9d8:      	add	x21, x21, #0x40
ffffff8008b9c9dc:      	ubfx	w20, w20, #1, #15
ffffff8008b9c9e0:      	cbz	w20, 0xffffff8008b9c878 <msm_csiphy_release+0x158>
ffffff8008b9c9e4:      	tbz	w20, #0x0, 0xffffff8008b9c9d8 <msm_csiphy_release+0x2b8>
ffffff8008b9c9e8:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9c9ec:      	mov	w0, wzr
ffffff8008b9c9f0:      	ldr	x9, [x19, #0x298]
ffffff8008b9c9f4:      	ldr	w8, [x8, #0x4] ; [ffffff800a00ecbc gic_data+0xf4]
ffffff8008b9c9f8:      	add	x8, x9, x8
ffffff8008b9c9fc:      	add	x1, x8, x21
ffffff8008b9ca00:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9ca04:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9ca08:      	mov	w0, wzr
ffffff8008b9ca0c:      	ldr	x9, [x19, #0x298]
ffffff8008b9ca10:      	ldr	w8, [x8, #0x28] ; [ffffff800a00ece0 gic_data+0x118]
ffffff8008b9ca14:      	add	x8, x9, x8
ffffff8008b9ca18:      	add	x1, x8, x21
ffffff8008b9ca1c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9ca20:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9ca24:      	mov	w0, wzr
ffffff8008b9ca28:      	ldr	x9, [x19, #0x298]
ffffff8008b9ca2c:      	ldr	w8, [x8, #0x24] ; [ffffff800a00ecdc gic_data+0x114]
ffffff8008b9ca30:      	add	x8, x9, x8
ffffff8008b9ca34:      	add	x1, x8, x21
ffffff8008b9ca38:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9ca3c:      	b	0xffffff8008b9c9d8 <msm_csiphy_release+0x2b8>
ffffff8008b9ca40:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9ca44:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9ca48:      	add	x0, x0, #0x723 ; =ffffff8009a2c723 statistics_mode+0x77db ''
ffffff8008b9ca4c:      	mov	w2, #0x7d9      // =2009
ffffff8008b9ca50:      	add	x1, x1, #0x6f1 ; =ffffff8009a2c6f1 statistics_mode+0x77a9 'msm_csiphy_release'
ffffff8008b9ca54:      	mov	x3, xzr
ffffff8008b9ca58:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9ca5c:      	mov	w0, #-0x16      // =-22
ffffff8008b9ca60:      	b	0xffffff8008b9c77c <msm_csiphy_release+0x5c>
ffffff8008b9ca64:      	nop

ffffff8008b9ca68 <msm_csiphy_2phase_lane_config>:
ffffff8008b9ca68:      	stp	x29, x30, [sp, #-0x60]!
ffffff8008b9ca6c:      	stp	x28, x27, [sp, #0x10]
ffffff8008b9ca70:      	mov	x29, sp
ffffff8008b9ca74:      	stp	x26, x25, [sp, #0x20]
ffffff8008b9ca78:      	stp	x24, x23, [sp, #0x30]
ffffff8008b9ca7c:      	stp	x22, x21, [sp, #0x40]
ffffff8008b9ca80:      	stp	x20, x19, [sp, #0x50]
ffffff8008b9ca84:      	ldr	w8, [x0, #0x2c8] ; [ffffff8009a2c9eb statistics_mode+0x7aa3]
ffffff8008b9ca88:      	mov	x20, x1
ffffff8008b9ca8c:      	ldr	x23, [x0, #0x298] ; [ffffff8009a2c9bb statistics_mode+0x7a73]
ffffff8008b9ca90:      	mov	x19, x0
ffffff8008b9ca94:      	ldrh	w21, [x1, #0x2] ; [ffffff8009a2c6f3 statistics_mode+0x77ab]
ffffff8008b9ca98:      	mov	w22, #0x3421    // =13345
ffffff8008b9ca9c:      	cmp	w8, w22
ffffff8008b9caa0:      	b.ne	0xffffff8008b9cab8 <msm_csiphy_2phase_lane_config+0x50>
ffffff8008b9caa4:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9caa8:      	ldr	w8, [x8, #0x70] ; [ffffff800a00ed28 gic_data+0x160]
ffffff8008b9caac:      	add	x0, x23, x8
ffffff8008b9cab0:      	bl	0xffffff8008b82628 <msm_camera_io_r> ; msm_camera_io_r
ffffff8008b9cab4:      	b	0xffffff8008b9cabc <msm_csiphy_2phase_lane_config+0x54>
ffffff8008b9cab8:      	mov	w0, wzr
ffffff8008b9cabc:      	mov	w11, wzr
ffffff8008b9cac0:      	mov	w8, wzr
ffffff8008b9cac4:      	and	w24, w21, #0x1f
ffffff8008b9cac8:      	mov	w9, #0x1        // =1
ffffff8008b9cacc:      	mov	w10, #0x1       // =1
ffffff8008b9cad0:      	b	0xffffff8008b9caf8 <msm_csiphy_2phase_lane_config+0x90>
ffffff8008b9cad4:      	orr	w11, w0, #0x80
ffffff8008b9cad8:      	cmp	w12, #0x0
ffffff8008b9cadc:      	csel	w0, w11, w0, ne
ffffff8008b9cae0:      	sub	w8, w8, #0x1
ffffff8008b9cae4:      	add	w8, w8, #0x1
ffffff8008b9cae8:      	lsl	w10, w10, #1
ffffff8008b9caec:      	and	w11, w8, #0xffff
ffffff8008b9caf0:      	cmp	w11, #0x4
ffffff8008b9caf4:      	b.hs	0xffffff8008b9cb18 <msm_csiphy_2phase_lane_config+0xb0>
ffffff8008b9caf8:      	and	w12, w10, w24
ffffff8008b9cafc:      	cmp	w10, #0x2
ffffff8008b9cb00:      	b.eq	0xffffff8008b9cad4 <msm_csiphy_2phase_lane_config+0x6c>
ffffff8008b9cb04:      	cbz	w12, 0xffffff8008b9cae4 <msm_csiphy_2phase_lane_config+0x7c>
ffffff8008b9cb08:      	lsl	w11, w11, #1
ffffff8008b9cb0c:      	lsl	w11, w9, w11
ffffff8008b9cb10:      	orr	w0, w11, w0
ffffff8008b9cb14:      	b	0xffffff8008b9cae4 <msm_csiphy_2phase_lane_config+0x7c>
ffffff8008b9cb18:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cb1c:      	ldr	w8, [x8, #0x70] ; [ffffff800a00ed28 gic_data+0x160]
ffffff8008b9cb20:      	add	x1, x23, x8
ffffff8008b9cb24:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cb28:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cb2c:      	ldp	w9, w0, [x8, #0x78]
ffffff8008b9cb30:      	add	x1, x23, x9
ffffff8008b9cb34:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cb38:      	mov	w25, wzr
ffffff8008b9cb3c:      	mov	w26, #0x1       // =1
ffffff8008b9cb40:      	b	0xffffff8008b9cb70 <msm_csiphy_2phase_lane_config+0x108>
ffffff8008b9cb44:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cb48:      	ldr	w9, [x8, #0x260] ; [ffffff800a00ef18 gic_data+0x350]
ffffff8008b9cb4c:      	ldr	w0, [x8, #0x264] ; [ffffff800a00ef1c gic_data+0x354]
ffffff8008b9cb50:      	add	x8, x23, x9
ffffff8008b9cb54:      	add	x1, x8, x27
ffffff8008b9cb58:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cb5c:      	add	w25, w25, #0x1
ffffff8008b9cb60:      	lsl	w26, w26, #1
ffffff8008b9cb64:      	and	w8, w25, #0xffff
ffffff8008b9cb68:      	cmp	w8, #0x4
ffffff8008b9cb6c:      	b.hs	0xffffff8008b9cd80 <msm_csiphy_2phase_lane_config+0x318>
ffffff8008b9cb70:      	tst	w26, w24
ffffff8008b9cb74:      	b.eq	0xffffff8008b9cb94 <msm_csiphy_2phase_lane_config+0x12c>
ffffff8008b9cb78:      	cmp	w26, #0x2
ffffff8008b9cb7c:      	b.ne	0xffffff8008b9cba4 <msm_csiphy_2phase_lane_config+0x13c>
ffffff8008b9cb80:      	sub	w25, w25, #0x1
ffffff8008b9cb84:      	mov	w21, #0x4       // =4
ffffff8008b9cb88:      	mov	w8, #0x700      // =1792
ffffff8008b9cb8c:      	mov	w28, #0x1       // =1
ffffff8008b9cb90:      	b	0xffffff8008b9cbb0 <msm_csiphy_2phase_lane_config+0x148>
ffffff8008b9cb94:      	cmp	w26, #0x2
ffffff8008b9cb98:      	cset	w8, eq
ffffff8008b9cb9c:      	sub	w25, w25, w8
ffffff8008b9cba0:      	b	0xffffff8008b9cb5c <msm_csiphy_2phase_lane_config+0xf4>
ffffff8008b9cba4:      	mov	w28, wzr
ffffff8008b9cba8:      	mov	w21, wzr
ffffff8008b9cbac:      	lsl	w8, w25, #9
ffffff8008b9cbb0:      	ldrb	w9, [x20, #0x4]
ffffff8008b9cbb4:      	cmp	w9, #0x1
ffffff8008b9cbb8:      	b.ne	0xffffff8008b9cbe0 <msm_csiphy_2phase_lane_config+0x178>
ffffff8008b9cbbc:      	ldr	x9, [x19, #0x2d8]
ffffff8008b9cbc0:      	mov	w11, #0xa       // =10
ffffff8008b9cbc4:      	orr	w11, w21, w11
ffffff8008b9cbc8:      	ldr	w10, [x9, #0x64] ; [ffffff800a00d064 nf_conntrack_locks+0x5e4]
ffffff8008b9cbcc:      	cmp	w26, w10
ffffff8008b9cbd0:      	mov	w10, #0xe       // =14
ffffff8008b9cbd4:      	csinc	w28, w28, wzr, ne
ffffff8008b9cbd8:      	csel	w21, w10, w11, eq
ffffff8008b9cbdc:      	b	0xffffff8008b9cbe4 <msm_csiphy_2phase_lane_config+0x17c>
ffffff8008b9cbe0:      	ldr	x9, [x19, #0x2d8]
ffffff8008b9cbe4:      	ldr	w10, [x9, #0x230] ; [ffffff800a00d230 nf_conntrack_locks+0x7b0]
ffffff8008b9cbe8:      	and	x27, x8, #0xffff
ffffff8008b9cbec:      	ldr	w0, [x9, #0x234] ; [ffffff800a00d234 nf_conntrack_locks+0x7b4]
ffffff8008b9cbf0:      	add	x9, x23, x10
ffffff8008b9cbf4:      	add	x1, x9, x27
ffffff8008b9cbf8:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cbfc:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cc00:      	ldr	w9, [x8, #0x228] ; [ffffff800a00eee0 gic_data+0x318]
ffffff8008b9cc04:      	ldr	w0, [x8, #0x22c] ; [ffffff800a00eee4 gic_data+0x31c]
ffffff8008b9cc08:      	add	x8, x23, x9
ffffff8008b9cc0c:      	add	x1, x8, x27
ffffff8008b9cc10:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cc14:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cc18:      	ldr	w9, [x8, #0x238] ; [ffffff800a00eef0 gic_data+0x328]
ffffff8008b9cc1c:      	ldr	w0, [x8, #0x23c] ; [ffffff800a00eef4 gic_data+0x32c]
ffffff8008b9cc20:      	add	x8, x23, x9
ffffff8008b9cc24:      	add	x1, x8, x27
ffffff8008b9cc28:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cc2c:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cc30:      	mov	w0, w21
ffffff8008b9cc34:      	ldr	w8, [x8, #0x1f0] ; [ffffff800a00eea8 gic_data+0x2e0]
ffffff8008b9cc38:      	add	x8, x23, x8
ffffff8008b9cc3c:      	add	x1, x8, x27
ffffff8008b9cc40:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cc44:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cc48:      	ldr	w9, [x8, #0x248] ; [ffffff800a00ef00 gic_data+0x338]
ffffff8008b9cc4c:      	ldr	w0, [x8, #0x24c] ; [ffffff800a00ef04 gic_data+0x33c]
ffffff8008b9cc50:      	add	x8, x23, x9
ffffff8008b9cc54:      	add	x1, x8, x27
ffffff8008b9cc58:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cc5c:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cc60:      	ldr	w9, [x8, #0x208] ; [ffffff800a00eec0 gic_data+0x2f8]
ffffff8008b9cc64:      	ldr	w0, [x8, #0x20c] ; [ffffff800a00eec4 gic_data+0x2fc]
ffffff8008b9cc68:      	add	x8, x23, x9
ffffff8008b9cc6c:      	add	x1, x8, x27
ffffff8008b9cc70:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cc74:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cc78:      	ldrb	w0, [x20, #0x1]
ffffff8008b9cc7c:      	ldr	w8, [x8, #0x210] ; [ffffff800a00eec8 gic_data+0x300]
ffffff8008b9cc80:      	add	x8, x23, x8
ffffff8008b9cc84:      	add	x1, x8, x27
ffffff8008b9cc88:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cc8c:      	ldr	x9, [x19, #0x2d8]
ffffff8008b9cc90:      	cbz	w28, 0xffffff8008b9ccb4 <msm_csiphy_2phase_lane_config+0x24c>
ffffff8008b9cc94:      	ldr	w8, [x9, #0x268] ; [ffffff800a00d268 nf_conntrack_locks+0x7e8]
ffffff8008b9cc98:      	ldr	w0, [x9, #0x26c] ; [ffffff800a00d26c nf_conntrack_locks+0x7ec]
ffffff8008b9cc9c:      	add	x1, x23, x8
ffffff8008b9cca0:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cca4:      	ldr	x9, [x19, #0x2d8]
ffffff8008b9cca8:      	add	x8, x9, #0x21c ; =ffffff800a00d21c nf_conntrack_locks+0x79c ''
ffffff8008b9ccac:      	add	x9, x9, #0x218 ; =ffffff800a00d218 nf_conntrack_locks+0x798 ''
ffffff8008b9ccb0:      	b	0xffffff8008b9ccbc <msm_csiphy_2phase_lane_config+0x254>
ffffff8008b9ccb4:      	add	x8, x9, #0x204 ; =ffffff800a00d41c nf_conntrack_locks+0x99c ''
ffffff8008b9ccb8:      	add	x9, x9, #0x200 ; =ffffff800a00d418 nf_conntrack_locks+0x998 ''
ffffff8008b9ccbc:      	ldr	w9, [x9]
ffffff8008b9ccc0:      	ldr	w0, [x8]
ffffff8008b9ccc4:      	add	x8, x23, x9
ffffff8008b9ccc8:      	add	x1, x8, x27
ffffff8008b9cccc:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9ccd0:      	ldr	w8, [x19, #0x2c8]
ffffff8008b9ccd4:      	cmp	w8, w22
ffffff8008b9ccd8:      	b.eq	0xffffff8008b9cce4 <msm_csiphy_2phase_lane_config+0x27c>
ffffff8008b9ccdc:      	cmp	w8, #0x342
ffffff8008b9cce0:      	b.ne	0xffffff8008b9ccfc <msm_csiphy_2phase_lane_config+0x294>
ffffff8008b9cce4:      	ldrb	w8, [x20, #0x4]
ffffff8008b9cce8:      	cmp	w8, #0x1
ffffff8008b9ccec:      	b.ne	0xffffff8008b9ccfc <msm_csiphy_2phase_lane_config+0x294>
ffffff8008b9ccf0:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9ccf4:      	mov	w0, #0x52       // =82
ffffff8008b9ccf8:      	b	0xffffff8008b9cd04 <msm_csiphy_2phase_lane_config+0x29c>
ffffff8008b9ccfc:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cd00:      	ldr	w0, [x8, #0x224] ; [ffffff800a00d640 nf_conntrack_locks+0xbc0]
ffffff8008b9cd04:      	ldr	w8, [x8, #0x220] ; [ffffff800a00d63c nf_conntrack_locks+0xbbc]
ffffff8008b9cd08:      	add	x8, x23, x8
ffffff8008b9cd0c:      	add	x1, x8, x27
ffffff8008b9cd10:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cd14:      	cbz	w28, 0xffffff8008b9cd38 <msm_csiphy_2phase_lane_config+0x2d0>
ffffff8008b9cd18:      	ldr	w8, [x19, #0x2c8]
ffffff8008b9cd1c:      	cmp	w8, w22
ffffff8008b9cd20:      	b.eq	0xffffff8008b9cd2c <msm_csiphy_2phase_lane_config+0x2c4>
ffffff8008b9cd24:      	cmp	w8, #0x342
ffffff8008b9cd28:      	b.ne	0xffffff8008b9cd38 <msm_csiphy_2phase_lane_config+0x2d0>
ffffff8008b9cd2c:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cd30:      	mov	w0, #0x1f       // =31
ffffff8008b9cd34:      	b	0xffffff8008b9cd40 <msm_csiphy_2phase_lane_config+0x2d8>
ffffff8008b9cd38:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cd3c:      	ldr	w0, [x8, #0x244] ; [ffffff800a00d660 nf_conntrack_locks+0xbe0]
ffffff8008b9cd40:      	ldr	w8, [x8, #0x240] ; [ffffff800a00d65c nf_conntrack_locks+0xbdc]
ffffff8008b9cd44:      	add	x8, x23, x8
ffffff8008b9cd48:      	add	x1, x8, x27
ffffff8008b9cd4c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cd50:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cd54:      	ldr	w9, [x8, #0x250] ; [ffffff800a00d66c nf_conntrack_locks+0xbec]
ffffff8008b9cd58:      	ldr	w0, [x8, #0x254] ; [ffffff800a00d670 nf_conntrack_locks+0xbf0]
ffffff8008b9cd5c:      	add	x8, x23, x9
ffffff8008b9cd60:      	add	x1, x8, x27
ffffff8008b9cd64:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cd68:      	ldr	w8, [x19, #0x2c8]
ffffff8008b9cd6c:      	cmp	w8, w22
ffffff8008b9cd70:      	b.eq	0xffffff8008b9cb44 <msm_csiphy_2phase_lane_config+0xdc>
ffffff8008b9cd74:      	cmp	w8, #0x342
ffffff8008b9cd78:      	b.eq	0xffffff8008b9cb44 <msm_csiphy_2phase_lane_config+0xdc>
ffffff8008b9cd7c:      	b	0xffffff8008b9cb5c <msm_csiphy_2phase_lane_config+0xf4>
ffffff8008b9cd80:      	ldr	w8, [x19, #0x2c8]
ffffff8008b9cd84:      	cmp	w8, w22
ffffff8008b9cd88:      	b.eq	0xffffff8008b9cd94 <msm_csiphy_2phase_lane_config+0x32c>
ffffff8008b9cd8c:      	cmp	w8, #0x342
ffffff8008b9cd90:      	b.ne	0xffffff8008b9cdb8 <msm_csiphy_2phase_lane_config+0x350>
ffffff8008b9cd94:      	ldrb	w8, [x20, #0x4]
ffffff8008b9cd98:      	cmp	w8, #0x1
ffffff8008b9cd9c:      	b.eq	0xffffff8008b9cdb8 <msm_csiphy_2phase_lane_config+0x350>
ffffff8008b9cda0:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cda4:      	ldr	x9, [x19, #0x298]
ffffff8008b9cda8:      	ldr	w10, [x8, #0x1f8] ; [ffffff800a00d614 nf_conntrack_locks+0xb94]
ffffff8008b9cdac:      	ldr	w0, [x8, #0x1fc] ; [ffffff800a00d618 nf_conntrack_locks+0xb98]
ffffff8008b9cdb0:      	add	x1, x9, x10
ffffff8008b9cdb4:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cdb8:      	mov	x0, x19
ffffff8008b9cdbc:      	bl	0xffffff8008b9d008 <msm_csiphy_cphy_irq_config> ; msm_csiphy_cphy_irq_config
ffffff8008b9cdc0:      	ldp	x20, x19, [sp, #0x50]
ffffff8008b9cdc4:      	ldp	x22, x21, [sp, #0x40]
ffffff8008b9cdc8:      	ldp	x24, x23, [sp, #0x30]
ffffff8008b9cdcc:      	ldp	x26, x25, [sp, #0x20]
ffffff8008b9cdd0:      	ldp	x28, x27, [sp, #0x10]
ffffff8008b9cdd4:      	ldp	x29, x30, [sp], #0x60
ffffff8008b9cdd8:      	ret
ffffff8008b9cddc:      	nop

ffffff8008b9cde0 <msm_csiphy_snps_2_lane_config>:
ffffff8008b9cde0:      	stp	x29, x30, [sp, #-0x40]!
ffffff8008b9cde4:      	str	x23, [sp, #0x10]
ffffff8008b9cde8:      	mov	x29, sp
ffffff8008b9cdec:      	stp	x22, x21, [sp, #0x20]
ffffff8008b9cdf0:      	stp	x20, x19, [sp, #0x30]
ffffff8008b9cdf4:      	mov	w9, #0xf900     // =63744
ffffff8008b9cdf8:      	ldr	x8, [x1, #0x10] ; [ffffff8009a2c701 statistics_mode+0x77b9]
ffffff8008b9cdfc:      	movk	w9, #0x9502, lsl #16
ffffff8008b9ce00:      	sxtw	x10, w3
ffffff8008b9ce04:      	mul	x9, x10, x9
ffffff8008b9ce08:      	cmp	x8, x9
ffffff8008b9ce0c:      	b.ls	0xffffff8008b9ce24 <msm_csiphy_snps_2_lane_config+0x44>
ffffff8008b9ce10:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9ce14:      	add	x0, x0, #0x6b1 ; =ffffff8009a2c6b1 statistics_mode+0x7769 ''
ffffff8008b9ce18:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9ce1c:      	mov	w0, #-0x16      // =-22
ffffff8008b9ce20:      	b	0xffffff8008b9cff4 <msm_csiphy_snps_2_lane_config+0x214>
ffffff8008b9ce24:      	ldr	x20, [x0, #0x298] ; [ffffff8009a2c949 statistics_mode+0x7a01]
ffffff8008b9ce28:      	mov	x19, x0
ffffff8008b9ce2c:      	cmp	w2, #0x1
ffffff8008b9ce30:      	b.eq	0xffffff8008b9ce44 <msm_csiphy_snps_2_lane_config+0x64>
ffffff8008b9ce34:      	cmp	w2, #0x2
ffffff8008b9ce38:      	b.ne	0xffffff8008b9cee8 <msm_csiphy_snps_2_lane_config+0x108>
ffffff8008b9ce3c:      	mov	w21, #0x800     // =2048
ffffff8008b9ce40:      	b	0xffffff8008b9ce48 <msm_csiphy_snps_2_lane_config+0x68>
ffffff8008b9ce44:      	mov	x21, xzr
ffffff8008b9ce48:      	mov	w9, #0x4240     // =16960
ffffff8008b9ce4c:      	mov	w10, #0x50      // =80
ffffff8008b9ce50:      	movk	w9, #0xf, lsl #16
ffffff8008b9ce54:      	adrp	x23, 0xffffff80095fb000 <csiphy_v5_0_3ph+0x98>
ffffff8008b9ce58:      	add	x23, x23, #0x5f0 ; =ffffff80095fb5f0 snps_v100_freq_values 'P'
ffffff8008b9ce5c:      	mov	x22, xzr
ffffff8008b9ce60:      	mul	w9, w3, w9
ffffff8008b9ce64:      	mov	w12, #0x1       // =1
ffffff8008b9ce68:      	udiv	x9, x8, x9
ffffff8008b9ce6c:      	sub	x10, x10, x9
ffffff8008b9ce70:      	sub	w11, w9, #0x50
ffffff8008b9ce74:      	cmp	x10, #0x0
ffffff8008b9ce78:      	csel	w10, w11, w10, lt
ffffff8008b9ce7c:      	add	x11, x23, #0x8 ; =ffffff80095fb5f8 snps_v100_freq_values+0x8 'Z'
ffffff8008b9ce80:      	ldr	w13, [x11]
ffffff8008b9ce84:      	mov	w14, w10
ffffff8008b9ce88:      	subs	x13, x13, x9
ffffff8008b9ce8c:      	cneg	x10, x13, mi
ffffff8008b9ce90:      	cmp	w14, w10
ffffff8008b9ce94:      	b.lo	0xffffff8008b9ceb0 <msm_csiphy_snps_2_lane_config+0xd0>
ffffff8008b9ce98:      	add	x12, x12, #0x1
ffffff8008b9ce9c:      	add	x22, x22, #0x1
ffffff8008b9cea0:      	add	x11, x11, #0x8 ; =ffffff80095fb600 snps_v100_freq_values+0x10 'd'
ffffff8008b9cea4:      	cmp	x12, #0x3f
ffffff8008b9cea8:      	b.ne	0xffffff8008b9ce80 <msm_csiphy_snps_2_lane_config+0xa0>
ffffff8008b9ceac:      	mov	w22, #0x3e      // =62
ffffff8008b9ceb0:      	ldr	x9, [x19, #0x2d8]
ffffff8008b9ceb4:      	cmp	w2, #0x1
ffffff8008b9ceb8:      	str	x8, [x19, #0x5a8]
ffffff8008b9cebc:      	b.ne	0xffffff8008b9cef0 <msm_csiphy_snps_2_lane_config+0x110>
ffffff8008b9cec0:      	ldr	w8, [x9, #0x690] ; [ffffff800a00daa8 nf_conntrack_expect_lock+0x28]
ffffff8008b9cec4:      	ldr	w0, [x9, #0x694] ; [ffffff800a00daac nf_conntrack_expect_lock+0x2c]
ffffff8008b9cec8:      	add	x8, x20, x8
ffffff8008b9cecc:      	add	x1, x8, x21
ffffff8008b9ced0:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9ced4:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9ced8:      	ldr	w8, [x8, #0x6b0] ; [ffffff800a00dacc nf_conntrack_expect_lock+0x4c]
ffffff8008b9cedc:      	add	x8, x20, x8
ffffff8008b9cee0:      	add	x1, x8, x21
ffffff8008b9cee4:      	b	0xffffff8008b9cf0c <msm_csiphy_snps_2_lane_config+0x12c>
ffffff8008b9cee8:      	mov	w0, #-0x16      // =-22
ffffff8008b9ceec:      	b	0xffffff8008b9cff4 <msm_csiphy_snps_2_lane_config+0x214>
ffffff8008b9cef0:      	ldr	w8, [x9, #0x698] ; [ffffff800a00dab0 nf_conntrack_expect_lock+0x30]
ffffff8008b9cef4:      	ldr	w0, [x9, #0x69c] ; [ffffff800a00dab4 nf_conntrack_expect_lock+0x34]
ffffff8008b9cef8:      	add	x1, x20, x8
ffffff8008b9cefc:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cf00:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cf04:      	ldr	w8, [x8, #0x6a8] ; [ffffff800a00dac4 nf_conntrack_expect_lock+0x44]
ffffff8008b9cf08:      	add	x1, x20, x8
ffffff8008b9cf0c:      	add	x22, x23, x22, lsl #3
ffffff8008b9cf10:      	ldrb	w8, [x22, #0x4]
ffffff8008b9cf14:      	and	w0, w8, #0x7f
ffffff8008b9cf18:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cf1c:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cf20:      	ldr	w8, [x8, #0x6f0] ; [ffffff800a00db0c xt_connlimit_locks+0xc]
ffffff8008b9cf24:      	add	x8, x20, x8
ffffff8008b9cf28:      	add	x0, x8, x21
ffffff8008b9cf2c:      	bl	0xffffff8008b82628 <msm_camera_io_r> ; msm_camera_io_r
ffffff8008b9cf30:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cf34:      	orr	w0, w0, #0x20
ffffff8008b9cf38:      	ldr	w8, [x8, #0x6f0] ; [ffffff800a00db0c xt_connlimit_locks+0xc]
ffffff8008b9cf3c:      	add	x8, x20, x8
ffffff8008b9cf40:      	add	x1, x8, x21
ffffff8008b9cf44:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cf48:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cf4c:      	ldr	w9, [x8, #0x6f8] ; [ffffff800a00db14 xt_connlimit_locks+0x14]
ffffff8008b9cf50:      	ldr	w0, [x8, #0x6fc] ; [ffffff800a00db18 xt_connlimit_locks+0x18]
ffffff8008b9cf54:      	add	x8, x20, x9
ffffff8008b9cf58:      	add	x1, x8, x21
ffffff8008b9cf5c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cf60:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cf64:      	ldr	w9, [x8, #0x720] ; [ffffff800a00db3c xt_connlimit_locks+0x3c]
ffffff8008b9cf68:      	ldr	w0, [x8, #0x724] ; [ffffff800a00db40 xt_connlimit_locks+0x40]
ffffff8008b9cf6c:      	add	x8, x20, x9
ffffff8008b9cf70:      	add	x1, x8, x21
ffffff8008b9cf74:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cf78:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cf7c:      	ldrh	w22, [x22, #0x6]
ffffff8008b9cf80:      	ldr	w8, [x8, #0x710] ; [ffffff800a00db2c xt_connlimit_locks+0x2c]
ffffff8008b9cf84:      	and	w0, w22, #0xff
ffffff8008b9cf88:      	add	x8, x20, x8
ffffff8008b9cf8c:      	add	x1, x8, x21
ffffff8008b9cf90:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cf94:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cf98:      	ubfx	w0, w22, #8, #4
ffffff8008b9cf9c:      	ldr	w8, [x8, #0x718] ; [ffffff800a00db34 xt_connlimit_locks+0x34]
ffffff8008b9cfa0:      	add	x8, x20, x8
ffffff8008b9cfa4:      	add	x1, x8, x21
ffffff8008b9cfa8:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cfac:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cfb0:      	ldr	w9, [x8, #0x728] ; [ffffff800a00db44 xt_connlimit_locks+0x44]
ffffff8008b9cfb4:      	ldr	w0, [x8, #0x72c] ; [ffffff800a00db48 xt_connlimit_locks+0x48]
ffffff8008b9cfb8:      	add	x8, x20, x9
ffffff8008b9cfbc:      	add	x1, x8, x21
ffffff8008b9cfc0:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cfc4:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cfc8:      	ldr	w8, [x8, #0x738] ; [ffffff800a00db54 xt_connlimit_locks+0x54]
ffffff8008b9cfcc:      	add	x8, x20, x8
ffffff8008b9cfd0:      	add	x0, x8, x21
ffffff8008b9cfd4:      	bl	0xffffff8008b82628 <msm_camera_io_r> ; msm_camera_io_r
ffffff8008b9cfd8:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cfdc:      	orr	w0, w0, #0x40
ffffff8008b9cfe0:      	ldr	w8, [x8, #0x738] ; [ffffff800a00db54 xt_connlimit_locks+0x54]
ffffff8008b9cfe4:      	add	x8, x20, x8
ffffff8008b9cfe8:      	add	x1, x8, x21
ffffff8008b9cfec:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cff0:      	mov	w0, wzr
ffffff8008b9cff4:      	ldp	x20, x19, [sp, #0x30]
ffffff8008b9cff8:      	ldr	x23, [sp, #0x10]
ffffff8008b9cffc:      	ldp	x22, x21, [sp, #0x20]
ffffff8008b9d000:      	ldp	x29, x30, [sp], #0x40
ffffff8008b9d004:      	ret

ffffff8008b9d008 <msm_csiphy_cphy_irq_config>:
ffffff8008b9d008:      	stp	x29, x30, [sp, #-0x30]!
ffffff8008b9d00c:      	str	x21, [sp, #0x10]
ffffff8008b9d010:      	mov	x29, sp
ffffff8008b9d014:      	stp	x20, x19, [sp, #0x20]
ffffff8008b9d018:      	ldr	x21, [x0, #0x298] ; [ffffff8009a2c949 statistics_mode+0x7a01]
ffffff8008b9d01c:      	mov	x19, x0
ffffff8008b9d020:      	ldrb	w9, [x0, #0x59c] ; [ffffff8009a2cc4d statistics_mode+0x7d05]
ffffff8008b9d024:      	ldr	x8, [x0, #0x2d8] ; [ffffff8009a2c989 statistics_mode+0x7a41]
ffffff8008b9d028:      	cbz	w9, 0xffffff8008b9d0b0 <msm_csiphy_cphy_irq_config+0xa8>
ffffff8008b9d02c:      	ldr	w9, [x8, #0x6e0] ; [ffffff800a00dafc nf_conntrack_expect_lock+0x7c]
ffffff8008b9d030:      	ldrh	w20, [x8, #0x6e4] ; [ffffff800a00db00 xt_connlimit_locks]
ffffff8008b9d034:      	add	x1, x21, x9
ffffff8008b9d038:      	mov	w0, w20
ffffff8008b9d03c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9d040:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9d044:      	mov	w0, w20
ffffff8008b9d048:      	ldr	w8, [x8, #0x6e0] ; [ffffff800a00dafc nf_conntrack_expect_lock+0x7c]
ffffff8008b9d04c:      	add	x8, x21, x8
ffffff8008b9d050:      	add	x1, x8, #0x4 ; =ffffff800a00d420 nf_conntrack_locks+0x9a0 ''
ffffff8008b9d054:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9d058:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9d05c:      	mov	w0, w20
ffffff8008b9d060:      	ldr	w8, [x8, #0x6e0] ; [ffffff800a00dafc nf_conntrack_expect_lock+0x7c]
ffffff8008b9d064:      	add	x8, x21, x8
ffffff8008b9d068:      	add	x1, x8, #0x8 ; =ffffff800a00d424 nf_conntrack_locks+0x9a4 ''
ffffff8008b9d06c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9d070:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9d074:      	mov	w0, w20
ffffff8008b9d078:      	ldr	w8, [x8, #0x6e0] ; [ffffff800a00dafc nf_conntrack_expect_lock+0x7c]
ffffff8008b9d07c:      	add	x8, x21, x8
ffffff8008b9d080:      	add	x1, x8, #0xc ; =ffffff800a00d428 nf_conntrack_locks+0x9a8 ''
ffffff8008b9d084:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9d088:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9d08c:      	mov	w0, w20
ffffff8008b9d090:      	ldr	w8, [x8, #0x6e8] ; [ffffff800a00db04 xt_connlimit_locks+0x4]
ffffff8008b9d094:      	add	x1, x21, x8
ffffff8008b9d098:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9d09c:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9d0a0:      	ldr	w8, [x8, #0x6e8] ; [ffffff800a00db04 xt_connlimit_locks+0x4]
ffffff8008b9d0a4:      	add	x8, x21, x8
ffffff8008b9d0a8:      	add	x1, x8, #0x4 ; =ffffff800a00d420 nf_conntrack_locks+0x9a0 ''
ffffff8008b9d0ac:      	b	0xffffff8008b9d184 <msm_csiphy_cphy_irq_config+0x17c>
ffffff8008b9d0b0:      	ldr	w9, [x8, #0x198] ; [ffffff800a00d5b4 nf_conntrack_locks+0xb34]
ffffff8008b9d0b4:      	ldr	w0, [x8, #0x19c] ; [ffffff800a00d5b8 nf_conntrack_locks+0xb38]
ffffff8008b9d0b8:      	add	x1, x21, x9
ffffff8008b9d0bc:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9d0c0:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9d0c4:      	ldr	w9, [x8, #0x1a0] ; [ffffff800a00d5bc nf_conntrack_locks+0xb3c]
ffffff8008b9d0c8:      	ldr	w0, [x8, #0x1a4] ; [ffffff800a00d5c0 nf_conntrack_locks+0xb40]
ffffff8008b9d0cc:      	add	x1, x21, x9
ffffff8008b9d0d0:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9d0d4:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9d0d8:      	ldr	w9, [x8, #0x1a8] ; [ffffff800a00d5c4 nf_conntrack_locks+0xb44]
ffffff8008b9d0dc:      	ldr	w0, [x8, #0x1ac] ; [ffffff800a00d5c8 nf_conntrack_locks+0xb48]
ffffff8008b9d0e0:      	add	x1, x21, x9
ffffff8008b9d0e4:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9d0e8:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9d0ec:      	ldr	w9, [x8, #0x1b0] ; [ffffff800a00d5cc nf_conntrack_locks+0xb4c]
ffffff8008b9d0f0:      	ldr	w0, [x8, #0x1b4] ; [ffffff800a00d5d0 nf_conntrack_locks+0xb50]
ffffff8008b9d0f4:      	add	x1, x21, x9
ffffff8008b9d0f8:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9d0fc:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9d100:      	ldr	w9, [x8, #0x1b8] ; [ffffff800a00d5d4 nf_conntrack_locks+0xb54]
ffffff8008b9d104:      	ldr	w0, [x8, #0x1bc] ; [ffffff800a00d5d8 nf_conntrack_locks+0xb58]
ffffff8008b9d108:      	add	x1, x21, x9
ffffff8008b9d10c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9d110:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9d114:      	ldr	w9, [x8, #0x1c0] ; [ffffff800a00d5dc nf_conntrack_locks+0xb5c]
ffffff8008b9d118:      	ldr	w0, [x8, #0x1c4] ; [ffffff800a00d5e0 nf_conntrack_locks+0xb60]
ffffff8008b9d11c:      	add	x1, x21, x9
ffffff8008b9d120:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9d124:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9d128:      	ldr	w9, [x8, #0x1c8] ; [ffffff800a00d5e4 nf_conntrack_locks+0xb64]
ffffff8008b9d12c:      	ldr	w0, [x8, #0x1cc] ; [ffffff800a00d5e8 nf_conntrack_locks+0xb68]
ffffff8008b9d130:      	add	x1, x21, x9
ffffff8008b9d134:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9d138:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9d13c:      	ldr	w9, [x8, #0x1d0] ; [ffffff800a00d5ec nf_conntrack_locks+0xb6c]
ffffff8008b9d140:      	ldr	w0, [x8, #0x1d4] ; [ffffff800a00d5f0 nf_conntrack_locks+0xb70]
ffffff8008b9d144:      	add	x1, x21, x9
ffffff8008b9d148:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9d14c:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9d150:      	ldr	w9, [x8, #0x1d8] ; [ffffff800a00d5f4 nf_conntrack_locks+0xb74]
ffffff8008b9d154:      	ldr	w0, [x8, #0x1dc] ; [ffffff800a00d5f8 nf_conntrack_locks+0xb78]
ffffff8008b9d158:      	add	x1, x21, x9
ffffff8008b9d15c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9d160:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9d164:      	ldr	w9, [x8, #0x1e0] ; [ffffff800a00d5fc nf_conntrack_locks+0xb7c]
ffffff8008b9d168:      	ldr	w0, [x8, #0x1e4] ; [ffffff800a00d600 nf_conntrack_locks+0xb80]
ffffff8008b9d16c:      	add	x1, x21, x9
ffffff8008b9d170:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9d174:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9d178:      	ldr	w9, [x8, #0x1e8] ; [ffffff800a00d604 nf_conntrack_locks+0xb84]
ffffff8008b9d17c:      	ldr	w20, [x8, #0x1ec] ; [ffffff800a00d608 nf_conntrack_locks+0xb88]
ffffff8008b9d180:      	add	x1, x21, x9
ffffff8008b9d184:      	mov	w0, w20
ffffff8008b9d188:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9d18c:      	ldp	x20, x19, [sp, #0x20]
ffffff8008b9d190:      	ldr	x21, [sp, #0x10]
ffffff8008b9d194:      	ldp	x29, x30, [sp], #0x30
ffffff8008b9d198:      	ret
ffffff8008b9d19c:      	nop

ffffff8008b9d1a0 <msm_csiphy_subdev_do_ioctl>:
ffffff8008b9d1a0:      	sub	sp, sp, #0x50
ffffff8008b9d1a4:      	stp	x29, x30, [sp, #0x20]
ffffff8008b9d1a8:      	add	x29, sp, #0x20
ffffff8008b9d1ac:      	str	x21, [sp, #0x30]
ffffff8008b9d1b0:      	stp	x20, x19, [sp, #0x40]
ffffff8008b9d1b4:      	adrp	x8, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008b9d1b8:      	mov	w21, #0x56c4    // =22212
ffffff8008b9d1bc:      	mov	x19, x2
ffffff8008b9d1c0:      	mov	w20, w1
ffffff8008b9d1c4:      	movk	w21, #0xc008, lsl #16
ffffff8008b9d1c8:      	ldr	x8, [x8, #0xf08] ; [ffffff800a00df08 __stack_chk_guard]
ffffff8008b9d1cc:      	stur	x8, [x29, #-0x8]
ffffff8008b9d1d0:      	bl	0xffffff8008ad3ea8 <video_devdata> ; video_devdata
ffffff8008b9d1d4:      	ldr	x0, [x0, #0x250] ; [ffffff8009a2c901 statistics_mode+0x79b9]
ffffff8008b9d1d8:      	cmp	w20, w21
ffffff8008b9d1dc:      	b.ne	0xffffff8008b9d1f8 <msm_csiphy_subdev_do_ioctl+0x58>
ffffff8008b9d1e0:      	ldp	w8, w9, [x19]
ffffff8008b9d1e4:      	add	w1, w21, #0x80, lsl #12 // =0x80000
ffffff8008b9d1e8:      	add	x2, sp, #0x8
ffffff8008b9d1ec:      	str	w8, [sp, #0x8]
ffffff8008b9d1f0:      	str	x9, [sp, #0x10]
ffffff8008b9d1f4:      	b	0xffffff8008b9d200 <msm_csiphy_subdev_do_ioctl+0x60>
ffffff8008b9d1f8:      	mov	w1, w20
ffffff8008b9d1fc:      	mov	x2, x19
ffffff8008b9d200:      	bl	0xffffff8008b9ad10 <msm_csiphy_subdev_ioctl> ; msm_csiphy_subdev_ioctl
ffffff8008b9d204:      	adrp	x9, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008b9d208:      	ldur	x8, [x29, #-0x8]
ffffff8008b9d20c:      	ldr	x9, [x9, #0xf08] ; [ffffff800a00df08 __stack_chk_guard]
ffffff8008b9d210:      	cmp	x9, x8
ffffff8008b9d214:      	b.ne	0xffffff8008b9d22c <msm_csiphy_subdev_do_ioctl+0x8c>
ffffff8008b9d218:      	ldp	x20, x19, [sp, #0x40]
ffffff8008b9d21c:      	ldr	x21, [sp, #0x30]
ffffff8008b9d220:      	ldp	x29, x30, [sp, #0x20]
ffffff8008b9d224:      	add	sp, sp, #0x50
ffffff8008b9d228:      	ret
ffffff8008b9d22c:      	bl	0xffffff80080bd628 <__stack_chk_fail> ; __stack_chk_fail
