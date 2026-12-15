
vmlinux54.elf:	file format elf64-littleaarch64

Disassembly of section .kernel:

ffffff8008a8a060 <goodix_ts_work_func>:
ffffff8008a8a060:      	sub	sp, sp, #0xd0
ffffff8008a8a064:      	stp	x29, x30, [sp, #0x70]
ffffff8008a8a068:      	add	x29, sp, #0x70
ffffff8008a8a06c:      	stp	x28, x27, [sp, #0x80]
ffffff8008a8a070:      	stp	x26, x25, [sp, #0x90]
ffffff8008a8a074:      	stp	x24, x23, [sp, #0xa0]
ffffff8008a8a078:      	stp	x22, x21, [sp, #0xb0]
ffffff8008a8a07c:      	stp	x20, x19, [sp, #0xc0]
ffffff8008a8a080:      	adrp	x8, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a8a084:      	mov	x19, x0
ffffff8008a8a088:      	mov	w9, #0x4e81     // =20097
ffffff8008a8a08c:      	sub	x20, x0, #0x58
ffffff8008a8a090:      	ldr	x8, [x8, #0xf08]
ffffff8008a8a094:      	stur	x8, [x29, #-0x8]
ffffff8008a8a098:      	adrp	x8, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a8a09c:      	strb	wzr, [sp, #0xe]
ffffff8008a8a0a0:      	strh	w9, [sp, #0xc]
ffffff8008a8a0a4:      	ldr	w8, [x8, #0xf4c]
ffffff8008a8a0a8:      	str	wzr, [sp, #0x60]
ffffff8008a8a0ac:      	stp	xzr, xzr, [sp, #0x50]
ffffff8008a8a0b0:      	stp	xzr, xzr, [sp, #0x40]
ffffff8008a8a0b4:      	cmp	w8, #0x1
ffffff8008a8a0b8:      	str	xzr, [sp, #0x38]
ffffff8008a8a0bc:      	strh	w9, [sp, #0x38]
ffffff8008a8a0c0:      	b.ne	0xffffff8008a8a110 <goodix_ts_work_func+0xb0>
ffffff8008a8a0c4:      	adrp	x8, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a8a0c8:      	mov	x1, x20
ffffff8008a8a0cc:      	ldr	x0, [x8, #0xf40]
ffffff8008a8a0d0:      	bl	0xffffff8008a88518 <screen_hx_touch_process>
ffffff8008a8a0d4:      	ldr	w8, [x20, #0x7c]
ffffff8008a8a0d8:      	cbz	w8, 0xffffff8008a8a118 <goodix_ts_work_func+0xb8>
ffffff8008a8a0dc:      	mov	x0, x20
ffffff8008a8a0e0:      	bl	0xffffff80091f56a0 <_raw_spin_lock_irqsave>
ffffff8008a8a0e4:      	ldr	w8, [x20, #0x78]
ffffff8008a8a0e8:      	mov	x21, x0
ffffff8008a8a0ec:      	cbz	w8, 0xffffff8008a8a100 <goodix_ts_work_func+0xa0>
ffffff8008a8a0f0:      	ldur	x8, [x19, #-0x50]
ffffff8008a8a0f4:      	ldr	w0, [x8, #0x318]
ffffff8008a8a0f8:      	bl	0xffffff80081492e8 <enable_irq>
ffffff8008a8a0fc:      	str	wzr, [x19, #0x20]
ffffff8008a8a100:      	mov	x0, x20
ffffff8008a8a104:      	mov	x1, x21
ffffff8008a8a108:      	bl	0xffffff80091f57d0 <_raw_spin_unlock_irqrestore>
ffffff8008a8a10c:      	b	0xffffff8008a8a118 <goodix_ts_work_func+0xb8>
ffffff8008a8a110:      	ldrb	w8, [x20, #0x87]
ffffff8008a8a114:      	cbz	w8, 0xffffff8008a8a14c <goodix_ts_work_func+0xec>
ffffff8008a8a118:      	adrp	x9, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a8a11c:      	ldur	x8, [x29, #-0x8]
ffffff8008a8a120:      	ldr	x9, [x9, #0xf08]
ffffff8008a8a124:      	cmp	x9, x8
ffffff8008a8a128:      	b.ne	0xffffff8008a8a35c <goodix_ts_work_func+0x2fc>
ffffff8008a8a12c:      	ldp	x20, x19, [sp, #0xc0]
ffffff8008a8a130:      	ldp	x22, x21, [sp, #0xb0]
ffffff8008a8a134:      	ldp	x24, x23, [sp, #0xa0]
ffffff8008a8a138:      	ldp	x26, x25, [sp, #0x90]
ffffff8008a8a13c:      	ldp	x28, x27, [sp, #0x80]
ffffff8008a8a140:      	ldp	x29, x30, [sp, #0x70]
ffffff8008a8a144:      	add	sp, sp, #0xd0
ffffff8008a8a148:      	ret
ffffff8008a8a14c:      	ldur	x0, [x19, #-0x50]
ffffff8008a8a150:      	add	x1, sp, #0x38
ffffff8008a8a154:      	mov	w2, #0xc        // =12
ffffff8008a8a158:      	bl	0xffffff8008a88a80 <gtp_i2c_read>
ffffff8008a8a15c:      	tbnz	w0, #0x1f, 0xffffff8008a8a1fc <goodix_ts_work_func+0x19c>
ffffff8008a8a160:      	ldrsb	w8, [sp, #0x3a]
ffffff8008a8a164:      	cbz	w8, 0xffffff8008a8a0d4 <goodix_ts_work_func+0x74>
ffffff8008a8a168:      	tbz	w8, #0x1f, 0xffffff8008a8a260 <goodix_ts_work_func+0x200>
ffffff8008a8a16c:      	and	w24, w8, #0xf
ffffff8008a8a170:      	cmp	w24, #0x5
ffffff8008a8a174:      	b.hi	0xffffff8008a8a260 <goodix_ts_work_func+0x200>
ffffff8008a8a178:      	lsl	w21, w24, #3
ffffff8008a8a17c:      	cmp	w24, #0x2
ffffff8008a8a180:      	b.lo	0xffffff8008a8a1c4 <goodix_ts_work_func+0x164>
ffffff8008a8a184:      	stp	xzr, xzr, [sp, #0x28]
ffffff8008a8a188:      	mov	w8, #0x5881     // =22657
ffffff8008a8a18c:      	stp	xzr, xzr, [sp, #0x18]
ffffff8008a8a190:      	sub	w2, w21, #0x6
ffffff8008a8a194:      	ldur	x0, [x19, #-0x50]
ffffff8008a8a198:      	add	x1, sp, #0x10
ffffff8008a8a19c:      	sub	w22, w21, #0x8
ffffff8008a8a1a0:      	str	xzr, [sp, #0x10]
ffffff8008a8a1a4:      	strh	w8, [sp, #0x10]
ffffff8008a8a1a8:      	add	x23, sp, #0x10
ffffff8008a8a1ac:      	bl	0xffffff8008a88a80 <gtp_i2c_read>
ffffff8008a8a1b0:      	add	x8, sp, #0x38
ffffff8008a8a1b4:      	orr	x1, x23, #0x2
ffffff8008a8a1b8:      	add	x0, x8, #0xc
ffffff8008a8a1bc:      	sxtw	x2, w22
ffffff8008a8a1c0:      	bl	0xffffff80091d4a00 <memcpy>
ffffff8008a8a1c4:      	orr	x8, x21, #0x3
ffffff8008a8a1c8:      	add	x9, sp, #0x38
ffffff8008a8a1cc:      	adrp	x21, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a8a1d0:      	adrp	x25, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a8a1d4:      	ldrb	w22, [x9, x8]
ffffff8008a8a1d8:      	ldrb	w8, [x21, #0xf78]
ffffff8008a8a1dc:      	orr	w8, w8, w22
ffffff8008a8a1e0:      	tst	w8, #0xff
ffffff8008a8a1e4:      	b.eq	0xffffff8008a8a210 <goodix_ts_work_func+0x1b0>
ffffff8008a8a1e8:      	cbz	w22, 0xffffff8008a8a220 <goodix_ts_work_func+0x1c0>
ffffff8008a8a1ec:      	mov	w8, #0xbb8      // =3000
ffffff8008a8a1f0:      	mov	w0, #0x1        // =1
ffffff8008a8a1f4:      	mul	w1, w22, w8
ffffff8008a8a1f8:      	b	0xffffff8008a8a228 <goodix_ts_work_func+0x1c8>
ffffff8008a8a1fc:      	mov	w1, w0
ffffff8008a8a200:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a8a204:      	add	x0, x0, #0xedf
ffffff8008a8a208:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8a20c:      	b	0xffffff8008a8a0d4 <goodix_ts_work_func+0x74>
ffffff8008a8a210:      	ldrh	w8, [x25, #0xf74]
ffffff8008a8a214:      	cmp	w8, #0x0
ffffff8008a8a218:      	cset	w8, ne
ffffff8008a8a21c:      	b	0xffffff8008a8a23c <goodix_ts_work_func+0x1dc>
ffffff8008a8a220:      	mov	w1, #-0x1       // =-1
ffffff8008a8a224:      	mov	w0, wzr
ffffff8008a8a228:      	mov	w2, w1
ffffff8008a8a22c:      	bl	0xffffff80088b58c8 <setTouchKeyData>
ffffff8008a8a230:      	mov	w8, wzr
ffffff8008a8a234:      	mov	w24, wzr
ffffff8008a8a238:      	strh	wzr, [x25, #0xf74]
ffffff8008a8a23c:      	strb	w22, [x21, #0xf78]
ffffff8008a8a240:      	str	w24, [sp, #0x8]
ffffff8008a8a244:      	cbnz	w24, 0xffffff8008a8a27c <goodix_ts_work_func+0x21c>
ffffff8008a8a248:      	cbnz	w8, 0xffffff8008a8a27c <goodix_ts_work_func+0x21c>
ffffff8008a8a24c:      	ldr	x0, [x20, #0x10]
ffffff8008a8a250:      	mov	w1, wzr
ffffff8008a8a254:      	mov	w2, wzr
ffffff8008a8a258:      	mov	w3, wzr
ffffff8008a8a25c:      	bl	0xffffff8008a79e18 <input_event>
ffffff8008a8a260:      	ldrb	w8, [x20, #0x89]
ffffff8008a8a264:      	cbnz	w8, 0xffffff8008a8a0d4 <goodix_ts_work_func+0x74>
ffffff8008a8a268:      	ldur	x0, [x19, #-0x50]
ffffff8008a8a26c:      	add	x1, sp, #0xc
ffffff8008a8a270:      	mov	w2, #0x3        // =3
ffffff8008a8a274:      	bl	0xffffff8008a88cb8 <gtp_i2c_write>
ffffff8008a8a278:      	b	0xffffff8008a8a0d4 <goodix_ts_work_func+0x74>
ffffff8008a8a27c:      	ldrb	w8, [sp, #0x3b]
ffffff8008a8a280:      	add	x9, sp, #0x38
ffffff8008a8a284:      	ldr	w10, [sp, #0x8]
ffffff8008a8a288:      	mov	w11, #0x1       // =1
ffffff8008a8a28c:      	mov	w26, wzr
ffffff8008a8a290:      	mov	w27, wzr
ffffff8008a8a294:      	mov	w21, wzr
ffffff8008a8a298:      	orr	x23, x9, #0x3
ffffff8008a8a29c:      	and	x8, x8, #0xf
ffffff8008a8a2a0:      	cmp	w10, #0x0
ffffff8008a8a2a4:      	csel	w22, wzr, w8, eq
ffffff8008a8a2a8:      	lsl	w8, w11, w8
ffffff8008a8a2ac:      	csel	w28, wzr, w8, eq
ffffff8008a8a2b0:      	b	0xffffff8008a8a2e8 <goodix_ts_work_func+0x288>
ffffff8008a8a2b4:      	mov	w2, #-0x1       // =-1
ffffff8008a8a2b8:      	mov	x0, x20
ffffff8008a8a2bc:      	mov	w1, w22
ffffff8008a8a2c0:      	mov	w3, w2
ffffff8008a8a2c4:      	mov	w4, w2
ffffff8008a8a2c8:      	mov	w5, w21
ffffff8008a8a2cc:      	bl	0xffffff8008a88690 <gtp_touch_key>
ffffff8008a8a2d0:      	ldrh	w8, [x25, #0xf74]
ffffff8008a8a2d4:      	bic	w8, w8, w24
ffffff8008a8a2d8:      	strh	w8, [x25, #0xf74]
ffffff8008a8a2dc:      	add	w21, w21, #0x1
ffffff8008a8a2e0:      	cmp	w21, #0x5
ffffff8008a8a2e4:      	b.eq	0xffffff8008a8a24c <goodix_ts_work_func+0x1ec>
ffffff8008a8a2e8:      	mov	w8, #0x1        // =1
ffffff8008a8a2ec:      	lsl	w24, w8, w21
ffffff8008a8a2f0:      	and	w8, w28, w24
ffffff8008a8a2f4:      	tst	w8, #0xffff
ffffff8008a8a2f8:      	b.eq	0xffffff8008a8a2b4 <goodix_ts_work_func+0x254>
ffffff8008a8a2fc:      	add	w8, w27, #0x1
ffffff8008a8a300:      	add	w9, w27, #0x3
ffffff8008a8a304:      	add	w10, w27, #0x5
ffffff8008a8a308:      	mov	x0, x20
ffffff8008a8a30c:      	mov	w1, w22
ffffff8008a8a310:      	mov	w5, w21
ffffff8008a8a314:      	ldrh	w2, [x23, w8, sxtw]
ffffff8008a8a318:      	ldrh	w3, [x23, w9, sxtw]
ffffff8008a8a31c:      	ldrh	w4, [x23, w10, sxtw]
ffffff8008a8a320:      	bl	0xffffff8008a88690 <gtp_touch_key>
ffffff8008a8a324:      	ldrh	w8, [x25, #0xf74]
ffffff8008a8a328:      	add	w26, w26, #0x1
ffffff8008a8a32c:      	ldr	w9, [sp, #0x8]
ffffff8008a8a330:      	orr	w8, w8, w24
ffffff8008a8a334:      	cmp	w9, w26, uxtb
ffffff8008a8a338:      	strh	w8, [x25, #0xf74]
ffffff8008a8a33c:      	b.ls	0xffffff8008a8a2dc <goodix_ts_work_func+0x27c>
ffffff8008a8a340:      	add	w27, w27, #0x8
ffffff8008a8a344:      	ldrb	w8, [x23, w27, sxtw]
ffffff8008a8a348:      	and	w22, w8, #0xf
ffffff8008a8a34c:      	mov	w8, #0x1        // =1
ffffff8008a8a350:      	lsl	w8, w8, w22
ffffff8008a8a354:      	orr	w28, w28, w8
ffffff8008a8a358:      	b	0xffffff8008a8a2dc <goodix_ts_work_func+0x27c>
ffffff8008a8a35c:      	bl	0xffffff80080bd628 <__stack_chk_fail>

ffffff8008a8a360 <gtp_i2c_test>:
ffffff8008a8a360:      	sub	sp, sp, #0x30
ffffff8008a8a364:      	stp	x29, x30, [sp, #0x10]
ffffff8008a8a368:      	add	x29, sp, #0x10
ffffff8008a8a36c:      	str	x19, [sp, #0x20]
ffffff8008a8a370:      	adrp	x8, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a8a374:      	mov	w9, #0x4780     // =18304
ffffff8008a8a378:      	add	x1, sp, #0x4
ffffff8008a8a37c:      	mov	w2, #0x3        // =3
ffffff8008a8a380:      	mov	x19, x0
ffffff8008a8a384:      	ldr	x8, [x8, #0xf08]
ffffff8008a8a388:      	str	x8, [sp, #0x8]
ffffff8008a8a38c:      	strb	wzr, [sp, #0x6]
ffffff8008a8a390:      	strh	w9, [sp, #0x4]
ffffff8008a8a394:      	bl	0xffffff8008a88a80 <gtp_i2c_read>
ffffff8008a8a398:      	sxtb	w0, w0
ffffff8008a8a39c:      	cmp	w0, #0x0
ffffff8008a8a3a0:      	b.gt	0xffffff8008a8a494 <gtp_i2c_test+0x134>
ffffff8008a8a3a4:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a8a3a8:      	mov	w1, #0x1        // =1
ffffff8008a8a3ac:      	add	x0, x0, #0xf97
ffffff8008a8a3b0:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8a3b4:      	mov	w0, #0xa        // =10
ffffff8008a8a3b8:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8a3bc:      	add	x1, sp, #0x4
ffffff8008a8a3c0:      	mov	x0, x19
ffffff8008a8a3c4:      	mov	w2, #0x3        // =3
ffffff8008a8a3c8:      	bl	0xffffff8008a88a80 <gtp_i2c_read>
ffffff8008a8a3cc:      	sxtb	w0, w0
ffffff8008a8a3d0:      	cmp	w0, #0x1
ffffff8008a8a3d4:      	b.ge	0xffffff8008a8a494 <gtp_i2c_test+0x134>
ffffff8008a8a3d8:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a8a3dc:      	mov	w1, #0x2        // =2
ffffff8008a8a3e0:      	add	x0, x0, #0xf97
ffffff8008a8a3e4:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8a3e8:      	mov	w0, #0xa        // =10
ffffff8008a8a3ec:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8a3f0:      	add	x1, sp, #0x4
ffffff8008a8a3f4:      	mov	x0, x19
ffffff8008a8a3f8:      	mov	w2, #0x3        // =3
ffffff8008a8a3fc:      	bl	0xffffff8008a88a80 <gtp_i2c_read>
ffffff8008a8a400:      	sxtb	w0, w0
ffffff8008a8a404:      	cmp	w0, #0x0
ffffff8008a8a408:      	b.gt	0xffffff8008a8a494 <gtp_i2c_test+0x134>
ffffff8008a8a40c:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a8a410:      	mov	w1, #0x3        // =3
ffffff8008a8a414:      	add	x0, x0, #0xf97
ffffff8008a8a418:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8a41c:      	mov	w0, #0xa        // =10
ffffff8008a8a420:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8a424:      	add	x1, sp, #0x4
ffffff8008a8a428:      	mov	x0, x19
ffffff8008a8a42c:      	mov	w2, #0x3        // =3
ffffff8008a8a430:      	bl	0xffffff8008a88a80 <gtp_i2c_read>
ffffff8008a8a434:      	sxtb	w0, w0
ffffff8008a8a438:      	cmp	w0, #0x0
ffffff8008a8a43c:      	b.gt	0xffffff8008a8a494 <gtp_i2c_test+0x134>
ffffff8008a8a440:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a8a444:      	mov	w1, #0x4        // =4
ffffff8008a8a448:      	add	x0, x0, #0xf97
ffffff8008a8a44c:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8a450:      	mov	w0, #0xa        // =10
ffffff8008a8a454:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8a458:      	add	x1, sp, #0x4
ffffff8008a8a45c:      	mov	x0, x19
ffffff8008a8a460:      	mov	w2, #0x3        // =3
ffffff8008a8a464:      	bl	0xffffff8008a88a80 <gtp_i2c_read>
ffffff8008a8a468:      	mov	w19, w0
ffffff8008a8a46c:      	sxtb	w0, w0
ffffff8008a8a470:      	cmp	w0, #0x0
ffffff8008a8a474:      	b.gt	0xffffff8008a8a494 <gtp_i2c_test+0x134>
ffffff8008a8a478:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a8a47c:      	mov	w1, #0x5        // =5
ffffff8008a8a480:      	add	x0, x0, #0xf97
ffffff8008a8a484:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8a488:      	mov	w0, #0xa        // =10
ffffff8008a8a48c:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8a490:      	mov	w0, w19
ffffff8008a8a494:      	adrp	x9, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a8a498:      	ldr	x8, [sp, #0x8]
ffffff8008a8a49c:      	ldr	x9, [x9, #0xf08]
ffffff8008a8a4a0:      	cmp	x9, x8
ffffff8008a8a4a4:      	b.ne	0xffffff8008a8a4b8 <gtp_i2c_test+0x158>
ffffff8008a8a4a8:      	ldr	x19, [sp, #0x20]
ffffff8008a8a4ac:      	ldp	x29, x30, [sp, #0x10]
ffffff8008a8a4b0:      	add	sp, sp, #0x30
ffffff8008a8a4b4:      	ret
ffffff8008a8a4b8:      	bl	0xffffff80080bd628 <__stack_chk_fail>
ffffff8008a8a4bc:      	nop

ffffff8008a8a4c0 <goodix_ts_early_resume>:
ffffff8008a8a4c0:      	stp	x29, x30, [sp, #-0x30]!
ffffff8008a8a4c4:      	stp	x22, x21, [sp, #0x10]
ffffff8008a8a4c8:      	mov	x29, sp
ffffff8008a8a4cc:      	stp	x20, x19, [sp, #0x20]
ffffff8008a8a4d0:      	adrp	x8, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a8a4d4:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a8a4d8:      	add	x0, x0, #0xe1e
ffffff8008a8a4dc:      	ldr	x19, [x8, #0xf50]
ffffff8008a8a4e0:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8a4e4:      	bl	0xffffff80088b6578 <zxw_get_touch_type>
ffffff8008a8a4e8:      	cmp	w0, #0x6
ffffff8008a8a4ec:      	b.eq	0xffffff8008a8a5f0 <goodix_ts_early_resume+0x130>
ffffff8008a8a4f0:      	mov	w0, #0xa        // =10
ffffff8008a8a4f4:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8a4f8:      	adrp	x8, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a8a4fc:      	ldr	w8, [x8, #0xf4c]
ffffff8008a8a500:      	cbnz	w8, 0xffffff8008a8a564 <goodix_ts_early_resume+0xa4>
ffffff8008a8a504:      	mov	w22, #0x1       // =1
ffffff8008a8a508:      	mov	w20, #0x5       // =5
ffffff8008a8a50c:      	mov	w21, #0x14      // =20
ffffff8008a8a510:      	ldr	w0, [x19, #0xdc]
ffffff8008a8a514:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff8008a8a518:      	mov	w1, #0x1        // =1
ffffff8008a8a51c:      	bl	0xffffff8008534490 <gpiod_direction_output_raw>
ffffff8008a8a520:      	mov	w0, w20
ffffff8008a8a524:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8a528:      	ldr	x0, [x19, #0x8]
ffffff8008a8a52c:      	bl	0xffffff8008a8a360 <gtp_i2c_test>
ffffff8008a8a530:      	sxtb	w8, w0
ffffff8008a8a534:      	cmp	w8, #0x1
ffffff8008a8a538:      	b.ge	0xffffff8008a8a5a0 <goodix_ts_early_resume+0xe0>
ffffff8008a8a53c:      	ldr	x0, [x19, #0x8]
ffffff8008a8a540:      	mov	w1, w21
ffffff8008a8a544:      	bl	0xffffff8008a88be8 <gtp_reset_guitar>
ffffff8008a8a548:      	add	w22, w22, #0x1
ffffff8008a8a54c:      	and	w8, w22, #0xff
ffffff8008a8a550:      	cmp	w8, #0xb
ffffff8008a8a554:      	b.ne	0xffffff8008a8a510 <goodix_ts_early_resume+0x50>
ffffff8008a8a558:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a8a55c:      	add	x0, x0, #0xe33
ffffff8008a8a560:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8a564:      	ldr	w8, [x19, #0x7c]
ffffff8008a8a568:      	cbz	w8, 0xffffff8008a8a5d4 <goodix_ts_early_resume+0x114>
ffffff8008a8a56c:      	mov	x0, x19
ffffff8008a8a570:      	bl	0xffffff80091f56a0 <_raw_spin_lock_irqsave>
ffffff8008a8a574:      	ldr	w8, [x19, #0x78]
ffffff8008a8a578:      	mov	x20, x0
ffffff8008a8a57c:      	cbz	w8, 0xffffff8008a8a590 <goodix_ts_early_resume+0xd0>
ffffff8008a8a580:      	ldr	x8, [x19, #0x8]
ffffff8008a8a584:      	ldr	w0, [x8, #0x318]
ffffff8008a8a588:      	bl	0xffffff80081492e8 <enable_irq>
ffffff8008a8a58c:      	str	wzr, [x19, #0x78]
ffffff8008a8a590:      	mov	x0, x19
ffffff8008a8a594:      	mov	x1, x20
ffffff8008a8a598:      	bl	0xffffff80091f57d0 <_raw_spin_unlock_irqrestore>
ffffff8008a8a59c:      	b	0xffffff8008a8a5ec <goodix_ts_early_resume+0x12c>
ffffff8008a8a5a0:      	ldr	w0, [x19, #0xdc]
ffffff8008a8a5a4:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff8008a8a5a8:      	mov	w1, wzr
ffffff8008a8a5ac:      	bl	0xffffff8008534490 <gpiod_direction_output_raw>
ffffff8008a8a5b0:      	mov	w0, #0x19       // =25
ffffff8008a8a5b4:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8a5b8:      	ldr	w0, [x19, #0xdc]
ffffff8008a8a5bc:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff8008a8a5c0:      	bl	0xffffff80085342c8 <gpiod_direction_input>
ffffff8008a8a5c4:      	mov	w0, #0xa        // =10
ffffff8008a8a5c8:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8a5cc:      	ldr	w8, [x19, #0x7c]
ffffff8008a8a5d0:      	cbnz	w8, 0xffffff8008a8a56c <goodix_ts_early_resume+0xac>
ffffff8008a8a5d4:      	mov	w1, #0xca00     // =51712
ffffff8008a8a5d8:      	add	x0, x19, #0x18
ffffff8008a8a5dc:      	movk	w1, #0x3b9a, lsl #16
ffffff8008a8a5e0:      	mov	x2, xzr
ffffff8008a8a5e4:      	mov	w3, #0x1        // =1
ffffff8008a8a5e8:      	bl	0xffffff8008163b88 <hrtimer_start_range_ns>
ffffff8008a8a5ec:      	strb	wzr, [x19, #0x88]
ffffff8008a8a5f0:      	ldp	x20, x19, [sp, #0x20]
ffffff8008a8a5f4:      	mov	w0, wzr
ffffff8008a8a5f8:      	ldp	x22, x21, [sp, #0x10]
ffffff8008a8a5fc:      	ldp	x29, x30, [sp], #0x30
ffffff8008a8a600:      	ret
ffffff8008a8a604:      	nop
