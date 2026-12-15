
vmlinux54.elf:	file format elf64-littleaarch64

Disassembly of section .kernel:

ffffff80088b57e0 <reset_camera2>:
ffffff80088b57e0:      	stp	x29, x30, [sp, #-0x20]!
ffffff80088b57e4:      	stp	x20, x19, [sp, #0x10]
ffffff80088b57e8:      	mov	x29, sp
ffffff80088b57ec:      	adrp	x20, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b57f0:      	ldr	w0, [x20, #0xd8]
ffffff80088b57f4:      	cmp	w0, #0x1
ffffff80088b57f8:      	b.lt	0xffffff80088b582c <reset_camera2+0x4c>
ffffff80088b57fc:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b5800:      	mov	w1, wzr
ffffff80088b5804:      	bl	0xffffff8008535c30 <gpiod_set_raw_value_cansleep>
ffffff80088b5808:      	mov	w19, #0x64      // =100
ffffff80088b580c:      	mov	w0, w19
ffffff80088b5810:      	bl	0xffffff8008163100 <msleep>
ffffff80088b5814:      	ldr	w0, [x20, #0xd8]
ffffff80088b5818:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b581c:      	mov	w1, #0x1        // =1
ffffff80088b5820:      	bl	0xffffff8008535c30 <gpiod_set_raw_value_cansleep>
ffffff80088b5824:      	mov	w0, w19
ffffff80088b5828:      	bl	0xffffff8008163100 <msleep>
ffffff80088b582c:      	ldp	x20, x19, [sp, #0x10]
ffffff80088b5830:      	ldp	x29, x30, [sp], #0x20
ffffff80088b5834:      	ret

ffffff80088b5838 <set_usb_hub_switch>:
ffffff80088b5838:      	stp	x29, x30, [sp, #-0x20]!
ffffff80088b583c:      	stp	x20, x19, [sp, #0x10]
ffffff80088b5840:      	mov	x29, sp
ffffff80088b5844:      	adrp	x20, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b5848:      	mov	w19, w0
ffffff80088b584c:      	adrp	x0, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b5850:      	mov	w2, w19
ffffff80088b5854:      	add	x0, x0, #0xd74
ffffff80088b5858:      	ldr	w1, [x20, #0xe8]
ffffff80088b585c:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b5860:      	ldr	w0, [x20, #0xe8]
ffffff80088b5864:      	cmp	w0, #0x1
ffffff80088b5868:      	b.lt	0xffffff80088b5878 <set_usb_hub_switch+0x40>
ffffff80088b586c:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b5870:      	mov	w1, w19
ffffff80088b5874:      	bl	0xffffff8008535c30 <gpiod_set_raw_value_cansleep>
ffffff80088b5878:      	ldp	x20, x19, [sp, #0x10]
ffffff80088b587c:      	ldp	x29, x30, [sp], #0x20
ffffff80088b5880:      	ret
ffffff80088b5884:      	nop

ffffff80088b5888 <set_wakeup_state>:
ffffff80088b5888:      	stp	x29, x30, [sp, #-0x20]!
ffffff80088b588c:      	str	x19, [sp, #0x10]
ffffff80088b5890:      	mov	x29, sp
ffffff80088b5894:      	adrp	x8, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b5898:      	ldr	w8, [x8, #0xec]
ffffff80088b589c:      	cmp	w8, #0x1
ffffff80088b58a0:      	b.lt	0xffffff80088b58b8 <set_wakeup_state+0x30>
ffffff80088b58a4:      	mov	w19, w0
ffffff80088b58a8:      	mov	w0, w8
ffffff80088b58ac:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b58b0:      	mov	w1, w19
ffffff80088b58b4:      	bl	0xffffff8008535c30 <gpiod_set_raw_value_cansleep>
ffffff80088b58b8:      	ldr	x19, [sp, #0x10]
ffffff80088b58bc:      	ldp	x29, x30, [sp], #0x20
ffffff80088b58c0:      	ret
ffffff80088b58c4:      	nop

ffffff80088b58c8 <setTouchKeyData>:
ffffff80088b58c8:      	stp	x29, x30, [sp, #-0x10]!
ffffff80088b58cc:      	mov	x29, sp
ffffff80088b58d0:      	adrp	x9, 0xffffff800a2b5000 <hash_table+0x14a0>
ffffff80088b58d4:      	mov	w3, w2
ffffff80088b58d8:      	mov	w8, w0
ffffff80088b58dc:      	mov	w2, w1
ffffff80088b58e0:      	ldr	w10, [x9, #0xc98]
ffffff80088b58e4:      	cbnz	w0, 0xffffff80088b58f4 <setTouchKeyData+0x2c>
ffffff80088b58e8:      	tbz	w10, #0x1f, 0xffffff80088b58f4 <setTouchKeyData+0x2c>
ffffff80088b58ec:      	ldp	x29, x30, [sp], #0x10
ffffff80088b58f0:      	ret
ffffff80088b58f4:      	adrp	x11, 0xffffff800a2b5000 <hash_table+0x14a0>
ffffff80088b58f8:      	orr	w10, w10, #0x80000000
ffffff80088b58fc:      	orr	w12, w3, w2, lsl #16
ffffff80088b5900:      	cmp	w8, #0x0
ffffff80088b5904:      	csel	w4, w10, w12, eq
ffffff80088b5908:      	ldr	w11, [x11, #0xc88]
ffffff80088b590c:      	str	w4, [x9, #0xc98]
ffffff80088b5910:      	cmp	w11, #0x8
ffffff80088b5914:      	b.ne	0xffffff80088b5928 <setTouchKeyData+0x60>
ffffff80088b5918:      	adrp	x0, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b591c:      	mov	w1, w8
ffffff80088b5920:      	add	x0, x0, #0xdaa
ffffff80088b5924:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b5928:      	adrp	x0, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b592c:      	adrp	x8, 0xffffff800a2b5000 <hash_table+0x14a0>
ffffff80088b5930:      	mov	w9, #0x1        // =1
ffffff80088b5934:      	add	x0, x0, #0xf8
ffffff80088b5938:      	mov	w1, #0x1        // =1
ffffff80088b593c:      	mov	w2, #0x1        // =1
ffffff80088b5940:      	str	w9, [x8, #0xc94]
ffffff80088b5944:      	bl	0xffffff8008123cc0 <__wake_up_sync>
ffffff80088b5948:      	ldp	x29, x30, [sp], #0x10
ffffff80088b594c:      	ret

ffffff80088b5950 <zxw_io_report_event>:
ffffff80088b5950:      	sub	sp, sp, #0x50
ffffff80088b5954:      	stp	x29, x30, [sp, #0x20]
ffffff80088b5958:      	add	x29, sp, #0x20
ffffff80088b595c:      	str	x21, [sp, #0x30]
ffffff80088b5960:      	stp	x20, x19, [sp, #0x40]
ffffff80088b5964:      	adrp	x8, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff80088b5968:      	mov	w19, #0xc0      // =192
ffffff80088b596c:      	mov	x3, x1
ffffff80088b5970:      	movk	w19, #0x140, lsl #16
ffffff80088b5974:      	adrp	x1, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b5978:      	mov	x2, x0
ffffff80088b597c:      	ldr	x8, [x8, #0xf08]
ffffff80088b5980:      	add	x1, x1, #0xdcd
ffffff80088b5984:      	mov	w0, w19
ffffff80088b5988:      	stur	x8, [x29, #-0x8]
ffffff80088b598c:      	bl	0xffffff80084eca08 <kasprintf>
ffffff80088b5990:      	adrp	x21, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b5994:      	mov	x20, x0
ffffff80088b5998:      	add	x21, x21, #0x110
ffffff80088b599c:      	mov	w1, w19
ffffff80088b59a0:      	stp	x20, xzr, [sp, #0x8]
ffffff80088b59a4:      	ldr	x8, [x21, #0x30]
ffffff80088b59a8:      	add	x0, x8, #0x10
ffffff80088b59ac:      	bl	0xffffff80091dc230 <kobject_get_path>
ffffff80088b59b0:      	mov	x2, x0
ffffff80088b59b4:      	adrp	x0, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b59b8:      	add	x0, x0, #0xdde
ffffff80088b59bc:      	mov	x1, x20
ffffff80088b59c0:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b59c4:      	ldr	x8, [x21, #0x30]
ffffff80088b59c8:      	add	x2, sp, #0x8
ffffff80088b59cc:      	mov	w1, #0x2        // =2
ffffff80088b59d0:      	add	x0, x8, #0x10
ffffff80088b59d4:      	bl	0xffffff80091ddde0 <kobject_uevent_env>
ffffff80088b59d8:      	adrp	x9, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff80088b59dc:      	ldur	x8, [x29, #-0x8]
ffffff80088b59e0:      	ldr	x9, [x9, #0xf08]
ffffff80088b59e4:      	cmp	x9, x8
ffffff80088b59e8:      	b.ne	0xffffff80088b5a00 <zxw_io_report_event+0xb0>
ffffff80088b59ec:      	ldp	x20, x19, [sp, #0x40]
ffffff80088b59f0:      	ldr	x21, [sp, #0x30]
ffffff80088b59f4:      	ldp	x29, x30, [sp, #0x20]
ffffff80088b59f8:      	add	sp, sp, #0x50
ffffff80088b59fc:      	ret
ffffff80088b5a00:      	bl	0xffffff80080bd628 <__stack_chk_fail>
ffffff80088b5a04:      	nop

ffffff80088b5a08 <GetIniKeyString>:
ffffff80088b5a08:      	stp	x29, x30, [sp, #-0x60]!
ffffff80088b5a0c:      	stp	x28, x27, [sp, #0x10]
ffffff80088b5a10:      	mov	x29, sp
ffffff80088b5a14:      	stp	x26, x25, [sp, #0x20]
ffffff80088b5a18:      	stp	x24, x23, [sp, #0x30]
ffffff80088b5a1c:      	stp	x22, x21, [sp, #0x40]
ffffff80088b5a20:      	stp	x20, x19, [sp, #0x50]
ffffff80088b5a24:      	mov	x22, x0
ffffff80088b5a28:      	mov	x0, x2
ffffff80088b5a2c:      	mov	x20, x2
ffffff80088b5a30:      	mov	x21, x1
ffffff80088b5a34:      	bl	0xffffff80091d5040 <strlen>
ffffff80088b5a38:      	cmp	w0, #0x1
ffffff80088b5a3c:      	b.lt	0xffffff80088b5b4c <GetIniKeyString+0x144>
ffffff80088b5a40:      	adrp	x23, 0xffffff800a2b5000 <hash_table+0x14a0>
ffffff80088b5a44:      	adrp	x25, 0xffffff800a2b6000 <szLine+0x358>
ffffff80088b5a48:      	mov	w8, wzr
ffffff80088b5a4c:      	mov	w19, wzr
ffffff80088b5a50:      	mov	x26, xzr
ffffff80088b5a54:      	and	x27, x0, #0xffffffff
ffffff80088b5a58:      	add	x23, x23, #0xca8
ffffff80088b5a5c:      	mov	w24, #0x3d      // =61
ffffff80088b5a60:      	add	x25, x25, #0xca8
ffffff80088b5a64:      	b	0xffffff80088b5a78 <GetIniKeyString+0x70>
ffffff80088b5a68:      	add	w8, w8, #0x1
ffffff80088b5a6c:      	add	x26, x26, #0x1
ffffff80088b5a70:      	cmp	x26, x27
ffffff80088b5a74:      	b.eq	0xffffff80088b5b4c <GetIniKeyString+0x144>
ffffff80088b5a78:      	ldrb	w9, [x20], #0x1
ffffff80088b5a7c:      	cbz	w9, 0xffffff80088b5b4c <GetIniKeyString+0x144>
ffffff80088b5a80:      	cmp	w8, #0xfff
ffffff80088b5a84:      	b.gt	0xffffff80088b5b4c <GetIniKeyString+0x144>
ffffff80088b5a88:      	sxtw	x10, w8
ffffff80088b5a8c:      	cmp	w9, #0x40
ffffff80088b5a90:      	strb	w9, [x23, x10]
ffffff80088b5a94:      	b.ne	0xffffff80088b5a68 <GetIniKeyString+0x60>
ffffff80088b5a98:      	mov	x0, x23
ffffff80088b5a9c:      	mov	w1, w24
ffffff80088b5aa0:      	strb	wzr, [x23, x10]
ffffff80088b5aa4:      	bl	0xffffff80091d4ec8 <strchr>
ffffff80088b5aa8:      	cmp	w19, #0x1
ffffff80088b5aac:      	b.ne	0xffffff80088b5af8 <GetIniKeyString+0xf0>
ffffff80088b5ab0:      	mov	x28, x0
ffffff80088b5ab4:      	cbz	x0, 0xffffff80088b5af8 <GetIniKeyString+0xf0>
ffffff80088b5ab8:      	mov	x0, x23
ffffff80088b5abc:      	mov	x1, x21
ffffff80088b5ac0:      	bl	0xffffff80091e5838 <strstr>
ffffff80088b5ac4:      	cbz	x0, 0xffffff80088b5aec <GetIniKeyString+0xe4>
ffffff80088b5ac8:      	adrp	x8, 0xffffff800a2b5000 <hash_table+0x14a0>
ffffff80088b5acc:      	ldrb	w8, [x8, #0xca8]
ffffff80088b5ad0:      	cmp	w8, #0x23
ffffff80088b5ad4:      	b.eq	0xffffff80088b5aec <GetIniKeyString+0xe4>
ffffff80088b5ad8:      	cmp	w8, #0x2f
ffffff80088b5adc:      	b.ne	0xffffff80088b5b74 <GetIniKeyString+0x16c>
ffffff80088b5ae0:      	ldrb	w8, [x23, #0x1]
ffffff80088b5ae4:      	cmp	w8, #0x2f
ffffff80088b5ae8:      	b.ne	0xffffff80088b5b74 <GetIniKeyString+0x16c>
ffffff80088b5aec:      	mov	w8, wzr
ffffff80088b5af0:      	mov	w19, #0x1       // =1
ffffff80088b5af4:      	b	0xffffff80088b5a6c <GetIniKeyString+0x64>
ffffff80088b5af8:      	adrp	x1, 0xffffff800991f000 <ext4_type_by_mode+0x137d8>
ffffff80088b5afc:      	mov	x0, x25
ffffff80088b5b00:      	add	x1, x1, #0x99
ffffff80088b5b04:      	bl	0xffffff80091e50f0 <strcpy>
ffffff80088b5b08:      	mov	x0, x25
ffffff80088b5b0c:      	mov	x1, x22
ffffff80088b5b10:      	bl	0xffffff80091e5288 <strcat>
ffffff80088b5b14:      	adrp	x1, 0xffffff8009ada000 <calipso_genopt.padding+0x56ce>
ffffff80088b5b18:      	mov	x0, x25
ffffff80088b5b1c:      	add	x1, x1, #0x6a9
ffffff80088b5b20:      	bl	0xffffff80091e5288 <strcat>
ffffff80088b5b24:      	mov	x0, x25
ffffff80088b5b28:      	bl	0xffffff80091d5040 <strlen>
ffffff80088b5b2c:      	mov	x2, x0
ffffff80088b5b30:      	mov	x0, x25
ffffff80088b5b34:      	mov	x1, x23
ffffff80088b5b38:      	bl	0xffffff80091d50c4 <strncmp>
ffffff80088b5b3c:      	cmp	w0, #0x0
ffffff80088b5b40:      	mov	w8, wzr
ffffff80088b5b44:      	csinc	w19, w19, wzr, ne
ffffff80088b5b48:      	b	0xffffff80088b5a6c <GetIniKeyString+0x64>
ffffff80088b5b4c:      	adrp	x19, 0xffffff8009ad6000 <calipso_genopt.padding+0x16ce>
ffffff80088b5b50:      	add	x19, x19, #0x769
ffffff80088b5b54:      	mov	x0, x19
ffffff80088b5b58:      	ldp	x20, x19, [sp, #0x50]
ffffff80088b5b5c:      	ldp	x22, x21, [sp, #0x40]
ffffff80088b5b60:      	ldp	x24, x23, [sp, #0x30]
ffffff80088b5b64:      	ldp	x26, x25, [sp, #0x20]
ffffff80088b5b68:      	ldp	x28, x27, [sp, #0x10]
ffffff80088b5b6c:      	ldp	x29, x30, [sp], #0x60
ffffff80088b5b70:      	ret
ffffff80088b5b74:      	adrp	x19, 0xffffff800a2b6000 <szLine+0x358>
ffffff80088b5b78:      	add	x1, x28, #0x1
ffffff80088b5b7c:      	add	x19, x19, #0xca8
ffffff80088b5b80:      	mov	x0, x19
ffffff80088b5b84:      	bl	0xffffff80091e50f0 <strcpy>
ffffff80088b5b88:      	b	0xffffff80088b5b54 <GetIniKeyString+0x14c>
ffffff80088b5b8c:      	nop

ffffff80088b5b90 <GetIniKeyInt>:
ffffff80088b5b90:      	stp	x29, x30, [sp, #-0x30]!
ffffff80088b5b94:      	str	x21, [sp, #0x10]
ffffff80088b5b98:      	mov	x29, sp
ffffff80088b5b9c:      	stp	x20, x19, [sp, #0x20]
ffffff80088b5ba0:      	adrp	x2, 0xffffff800a2b7000 <tmpstr+0x358>
ffffff80088b5ba4:      	add	x2, x2, #0xca8
ffffff80088b5ba8:      	bl	0xffffff80088b5a08 <GetIniKeyString>
ffffff80088b5bac:      	adrp	x20, 0xffffff8009674000 <netlbl_unlabel_genl_ops+0x90>
ffffff80088b5bb0:      	sub	x21, x0, #0x2
ffffff80088b5bb4:      	add	x20, x20, #0x820
ffffff80088b5bb8:      	ldrb	w8, [x21, #0x2]
ffffff80088b5bbc:      	add	x21, x21, #0x1
ffffff80088b5bc0:      	ldrb	w9, [x20, x8]
ffffff80088b5bc4:      	tbnz	w9, #0x5, 0xffffff80088b5bb8 <GetIniKeyInt+0x28>
ffffff80088b5bc8:      	add	x19, x21, #0x1
ffffff80088b5bcc:      	cbz	w8, 0xffffff80088b5c14 <GetIniKeyInt+0x84>
ffffff80088b5bd0:      	mov	w2, #0xa        // =10
ffffff80088b5bd4:      	cmp	w8, #0x2b
ffffff80088b5bd8:      	b.eq	0xffffff80088b5c18 <GetIniKeyInt+0x88>
ffffff80088b5bdc:      	cmp	w8, #0x2d
ffffff80088b5be0:      	b.eq	0xffffff80088b5c18 <GetIniKeyInt+0x88>
ffffff80088b5be4:      	mov	x0, x19
ffffff80088b5be8:      	bl	0xffffff80091d5040 <strlen>
ffffff80088b5bec:      	ldrb	w8, [x21, x0]
ffffff80088b5bf0:      	ldrb	w9, [x20, x8]
ffffff80088b5bf4:      	add	w10, w8, #0x20
ffffff80088b5bf8:      	tst	w9, #0x1
ffffff80088b5bfc:      	csel	w8, w8, w10, eq
ffffff80088b5c00:      	and	w8, w8, #0xff
ffffff80088b5c04:      	cmp	w8, #0x68
ffffff80088b5c08:      	cset	w8, eq
ffffff80088b5c0c:      	lsl	w2, w8, #4
ffffff80088b5c10:      	b	0xffffff80088b5c18 <GetIniKeyInt+0x88>
ffffff80088b5c14:      	mov	w2, wzr
ffffff80088b5c18:      	mov	x0, x19
ffffff80088b5c1c:      	mov	x1, xzr
ffffff80088b5c20:      	bl	0xffffff80091e5d00 <simple_strtol>
ffffff80088b5c24:      	ldp	x20, x19, [sp, #0x20]
ffffff80088b5c28:      	ldr	x21, [sp, #0x10]
ffffff80088b5c2c:      	ldp	x29, x30, [sp], #0x30
ffffff80088b5c30:      	ret
ffffff80088b5c34:      	nop

ffffff80088b5c38 <GetIniStringbyKey>:
ffffff80088b5c38:      	stp	x29, x30, [sp, #-0x10]!
ffffff80088b5c3c:      	mov	x29, sp
ffffff80088b5c40:      	adrp	x2, 0xffffff800a2b7000 <tmpstr+0x358>
ffffff80088b5c44:      	add	x2, x2, #0xca8
ffffff80088b5c48:      	bl	0xffffff80088b5a08 <GetIniKeyString>
ffffff80088b5c4c:      	ldp	x29, x30, [sp], #0x10
ffffff80088b5c50:      	ret
ffffff80088b5c54:      	nop

ffffff80088b5c58 <zxw_get_touch_dev_name>:
ffffff80088b5c58:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b5c5c:      	add	x0, x0, #0x50d
ffffff80088b5c60:      	ret
ffffff80088b5c64:      	nop

ffffff80088b5c68 <zxw_get_touch_initialized>:
ffffff80088b5c68:      	stp	x29, x30, [sp, #-0x30]!
ffffff80088b5c6c:      	stp	x22, x21, [sp, #0x10]
ffffff80088b5c70:      	mov	x29, sp
ffffff80088b5c74:      	stp	x20, x19, [sp, #0x20]
ffffff80088b5c78:      	adrp	x20, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b5c7c:      	ldr	w0, [x20, #0x160]
ffffff80088b5c80:      	cmn	w0, #0x8
ffffff80088b5c84:      	b.ne	0xffffff80088b5db8 <zxw_get_touch_initialized+0x150>
ffffff80088b5c88:      	adrp	x0, 0xffffff8009997000 <vm_pre_emphasis+0x2183b>
ffffff80088b5c8c:      	adrp	x1, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b5c90:      	adrp	x2, 0xffffff800a2b7000 <tmpstr+0x358>
ffffff80088b5c94:      	add	x0, x0, #0x1bf
ffffff80088b5c98:      	add	x1, x1, #0xded
ffffff80088b5c9c:      	add	x2, x2, #0xca8
ffffff80088b5ca0:      	bl	0xffffff80088b5a08 <GetIniKeyString>
ffffff80088b5ca4:      	adrp	x21, 0xffffff8009674000 <netlbl_unlabel_genl_ops+0x90>
ffffff80088b5ca8:      	sub	x22, x0, #0x2
ffffff80088b5cac:      	add	x21, x21, #0x820
ffffff80088b5cb0:      	ldrb	w8, [x22, #0x2]
ffffff80088b5cb4:      	add	x22, x22, #0x1
ffffff80088b5cb8:      	ldrb	w9, [x21, x8]
ffffff80088b5cbc:      	tbnz	w9, #0x5, 0xffffff80088b5cb0 <zxw_get_touch_initialized+0x48>
ffffff80088b5cc0:      	add	x19, x22, #0x1
ffffff80088b5cc4:      	cbz	w8, 0xffffff80088b5d0c <zxw_get_touch_initialized+0xa4>
ffffff80088b5cc8:      	mov	w2, #0xa        // =10
ffffff80088b5ccc:      	cmp	w8, #0x2b
ffffff80088b5cd0:      	b.eq	0xffffff80088b5d10 <zxw_get_touch_initialized+0xa8>
ffffff80088b5cd4:      	cmp	w8, #0x2d
ffffff80088b5cd8:      	b.eq	0xffffff80088b5d10 <zxw_get_touch_initialized+0xa8>
ffffff80088b5cdc:      	mov	x0, x19
ffffff80088b5ce0:      	bl	0xffffff80091d5040 <strlen>
ffffff80088b5ce4:      	ldrb	w8, [x22, x0]
ffffff80088b5ce8:      	ldrb	w9, [x21, x8]
ffffff80088b5cec:      	add	w10, w8, #0x20
ffffff80088b5cf0:      	tst	w9, #0x1
ffffff80088b5cf4:      	csel	w8, w8, w10, eq
ffffff80088b5cf8:      	and	w8, w8, #0xff
ffffff80088b5cfc:      	cmp	w8, #0x68
ffffff80088b5d00:      	cset	w8, eq
ffffff80088b5d04:      	lsl	w2, w8, #4
ffffff80088b5d08:      	b	0xffffff80088b5d10 <zxw_get_touch_initialized+0xa8>
ffffff80088b5d0c:      	mov	w2, wzr
ffffff80088b5d10:      	mov	x0, x19
ffffff80088b5d14:      	mov	x1, xzr
ffffff80088b5d18:      	bl	0xffffff80091e5d00 <simple_strtol>
ffffff80088b5d1c:      	cbnz	w0, 0xffffff80088b5db0 <zxw_get_touch_initialized+0x148>
ffffff80088b5d20:      	adrp	x0, 0xffffff8009997000 <vm_pre_emphasis+0x2183b>
ffffff80088b5d24:      	adrp	x1, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b5d28:      	adrp	x2, 0xffffff800a2b7000 <tmpstr+0x358>
ffffff80088b5d2c:      	add	x0, x0, #0x1bf
ffffff80088b5d30:      	add	x1, x1, #0xdf7
ffffff80088b5d34:      	add	x2, x2, #0xca8
ffffff80088b5d38:      	bl	0xffffff80088b5a08 <GetIniKeyString>
ffffff80088b5d3c:      	sub	x22, x0, #0x2
ffffff80088b5d40:      	ldrb	w8, [x22, #0x2]
ffffff80088b5d44:      	add	x22, x22, #0x1
ffffff80088b5d48:      	ldrb	w9, [x21, x8]
ffffff80088b5d4c:      	tbnz	w9, #0x5, 0xffffff80088b5d40 <zxw_get_touch_initialized+0xd8>
ffffff80088b5d50:      	add	x19, x22, #0x1
ffffff80088b5d54:      	cbz	w8, 0xffffff80088b5d9c <zxw_get_touch_initialized+0x134>
ffffff80088b5d58:      	mov	w2, #0xa        // =10
ffffff80088b5d5c:      	cmp	w8, #0x2b
ffffff80088b5d60:      	b.eq	0xffffff80088b5da0 <zxw_get_touch_initialized+0x138>
ffffff80088b5d64:      	cmp	w8, #0x2d
ffffff80088b5d68:      	b.eq	0xffffff80088b5da0 <zxw_get_touch_initialized+0x138>
ffffff80088b5d6c:      	mov	x0, x19
ffffff80088b5d70:      	bl	0xffffff80091d5040 <strlen>
ffffff80088b5d74:      	ldrb	w8, [x22, x0]
ffffff80088b5d78:      	ldrb	w9, [x21, x8]
ffffff80088b5d7c:      	add	w10, w8, #0x20
ffffff80088b5d80:      	tst	w9, #0x1
ffffff80088b5d84:      	csel	w8, w8, w10, eq
ffffff80088b5d88:      	and	w8, w8, #0xff
ffffff80088b5d8c:      	cmp	w8, #0x68
ffffff80088b5d90:      	cset	w8, eq
ffffff80088b5d94:      	lsl	w2, w8, #4
ffffff80088b5d98:      	b	0xffffff80088b5da0 <zxw_get_touch_initialized+0x138>
ffffff80088b5d9c:      	mov	w2, wzr
ffffff80088b5da0:      	mov	x0, x19
ffffff80088b5da4:      	mov	x1, xzr
ffffff80088b5da8:      	bl	0xffffff80091e5d00 <simple_strtol>
ffffff80088b5dac:      	cbz	w0, 0xffffff80088b5dc8 <zxw_get_touch_initialized+0x160>
ffffff80088b5db0:      	mov	w0, #0x1        // =1
ffffff80088b5db4:      	str	w0, [x20, #0x160]
ffffff80088b5db8:      	ldp	x20, x19, [sp, #0x20]
ffffff80088b5dbc:      	ldp	x22, x21, [sp, #0x10]
ffffff80088b5dc0:      	ldp	x29, x30, [sp], #0x30
ffffff80088b5dc4:      	ret
ffffff80088b5dc8:      	adrp	x0, 0xffffff8009997000 <vm_pre_emphasis+0x2183b>
ffffff80088b5dcc:      	adrp	x1, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b5dd0:      	adrp	x2, 0xffffff800a2b7000 <tmpstr+0x358>
ffffff80088b5dd4:      	add	x0, x0, #0x1bf
ffffff80088b5dd8:      	add	x1, x1, #0xe02
ffffff80088b5ddc:      	add	x2, x2, #0xca8
ffffff80088b5de0:      	bl	0xffffff80088b5a08 <GetIniKeyString>
ffffff80088b5de4:      	sub	x22, x0, #0x2
ffffff80088b5de8:      	ldrb	w8, [x22, #0x2]
ffffff80088b5dec:      	add	x22, x22, #0x1
ffffff80088b5df0:      	ldrb	w9, [x21, x8]
ffffff80088b5df4:      	tbnz	w9, #0x5, 0xffffff80088b5de8 <zxw_get_touch_initialized+0x180>
ffffff80088b5df8:      	add	x19, x22, #0x1
ffffff80088b5dfc:      	cbz	w8, 0xffffff80088b5e44 <zxw_get_touch_initialized+0x1dc>
ffffff80088b5e00:      	mov	w2, #0xa        // =10
ffffff80088b5e04:      	cmp	w8, #0x2b
ffffff80088b5e08:      	b.eq	0xffffff80088b5e48 <zxw_get_touch_initialized+0x1e0>
ffffff80088b5e0c:      	cmp	w8, #0x2d
ffffff80088b5e10:      	b.eq	0xffffff80088b5e48 <zxw_get_touch_initialized+0x1e0>
ffffff80088b5e14:      	mov	x0, x19
ffffff80088b5e18:      	bl	0xffffff80091d5040 <strlen>
ffffff80088b5e1c:      	ldrb	w8, [x22, x0]
ffffff80088b5e20:      	ldrb	w9, [x21, x8]
ffffff80088b5e24:      	add	w10, w8, #0x20
ffffff80088b5e28:      	tst	w9, #0x1
ffffff80088b5e2c:      	csel	w8, w8, w10, eq
ffffff80088b5e30:      	and	w8, w8, #0xff
ffffff80088b5e34:      	cmp	w8, #0x68
ffffff80088b5e38:      	cset	w8, eq
ffffff80088b5e3c:      	lsl	w2, w8, #4
ffffff80088b5e40:      	b	0xffffff80088b5e48 <zxw_get_touch_initialized+0x1e0>
ffffff80088b5e44:      	mov	w2, wzr
ffffff80088b5e48:      	mov	x0, x19
ffffff80088b5e4c:      	mov	x1, xzr
ffffff80088b5e50:      	bl	0xffffff80091e5d00 <simple_strtol>
ffffff80088b5e54:      	cmp	w0, #0x0
ffffff80088b5e58:      	cset	w0, ne
ffffff80088b5e5c:      	b	0xffffff80088b5db4 <zxw_get_touch_initialized+0x14c>

ffffff80088b5e60 <zxw_get_touch_swap>:
ffffff80088b5e60:      	stp	x29, x30, [sp, #-0x40]!
ffffff80088b5e64:      	stp	x24, x23, [sp, #0x10]
ffffff80088b5e68:      	mov	x29, sp
ffffff80088b5e6c:      	stp	x22, x21, [sp, #0x20]
ffffff80088b5e70:      	stp	x20, x19, [sp, #0x30]
ffffff80088b5e74:      	adrp	x21, 0xffffff800a2b5000 <hash_table+0x14a0>
ffffff80088b5e78:      	ldr	w20, [x21, #0xc84]
ffffff80088b5e7c:      	bl	0xffffff80088b5c68 <zxw_get_touch_initialized>
ffffff80088b5e80:      	cbz	w0, 0xffffff80088b5f18 <zxw_get_touch_swap+0xb8>
ffffff80088b5e84:      	adrp	x22, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b5e88:      	ldr	w0, [x22, #0x164]
ffffff80088b5e8c:      	cmn	w0, #0x8
ffffff80088b5e90:      	b.ne	0xffffff80088b5f34 <zxw_get_touch_swap+0xd4>
ffffff80088b5e94:      	adrp	x0, 0xffffff8009997000 <vm_pre_emphasis+0x2183b>
ffffff80088b5e98:      	adrp	x1, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b5e9c:      	adrp	x2, 0xffffff800a2b7000 <tmpstr+0x358>
ffffff80088b5ea0:      	add	x0, x0, #0x1bf
ffffff80088b5ea4:      	add	x1, x1, #0xe0e
ffffff80088b5ea8:      	add	x2, x2, #0xca8
ffffff80088b5eac:      	bl	0xffffff80088b5a08 <GetIniKeyString>
ffffff80088b5eb0:      	adrp	x23, 0xffffff8009674000 <netlbl_unlabel_genl_ops+0x90>
ffffff80088b5eb4:      	sub	x24, x0, #0x2
ffffff80088b5eb8:      	add	x23, x23, #0x820
ffffff80088b5ebc:      	ldrb	w8, [x24, #0x2]
ffffff80088b5ec0:      	add	x24, x24, #0x1
ffffff80088b5ec4:      	ldrb	w9, [x23, x8]
ffffff80088b5ec8:      	tbnz	w9, #0x5, 0xffffff80088b5ebc <zxw_get_touch_swap+0x5c>
ffffff80088b5ecc:      	add	x19, x24, #0x1
ffffff80088b5ed0:      	cbz	w8, 0xffffff80088b5f20 <zxw_get_touch_swap+0xc0>
ffffff80088b5ed4:      	mov	w2, #0xa        // =10
ffffff80088b5ed8:      	cmp	w8, #0x2b
ffffff80088b5edc:      	b.eq	0xffffff80088b5f24 <zxw_get_touch_swap+0xc4>
ffffff80088b5ee0:      	cmp	w8, #0x2d
ffffff80088b5ee4:      	b.eq	0xffffff80088b5f24 <zxw_get_touch_swap+0xc4>
ffffff80088b5ee8:      	mov	x0, x19
ffffff80088b5eec:      	bl	0xffffff80091d5040 <strlen>
ffffff80088b5ef0:      	ldrb	w8, [x24, x0]
ffffff80088b5ef4:      	ldrb	w9, [x23, x8]
ffffff80088b5ef8:      	add	w10, w8, #0x20
ffffff80088b5efc:      	tst	w9, #0x1
ffffff80088b5f00:      	csel	w8, w8, w10, eq
ffffff80088b5f04:      	and	w8, w8, #0xff
ffffff80088b5f08:      	cmp	w8, #0x68
ffffff80088b5f0c:      	cset	w8, eq
ffffff80088b5f10:      	lsl	w2, w8, #4
ffffff80088b5f14:      	b	0xffffff80088b5f24 <zxw_get_touch_swap+0xc4>
ffffff80088b5f18:      	mov	w0, #0x1        // =1
ffffff80088b5f1c:      	b	0xffffff80088b5f58 <zxw_get_touch_swap+0xf8>
ffffff80088b5f20:      	mov	w2, wzr
ffffff80088b5f24:      	mov	x0, x19
ffffff80088b5f28:      	mov	x1, xzr
ffffff80088b5f2c:      	bl	0xffffff80091e5d00 <simple_strtol>
ffffff80088b5f30:      	str	w0, [x22, #0x164]
ffffff80088b5f34:      	ldr	w8, [x21, #0xc84]
ffffff80088b5f38:      	cmp	w8, #0x9
ffffff80088b5f3c:      	b.ne	0xffffff80088b5f48 <zxw_get_touch_swap+0xe8>
ffffff80088b5f40:      	mov	w0, wzr
ffffff80088b5f44:      	b	0xffffff80088b5f58 <zxw_get_touch_swap+0xf8>
ffffff80088b5f48:      	cmp	w20, #0x3
ffffff80088b5f4c:      	cset	w8, gt
ffffff80088b5f50:      	cmp	w0, #0x0
ffffff80088b5f54:      	csel	w0, w8, w0, eq
ffffff80088b5f58:      	ldp	x20, x19, [sp, #0x30]
ffffff80088b5f5c:      	ldp	x22, x21, [sp, #0x20]
ffffff80088b5f60:      	ldp	x24, x23, [sp, #0x10]
ffffff80088b5f64:      	ldp	x29, x30, [sp], #0x40
ffffff80088b5f68:      	ret
ffffff80088b5f6c:      	nop

ffffff80088b5f70 <zxw_get_touch_mirror>:
ffffff80088b5f70:      	stp	x29, x30, [sp, #-0x50]!
ffffff80088b5f74:      	str	x25, [sp, #0x10]
ffffff80088b5f78:      	mov	x29, sp
ffffff80088b5f7c:      	stp	x24, x23, [sp, #0x20]
ffffff80088b5f80:      	stp	x22, x21, [sp, #0x30]
ffffff80088b5f84:      	stp	x20, x19, [sp, #0x40]
ffffff80088b5f88:      	adrp	x20, 0xffffff800a2b5000 <hash_table+0x14a0>
ffffff80088b5f8c:      	ldr	w8, [x20, #0xc84]
ffffff80088b5f90:      	cmp	w8, #0x9
ffffff80088b5f94:      	b.ne	0xffffff80088b5fa0 <zxw_get_touch_mirror+0x30>
ffffff80088b5f98:      	mov	w0, wzr
ffffff80088b5f9c:      	b	0xffffff80088b61ec <zxw_get_touch_mirror+0x27c>
ffffff80088b5fa0:      	adrp	x21, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b5fa4:      	adrp	x22, 0xffffff8009674000 <netlbl_unlabel_genl_ops+0x90>
ffffff80088b5fa8:      	add	x22, x22, #0x820
ffffff80088b5fac:      	ldr	w8, [x21, #0x168]
ffffff80088b5fb0:      	cmn	w8, #0x8
ffffff80088b5fb4:      	b.ne	0xffffff80088b6048 <zxw_get_touch_mirror+0xd8>
ffffff80088b5fb8:      	adrp	x0, 0xffffff8009997000 <vm_pre_emphasis+0x2183b>
ffffff80088b5fbc:      	adrp	x1, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b5fc0:      	adrp	x2, 0xffffff800a2b7000 <tmpstr+0x358>
ffffff80088b5fc4:      	add	x0, x0, #0x1bf
ffffff80088b5fc8:      	add	x1, x1, #0xe18
ffffff80088b5fcc:      	add	x2, x2, #0xca8
ffffff80088b5fd0:      	bl	0xffffff80088b5a08 <GetIniKeyString>
ffffff80088b5fd4:      	sub	x23, x0, #0x2
ffffff80088b5fd8:      	ldrb	w8, [x23, #0x2]
ffffff80088b5fdc:      	add	x23, x23, #0x1
ffffff80088b5fe0:      	ldrb	w9, [x22, x8]
ffffff80088b5fe4:      	tbnz	w9, #0x5, 0xffffff80088b5fd8 <zxw_get_touch_mirror+0x68>
ffffff80088b5fe8:      	add	x19, x23, #0x1
ffffff80088b5fec:      	cbz	w8, 0xffffff80088b6034 <zxw_get_touch_mirror+0xc4>
ffffff80088b5ff0:      	mov	w2, #0xa        // =10
ffffff80088b5ff4:      	cmp	w8, #0x2b
ffffff80088b5ff8:      	b.eq	0xffffff80088b6038 <zxw_get_touch_mirror+0xc8>
ffffff80088b5ffc:      	cmp	w8, #0x2d
ffffff80088b6000:      	b.eq	0xffffff80088b6038 <zxw_get_touch_mirror+0xc8>
ffffff80088b6004:      	mov	x0, x19
ffffff80088b6008:      	bl	0xffffff80091d5040 <strlen>
ffffff80088b600c:      	ldrb	w8, [x23, x0]
ffffff80088b6010:      	ldrb	w9, [x22, x8]
ffffff80088b6014:      	add	w10, w8, #0x20
ffffff80088b6018:      	tst	w9, #0x1
ffffff80088b601c:      	csel	w8, w8, w10, eq
ffffff80088b6020:      	and	w8, w8, #0xff
ffffff80088b6024:      	cmp	w8, #0x68
ffffff80088b6028:      	cset	w8, eq
ffffff80088b602c:      	lsl	w2, w8, #4
ffffff80088b6030:      	b	0xffffff80088b6038 <zxw_get_touch_mirror+0xc8>
ffffff80088b6034:      	mov	w2, wzr
ffffff80088b6038:      	mov	x0, x19
ffffff80088b603c:      	mov	x1, xzr
ffffff80088b6040:      	bl	0xffffff80091e5d00 <simple_strtol>
ffffff80088b6044:      	str	w0, [x21, #0x168]
ffffff80088b6048:      	adrp	x23, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b604c:      	ldr	w0, [x23, #0x16c]
ffffff80088b6050:      	cmn	w0, #0x8
ffffff80088b6054:      	b.ne	0xffffff80088b60e8 <zxw_get_touch_mirror+0x178>
ffffff80088b6058:      	adrp	x0, 0xffffff8009997000 <vm_pre_emphasis+0x2183b>
ffffff80088b605c:      	adrp	x1, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b6060:      	adrp	x2, 0xffffff800a2b7000 <tmpstr+0x358>
ffffff80088b6064:      	add	x0, x0, #0x1bf
ffffff80088b6068:      	add	x1, x1, #0xe29
ffffff80088b606c:      	add	x2, x2, #0xca8
ffffff80088b6070:      	bl	0xffffff80088b5a08 <GetIniKeyString>
ffffff80088b6074:      	sub	x24, x0, #0x2
ffffff80088b6078:      	ldrb	w8, [x24, #0x2]
ffffff80088b607c:      	add	x24, x24, #0x1
ffffff80088b6080:      	ldrb	w9, [x22, x8]
ffffff80088b6084:      	tbnz	w9, #0x5, 0xffffff80088b6078 <zxw_get_touch_mirror+0x108>
ffffff80088b6088:      	add	x19, x24, #0x1
ffffff80088b608c:      	cbz	w8, 0xffffff80088b60d4 <zxw_get_touch_mirror+0x164>
ffffff80088b6090:      	mov	w2, #0xa        // =10
ffffff80088b6094:      	cmp	w8, #0x2b
ffffff80088b6098:      	b.eq	0xffffff80088b60d8 <zxw_get_touch_mirror+0x168>
ffffff80088b609c:      	cmp	w8, #0x2d
ffffff80088b60a0:      	b.eq	0xffffff80088b60d8 <zxw_get_touch_mirror+0x168>
ffffff80088b60a4:      	mov	x0, x19
ffffff80088b60a8:      	bl	0xffffff80091d5040 <strlen>
ffffff80088b60ac:      	ldrb	w8, [x24, x0]
ffffff80088b60b0:      	ldrb	w9, [x22, x8]
ffffff80088b60b4:      	add	w10, w8, #0x20
ffffff80088b60b8:      	tst	w9, #0x1
ffffff80088b60bc:      	csel	w8, w8, w10, eq
ffffff80088b60c0:      	and	w8, w8, #0xff
ffffff80088b60c4:      	cmp	w8, #0x68
ffffff80088b60c8:      	cset	w8, eq
ffffff80088b60cc:      	lsl	w2, w8, #4
ffffff80088b60d0:      	b	0xffffff80088b60d8 <zxw_get_touch_mirror+0x168>
ffffff80088b60d4:      	mov	w2, wzr
ffffff80088b60d8:      	mov	x0, x19
ffffff80088b60dc:      	mov	x1, xzr
ffffff80088b60e0:      	bl	0xffffff80091e5d00 <simple_strtol>
ffffff80088b60e4:      	str	w0, [x23, #0x16c]
ffffff80088b60e8:      	adrp	x24, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b60ec:      	ldr	w8, [x24, #0x170]
ffffff80088b60f0:      	cmn	w8, #0x8
ffffff80088b60f4:      	b.ne	0xffffff80088b6190 <zxw_get_touch_mirror+0x220>
ffffff80088b60f8:      	adrp	x0, 0xffffff8009997000 <vm_pre_emphasis+0x2183b>
ffffff80088b60fc:      	adrp	x1, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b6100:      	adrp	x2, 0xffffff800a2b7000 <tmpstr+0x358>
ffffff80088b6104:      	add	x0, x0, #0x1bf
ffffff80088b6108:      	add	x1, x1, #0xe3b
ffffff80088b610c:      	add	x2, x2, #0xca8
ffffff80088b6110:      	bl	0xffffff80088b5a08 <GetIniKeyString>
ffffff80088b6114:      	sub	x25, x0, #0x2
ffffff80088b6118:      	ldrb	w8, [x25, #0x2]
ffffff80088b611c:      	add	x25, x25, #0x1
ffffff80088b6120:      	ldrb	w9, [x22, x8]
ffffff80088b6124:      	tbnz	w9, #0x5, 0xffffff80088b6118 <zxw_get_touch_mirror+0x1a8>
ffffff80088b6128:      	add	x19, x25, #0x1
ffffff80088b612c:      	cbz	w8, 0xffffff80088b6174 <zxw_get_touch_mirror+0x204>
ffffff80088b6130:      	mov	w2, #0xa        // =10
ffffff80088b6134:      	cmp	w8, #0x2b
ffffff80088b6138:      	b.eq	0xffffff80088b6178 <zxw_get_touch_mirror+0x208>
ffffff80088b613c:      	cmp	w8, #0x2d
ffffff80088b6140:      	b.eq	0xffffff80088b6178 <zxw_get_touch_mirror+0x208>
ffffff80088b6144:      	mov	x0, x19
ffffff80088b6148:      	bl	0xffffff80091d5040 <strlen>
ffffff80088b614c:      	ldrb	w8, [x25, x0]
ffffff80088b6150:      	ldrb	w9, [x22, x8]
ffffff80088b6154:      	add	w10, w8, #0x20
ffffff80088b6158:      	tst	w9, #0x1
ffffff80088b615c:      	csel	w8, w8, w10, eq
ffffff80088b6160:      	and	w8, w8, #0xff
ffffff80088b6164:      	cmp	w8, #0x68
ffffff80088b6168:      	cset	w8, eq
ffffff80088b616c:      	lsl	w2, w8, #4
ffffff80088b6170:      	b	0xffffff80088b6178 <zxw_get_touch_mirror+0x208>
ffffff80088b6174:      	mov	w2, wzr
ffffff80088b6178:      	mov	x0, x19
ffffff80088b617c:      	mov	x1, xzr
ffffff80088b6180:      	bl	0xffffff80091e5d00 <simple_strtol>
ffffff80088b6184:      	mov	x8, x0
ffffff80088b6188:      	ldr	w0, [x23, #0x16c]
ffffff80088b618c:      	str	w8, [x24, #0x170]
ffffff80088b6190:      	ldr	w9, [x21, #0x168]
ffffff80088b6194:      	ldr	w10, [x20, #0xc84]
ffffff80088b6198:      	cmp	w9, #0x0
ffffff80088b619c:      	orr	w9, w10, #0x6
ffffff80088b61a0:      	cset	w11, eq
ffffff80088b61a4:      	cmp	w9, #0x7
ffffff80088b61a8:      	mov	w9, #0x5        // =5
ffffff80088b61ac:      	cset	w12, eq
ffffff80088b61b0:      	cmp	w0, #0x0
ffffff80088b61b4:      	orr	w9, w10, w9
ffffff80088b61b8:      	cset	w10, eq
ffffff80088b61bc:      	cmp	w9, #0x7
ffffff80088b61c0:      	cset	w9, eq
ffffff80088b61c4:      	cmp	w8, #0x1
ffffff80088b61c8:      	and	w8, w11, w12
ffffff80088b61cc:      	cset	w11, eq
ffffff80088b61d0:      	eor	w8, w11, w8
ffffff80088b61d4:      	and	w9, w10, w9
ffffff80088b61d8:      	cmp	w8, #0x0
ffffff80088b61dc:      	mov	w8, #0x10000    // =65536
ffffff80088b61e0:      	eor	w9, w11, w9
ffffff80088b61e4:      	csel	w8, w8, wzr, ne
ffffff80088b61e8:      	orr	w0, w8, w9
ffffff80088b61ec:      	ldp	x20, x19, [sp, #0x40]
ffffff80088b61f0:      	ldr	x25, [sp, #0x10]
ffffff80088b61f4:      	ldp	x22, x21, [sp, #0x30]
ffffff80088b61f8:      	ldp	x24, x23, [sp, #0x20]
ffffff80088b61fc:      	ldp	x29, x30, [sp], #0x50
ffffff80088b6200:      	ret
ffffff80088b6204:      	nop

ffffff80088b6208 <zxw_get_touch_width_height>:
ffffff80088b6208:      	stp	x29, x30, [sp, #-0x50]!
ffffff80088b620c:      	str	x25, [sp, #0x10]
ffffff80088b6210:      	mov	x29, sp
ffffff80088b6214:      	stp	x24, x23, [sp, #0x20]
ffffff80088b6218:      	stp	x22, x21, [sp, #0x30]
ffffff80088b621c:      	stp	x20, x19, [sp, #0x40]
ffffff80088b6220:      	bl	0xffffff80088b5c68 <zxw_get_touch_initialized>
ffffff80088b6224:      	cbz	w0, 0xffffff80088b62bc <zxw_get_touch_width_height+0xb4>
ffffff80088b6228:      	adrp	x20, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b622c:      	adrp	x21, 0xffffff8009674000 <netlbl_unlabel_genl_ops+0x90>
ffffff80088b6230:      	add	x21, x21, #0x820
ffffff80088b6234:      	ldr	w8, [x20, #0x174]
ffffff80088b6238:      	cmn	w8, #0x8
ffffff80088b623c:      	b.ne	0xffffff80088b62dc <zxw_get_touch_width_height+0xd4>
ffffff80088b6240:      	adrp	x0, 0xffffff8009997000 <vm_pre_emphasis+0x2183b>
ffffff80088b6244:      	adrp	x1, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b6248:      	adrp	x2, 0xffffff800a2b7000 <tmpstr+0x358>
ffffff80088b624c:      	add	x0, x0, #0x1bf
ffffff80088b6250:      	add	x1, x1, #0xdf7
ffffff80088b6254:      	add	x2, x2, #0xca8
ffffff80088b6258:      	bl	0xffffff80088b5a08 <GetIniKeyString>
ffffff80088b625c:      	sub	x22, x0, #0x2
ffffff80088b6260:      	ldrb	w8, [x22, #0x2]
ffffff80088b6264:      	add	x22, x22, #0x1
ffffff80088b6268:      	ldrb	w9, [x21, x8]
ffffff80088b626c:      	tbnz	w9, #0x5, 0xffffff80088b6260 <zxw_get_touch_width_height+0x58>
ffffff80088b6270:      	add	x19, x22, #0x1
ffffff80088b6274:      	cbz	w8, 0xffffff80088b62c8 <zxw_get_touch_width_height+0xc0>
ffffff80088b6278:      	mov	w2, #0xa        // =10
ffffff80088b627c:      	cmp	w8, #0x2b
ffffff80088b6280:      	b.eq	0xffffff80088b62cc <zxw_get_touch_width_height+0xc4>
ffffff80088b6284:      	cmp	w8, #0x2d
ffffff80088b6288:      	b.eq	0xffffff80088b62cc <zxw_get_touch_width_height+0xc4>
ffffff80088b628c:      	mov	x0, x19
ffffff80088b6290:      	bl	0xffffff80091d5040 <strlen>
ffffff80088b6294:      	ldrb	w8, [x22, x0]
ffffff80088b6298:      	ldrb	w9, [x21, x8]
ffffff80088b629c:      	add	w10, w8, #0x20
ffffff80088b62a0:      	tst	w9, #0x1
ffffff80088b62a4:      	csel	w8, w8, w10, eq
ffffff80088b62a8:      	and	w8, w8, #0xff
ffffff80088b62ac:      	cmp	w8, #0x68
ffffff80088b62b0:      	cset	w8, eq
ffffff80088b62b4:      	lsl	w2, w8, #4
ffffff80088b62b8:      	b	0xffffff80088b62cc <zxw_get_touch_width_height+0xc4>
ffffff80088b62bc:      	mov	w0, #0x780      // =1920
ffffff80088b62c0:      	movk	w0, #0x438, lsl #16
ffffff80088b62c4:      	b	0xffffff80088b6450 <zxw_get_touch_width_height+0x248>
ffffff80088b62c8:      	mov	w2, wzr
ffffff80088b62cc:      	mov	x0, x19
ffffff80088b62d0:      	mov	x1, xzr
ffffff80088b62d4:      	bl	0xffffff80091e5d00 <simple_strtol>
ffffff80088b62d8:      	str	w0, [x20, #0x174]
ffffff80088b62dc:      	adrp	x22, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b62e0:      	ldr	w8, [x22, #0x178]
ffffff80088b62e4:      	cmn	w8, #0x8
ffffff80088b62e8:      	b.ne	0xffffff80088b637c <zxw_get_touch_width_height+0x174>
ffffff80088b62ec:      	adrp	x0, 0xffffff8009997000 <vm_pre_emphasis+0x2183b>
ffffff80088b62f0:      	adrp	x1, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b62f4:      	adrp	x2, 0xffffff800a2b7000 <tmpstr+0x358>
ffffff80088b62f8:      	add	x0, x0, #0x1bf
ffffff80088b62fc:      	add	x1, x1, #0xe02
ffffff80088b6300:      	add	x2, x2, #0xca8
ffffff80088b6304:      	bl	0xffffff80088b5a08 <GetIniKeyString>
ffffff80088b6308:      	sub	x23, x0, #0x2
ffffff80088b630c:      	ldrb	w8, [x23, #0x2]
ffffff80088b6310:      	add	x23, x23, #0x1
ffffff80088b6314:      	ldrb	w9, [x21, x8]
ffffff80088b6318:      	tbnz	w9, #0x5, 0xffffff80088b630c <zxw_get_touch_width_height+0x104>
ffffff80088b631c:      	add	x19, x23, #0x1
ffffff80088b6320:      	cbz	w8, 0xffffff80088b6368 <zxw_get_touch_width_height+0x160>
ffffff80088b6324:      	mov	w2, #0xa        // =10
ffffff80088b6328:      	cmp	w8, #0x2b
ffffff80088b632c:      	b.eq	0xffffff80088b636c <zxw_get_touch_width_height+0x164>
ffffff80088b6330:      	cmp	w8, #0x2d
ffffff80088b6334:      	b.eq	0xffffff80088b636c <zxw_get_touch_width_height+0x164>
ffffff80088b6338:      	mov	x0, x19
ffffff80088b633c:      	bl	0xffffff80091d5040 <strlen>
ffffff80088b6340:      	ldrb	w8, [x23, x0]
ffffff80088b6344:      	ldrb	w9, [x21, x8]
ffffff80088b6348:      	add	w10, w8, #0x20
ffffff80088b634c:      	tst	w9, #0x1
ffffff80088b6350:      	csel	w8, w8, w10, eq
ffffff80088b6354:      	and	w8, w8, #0xff
ffffff80088b6358:      	cmp	w8, #0x68
ffffff80088b635c:      	cset	w8, eq
ffffff80088b6360:      	lsl	w2, w8, #4
ffffff80088b6364:      	b	0xffffff80088b636c <zxw_get_touch_width_height+0x164>
ffffff80088b6368:      	mov	w2, wzr
ffffff80088b636c:      	mov	x0, x19
ffffff80088b6370:      	mov	x1, xzr
ffffff80088b6374:      	bl	0xffffff80091e5d00 <simple_strtol>
ffffff80088b6378:      	str	w0, [x22, #0x178]
ffffff80088b637c:      	adrp	x23, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6380:      	ldr	w0, [x23, #0x17c]
ffffff80088b6384:      	cmn	w0, #0x8
ffffff80088b6388:      	b.ne	0xffffff80088b641c <zxw_get_touch_width_height+0x214>
ffffff80088b638c:      	adrp	x0, 0xffffff8009997000 <vm_pre_emphasis+0x2183b>
ffffff80088b6390:      	adrp	x1, 0xffffff8009997000 <vm_pre_emphasis+0x2183b>
ffffff80088b6394:      	adrp	x2, 0xffffff800a2b7000 <tmpstr+0x358>
ffffff80088b6398:      	add	x0, x0, #0x1bf
ffffff80088b639c:      	add	x1, x1, #0x1d4
ffffff80088b63a0:      	add	x2, x2, #0xca8
ffffff80088b63a4:      	bl	0xffffff80088b5a08 <GetIniKeyString>
ffffff80088b63a8:      	sub	x24, x0, #0x2
ffffff80088b63ac:      	ldrb	w8, [x24, #0x2]
ffffff80088b63b0:      	add	x24, x24, #0x1
ffffff80088b63b4:      	ldrb	w9, [x21, x8]
ffffff80088b63b8:      	tbnz	w9, #0x5, 0xffffff80088b63ac <zxw_get_touch_width_height+0x1a4>
ffffff80088b63bc:      	add	x19, x24, #0x1
ffffff80088b63c0:      	cbz	w8, 0xffffff80088b6408 <zxw_get_touch_width_height+0x200>
ffffff80088b63c4:      	mov	w2, #0xa        // =10
ffffff80088b63c8:      	cmp	w8, #0x2b
ffffff80088b63cc:      	b.eq	0xffffff80088b640c <zxw_get_touch_width_height+0x204>
ffffff80088b63d0:      	cmp	w8, #0x2d
ffffff80088b63d4:      	b.eq	0xffffff80088b640c <zxw_get_touch_width_height+0x204>
ffffff80088b63d8:      	mov	x0, x19
ffffff80088b63dc:      	bl	0xffffff80091d5040 <strlen>
ffffff80088b63e0:      	ldrb	w8, [x24, x0]
ffffff80088b63e4:      	ldrb	w9, [x21, x8]
ffffff80088b63e8:      	add	w10, w8, #0x20
ffffff80088b63ec:      	tst	w9, #0x1
ffffff80088b63f0:      	csel	w8, w8, w10, eq
ffffff80088b63f4:      	and	w8, w8, #0xff
ffffff80088b63f8:      	cmp	w8, #0x68
ffffff80088b63fc:      	cset	w8, eq
ffffff80088b6400:      	lsl	w2, w8, #4
ffffff80088b6404:      	b	0xffffff80088b640c <zxw_get_touch_width_height+0x204>
ffffff80088b6408:      	mov	w2, wzr
ffffff80088b640c:      	mov	x0, x19
ffffff80088b6410:      	mov	x1, xzr
ffffff80088b6414:      	bl	0xffffff80091e5d00 <simple_strtol>
ffffff80088b6418:      	str	w0, [x23, #0x17c]
ffffff80088b641c:      	adrp	x24, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6420:      	ldr	w8, [x24, #0x180]
ffffff80088b6424:      	cmn	w8, #0x8
ffffff80088b6428:      	b.eq	0xffffff80088b6468 <zxw_get_touch_width_height+0x260>
ffffff80088b642c:      	cmp	w0, #0x0
ffffff80088b6430:      	b.le	0xffffff80088b6508 <zxw_get_touch_width_height+0x300>
ffffff80088b6434:      	cmp	w8, #0x0
ffffff80088b6438:      	b.le	0xffffff80088b6518 <zxw_get_touch_width_height+0x310>
ffffff80088b643c:      	ldr	w9, [x20, #0x174]
ffffff80088b6440:      	cbz	w9, 0xffffff80088b6528 <zxw_get_touch_width_height+0x320>
ffffff80088b6444:      	ldr	w10, [x22, #0x178]
ffffff80088b6448:      	cbz	w10, 0xffffff80088b653c <zxw_get_touch_width_height+0x334>
ffffff80088b644c:      	orr	w0, w10, w9, lsl #16
ffffff80088b6450:      	ldp	x20, x19, [sp, #0x40]
ffffff80088b6454:      	ldr	x25, [sp, #0x10]
ffffff80088b6458:      	ldp	x22, x21, [sp, #0x30]
ffffff80088b645c:      	ldp	x24, x23, [sp, #0x20]
ffffff80088b6460:      	ldp	x29, x30, [sp], #0x50
ffffff80088b6464:      	ret
ffffff80088b6468:      	adrp	x0, 0xffffff8009997000 <vm_pre_emphasis+0x2183b>
ffffff80088b646c:      	adrp	x1, 0xffffff8009997000 <vm_pre_emphasis+0x2183b>
ffffff80088b6470:      	adrp	x2, 0xffffff800a2b7000 <tmpstr+0x358>
ffffff80088b6474:      	add	x0, x0, #0x1bf
ffffff80088b6478:      	add	x1, x1, #0x1e0
ffffff80088b647c:      	add	x2, x2, #0xca8
ffffff80088b6480:      	bl	0xffffff80088b5a08 <GetIniKeyString>
ffffff80088b6484:      	sub	x25, x0, #0x2
ffffff80088b6488:      	ldrb	w8, [x25, #0x2]
ffffff80088b648c:      	add	x25, x25, #0x1
ffffff80088b6490:      	ldrb	w9, [x21, x8]
ffffff80088b6494:      	tbnz	w9, #0x5, 0xffffff80088b6488 <zxw_get_touch_width_height+0x280>
ffffff80088b6498:      	add	x19, x25, #0x1
ffffff80088b649c:      	cbz	w8, 0xffffff80088b64e4 <zxw_get_touch_width_height+0x2dc>
ffffff80088b64a0:      	mov	w2, #0xa        // =10
ffffff80088b64a4:      	cmp	w8, #0x2b
ffffff80088b64a8:      	b.eq	0xffffff80088b64e8 <zxw_get_touch_width_height+0x2e0>
ffffff80088b64ac:      	cmp	w8, #0x2d
ffffff80088b64b0:      	b.eq	0xffffff80088b64e8 <zxw_get_touch_width_height+0x2e0>
ffffff80088b64b4:      	mov	x0, x19
ffffff80088b64b8:      	bl	0xffffff80091d5040 <strlen>
ffffff80088b64bc:      	ldrb	w8, [x25, x0]
ffffff80088b64c0:      	ldrb	w9, [x21, x8]
ffffff80088b64c4:      	add	w10, w8, #0x20
ffffff80088b64c8:      	tst	w9, #0x1
ffffff80088b64cc:      	csel	w8, w8, w10, eq
ffffff80088b64d0:      	and	w8, w8, #0xff
ffffff80088b64d4:      	cmp	w8, #0x68
ffffff80088b64d8:      	cset	w8, eq
ffffff80088b64dc:      	lsl	w2, w8, #4
ffffff80088b64e0:      	b	0xffffff80088b64e8 <zxw_get_touch_width_height+0x2e0>
ffffff80088b64e4:      	mov	w2, wzr
ffffff80088b64e8:      	mov	x0, x19
ffffff80088b64ec:      	mov	x1, xzr
ffffff80088b64f0:      	bl	0xffffff80091e5d00 <simple_strtol>
ffffff80088b64f4:      	mov	x8, x0
ffffff80088b64f8:      	ldr	w0, [x23, #0x17c]
ffffff80088b64fc:      	str	w8, [x24, #0x180]
ffffff80088b6500:      	cmp	w0, #0x0
ffffff80088b6504:      	b.gt	0xffffff80088b6434 <zxw_get_touch_width_height+0x22c>
ffffff80088b6508:      	mov	w0, #0x500      // =1280
ffffff80088b650c:      	str	w0, [x23, #0x17c]
ffffff80088b6510:      	cmp	w8, #0x0
ffffff80088b6514:      	b.gt	0xffffff80088b643c <zxw_get_touch_width_height+0x234>
ffffff80088b6518:      	mov	w8, #0x2d0      // =720
ffffff80088b651c:      	str	w8, [x24, #0x180]
ffffff80088b6520:      	ldr	w9, [x20, #0x174]
ffffff80088b6524:      	cbnz	w9, 0xffffff80088b6444 <zxw_get_touch_width_height+0x23c>
ffffff80088b6528:      	cmp	w0, w8
ffffff80088b652c:      	csel	w9, w0, w8, lt
ffffff80088b6530:      	str	w9, [x20, #0x174]
ffffff80088b6534:      	ldr	w10, [x22, #0x178]
ffffff80088b6538:      	cbnz	w10, 0xffffff80088b644c <zxw_get_touch_width_height+0x244>
ffffff80088b653c:      	cmp	w0, w8
ffffff80088b6540:      	csel	w10, w8, w0, lt
ffffff80088b6544:      	str	w10, [x22, #0x178]
ffffff80088b6548:      	b	0xffffff80088b644c <zxw_get_touch_width_height+0x244>
ffffff80088b654c:      	nop

ffffff80088b6550 <zxw_set_touch_type>:
ffffff80088b6550:      	adrp	x8, 0xffffff800a2b5000 <hash_table+0x14a0>
ffffff80088b6554:      	ldr	w9, [x8, #0xc7c]
ffffff80088b6558:      	cbz	w9, 0xffffff80088b6560 <zxw_set_touch_type+0x10>
ffffff80088b655c:      	ret
ffffff80088b6560:      	str	w0, [x8, #0xc7c]
ffffff80088b6564:      	ret

ffffff80088b6568 <zxw_set_touch_point>:
ffffff80088b6568:      	adrp	x8, 0xffffff800a2b5000 <hash_table+0x14a0>
ffffff80088b656c:      	str	w0, [x8, #0xc80]
ffffff80088b6570:      	ret
ffffff80088b6574:      	nop

ffffff80088b6578 <zxw_get_touch_type>:
ffffff80088b6578:      	stp	x29, x30, [sp, #-0x30]!
ffffff80088b657c:      	stp	x22, x21, [sp, #0x10]
ffffff80088b6580:      	mov	x29, sp
ffffff80088b6584:      	stp	x20, x19, [sp, #0x20]
ffffff80088b6588:      	bl	0xffffff80088b5c68 <zxw_get_touch_initialized>
ffffff80088b658c:      	adrp	x20, 0xffffff800a2b5000 <hash_table+0x14a0>
ffffff80088b6590:      	cbz	w0, 0xffffff80088b6620 <zxw_get_touch_type+0xa8>
ffffff80088b6594:      	ldr	w0, [x20, #0xc7c]
ffffff80088b6598:      	cbnz	w0, 0xffffff80088b663c <zxw_get_touch_type+0xc4>
ffffff80088b659c:      	adrp	x0, 0xffffff8009997000 <vm_pre_emphasis+0x2183b>
ffffff80088b65a0:      	adrp	x1, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b65a4:      	adrp	x2, 0xffffff800a2b7000 <tmpstr+0x358>
ffffff80088b65a8:      	add	x0, x0, #0x1bf
ffffff80088b65ac:      	add	x1, x1, #0xded
ffffff80088b65b0:      	add	x2, x2, #0xca8
ffffff80088b65b4:      	bl	0xffffff80088b5a08 <GetIniKeyString>
ffffff80088b65b8:      	adrp	x21, 0xffffff8009674000 <netlbl_unlabel_genl_ops+0x90>
ffffff80088b65bc:      	sub	x22, x0, #0x2
ffffff80088b65c0:      	add	x21, x21, #0x820
ffffff80088b65c4:      	ldrb	w8, [x22, #0x2]
ffffff80088b65c8:      	add	x22, x22, #0x1
ffffff80088b65cc:      	ldrb	w9, [x21, x8]
ffffff80088b65d0:      	tbnz	w9, #0x5, 0xffffff80088b65c4 <zxw_get_touch_type+0x4c>
ffffff80088b65d4:      	add	x19, x22, #0x1
ffffff80088b65d8:      	cbz	w8, 0xffffff80088b6628 <zxw_get_touch_type+0xb0>
ffffff80088b65dc:      	mov	w2, #0xa        // =10
ffffff80088b65e0:      	cmp	w8, #0x2b
ffffff80088b65e4:      	b.eq	0xffffff80088b662c <zxw_get_touch_type+0xb4>
ffffff80088b65e8:      	cmp	w8, #0x2d
ffffff80088b65ec:      	b.eq	0xffffff80088b662c <zxw_get_touch_type+0xb4>
ffffff80088b65f0:      	mov	x0, x19
ffffff80088b65f4:      	bl	0xffffff80091d5040 <strlen>
ffffff80088b65f8:      	ldrb	w8, [x22, x0]
ffffff80088b65fc:      	ldrb	w9, [x21, x8]
ffffff80088b6600:      	add	w10, w8, #0x20
ffffff80088b6604:      	tst	w9, #0x1
ffffff80088b6608:      	csel	w8, w8, w10, eq
ffffff80088b660c:      	and	w8, w8, #0xff
ffffff80088b6610:      	cmp	w8, #0x68
ffffff80088b6614:      	cset	w8, eq
ffffff80088b6618:      	lsl	w2, w8, #4
ffffff80088b661c:      	b	0xffffff80088b662c <zxw_get_touch_type+0xb4>
ffffff80088b6620:      	mov	w0, #0x1        // =1
ffffff80088b6624:      	b	0xffffff80088b6638 <zxw_get_touch_type+0xc0>
ffffff80088b6628:      	mov	w2, wzr
ffffff80088b662c:      	mov	x0, x19
ffffff80088b6630:      	mov	x1, xzr
ffffff80088b6634:      	bl	0xffffff80091e5d00 <simple_strtol>
ffffff80088b6638:      	str	w0, [x20, #0xc7c]
ffffff80088b663c:      	ldp	x20, x19, [sp, #0x20]
ffffff80088b6640:      	ldp	x22, x21, [sp, #0x10]
ffffff80088b6644:      	ldp	x29, x30, [sp], #0x30
ffffff80088b6648:      	ret
ffffff80088b664c:      	nop

ffffff80088b6650 <zxw_get_touch_debug>:
ffffff80088b6650:      	adrp	x8, 0xffffff800a2b5000 <hash_table+0x14a0>
ffffff80088b6654:      	ldr	w0, [x8, #0xc88]
ffffff80088b6658:      	ret
ffffff80088b665c:      	nop

ffffff80088b6660 <zxw_get_touch_config>:
ffffff80088b6660:      	adrp	x8, 0xffffff800a2b5000 <hash_table+0x14a0>
ffffff80088b6664:      	ldr	w0, [x8, #0xc84]
ffffff80088b6668:      	ret
ffffff80088b666c:      	nop

ffffff80088b6670 <zxw_get_touch_rotation>:
ffffff80088b6670:      	stp	x29, x30, [sp, #-0x40]!
ffffff80088b6674:      	stp	x24, x23, [sp, #0x10]
ffffff80088b6678:      	mov	x29, sp
ffffff80088b667c:      	stp	x22, x21, [sp, #0x20]
ffffff80088b6680:      	stp	x20, x19, [sp, #0x30]
ffffff80088b6684:      	adrp	x0, 0xffffff8009997000 <vm_pre_emphasis+0x2183b>
ffffff80088b6688:      	adrp	x1, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b668c:      	adrp	x2, 0xffffff800a2b7000 <tmpstr+0x358>
ffffff80088b6690:      	add	x0, x0, #0x1bf
ffffff80088b6694:      	add	x1, x1, #0xe48
ffffff80088b6698:      	add	x2, x2, #0xca8
ffffff80088b669c:      	bl	0xffffff80088b5a08 <GetIniKeyString>
ffffff80088b66a0:      	adrp	x21, 0xffffff8009674000 <netlbl_unlabel_genl_ops+0x90>
ffffff80088b66a4:      	sub	x20, x0, #0x2
ffffff80088b66a8:      	add	x21, x21, #0x820
ffffff80088b66ac:      	ldrb	w8, [x20, #0x2]
ffffff80088b66b0:      	add	x20, x20, #0x1
ffffff80088b66b4:      	ldrb	w9, [x21, x8]
ffffff80088b66b8:      	tbnz	w9, #0x5, 0xffffff80088b66ac <zxw_get_touch_rotation+0x3c>
ffffff80088b66bc:      	add	x19, x20, #0x1
ffffff80088b66c0:      	cbz	w8, 0xffffff80088b6708 <zxw_get_touch_rotation+0x98>
ffffff80088b66c4:      	mov	w2, #0xa        // =10
ffffff80088b66c8:      	cmp	w8, #0x2b
ffffff80088b66cc:      	b.eq	0xffffff80088b670c <zxw_get_touch_rotation+0x9c>
ffffff80088b66d0:      	cmp	w8, #0x2d
ffffff80088b66d4:      	b.eq	0xffffff80088b670c <zxw_get_touch_rotation+0x9c>
ffffff80088b66d8:      	mov	x0, x19
ffffff80088b66dc:      	bl	0xffffff80091d5040 <strlen>
ffffff80088b66e0:      	ldrb	w8, [x20, x0]
ffffff80088b66e4:      	ldrb	w9, [x21, x8]
ffffff80088b66e8:      	add	w10, w8, #0x20
ffffff80088b66ec:      	tst	w9, #0x1
ffffff80088b66f0:      	csel	w8, w8, w10, eq
ffffff80088b66f4:      	and	w8, w8, #0xff
ffffff80088b66f8:      	cmp	w8, #0x68
ffffff80088b66fc:      	cset	w8, eq
ffffff80088b6700:      	lsl	w2, w8, #4
ffffff80088b6704:      	b	0xffffff80088b670c <zxw_get_touch_rotation+0x9c>
ffffff80088b6708:      	mov	w2, wzr
ffffff80088b670c:      	mov	x0, x19
ffffff80088b6710:      	mov	x1, xzr
ffffff80088b6714:      	bl	0xffffff80091e5d00 <simple_strtol>
ffffff80088b6718:      	adrp	x22, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b671c:      	mov	x19, x0
ffffff80088b6720:      	ldr	w8, [x22, #0x184]
ffffff80088b6724:      	cmn	w8, #0x8
ffffff80088b6728:      	b.ne	0xffffff80088b67ec <zxw_get_touch_rotation+0x17c>
ffffff80088b672c:      	adrp	x0, 0xffffff8009997000 <vm_pre_emphasis+0x2183b>
ffffff80088b6730:      	adrp	x1, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b6734:      	adrp	x2, 0xffffff800a2b7000 <tmpstr+0x358>
ffffff80088b6738:      	add	x0, x0, #0x1bf
ffffff80088b673c:      	add	x1, x1, #0xe55
ffffff80088b6740:      	add	x2, x2, #0xca8
ffffff80088b6744:      	bl	0xffffff80088b5a08 <GetIniKeyString>
ffffff80088b6748:      	sub	x23, x0, #0x2
ffffff80088b674c:      	ldrb	w8, [x23, #0x2]
ffffff80088b6750:      	add	x23, x23, #0x1
ffffff80088b6754:      	ldrb	w9, [x21, x8]
ffffff80088b6758:      	tbnz	w9, #0x5, 0xffffff80088b674c <zxw_get_touch_rotation+0xdc>
ffffff80088b675c:      	add	x20, x23, #0x1
ffffff80088b6760:      	cbz	w8, 0xffffff80088b67a8 <zxw_get_touch_rotation+0x138>
ffffff80088b6764:      	mov	w2, #0xa        // =10
ffffff80088b6768:      	cmp	w8, #0x2b
ffffff80088b676c:      	b.eq	0xffffff80088b67ac <zxw_get_touch_rotation+0x13c>
ffffff80088b6770:      	cmp	w8, #0x2d
ffffff80088b6774:      	b.eq	0xffffff80088b67ac <zxw_get_touch_rotation+0x13c>
ffffff80088b6778:      	mov	x0, x20
ffffff80088b677c:      	bl	0xffffff80091d5040 <strlen>
ffffff80088b6780:      	ldrb	w8, [x23, x0]
ffffff80088b6784:      	ldrb	w9, [x21, x8]
ffffff80088b6788:      	add	w10, w8, #0x20
ffffff80088b678c:      	tst	w9, #0x1
ffffff80088b6790:      	csel	w8, w8, w10, eq
ffffff80088b6794:      	and	w8, w8, #0xff
ffffff80088b6798:      	cmp	w8, #0x68
ffffff80088b679c:      	cset	w8, eq
ffffff80088b67a0:      	lsl	w2, w8, #4
ffffff80088b67a4:      	b	0xffffff80088b67ac <zxw_get_touch_rotation+0x13c>
ffffff80088b67a8:      	mov	w2, wzr
ffffff80088b67ac:      	mov	x0, x20
ffffff80088b67b0:      	mov	x1, xzr
ffffff80088b67b4:      	bl	0xffffff80091e5d00 <simple_strtol>
ffffff80088b67b8:      	mov	w8, #0x60b7     // =24759
ffffff80088b67bc:      	movk	w8, #0xb60b, lsl #16
ffffff80088b67c0:      	smull	x8, w0, w8
ffffff80088b67c4:      	lsr	x8, x8, #32
ffffff80088b67c8:      	add	w8, w8, w0
ffffff80088b67cc:      	asr	w9, w8, #6
ffffff80088b67d0:      	add	w8, w9, w8, lsr #31
ffffff80088b67d4:      	add	w9, w8, #0x3
ffffff80088b67d8:      	cmp	w8, #0x0
ffffff80088b67dc:      	csel	w9, w9, w8, lt
ffffff80088b67e0:      	and	w9, w9, #0xfffffffc
ffffff80088b67e4:      	sub	w8, w8, w9
ffffff80088b67e8:      	str	w8, [x22, #0x184]
ffffff80088b67ec:      	adrp	x23, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b67f0:      	ldr	w0, [x23, #0x188]
ffffff80088b67f4:      	cmn	w0, #0x8
ffffff80088b67f8:      	b.ne	0xffffff80088b6890 <zxw_get_touch_rotation+0x220>
ffffff80088b67fc:      	adrp	x0, 0xffffff8009997000 <vm_pre_emphasis+0x2183b>
ffffff80088b6800:      	adrp	x1, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b6804:      	adrp	x2, 0xffffff800a2b7000 <tmpstr+0x358>
ffffff80088b6808:      	add	x0, x0, #0x1bf
ffffff80088b680c:      	add	x1, x1, #0xe64
ffffff80088b6810:      	add	x2, x2, #0xca8
ffffff80088b6814:      	bl	0xffffff80088b5a08 <GetIniKeyString>
ffffff80088b6818:      	sub	x24, x0, #0x2
ffffff80088b681c:      	ldrb	w8, [x24, #0x2]
ffffff80088b6820:      	add	x24, x24, #0x1
ffffff80088b6824:      	ldrb	w9, [x21, x8]
ffffff80088b6828:      	tbnz	w9, #0x5, 0xffffff80088b681c <zxw_get_touch_rotation+0x1ac>
ffffff80088b682c:      	add	x20, x24, #0x1
ffffff80088b6830:      	cbz	w8, 0xffffff80088b6878 <zxw_get_touch_rotation+0x208>
ffffff80088b6834:      	mov	w2, #0xa        // =10
ffffff80088b6838:      	cmp	w8, #0x2b
ffffff80088b683c:      	b.eq	0xffffff80088b687c <zxw_get_touch_rotation+0x20c>
ffffff80088b6840:      	cmp	w8, #0x2d
ffffff80088b6844:      	b.eq	0xffffff80088b687c <zxw_get_touch_rotation+0x20c>
ffffff80088b6848:      	mov	x0, x20
ffffff80088b684c:      	bl	0xffffff80091d5040 <strlen>
ffffff80088b6850:      	ldrb	w8, [x24, x0]
ffffff80088b6854:      	ldrb	w9, [x21, x8]
ffffff80088b6858:      	add	w10, w8, #0x20
ffffff80088b685c:      	tst	w9, #0x1
ffffff80088b6860:      	csel	w8, w8, w10, eq
ffffff80088b6864:      	and	w8, w8, #0xff
ffffff80088b6868:      	cmp	w8, #0x68
ffffff80088b686c:      	cset	w8, eq
ffffff80088b6870:      	lsl	w2, w8, #4
ffffff80088b6874:      	b	0xffffff80088b687c <zxw_get_touch_rotation+0x20c>
ffffff80088b6878:      	mov	w2, wzr
ffffff80088b687c:      	mov	x0, x20
ffffff80088b6880:      	mov	x1, xzr
ffffff80088b6884:      	bl	0xffffff80091e5d00 <simple_strtol>
ffffff80088b6888:      	ldr	w8, [x22, #0x184]
ffffff80088b688c:      	str	w0, [x23, #0x188]
ffffff80088b6890:      	cmp	w0, #0x1
ffffff80088b6894:      	ccmp	w19, #0x0, #0x4, eq
ffffff80088b6898:      	ldp	x20, x19, [sp, #0x30]
ffffff80088b689c:      	ldp	x22, x21, [sp, #0x20]
ffffff80088b68a0:      	ldp	x24, x23, [sp, #0x10]
ffffff80088b68a4:      	csel	w0, w8, wzr, ne
ffffff80088b68a8:      	ldp	x29, x30, [sp], #0x40
ffffff80088b68ac:      	ret

ffffff80088b68b0 <led_blink_thread>:
ffffff80088b68b0:      	stp	x29, x30, [sp, #-0x60]!
ffffff80088b68b4:      	stp	x28, x27, [sp, #0x10]
ffffff80088b68b8:      	mov	x29, sp
ffffff80088b68bc:      	stp	x26, x25, [sp, #0x20]
ffffff80088b68c0:      	stp	x24, x23, [sp, #0x30]
ffffff80088b68c4:      	stp	x22, x21, [sp, #0x40]
ffffff80088b68c8:      	stp	x20, x19, [sp, #0x50]
ffffff80088b68cc:      	bl	0xffffff80088b6578 <zxw_get_touch_type>
ffffff80088b68d0:      	adrp	x21, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b68d4:      	adrp	x22, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b68d8:      	mov	w19, w0
ffffff80088b68dc:      	adrp	x0, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b68e0:      	add	x0, x0, #0xe75
ffffff80088b68e4:      	mov	w1, w19
ffffff80088b68e8:      	ldr	w2, [x21, #0xd0]
ffffff80088b68ec:      	ldr	w3, [x22, #0xcc]
ffffff80088b68f0:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b68f4:      	cmp	w19, #0x4
ffffff80088b68f8:      	b.ne	0xffffff80088b6a54 <led_blink_thread+0x1a4>
ffffff80088b68fc:      	mov	w28, #0xcccc    // =52428
ffffff80088b6900:      	adrp	x23, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6904:      	mov	w24, #0x14      // =20
ffffff80088b6908:      	adrp	x25, 0xffffff800a2b8000 <p_zxw_config_buffer+0x358>
ffffff80088b690c:      	movk	w28, #0xccc, lsl #16
ffffff80088b6910:      	adrp	x26, 0xffffff800a2b8000 <p_zxw_config_buffer+0x358>
ffffff80088b6914:      	adrp	x27, 0xffffff800a2b5000 <hash_table+0x14a0>
ffffff80088b6918:      	mov	w19, #0x64      // =100
ffffff80088b691c:      	b	0xffffff80088b6944 <led_blink_thread+0x94>
ffffff80088b6920:      	ldr	w0, [x22, #0xcc]
ffffff80088b6924:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b6928:      	mov	w1, wzr
ffffff80088b692c:      	bl	0xffffff8008535c30 <gpiod_set_raw_value_cansleep>
ffffff80088b6930:      	ldr	w8, [x25, #0xca8]
ffffff80088b6934:      	mov	w0, w19
ffffff80088b6938:      	add	w8, w8, #0x1
ffffff80088b693c:      	str	w8, [x25, #0xca8]
ffffff80088b6940:      	bl	0xffffff8008163100 <msleep>
ffffff80088b6944:      	ldr	w0, [x21, #0xd0]
ffffff80088b6948:      	str	w24, [x23, #0xe4]
ffffff80088b694c:      	cmp	w0, #0x1
ffffff80088b6950:      	b.lt	0xffffff80088b69c0 <led_blink_thread+0x110>
ffffff80088b6954:      	ldr	w8, [x25, #0xca8]
ffffff80088b6958:      	mov	w9, #0xcccd     // =52429
ffffff80088b695c:      	movk	w9, #0xcccc, lsl #16
ffffff80088b6960:      	mov	w10, #0x9998    // =39320
ffffff80088b6964:      	movk	w10, #0x1999, lsl #16
ffffff80088b6968:      	madd	w8, w8, w9, w10
ffffff80088b696c:      	ror	w8, w8, #0x2
ffffff80088b6970:      	cmp	w8, w28
ffffff80088b6974:      	b.hi	0xffffff80088b69c0 <led_blink_thread+0x110>
ffffff80088b6978:      	ldrb	w20, [x26, #0xcac]
ffffff80088b697c:      	eor	w8, w20, #0x1
ffffff80088b6980:      	strb	w8, [x26, #0xcac]
ffffff80088b6984:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b6988:      	mov	w1, w20
ffffff80088b698c:      	bl	0xffffff8008535c30 <gpiod_set_raw_value_cansleep>
ffffff80088b6990:      	ldr	w8, [x23, #0xe4]
ffffff80088b6994:      	cbz	w8, 0xffffff80088b69b0 <led_blink_thread+0x100>
ffffff80088b6998:      	cmp	w8, #0x63
ffffff80088b699c:      	b.ne	0xffffff80088b69c0 <led_blink_thread+0x110>
ffffff80088b69a0:      	ldr	w0, [x21, #0xd0]
ffffff80088b69a4:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b69a8:      	mov	w1, #0x1        // =1
ffffff80088b69ac:      	b	0xffffff80088b69bc <led_blink_thread+0x10c>
ffffff80088b69b0:      	ldr	w0, [x21, #0xd0]
ffffff80088b69b4:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b69b8:      	mov	w1, wzr
ffffff80088b69bc:      	bl	0xffffff8008535c30 <gpiod_set_raw_value_cansleep>
ffffff80088b69c0:      	ldr	w0, [x22, #0xcc]
ffffff80088b69c4:      	cmp	w0, #0x1
ffffff80088b69c8:      	b.lt	0xffffff80088b6930 <led_blink_thread+0x80>
ffffff80088b69cc:      	ldr	w8, [x27, #0xc78]
ffffff80088b69d0:      	cbz	w8, 0xffffff80088b69f4 <led_blink_thread+0x144>
ffffff80088b69d4:      	ldr	w9, [x23, #0xe4]
ffffff80088b69d8:      	cmp	w8, w9
ffffff80088b69dc:      	b.ne	0xffffff80088b69f4 <led_blink_thread+0x144>
ffffff80088b69e0:      	ldrb	w9, [x26, #0xcac]
ffffff80088b69e4:      	adrp	x10, 0xffffff800a2b8000 <p_zxw_config_buffer+0x358>
ffffff80088b69e8:      	mvn	w9, w9
ffffff80088b69ec:      	and	w9, w9, #0x1
ffffff80088b69f0:      	str	w9, [x10, #0xcb0]
ffffff80088b69f4:      	sub	w9, w8, #0x1
ffffff80088b69f8:      	cmp	w9, #0x61
ffffff80088b69fc:      	b.hi	0xffffff80088b6a38 <led_blink_thread+0x188>
ffffff80088b6a00:      	ldr	w9, [x25, #0xca8]
ffffff80088b6a04:      	sdiv	w10, w9, w8
ffffff80088b6a08:      	msub	w8, w10, w8, w9
ffffff80088b6a0c:      	cbnz	w8, 0xffffff80088b6930 <led_blink_thread+0x80>
ffffff80088b6a10:      	adrp	x9, 0xffffff800a2b8000 <p_zxw_config_buffer+0x358>
ffffff80088b6a14:      	ldr	w8, [x9, #0xcb0]
ffffff80088b6a18:      	cmp	w8, #0x0
ffffff80088b6a1c:      	cset	w8, eq
ffffff80088b6a20:      	cset	w20, ne
ffffff80088b6a24:      	str	w8, [x9, #0xcb0]
ffffff80088b6a28:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b6a2c:      	mov	w1, w20
ffffff80088b6a30:      	bl	0xffffff8008535c30 <gpiod_set_raw_value_cansleep>
ffffff80088b6a34:      	ldr	w8, [x27, #0xc78]
ffffff80088b6a38:      	cbz	w8, 0xffffff80088b6920 <led_blink_thread+0x70>
ffffff80088b6a3c:      	cmp	w8, #0x63
ffffff80088b6a40:      	b.ne	0xffffff80088b6930 <led_blink_thread+0x80>
ffffff80088b6a44:      	ldr	w0, [x22, #0xcc]
ffffff80088b6a48:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b6a4c:      	mov	w1, #0x1        // =1
ffffff80088b6a50:      	b	0xffffff80088b692c <led_blink_thread+0x7c>
ffffff80088b6a54:      	adrp	x19, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6a58:      	adrp	x20, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6a5c:      	adrp	x22, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6a60:      	b	0xffffff80088b6a6c <led_blink_thread+0x1bc>
ffffff80088b6a64:      	ldr	w0, [x20, #0xe4]
ffffff80088b6a68:      	bl	0xffffff8008163100 <msleep>
ffffff80088b6a6c:      	ldr	w0, [x21, #0xd0]
ffffff80088b6a70:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b6a74:      	mov	w1, wzr
ffffff80088b6a78:      	bl	0xffffff8008535c30 <gpiod_set_raw_value_cansleep>
ffffff80088b6a7c:      	ldr	w0, [x19, #0xec]
ffffff80088b6a80:      	cmp	w0, #0x1
ffffff80088b6a84:      	b.lt	0xffffff80088b6a94 <led_blink_thread+0x1e4>
ffffff80088b6a88:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b6a8c:      	mov	w1, wzr
ffffff80088b6a90:      	bl	0xffffff8008535c30 <gpiod_set_raw_value_cansleep>
ffffff80088b6a94:      	ldr	w0, [x20, #0xe4]
ffffff80088b6a98:      	bl	0xffffff8008163100 <msleep>
ffffff80088b6a9c:      	ldr	w8, [x22, #0xe0]
ffffff80088b6aa0:      	cbz	w8, 0xffffff80088b6a64 <led_blink_thread+0x1b4>
ffffff80088b6aa4:      	ldr	w0, [x21, #0xd0]
ffffff80088b6aa8:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b6aac:      	mov	w1, #0x1        // =1
ffffff80088b6ab0:      	bl	0xffffff8008535c30 <gpiod_set_raw_value_cansleep>
ffffff80088b6ab4:      	ldr	w0, [x19, #0xec]
ffffff80088b6ab8:      	cmp	w0, #0x1
ffffff80088b6abc:      	b.lt	0xffffff80088b6a64 <led_blink_thread+0x1b4>
ffffff80088b6ac0:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b6ac4:      	mov	w1, #0x1        // =1
ffffff80088b6ac8:      	bl	0xffffff8008535c30 <gpiod_set_raw_value_cansleep>
ffffff80088b6acc:      	b	0xffffff80088b6a64 <led_blink_thread+0x1b4>

ffffff80088b6ad0 <zxw_io_suspend>:
ffffff80088b6ad0:      	stp	x29, x30, [sp, #-0x20]!
ffffff80088b6ad4:      	str	x19, [sp, #0x10]
ffffff80088b6ad8:      	mov	x29, sp
ffffff80088b6adc:      	adrp	x8, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6ae0:      	ldr	w0, [x8, #0xd0]
ffffff80088b6ae4:      	adrp	x8, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6ae8:      	str	wzr, [x8, #0xe0]
ffffff80088b6aec:      	cmp	w0, #0x1
ffffff80088b6af0:      	b.lt	0xffffff80088b6b00 <zxw_io_suspend+0x30>
ffffff80088b6af4:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b6af8:      	mov	w1, wzr
ffffff80088b6afc:      	bl	0xffffff8008535c30 <gpiod_set_raw_value_cansleep>
ffffff80088b6b00:      	adrp	x8, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6b04:      	ldr	w0, [x8, #0xd4]
ffffff80088b6b08:      	cmp	w0, #0x1
ffffff80088b6b0c:      	b.lt	0xffffff80088b6b1c <zxw_io_suspend+0x4c>
ffffff80088b6b10:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b6b14:      	mov	w1, wzr
ffffff80088b6b18:      	bl	0xffffff8008535c30 <gpiod_set_raw_value_cansleep>
ffffff80088b6b1c:      	adrp	x8, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6b20:      	ldr	w0, [x8, #0xd8]
ffffff80088b6b24:      	cmp	w0, #0x1
ffffff80088b6b28:      	b.lt	0xffffff80088b6b38 <zxw_io_suspend+0x68>
ffffff80088b6b2c:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b6b30:      	mov	w1, wzr
ffffff80088b6b34:      	bl	0xffffff8008535c30 <gpiod_set_raw_value_cansleep>
ffffff80088b6b38:      	adrp	x8, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6b3c:      	ldr	w0, [x8, #0xdc]
ffffff80088b6b40:      	cmp	w0, #0x1
ffffff80088b6b44:      	b.lt	0xffffff80088b6b54 <zxw_io_suspend+0x84>
ffffff80088b6b48:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b6b4c:      	mov	w1, wzr
ffffff80088b6b50:      	bl	0xffffff8008535c30 <gpiod_set_raw_value_cansleep>
ffffff80088b6b54:      	adrp	x19, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6b58:      	adrp	x0, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b6b5c:      	add	x0, x0, #0xd74
ffffff80088b6b60:      	mov	w2, wzr
ffffff80088b6b64:      	ldr	w1, [x19, #0xe8]
ffffff80088b6b68:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b6b6c:      	ldr	w0, [x19, #0xe8]
ffffff80088b6b70:      	cmp	w0, #0x1
ffffff80088b6b74:      	b.lt	0xffffff80088b6b84 <zxw_io_suspend+0xb4>
ffffff80088b6b78:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b6b7c:      	mov	w1, wzr
ffffff80088b6b80:      	bl	0xffffff8008535c30 <gpiod_set_raw_value_cansleep>
ffffff80088b6b84:      	adrp	x0, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b6b88:      	add	x0, x0, #0xebc
ffffff80088b6b8c:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b6b90:      	adrp	x8, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6b94:      	ldr	w0, [x8, #0xec]
ffffff80088b6b98:      	cmp	w0, #0x1
ffffff80088b6b9c:      	b.lt	0xffffff80088b6bac <zxw_io_suspend+0xdc>
ffffff80088b6ba0:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b6ba4:      	mov	w1, wzr
ffffff80088b6ba8:      	bl	0xffffff8008535c30 <gpiod_set_raw_value_cansleep>
ffffff80088b6bac:      	ldr	x19, [sp, #0x10]
ffffff80088b6bb0:      	mov	w0, wzr
ffffff80088b6bb4:      	ldp	x29, x30, [sp], #0x20
ffffff80088b6bb8:      	ret
ffffff80088b6bbc:      	nop

ffffff80088b6bc0 <zxw_io_resume>:
ffffff80088b6bc0:      	stp	x29, x30, [sp, #-0x20]!
ffffff80088b6bc4:      	str	x19, [sp, #0x10]
ffffff80088b6bc8:      	mov	x29, sp
ffffff80088b6bcc:      	adrp	x8, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6bd0:      	mov	w9, #0x1        // =1
ffffff80088b6bd4:      	ldr	w0, [x8, #0xd4]
ffffff80088b6bd8:      	adrp	x8, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6bdc:      	str	w9, [x8, #0xe0]
ffffff80088b6be0:      	cmp	w0, #0x1
ffffff80088b6be4:      	b.lt	0xffffff80088b6bf4 <zxw_io_resume+0x34>
ffffff80088b6be8:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b6bec:      	mov	w1, #0x1        // =1
ffffff80088b6bf0:      	bl	0xffffff8008535c30 <gpiod_set_raw_value_cansleep>
ffffff80088b6bf4:      	adrp	x8, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6bf8:      	ldr	w0, [x8, #0xd8]
ffffff80088b6bfc:      	cmp	w0, #0x1
ffffff80088b6c00:      	b.lt	0xffffff80088b6c10 <zxw_io_resume+0x50>
ffffff80088b6c04:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b6c08:      	mov	w1, #0x1        // =1
ffffff80088b6c0c:      	bl	0xffffff8008535c30 <gpiod_set_raw_value_cansleep>
ffffff80088b6c10:      	adrp	x8, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6c14:      	ldr	w0, [x8, #0xdc]
ffffff80088b6c18:      	cmp	w0, #0x1
ffffff80088b6c1c:      	b.lt	0xffffff80088b6c2c <zxw_io_resume+0x6c>
ffffff80088b6c20:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b6c24:      	mov	w1, #0x1        // =1
ffffff80088b6c28:      	bl	0xffffff8008535c30 <gpiod_set_raw_value_cansleep>
ffffff80088b6c2c:      	adrp	x19, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6c30:      	adrp	x0, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b6c34:      	add	x0, x0, #0xd74
ffffff80088b6c38:      	mov	w2, #0x1        // =1
ffffff80088b6c3c:      	ldr	w1, [x19, #0xe8]
ffffff80088b6c40:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b6c44:      	ldr	w0, [x19, #0xe8]
ffffff80088b6c48:      	cmp	w0, #0x1
ffffff80088b6c4c:      	b.lt	0xffffff80088b6c5c <zxw_io_resume+0x9c>
ffffff80088b6c50:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b6c54:      	mov	w1, #0x1        // =1
ffffff80088b6c58:      	bl	0xffffff8008535c30 <gpiod_set_raw_value_cansleep>
ffffff80088b6c5c:      	adrp	x0, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b6c60:      	add	x0, x0, #0xee8
ffffff80088b6c64:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b6c68:      	ldr	x19, [sp, #0x10]
ffffff80088b6c6c:      	mov	w0, wzr
ffffff80088b6c70:      	ldp	x29, x30, [sp], #0x20
ffffff80088b6c74:      	ret

ffffff80088b6c78 <zxw_read>:
ffffff80088b6c78:      	sub	sp, sp, #0x60
ffffff80088b6c7c:      	stp	x29, x30, [sp, #0x30]
ffffff80088b6c80:      	add	x29, sp, #0x30
ffffff80088b6c84:      	str	x21, [sp, #0x40]
ffffff80088b6c88:      	stp	x20, x19, [sp, #0x50]
ffffff80088b6c8c:      	adrp	x8, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff80088b6c90:      	adrp	x21, 0xffffff800a2b5000 <hash_table+0x14a0>
ffffff80088b6c94:      	mov	x19, x1
ffffff80088b6c98:      	ldr	x8, [x8, #0xf08]
ffffff80088b6c9c:      	stur	x8, [x29, #-0x8]
ffffff80088b6ca0:      	ldr	w8, [x21, #0xc94]
ffffff80088b6ca4:      	cbnz	w8, 0xffffff80088b6d08 <zxw_read+0x90>
ffffff80088b6ca8:      	mov	x0, sp
ffffff80088b6cac:      	mov	w1, wzr
ffffff80088b6cb0:      	bl	0xffffff8008123e48 <init_wait_entry>
ffffff80088b6cb4:      	adrp	x0, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6cb8:      	mov	x1, sp
ffffff80088b6cbc:      	add	x0, x0, #0xf8
ffffff80088b6cc0:      	mov	w2, #0x1        // =1
ffffff80088b6cc4:      	bl	0xffffff8008123ec8 <prepare_to_wait_event>
ffffff80088b6cc8:      	ldr	w8, [x21, #0xc94]
ffffff80088b6ccc:      	cbnz	w8, 0xffffff80088b6cf8 <zxw_read+0x80>
ffffff80088b6cd0:      	adrp	x20, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6cd4:      	add	x20, x20, #0xf8
ffffff80088b6cd8:      	cbnz	x0, 0xffffff80088b6d08 <zxw_read+0x90>
ffffff80088b6cdc:      	bl	0xffffff80091f00c8 <schedule>
ffffff80088b6ce0:      	mov	x1, sp
ffffff80088b6ce4:      	mov	x0, x20
ffffff80088b6ce8:      	mov	w2, #0x1        // =1
ffffff80088b6cec:      	bl	0xffffff8008123ec8 <prepare_to_wait_event>
ffffff80088b6cf0:      	ldr	w8, [x21, #0xc94]
ffffff80088b6cf4:      	cbz	w8, 0xffffff80088b6cd8 <zxw_read+0x60>
ffffff80088b6cf8:      	adrp	x0, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6cfc:      	mov	x1, sp
ffffff80088b6d00:      	add	x0, x0, #0xf8
ffffff80088b6d04:      	bl	0xffffff8008124150 <finish_wait>
ffffff80088b6d08:      	mrs	x8, SP_EL0
ffffff80088b6d0c:      	ldrb	w11, [x8, #0x6e]
ffffff80088b6d10:      	ldr	x10, [x8, #0x40]
ffffff80088b6d14:      	lsl	x9, x19, #8
ffffff80088b6d18:      	tbnz	w11, #0x5, 0xffffff80088b6d28 <zxw_read+0xb0>
ffffff80088b6d1c:      	ldr	x12, [x8]
ffffff80088b6d20:      	mov	x11, x19
ffffff80088b6d24:      	tbz	w12, #0x18, 0xffffff80088b6d2c <zxw_read+0xb4>
ffffff80088b6d28:      	and	x11, x19, x9, asr #8
ffffff80088b6d2c:      	adds	x11, x11, #0x4
ffffff80088b6d30:      	csel	x10, xzr, x10, hi
ffffff80088b6d34:      	csinv	x11, x11, xzr, lo
ffffff80088b6d38:      	sbcs	xzr, x11, x10
ffffff80088b6d3c:      	cset	x11, ls
ffffff80088b6d40:      	cbz	x11, 0xffffff80088b6d6c <zxw_read+0xf4>
ffffff80088b6d44:      	adrp	x1, 0xffffff800a2b5000 <hash_table+0x14a0>
ffffff80088b6d48:      	mov	w2, #0x4        // =4
ffffff80088b6d4c:      	add	x1, x1, #0xc98
ffffff80088b6d50:      	ldr	x8, [x8, #0x40]
ffffff80088b6d54:      	and	x9, x19, x9, asr #8
ffffff80088b6d58:      	bics	xzr, x9, x8
ffffff80088b6d5c:      	csel	x0, x19, xzr, eq
ffffff80088b6d60:      	csdb
ffffff80088b6d64:      	bl	0xffffff80091d4400 <__arch_copy_to_user>
ffffff80088b6d68:      	cbz	w0, 0xffffff80088b6d74 <zxw_read+0xfc>
ffffff80088b6d6c:      	mov	x0, xzr
ffffff80088b6d70:      	b	0xffffff80088b6d7c <zxw_read+0x104>
ffffff80088b6d74:      	mov	w0, #0x4        // =4
ffffff80088b6d78:      	str	wzr, [x21, #0xc94]
ffffff80088b6d7c:      	adrp	x9, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff80088b6d80:      	ldur	x8, [x29, #-0x8]
ffffff80088b6d84:      	ldr	x9, [x9, #0xf08]
ffffff80088b6d88:      	cmp	x9, x8
ffffff80088b6d8c:      	b.ne	0xffffff80088b6da4 <zxw_read+0x12c>
ffffff80088b6d90:      	ldp	x20, x19, [sp, #0x50]
ffffff80088b6d94:      	ldr	x21, [sp, #0x40]
ffffff80088b6d98:      	ldp	x29, x30, [sp, #0x30]
ffffff80088b6d9c:      	add	sp, sp, #0x60
ffffff80088b6da0:      	ret
ffffff80088b6da4:      	bl	0xffffff80080bd628 <__stack_chk_fail>

ffffff80088b6da8 <zxw_write>:
ffffff80088b6da8:      	sub	sp, sp, #0x30
ffffff80088b6dac:      	stp	x29, x30, [sp, #0x10]
ffffff80088b6db0:      	add	x29, sp, #0x10
ffffff80088b6db4:      	str	x19, [sp, #0x20]
ffffff80088b6db8:      	adrp	x8, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff80088b6dbc:      	mov	x19, x2
ffffff80088b6dc0:      	mov	w12, #-0x1      // =-1
ffffff80088b6dc4:      	lsl	x9, x1, #8
ffffff80088b6dc8:      	ldr	x8, [x8, #0xf08]
ffffff80088b6dcc:      	str	x8, [sp, #0x8]
ffffff80088b6dd0:      	mrs	x8, SP_EL0
ffffff80088b6dd4:      	ldrb	w11, [x8, #0x6e]
ffffff80088b6dd8:      	ldr	x10, [x8, #0x40]
ffffff80088b6ddc:      	str	w12, [sp, #0x4]
ffffff80088b6de0:      	tbnz	w11, #0x5, 0xffffff80088b6df0 <zxw_write+0x48>
ffffff80088b6de4:      	ldr	x12, [x8]
ffffff80088b6de8:      	mov	x11, x1
ffffff80088b6dec:      	tbz	w12, #0x18, 0xffffff80088b6df4 <zxw_write+0x4c>
ffffff80088b6df0:      	and	x11, x1, x9, asr #8
ffffff80088b6df4:      	adds	x11, x11, #0x4
ffffff80088b6df8:      	csel	x10, xzr, x10, hi
ffffff80088b6dfc:      	csinv	x11, x11, xzr, lo
ffffff80088b6e00:      	sbcs	xzr, x11, x10
ffffff80088b6e04:      	cset	x11, ls
ffffff80088b6e08:      	cbz	x11, 0xffffff80088b6e4c <zxw_write+0xa4>
ffffff80088b6e0c:      	ldr	x10, [x8, #0x40]
ffffff80088b6e10:      	and	x9, x1, x9, asr #8
ffffff80088b6e14:      	bics	xzr, x9, x10
ffffff80088b6e18:      	csel	x8, x1, xzr, eq
ffffff80088b6e1c:      	add	x0, sp, #0x4
ffffff80088b6e20:      	mov	x1, x8
ffffff80088b6e24:      	mov	w2, #0x4        // =4
ffffff80088b6e28:      	csdb
ffffff80088b6e2c:      	bl	0xffffff80091d3d80 <__arch_copy_from_user>
ffffff80088b6e30:      	cbnz	x0, 0xffffff80088b6e54 <zxw_write+0xac>
ffffff80088b6e34:      	ldr	w8, [sp, #0x4]
ffffff80088b6e38:      	tbnz	w8, #0x1f, 0xffffff80088b6e74 <zxw_write+0xcc>
ffffff80088b6e3c:      	and	w2, w8, #0xffff
ffffff80088b6e40:      	ubfx	w1, w8, #16, #13
ffffff80088b6e44:      	lsr	w0, w8, #29
ffffff80088b6e48:      	b	0xffffff80088b6e80 <zxw_write+0xd8>
ffffff80088b6e4c:      	mov	w2, #0x4        // =4
ffffff80088b6e50:      	b	0xffffff80088b6e58 <zxw_write+0xb0>
ffffff80088b6e54:      	mov	x2, x0
ffffff80088b6e58:      	add	x8, sp, #0x4
ffffff80088b6e5c:      	mov	w1, wzr
ffffff80088b6e60:      	sub	x8, x8, x2
ffffff80088b6e64:      	add	x0, x8, #0x4
ffffff80088b6e68:      	bl	0xffffff80091d4d00 <memset>
ffffff80088b6e6c:      	ldr	w8, [sp, #0x4]
ffffff80088b6e70:      	tbz	w8, #0x1f, 0xffffff80088b6e3c <zxw_write+0x94>
ffffff80088b6e74:      	mov	w1, #-0x1       // =-1
ffffff80088b6e78:      	ubfx	w0, w8, #29, #2
ffffff80088b6e7c:      	mov	w2, w1
ffffff80088b6e80:      	bl	0xffffff8008a88fe0 <serial_report_value>
ffffff80088b6e84:      	adrp	x9, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff80088b6e88:      	ldr	x8, [sp, #0x8]
ffffff80088b6e8c:      	ldr	x9, [x9, #0xf08]
ffffff80088b6e90:      	cmp	x9, x8
ffffff80088b6e94:      	b.ne	0xffffff80088b6eac <zxw_write+0x104>
ffffff80088b6e98:      	mov	x0, x19
ffffff80088b6e9c:      	ldr	x19, [sp, #0x20]
ffffff80088b6ea0:      	ldp	x29, x30, [sp, #0x10]
ffffff80088b6ea4:      	add	sp, sp, #0x30
ffffff80088b6ea8:      	ret
ffffff80088b6eac:      	bl	0xffffff80080bd628 <__stack_chk_fail>

ffffff80088b6eb0 <zxw_ioctl>:
ffffff80088b6eb0:      	stp	x29, x30, [sp, #-0x10]!
ffffff80088b6eb4:      	mov	x29, sp
ffffff80088b6eb8:      	adrp	x0, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b6ebc:      	add	x0, x0, #0xf1a
ffffff80088b6ec0:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b6ec4:      	mov	x0, #-0x19      // =-25
ffffff80088b6ec8:      	ldp	x29, x30, [sp], #0x10
ffffff80088b6ecc:      	ret

ffffff80088b6ed0 <zxw_open>:
ffffff80088b6ed0:      	mov	w0, wzr
ffffff80088b6ed4:      	ret

ffffff80088b6ed8 <zxw_release>:
ffffff80088b6ed8:      	mov	w0, wzr
ffffff80088b6edc:      	ret

ffffff80088b6ee0 <zxw_io_probe>:
ffffff80088b6ee0:      	stp	x29, x30, [sp, #-0x40]!
ffffff80088b6ee4:      	stp	x24, x23, [sp, #0x10]
ffffff80088b6ee8:      	mov	x29, sp
ffffff80088b6eec:      	stp	x22, x21, [sp, #0x20]
ffffff80088b6ef0:      	stp	x20, x19, [sp, #0x30]
ffffff80088b6ef4:      	mov	x19, x0
ffffff80088b6ef8:      	adrp	x0, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b6efc:      	add	x0, x0, #0xf27
ffffff80088b6f00:      	mov	x1, xzr
ffffff80088b6f04:      	bl	0xffffff80091dcf90 <kobject_create_and_add>
ffffff80088b6f08:      	mov	x20, x0
ffffff80088b6f0c:      	adrp	x0, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6f10:      	add	x0, x0, #0x110
ffffff80088b6f14:      	bl	0xffffff8008653c48 <misc_register>
ffffff80088b6f18:      	adrp	x1, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6f1c:      	mov	x0, x20
ffffff80088b6f20:      	add	x1, x1, #0x330
ffffff80088b6f24:      	mov	x2, xzr
ffffff80088b6f28:      	bl	0xffffff8008327ca0 <sysfs_create_file_ns>
ffffff80088b6f2c:      	adrp	x21, 0xffffff800a2b5000 <hash_table+0x14a0>
ffffff80088b6f30:      	tbnz	w0, #0x1f, 0xffffff80088b7434 <zxw_io_probe+0x554>
ffffff80088b6f34:      	adrp	x1, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6f38:      	mov	x0, x20
ffffff80088b6f3c:      	add	x1, x1, #0x350
ffffff80088b6f40:      	mov	x2, xzr
ffffff80088b6f44:      	bl	0xffffff8008327ca0 <sysfs_create_file_ns>
ffffff80088b6f48:      	tbnz	w0, #0x1f, 0xffffff80088b7434 <zxw_io_probe+0x554>
ffffff80088b6f4c:      	adrp	x1, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6f50:      	mov	x0, x20
ffffff80088b6f54:      	add	x1, x1, #0x370
ffffff80088b6f58:      	mov	x2, xzr
ffffff80088b6f5c:      	bl	0xffffff8008327ca0 <sysfs_create_file_ns>
ffffff80088b6f60:      	tbnz	w0, #0x1f, 0xffffff80088b7434 <zxw_io_probe+0x554>
ffffff80088b6f64:      	adrp	x1, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6f68:      	mov	x0, x20
ffffff80088b6f6c:      	add	x1, x1, #0x390
ffffff80088b6f70:      	mov	x2, xzr
ffffff80088b6f74:      	bl	0xffffff8008327ca0 <sysfs_create_file_ns>
ffffff80088b6f78:      	tbnz	w0, #0x1f, 0xffffff80088b7434 <zxw_io_probe+0x554>
ffffff80088b6f7c:      	adrp	x1, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6f80:      	mov	x0, x20
ffffff80088b6f84:      	add	x1, x1, #0x3b0
ffffff80088b6f88:      	mov	x2, xzr
ffffff80088b6f8c:      	bl	0xffffff8008327ca0 <sysfs_create_file_ns>
ffffff80088b6f90:      	tbnz	w0, #0x1f, 0xffffff80088b7434 <zxw_io_probe+0x554>
ffffff80088b6f94:      	adrp	x1, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6f98:      	mov	x0, x20
ffffff80088b6f9c:      	add	x1, x1, #0x3d0
ffffff80088b6fa0:      	mov	x2, xzr
ffffff80088b6fa4:      	bl	0xffffff8008327ca0 <sysfs_create_file_ns>
ffffff80088b6fa8:      	tbnz	w0, #0x1f, 0xffffff80088b7434 <zxw_io_probe+0x554>
ffffff80088b6fac:      	adrp	x1, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6fb0:      	mov	x0, x20
ffffff80088b6fb4:      	add	x1, x1, #0x3f0
ffffff80088b6fb8:      	mov	x2, xzr
ffffff80088b6fbc:      	bl	0xffffff8008327ca0 <sysfs_create_file_ns>
ffffff80088b6fc0:      	tbnz	w0, #0x1f, 0xffffff80088b7434 <zxw_io_probe+0x554>
ffffff80088b6fc4:      	ldr	x0, [x19, #0x288]
ffffff80088b6fc8:      	adrp	x1, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b6fcc:      	add	x1, x1, #0xf32
ffffff80088b6fd0:      	mov	w2, wzr
ffffff80088b6fd4:      	mov	x3, xzr
ffffff80088b6fd8:      	bl	0xffffff80085389a8 <of_get_named_gpio_flags>
ffffff80088b6fdc:      	mov	w1, w0
ffffff80088b6fe0:      	adrp	x22, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b6fe4:      	cmp	w0, #0x500
ffffff80088b6fe8:      	str	w0, [x22, #0xd0]
ffffff80088b6fec:      	b.hs	0xffffff80088b7024 <zxw_io_probe+0x144>
ffffff80088b6ff0:      	mov	w0, w1
ffffff80088b6ff4:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b6ff8:      	mov	w1, wzr
ffffff80088b6ffc:      	bl	0xffffff8008534490 <gpiod_direction_output_raw>
ffffff80088b7000:      	cbz	w0, 0xffffff80088b7030 <zxw_io_probe+0x150>
ffffff80088b7004:      	adrp	x0, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b7008:      	add	x0, x0, #0xf69
ffffff80088b700c:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b7010:      	ldr	w0, [x22, #0xd0]
ffffff80088b7014:      	bl	0xffffff80085385e8 <gpio_free>
ffffff80088b7018:      	mov	w8, #-0x1       // =-1
ffffff80088b701c:      	str	w8, [x22, #0xd0]
ffffff80088b7020:      	b	0xffffff80088b7030 <zxw_io_probe+0x150>
ffffff80088b7024:      	adrp	x0, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b7028:      	add	x0, x0, #0xf41
ffffff80088b702c:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b7030:      	ldr	x0, [x19, #0x288]
ffffff80088b7034:      	adrp	x1, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b7038:      	add	x1, x1, #0xf94
ffffff80088b703c:      	mov	w2, wzr
ffffff80088b7040:      	mov	x3, xzr
ffffff80088b7044:      	bl	0xffffff80085389a8 <of_get_named_gpio_flags>
ffffff80088b7048:      	mov	w1, w0
ffffff80088b704c:      	adrp	x23, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b7050:      	cmp	w0, #0x500
ffffff80088b7054:      	str	w0, [x23, #0xcc]
ffffff80088b7058:      	b.hs	0xffffff80088b7090 <zxw_io_probe+0x1b0>
ffffff80088b705c:      	mov	w0, w1
ffffff80088b7060:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b7064:      	mov	w1, wzr
ffffff80088b7068:      	bl	0xffffff8008534490 <gpiod_direction_output_raw>
ffffff80088b706c:      	cbz	w0, 0xffffff80088b709c <zxw_io_probe+0x1bc>
ffffff80088b7070:      	adrp	x0, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b7074:      	add	x0, x0, #0xfcd
ffffff80088b7078:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b707c:      	ldr	w0, [x23, #0xcc]
ffffff80088b7080:      	bl	0xffffff80085385e8 <gpio_free>
ffffff80088b7084:      	mov	w8, #-0x1       // =-1
ffffff80088b7088:      	str	w8, [x23, #0xcc]
ffffff80088b708c:      	b	0xffffff80088b709c <zxw_io_probe+0x1bc>
ffffff80088b7090:      	adrp	x0, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b7094:      	add	x0, x0, #0xfa4
ffffff80088b7098:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b709c:      	ldr	w8, [x22, #0xd0]
ffffff80088b70a0:      	cmp	w8, #0x1
ffffff80088b70a4:      	b.lt	0xffffff80088b70d0 <zxw_io_probe+0x1f0>
ffffff80088b70a8:      	adrp	x0, 0xffffff80088b6000 <zxw_get_touch_mirror+0x90>
ffffff80088b70ac:      	adrp	x3, 0xffffff80099bc000 <a6xx_gmu_dtcm_registers+0xb070>
ffffff80088b70b0:      	add	x0, x0, #0x8b0
ffffff80088b70b4:      	mov	w2, #-0x1       // =-1
ffffff80088b70b8:      	add	x3, x3, #0xff9
ffffff80088b70bc:      	mov	x1, xzr
ffffff80088b70c0:      	bl	0xffffff80080e7dd0 <kthread_create_on_node>
ffffff80088b70c4:      	cmn	x0, #0x1, lsl #12 // =0x1000
ffffff80088b70c8:      	b.hi	0xffffff80088b70d0 <zxw_io_probe+0x1f0>
ffffff80088b70cc:      	bl	0xffffff80080f91f0 <wake_up_process>
ffffff80088b70d0:      	ldr	x0, [x19, #0x288]
ffffff80088b70d4:      	adrp	x1, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b70d8:      	add	x1, x1, #0xa
ffffff80088b70dc:      	mov	w2, wzr
ffffff80088b70e0:      	mov	x3, xzr
ffffff80088b70e4:      	bl	0xffffff80085389a8 <of_get_named_gpio_flags>
ffffff80088b70e8:      	ldr	x8, [x19, #0x288]
ffffff80088b70ec:      	adrp	x24, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b70f0:      	adrp	x1, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b70f4:      	mov	w2, wzr
ffffff80088b70f8:      	add	x1, x1, #0x1d
ffffff80088b70fc:      	mov	x3, xzr
ffffff80088b7100:      	str	w0, [x24, #0xd4]
ffffff80088b7104:      	mov	x0, x8
ffffff80088b7108:      	bl	0xffffff80085389a8 <of_get_named_gpio_flags>
ffffff80088b710c:      	ldr	x8, [x19, #0x288]
ffffff80088b7110:      	adrp	x23, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b7114:      	adrp	x1, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b7118:      	mov	w2, wzr
ffffff80088b711c:      	add	x1, x1, #0x30
ffffff80088b7120:      	mov	x3, xzr
ffffff80088b7124:      	str	w0, [x23, #0xd8]
ffffff80088b7128:      	mov	x0, x8
ffffff80088b712c:      	bl	0xffffff80085389a8 <of_get_named_gpio_flags>
ffffff80088b7130:      	ldr	w1, [x24, #0xd4]
ffffff80088b7134:      	adrp	x22, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b7138:      	str	w0, [x22, #0xdc]
ffffff80088b713c:      	cmp	w1, #0x500
ffffff80088b7140:      	b.lo	0xffffff80088b7150 <zxw_io_probe+0x270>
ffffff80088b7144:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b7148:      	add	x0, x0, #0x43
ffffff80088b714c:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b7150:      	ldr	w1, [x23, #0xd8]
ffffff80088b7154:      	cmp	w1, #0x500
ffffff80088b7158:      	b.lo	0xffffff80088b7168 <zxw_io_probe+0x288>
ffffff80088b715c:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b7160:      	add	x0, x0, #0x5c
ffffff80088b7164:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b7168:      	ldr	w1, [x22, #0xdc]
ffffff80088b716c:      	cmp	w1, #0x500
ffffff80088b7170:      	b.lo	0xffffff80088b7180 <zxw_io_probe+0x2a0>
ffffff80088b7174:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b7178:      	add	x0, x0, #0x88
ffffff80088b717c:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b7180:      	ldr	w0, [x24, #0xd4]
ffffff80088b7184:      	cmp	w0, #0x1
ffffff80088b7188:      	b.lt	0xffffff80088b71b8 <zxw_io_probe+0x2d8>
ffffff80088b718c:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b7190:      	mov	w1, #0x1        // =1
ffffff80088b7194:      	bl	0xffffff8008534490 <gpiod_direction_output_raw>
ffffff80088b7198:      	cbz	w0, 0xffffff80088b71b8 <zxw_io_probe+0x2d8>
ffffff80088b719c:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b71a0:      	add	x0, x0, #0xb4
ffffff80088b71a4:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b71a8:      	ldr	w0, [x24, #0xd4]
ffffff80088b71ac:      	bl	0xffffff80085385e8 <gpio_free>
ffffff80088b71b0:      	mov	w8, #-0x1       // =-1
ffffff80088b71b4:      	str	w8, [x24, #0xd4]
ffffff80088b71b8:      	ldr	w0, [x23, #0xd8]
ffffff80088b71bc:      	cmp	w0, #0x1
ffffff80088b71c0:      	b.lt	0xffffff80088b71f0 <zxw_io_probe+0x310>
ffffff80088b71c4:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b71c8:      	mov	w1, #0x1        // =1
ffffff80088b71cc:      	bl	0xffffff8008534490 <gpiod_direction_output_raw>
ffffff80088b71d0:      	cbz	w0, 0xffffff80088b71f0 <zxw_io_probe+0x310>
ffffff80088b71d4:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b71d8:      	add	x0, x0, #0xe3
ffffff80088b71dc:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b71e0:      	ldr	w0, [x23, #0xd8]
ffffff80088b71e4:      	bl	0xffffff80085385e8 <gpio_free>
ffffff80088b71e8:      	mov	w8, #-0x1       // =-1
ffffff80088b71ec:      	str	w8, [x23, #0xd8]
ffffff80088b71f0:      	ldr	w0, [x22, #0xdc]
ffffff80088b71f4:      	cmp	w0, #0x1
ffffff80088b71f8:      	b.lt	0xffffff80088b7228 <zxw_io_probe+0x348>
ffffff80088b71fc:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b7200:      	mov	w1, #0x1        // =1
ffffff80088b7204:      	bl	0xffffff8008534490 <gpiod_direction_output_raw>
ffffff80088b7208:      	cbz	w0, 0xffffff80088b7228 <zxw_io_probe+0x348>
ffffff80088b720c:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b7210:      	add	x0, x0, #0xe3
ffffff80088b7214:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b7218:      	ldr	w0, [x22, #0xdc]
ffffff80088b721c:      	bl	0xffffff80085385e8 <gpio_free>
ffffff80088b7220:      	mov	w8, #-0x1       // =-1
ffffff80088b7224:      	str	w8, [x22, #0xdc]
ffffff80088b7228:      	ldr	w0, [x24, #0xd4]
ffffff80088b722c:      	cmp	w0, #0x1
ffffff80088b7230:      	b.lt	0xffffff80088b7260 <zxw_io_probe+0x380>
ffffff80088b7234:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b7238:      	mov	w1, wzr
ffffff80088b723c:      	bl	0xffffff8008535c30 <gpiod_set_raw_value_cansleep>
ffffff80088b7240:      	mov	w0, #0xc8       // =200
ffffff80088b7244:      	bl	0xffffff8008163100 <msleep>
ffffff80088b7248:      	ldr	w0, [x24, #0xd4]
ffffff80088b724c:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b7250:      	mov	w1, #0x1        // =1
ffffff80088b7254:      	bl	0xffffff8008535c30 <gpiod_set_raw_value_cansleep>
ffffff80088b7258:      	mov	w0, #0x64       // =100
ffffff80088b725c:      	bl	0xffffff8008163100 <msleep>
ffffff80088b7260:      	ldr	w0, [x23, #0xd8]
ffffff80088b7264:      	cmp	w0, #0x1
ffffff80088b7268:      	b.lt	0xffffff80088b7298 <zxw_io_probe+0x3b8>
ffffff80088b726c:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b7270:      	mov	w1, wzr
ffffff80088b7274:      	bl	0xffffff8008535c30 <gpiod_set_raw_value_cansleep>
ffffff80088b7278:      	mov	w0, #0xc8       // =200
ffffff80088b727c:      	bl	0xffffff8008163100 <msleep>
ffffff80088b7280:      	ldr	w0, [x23, #0xd8]
ffffff80088b7284:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b7288:      	mov	w1, #0x1        // =1
ffffff80088b728c:      	bl	0xffffff8008535c30 <gpiod_set_raw_value_cansleep>
ffffff80088b7290:      	mov	w0, #0x64       // =100
ffffff80088b7294:      	bl	0xffffff8008163100 <msleep>
ffffff80088b7298:      	ldr	w0, [x22, #0xdc]
ffffff80088b729c:      	cmp	w0, #0x1
ffffff80088b72a0:      	b.lt	0xffffff80088b72d0 <zxw_io_probe+0x3f0>
ffffff80088b72a4:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b72a8:      	mov	w1, wzr
ffffff80088b72ac:      	bl	0xffffff8008535c30 <gpiod_set_raw_value_cansleep>
ffffff80088b72b0:      	mov	w0, #0xc8       // =200
ffffff80088b72b4:      	bl	0xffffff8008163100 <msleep>
ffffff80088b72b8:      	ldr	w0, [x22, #0xdc]
ffffff80088b72bc:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b72c0:      	mov	w1, #0x1        // =1
ffffff80088b72c4:      	bl	0xffffff8008535c30 <gpiod_set_raw_value_cansleep>
ffffff80088b72c8:      	mov	w0, #0x64       // =100
ffffff80088b72cc:      	bl	0xffffff8008163100 <msleep>
ffffff80088b72d0:      	ldr	x0, [x19, #0x288]
ffffff80088b72d4:      	adrp	x1, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b72d8:      	add	x1, x1, #0x112
ffffff80088b72dc:      	mov	w2, wzr
ffffff80088b72e0:      	mov	x3, xzr
ffffff80088b72e4:      	bl	0xffffff80085389a8 <of_get_named_gpio_flags>
ffffff80088b72e8:      	mov	w1, w0
ffffff80088b72ec:      	adrp	x22, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b72f0:      	cmp	w0, #0x500
ffffff80088b72f4:      	str	w0, [x22, #0xe8]
ffffff80088b72f8:      	b.hs	0xffffff80088b7330 <zxw_io_probe+0x450>
ffffff80088b72fc:      	mov	w0, w1
ffffff80088b7300:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b7304:      	mov	w1, wzr
ffffff80088b7308:      	bl	0xffffff8008534490 <gpiod_direction_output_raw>
ffffff80088b730c:      	cbz	w0, 0xffffff80088b733c <zxw_io_probe+0x45c>
ffffff80088b7310:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b7314:      	add	x0, x0, #0x149
ffffff80088b7318:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b731c:      	ldr	w0, [x22, #0xe8]
ffffff80088b7320:      	bl	0xffffff80085385e8 <gpio_free>
ffffff80088b7324:      	mov	w8, #-0x1       // =-1
ffffff80088b7328:      	str	w8, [x22, #0xe8]
ffffff80088b732c:      	b	0xffffff80088b733c <zxw_io_probe+0x45c>
ffffff80088b7330:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b7334:      	add	x0, x0, #0x121
ffffff80088b7338:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b733c:      	ldr	x0, [x19, #0x288]
ffffff80088b7340:      	adrp	x1, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b7344:      	add	x1, x1, #0x174
ffffff80088b7348:      	mov	w2, wzr
ffffff80088b734c:      	mov	x3, xzr
ffffff80088b7350:      	bl	0xffffff80085389a8 <of_get_named_gpio_flags>
ffffff80088b7354:      	mov	w1, w0
ffffff80088b7358:      	adrp	x22, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b735c:      	cmp	w0, #0x500
ffffff80088b7360:      	str	w0, [x22, #0xec]
ffffff80088b7364:      	b.hs	0xffffff80088b739c <zxw_io_probe+0x4bc>
ffffff80088b7368:      	mov	w0, w1
ffffff80088b736c:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b7370:      	mov	w1, wzr
ffffff80088b7374:      	bl	0xffffff8008534490 <gpiod_direction_output_raw>
ffffff80088b7378:      	cbz	w0, 0xffffff80088b73a8 <zxw_io_probe+0x4c8>
ffffff80088b737c:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b7380:      	add	x0, x0, #0x1b3
ffffff80088b7384:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b7388:      	ldr	w0, [x22, #0xec]
ffffff80088b738c:      	bl	0xffffff80085385e8 <gpio_free>
ffffff80088b7390:      	mov	w8, #-0x1       // =-1
ffffff80088b7394:      	str	w8, [x22, #0xec]
ffffff80088b7398:      	b	0xffffff80088b73c8 <zxw_io_probe+0x4e8>
ffffff80088b739c:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b73a0:      	add	x0, x0, #0x187
ffffff80088b73a4:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b73a8:      	ldr	w0, [x22, #0xec]
ffffff80088b73ac:      	cmp	w0, #0x4ff
ffffff80088b73b0:      	b.hi	0xffffff80088b73c8 <zxw_io_probe+0x4e8>
ffffff80088b73b4:      	cmp	w0, #0x1
ffffff80088b73b8:      	b.lt	0xffffff80088b73c8 <zxw_io_probe+0x4e8>
ffffff80088b73bc:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b73c0:      	mov	w1, #0x1        // =1
ffffff80088b73c4:      	bl	0xffffff8008535c30 <gpiod_set_raw_value_cansleep>
ffffff80088b73c8:      	ldr	x0, [x19, #0x288]
ffffff80088b73cc:      	adrp	x1, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b73d0:      	add	x1, x1, #0x1e2
ffffff80088b73d4:      	mov	w2, wzr
ffffff80088b73d8:      	mov	x3, xzr
ffffff80088b73dc:      	bl	0xffffff80085389a8 <of_get_named_gpio_flags>
ffffff80088b73e0:      	adrp	x8, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b73e4:      	cmp	w0, #0x500
ffffff80088b73e8:      	str	w0, [x8, #0xf0]
ffffff80088b73ec:      	b.lo	0xffffff80088b7400 <zxw_io_probe+0x520>
ffffff80088b73f0:      	mov	w1, w0
ffffff80088b73f4:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b73f8:      	add	x0, x0, #0x187
ffffff80088b73fc:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b7400:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b7404:      	mov	x1, xzr
ffffff80088b7408:      	add	x0, x0, #0x1f1
ffffff80088b740c:      	bl	0xffffff80091dcf90 <kobject_create_and_add>
ffffff80088b7410:      	str	x0, [x21, #0xca0]
ffffff80088b7414:      	cbz	x0, 0xffffff80088b74b0 <zxw_io_probe+0x5d0>
ffffff80088b7418:      	adrp	x1, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b741c:      	add	x1, x1, #0x410
ffffff80088b7420:      	bl	0xffffff8008328c58 <sysfs_create_group>
ffffff80088b7424:      	cbz	w0, 0xffffff80088b7460 <zxw_io_probe+0x580>
ffffff80088b7428:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b742c:      	add	x0, x0, #0x202
ffffff80088b7430:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b7434:      	ldr	x0, [x21, #0xca0]
ffffff80088b7438:      	cbz	x0, 0xffffff80088b7440 <zxw_io_probe+0x560>
ffffff80088b743c:      	bl	0xffffff80091dcc98 <kobject_del>
ffffff80088b7440:      	mov	x0, x20
ffffff80088b7444:      	bl	0xffffff80091dcc98 <kobject_del>
ffffff80088b7448:      	ldp	x20, x19, [sp, #0x30]
ffffff80088b744c:      	mov	w0, wzr
ffffff80088b7450:      	ldp	x22, x21, [sp, #0x20]
ffffff80088b7454:      	ldp	x24, x23, [sp, #0x10]
ffffff80088b7458:      	ldp	x29, x30, [sp], #0x40
ffffff80088b745c:      	ret
ffffff80088b7460:      	adrp	x0, 0xffffff8009997000 <vm_pre_emphasis+0x2183b>
ffffff80088b7464:      	adrp	x1, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b7468:      	adrp	x2, 0xffffff800a2b7000 <tmpstr+0x358>
ffffff80088b746c:      	add	x0, x0, #0x1bf
ffffff80088b7470:      	add	x1, x1, #0x227
ffffff80088b7474:      	add	x2, x2, #0xca8
ffffff80088b7478:      	bl	0xffffff80088b5a08 <GetIniKeyString>
ffffff80088b747c:      	adrp	x21, 0xffffff800a2b8000 <p_zxw_config_buffer+0x358>
ffffff80088b7480:      	mov	x20, x0
ffffff80088b7484:      	add	x21, x21, #0xcb4
ffffff80088b7488:      	mov	w2, #0x12c      // =300
ffffff80088b748c:      	mov	x0, x21
ffffff80088b7490:      	mov	w1, wzr
ffffff80088b7494:      	bl	0xffffff80091d4d00 <memset>
ffffff80088b7498:      	mov	x0, x20
ffffff80088b749c:      	bl	0xffffff80091d5040 <strlen>
ffffff80088b74a0:      	mov	x2, x0
ffffff80088b74a4:      	mov	x0, x21
ffffff80088b74a8:      	mov	x1, x20
ffffff80088b74ac:      	bl	0xffffff80091d4a00 <memcpy>
ffffff80088b74b0:      	ldr	x0, [x19, #0x288]
ffffff80088b74b4:      	adrp	x1, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b74b8:      	add	x1, x1, #0x232
ffffff80088b74bc:      	mov	w2, wzr
ffffff80088b74c0:      	mov	x3, xzr
ffffff80088b74c4:      	bl	0xffffff80085389a8 <of_get_named_gpio_flags>
ffffff80088b74c8:      	mov	w1, w0
ffffff80088b74cc:      	adrp	x19, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b74d0:      	cmp	w0, #0x500
ffffff80088b74d4:      	str	w0, [x19, #0xc8]
ffffff80088b74d8:      	b.hs	0xffffff80088b750c <zxw_io_probe+0x62c>
ffffff80088b74dc:      	mov	w0, w1
ffffff80088b74e0:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b74e4:      	bl	0xffffff80085342c8 <gpiod_direction_input>
ffffff80088b74e8:      	cbz	w0, 0xffffff80088b7518 <zxw_io_probe+0x638>
ffffff80088b74ec:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b74f0:      	add	x0, x0, #0x26b
ffffff80088b74f4:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b74f8:      	ldr	w0, [x19, #0xc8]
ffffff80088b74fc:      	bl	0xffffff80085385e8 <gpio_free>
ffffff80088b7500:      	mov	w8, #-0x1       // =-1
ffffff80088b7504:      	str	w8, [x19, #0xc8]
ffffff80088b7508:      	b	0xffffff80088b7518 <zxw_io_probe+0x638>
ffffff80088b750c:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b7510:      	add	x0, x0, #0x242
ffffff80088b7514:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b7518:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b751c:      	add	x0, x0, #0x297
ffffff80088b7520:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b7524:      	b	0xffffff80088b7448 <zxw_io_probe+0x568>

ffffff80088b7528 <uevent_show>:
ffffff80088b7528:      	mov	w8, #0x30       // =48
ffffff80088b752c:      	mov	w0, #0x1        // =1
ffffff80088b7530:      	strb	w8, [x2]
ffffff80088b7534:      	ret

ffffff80088b7538 <uevent_store>:
ffffff80088b7538:      	sub	sp, sp, #0x150
ffffff80088b753c:      	stp	x29, x30, [sp, #0x120]
ffffff80088b7540:      	add	x29, sp, #0x120
ffffff80088b7544:      	str	x28, [sp, #0x130]
ffffff80088b7548:      	stp	x20, x19, [sp, #0x140]
ffffff80088b754c:      	adrp	x8, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff80088b7550:      	mov	x1, x2
ffffff80088b7554:      	add	x0, sp, #0x8
ffffff80088b7558:      	mov	x19, x3
ffffff80088b755c:      	add	x20, sp, #0x8
ffffff80088b7560:      	ldr	x8, [x8, #0xf08]
ffffff80088b7564:      	stur	x8, [x29, #-0x8]
ffffff80088b7568:      	bl	0xffffff80091e50f0 <strcpy>
ffffff80088b756c:      	adrp	x8, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b7570:      	sub	x2, x29, #0x18
ffffff80088b7574:      	add	x8, x8, #0x110
ffffff80088b7578:      	mov	w1, #0x2        // =2
ffffff80088b757c:      	stp	x20, xzr, [x29, #-0x18]
ffffff80088b7580:      	ldr	x8, [x8, #0x30]
ffffff80088b7584:      	add	x0, x8, #0x10
ffffff80088b7588:      	bl	0xffffff80091ddde0 <kobject_uevent_env>
ffffff80088b758c:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b7590:      	add	x1, sp, #0x8
ffffff80088b7594:      	add	x0, x0, #0x2d3
ffffff80088b7598:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b759c:      	adrp	x9, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff80088b75a0:      	ldur	x8, [x29, #-0x8]
ffffff80088b75a4:      	ldr	x9, [x9, #0xf08]
ffffff80088b75a8:      	cmp	x9, x8
ffffff80088b75ac:      	b.ne	0xffffff80088b75c8 <uevent_store+0x90>
ffffff80088b75b0:      	mov	x0, x19
ffffff80088b75b4:      	ldr	x28, [sp, #0x130]
ffffff80088b75b8:      	ldp	x20, x19, [sp, #0x140]
ffffff80088b75bc:      	ldp	x29, x30, [sp, #0x120]
ffffff80088b75c0:      	add	sp, sp, #0x150
ffffff80088b75c4:      	ret
ffffff80088b75c8:      	bl	0xffffff80080bd628 <__stack_chk_fail>
ffffff80088b75cc:      	nop

ffffff80088b75d0 <touch_debug_show>:
ffffff80088b75d0:      	stp	x29, x30, [sp, #-0x10]!
ffffff80088b75d4:      	mov	x29, sp
ffffff80088b75d8:      	adrp	x8, 0xffffff800a2b5000 <hash_table+0x14a0>
ffffff80088b75dc:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b75e0:      	add	x0, x0, #0x2fc
ffffff80088b75e4:      	ldr	w1, [x8, #0xc88]
ffffff80088b75e8:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b75ec:      	mov	x0, xzr
ffffff80088b75f0:      	ldp	x29, x30, [sp], #0x10
ffffff80088b75f4:      	ret

ffffff80088b75f8 <touch_debug_store>:
ffffff80088b75f8:      	stp	x29, x30, [sp, #-0x20]!
ffffff80088b75fc:      	str	x19, [sp, #0x10]
ffffff80088b7600:      	mov	x29, sp
ffffff80088b7604:      	ldrb	w8, [x2]
ffffff80088b7608:      	mov	x19, x3
ffffff80088b760c:      	sub	w8, w8, #0x30
ffffff80088b7610:      	cmp	w8, #0x9
ffffff80088b7614:      	csel	w8, wzr, w8, hi
ffffff80088b7618:      	cmp	w8, #0x9
ffffff80088b761c:      	b.eq	0xffffff80088b763c <touch_debug_store+0x44>
ffffff80088b7620:      	adrp	x9, 0xffffff800a2b5000 <hash_table+0x14a0>
ffffff80088b7624:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b7628:      	add	x0, x0, #0x315
ffffff80088b762c:      	str	w8, [x9, #0xc88]
ffffff80088b7630:      	ldrb	w1, [x2]
ffffff80088b7634:      	mov	x2, x19
ffffff80088b7638:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b763c:      	mov	x0, x19
ffffff80088b7640:      	ldr	x19, [sp, #0x10]
ffffff80088b7644:      	ldp	x29, x30, [sp], #0x20
ffffff80088b7648:      	ret
ffffff80088b764c:      	nop

ffffff80088b7650 <touch_config_show>:
ffffff80088b7650:      	stp	x29, x30, [sp, #-0x20]!
ffffff80088b7654:      	str	x19, [sp, #0x10]
ffffff80088b7658:      	mov	x29, sp
ffffff80088b765c:      	adrp	x8, 0xffffff800a2b5000 <hash_table+0x14a0>
ffffff80088b7660:      	adrp	x19, 0xffffff800a2b5000 <hash_table+0x14a0>
ffffff80088b7664:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b7668:      	add	x0, x0, #0x33a
ffffff80088b766c:      	ldr	w1, [x8, #0xc84]
ffffff80088b7670:      	ldr	w2, [x19, #0xc80]
ffffff80088b7674:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b7678:      	ldrsw	x0, [x19, #0xc80]
ffffff80088b767c:      	ldr	x19, [sp, #0x10]
ffffff80088b7680:      	ldp	x29, x30, [sp], #0x20
ffffff80088b7684:      	ret

ffffff80088b7688 <touch_config_store>:
ffffff80088b7688:      	stp	x29, x30, [sp, #-0x20]!
ffffff80088b768c:      	str	x19, [sp, #0x10]
ffffff80088b7690:      	mov	x29, sp
ffffff80088b7694:      	ldrb	w9, [x2]
ffffff80088b7698:      	adrp	x8, 0xffffff800a2b5000 <hash_table+0x14a0>
ffffff80088b769c:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b76a0:      	mov	x19, x3
ffffff80088b76a4:      	add	x0, x0, #0x366
ffffff80088b76a8:      	sub	w9, w9, #0x30
ffffff80088b76ac:      	str	w9, [x8, #0xc84]
ffffff80088b76b0:      	ldrb	w1, [x2]
ffffff80088b76b4:      	mov	x2, x3
ffffff80088b76b8:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b76bc:      	mov	x0, x19
ffffff80088b76c0:      	ldr	x19, [sp, #0x10]
ffffff80088b76c4:      	ldp	x29, x30, [sp], #0x20
ffffff80088b76c8:      	ret
ffffff80088b76cc:      	nop

ffffff80088b76d0 <led_delay_show>:
ffffff80088b76d0:      	stp	x29, x30, [sp, #-0x10]!
ffffff80088b76d4:      	mov	x29, sp
ffffff80088b76d8:      	adrp	x8, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b76dc:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b76e0:      	add	x0, x0, #0x396
ffffff80088b76e4:      	ldr	w1, [x8, #0xe4]
ffffff80088b76e8:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b76ec:      	mov	x0, xzr
ffffff80088b76f0:      	ldp	x29, x30, [sp], #0x10
ffffff80088b76f4:      	ret

ffffff80088b76f8 <led_delay_store>:
ffffff80088b76f8:      	stp	x29, x30, [sp, #-0x20]!
ffffff80088b76fc:      	str	x19, [sp, #0x10]
ffffff80088b7700:      	mov	x29, sp
ffffff80088b7704:      	ldrb	w8, [x2]
ffffff80088b7708:      	mov	w9, #0x64       // =100
ffffff80088b770c:      	mov	w10, #-0x12c0   // =-4800
ffffff80088b7710:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b7714:      	add	x0, x0, #0x3ab
ffffff80088b7718:      	mov	x19, x3
ffffff80088b771c:      	sub	w11, w8, #0x30
ffffff80088b7720:      	madd	w8, w8, w9, w10
ffffff80088b7724:      	cmp	w11, #0x9
ffffff80088b7728:      	mov	w9, #0x3e8      // =1000
ffffff80088b772c:      	csel	w8, w9, w8, hi
ffffff80088b7730:      	adrp	x9, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b7734:      	str	w8, [x9, #0xe4]
ffffff80088b7738:      	ldrb	w1, [x2]
ffffff80088b773c:      	mov	x2, x3
ffffff80088b7740:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b7744:      	mov	x0, x19
ffffff80088b7748:      	ldr	x19, [sp, #0x10]
ffffff80088b774c:      	ldp	x29, x30, [sp], #0x20
ffffff80088b7750:      	ret
ffffff80088b7754:      	nop

ffffff80088b7758 <mic_detect_show>:
ffffff80088b7758:      	stp	x29, x30, [sp, #-0x20]!
ffffff80088b775c:      	stp	x20, x19, [sp, #0x10]
ffffff80088b7760:      	mov	x29, sp
ffffff80088b7764:      	adrp	x8, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b7768:      	mov	x19, x2
ffffff80088b776c:      	mov	w20, #0x30      // =48
ffffff80088b7770:      	ldr	w0, [x8, #0xc8]
ffffff80088b7774:      	cmp	w0, #0x4ff
ffffff80088b7778:      	b.hi	0xffffff80088b778c <mic_detect_show+0x34>
ffffff80088b777c:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b7780:      	bl	0xffffff8008535ae0 <gpiod_get_raw_value_cansleep>
ffffff80088b7784:      	cmp	w0, #0x0
ffffff80088b7788:      	cinc	w20, w20, eq
ffffff80088b778c:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b7790:      	and	w1, w20, #0xff
ffffff80088b7794:      	add	x0, x0, #0x3d8
ffffff80088b7798:      	strb	w20, [x19]
ffffff80088b779c:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b77a0:      	ldp	x20, x19, [sp, #0x10]
ffffff80088b77a4:      	mov	w0, #0x1        // =1
ffffff80088b77a8:      	ldp	x29, x30, [sp], #0x20
ffffff80088b77ac:      	ret

ffffff80088b77b0 <mic_detect_store>:
ffffff80088b77b0:      	stp	x29, x30, [sp, #-0x20]!
ffffff80088b77b4:      	str	x19, [sp, #0x10]
ffffff80088b77b8:      	mov	x29, sp
ffffff80088b77bc:      	ldrb	w1, [x2]
ffffff80088b77c0:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b77c4:      	add	x0, x0, #0x3f3
ffffff80088b77c8:      	mov	x2, x3
ffffff80088b77cc:      	mov	x19, x3
ffffff80088b77d0:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b77d4:      	mov	x0, x19
ffffff80088b77d8:      	ldr	x19, [sp, #0x10]
ffffff80088b77dc:      	ldp	x29, x30, [sp], #0x20
ffffff80088b77e0:      	ret
ffffff80088b77e4:      	nop

ffffff80088b77e8 <usb_power_show>:
ffffff80088b77e8:      	stp	x29, x30, [sp, #-0x20]!
ffffff80088b77ec:      	str	x19, [sp, #0x10]
ffffff80088b77f0:      	mov	x29, sp
ffffff80088b77f4:      	adrp	x8, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b77f8:      	ldr	w19, [x8, #0xf0]
ffffff80088b77fc:      	cmp	w19, #0x4ff
ffffff80088b7800:      	b.hi	0xffffff80088b7824 <usb_power_show+0x3c>
ffffff80088b7804:      	mov	w0, w19
ffffff80088b7808:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b780c:      	bl	0xffffff8008535ae0 <gpiod_get_raw_value_cansleep>
ffffff80088b7810:      	mov	w2, w0
ffffff80088b7814:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b7818:      	add	x0, x0, #0x425
ffffff80088b781c:      	mov	w1, w19
ffffff80088b7820:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b7824:      	ldr	x19, [sp, #0x10]
ffffff80088b7828:      	mov	w0, #0x1        // =1
ffffff80088b782c:      	ldp	x29, x30, [sp], #0x20
ffffff80088b7830:      	ret
ffffff80088b7834:      	nop

ffffff80088b7838 <usb_power_store>:
ffffff80088b7838:      	stp	x29, x30, [sp, #-0x30]!
ffffff80088b783c:      	str	x21, [sp, #0x10]
ffffff80088b7840:      	mov	x29, sp
ffffff80088b7844:      	stp	x20, x19, [sp, #0x20]
ffffff80088b7848:      	adrp	x21, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b784c:      	mov	x20, x2
ffffff80088b7850:      	ldrb	w2, [x2]
ffffff80088b7854:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b7858:      	add	x0, x0, #0x455
ffffff80088b785c:      	mov	x19, x3
ffffff80088b7860:      	ldr	w1, [x21, #0xf0]
ffffff80088b7864:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b7868:      	ldrb	w8, [x20]
ffffff80088b786c:      	cmp	w8, #0x31
ffffff80088b7870:      	b.eq	0xffffff80088b78a0 <usb_power_store+0x68>
ffffff80088b7874:      	cmp	w8, #0x30
ffffff80088b7878:      	b.ne	0xffffff80088b78c4 <usb_power_store+0x8c>
ffffff80088b787c:      	ldr	w0, [x21, #0xf0]
ffffff80088b7880:      	cmp	w0, #0x1
ffffff80088b7884:      	b.lt	0xffffff80088b78d0 <usb_power_store+0x98>
ffffff80088b7888:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b788c:      	mov	w1, wzr
ffffff80088b7890:      	bl	0xffffff8008534490 <gpiod_direction_output_raw>
ffffff80088b7894:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b7898:      	add	x0, x0, #0x484
ffffff80088b789c:      	b	0xffffff80088b78cc <usb_power_store+0x94>
ffffff80088b78a0:      	ldr	w0, [x21, #0xf0]
ffffff80088b78a4:      	cmp	w0, #0x1
ffffff80088b78a8:      	b.lt	0xffffff80088b78d0 <usb_power_store+0x98>
ffffff80088b78ac:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff80088b78b0:      	mov	w1, #0x1        // =1
ffffff80088b78b4:      	bl	0xffffff8008534490 <gpiod_direction_output_raw>
ffffff80088b78b8:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b78bc:      	add	x0, x0, #0x49c
ffffff80088b78c0:      	b	0xffffff80088b78cc <usb_power_store+0x94>
ffffff80088b78c4:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b78c8:      	add	x0, x0, #0x4b4
ffffff80088b78cc:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b78d0:      	mov	x0, x19
ffffff80088b78d4:      	ldr	x21, [sp, #0x10]
ffffff80088b78d8:      	ldp	x20, x19, [sp, #0x20]
ffffff80088b78dc:      	ldp	x29, x30, [sp], #0x30
ffffff80088b78e0:      	ret
ffffff80088b78e4:      	nop

ffffff80088b78e8 <ota_verify_show>:
ffffff80088b78e8:      	stp	x29, x30, [sp, #-0x10]!
ffffff80088b78ec:      	mov	x29, sp
ffffff80088b78f0:      	adrp	x8, 0xffffff800a2b5000 <hash_table+0x14a0>
ffffff80088b78f4:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b78f8:      	add	x0, x0, #0x4ee
ffffff80088b78fc:      	ldr	w8, [x8, #0xc90]
ffffff80088b7900:      	cmp	w8, #0x0
ffffff80088b7904:      	mov	w8, #0x30       // =48
ffffff80088b7908:      	cinc	w1, w8, ne
ffffff80088b790c:      	strb	w1, [x2]
ffffff80088b7910:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b7914:      	mov	w0, #0x1        // =1
ffffff80088b7918:      	ldp	x29, x30, [sp], #0x10
ffffff80088b791c:      	ret

ffffff80088b7920 <ota_verify_store>:
ffffff80088b7920:      	mov	x0, xzr
ffffff80088b7924:      	ret

ffffff80088b7928 <gt9xx_virtual_keys_register>:
ffffff80088b7928:      	stp	x29, x30, [sp, #-0x20]!
ffffff80088b792c:      	stp	x20, x19, [sp, #0x10]
ffffff80088b7930:      	mov	x29, sp
ffffff80088b7934:      	adrp	x20, 0xffffff800a2b8000 <p_zxw_config_buffer+0x358>
ffffff80088b7938:      	mov	x19, x2
ffffff80088b793c:      	add	x20, x20, #0xcb4
ffffff80088b7940:      	mov	x0, x20
ffffff80088b7944:      	bl	0xffffff80091d5040 <strlen>
ffffff80088b7948:      	mov	x2, x0
ffffff80088b794c:      	mov	x0, x19
ffffff80088b7950:      	mov	x1, x20
ffffff80088b7954:      	bl	0xffffff80091d4a00 <memcpy>
ffffff80088b7958:      	mov	x0, x20
ffffff80088b795c:      	bl	0xffffff80091d5040 <strlen>
ffffff80088b7960:      	ldp	x20, x19, [sp, #0x10]
ffffff80088b7964:      	ldp	x29, x30, [sp], #0x20
ffffff80088b7968:      	ret
ffffff80088b796c:      	nop

ffffff80088b7970 <gt9xx_virtual_exchange_show>:
ffffff80088b7970:      	stp	x29, x30, [sp, #-0x10]!
ffffff80088b7974:      	mov	x29, sp
ffffff80088b7978:      	adrp	x8, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b797c:      	adrp	x1, 0xffffff8009ad0000 <new_state+0xe1d>
ffffff80088b7980:      	mov	x0, x2
ffffff80088b7984:      	add	x1, x1, #0x153
ffffff80088b7988:      	ldr	w8, [x8, #0xf4]
ffffff80088b798c:      	mov	w2, w8
ffffff80088b7990:      	bl	0xffffff80091e7440 <sprintf>
ffffff80088b7994:      	sxtw	x0, w0
ffffff80088b7998:      	ldp	x29, x30, [sp], #0x10
ffffff80088b799c:      	ret

ffffff80088b79a0 <gt9xx_virtual_exchange_store>:
ffffff80088b79a0:      	sub	sp, sp, #0x30
ffffff80088b79a4:      	stp	x29, x30, [sp, #0x10]
ffffff80088b79a8:      	add	x29, sp, #0x10
ffffff80088b79ac:      	stp	x20, x19, [sp, #0x20]
ffffff80088b79b0:      	adrp	x8, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff80088b79b4:      	adrp	x1, 0xffffff80099da000 <super_speed_maxpacket_maxes+0x2118>
ffffff80088b79b8:      	mov	x0, x2
ffffff80088b79bc:      	add	x1, x1, #0x78c
ffffff80088b79c0:      	add	x2, sp, #0x4
ffffff80088b79c4:      	mov	x19, x3
ffffff80088b79c8:      	ldr	x8, [x8, #0xf08]
ffffff80088b79cc:      	str	x8, [sp, #0x8]
ffffff80088b79d0:      	bl	0xffffff80091e8558 <sscanf>
ffffff80088b79d4:      	cmp	w0, #0x1
ffffff80088b79d8:      	b.ne	0xffffff80088b7a20 <gt9xx_virtual_exchange_store+0x80>
ffffff80088b79dc:      	adrp	x20, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b79e0:      	ldr	w2, [sp, #0x4]
ffffff80088b79e4:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b79e8:      	add	x20, x20, #0x550
ffffff80088b79ec:      	add	x0, x0, #0x52d
ffffff80088b79f0:      	mov	x1, x20
ffffff80088b79f4:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b79f8:      	ldr	w8, [sp, #0x4]
ffffff80088b79fc:      	adrp	x0, 0xffffff80099bd000 <a6xx_gmu_dtcm_registers+0xc070>
ffffff80088b7a00:      	add	x0, x0, #0x56d
ffffff80088b7a04:      	mov	x1, x20
ffffff80088b7a08:      	cmp	w8, #0x0
ffffff80088b7a0c:      	adrp	x8, 0xffffff800a0f7000 <qpnp_misc_driver+0x50>
ffffff80088b7a10:      	cset	w2, ne
ffffff80088b7a14:      	str	w2, [x8, #0xf4]
ffffff80088b7a18:      	bl	0xffffff8008142ee8 <printk>
ffffff80088b7a1c:      	b	0xffffff80088b7a24 <gt9xx_virtual_exchange_store+0x84>
ffffff80088b7a20:      	mov	x19, #-0x16     // =-22
ffffff80088b7a24:      	adrp	x9, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff80088b7a28:      	ldr	x8, [sp, #0x8]
ffffff80088b7a2c:      	ldr	x9, [x9, #0xf08]
ffffff80088b7a30:      	cmp	x9, x8
ffffff80088b7a34:      	b.ne	0xffffff80088b7a4c <gt9xx_virtual_exchange_store+0xac>
ffffff80088b7a38:      	mov	x0, x19
ffffff80088b7a3c:      	ldp	x20, x19, [sp, #0x20]
ffffff80088b7a40:      	ldp	x29, x30, [sp, #0x10]
ffffff80088b7a44:      	add	sp, sp, #0x30
ffffff80088b7a48:      	ret
ffffff80088b7a4c:      	bl	0xffffff80080bd628 <__stack_chk_fail>
