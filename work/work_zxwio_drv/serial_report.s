
vmlinux54.elf:	file format elf64-littleaarch64

Disassembly of section .kernel:

ffffff8008a88fe0 <serial_report_value>:
ffffff8008a88fe0:      	stp	x29, x30, [sp, #-0x30]!
ffffff8008a88fe4:      	stp	x22, x21, [sp, #0x10]
ffffff8008a88fe8:      	mov	x29, sp
ffffff8008a88fec:      	stp	x20, x19, [sp, #0x20]
ffffff8008a88ff0:      	mov	w20, w0
ffffff8008a88ff4:      	adrp	x22, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a88ff8:      	and	w8, w2, w1
ffffff8008a88ffc:      	cmn	w8, #0x1
ffffff8008a89000:      	b.eq	0xffffff8008a8909c <serial_report_value+0xbc>
ffffff8008a89004:      	ldr	x8, [x22, #0xf50]
ffffff8008a89008:      	cmp	w1, #0x0
ffffff8008a8900c:      	mov	w19, w2
ffffff8008a89010:      	csinc	w21, w1, wzr, ge
ffffff8008a89014:      	mov	w2, #0x2f       // =47
ffffff8008a89018:      	mov	w1, #0x3        // =3
ffffff8008a8901c:      	mov	w3, w20
ffffff8008a89020:      	ldr	x0, [x8, #0x10]
ffffff8008a89024:      	bl	0xffffff8008a79e18 <input_event>
ffffff8008a89028:      	ldr	x8, [x22, #0xf50]
ffffff8008a8902c:      	mov	w2, #0x39       // =57
ffffff8008a89030:      	mov	w1, #0x3        // =3
ffffff8008a89034:      	mov	w3, w20
ffffff8008a89038:      	ldr	x0, [x8, #0x10]
ffffff8008a8903c:      	bl	0xffffff8008a79e18 <input_event>
ffffff8008a89040:      	ldr	x8, [x22, #0xf50]
ffffff8008a89044:      	mov	w2, #0x35       // =53
ffffff8008a89048:      	mov	w1, #0x3        // =3
ffffff8008a8904c:      	mov	w3, w21
ffffff8008a89050:      	ldr	x0, [x8, #0x10]
ffffff8008a89054:      	bl	0xffffff8008a79e18 <input_event>
ffffff8008a89058:      	ldr	x8, [x22, #0xf50]
ffffff8008a8905c:      	mov	w2, #0x36       // =54
ffffff8008a89060:      	mov	w1, #0x3        // =3
ffffff8008a89064:      	mov	w3, w19
ffffff8008a89068:      	ldr	x0, [x8, #0x10]
ffffff8008a8906c:      	bl	0xffffff8008a79e18 <input_event>
ffffff8008a89070:      	ldr	x8, [x22, #0xf50]
ffffff8008a89074:      	mov	w1, #0x3        // =3
ffffff8008a89078:      	mov	w2, #0x30       // =48
ffffff8008a8907c:      	mov	w3, #0x1        // =1
ffffff8008a89080:      	ldr	x0, [x8, #0x10]
ffffff8008a89084:      	bl	0xffffff8008a79e18 <input_event>
ffffff8008a89088:      	ldr	x8, [x22, #0xf50]
ffffff8008a8908c:      	mov	w2, #0x32       // =50
ffffff8008a89090:      	mov	w1, #0x3        // =3
ffffff8008a89094:      	mov	w3, #0x1        // =1
ffffff8008a89098:      	b	0xffffff8008a890c4 <serial_report_value+0xe4>
ffffff8008a8909c:      	ldr	x8, [x22, #0xf50]
ffffff8008a890a0:      	mov	w2, #0x2f       // =47
ffffff8008a890a4:      	mov	w1, #0x3        // =3
ffffff8008a890a8:      	mov	w3, w20
ffffff8008a890ac:      	ldr	x0, [x8, #0x10]
ffffff8008a890b0:      	bl	0xffffff8008a79e18 <input_event>
ffffff8008a890b4:      	ldr	x8, [x22, #0xf50]
ffffff8008a890b8:      	mov	w2, #0x39       // =57
ffffff8008a890bc:      	mov	w3, #-0x1       // =-1
ffffff8008a890c0:      	mov	w1, #0x3        // =3
ffffff8008a890c4:      	ldr	x0, [x8, #0x10]
ffffff8008a890c8:      	bl	0xffffff8008a79e18 <input_event>
ffffff8008a890cc:      	ldr	x8, [x22, #0xf50]
ffffff8008a890d0:      	mov	w1, wzr
ffffff8008a890d4:      	mov	w2, wzr
ffffff8008a890d8:      	mov	w3, wzr
ffffff8008a890dc:      	ldr	x0, [x8, #0x10]
ffffff8008a890e0:      	bl	0xffffff8008a79e18 <input_event>
ffffff8008a890e4:      	ldp	x20, x19, [sp, #0x20]
ffffff8008a890e8:      	ldp	x22, x21, [sp, #0x10]
ffffff8008a890ec:      	ldp	x29, x30, [sp], #0x30
ffffff8008a890f0:      	ret
ffffff8008a890f4:      	nop

ffffff8008a890f8 <gtp_int_sync>:
ffffff8008a890f8:      	stp	x29, x30, [sp, #-0x20]!
ffffff8008a890fc:      	stp	x20, x19, [sp, #0x10]
ffffff8008a89100:      	mov	x29, sp
ffffff8008a89104:      	ldr	w8, [x1, #0xdc]
ffffff8008a89108:      	mov	w20, w0
ffffff8008a8910c:      	mov	x19, x1
ffffff8008a89110:      	mov	w0, w8
ffffff8008a89114:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff8008a89118:      	mov	w1, wzr
ffffff8008a8911c:      	bl	0xffffff8008534490 <gpiod_direction_output_raw>
ffffff8008a89120:      	mov	w0, w20
ffffff8008a89124:      	bl	0xffffff8008163100 <msleep>
ffffff8008a89128:      	ldr	w0, [x19, #0xdc]
ffffff8008a8912c:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff8008a89130:      	bl	0xffffff80085342c8 <gpiod_direction_input>
ffffff8008a89134:      	mov	w0, #0xa        // =10
ffffff8008a89138:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8913c:      	ldp	x20, x19, [sp, #0x10]
ffffff8008a89140:      	ldp	x29, x30, [sp], #0x20
ffffff8008a89144:      	ret

ffffff8008a89148 <gtp_send_cfg_update>:
ffffff8008a89148:      	stp	x29, x30, [sp, #-0x20]!
ffffff8008a8914c:      	str	x19, [sp, #0x10]
ffffff8008a89150:      	mov	x29, sp
ffffff8008a89154:      	ldr	x8, [x0, #0xb8]
ffffff8008a89158:      	ldrb	w9, [x8, #0x8b]
ffffff8008a8915c:      	cbnz	w9, 0xffffff8008a89168 <gtp_send_cfg_update+0x20>
ffffff8008a89160:      	ldrb	w8, [x8, #0x8d]
ffffff8008a89164:      	cbz	w8, 0xffffff8008a89178 <gtp_send_cfg_update+0x30>
ffffff8008a89168:      	mov	w0, wzr
ffffff8008a8916c:      	ldr	x19, [sp, #0x10]
ffffff8008a89170:      	ldp	x29, x30, [sp], #0x20
ffffff8008a89174:      	ret
ffffff8008a89178:      	adrp	x1, 0xffffff800a11e000 <input_ida>
ffffff8008a8917c:      	mov	w2, #0xf2       // =242
ffffff8008a89180:      	add	x1, x1, #0xdce
ffffff8008a89184:      	mov	x19, x0
ffffff8008a89188:      	bl	0xffffff8008a88cb8 <gtp_i2c_write>
ffffff8008a8918c:      	cmp	w0, #0x0
ffffff8008a89190:      	b.gt	0xffffff8008a8916c <gtp_send_cfg_update+0x24>
ffffff8008a89194:      	adrp	x1, 0xffffff800a11e000 <input_ida>
ffffff8008a89198:      	mov	w2, #0xf2       // =242
ffffff8008a8919c:      	add	x1, x1, #0xdce
ffffff8008a891a0:      	mov	x0, x19
ffffff8008a891a4:      	bl	0xffffff8008a88cb8 <gtp_i2c_write>
ffffff8008a891a8:      	cmp	w0, #0x1
ffffff8008a891ac:      	b.ge	0xffffff8008a8916c <gtp_send_cfg_update+0x24>
ffffff8008a891b0:      	adrp	x1, 0xffffff800a11e000 <input_ida>
ffffff8008a891b4:      	mov	w2, #0xf2       // =242
ffffff8008a891b8:      	add	x1, x1, #0xdce
ffffff8008a891bc:      	mov	x0, x19
ffffff8008a891c0:      	bl	0xffffff8008a88cb8 <gtp_i2c_write>
ffffff8008a891c4:      	cmp	w0, #0x0
ffffff8008a891c8:      	b.gt	0xffffff8008a8916c <gtp_send_cfg_update+0x24>
ffffff8008a891cc:      	adrp	x1, 0xffffff800a11e000 <input_ida>
ffffff8008a891d0:      	mov	w2, #0xf2       // =242
ffffff8008a891d4:      	add	x1, x1, #0xdce
ffffff8008a891d8:      	mov	x0, x19
ffffff8008a891dc:      	bl	0xffffff8008a88cb8 <gtp_i2c_write>
ffffff8008a891e0:      	cmp	w0, #0x0
ffffff8008a891e4:      	b.gt	0xffffff8008a8916c <gtp_send_cfg_update+0x24>
ffffff8008a891e8:      	adrp	x1, 0xffffff800a11e000 <input_ida>
ffffff8008a891ec:      	mov	w2, #0xf2       // =242
ffffff8008a891f0:      	add	x1, x1, #0xdce
ffffff8008a891f4:      	mov	x0, x19
ffffff8008a891f8:      	bl	0xffffff8008a88cb8 <gtp_i2c_write>
ffffff8008a891fc:      	b	0xffffff8008a8916c <gtp_send_cfg_update+0x24>
