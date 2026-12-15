
vmlinux54.elf:	file format elf64-littleaarch64

Disassembly of section .kernel:

ffffff8008a89e80 <gtp_request_input_dev>:
ffffff8008a89e80:      	stp	x29, x30, [sp, #-0x20]!
ffffff8008a89e84:      	stp	x20, x19, [sp, #0x10]
ffffff8008a89e88:      	mov	x29, sp
ffffff8008a89e8c:      	add	x0, x0, #0x20
ffffff8008a89e90:      	mov	x19, x1
ffffff8008a89e94:      	bl	0xffffff8008a7b370 <devm_input_allocate_device>
ffffff8008a89e98:      	str	x0, [x19, #0x10]
ffffff8008a89e9c:      	cbz	x0, 0xffffff8008a89fe8 <gtp_request_input_dev+0x168>
ffffff8008a89ea0:      	mov	w8, #0xb        // =11
ffffff8008a89ea4:      	mov	w1, #0x10       // =16
ffffff8008a89ea8:      	mov	w2, wzr
ffffff8008a89eac:      	str	x8, [x0, #0x28]
ffffff8008a89eb0:      	ldr	x0, [x19, #0x10]
ffffff8008a89eb4:      	bl	0xffffff8008a7e6f0 <input_mt_init_slots>
ffffff8008a89eb8:      	ldr	x8, [x19, #0x10]
ffffff8008a89ebc:      	mov	w1, #0x35       // =53
ffffff8008a89ec0:      	mov	w2, wzr
ffffff8008a89ec4:      	mov	w4, wzr
ffffff8008a89ec8:      	mov	w5, wzr
ffffff8008a89ecc:      	ldr	x9, [x8, #0x20]
ffffff8008a89ed0:      	orr	x9, x9, #0x2
ffffff8008a89ed4:      	str	x9, [x8, #0x20]
ffffff8008a89ed8:      	ldr	x0, [x19, #0x10]
ffffff8008a89edc:      	ldrh	w3, [x19, #0x80]
ffffff8008a89ee0:      	bl	0xffffff8008a7a520 <input_set_abs_params>
ffffff8008a89ee4:      	ldr	x0, [x19, #0x10]
ffffff8008a89ee8:      	mov	w1, #0x36       // =54
ffffff8008a89eec:      	ldrh	w3, [x19, #0x82]
ffffff8008a89ef0:      	mov	w2, wzr
ffffff8008a89ef4:      	mov	w4, wzr
ffffff8008a89ef8:      	mov	w5, wzr
ffffff8008a89efc:      	bl	0xffffff8008a7a520 <input_set_abs_params>
ffffff8008a89f00:      	ldr	x0, [x19, #0x10]
ffffff8008a89f04:      	mov	w1, #0x32       // =50
ffffff8008a89f08:      	mov	w2, wzr
ffffff8008a89f0c:      	mov	w3, #0xff       // =255
ffffff8008a89f10:      	mov	w4, wzr
ffffff8008a89f14:      	mov	w5, wzr
ffffff8008a89f18:      	bl	0xffffff8008a7a520 <input_set_abs_params>
ffffff8008a89f1c:      	ldr	x0, [x19, #0x10]
ffffff8008a89f20:      	mov	w1, #0x30       // =48
ffffff8008a89f24:      	mov	w2, wzr
ffffff8008a89f28:      	mov	w3, #0xff       // =255
ffffff8008a89f2c:      	mov	w4, wzr
ffffff8008a89f30:      	mov	w5, wzr
ffffff8008a89f34:      	bl	0xffffff8008a7a520 <input_set_abs_params>
ffffff8008a89f38:      	ldr	x0, [x19, #0x10]
ffffff8008a89f3c:      	mov	w1, #0x39       // =57
ffffff8008a89f40:      	mov	w2, wzr
ffffff8008a89f44:      	mov	w3, #0xff       // =255
ffffff8008a89f48:      	mov	w4, wzr
ffffff8008a89f4c:      	mov	w5, wzr
ffffff8008a89f50:      	bl	0xffffff8008a7a520 <input_set_abs_params>
ffffff8008a89f54:      	ldr	x0, [x19, #0x10]
ffffff8008a89f58:      	mov	w1, #0x34       // =52
ffffff8008a89f5c:      	mov	w2, wzr
ffffff8008a89f60:      	mov	w3, #0x1        // =1
ffffff8008a89f64:      	mov	w4, wzr
ffffff8008a89f68:      	mov	w5, wzr
ffffff8008a89f6c:      	bl	0xffffff8008a7a520 <input_set_abs_params>
ffffff8008a89f70:      	bl	0xffffff80088b5c58 <zxw_get_touch_dev_name>
ffffff8008a89f74:      	ldr	x8, [x19, #0x10]
ffffff8008a89f78:      	adrp	x9, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a89f7c:      	add	x9, x9, #0xde4
ffffff8008a89f80:      	str	x0, [x8]
ffffff8008a89f84:      	ldr	x8, [x19, #0x10]
ffffff8008a89f88:      	str	x9, [x8, #0x8]
ffffff8008a89f8c:      	mov	w9, #0x18       // =24
ffffff8008a89f90:      	ldr	x8, [x19, #0x10]
ffffff8008a89f94:      	strh	w9, [x8, #0x18]
ffffff8008a89f98:      	mov	w9, #0xdead     // =57005
ffffff8008a89f9c:      	ldr	x8, [x19, #0x10]
ffffff8008a89fa0:      	strh	w9, [x8, #0x1a]
ffffff8008a89fa4:      	mov	w9, #0xbeef     // =48879
ffffff8008a89fa8:      	ldr	x8, [x19, #0x10]
ffffff8008a89fac:      	strh	w9, [x8, #0x1c]
ffffff8008a89fb0:      	mov	w9, #0x28bb     // =10427
ffffff8008a89fb4:      	ldr	x8, [x19, #0x10]
ffffff8008a89fb8:      	strh	w9, [x8, #0x1e]
ffffff8008a89fbc:      	ldr	x0, [x19, #0x10]
ffffff8008a89fc0:      	bl	0xffffff8008a7b820 <input_register_device>
ffffff8008a89fc4:      	tst	w0, #0xff
ffffff8008a89fc8:      	b.eq	0xffffff8008a89ffc <gtp_request_input_dev+0x17c>
ffffff8008a89fcc:      	ldr	x8, [x19, #0x10]
ffffff8008a89fd0:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a89fd4:      	add	x0, x0, #0xded
ffffff8008a89fd8:      	ldr	x1, [x8]
ffffff8008a89fdc:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a89fe0:      	mov	w0, #0xed       // =237
ffffff8008a89fe4:      	b	0xffffff8008a8a054 <gtp_request_input_dev+0x1d4>
ffffff8008a89fe8:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a89fec:      	add	x0, x0, #0xdb2
ffffff8008a89ff0:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a89ff4:      	mov	w0, #0xf4       // =244
ffffff8008a89ff8:      	b	0xffffff8008a8a054 <gtp_request_input_dev+0x1d4>
ffffff8008a89ffc:      	add	x20, x19, #0x90
ffffff8008a8a000:      	adrp	x8, 0xffffff8008a8a000 <gtp_request_input_dev+0x180>
ffffff8008a8a004:      	adrp	x9, 0xffffff8008a8a000 <gtp_request_input_dev+0x180>
ffffff8008a8a008:      	add	x8, x8, #0x4c0
ffffff8008a8a00c:      	add	x9, x9, #0x608
ffffff8008a8a010:      	mov	x0, x20
ffffff8008a8a014:      	mov	w1, wzr
ffffff8008a8a018:      	mov	w2, #0x18       // =24
ffffff8008a8a01c:      	stp	x9, x8, [x19, #0xa8]
ffffff8008a8a020:      	bl	0xffffff80091d4d00 <memset>
ffffff8008a8a024:      	adrp	x8, 0xffffff8008a8a000 <gtp_request_input_dev+0x180>
ffffff8008a8a028:      	adrp	x1, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a8a02c:      	adrp	x2, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a8a030:      	add	x0, x19, #0xb8
ffffff8008a8a034:      	add	x8, x8, #0x7e8
ffffff8008a8a038:      	add	x1, x1, #0xece
ffffff8008a8a03c:      	add	x2, x2, #0xf70
ffffff8008a8a040:      	str	x8, [x19, #0x90]
ffffff8008a8a044:      	bl	0xffffff800813b300 <__mutex_init>
ffffff8008a8a048:      	mov	x0, x20
ffffff8008a8a04c:      	bl	0xffffff80087d0518 <msm_drm_register_client>
ffffff8008a8a050:      	mov	w0, wzr
ffffff8008a8a054:      	ldp	x20, x19, [sp, #0x10]
ffffff8008a8a058:      	ldp	x29, x30, [sp], #0x20
ffffff8008a8a05c:      	ret
