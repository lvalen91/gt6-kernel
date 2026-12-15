
/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs/vmlinux54.elf:	file format elf64-littleaarch64

Disassembly of section .kernel:

ffffff8008a88690 <gtp_touch_key>:
ffffff8008a88690:      	stp	x29, x30, [sp, #-0x60]!
ffffff8008a88694:      	str	x27, [sp, #0x10]
ffffff8008a88698:      	mov	x29, sp
ffffff8008a8869c:      	stp	x26, x25, [sp, #0x20]
ffffff8008a886a0:      	stp	x24, x23, [sp, #0x30]
ffffff8008a886a4:      	stp	x22, x21, [sp, #0x40]
ffffff8008a886a8:      	stp	x20, x19, [sp, #0x50]
ffffff8008a886ac:      	mov	w19, w5
ffffff8008a886b0:      	mov	w22, w4
ffffff8008a886b4:      	mov	w23, w3
ffffff8008a886b8:      	mov	w20, w2
ffffff8008a886bc:      	mov	w27, w1
ffffff8008a886c0:      	mov	x21, x0
ffffff8008a886c4:      	bl	0xffffff80088b5e60 <zxw_get_touch_swap>
ffffff8008a886c8:      	mov	w25, w0
ffffff8008a886cc:      	bl	0xffffff80088b5f70 <zxw_get_touch_mirror>
ffffff8008a886d0:      	mov	w24, w0
ffffff8008a886d4:      	bl	0xffffff80088b6660 <zxw_get_touch_config>
ffffff8008a886d8:      	mov	w26, w0
ffffff8008a886dc:      	bl	0xffffff80088b6650 <zxw_get_touch_debug>
ffffff8008a886e0:      	cmp	w0, #0x8
ffffff8008a886e4:      	b.ne	0xffffff8008a88710 <gtp_touch_key+0x80>
ffffff8008a886e8:      	ldrh	w3, [x21, #0x80]
ffffff8008a886ec:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a886f0:      	ldrh	w4, [x21, #0x82]
ffffff8008a886f4:      	add	x0, x0, #0x9ff
ffffff8008a886f8:      	mov	w1, w27
ffffff8008a886fc:      	mov	w2, w25
ffffff8008a88700:      	mov	w5, w20
ffffff8008a88704:      	mov	w6, w23
ffffff8008a88708:      	mov	w7, w22
ffffff8008a8870c:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a88710:      	adrp	x0, 0xffffff8009997000 <vm_pre_emphasis+0x2183b>
ffffff8008a88714:      	adrp	x1, 0xffffff8009997000 <vm_pre_emphasis+0x2183b>
ffffff8008a88718:      	add	x0, x0, #0x1bf
ffffff8008a8871c:      	add	x1, x1, #0x1ca
ffffff8008a88720:      	bl	0xffffff80088b5b90 <GetIniKeyInt>
ffffff8008a88724:      	cmp	w0, #0x50
ffffff8008a88728:      	b.ne	0xffffff8008a8874c <gtp_touch_key+0xbc>
ffffff8008a8872c:      	orr	w8, w23, w20
ffffff8008a88730:      	tbnz	w8, #0x1f, 0xffffff8008a88780 <gtp_touch_key+0xf0>
ffffff8008a88734:      	ldrh	w8, [x21, #0x82]
ffffff8008a88738:      	cmp	w8, w20
ffffff8008a8873c:      	b.lt	0xffffff8008a88780 <gtp_touch_key+0xf0>
ffffff8008a88740:      	ldrh	w8, [x21, #0x80]
ffffff8008a88744:      	cmp	w8, w23
ffffff8008a88748:      	b.lt	0xffffff8008a88780 <gtp_touch_key+0xf0>
ffffff8008a8874c:      	orr	w8, w23, w20
ffffff8008a88750:      	tbnz	w8, #0x1f, 0xffffff8008a88780 <gtp_touch_key+0xf0>
ffffff8008a88754:      	ldrh	w8, [x21, #0x82]
ffffff8008a88758:      	cmp	w8, w20
ffffff8008a8875c:      	b.ge	0xffffff8008a8876c <gtp_touch_key+0xdc>
ffffff8008a88760:      	ldrh	w9, [x21, #0x80]
ffffff8008a88764:      	cmp	w9, w20
ffffff8008a88768:      	b.lt	0xffffff8008a88780 <gtp_touch_key+0xf0>
ffffff8008a8876c:      	cmp	w8, w23
ffffff8008a88770:      	b.ge	0xffffff8008a88844 <gtp_touch_key+0x1b4>
ffffff8008a88774:      	ldrh	w8, [x21, #0x80]
ffffff8008a88778:      	cmp	w8, w23
ffffff8008a8877c:      	b.ge	0xffffff8008a88844 <gtp_touch_key+0x1b4>
ffffff8008a88780:      	cbnz	w19, 0xffffff8008a887c0 <gtp_touch_key+0x130>
ffffff8008a88784:      	adrp	x8, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a88788:      	ldrb	w9, [x8, #0xf64]
ffffff8008a8878c:      	cbz	w9, 0xffffff8008a887c0 <gtp_touch_key+0x130>
ffffff8008a88790:      	ldr	x0, [x21, #0x10]
ffffff8008a88794:      	mov	w2, #0x2f       // =47
ffffff8008a88798:      	mov	w1, #0x3        // =3
ffffff8008a8879c:      	mov	w3, wzr
ffffff8008a887a0:      	strb	wzr, [x8, #0xf64]
ffffff8008a887a4:      	bl	0xffffff8008a79e18 <input_event>
ffffff8008a887a8:      	ldr	x0, [x21, #0x10]
ffffff8008a887ac:      	mov	w2, #0x39       // =57
ffffff8008a887b0:      	mov	w3, #-0x1       // =-1
ffffff8008a887b4:      	mov	w1, #0x3        // =3
ffffff8008a887b8:      	bl	0xffffff8008a79e18 <input_event>
ffffff8008a887bc:      	b	0xffffff8008a887ec <gtp_touch_key+0x15c>
ffffff8008a887c0:      	ldr	x0, [x21, #0x10]
ffffff8008a887c4:      	mov	w2, #0x2f       // =47
ffffff8008a887c8:      	mov	w1, #0x3        // =3
ffffff8008a887cc:      	mov	w3, w19
ffffff8008a887d0:      	bl	0xffffff8008a79e18 <input_event>
ffffff8008a887d4:      	ldr	x0, [x21, #0x10]
ffffff8008a887d8:      	mov	w2, #0x39       // =57
ffffff8008a887dc:      	mov	w3, #-0x1       // =-1
ffffff8008a887e0:      	mov	w1, #0x3        // =3
ffffff8008a887e4:      	bl	0xffffff8008a79e18 <input_event>
ffffff8008a887e8:      	cbnz	w19, 0xffffff8008a88a64 <gtp_touch_key+0x3d4>
ffffff8008a887ec:      	cmn	w20, #0x1
ffffff8008a887f0:      	b.eq	0xffffff8008a88824 <gtp_touch_key+0x194>
ffffff8008a887f4:      	adrp	x8, 0xffffff800a11e000 <input_ida>
ffffff8008a887f8:      	ldr	w9, [x8, #0xec0]
ffffff8008a887fc:      	add	w9, w9, #0x1
ffffff8008a88800:      	cmp	w9, #0x5
ffffff8008a88804:      	str	w9, [x8, #0xec0]
ffffff8008a88808:      	b.lt	0xffffff8008a88a64 <gtp_touch_key+0x3d4>
ffffff8008a8880c:      	mov	w0, #0x1        // =1
ffffff8008a88810:      	mov	w1, w20
ffffff8008a88814:      	mov	w2, w23
ffffff8008a88818:      	str	wzr, [x8, #0xec0]
ffffff8008a8881c:      	bl	0xffffff80088b58c8 <setTouchKeyData>
ffffff8008a88820:      	b	0xffffff8008a88a64 <gtp_touch_key+0x3d4>
ffffff8008a88824:      	mov	w1, #-0x1       // =-1
ffffff8008a88828:      	mov	w0, wzr
ffffff8008a8882c:      	mov	w2, w1
ffffff8008a88830:      	bl	0xffffff80088b58c8 <setTouchKeyData>
ffffff8008a88834:      	adrp	x8, 0xffffff800a11e000 <input_ida>
ffffff8008a88838:      	mov	w9, #0x5        // =5
ffffff8008a8883c:      	str	w9, [x8, #0xec0]
ffffff8008a88840:      	b	0xffffff8008a88a64 <gtp_touch_key+0x3d4>
ffffff8008a88844:      	adrp	x8, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a88848:      	cmn	w20, #0x1
ffffff8008a8884c:      	ldrb	w9, [x8, #0xf64]
ffffff8008a88850:      	b.eq	0xffffff8008a888c8 <gtp_touch_key+0x238>
ffffff8008a88854:      	cmn	w23, #0x1
ffffff8008a88858:      	b.eq	0xffffff8008a888c8 <gtp_touch_key+0x238>
ffffff8008a8885c:      	cmn	w22, #0x1
ffffff8008a88860:      	b.eq	0xffffff8008a888c8 <gtp_touch_key+0x238>
ffffff8008a88864:      	cbnz	w19, 0xffffff8008a88888 <gtp_touch_key+0x1f8>
ffffff8008a88868:      	eor	w9, w9, #0x1
ffffff8008a8886c:      	cbz	w9, 0xffffff8008a88888 <gtp_touch_key+0x1f8>
ffffff8008a88870:      	mov	w9, #0x1        // =1
ffffff8008a88874:      	mov	w0, #0x1        // =1
ffffff8008a88878:      	mov	w1, #0xffff     // =65535
ffffff8008a8887c:      	mov	w2, #0xffff     // =65535
ffffff8008a88880:      	strb	w9, [x8, #0xf64]
ffffff8008a88884:      	bl	0xffffff80088b58c8 <setTouchKeyData>
ffffff8008a88888:      	cmp	w26, #0x9
ffffff8008a8888c:      	b.ne	0xffffff8008a88898 <gtp_touch_key+0x208>
ffffff8008a88890:      	orr	w0, w23, w20, lsl #16
ffffff8008a88894:      	bl	0xffffff80088b6568 <zxw_set_touch_point>
ffffff8008a88898:      	cmp	w24, #0x10, lsl #12 // =0x10000
ffffff8008a8889c:      	cbz	w25, 0xffffff8008a8890c <gtp_touch_key+0x27c>
ffffff8008a888a0:      	b.lo	0xffffff8008a888b0 <gtp_touch_key+0x220>
ffffff8008a888a4:      	ldrh	w8, [x21, #0x82]
ffffff8008a888a8:      	subs	w8, w8, w20
ffffff8008a888ac:      	csel	w20, w20, w8, lt
ffffff8008a888b0:      	tst	w24, #0xff
ffffff8008a888b4:      	b.eq	0xffffff8008a88920 <gtp_touch_key+0x290>
ffffff8008a888b8:      	ldrh	w8, [x21, #0x80]
ffffff8008a888bc:      	subs	w8, w8, w23
ffffff8008a888c0:      	csel	w25, w23, w8, lt
ffffff8008a888c4:      	b	0xffffff8008a88948 <gtp_touch_key+0x2b8>
ffffff8008a888c8:      	cmp	w19, #0x0
ffffff8008a888cc:      	eor	w9, w9, #0x1
ffffff8008a888d0:      	cset	w10, ne
ffffff8008a888d4:      	orr	w9, w10, w9
ffffff8008a888d8:      	tbnz	w9, #0x0, 0xffffff8008a888e0 <gtp_touch_key+0x250>
ffffff8008a888dc:      	strb	wzr, [x8, #0xf64]
ffffff8008a888e0:      	ldr	x0, [x21, #0x10]
ffffff8008a888e4:      	mov	w2, #0x2f       // =47
ffffff8008a888e8:      	mov	w1, #0x3        // =3
ffffff8008a888ec:      	mov	w3, w19
ffffff8008a888f0:      	bl	0xffffff8008a79e18 <input_event>
ffffff8008a888f4:      	ldr	x0, [x21, #0x10]
ffffff8008a888f8:      	mov	w2, #0x39       // =57
ffffff8008a888fc:      	mov	w3, #-0x1       // =-1
ffffff8008a88900:      	mov	w1, #0x3        // =3
ffffff8008a88904:      	bl	0xffffff8008a79e18 <input_event>
ffffff8008a88908:      	b	0xffffff8008a88a64 <gtp_touch_key+0x3d4>
ffffff8008a8890c:      	b.lo	0xffffff8008a88928 <gtp_touch_key+0x298>
ffffff8008a88910:      	ldrh	w8, [x21, #0x80]
ffffff8008a88914:      	subs	w8, w8, w20
ffffff8008a88918:      	csel	w25, w20, w8, lt
ffffff8008a8891c:      	b	0xffffff8008a8892c <gtp_touch_key+0x29c>
ffffff8008a88920:      	mov	w25, w23
ffffff8008a88924:      	b	0xffffff8008a88948 <gtp_touch_key+0x2b8>
ffffff8008a88928:      	mov	w25, w20
ffffff8008a8892c:      	tst	w24, #0xff
ffffff8008a88930:      	b.eq	0xffffff8008a88944 <gtp_touch_key+0x2b4>
ffffff8008a88934:      	ldrh	w8, [x21, #0x82]
ffffff8008a88938:      	subs	w8, w8, w23
ffffff8008a8893c:      	csel	w20, w23, w8, lt
ffffff8008a88940:      	b	0xffffff8008a88948 <gtp_touch_key+0x2b8>
ffffff8008a88944:      	mov	w20, w23
ffffff8008a88948:      	ldrh	w8, [x21, #0x80]
ffffff8008a8894c:      	cmp	w25, w8
ffffff8008a88950:      	b.gt	0xffffff8008a88960 <gtp_touch_key+0x2d0>
ffffff8008a88954:      	ldrh	w9, [x21, #0x82]
ffffff8008a88958:      	cmp	w20, w9
ffffff8008a8895c:      	b.le	0xffffff8008a88990 <gtp_touch_key+0x300>
ffffff8008a88960:      	adrp	x9, 0xffffff800a11e000 <input_ida>
ffffff8008a88964:      	ldr	w10, [x9, #0xec0]
ffffff8008a88968:      	add	w10, w10, #0x1
ffffff8008a8896c:      	cmp	w10, #0x5
ffffff8008a88970:      	str	w10, [x9, #0xec0]
ffffff8008a88974:      	b.lt	0xffffff8008a88990 <gtp_touch_key+0x300>
ffffff8008a88978:      	mov	w0, #0x1        // =1
ffffff8008a8897c:      	mov	w1, w25
ffffff8008a88980:      	mov	w2, w20
ffffff8008a88984:      	str	wzr, [x9, #0xec0]
ffffff8008a88988:      	bl	0xffffff80088b58c8 <setTouchKeyData>
ffffff8008a8898c:      	ldrh	w8, [x21, #0x80]
ffffff8008a88990:      	ldrh	w9, [x21, #0x82]
ffffff8008a88994:      	cmp	w25, w8
ffffff8008a88998:      	b.gt	0xffffff8008a889a4 <gtp_touch_key+0x314>
ffffff8008a8899c:      	cmp	w20, w9
ffffff8008a889a0:      	b.le	0xffffff8008a889c4 <gtp_touch_key+0x334>
ffffff8008a889a4:      	cmp	w8, w9
ffffff8008a889a8:      	ldr	x0, [x21, #0x10]
ffffff8008a889ac:      	cset	w3, hs
ffffff8008a889b0:      	mov	w2, #0x34       // =52
ffffff8008a889b4:      	mov	w1, #0x3        // =3
ffffff8008a889b8:      	bl	0xffffff8008a79e18 <input_event>
ffffff8008a889bc:      	mov	w20, wzr
ffffff8008a889c0:      	mov	w25, wzr
ffffff8008a889c4:      	ldr	x0, [x21, #0x10]
ffffff8008a889c8:      	mov	w2, #0x2f       // =47
ffffff8008a889cc:      	mov	w1, #0x3        // =3
ffffff8008a889d0:      	mov	w3, w19
ffffff8008a889d4:      	bl	0xffffff8008a79e18 <input_event>
ffffff8008a889d8:      	ldr	x0, [x21, #0x10]
ffffff8008a889dc:      	mov	w2, #0x39       // =57
ffffff8008a889e0:      	mov	w1, #0x3        // =3
ffffff8008a889e4:      	mov	w3, w19
ffffff8008a889e8:      	bl	0xffffff8008a79e18 <input_event>
ffffff8008a889ec:      	ldr	x0, [x21, #0x10]
ffffff8008a889f0:      	mov	w2, #0x35       // =53
ffffff8008a889f4:      	mov	w1, #0x3        // =3
ffffff8008a889f8:      	mov	w3, w25
ffffff8008a889fc:      	bl	0xffffff8008a79e18 <input_event>
ffffff8008a88a00:      	ldr	x0, [x21, #0x10]
ffffff8008a88a04:      	mov	w2, #0x36       // =54
ffffff8008a88a08:      	mov	w1, #0x3        // =3
ffffff8008a88a0c:      	mov	w3, w20
ffffff8008a88a10:      	bl	0xffffff8008a79e18 <input_event>
ffffff8008a88a14:      	ldr	x0, [x21, #0x10]
ffffff8008a88a18:      	mov	w1, #0x3        // =3
ffffff8008a88a1c:      	mov	w2, #0x30       // =48
ffffff8008a88a20:      	mov	w3, w22
ffffff8008a88a24:      	bl	0xffffff8008a79e18 <input_event>
ffffff8008a88a28:      	ldr	x0, [x21, #0x10]
ffffff8008a88a2c:      	mov	w2, #0x32       // =50
ffffff8008a88a30:      	mov	w1, #0x3        // =3
ffffff8008a88a34:      	mov	w3, w22
ffffff8008a88a38:      	bl	0xffffff8008a79e18 <input_event>
ffffff8008a88a3c:      	bl	0xffffff80088b6650 <zxw_get_touch_debug>
ffffff8008a88a40:      	cmp	w0, #0x8
ffffff8008a88a44:      	b.ne	0xffffff8008a88a64 <gtp_touch_key+0x3d4>
ffffff8008a88a48:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a88a4c:      	mov	w1, w19
ffffff8008a88a50:      	add	x0, x0, #0xa6e
ffffff8008a88a54:      	mov	w2, w25
ffffff8008a88a58:      	mov	w3, w20
ffffff8008a88a5c:      	mov	w4, w22
ffffff8008a88a60:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a88a64:      	ldp	x20, x19, [sp, #0x50]
ffffff8008a88a68:      	ldr	x27, [sp, #0x10]
ffffff8008a88a6c:      	ldp	x22, x21, [sp, #0x40]
ffffff8008a88a70:      	ldp	x24, x23, [sp, #0x30]
ffffff8008a88a74:      	ldp	x26, x25, [sp, #0x20]
ffffff8008a88a78:      	ldp	x29, x30, [sp], #0x60
ffffff8008a88a7c:      	ret

ffffff8008a88a80 <gtp_i2c_read>:
ffffff8008a88a80:      	sub	sp, sp, #0x70
ffffff8008a88a84:      	stp	x29, x30, [sp, #0x30]
ffffff8008a88a88:      	add	x29, sp, #0x30
ffffff8008a88a8c:      	str	x23, [sp, #0x40]
ffffff8008a88a90:      	stp	x22, x21, [sp, #0x50]
ffffff8008a88a94:      	stp	x20, x19, [sp, #0x60]
ffffff8008a88a98:      	adrp	x8, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a88a9c:      	mov	w21, w2
ffffff8008a88aa0:      	mov	x20, x1
ffffff8008a88aa4:      	mov	x19, x0
ffffff8008a88aa8:      	ldr	x8, [x8, #0xf08]
ffffff8008a88aac:      	stur	x8, [x29, #-0x8]
ffffff8008a88ab0:      	bl	0xffffff80088b6578 <zxw_get_touch_type>
ffffff8008a88ab4:      	cmp	w0, #0x6
ffffff8008a88ab8:      	b.ne	0xffffff8008a88ac4 <gtp_i2c_read+0x44>
ffffff8008a88abc:      	mov	w22, wzr
ffffff8008a88ac0:      	b	0xffffff8008a88bb4 <gtp_i2c_read+0x134>
ffffff8008a88ac4:      	mov	w8, #0x20000    // =131072
ffffff8008a88ac8:      	ldrh	w9, [x19, #0x2]
ffffff8008a88acc:      	ldr	x0, [x19, #0x18]
ffffff8008a88ad0:      	mov	w10, #0x1       // =1
ffffff8008a88ad4:      	sub	w21, w21, #0x2
ffffff8008a88ad8:      	add	x1, sp, #0x8
ffffff8008a88adc:      	stur	w8, [sp, #0xa]
ffffff8008a88ae0:      	add	x8, x20, #0x2
ffffff8008a88ae4:      	mov	w2, #0x2        // =2
ffffff8008a88ae8:      	str	x20, [sp, #0x10]
ffffff8008a88aec:      	strh	w10, [sp, #0x1a]
ffffff8008a88af0:      	mov	w22, #0x2       // =2
ffffff8008a88af4:      	strh	w9, [sp, #0x8]
ffffff8008a88af8:      	strh	w9, [sp, #0x18]
ffffff8008a88afc:      	strh	w21, [sp, #0x1c]
ffffff8008a88b00:      	str	x8, [sp, #0x20]
ffffff8008a88b04:      	bl	0xffffff8008ab15c0 <i2c_transfer>
ffffff8008a88b08:      	cmp	w0, #0x2
ffffff8008a88b0c:      	b.eq	0xffffff8008a88bb4 <gtp_i2c_read+0x134>
ffffff8008a88b10:      	ldr	x0, [x19, #0x18]
ffffff8008a88b14:      	add	x1, sp, #0x8
ffffff8008a88b18:      	mov	w2, #0x2        // =2
ffffff8008a88b1c:      	mov	w22, #0x2       // =2
ffffff8008a88b20:      	bl	0xffffff8008ab15c0 <i2c_transfer>
ffffff8008a88b24:      	cmp	w0, #0x2
ffffff8008a88b28:      	b.eq	0xffffff8008a88bb4 <gtp_i2c_read+0x134>
ffffff8008a88b2c:      	ldr	x0, [x19, #0x18]
ffffff8008a88b30:      	add	x1, sp, #0x8
ffffff8008a88b34:      	mov	w2, #0x2        // =2
ffffff8008a88b38:      	mov	w22, #0x2       // =2
ffffff8008a88b3c:      	bl	0xffffff8008ab15c0 <i2c_transfer>
ffffff8008a88b40:      	cmp	w0, #0x2
ffffff8008a88b44:      	b.eq	0xffffff8008a88bb4 <gtp_i2c_read+0x134>
ffffff8008a88b48:      	ldr	x0, [x19, #0x18]
ffffff8008a88b4c:      	add	x1, sp, #0x8
ffffff8008a88b50:      	mov	w2, #0x2        // =2
ffffff8008a88b54:      	mov	w22, #0x2       // =2
ffffff8008a88b58:      	bl	0xffffff8008ab15c0 <i2c_transfer>
ffffff8008a88b5c:      	cmp	w0, #0x2
ffffff8008a88b60:      	b.eq	0xffffff8008a88bb4 <gtp_i2c_read+0x134>
ffffff8008a88b64:      	ldr	x0, [x19, #0x18]
ffffff8008a88b68:      	add	x1, sp, #0x8
ffffff8008a88b6c:      	mov	w2, #0x2        // =2
ffffff8008a88b70:      	mov	w22, #0x2       // =2
ffffff8008a88b74:      	bl	0xffffff8008ab15c0 <i2c_transfer>
ffffff8008a88b78:      	cmp	w0, #0x2
ffffff8008a88b7c:      	b.eq	0xffffff8008a88bb4 <gtp_i2c_read+0x134>
ffffff8008a88b80:      	ldrh	w8, [x20]
ffffff8008a88b84:      	mov	w23, w0
ffffff8008a88b88:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a88b8c:      	mov	w2, w21
ffffff8008a88b90:      	add	x0, x0, #0x91d
ffffff8008a88b94:      	mov	w3, w23
ffffff8008a88b98:      	lsl	w8, w8, #16
ffffff8008a88b9c:      	rev	w1, w8
ffffff8008a88ba0:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a88ba4:      	mov	w1, #0xa        // =10
ffffff8008a88ba8:      	mov	x0, x19
ffffff8008a88bac:      	bl	0xffffff8008a88be8 <gtp_reset_guitar>
ffffff8008a88bb0:      	mov	w22, w23
ffffff8008a88bb4:      	adrp	x9, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a88bb8:      	ldur	x8, [x29, #-0x8]
ffffff8008a88bbc:      	ldr	x9, [x9, #0xf08]
ffffff8008a88bc0:      	cmp	x9, x8
ffffff8008a88bc4:      	b.ne	0xffffff8008a88be4 <gtp_i2c_read+0x164>
ffffff8008a88bc8:      	mov	w0, w22
ffffff8008a88bcc:      	ldr	x23, [sp, #0x40]
ffffff8008a88bd0:      	ldp	x20, x19, [sp, #0x60]
ffffff8008a88bd4:      	ldp	x22, x21, [sp, #0x50]
ffffff8008a88bd8:      	ldp	x29, x30, [sp, #0x30]
ffffff8008a88bdc:      	add	sp, sp, #0x70
ffffff8008a88be0:      	ret
ffffff8008a88be4:      	bl	0xffffff80080bd628 <__stack_chk_fail>

ffffff8008a88be8 <gtp_reset_guitar>:
ffffff8008a88be8:      	stp	x29, x30, [sp, #-0x30]!
ffffff8008a88bec:      	stp	x22, x21, [sp, #0x10]
ffffff8008a88bf0:      	mov	x29, sp
ffffff8008a88bf4:      	stp	x20, x19, [sp, #0x20]
ffffff8008a88bf8:      	ldr	x22, [x0, #0xb8]
ffffff8008a88bfc:      	mov	x19, x0
ffffff8008a88c00:      	mov	w20, w1
ffffff8008a88c04:      	bl	0xffffff80088b6578 <zxw_get_touch_type>
ffffff8008a88c08:      	ldr	w8, [x22, #0xe4]
ffffff8008a88c0c:      	cmp	w0, #0x4
ffffff8008a88c10:      	cset	w21, eq
ffffff8008a88c14:      	mov	w0, w8
ffffff8008a88c18:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff8008a88c1c:      	mov	w1, w21
ffffff8008a88c20:      	bl	0xffffff8008534490 <gpiod_direction_output_raw>
ffffff8008a88c24:      	mov	w0, w20
ffffff8008a88c28:      	bl	0xffffff8008163100 <msleep>
ffffff8008a88c2c:      	ldrh	w8, [x19, #0x2]
ffffff8008a88c30:      	ldr	w0, [x22, #0xdc]
ffffff8008a88c34:      	cmp	w8, #0x14
ffffff8008a88c38:      	cset	w19, eq
ffffff8008a88c3c:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff8008a88c40:      	mov	w1, w19
ffffff8008a88c44:      	bl	0xffffff8008534490 <gpiod_direction_output_raw>
ffffff8008a88c48:      	mov	w0, #0x2        // =2
ffffff8008a88c4c:      	bl	0xffffff8008163100 <msleep>
ffffff8008a88c50:      	bl	0xffffff80088b6578 <zxw_get_touch_type>
ffffff8008a88c54:      	ldr	w8, [x22, #0xe4]
ffffff8008a88c58:      	cmp	w0, #0x4
ffffff8008a88c5c:      	cset	w19, ne
ffffff8008a88c60:      	mov	w0, w8
ffffff8008a88c64:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff8008a88c68:      	mov	w1, w19
ffffff8008a88c6c:      	bl	0xffffff8008534490 <gpiod_direction_output_raw>
ffffff8008a88c70:      	mov	w0, #0x6        // =6
ffffff8008a88c74:      	bl	0xffffff8008163100 <msleep>
ffffff8008a88c78:      	ldr	w0, [x22, #0xdc]
ffffff8008a88c7c:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff8008a88c80:      	mov	w1, wzr
ffffff8008a88c84:      	bl	0xffffff8008534490 <gpiod_direction_output_raw>
ffffff8008a88c88:      	mov	w0, #0x32       // =50
ffffff8008a88c8c:      	bl	0xffffff8008163100 <msleep>
ffffff8008a88c90:      	ldr	w0, [x22, #0xdc]
ffffff8008a88c94:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff8008a88c98:      	bl	0xffffff80085342c8 <gpiod_direction_input>
ffffff8008a88c9c:      	mov	w0, #0xa        // =10
ffffff8008a88ca0:      	bl	0xffffff8008163100 <msleep>
ffffff8008a88ca4:      	ldp	x20, x19, [sp, #0x20]
ffffff8008a88ca8:      	ldp	x22, x21, [sp, #0x10]
ffffff8008a88cac:      	ldp	x29, x30, [sp], #0x30
ffffff8008a88cb0:      	ret
ffffff8008a88cb4:      	nop

ffffff8008a88cb8 <gtp_i2c_write>:
ffffff8008a88cb8:      	sub	sp, sp, #0x60
ffffff8008a88cbc:      	stp	x29, x30, [sp, #0x20]
ffffff8008a88cc0:      	add	x29, sp, #0x20
ffffff8008a88cc4:      	str	x23, [sp, #0x30]
ffffff8008a88cc8:      	stp	x22, x21, [sp, #0x40]
ffffff8008a88ccc:      	stp	x20, x19, [sp, #0x50]
ffffff8008a88cd0:      	adrp	x8, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a88cd4:      	mov	w20, w2
ffffff8008a88cd8:      	mov	x21, x1
ffffff8008a88cdc:      	mov	x19, x0
ffffff8008a88ce0:      	ldr	x8, [x8, #0xf08]
ffffff8008a88ce4:      	stur	x8, [x29, #-0x8]
ffffff8008a88ce8:      	bl	0xffffff80088b6578 <zxw_get_touch_type>
ffffff8008a88cec:      	cmp	w0, #0x6
ffffff8008a88cf0:      	b.ne	0xffffff8008a88cfc <gtp_i2c_write+0x44>
ffffff8008a88cf4:      	mov	w22, wzr
ffffff8008a88cf8:      	b	0xffffff8008a88dd0 <gtp_i2c_write+0x118>
ffffff8008a88cfc:      	ldrh	w8, [x19, #0x2]
ffffff8008a88d00:      	add	x1, sp, #0x8
ffffff8008a88d04:      	ldr	x0, [x19, #0x18]
ffffff8008a88d08:      	mov	w2, #0x1        // =1
ffffff8008a88d0c:      	strh	wzr, [sp, #0xa]
ffffff8008a88d10:      	mov	w22, #0x1       // =1
ffffff8008a88d14:      	strh	w20, [sp, #0xc]
ffffff8008a88d18:      	strh	w8, [sp, #0x8]
ffffff8008a88d1c:      	str	x21, [sp, #0x10]
ffffff8008a88d20:      	bl	0xffffff8008ab15c0 <i2c_transfer>
ffffff8008a88d24:      	cmp	w0, #0x1
ffffff8008a88d28:      	b.eq	0xffffff8008a88dd0 <gtp_i2c_write+0x118>
ffffff8008a88d2c:      	ldr	x0, [x19, #0x18]
ffffff8008a88d30:      	add	x1, sp, #0x8
ffffff8008a88d34:      	mov	w2, #0x1        // =1
ffffff8008a88d38:      	mov	w22, #0x1       // =1
ffffff8008a88d3c:      	bl	0xffffff8008ab15c0 <i2c_transfer>
ffffff8008a88d40:      	cmp	w0, #0x1
ffffff8008a88d44:      	b.eq	0xffffff8008a88dd0 <gtp_i2c_write+0x118>
ffffff8008a88d48:      	ldr	x0, [x19, #0x18]
ffffff8008a88d4c:      	add	x1, sp, #0x8
ffffff8008a88d50:      	mov	w2, #0x1        // =1
ffffff8008a88d54:      	mov	w22, #0x1       // =1
ffffff8008a88d58:      	bl	0xffffff8008ab15c0 <i2c_transfer>
ffffff8008a88d5c:      	cmp	w0, #0x1
ffffff8008a88d60:      	b.eq	0xffffff8008a88dd0 <gtp_i2c_write+0x118>
ffffff8008a88d64:      	ldr	x0, [x19, #0x18]
ffffff8008a88d68:      	add	x1, sp, #0x8
ffffff8008a88d6c:      	mov	w2, #0x1        // =1
ffffff8008a88d70:      	mov	w22, #0x1       // =1
ffffff8008a88d74:      	bl	0xffffff8008ab15c0 <i2c_transfer>
ffffff8008a88d78:      	cmp	w0, #0x1
ffffff8008a88d7c:      	b.eq	0xffffff8008a88dd0 <gtp_i2c_write+0x118>
ffffff8008a88d80:      	ldr	x0, [x19, #0x18]
ffffff8008a88d84:      	add	x1, sp, #0x8
ffffff8008a88d88:      	mov	w2, #0x1        // =1
ffffff8008a88d8c:      	mov	w22, #0x1       // =1
ffffff8008a88d90:      	bl	0xffffff8008ab15c0 <i2c_transfer>
ffffff8008a88d94:      	cmp	w0, #0x1
ffffff8008a88d98:      	b.eq	0xffffff8008a88dd0 <gtp_i2c_write+0x118>
ffffff8008a88d9c:      	ldrh	w8, [x21]
ffffff8008a88da0:      	mov	w23, w0
ffffff8008a88da4:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a88da8:      	sub	w2, w20, #0x2
ffffff8008a88dac:      	add	x0, x0, #0x96d
ffffff8008a88db0:      	mov	w3, w23
ffffff8008a88db4:      	lsl	w8, w8, #16
ffffff8008a88db8:      	rev	w1, w8
ffffff8008a88dbc:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a88dc0:      	mov	w1, #0xa        // =10
ffffff8008a88dc4:      	mov	x0, x19
ffffff8008a88dc8:      	bl	0xffffff8008a88be8 <gtp_reset_guitar>
ffffff8008a88dcc:      	mov	w22, w23
ffffff8008a88dd0:      	adrp	x9, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a88dd4:      	ldur	x8, [x29, #-0x8]
ffffff8008a88dd8:      	ldr	x9, [x9, #0xf08]
ffffff8008a88ddc:      	cmp	x9, x8
ffffff8008a88de0:      	b.ne	0xffffff8008a88e00 <gtp_i2c_write+0x148>
ffffff8008a88de4:      	mov	w0, w22
ffffff8008a88de8:      	ldr	x23, [sp, #0x30]
ffffff8008a88dec:      	ldp	x20, x19, [sp, #0x50]
ffffff8008a88df0:      	ldp	x22, x21, [sp, #0x40]
ffffff8008a88df4:      	ldp	x29, x30, [sp, #0x20]
ffffff8008a88df8:      	add	sp, sp, #0x60
ffffff8008a88dfc:      	ret
ffffff8008a88e00:      	bl	0xffffff80080bd628 <__stack_chk_fail>
ffffff8008a88e04:      	nop

ffffff8008a88e08 <gtp_i2c_read_dbl_check>:
ffffff8008a88e08:      	sub	sp, sp, #0x90
ffffff8008a88e0c:      	stp	x29, x30, [sp, #0x30]
ffffff8008a88e10:      	add	x29, sp, #0x30
ffffff8008a88e14:      	str	x27, [sp, #0x40]
ffffff8008a88e18:      	stp	x26, x25, [sp, #0x50]
ffffff8008a88e1c:      	stp	x24, x23, [sp, #0x60]
ffffff8008a88e20:      	stp	x22, x21, [sp, #0x70]
ffffff8008a88e24:      	stp	x20, x19, [sp, #0x80]
ffffff8008a88e28:      	adrp	x8, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a88e2c:      	mov	w19, w3
ffffff8008a88e30:      	mov	x20, x2
ffffff8008a88e34:      	mov	w21, w1
ffffff8008a88e38:      	mov	x22, x0
ffffff8008a88e3c:      	mov	w26, wzr
ffffff8008a88e40:      	ldr	x8, [x8, #0xf08]
ffffff8008a88e44:      	mov	w24, #0xaa      // =170
ffffff8008a88e48:      	mov	w25, #0xab      // =171
ffffff8008a88e4c:      	stur	x8, [x29, #-0x8]
ffffff8008a88e50:      	add	w8, w3, #0x2
ffffff8008a88e54:      	sxtw	x23, w8
ffffff8008a88e58:      	rev	w8, w1
ffffff8008a88e5c:      	lsr	w27, w8, #16
ffffff8008a88e60:      	stp	xzr, xzr, [sp, #0x18]
ffffff8008a88e64:      	stp	xzr, xzr, [sp, #0x8]
ffffff8008a88e68:      	and	w8, w26, #0xff
ffffff8008a88e6c:      	cmp	w8, #0x3
ffffff8008a88e70:      	b.eq	0xffffff8008a88ef0 <gtp_i2c_read_dbl_check+0xe8>
ffffff8008a88e74:      	add	x0, sp, #0x18
ffffff8008a88e78:      	mov	w1, w24
ffffff8008a88e7c:      	mov	w2, #0x10       // =16
ffffff8008a88e80:      	add	w26, w26, #0x1
ffffff8008a88e84:      	bl	0xffffff80091d4d00 <memset>
ffffff8008a88e88:      	add	x1, sp, #0x18
ffffff8008a88e8c:      	mov	x0, x22
ffffff8008a88e90:      	mov	w2, w23
ffffff8008a88e94:      	strh	w27, [sp, #0x18]
ffffff8008a88e98:      	bl	0xffffff8008a88a80 <gtp_i2c_read>
ffffff8008a88e9c:      	add	x0, sp, #0x8
ffffff8008a88ea0:      	mov	w1, w25
ffffff8008a88ea4:      	mov	w2, #0x10       // =16
ffffff8008a88ea8:      	bl	0xffffff80091d4d00 <memset>
ffffff8008a88eac:      	add	x1, sp, #0x8
ffffff8008a88eb0:      	mov	x0, x22
ffffff8008a88eb4:      	mov	w2, w23
ffffff8008a88eb8:      	strh	w27, [sp, #0x8]
ffffff8008a88ebc:      	bl	0xffffff8008a88a80 <gtp_i2c_read>
ffffff8008a88ec0:      	add	x0, sp, #0x18
ffffff8008a88ec4:      	add	x1, sp, #0x8
ffffff8008a88ec8:      	mov	x2, x23
ffffff8008a88ecc:      	bl	0xffffff80091d4824 <memcmp>
ffffff8008a88ed0:      	cbnz	w0, 0xffffff8008a88e68 <gtp_i2c_read_dbl_check+0x60>
ffffff8008a88ed4:      	add	x8, sp, #0x8
ffffff8008a88ed8:      	mov	x0, x20
ffffff8008a88edc:      	orr	x1, x8, #0x2
ffffff8008a88ee0:      	sxtw	x2, w19
ffffff8008a88ee4:      	bl	0xffffff80091d4a00 <memcpy>
ffffff8008a88ee8:      	mov	w0, #0x1        // =1
ffffff8008a88eec:      	b	0xffffff8008a88f08 <gtp_i2c_read_dbl_check+0x100>
ffffff8008a88ef0:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a88ef4:      	and	w1, w21, #0xffff
ffffff8008a88ef8:      	add	x0, x0, #0x9be
ffffff8008a88efc:      	mov	w2, w19
ffffff8008a88f00:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a88f04:      	mov	w0, wzr
ffffff8008a88f08:      	adrp	x9, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a88f0c:      	ldur	x8, [x29, #-0x8]
ffffff8008a88f10:      	ldr	x9, [x9, #0xf08]
ffffff8008a88f14:      	cmp	x9, x8
ffffff8008a88f18:      	b.ne	0xffffff8008a88f3c <gtp_i2c_read_dbl_check+0x134>
ffffff8008a88f1c:      	ldp	x20, x19, [sp, #0x80]
ffffff8008a88f20:      	ldr	x27, [sp, #0x40]
ffffff8008a88f24:      	ldp	x22, x21, [sp, #0x70]
ffffff8008a88f28:      	ldp	x24, x23, [sp, #0x60]
ffffff8008a88f2c:      	ldp	x26, x25, [sp, #0x50]
ffffff8008a88f30:      	ldp	x29, x30, [sp, #0x30]
ffffff8008a88f34:      	add	sp, sp, #0x90
ffffff8008a88f38:      	ret
ffffff8008a88f3c:      	bl	0xffffff80080bd628 <__stack_chk_fail>

ffffff8008a88f40 <gtp_send_cfg>:
ffffff8008a88f40:      	mov	w0, #0x2        // =2
ffffff8008a88f44:      	ret

ffffff8008a88f48 <gtp_irq_disable>:
ffffff8008a88f48:      	stp	x29, x30, [sp, #-0x20]!
ffffff8008a88f4c:      	stp	x20, x19, [sp, #0x10]
ffffff8008a88f50:      	mov	x29, sp
ffffff8008a88f54:      	mov	x19, x0
ffffff8008a88f58:      	bl	0xffffff80091f56a0 <_raw_spin_lock_irqsave>
ffffff8008a88f5c:      	ldr	w8, [x19, #0x78]
ffffff8008a88f60:      	mov	x20, x0
ffffff8008a88f64:      	cbnz	w8, 0xffffff8008a88f7c <gtp_irq_disable+0x34>
ffffff8008a88f68:      	mov	w8, #0x1        // =1
ffffff8008a88f6c:      	ldr	x9, [x19, #0x8]
ffffff8008a88f70:      	str	w8, [x19, #0x78]
ffffff8008a88f74:      	ldr	w0, [x9, #0x318]
ffffff8008a88f78:      	bl	0xffffff8008149078 <disable_irq_nosync>
ffffff8008a88f7c:      	mov	x0, x19
ffffff8008a88f80:      	mov	x1, x20
ffffff8008a88f84:      	bl	0xffffff80091f57d0 <_raw_spin_unlock_irqrestore>
ffffff8008a88f88:      	ldp	x20, x19, [sp, #0x10]
ffffff8008a88f8c:      	ldp	x29, x30, [sp], #0x20
ffffff8008a88f90:      	ret
ffffff8008a88f94:      	nop

ffffff8008a88f98 <gtp_irq_enable>:
ffffff8008a88f98:      	stp	x29, x30, [sp, #-0x20]!
ffffff8008a88f9c:      	stp	x20, x19, [sp, #0x10]
ffffff8008a88fa0:      	mov	x29, sp
ffffff8008a88fa4:      	mov	x19, x0
ffffff8008a88fa8:      	bl	0xffffff80091f56a0 <_raw_spin_lock_irqsave>
ffffff8008a88fac:      	ldr	w8, [x19, #0x78]
ffffff8008a88fb0:      	mov	x20, x0
ffffff8008a88fb4:      	cbz	w8, 0xffffff8008a88fc8 <gtp_irq_enable+0x30>
ffffff8008a88fb8:      	ldr	x8, [x19, #0x8]
ffffff8008a88fbc:      	ldr	w0, [x8, #0x318]
ffffff8008a88fc0:      	bl	0xffffff80081492e8 <enable_irq>
ffffff8008a88fc4:      	str	wzr, [x19, #0x78]
ffffff8008a88fc8:      	mov	x0, x19
ffffff8008a88fcc:      	mov	x1, x20
ffffff8008a88fd0:      	bl	0xffffff80091f57d0 <_raw_spin_unlock_irqrestore>
ffffff8008a88fd4:      	ldp	x20, x19, [sp, #0x10]
ffffff8008a88fd8:      	ldp	x29, x30, [sp], #0x20
ffffff8008a88fdc:      	ret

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

ffffff8008a89200 <gtp_read_version>:
ffffff8008a89200:      	sub	sp, sp, #0x30
ffffff8008a89204:      	stp	x29, x30, [sp, #0x10]
ffffff8008a89208:      	add	x29, sp, #0x10
ffffff8008a8920c:      	stp	x20, x19, [sp, #0x20]
ffffff8008a89210:      	adrp	x8, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a89214:      	mov	x20, x1
ffffff8008a89218:      	mov	w9, #0x4081     // =16513
ffffff8008a8921c:      	mov	x1, sp
ffffff8008a89220:      	mov	w2, #0x8        // =8
ffffff8008a89224:      	ldr	x8, [x8, #0xf08]
ffffff8008a89228:      	str	x8, [sp, #0x8]
ffffff8008a8922c:      	str	x9, [sp]
ffffff8008a89230:      	bl	0xffffff8008a88a80 <gtp_i2c_read>
ffffff8008a89234:      	mov	w19, w0
ffffff8008a89238:      	tbnz	w0, #0x1f, 0xffffff8008a8924c <gtp_read_version+0x4c>
ffffff8008a8923c:      	cbz	x20, 0xffffff8008a89258 <gtp_read_version+0x58>
ffffff8008a89240:      	ldrh	w8, [sp, #0x6]
ffffff8008a89244:      	strh	w8, [x20]
ffffff8008a89248:      	b	0xffffff8008a89258 <gtp_read_version+0x58>
ffffff8008a8924c:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a89250:      	add	x0, x0, #0xa45
ffffff8008a89254:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a89258:      	adrp	x9, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a8925c:      	ldr	x8, [sp, #0x8]
ffffff8008a89260:      	ldr	x9, [x9, #0xf08]
ffffff8008a89264:      	cmp	x9, x8
ffffff8008a89268:      	b.ne	0xffffff8008a89280 <gtp_read_version+0x80>
ffffff8008a8926c:      	mov	w0, w19
ffffff8008a89270:      	ldp	x20, x19, [sp, #0x20]
ffffff8008a89274:      	ldp	x29, x30, [sp, #0x10]
ffffff8008a89278:      	add	sp, sp, #0x30
ffffff8008a8927c:      	ret
ffffff8008a89280:      	bl	0xffffff80080bd628 <__stack_chk_fail>
ffffff8008a89284:      	nop

ffffff8008a89288 <ts_init>:
ffffff8008a89288:      	stp	x29, x30, [sp, #-0x10]!
ffffff8008a8928c:      	mov	x29, sp
ffffff8008a89290:      	adrp	x1, 0xffffff800a11e000 <input_ida>
ffffff8008a89294:      	mov	x0, xzr
ffffff8008a89298:      	add	x1, x1, #0xec8
ffffff8008a8929c:      	bl	0xffffff8008ab0c20 <i2c_register_driver>
ffffff8008a892a0:      	mov	w0, wzr
ffffff8008a892a4:      	ldp	x29, x30, [sp], #0x10
ffffff8008a892a8:      	ret
ffffff8008a892ac:      	nop

ffffff8008a892b0 <goodix_ts_init>:
ffffff8008a892b0:      	stp	x29, x30, [sp, #-0x10]!
ffffff8008a892b4:      	mov	x29, sp
ffffff8008a892b8:      	adrp	x0, 0xffffff8009907000 <get_compat_mode1_syscalls.mode1_syscalls_32+0xf8b4>
ffffff8008a892bc:      	mov	w1, #0xa        // =10
ffffff8008a892c0:      	adrp	x5, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a892c4:      	add	x0, x0, #0x6bc
ffffff8008a892c8:      	movk	w1, #0xe, lsl #16
ffffff8008a892cc:      	add	x5, x5, #0x1de
ffffff8008a892d0:      	mov	w2, #0x1        // =1
ffffff8008a892d4:      	mov	x3, xzr
ffffff8008a892d8:      	mov	x4, xzr
ffffff8008a892dc:      	bl	0xffffff80080e0418 <__alloc_workqueue_key>
ffffff8008a892e0:      	adrp	x8, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a892e4:      	str	x0, [x8, #0xf80]
ffffff8008a892e8:      	cbz	x0, 0xffffff8008a89304 <goodix_ts_init+0x54>
ffffff8008a892ec:      	adrp	x1, 0xffffff800a11e000 <input_ida>
ffffff8008a892f0:      	mov	x0, xzr
ffffff8008a892f4:      	add	x1, x1, #0xec8
ffffff8008a892f8:      	bl	0xffffff8008ab0c20 <i2c_register_driver>
ffffff8008a892fc:      	ldp	x29, x30, [sp], #0x10
ffffff8008a89300:      	ret
ffffff8008a89304:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a89308:      	add	x0, x0, #0x1e8
ffffff8008a8930c:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a89310:      	mov	w0, #-0xc       // =-12
ffffff8008a89314:      	ldp	x29, x30, [sp], #0x10
ffffff8008a89318:      	ret
ffffff8008a8931c:      	nop

ffffff8008a89320 <goodix_ts_exit>:
ffffff8008a89320:      	stp	x29, x30, [sp, #-0x20]!
ffffff8008a89324:      	str	x19, [sp, #0x10]
ffffff8008a89328:      	mov	x29, sp
ffffff8008a8932c:      	adrp	x0, 0xffffff8009907000 <get_compat_mode1_syscalls.mode1_syscalls_32+0xf8b4>
ffffff8008a89330:      	mov	w1, #0xa        // =10
ffffff8008a89334:      	adrp	x5, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a89338:      	add	x0, x0, #0x6bc
ffffff8008a8933c:      	movk	w1, #0xe, lsl #16
ffffff8008a89340:      	add	x5, x5, #0x1de
ffffff8008a89344:      	mov	w2, #0x1        // =1
ffffff8008a89348:      	mov	x3, xzr
ffffff8008a8934c:      	mov	x4, xzr
ffffff8008a89350:      	bl	0xffffff80080e0418 <__alloc_workqueue_key>
ffffff8008a89354:      	adrp	x19, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a89358:      	str	x0, [x19, #0xf80]
ffffff8008a8935c:      	cbz	x0, 0xffffff8008a89374 <goodix_ts_exit+0x54>
ffffff8008a89360:      	adrp	x1, 0xffffff800a11e000 <input_ida>
ffffff8008a89364:      	mov	x0, xzr
ffffff8008a89368:      	add	x1, x1, #0xec8
ffffff8008a8936c:      	bl	0xffffff8008ab0c20 <i2c_register_driver>
ffffff8008a89370:      	b	0xffffff8008a89380 <goodix_ts_exit+0x60>
ffffff8008a89374:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a89378:      	add	x0, x0, #0x1e8
ffffff8008a8937c:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a89380:      	adrp	x0, 0xffffff800a11e000 <input_ida>
ffffff8008a89384:      	add	x0, x0, #0xec8
ffffff8008a89388:      	bl	0xffffff8008ab0ce8 <i2c_del_driver>
ffffff8008a8938c:      	ldr	x0, [x19, #0xf80]
ffffff8008a89390:      	cbz	x0, 0xffffff8008a89398 <goodix_ts_exit+0x78>
ffffff8008a89394:      	bl	0xffffff80080e0c10 <destroy_workqueue>
ffffff8008a89398:      	ldr	x19, [sp, #0x10]
ffffff8008a8939c:      	ldp	x29, x30, [sp], #0x20
ffffff8008a893a0:      	ret
ffffff8008a893a4:      	nop

ffffff8008a893a8 <goodix_ts_probe>:
ffffff8008a893a8:      	sub	sp, sp, #0x80
ffffff8008a893ac:      	stp	x29, x30, [sp, #0x30]
ffffff8008a893b0:      	add	x29, sp, #0x30
ffffff8008a893b4:      	str	x25, [sp, #0x40]
ffffff8008a893b8:      	stp	x24, x23, [sp, #0x50]
ffffff8008a893bc:      	stp	x22, x21, [sp, #0x60]
ffffff8008a893c0:      	stp	x20, x19, [sp, #0x70]
ffffff8008a893c4:      	adrp	x8, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a893c8:      	mov	x20, x0
ffffff8008a893cc:      	adrp	x1, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a893d0:      	add	x1, x1, #0xa99
ffffff8008a893d4:      	ldr	x8, [x8, #0xf08]
ffffff8008a893d8:      	stur	x8, [x29, #-0x8]
ffffff8008a893dc:      	ldr	x22, [x0, #0x298]
ffffff8008a893e0:      	adrp	x0, 0xffffff8009997000 <vm_pre_emphasis+0x2183b>
ffffff8008a893e4:      	add	x0, x0, #0x1bf
ffffff8008a893e8:      	bl	0xffffff80088b5b90 <GetIniKeyInt>
ffffff8008a893ec:      	mov	w21, w0
ffffff8008a893f0:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a893f4:      	adrp	x1, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a893f8:      	add	x0, x0, #0xaa4
ffffff8008a893fc:      	add	x1, x1, #0xacc
ffffff8008a89400:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a89404:      	ldrh	w1, [x20, #0x2]
ffffff8008a89408:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a8940c:      	add	x0, x0, #0xadd
ffffff8008a89410:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a89414:      	bl	0xffffff80088b6578 <zxw_get_touch_type>
ffffff8008a89418:      	cmp	w0, #0x6
ffffff8008a8941c:      	b.ne	0xffffff8008a894dc <goodix_ts_probe+0x134>
ffffff8008a89420:      	adrp	x8, 0xffffff8009add000 <iw_priv_type_size+0xc73>
ffffff8008a89424:      	mov	w19, #0x108     // =264
ffffff8008a89428:      	add	x8, x8, #0x5f0
ffffff8008a8942c:      	mov	w1, #0x80c0     // =32960
ffffff8008a89430:      	movk	w1, #0x140, lsl #16
ffffff8008a89434:      	mov	x2, x19
ffffff8008a89438:      	ldr	x0, [x8, #0x48]
ffffff8008a8943c:      	bl	0xffffff8008260708 <kmem_cache_alloc_trace>
ffffff8008a89440:      	adrp	x21, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a89444:      	mov	w1, wzr
ffffff8008a89448:      	mov	x2, x19
ffffff8008a8944c:      	str	x0, [x21, #0xf50]
ffffff8008a89450:      	bl	0xffffff80091d4d00 <memset>
ffffff8008a89454:      	bl	0xffffff80088b6208 <zxw_get_touch_width_height>
ffffff8008a89458:      	ldr	x8, [x21, #0xf50]
ffffff8008a8945c:      	lsr	w9, w0, #16
ffffff8008a89460:      	strh	w9, [x8, #0x80]
ffffff8008a89464:      	bl	0xffffff80088b6208 <zxw_get_touch_width_height>
ffffff8008a89468:      	ldr	x1, [x21, #0xf50]
ffffff8008a8946c:      	ldrh	w8, [x1, #0x80]
ffffff8008a89470:      	strh	w0, [x1, #0x82]
ffffff8008a89474:      	cmp	w8, w0, uxth
ffffff8008a89478:      	b.ls	0xffffff8008a89484 <goodix_ts_probe+0xdc>
ffffff8008a8947c:      	strh	w0, [x1, #0x80]
ffffff8008a89480:      	strh	w8, [x1, #0x82]
ffffff8008a89484:      	mov	x0, x20
ffffff8008a89488:      	bl	0xffffff8008a89e80 <gtp_request_input_dev>
ffffff8008a8948c:      	ldr	x8, [x21, #0xf50]
ffffff8008a89490:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a89494:      	add	x0, x0, #0xb0a
ffffff8008a89498:      	ldrh	w1, [x8, #0x80]
ffffff8008a8949c:      	ldrh	w2, [x8, #0x82]
ffffff8008a894a0:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a894a4:      	mov	w22, wzr
ffffff8008a894a8:      	adrp	x9, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a894ac:      	ldur	x8, [x29, #-0x8]
ffffff8008a894b0:      	ldr	x9, [x9, #0xf08]
ffffff8008a894b4:      	cmp	x9, x8
ffffff8008a894b8:      	b.ne	0xffffff8008a89e00 <goodix_ts_probe+0xa58>
ffffff8008a894bc:      	mov	w0, w22
ffffff8008a894c0:      	ldr	x25, [sp, #0x40]
ffffff8008a894c4:      	ldp	x20, x19, [sp, #0x70]
ffffff8008a894c8:      	ldp	x22, x21, [sp, #0x60]
ffffff8008a894cc:      	ldp	x24, x23, [sp, #0x50]
ffffff8008a894d0:      	ldp	x29, x30, [sp, #0x30]
ffffff8008a894d4:      	add	sp, sp, #0x80
ffffff8008a894d8:      	ret
ffffff8008a894dc:      	bl	0xffffff80088b6578 <zxw_get_touch_type>
ffffff8008a894e0:      	cmp	w0, #0x1
ffffff8008a894e4:      	b.eq	0xffffff8008a89500 <goodix_ts_probe+0x158>
ffffff8008a894e8:      	bl	0xffffff80088b6578 <zxw_get_touch_type>
ffffff8008a894ec:      	cmp	w0, #0x4
ffffff8008a894f0:      	b.eq	0xffffff8008a89500 <goodix_ts_probe+0x158>
ffffff8008a894f4:      	bl	0xffffff80088b6578 <zxw_get_touch_type>
ffffff8008a894f8:      	cmp	w0, #0x65
ffffff8008a894fc:      	b.ne	0xffffff8008a898c4 <goodix_ts_probe+0x51c>
ffffff8008a89500:      	bl	0xffffff80088b6578 <zxw_get_touch_type>
ffffff8008a89504:      	cmp	w0, #0x4
ffffff8008a89508:      	b.ne	0xffffff8008a89518 <goodix_ts_probe+0x170>
ffffff8008a8950c:      	ldrh	w8, [x20, #0x2]
ffffff8008a89510:      	cmp	w8, #0x5d
ffffff8008a89514:      	b.ne	0xffffff8008a898b4 <goodix_ts_probe+0x50c>
ffffff8008a89518:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a8951c:      	adrp	x1, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a89520:      	add	x0, x0, #0xb89
ffffff8008a89524:      	add	x1, x1, #0xb97
ffffff8008a89528:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8952c:      	bl	0xffffff80088b6578 <zxw_get_touch_type>
ffffff8008a89530:      	adrp	x19, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a89534:      	cmp	w0, #0x65
ffffff8008a89538:      	b.ne	0xffffff8008a8954c <goodix_ts_probe+0x1a4>
ffffff8008a8953c:      	bl	0xffffff80087909b8 <is_hx_screen_touch>
ffffff8008a89540:      	mov	w1, w0
ffffff8008a89544:      	str	w0, [x19, #0xf4c]
ffffff8008a89548:      	b	0xffffff8008a89550 <goodix_ts_probe+0x1a8>
ffffff8008a8954c:      	ldr	w1, [x19, #0xf4c]
ffffff8008a89550:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a89554:      	add	x0, x0, #0xba7
ffffff8008a89558:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8955c:      	ldr	x0, [x20, #0x18]
ffffff8008a89560:      	adrp	x9, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a89564:      	str	x20, [x9, #0xf40]
ffffff8008a89568:      	ldr	x8, [x0, #0x10]
ffffff8008a8956c:      	ldr	x8, [x8, #0x10]
ffffff8008a89570:      	blr	x8
ffffff8008a89574:      	tbnz	w0, #0x0, 0xffffff8008a8958c <goodix_ts_probe+0x1e4>
ffffff8008a89578:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a8957c:      	add	x0, x0, #0xbbe
ffffff8008a89580:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a89584:      	mov	w22, #-0x13     // =-19
ffffff8008a89588:      	b	0xffffff8008a894a8 <goodix_ts_probe+0x100>
ffffff8008a8958c:      	adrp	x8, 0xffffff8009add000 <iw_priv_type_size+0xc73>
ffffff8008a89590:      	mov	w1, #0x80c0     // =32960
ffffff8008a89594:      	add	x8, x8, #0x5f0
ffffff8008a89598:      	mov	w2, #0x108      // =264
ffffff8008a8959c:      	movk	w1, #0x140, lsl #16
ffffff8008a895a0:      	ldr	x0, [x8, #0x48]
ffffff8008a895a4:      	bl	0xffffff8008260708 <kmem_cache_alloc_trace>
ffffff8008a895a8:      	cbz	x0, 0xffffff8008a898d4 <goodix_ts_probe+0x52c>
ffffff8008a895ac:      	mov	w2, #0x108      // =264
ffffff8008a895b0:      	mov	w1, wzr
ffffff8008a895b4:      	mov	x19, x0
ffffff8008a895b8:      	add	x23, x20, #0x20
ffffff8008a895bc:      	bl	0xffffff80091d4d00 <memset>
ffffff8008a895c0:      	cbz	x22, 0xffffff8008a898f4 <goodix_ts_probe+0x54c>
ffffff8008a895c4:      	adrp	x1, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a895c8:      	add	x2, sp, #0x4
ffffff8008a895cc:      	add	x1, x1, #0xc30
ffffff8008a895d0:      	mov	x0, x22
ffffff8008a895d4:      	mov	w3, #0x1        // =1
ffffff8008a895d8:      	mov	x4, xzr
ffffff8008a895dc:      	bl	0xffffff8008cf8870 <of_property_read_variable_u32_array>
ffffff8008a895e0:      	tbnz	w0, #0x1f, 0xffffff8008a898e8 <goodix_ts_probe+0x540>
ffffff8008a895e4:      	adrp	x1, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a895e8:      	add	x3, x19, #0xf8
ffffff8008a895ec:      	add	x1, x1, #0xc4a
ffffff8008a895f0:      	mov	x0, x22
ffffff8008a895f4:      	mov	w2, wzr
ffffff8008a895f8:      	bl	0xffffff80085389a8 <of_get_named_gpio_flags>
ffffff8008a895fc:      	mov	x24, x19
ffffff8008a89600:      	adrp	x1, 0xffffff80099f3000 <f_midi_cin_length+0xb5e8>
ffffff8008a89604:      	add	x1, x1, #0x710
ffffff8008a89608:      	add	x3, sp, #0xc
ffffff8008a8960c:      	mov	w2, wzr
ffffff8008a89610:      	str	w0, [x24, #0xdc]!
ffffff8008a89614:      	mov	x0, x22
ffffff8008a89618:      	bl	0xffffff80085389a8 <of_get_named_gpio_flags>
ffffff8008a8961c:      	mov	x25, x19
ffffff8008a89620:      	adrp	x1, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a89624:      	add	x1, x1, #0xc55
ffffff8008a89628:      	add	x3, sp, #0x8
ffffff8008a8962c:      	mov	w2, wzr
ffffff8008a89630:      	str	w0, [x25, #0xe4]!
ffffff8008a89634:      	mov	x0, x22
ffffff8008a89638:      	bl	0xffffff80085389a8 <of_get_named_gpio_flags>
ffffff8008a8963c:      	adrp	x1, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a89640:      	stur	w0, [x25, #-0x4]
ffffff8008a89644:      	add	x1, x1, #0xc60
ffffff8008a89648:      	add	x2, sp, #0x4
ffffff8008a8964c:      	mov	x0, x22
ffffff8008a89650:      	mov	w3, #0x1        // =1
ffffff8008a89654:      	mov	x4, xzr
ffffff8008a89658:      	bl	0xffffff8008cf8870 <of_property_read_variable_u32_array>
ffffff8008a8965c:      	tbnz	w0, #0x1f, 0xffffff8008a898e8 <goodix_ts_probe+0x540>
ffffff8008a89660:      	adrp	x1, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a89664:      	add	x2, sp, #0x4
ffffff8008a89668:      	add	x1, x1, #0xc66
ffffff8008a8966c:      	mov	x0, x22
ffffff8008a89670:      	mov	w3, #0x1        // =1
ffffff8008a89674:      	mov	x4, xzr
ffffff8008a89678:      	bl	0xffffff8008cf8870 <of_property_read_variable_u32_array>
ffffff8008a8967c:      	tbnz	w0, #0x1f, 0xffffff8008a8990c <goodix_ts_probe+0x564>
ffffff8008a89680:      	mov	x8, #0xfffffffe0 // =68719476704
ffffff8008a89684:      	add	x9, x19, #0x60
ffffff8008a89688:      	strb	wzr, [x19, #0xf0]
ffffff8008a8968c:      	adrp	x10, 0xffffff8008a8a000 <gtp_request_input_dev+0x180>
ffffff8008a89690:      	adrp	x1, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a89694:      	add	x10, x10, #0x60
ffffff8008a89698:      	str	x8, [x19, #0x58]
ffffff8008a8969c:      	add	x1, x1, #0xf0f
ffffff8008a896a0:      	str	x9, [x19, #0x60]
ffffff8008a896a4:      	ldr	w0, [x19, #0xe4]
ffffff8008a896a8:      	stp	x9, x10, [x19, #0x68]
ffffff8008a896ac:      	str	x20, [x19, #0x8]
ffffff8008a896b0:      	str	wzr, [x19]
ffffff8008a896b4:      	str	x19, [x20, #0xb8]
ffffff8008a896b8:      	strb	wzr, [x19, #0x89]
ffffff8008a896bc:      	bl	0xffffff80085386f0 <gpio_request>
ffffff8008a896c0:      	tbnz	w0, #0x1f, 0xffffff8008a89918 <goodix_ts_probe+0x570>
ffffff8008a896c4:      	ldr	w0, [x24]
ffffff8008a896c8:      	adrp	x1, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a896cc:      	add	x1, x1, #0xf52
ffffff8008a896d0:      	bl	0xffffff80085386f0 <gpio_request>
ffffff8008a896d4:      	ldr	w1, [x24]
ffffff8008a896d8:      	mov	w22, w0
ffffff8008a896dc:      	tbnz	w0, #0x1f, 0xffffff8008a89930 <goodix_ts_probe+0x588>
ffffff8008a896e0:      	mov	w0, w1
ffffff8008a896e4:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff8008a896e8:      	bl	0xffffff80085342c8 <gpiod_direction_input>
ffffff8008a896ec:      	ldr	w0, [x19, #0xe4]
ffffff8008a896f0:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff8008a896f4:      	bl	0xffffff80085342c8 <gpiod_direction_input>
ffffff8008a896f8:      	ldr	x0, [x19, #0x8]
ffffff8008a896fc:      	mov	w1, #0x14       // =20
ffffff8008a89700:      	bl	0xffffff8008a88be8 <gtp_reset_guitar>
ffffff8008a89704:      	ldr	w0, [x19, #0xdc]
ffffff8008a89708:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff8008a8970c:      	bl	0xffffff80085342c8 <gpiod_direction_input>
ffffff8008a89710:      	sxtb	w22, w22
ffffff8008a89714:      	tbnz	w22, #0x1f, 0xffffff8008a89950 <goodix_ts_probe+0x5a8>
ffffff8008a89718:      	cmp	w21, #0x17
ffffff8008a8971c:      	b.ne	0xffffff8008a89728 <goodix_ts_probe+0x380>
ffffff8008a89720:      	mov	w0, #0x1f4      // =500
ffffff8008a89724:      	bl	0xffffff8008163100 <msleep>
ffffff8008a89728:      	bl	0xffffff80088b6578 <zxw_get_touch_type>
ffffff8008a8972c:      	cmp	w0, #0x65
ffffff8008a89730:      	b.eq	0xffffff8008a89784 <goodix_ts_probe+0x3dc>
ffffff8008a89734:      	mov	x0, x20
ffffff8008a89738:      	bl	0xffffff8008a8a360 <gtp_i2c_test>
ffffff8008a8973c:      	sxtb	w8, w0
ffffff8008a89740:      	tbz	w8, #0x1f, 0xffffff8008a89758 <goodix_ts_probe+0x3b0>
ffffff8008a89744:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a89748:      	mov	w1, #0x5d       // =93
ffffff8008a8974c:      	add	x0, x0, #0xcab
ffffff8008a89750:      	strh	w1, [x20, #0x2]
ffffff8008a89754:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a89758:      	mov	x0, x20
ffffff8008a8975c:      	bl	0xffffff8008a8a360 <gtp_i2c_test>
ffffff8008a89760:      	sxtb	w8, w0
ffffff8008a89764:      	tbnz	w8, #0x1f, 0xffffff8008a89970 <goodix_ts_probe+0x5c8>
ffffff8008a89768:      	mov	w8, #0x4081     // =16513
ffffff8008a8976c:      	add	x1, sp, #0x10
ffffff8008a89770:      	mov	x0, x20
ffffff8008a89774:      	mov	w2, #0x8        // =8
ffffff8008a89778:      	str	x8, [sp, #0x10]
ffffff8008a8977c:      	bl	0xffffff8008a88a80 <gtp_i2c_read>
ffffff8008a89780:      	tbnz	w0, #0x1f, 0xffffff8008a8998c <goodix_ts_probe+0x5e4>
ffffff8008a89784:      	bl	0xffffff80088b6670 <zxw_get_touch_rotation>
ffffff8008a89788:      	mov	w21, w0
ffffff8008a8978c:      	bl	0xffffff80088b6208 <zxw_get_touch_width_height>
ffffff8008a89790:      	mov	w22, w0
ffffff8008a89794:      	bl	0xffffff80088b6208 <zxw_get_touch_width_height>
ffffff8008a89798:      	ldrh	w8, [x19, #0x80]
ffffff8008a8979c:      	mov	w9, #0xf0       // =240
ffffff8008a897a0:      	strb	w9, [x19, #0x8a]
ffffff8008a897a4:      	cbnz	w8, 0xffffff8008a89aa4 <goodix_ts_probe+0x6fc>
ffffff8008a897a8:      	ldrh	w8, [x19, #0x82]
ffffff8008a897ac:      	cbnz	w8, 0xffffff8008a89aa4 <goodix_ts_probe+0x6fc>
ffffff8008a897b0:      	mov	w23, w0
ffffff8008a897b4:      	ldr	x0, [x19, #0x8]
ffffff8008a897b8:      	mov	w1, #0x8146     // =33094
ffffff8008a897bc:      	add	x2, sp, #0x10
ffffff8008a897c0:      	mov	w3, #0x1        // =1
ffffff8008a897c4:      	bl	0xffffff8008a88e08 <gtp_i2c_read_dbl_check>
ffffff8008a897c8:      	cmp	w0, #0x1
ffffff8008a897cc:      	b.ne	0xffffff8008a899dc <goodix_ts_probe+0x634>
ffffff8008a897d0:      	ldr	x0, [x19, #0x8]
ffffff8008a897d4:      	mov	w1, #0x8147     // =33095
ffffff8008a897d8:      	sub	x2, x29, #0xc
ffffff8008a897dc:      	mov	w3, #0x1        // =1
ffffff8008a897e0:      	bl	0xffffff8008a88e08 <gtp_i2c_read_dbl_check>
ffffff8008a897e4:      	cmp	w0, #0x1
ffffff8008a897e8:      	b.ne	0xffffff8008a899dc <goodix_ts_probe+0x634>
ffffff8008a897ec:      	ldr	x0, [x19, #0x8]
ffffff8008a897f0:      	mov	w1, #0x8148     // =33096
ffffff8008a897f4:      	sub	x2, x29, #0x10
ffffff8008a897f8:      	mov	w3, #0x1        // =1
ffffff8008a897fc:      	bl	0xffffff8008a88e08 <gtp_i2c_read_dbl_check>
ffffff8008a89800:      	cmp	w0, #0x1
ffffff8008a89804:      	b.ne	0xffffff8008a899dc <goodix_ts_probe+0x634>
ffffff8008a89808:      	ldr	x0, [x19, #0x8]
ffffff8008a8980c:      	mov	w1, #0x8149     // =33097
ffffff8008a89810:      	sub	x2, x29, #0x14
ffffff8008a89814:      	mov	w3, #0x1        // =1
ffffff8008a89818:      	bl	0xffffff8008a88e08 <gtp_i2c_read_dbl_check>
ffffff8008a8981c:      	cmp	w0, #0x1
ffffff8008a89820:      	b.ne	0xffffff8008a899dc <goodix_ts_probe+0x634>
ffffff8008a89824:      	adrp	x0, 0xffffff8009997000 <vm_pre_emphasis+0x2183b>
ffffff8008a89828:      	adrp	x1, 0xffffff8009997000 <vm_pre_emphasis+0x2183b>
ffffff8008a8982c:      	add	x0, x0, #0x1bf
ffffff8008a89830:      	add	x1, x1, #0x1ca
ffffff8008a89834:      	bl	0xffffff80088b5b90 <GetIniKeyInt>
ffffff8008a89838:      	cmp	w0, #0x50
ffffff8008a8983c:      	b.ne	0xffffff8008a899dc <goodix_ts_probe+0x634>
ffffff8008a89840:      	ldrb	w1, [sp, #0x10]
ffffff8008a89844:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a89848:      	ldurb	w2, [x29, #-0xc]
ffffff8008a8984c:      	add	x0, x0, #0xfc5
ffffff8008a89850:      	ldurb	w3, [x29, #-0x10]
ffffff8008a89854:      	and	w23, w23, #0xffff
ffffff8008a89858:      	ldurb	w4, [x29, #-0x14]
ffffff8008a8985c:      	lsr	w22, w22, #16
ffffff8008a89860:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a89864:      	ldurb	w8, [x29, #-0xc]
ffffff8008a89868:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8986c:      	ldrb	w1, [sp, #0x10]
ffffff8008a89870:      	add	x0, x0, #0xc
ffffff8008a89874:      	ldurb	w9, [x29, #-0x14]
ffffff8008a89878:      	ldurb	w2, [x29, #-0x10]
ffffff8008a8987c:      	bfi	w1, w8, #8, #8
ffffff8008a89880:      	bfi	w2, w9, #8, #8
ffffff8008a89884:      	strh	w1, [x19, #0x80]
ffffff8008a89888:      	strh	w2, [x19, #0x82]
ffffff8008a8988c:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a89890:      	ldrh	w9, [x19, #0x80]
ffffff8008a89894:      	ldrh	w8, [x19, #0x82]
ffffff8008a89898:      	cmp	w9, w8
ffffff8008a8989c:      	b.hs	0xffffff8008a89c78 <goodix_ts_probe+0x8d0>
ffffff8008a898a0:      	cmp	w22, w23
ffffff8008a898a4:      	b.hi	0xffffff8008a89c80 <goodix_ts_probe+0x8d8>
ffffff8008a898a8:      	mov	w10, w8
ffffff8008a898ac:      	mov	w8, w9
ffffff8008a898b0:      	b	0xffffff8008a89c8c <goodix_ts_probe+0x8e4>
ffffff8008a898b4:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a898b8:      	add	x0, x0, #0xb6e
ffffff8008a898bc:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a898c0:      	b	0xffffff8008a894a4 <goodix_ts_probe+0xfc>
ffffff8008a898c4:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a898c8:      	add	x0, x0, #0xb45
ffffff8008a898cc:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a898d0:      	b	0xffffff8008a894a4 <goodix_ts_probe+0xfc>
ffffff8008a898d4:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a898d8:      	add	x0, x0, #0xbef
ffffff8008a898dc:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a898e0:      	mov	w22, #-0xc      // =-12
ffffff8008a898e4:      	b	0xffffff8008a894a8 <goodix_ts_probe+0x100>
ffffff8008a898e8:      	adrp	x1, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a898ec:      	add	x1, x1, #0xc38
ffffff8008a898f0:      	b	0xffffff8008a898fc <goodix_ts_probe+0x554>
ffffff8008a898f4:      	adrp	x1, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a898f8:      	add	x1, x1, #0xc20
ffffff8008a898fc:      	mov	x0, x23
ffffff8008a89900:      	bl	0xffffff800885b2e0 <dev_err>
ffffff8008a89904:      	mov	w22, #-0x16     // =-22
ffffff8008a89908:      	b	0xffffff8008a894a8 <goodix_ts_probe+0x100>
ffffff8008a8990c:      	adrp	x1, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a89910:      	add	x1, x1, #0xc6c
ffffff8008a89914:      	b	0xffffff8008a898fc <goodix_ts_probe+0x554>
ffffff8008a89918:      	mov	w2, w0
ffffff8008a8991c:      	ldr	w1, [x25]
ffffff8008a89920:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a89924:      	add	x0, x0, #0xf1c
ffffff8008a89928:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8992c:      	b	0xffffff8008a89944 <goodix_ts_probe+0x59c>
ffffff8008a89930:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a89934:      	mov	w2, w22
ffffff8008a89938:      	add	x0, x0, #0xf5e
ffffff8008a8993c:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a89940:      	mov	x25, x24
ffffff8008a89944:      	ldr	w0, [x25]
ffffff8008a89948:      	bl	0xffffff80085385e8 <gpio_free>
ffffff8008a8994c:      	mov	w22, #-0x13     // =-19
ffffff8008a89950:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a89954:      	add	x0, x0, #0xc7e
ffffff8008a89958:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8995c:      	add	x0, x19, #0x90
ffffff8008a89960:      	bl	0xffffff8008582170 <fb_unregister_client>
ffffff8008a89964:      	mov	x0, x19
ffffff8008a89968:      	bl	0xffffff8008262de8 <kfree>
ffffff8008a8996c:      	b	0xffffff8008a894a8 <goodix_ts_probe+0x100>
ffffff8008a89970:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a89974:      	adrp	x1, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a89978:      	add	x0, x0, #0xcc2
ffffff8008a8997c:      	mov	w2, #0xd2f      // =3375
ffffff8008a89980:      	add	x1, x1, #0xb97
ffffff8008a89984:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a89988:      	b	0xffffff8008a899a8 <goodix_ts_probe+0x600>
ffffff8008a8998c:      	mov	w22, w0
ffffff8008a89990:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a89994:      	add	x0, x0, #0xa45
ffffff8008a89998:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8999c:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a899a0:      	add	x0, x0, #0xce9
ffffff8008a899a4:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a899a8:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a899ac:      	adrp	x1, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a899b0:      	add	x0, x0, #0xd88
ffffff8008a899b4:      	mov	w2, #0xd7a      // =3450
ffffff8008a899b8:      	add	x1, x1, #0xb97
ffffff8008a899bc:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a899c0:      	add	x0, x19, #0x90
ffffff8008a899c4:      	bl	0xffffff8008582170 <fb_unregister_client>
ffffff8008a899c8:      	ldr	w0, [x19, #0xe4]
ffffff8008a899cc:      	bl	0xffffff80085385e8 <gpio_free>
ffffff8008a899d0:      	ldr	w0, [x19, #0xdc]
ffffff8008a899d4:      	bl	0xffffff80085385e8 <gpio_free>
ffffff8008a899d8:      	b	0xffffff8008a8995c <goodix_ts_probe+0x5b4>
ffffff8008a899dc:      	bl	0xffffff80088b6208 <zxw_get_touch_width_height>
ffffff8008a899e0:      	lsr	w8, w0, #16
ffffff8008a899e4:      	strh	w8, [x19, #0x80]
ffffff8008a899e8:      	bl	0xffffff80088b6208 <zxw_get_touch_width_height>
ffffff8008a899ec:      	ldrb	w1, [sp, #0x10]
ffffff8008a899f0:      	ldurb	w2, [x29, #-0xc]
ffffff8008a899f4:      	ldurb	w3, [x29, #-0x10]
ffffff8008a899f8:      	ldurb	w4, [x29, #-0x14]
ffffff8008a899fc:      	strh	w0, [x19, #0x82]
ffffff8008a89a00:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a89a04:      	add	x0, x0, #0xfc5
ffffff8008a89a08:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a89a0c:      	ldrh	w1, [x19, #0x80]
ffffff8008a89a10:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a89a14:      	ldrh	w2, [x19, #0x82]
ffffff8008a89a18:      	add	x0, x0, #0x49
ffffff8008a89a1c:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a89a20:      	ldrh	w8, [x19, #0x80]
ffffff8008a89a24:      	ldrh	w9, [x19, #0x82]
ffffff8008a89a28:      	cmp	w8, w9
ffffff8008a89a2c:      	b.ls	0xffffff8008a89a38 <goodix_ts_probe+0x690>
ffffff8008a89a30:      	strh	w9, [x19, #0x80]
ffffff8008a89a34:      	strh	w8, [x19, #0x82]
ffffff8008a89a38:      	adrp	x8, 0xffffff800a11e000 <input_ida>
ffffff8008a89a3c:      	adrp	x9, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a89a40:      	add	x8, x8, #0xdce
ffffff8008a89a44:      	ldrb	w10, [x8, #0x8]
ffffff8008a89a48:      	ldurh	w1, [x8, #0x3]
ffffff8008a89a4c:      	ldurh	w2, [x8, #0x5]
ffffff8008a89a50:      	adrp	x8, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a89a54:      	and	w10, w10, #0x3
ffffff8008a89a58:      	cmp	w1, #0x801
ffffff8008a89a5c:      	str	w1, [x9, #0xf58]
ffffff8008a89a60:      	str	w2, [x8, #0xf5c]
ffffff8008a89a64:      	strb	w10, [x19, #0x85]
ffffff8008a89a68:      	b.lo	0xffffff8008a89a74 <goodix_ts_probe+0x6cc>
ffffff8008a89a6c:      	mov	w1, wzr
ffffff8008a89a70:      	str	wzr, [x9, #0xf58]
ffffff8008a89a74:      	cmp	w2, #0x801
ffffff8008a89a78:      	b.lo	0xffffff8008a89a84 <goodix_ts_probe+0x6dc>
ffffff8008a89a7c:      	mov	w2, wzr
ffffff8008a89a80:      	str	wzr, [x8, #0xf5c]
ffffff8008a89a84:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a89a88:      	add	x0, x0, #0x69
ffffff8008a89a8c:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a89a90:      	ldrh	w1, [x19, #0x80]
ffffff8008a89a94:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a89a98:      	ldrh	w2, [x19, #0x82]
ffffff8008a89a9c:      	add	x0, x0, #0x99
ffffff8008a89aa0:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a89aa4:      	mov	w0, #0xa        // =10
ffffff8008a89aa8:      	bl	0xffffff8008163100 <msleep>
ffffff8008a89aac:      	adrp	x21, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a89ab0:      	adrp	x3, 0xffffff80095e6000 <xboxone_init_packets+0xa0>
ffffff8008a89ab4:      	add	x21, x21, #0xd0f
ffffff8008a89ab8:      	mov	w1, #0x1b6      // =438
ffffff8008a89abc:      	add	x3, x3, #0x128
ffffff8008a89ac0:      	mov	x0, x21
ffffff8008a89ac4:      	mov	x2, xzr
ffffff8008a89ac8:      	bl	0xffffff80083192d0 <proc_create>
ffffff8008a89acc:      	adrp	x9, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a89ad0:      	adrp	x8, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a89ad4:      	adrp	x10, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a89ad8:      	add	x8, x8, #0xd3b
ffffff8008a89adc:      	add	x10, x10, #0xd1c
ffffff8008a89ae0:      	cmp	x0, #0x0
ffffff8008a89ae4:      	csel	x8, x10, x8, eq
ffffff8008a89ae8:      	str	x0, [x9, #0xf68]
ffffff8008a89aec:      	mov	x0, x8
ffffff8008a89af0:      	mov	x1, x21
ffffff8008a89af4:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a89af8:      	mov	x0, x20
ffffff8008a89afc:      	mov	x1, x19
ffffff8008a89b00:      	bl	0xffffff8008a89e80 <gtp_request_input_dev>
ffffff8008a89b04:      	sxtb	w8, w0
ffffff8008a89b08:      	tbz	w8, #0x1f, 0xffffff8008a89b18 <goodix_ts_probe+0x770>
ffffff8008a89b0c:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a89b10:      	add	x0, x0, #0xd5a
ffffff8008a89b14:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a89b18:      	ldr	w0, [x19, #0xdc]
ffffff8008a89b1c:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff8008a89b20:      	bl	0xffffff8008535860 <gpiod_to_irq>
ffffff8008a89b24:      	str	w0, [x19, #0xd8]
ffffff8008a89b28:      	cbz	w0, 0xffffff8008a89b80 <goodix_ts_probe+0x7d8>
ffffff8008a89b2c:      	ldr	x8, [x19, #0x8]
ffffff8008a89b30:      	mov	w10, #0x2080    // =8320
ffffff8008a89b34:      	adrp	x3, 0xffffff8008a8a000 <gtp_request_input_dev+0x180>
ffffff8008a89b38:      	mov	x2, xzr
ffffff8008a89b3c:      	add	x3, x3, #0xb48
ffffff8008a89b40:      	mov	x6, x19
ffffff8008a89b44:      	str	w0, [x8, #0x318]
ffffff8008a89b48:      	ldr	x8, [x19, #0x8]
ffffff8008a89b4c:      	ldr	x9, [x19, #0xf8]
ffffff8008a89b50:      	ldr	w1, [x19, #0xd8]
ffffff8008a89b54:      	add	x0, x8, #0x20
ffffff8008a89b58:      	add	x5, x8, #0x4
ffffff8008a89b5c:      	orr	x4, x9, x10
ffffff8008a89b60:      	bl	0xffffff800814dbc0 <devm_request_threaded_irq>
ffffff8008a89b64:      	cbz	w0, 0xffffff8008a89bf8 <goodix_ts_probe+0x850>
ffffff8008a89b68:      	mov	w20, w0
ffffff8008a89b6c:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a89b70:      	add	x0, x0, #0x159
ffffff8008a89b74:      	mov	w1, w20
ffffff8008a89b78:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a89b7c:      	b	0xffffff8008a89b90 <goodix_ts_probe+0x7e8>
ffffff8008a89b80:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a89b84:      	add	x0, x0, #0x18b
ffffff8008a89b88:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a89b8c:      	mov	w20, #0x1       // =1
ffffff8008a89b90:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a89b94:      	mov	w1, w20
ffffff8008a89b98:      	add	x0, x0, #0x1b0
ffffff8008a89b9c:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a89ba0:      	ldr	w0, [x19, #0xdc]
ffffff8008a89ba4:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff8008a89ba8:      	bl	0xffffff80085342c8 <gpiod_direction_input>
ffffff8008a89bac:      	ldr	w0, [x19, #0xdc]
ffffff8008a89bb0:      	bl	0xffffff80085385e8 <gpio_free>
ffffff8008a89bb4:      	add	x20, x19, #0x18
ffffff8008a89bb8:      	mov	w1, #0x1        // =1
ffffff8008a89bbc:      	mov	x0, x20
ffffff8008a89bc0:      	mov	w2, #0x1        // =1
ffffff8008a89bc4:      	bl	0xffffff8008164530 <hrtimer_init>
ffffff8008a89bc8:      	adrp	x8, 0xffffff8008a8a000 <gtp_request_input_dev+0x180>
ffffff8008a89bcc:      	mov	w1, #0xca00     // =51712
ffffff8008a89bd0:      	add	x8, x8, #0xbb0
ffffff8008a89bd4:      	movk	w1, #0x3b9a, lsl #16
ffffff8008a89bd8:      	mov	x0, x20
ffffff8008a89bdc:      	mov	x2, xzr
ffffff8008a89be0:      	mov	w3, #0x1        // =1
ffffff8008a89be4:      	str	x8, [x19, #0x40]
ffffff8008a89be8:      	bl	0xffffff8008163b88 <hrtimer_start_range_ns>
ffffff8008a89bec:      	ldr	w8, [x19, #0x7c]
ffffff8008a89bf0:      	cbnz	w8, 0xffffff8008a89c34 <goodix_ts_probe+0x88c>
ffffff8008a89bf4:      	b	0xffffff8008a89c64 <goodix_ts_probe+0x8bc>
ffffff8008a89bf8:      	mov	x0, x19
ffffff8008a89bfc:      	bl	0xffffff80091f56a0 <_raw_spin_lock_irqsave>
ffffff8008a89c00:      	ldr	w8, [x19, #0x78]
ffffff8008a89c04:      	mov	x20, x0
ffffff8008a89c08:      	cbnz	w8, 0xffffff8008a89c20 <goodix_ts_probe+0x878>
ffffff8008a89c0c:      	mov	w8, #0x1        // =1
ffffff8008a89c10:      	ldr	x9, [x19, #0x8]
ffffff8008a89c14:      	str	w8, [x19, #0x78]
ffffff8008a89c18:      	ldr	w0, [x9, #0x318]
ffffff8008a89c1c:      	bl	0xffffff8008149078 <disable_irq_nosync>
ffffff8008a89c20:      	mov	x0, x19
ffffff8008a89c24:      	mov	x1, x20
ffffff8008a89c28:      	bl	0xffffff80091f57d0 <_raw_spin_unlock_irqrestore>
ffffff8008a89c2c:      	mov	w8, #0x1        // =1
ffffff8008a89c30:      	str	w8, [x19, #0x7c]
ffffff8008a89c34:      	mov	x0, x19
ffffff8008a89c38:      	bl	0xffffff80091f56a0 <_raw_spin_lock_irqsave>
ffffff8008a89c3c:      	ldr	w8, [x19, #0x78]
ffffff8008a89c40:      	mov	x20, x0
ffffff8008a89c44:      	cbz	w8, 0xffffff8008a89c58 <goodix_ts_probe+0x8b0>
ffffff8008a89c48:      	ldr	x8, [x19, #0x8]
ffffff8008a89c4c:      	ldr	w0, [x8, #0x318]
ffffff8008a89c50:      	bl	0xffffff80081492e8 <enable_irq>
ffffff8008a89c54:      	str	wzr, [x19, #0x78]
ffffff8008a89c58:      	mov	x0, x19
ffffff8008a89c5c:      	mov	x1, x20
ffffff8008a89c60:      	bl	0xffffff80091f57d0 <_raw_spin_unlock_irqrestore>
ffffff8008a89c64:      	adrp	x8, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a89c68:      	mov	w0, #0x1        // =1
ffffff8008a89c6c:      	str	x19, [x8, #0xf50]
ffffff8008a89c70:      	bl	0xffffff80088b6550 <zxw_set_touch_type>
ffffff8008a89c74:      	b	0xffffff8008a894a4 <goodix_ts_probe+0xfc>
ffffff8008a89c78:      	cmp	w22, w23
ffffff8008a89c7c:      	b.hs	0xffffff8008a898a8 <goodix_ts_probe+0x500>
ffffff8008a89c80:      	mov	w10, w9
ffffff8008a89c84:      	strh	w8, [x19, #0x80]
ffffff8008a89c88:      	strh	w9, [x19, #0x82]
ffffff8008a89c8c:      	and	w9, w21, #0xff
ffffff8008a89c90:      	orr	w9, w9, #0x2
ffffff8008a89c94:      	cmp	w9, #0x3
ffffff8008a89c98:      	b.ne	0xffffff8008a89cac <goodix_ts_probe+0x904>
ffffff8008a89c9c:      	mov	w9, w8
ffffff8008a89ca0:      	strh	w10, [x19, #0x80]
ffffff8008a89ca4:      	strh	w8, [x19, #0x82]
ffffff8008a89ca8:      	b	0xffffff8008a89cb4 <goodix_ts_probe+0x90c>
ffffff8008a89cac:      	mov	w9, w10
ffffff8008a89cb0:      	mov	w10, w8
ffffff8008a89cb4:      	sub	w14, w10, #0x401
ffffff8008a89cb8:      	mov	w8, #0x400      // =1024
ffffff8008a89cbc:      	cmp	w14, #0x32
ffffff8008a89cc0:      	csel	w10, w8, w10, lo
ffffff8008a89cc4:      	sub	w8, w10, #0x439
ffffff8008a89cc8:      	and	w12, w8, #0xffff
ffffff8008a89ccc:      	mov	w8, #0x438      // =1080
ffffff8008a89cd0:      	cmp	w12, #0x50
ffffff8008a89cd4:      	csel	w10, w8, w10, lo
ffffff8008a89cd8:      	sub	w13, w10, #0x501
ffffff8008a89cdc:      	and	w11, w13, #0xffff
ffffff8008a89ce0:      	cmp	w11, #0x80
ffffff8008a89ce4:      	mov	w11, #0x500     // =1280
ffffff8008a89ce8:      	csel	w10, w11, w10, lo
ffffff8008a89cec:      	cmp	w14, #0x32
ffffff8008a89cf0:      	sub	w11, w10, #0x781
ffffff8008a89cf4:      	b.lo	0xffffff8008a89d18 <goodix_ts_probe+0x970>
ffffff8008a89cf8:      	cmp	w12, #0x50
ffffff8008a89cfc:      	b.lo	0xffffff8008a89d18 <goodix_ts_probe+0x970>
ffffff8008a89d00:      	and	w12, w13, #0xffff
ffffff8008a89d04:      	cmp	w12, #0x80
ffffff8008a89d08:      	b.lo	0xffffff8008a89d18 <goodix_ts_probe+0x970>
ffffff8008a89d0c:      	and	w12, w11, #0xffff
ffffff8008a89d10:      	cmp	w12, #0xff
ffffff8008a89d14:      	b.hi	0xffffff8008a89d2c <goodix_ts_probe+0x984>
ffffff8008a89d18:      	and	w11, w11, #0xffff
ffffff8008a89d1c:      	cmp	w11, #0x100
ffffff8008a89d20:      	mov	w11, #0x780     // =1920
ffffff8008a89d24:      	csel	w10, w11, w10, lo
ffffff8008a89d28:      	strh	w10, [x19, #0x80]
ffffff8008a89d2c:      	sub	w15, w9, #0x1e1
ffffff8008a89d30:      	mov	w10, #0x1e0     // =480
ffffff8008a89d34:      	cmp	w15, #0x32
ffffff8008a89d38:      	csel	w9, w10, w9, lo
ffffff8008a89d3c:      	sub	w10, w9, #0x21d
ffffff8008a89d40:      	and	w11, w10, #0xffff
ffffff8008a89d44:      	mov	w10, #0x21c     // =540
ffffff8008a89d48:      	cmp	w11, #0x32
ffffff8008a89d4c:      	csel	w9, w10, w9, lo
ffffff8008a89d50:      	sub	w12, w9, #0x259
ffffff8008a89d54:      	and	w10, w12, #0xffff
ffffff8008a89d58:      	cmp	w10, #0x3c
ffffff8008a89d5c:      	mov	w10, #0x258     // =600
ffffff8008a89d60:      	csel	w9, w10, w9, lo
ffffff8008a89d64:      	sub	w13, w9, #0x2d1
ffffff8008a89d68:      	and	w10, w13, #0xffff
ffffff8008a89d6c:      	cmp	w10, #0x2d
ffffff8008a89d70:      	mov	w10, #0x2d0     // =720
ffffff8008a89d74:      	csel	w9, w10, w9, lo
ffffff8008a89d78:      	sub	w14, w9, #0x439
ffffff8008a89d7c:      	and	w10, w14, #0xffff
ffffff8008a89d80:      	cmp	w10, #0x3c
ffffff8008a89d84:      	csel	w8, w8, w9, lo
ffffff8008a89d88:      	sub	w10, w8, #0x4b1
ffffff8008a89d8c:      	and	w9, w10, #0xffff
ffffff8008a89d90:      	cmp	w9, #0x46
ffffff8008a89d94:      	mov	w9, #0x4b0      // =1200
ffffff8008a89d98:      	csel	w8, w9, w8, lo
ffffff8008a89d9c:      	cmp	w15, #0x32
ffffff8008a89da0:      	sub	w9, w8, #0x5a1
ffffff8008a89da4:      	b.lo	0xffffff8008a89dec <goodix_ts_probe+0xa44>
ffffff8008a89da8:      	cmp	w11, #0x32
ffffff8008a89dac:      	b.lo	0xffffff8008a89dec <goodix_ts_probe+0xa44>
ffffff8008a89db0:      	and	w11, w12, #0xffff
ffffff8008a89db4:      	cmp	w11, #0x3c
ffffff8008a89db8:      	b.lo	0xffffff8008a89dec <goodix_ts_probe+0xa44>
ffffff8008a89dbc:      	and	w11, w13, #0xffff
ffffff8008a89dc0:      	cmp	w11, #0x2d
ffffff8008a89dc4:      	b.lo	0xffffff8008a89dec <goodix_ts_probe+0xa44>
ffffff8008a89dc8:      	and	w11, w14, #0xffff
ffffff8008a89dcc:      	cmp	w11, #0x3c
ffffff8008a89dd0:      	b.lo	0xffffff8008a89dec <goodix_ts_probe+0xa44>
ffffff8008a89dd4:      	and	w10, w10, #0xffff
ffffff8008a89dd8:      	cmp	w10, #0x46
ffffff8008a89ddc:      	b.lo	0xffffff8008a89dec <goodix_ts_probe+0xa44>
ffffff8008a89de0:      	and	w10, w9, #0xffff
ffffff8008a89de4:      	cmp	w10, #0x80
ffffff8008a89de8:      	b.hs	0xffffff8008a89a38 <goodix_ts_probe+0x690>
ffffff8008a89dec:      	and	w9, w9, #0xffff
ffffff8008a89df0:      	cmp	w9, #0x80
ffffff8008a89df4:      	mov	w9, #0x5a0      // =1440
ffffff8008a89df8:      	csel	w8, w9, w8, lo
ffffff8008a89dfc:      	b	0xffffff8008a89a34 <goodix_ts_probe+0x68c>
ffffff8008a89e00:      	bl	0xffffff80080bd628 <__stack_chk_fail>
ffffff8008a89e04:      	nop

ffffff8008a89e08 <goodix_ts_remove>:
ffffff8008a89e08:      	stp	x29, x30, [sp, #-0x20]!
ffffff8008a89e0c:      	stp	x20, x19, [sp, #0x10]
ffffff8008a89e10:      	mov	x29, sp
ffffff8008a89e14:      	ldr	x19, [x0, #0xb8]
ffffff8008a89e18:      	mov	x20, x0
ffffff8008a89e1c:      	add	x0, x19, #0x90
ffffff8008a89e20:      	bl	0xffffff8008582170 <fb_unregister_client>
ffffff8008a89e24:      	cbz	x19, 0xffffff8008a89e70 <goodix_ts_remove+0x68>
ffffff8008a89e28:      	ldr	w8, [x19, #0x7c]
ffffff8008a89e2c:      	cbz	w8, 0xffffff8008a89e54 <goodix_ts_remove+0x4c>
ffffff8008a89e30:      	ldr	w0, [x19, #0xdc]
ffffff8008a89e34:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff8008a89e38:      	bl	0xffffff80085342c8 <gpiod_direction_input>
ffffff8008a89e3c:      	ldr	w0, [x19, #0xdc]
ffffff8008a89e40:      	bl	0xffffff80085385e8 <gpio_free>
ffffff8008a89e44:      	ldr	w0, [x20, #0x318]
ffffff8008a89e48:      	mov	x1, x19
ffffff8008a89e4c:      	bl	0xffffff800814a308 <free_irq>
ffffff8008a89e50:      	b	0xffffff8008a89e5c <goodix_ts_remove+0x54>
ffffff8008a89e54:      	add	x0, x19, #0x18
ffffff8008a89e58:      	bl	0xffffff8008164260 <hrtimer_cancel>
ffffff8008a89e5c:      	str	xzr, [x20, #0xb8]
ffffff8008a89e60:      	ldr	x0, [x19, #0x10]
ffffff8008a89e64:      	bl	0xffffff8008a7c010 <input_unregister_device>
ffffff8008a89e68:      	mov	x0, x19
ffffff8008a89e6c:      	bl	0xffffff8008262de8 <kfree>
ffffff8008a89e70:      	ldp	x20, x19, [sp, #0x10]
ffffff8008a89e74:      	mov	w0, wzr
ffffff8008a89e78:      	ldp	x29, x30, [sp], #0x20
ffffff8008a89e7c:      	ret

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

ffffff8008a8a608 <goodix_ts_early_suspend>:
ffffff8008a8a608:      	sub	sp, sp, #0x30
ffffff8008a8a60c:      	stp	x29, x30, [sp, #0x10]
ffffff8008a8a610:      	add	x29, sp, #0x10
ffffff8008a8a614:      	stp	x20, x19, [sp, #0x20]
ffffff8008a8a618:      	adrp	x8, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a8a61c:      	adrp	x9, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a8a620:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a8a624:      	add	x0, x0, #0xe5d
ffffff8008a8a628:      	ldr	x8, [x8, #0xf08]
ffffff8008a8a62c:      	str	x8, [sp, #0x8]
ffffff8008a8a630:      	ldr	x19, [x9, #0xf50]
ffffff8008a8a634:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8a638:      	bl	0xffffff80088b6578 <zxw_get_touch_type>
ffffff8008a8a63c:      	cmp	w0, #0x6
ffffff8008a8a640:      	b.eq	0xffffff8008a8a79c <goodix_ts_early_suspend+0x194>
ffffff8008a8a644:      	ldr	w8, [x19, #0x7c]
ffffff8008a8a648:      	mov	w9, #0x1        // =1
ffffff8008a8a64c:      	strb	w9, [x19, #0x88]
ffffff8008a8a650:      	cbz	w8, 0xffffff8008a8a68c <goodix_ts_early_suspend+0x84>
ffffff8008a8a654:      	mov	x0, x19
ffffff8008a8a658:      	bl	0xffffff80091f56a0 <_raw_spin_lock_irqsave>
ffffff8008a8a65c:      	ldr	w8, [x19, #0x78]
ffffff8008a8a660:      	mov	x20, x0
ffffff8008a8a664:      	cbnz	w8, 0xffffff8008a8a67c <goodix_ts_early_suspend+0x74>
ffffff8008a8a668:      	mov	w8, #0x1        // =1
ffffff8008a8a66c:      	ldr	x9, [x19, #0x8]
ffffff8008a8a670:      	str	w8, [x19, #0x78]
ffffff8008a8a674:      	ldr	w0, [x9, #0x318]
ffffff8008a8a678:      	bl	0xffffff8008149078 <disable_irq_nosync>
ffffff8008a8a67c:      	mov	x0, x19
ffffff8008a8a680:      	mov	x1, x20
ffffff8008a8a684:      	bl	0xffffff80091f57d0 <_raw_spin_unlock_irqrestore>
ffffff8008a8a688:      	b	0xffffff8008a8a694 <goodix_ts_early_suspend+0x8c>
ffffff8008a8a68c:      	add	x0, x19, #0x18
ffffff8008a8a690:      	bl	0xffffff8008164260 <hrtimer_cancel>
ffffff8008a8a694:      	adrp	x8, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a8a698:      	ldr	w8, [x8, #0xf4c]
ffffff8008a8a69c:      	cbz	w8, 0xffffff8008a8a6ac <goodix_ts_early_suspend+0xa4>
ffffff8008a8a6a0:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a8a6a4:      	add	x0, x0, #0xe73
ffffff8008a8a6a8:      	b	0xffffff8008a8a788 <goodix_ts_early_suspend+0x180>
ffffff8008a8a6ac:      	ldr	w0, [x19, #0xe4]
ffffff8008a8a6b0:      	mov	w20, #0x5       // =5
ffffff8008a8a6b4:      	mov	w8, #0x4080     // =16512
ffffff8008a8a6b8:      	strb	w20, [sp, #0x6]
ffffff8008a8a6bc:      	strh	w8, [sp, #0x4]
ffffff8008a8a6c0:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff8008a8a6c4:      	mov	w1, wzr
ffffff8008a8a6c8:      	bl	0xffffff8008534490 <gpiod_direction_output_raw>
ffffff8008a8a6cc:      	mov	w0, w20
ffffff8008a8a6d0:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8a6d4:      	ldr	x0, [x19, #0x8]
ffffff8008a8a6d8:      	add	x1, sp, #0x4
ffffff8008a8a6dc:      	mov	w2, #0x3        // =3
ffffff8008a8a6e0:      	bl	0xffffff8008a88cb8 <gtp_i2c_write>
ffffff8008a8a6e4:      	sxtb	w8, w0
ffffff8008a8a6e8:      	cmp	w8, #0x1
ffffff8008a8a6ec:      	b.ge	0xffffff8008a8a780 <goodix_ts_early_suspend+0x178>
ffffff8008a8a6f0:      	mov	w0, #0xa        // =10
ffffff8008a8a6f4:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8a6f8:      	ldr	x0, [x19, #0x8]
ffffff8008a8a6fc:      	add	x1, sp, #0x4
ffffff8008a8a700:      	mov	w2, #0x3        // =3
ffffff8008a8a704:      	bl	0xffffff8008a88cb8 <gtp_i2c_write>
ffffff8008a8a708:      	sxtb	w8, w0
ffffff8008a8a70c:      	cmp	w8, #0x0
ffffff8008a8a710:      	b.gt	0xffffff8008a8a780 <goodix_ts_early_suspend+0x178>
ffffff8008a8a714:      	mov	w0, #0xa        // =10
ffffff8008a8a718:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8a71c:      	ldr	x0, [x19, #0x8]
ffffff8008a8a720:      	add	x1, sp, #0x4
ffffff8008a8a724:      	mov	w2, #0x3        // =3
ffffff8008a8a728:      	bl	0xffffff8008a88cb8 <gtp_i2c_write>
ffffff8008a8a72c:      	sxtb	w8, w0
ffffff8008a8a730:      	cmp	w8, #0x0
ffffff8008a8a734:      	b.gt	0xffffff8008a8a780 <goodix_ts_early_suspend+0x178>
ffffff8008a8a738:      	mov	w0, #0xa        // =10
ffffff8008a8a73c:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8a740:      	ldr	x0, [x19, #0x8]
ffffff8008a8a744:      	add	x1, sp, #0x4
ffffff8008a8a748:      	mov	w2, #0x3        // =3
ffffff8008a8a74c:      	bl	0xffffff8008a88cb8 <gtp_i2c_write>
ffffff8008a8a750:      	sxtb	w8, w0
ffffff8008a8a754:      	cmp	w8, #0x0
ffffff8008a8a758:      	b.gt	0xffffff8008a8a780 <goodix_ts_early_suspend+0x178>
ffffff8008a8a75c:      	mov	w0, #0xa        // =10
ffffff8008a8a760:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8a764:      	ldr	x0, [x19, #0x8]
ffffff8008a8a768:      	add	x1, sp, #0x4
ffffff8008a8a76c:      	mov	w2, #0x3        // =3
ffffff8008a8a770:      	bl	0xffffff8008a88cb8 <gtp_i2c_write>
ffffff8008a8a774:      	sxtb	w19, w0
ffffff8008a8a778:      	cmp	w19, #0x0
ffffff8008a8a77c:      	b.le	0xffffff8008a8a7c4 <goodix_ts_early_suspend+0x1bc>
ffffff8008a8a780:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a8a784:      	add	x0, x0, #0xe8f
ffffff8008a8a788:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8a78c:      	mov	w0, #0x3a       // =58
ffffff8008a8a790:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8a794:      	mov	w0, #0x14       // =20
ffffff8008a8a798:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8a79c:      	adrp	x9, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a8a7a0:      	ldr	x8, [sp, #0x8]
ffffff8008a8a7a4:      	ldr	x9, [x9, #0xf08]
ffffff8008a8a7a8:      	cmp	x9, x8
ffffff8008a8a7ac:      	b.ne	0xffffff8008a8a7e0 <goodix_ts_early_suspend+0x1d8>
ffffff8008a8a7b0:      	ldp	x20, x19, [sp, #0x20]
ffffff8008a8a7b4:      	mov	w0, wzr
ffffff8008a8a7b8:      	ldp	x29, x30, [sp, #0x10]
ffffff8008a8a7bc:      	add	sp, sp, #0x30
ffffff8008a8a7c0:      	ret
ffffff8008a8a7c4:      	mov	w0, #0xa        // =10
ffffff8008a8a7c8:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8a7cc:      	adrp	x0, 0xffffff80099f0000 <f_midi_cin_length+0x85e8>
ffffff8008a8a7d0:      	add	x0, x0, #0xea2
ffffff8008a8a7d4:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8a7d8:      	tbz	w19, #0x1f, 0xffffff8008a8a78c <goodix_ts_early_suspend+0x184>
ffffff8008a8a7dc:      	b	0xffffff8008a8a6a0 <goodix_ts_early_suspend+0x98>
ffffff8008a8a7e0:      	bl	0xffffff80080bd628 <__stack_chk_fail>
ffffff8008a8a7e4:      	nop

ffffff8008a8a7e8 <gsl_drm_notifier_callback>:
ffffff8008a8a7e8:      	stp	x29, x30, [sp, #-0x10]!
ffffff8008a8a7ec:      	mov	x29, sp
ffffff8008a8a7f0:      	cbz	x2, 0xffffff8008a8a7fc <gsl_drm_notifier_callback+0x14>
ffffff8008a8a7f4:      	ldr	w8, [x2]
ffffff8008a8a7f8:      	cbz	w8, 0xffffff8008a8a808 <gsl_drm_notifier_callback+0x20>
ffffff8008a8a7fc:      	mov	w0, wzr
ffffff8008a8a800:      	ldp	x29, x30, [sp], #0x10
ffffff8008a8a804:      	ret
ffffff8008a8a808:      	ldr	x8, [x2, #0x8]
ffffff8008a8a80c:      	cmp	x1, #0x2
ffffff8008a8a810:      	b.ne	0xffffff8008a8a82c <gsl_drm_notifier_callback+0x44>
ffffff8008a8a814:      	cbz	x8, 0xffffff8008a8a82c <gsl_drm_notifier_callback+0x44>
ffffff8008a8a818:      	ldr	w8, [x8]
ffffff8008a8a81c:      	cmp	w8, #0x1
ffffff8008a8a820:      	b.ne	0xffffff8008a8a7fc <gsl_drm_notifier_callback+0x14>
ffffff8008a8a824:      	ldr	x8, [x0, #0x18]
ffffff8008a8a828:      	b	0xffffff8008a8a844 <gsl_drm_notifier_callback+0x5c>
ffffff8008a8a82c:      	cmp	x1, #0x1
ffffff8008a8a830:      	b.ne	0xffffff8008a8a7fc <gsl_drm_notifier_callback+0x14>
ffffff8008a8a834:      	cbz	x8, 0xffffff8008a8a7fc <gsl_drm_notifier_callback+0x14>
ffffff8008a8a838:      	ldr	w8, [x8]
ffffff8008a8a83c:      	cbnz	w8, 0xffffff8008a8a7fc <gsl_drm_notifier_callback+0x14>
ffffff8008a8a840:      	ldr	x8, [x0, #0x20]
ffffff8008a8a844:      	blr	x8
ffffff8008a8a848:      	b	0xffffff8008a8a7fc <gsl_drm_notifier_callback+0x14>
ffffff8008a8a84c:      	nop

ffffff8008a8a850 <gt91xx_config_read_proc>:
ffffff8008a8a850:      	sub	sp, sp, #0x160
ffffff8008a8a854:      	stp	x29, x30, [sp, #0x100]
ffffff8008a8a858:      	add	x29, sp, #0x100
ffffff8008a8a85c:      	str	x28, [sp, #0x110]
ffffff8008a8a860:      	stp	x26, x25, [sp, #0x120]
ffffff8008a8a864:      	stp	x24, x23, [sp, #0x130]
ffffff8008a8a868:      	stp	x22, x21, [sp, #0x140]
ffffff8008a8a86c:      	stp	x20, x19, [sp, #0x150]
ffffff8008a8a870:      	adrp	x8, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a8a874:      	mov	x21, xzr
ffffff8008a8a878:      	ldr	x8, [x8, #0xf08]
ffffff8008a8a87c:      	stur	x8, [x29, #-0x8]
ffffff8008a8a880:      	mov	w8, #0x4780     // =18304
ffffff8008a8a884:      	stp	xzr, xzr, [sp, #0xe0]
ffffff8008a8a888:      	stp	xzr, xzr, [sp, #0xd0]
ffffff8008a8a88c:      	stp	xzr, xzr, [sp, #0xc0]
ffffff8008a8a890:      	stp	xzr, xzr, [sp, #0xb0]
ffffff8008a8a894:      	stp	xzr, xzr, [sp, #0xa0]
ffffff8008a8a898:      	stp	xzr, xzr, [sp, #0x90]
ffffff8008a8a89c:      	stp	xzr, xzr, [sp, #0x80]
ffffff8008a8a8a0:      	stp	xzr, xzr, [sp, #0x70]
ffffff8008a8a8a4:      	stp	xzr, xzr, [sp, #0x60]
ffffff8008a8a8a8:      	stp	xzr, xzr, [sp, #0x50]
ffffff8008a8a8ac:      	stp	xzr, xzr, [sp, #0x40]
ffffff8008a8a8b0:      	stp	xzr, xzr, [sp, #0x30]
ffffff8008a8a8b4:      	stp	xzr, xzr, [sp]
ffffff8008a8a8b8:      	strh	w8, [sp]
ffffff8008a8a8bc:      	ldr	x8, [x3]
ffffff8008a8a8c0:      	strh	wzr, [sp, #0xf0]
ffffff8008a8a8c4:      	stp	xzr, xzr, [sp, #0x20]
ffffff8008a8a8c8:      	stp	xzr, xzr, [sp, #0x10]
ffffff8008a8a8cc:      	cbnz	x8, 0xffffff8008a8a9f0 <gt91xx_config_read_proc+0x1a0>
ffffff8008a8a8d0:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8a8d4:      	mov	x20, x1
ffffff8008a8a8d8:      	add	x0, x0, #0xb8
ffffff8008a8a8dc:      	mov	x1, x2
ffffff8008a8a8e0:      	mov	x19, x3
ffffff8008a8a8e4:      	mov	x22, x2
ffffff8008a8a8e8:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8a8ec:      	adrp	x8, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a8a8f0:      	mov	w2, #0xf2       // =242
ffffff8008a8a8f4:      	mov	x1, sp
ffffff8008a8a8f8:      	mov	x21, sp
ffffff8008a8a8fc:      	ldr	x0, [x8, #0xf40]
ffffff8008a8a900:      	bl	0xffffff8008a88a80 <gtp_i2c_read>
ffffff8008a8a904:      	adrp	x8, 0xffffff8009add000 <iw_priv_type_size+0xc73>
ffffff8008a8a908:      	mov	w1, #0x80c0     // =32960
ffffff8008a8a90c:      	add	x8, x8, #0x5f0
ffffff8008a8a910:      	movk	w1, #0x140, lsl #16
ffffff8008a8a914:      	mov	w2, #0x800      // =2048
ffffff8008a8a918:      	ldr	x0, [x8, #0x58]
ffffff8008a8a91c:      	bl	0xffffff8008260708 <kmem_cache_alloc_trace>
ffffff8008a8a920:      	mov	x23, x0
ffffff8008a8a924:      	cbz	x22, 0xffffff8008a8a964 <gt91xx_config_read_proc+0x114>
ffffff8008a8a928:      	adrp	x24, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8a92c:      	mov	x25, xzr
ffffff8008a8a930:      	orr	x26, x21, #0x2
ffffff8008a8a934:      	mov	x21, x23
ffffff8008a8a938:      	add	x24, x24, #0xdc
ffffff8008a8a93c:      	ldrb	w2, [x26, x25]
ffffff8008a8a940:      	mov	x0, x21
ffffff8008a8a944:      	mov	x1, x24
ffffff8008a8a948:      	bl	0xffffff80091e7440 <sprintf>
ffffff8008a8a94c:      	cmp	x25, #0xee
ffffff8008a8a950:      	b.hi	0xffffff8008a8a964 <gt91xx_config_read_proc+0x114>
ffffff8008a8a954:      	add	x21, x21, w0, sxtw
ffffff8008a8a958:      	add	x25, x25, #0x1
ffffff8008a8a95c:      	cmp	x25, x22
ffffff8008a8a960:      	b.lo	0xffffff8008a8a93c <gt91xx_config_read_proc+0xec>
ffffff8008a8a964:      	mov	x0, x23
ffffff8008a8a968:      	bl	0xffffff80091d5040 <strlen>
ffffff8008a8a96c:      	mov	x21, x0
ffffff8008a8a970:      	mov	x0, x23
ffffff8008a8a974:      	mov	x1, x21
ffffff8008a8a978:      	mov	w2, #0x1        // =1
ffffff8008a8a97c:      	bl	0xffffff800827bec0 <__check_object_size>
ffffff8008a8a980:      	mrs	x8, SP_EL0
ffffff8008a8a984:      	ldrb	w11, [x8, #0x6e]
ffffff8008a8a988:      	ldr	x10, [x8, #0x40]
ffffff8008a8a98c:      	lsl	x9, x20, #8
ffffff8008a8a990:      	tbnz	w11, #0x5, 0xffffff8008a8a9a0 <gt91xx_config_read_proc+0x150>
ffffff8008a8a994:      	ldr	x12, [x8]
ffffff8008a8a998:      	mov	x11, x20
ffffff8008a8a99c:      	tbz	w12, #0x18, 0xffffff8008a8a9a4 <gt91xx_config_read_proc+0x154>
ffffff8008a8a9a0:      	and	x11, x20, x9, asr #8
ffffff8008a8a9a4:      	adds	x11, x11, x21
ffffff8008a8a9a8:      	csel	x10, xzr, x10, hi
ffffff8008a8a9ac:      	csinv	x11, x11, xzr, lo
ffffff8008a8a9b0:      	sbcs	xzr, x11, x10
ffffff8008a8a9b4:      	cset	x11, ls
ffffff8008a8a9b8:      	cbz	x11, 0xffffff8008a8a9dc <gt91xx_config_read_proc+0x18c>
ffffff8008a8a9bc:      	mov	x1, x23
ffffff8008a8a9c0:      	mov	x2, x21
ffffff8008a8a9c4:      	ldr	x8, [x8, #0x40]
ffffff8008a8a9c8:      	and	x9, x20, x9, asr #8
ffffff8008a8a9cc:      	bics	xzr, x9, x8
ffffff8008a8a9d0:      	csel	x0, x20, xzr, eq
ffffff8008a8a9d4:      	csdb
ffffff8008a8a9d8:      	bl	0xffffff80091d4400 <__arch_copy_to_user>
ffffff8008a8a9dc:      	mov	x0, x23
ffffff8008a8a9e0:      	bl	0xffffff8008262de8 <kfree>
ffffff8008a8a9e4:      	ldr	x8, [x19]
ffffff8008a8a9e8:      	add	x8, x8, x21
ffffff8008a8a9ec:      	str	x8, [x19]
ffffff8008a8a9f0:      	adrp	x9, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a8a9f4:      	ldur	x8, [x29, #-0x8]
ffffff8008a8a9f8:      	ldr	x9, [x9, #0xf08]
ffffff8008a8a9fc:      	cmp	x9, x8
ffffff8008a8aa00:      	b.ne	0xffffff8008a8aa28 <gt91xx_config_read_proc+0x1d8>
ffffff8008a8aa04:      	mov	x0, x21
ffffff8008a8aa08:      	ldr	x28, [sp, #0x110]
ffffff8008a8aa0c:      	ldp	x20, x19, [sp, #0x150]
ffffff8008a8aa10:      	ldp	x22, x21, [sp, #0x140]
ffffff8008a8aa14:      	ldp	x24, x23, [sp, #0x130]
ffffff8008a8aa18:      	ldp	x26, x25, [sp, #0x120]
ffffff8008a8aa1c:      	ldp	x29, x30, [sp, #0x100]
ffffff8008a8aa20:      	add	sp, sp, #0x160
ffffff8008a8aa24:      	ret
ffffff8008a8aa28:      	bl	0xffffff80080bd628 <__stack_chk_fail>
ffffff8008a8aa2c:      	nop

ffffff8008a8aa30 <gt91xx_config_write_proc>:
ffffff8008a8aa30:      	stp	x29, x30, [sp, #-0x30]!
ffffff8008a8aa34:      	str	x21, [sp, #0x10]
ffffff8008a8aa38:      	mov	x29, sp
ffffff8008a8aa3c:      	stp	x20, x19, [sp, #0x20]
ffffff8008a8aa40:      	mov	x19, x2
ffffff8008a8aa44:      	cmp	x2, #0xf1
ffffff8008a8aa48:      	b.lo	0xffffff8008a8aa68 <gt91xx_config_write_proc+0x38>
ffffff8008a8aa4c:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8aa50:      	mov	w1, #0xf0       // =240
ffffff8008a8aa54:      	add	x0, x0, #0xe4
ffffff8008a8aa58:      	mov	x2, x19
ffffff8008a8aa5c:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8aa60:      	mov	x19, #-0xe      // =-14
ffffff8008a8aa64:      	b	0xffffff8008a8ab08 <gt91xx_config_write_proc+0xd8>
ffffff8008a8aa68:      	adrp	x21, 0xffffff800a11e000 <input_ida>
ffffff8008a8aa6c:      	mov	x20, x1
ffffff8008a8aa70:      	add	x21, x21, #0xdce
ffffff8008a8aa74:      	mov	x1, x19
ffffff8008a8aa78:      	add	x0, x21, #0x2
ffffff8008a8aa7c:      	mov	w2, wzr
ffffff8008a8aa80:      	bl	0xffffff800827bec0 <__check_object_size>
ffffff8008a8aa84:      	mrs	x8, SP_EL0
ffffff8008a8aa88:      	ldrb	w11, [x8, #0x6e]
ffffff8008a8aa8c:      	ldr	x10, [x8, #0x40]
ffffff8008a8aa90:      	lsl	x9, x20, #8
ffffff8008a8aa94:      	tbnz	w11, #0x5, 0xffffff8008a8aaa4 <gt91xx_config_write_proc+0x74>
ffffff8008a8aa98:      	ldr	x12, [x8]
ffffff8008a8aa9c:      	mov	x11, x20
ffffff8008a8aaa0:      	tbz	w12, #0x18, 0xffffff8008a8aaa8 <gt91xx_config_write_proc+0x78>
ffffff8008a8aaa4:      	and	x11, x20, x9, asr #8
ffffff8008a8aaa8:      	mov	x2, x19
ffffff8008a8aaac:      	adds	x11, x11, x19
ffffff8008a8aab0:      	csel	x10, xzr, x10, hi
ffffff8008a8aab4:      	csinv	x11, x11, xzr, lo
ffffff8008a8aab8:      	sbcs	xzr, x11, x10
ffffff8008a8aabc:      	cset	x11, ls
ffffff8008a8aac0:      	cbz	x11, 0xffffff8008a8aae8 <gt91xx_config_write_proc+0xb8>
ffffff8008a8aac4:      	add	x0, x21, #0x2
ffffff8008a8aac8:      	mov	x2, x19
ffffff8008a8aacc:      	ldr	x8, [x8, #0x40]
ffffff8008a8aad0:      	and	x9, x20, x9, asr #8
ffffff8008a8aad4:      	bics	xzr, x9, x8
ffffff8008a8aad8:      	csel	x1, x20, xzr, eq
ffffff8008a8aadc:      	csdb
ffffff8008a8aae0:      	bl	0xffffff80091d3d80 <__arch_copy_from_user>
ffffff8008a8aae4:      	mov	x2, x0
ffffff8008a8aae8:      	cbnz	x2, 0xffffff8008a8ab1c <gt91xx_config_write_proc+0xec>
ffffff8008a8aaec:      	adrp	x8, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a8aaf0:      	ldr	x0, [x8, #0xf40]
ffffff8008a8aaf4:      	bl	0xffffff8008a89148 <gtp_send_cfg_update>
ffffff8008a8aaf8:      	tbz	w0, #0x1f, 0xffffff8008a8ab08 <gt91xx_config_write_proc+0xd8>
ffffff8008a8aafc:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8ab00:      	add	x0, x0, #0x134
ffffff8008a8ab04:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8ab08:      	mov	x0, x19
ffffff8008a8ab0c:      	ldr	x21, [sp, #0x10]
ffffff8008a8ab10:      	ldp	x20, x19, [sp, #0x20]
ffffff8008a8ab14:      	ldp	x29, x30, [sp], #0x30
ffffff8008a8ab18:      	ret
ffffff8008a8ab1c:      	sub	x8, x19, x2
ffffff8008a8ab20:      	mov	w1, wzr
ffffff8008a8ab24:      	add	x8, x21, x8
ffffff8008a8ab28:      	add	x0, x8, #0x2
ffffff8008a8ab2c:      	bl	0xffffff80091d4d00 <memset>
ffffff8008a8ab30:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8ab34:      	add	x0, x0, #0x10e
ffffff8008a8ab38:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8ab3c:      	mov	x19, #-0xe      // =-14
ffffff8008a8ab40:      	b	0xffffff8008a8ab08 <gt91xx_config_write_proc+0xd8>
ffffff8008a8ab44:      	nop

ffffff8008a8ab48 <goodix_ts_irq_handler>:
ffffff8008a8ab48:      	stp	x29, x30, [sp, #-0x20]!
ffffff8008a8ab4c:      	stp	x20, x19, [sp, #0x10]
ffffff8008a8ab50:      	mov	x29, sp
ffffff8008a8ab54:      	mov	x0, x1
ffffff8008a8ab58:      	mov	x19, x1
ffffff8008a8ab5c:      	bl	0xffffff80091f56a0 <_raw_spin_lock_irqsave>
ffffff8008a8ab60:      	ldr	w8, [x19, #0x78]
ffffff8008a8ab64:      	mov	x20, x0
ffffff8008a8ab68:      	cbnz	w8, 0xffffff8008a8ab80 <goodix_ts_irq_handler+0x38>
ffffff8008a8ab6c:      	mov	w8, #0x1        // =1
ffffff8008a8ab70:      	ldr	x9, [x19, #0x8]
ffffff8008a8ab74:      	str	w8, [x19, #0x78]
ffffff8008a8ab78:      	ldr	w0, [x9, #0x318]
ffffff8008a8ab7c:      	bl	0xffffff8008149078 <disable_irq_nosync>
ffffff8008a8ab80:      	mov	x0, x19
ffffff8008a8ab84:      	mov	x1, x20
ffffff8008a8ab88:      	bl	0xffffff80091f57d0 <_raw_spin_unlock_irqrestore>
ffffff8008a8ab8c:      	adrp	x8, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a8ab90:      	add	x2, x19, #0x58
ffffff8008a8ab94:      	mov	w0, #0x8        // =8
ffffff8008a8ab98:      	ldr	x1, [x8, #0xf80]
ffffff8008a8ab9c:      	bl	0xffffff80080de698 <queue_work_on>
ffffff8008a8aba0:      	ldp	x20, x19, [sp, #0x10]
ffffff8008a8aba4:      	mov	w0, #0x1        // =1
ffffff8008a8aba8:      	ldp	x29, x30, [sp], #0x20
ffffff8008a8abac:      	ret

ffffff8008a8abb0 <goodix_ts_timer_handler>:
ffffff8008a8abb0:      	stp	x29, x30, [sp, #-0x20]!
ffffff8008a8abb4:      	str	x19, [sp, #0x10]
ffffff8008a8abb8:      	mov	x29, sp
ffffff8008a8abbc:      	adrp	x8, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a8abc0:      	mov	x19, x0
ffffff8008a8abc4:      	add	x2, x0, #0x40
ffffff8008a8abc8:      	mov	w0, #0x8        // =8
ffffff8008a8abcc:      	ldr	x1, [x8, #0xf80]
ffffff8008a8abd0:      	bl	0xffffff80080de698 <queue_work_on>
ffffff8008a8abd4:      	mov	w1, #0x2400     // =9216
ffffff8008a8abd8:      	mov	x0, x19
ffffff8008a8abdc:      	movk	w1, #0xf4, lsl #16
ffffff8008a8abe0:      	mov	x2, xzr
ffffff8008a8abe4:      	mov	w3, #0x1        // =1
ffffff8008a8abe8:      	bl	0xffffff8008163b88 <hrtimer_start_range_ns>
ffffff8008a8abec:      	ldr	x19, [sp, #0x10]
ffffff8008a8abf0:      	mov	w0, wzr
ffffff8008a8abf4:      	ldp	x29, x30, [sp], #0x20
ffffff8008a8abf8:      	ret
ffffff8008a8abfc:      	udf	#0x0

ffffff8008a8ac00 <gup_i2c_read>:
ffffff8008a8ac00:      	sub	sp, sp, #0x50
ffffff8008a8ac04:      	stp	x29, x30, [sp, #0x30]
ffffff8008a8ac08:      	add	x29, sp, #0x30
ffffff8008a8ac0c:      	stp	x20, x19, [sp, #0x40]
ffffff8008a8ac10:      	adrp	x8, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a8ac14:      	mov	w9, #0x20000    // =131072
ffffff8008a8ac18:      	mov	x19, x0
ffffff8008a8ac1c:      	mov	w20, #0x2       // =2
ffffff8008a8ac20:      	ldr	x8, [x8, #0xf08]
ffffff8008a8ac24:      	stur	x8, [x29, #-0x8]
ffffff8008a8ac28:      	mov	w8, #0x1        // =1
ffffff8008a8ac2c:      	ldrh	w10, [x0, #0x2]
ffffff8008a8ac30:      	ldr	x0, [x0, #0x18]
ffffff8008a8ac34:      	stur	w9, [sp, #0xa]
ffffff8008a8ac38:      	sub	w9, w2, #0x2
ffffff8008a8ac3c:      	str	x1, [sp, #0x10]
ffffff8008a8ac40:      	mov	w2, #0x2        // =2
ffffff8008a8ac44:      	strh	w8, [sp, #0x1a]
ffffff8008a8ac48:      	add	x8, x1, #0x2
ffffff8008a8ac4c:      	add	x1, sp, #0x8
ffffff8008a8ac50:      	strh	w9, [sp, #0x1c]
ffffff8008a8ac54:      	strh	w10, [sp, #0x8]
ffffff8008a8ac58:      	strh	w10, [sp, #0x18]
ffffff8008a8ac5c:      	str	x8, [sp, #0x20]
ffffff8008a8ac60:      	bl	0xffffff8008ab15c0 <i2c_transfer>
ffffff8008a8ac64:      	cmp	w0, #0x2
ffffff8008a8ac68:      	b.eq	0xffffff8008a8acd4 <gup_i2c_read+0xd4>
ffffff8008a8ac6c:      	ldr	x0, [x19, #0x18]
ffffff8008a8ac70:      	add	x1, sp, #0x8
ffffff8008a8ac74:      	mov	w2, #0x2        // =2
ffffff8008a8ac78:      	mov	w20, #0x2       // =2
ffffff8008a8ac7c:      	bl	0xffffff8008ab15c0 <i2c_transfer>
ffffff8008a8ac80:      	cmp	w0, #0x2
ffffff8008a8ac84:      	b.eq	0xffffff8008a8acd4 <gup_i2c_read+0xd4>
ffffff8008a8ac88:      	ldr	x0, [x19, #0x18]
ffffff8008a8ac8c:      	add	x1, sp, #0x8
ffffff8008a8ac90:      	mov	w2, #0x2        // =2
ffffff8008a8ac94:      	mov	w20, #0x2       // =2
ffffff8008a8ac98:      	bl	0xffffff8008ab15c0 <i2c_transfer>
ffffff8008a8ac9c:      	cmp	w0, #0x2
ffffff8008a8aca0:      	b.eq	0xffffff8008a8acd4 <gup_i2c_read+0xd4>
ffffff8008a8aca4:      	ldr	x0, [x19, #0x18]
ffffff8008a8aca8:      	add	x1, sp, #0x8
ffffff8008a8acac:      	mov	w2, #0x2        // =2
ffffff8008a8acb0:      	mov	w20, #0x2       // =2
ffffff8008a8acb4:      	bl	0xffffff8008ab15c0 <i2c_transfer>
ffffff8008a8acb8:      	cmp	w0, #0x2
ffffff8008a8acbc:      	b.eq	0xffffff8008a8acd4 <gup_i2c_read+0xd4>
ffffff8008a8acc0:      	ldr	x0, [x19, #0x18]
ffffff8008a8acc4:      	add	x1, sp, #0x8
ffffff8008a8acc8:      	mov	w2, #0x2        // =2
ffffff8008a8accc:      	bl	0xffffff8008ab15c0 <i2c_transfer>
ffffff8008a8acd0:      	mov	w20, w0
ffffff8008a8acd4:      	adrp	x9, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a8acd8:      	ldur	x8, [x29, #-0x8]
ffffff8008a8acdc:      	ldr	x9, [x9, #0xf08]
ffffff8008a8ace0:      	cmp	x9, x8
ffffff8008a8ace4:      	b.ne	0xffffff8008a8acfc <gup_i2c_read+0xfc>
ffffff8008a8ace8:      	mov	w0, w20
ffffff8008a8acec:      	ldp	x20, x19, [sp, #0x40]
ffffff8008a8acf0:      	ldp	x29, x30, [sp, #0x30]
ffffff8008a8acf4:      	add	sp, sp, #0x50
ffffff8008a8acf8:      	ret
ffffff8008a8acfc:      	bl	0xffffff80080bd628 <__stack_chk_fail>

ffffff8008a8ad00 <gup_i2c_write>:
ffffff8008a8ad00:      	sub	sp, sp, #0x40
ffffff8008a8ad04:      	stp	x29, x30, [sp, #0x20]
ffffff8008a8ad08:      	add	x29, sp, #0x20
ffffff8008a8ad0c:      	stp	x20, x19, [sp, #0x30]
ffffff8008a8ad10:      	adrp	x8, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a8ad14:      	mov	x19, x0
ffffff8008a8ad18:      	mov	w20, #0x1       // =1
ffffff8008a8ad1c:      	ldr	x8, [x8, #0xf08]
ffffff8008a8ad20:      	stur	x8, [x29, #-0x8]
ffffff8008a8ad24:      	ldrh	w8, [x0, #0x2]
ffffff8008a8ad28:      	ldr	x0, [x0, #0x18]
ffffff8008a8ad2c:      	strh	w2, [sp, #0xc]
ffffff8008a8ad30:      	mov	w2, #0x1        // =1
ffffff8008a8ad34:      	str	x1, [sp, #0x10]
ffffff8008a8ad38:      	add	x1, sp, #0x8
ffffff8008a8ad3c:      	strh	wzr, [sp, #0xa]
ffffff8008a8ad40:      	strh	w8, [sp, #0x8]
ffffff8008a8ad44:      	bl	0xffffff8008ab15c0 <i2c_transfer>
ffffff8008a8ad48:      	cmp	w0, #0x1
ffffff8008a8ad4c:      	b.eq	0xffffff8008a8adb8 <gup_i2c_write+0xb8>
ffffff8008a8ad50:      	ldr	x0, [x19, #0x18]
ffffff8008a8ad54:      	add	x1, sp, #0x8
ffffff8008a8ad58:      	mov	w2, #0x1        // =1
ffffff8008a8ad5c:      	mov	w20, #0x1       // =1
ffffff8008a8ad60:      	bl	0xffffff8008ab15c0 <i2c_transfer>
ffffff8008a8ad64:      	cmp	w0, #0x1
ffffff8008a8ad68:      	b.eq	0xffffff8008a8adb8 <gup_i2c_write+0xb8>
ffffff8008a8ad6c:      	ldr	x0, [x19, #0x18]
ffffff8008a8ad70:      	add	x1, sp, #0x8
ffffff8008a8ad74:      	mov	w2, #0x1        // =1
ffffff8008a8ad78:      	mov	w20, #0x1       // =1
ffffff8008a8ad7c:      	bl	0xffffff8008ab15c0 <i2c_transfer>
ffffff8008a8ad80:      	cmp	w0, #0x1
ffffff8008a8ad84:      	b.eq	0xffffff8008a8adb8 <gup_i2c_write+0xb8>
ffffff8008a8ad88:      	ldr	x0, [x19, #0x18]
ffffff8008a8ad8c:      	add	x1, sp, #0x8
ffffff8008a8ad90:      	mov	w2, #0x1        // =1
ffffff8008a8ad94:      	mov	w20, #0x1       // =1
ffffff8008a8ad98:      	bl	0xffffff8008ab15c0 <i2c_transfer>
ffffff8008a8ad9c:      	cmp	w0, #0x1
ffffff8008a8ada0:      	b.eq	0xffffff8008a8adb8 <gup_i2c_write+0xb8>
ffffff8008a8ada4:      	ldr	x0, [x19, #0x18]
ffffff8008a8ada8:      	add	x1, sp, #0x8
ffffff8008a8adac:      	mov	w2, #0x1        // =1
ffffff8008a8adb0:      	bl	0xffffff8008ab15c0 <i2c_transfer>
ffffff8008a8adb4:      	mov	w20, w0
ffffff8008a8adb8:      	adrp	x9, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a8adbc:      	ldur	x8, [x29, #-0x8]
ffffff8008a8adc0:      	ldr	x9, [x9, #0xf08]
ffffff8008a8adc4:      	cmp	x9, x8
ffffff8008a8adc8:      	b.ne	0xffffff8008a8ade0 <gup_i2c_write+0xe0>
ffffff8008a8adcc:      	mov	w0, w20
ffffff8008a8add0:      	ldp	x20, x19, [sp, #0x30]
ffffff8008a8add4:      	ldp	x29, x30, [sp, #0x20]
ffffff8008a8add8:      	add	sp, sp, #0x40
ffffff8008a8addc:      	ret
ffffff8008a8ade0:      	bl	0xffffff80080bd628 <__stack_chk_fail>
ffffff8008a8ade4:      	nop

ffffff8008a8ade8 <gup_enter_update_mode>:
ffffff8008a8ade8:      	sub	sp, sp, #0x40
ffffff8008a8adec:      	stp	x29, x30, [sp, #0x10]
ffffff8008a8adf0:      	add	x29, sp, #0x10
ffffff8008a8adf4:      	str	x21, [sp, #0x20]
ffffff8008a8adf8:      	stp	x20, x19, [sp, #0x30]
ffffff8008a8adfc:      	adrp	x8, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a8ae00:      	mov	x19, x0
ffffff8008a8ae04:      	ldr	x8, [x8, #0xf08]
ffffff8008a8ae08:      	str	x8, [sp, #0x8]
ffffff8008a8ae0c:      	ldr	x21, [x0, #0xb8]
ffffff8008a8ae10:      	ldr	w0, [x21, #0xe4]
ffffff8008a8ae14:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff8008a8ae18:      	mov	w1, wzr
ffffff8008a8ae1c:      	bl	0xffffff8008534490 <gpiod_direction_output_raw>
ffffff8008a8ae20:      	mov	w0, #0x2        // =2
ffffff8008a8ae24:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8ae28:      	ldrh	w8, [x19, #0x2]
ffffff8008a8ae2c:      	ldr	w0, [x21, #0xdc]
ffffff8008a8ae30:      	cmp	w8, #0x14
ffffff8008a8ae34:      	cset	w20, eq
ffffff8008a8ae38:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff8008a8ae3c:      	mov	w1, w20
ffffff8008a8ae40:      	bl	0xffffff8008534490 <gpiod_direction_output_raw>
ffffff8008a8ae44:      	mov	w0, #0x2        // =2
ffffff8008a8ae48:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8ae4c:      	ldr	w0, [x21, #0xe4]
ffffff8008a8ae50:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff8008a8ae54:      	mov	w1, #0x1        // =1
ffffff8008a8ae58:      	mov	w21, #0x1       // =1
ffffff8008a8ae5c:      	bl	0xffffff8008534490 <gpiod_direction_output_raw>
ffffff8008a8ae60:      	mov	w0, #0x5        // =5
ffffff8008a8ae64:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8ae68:      	mov	w20, #0x4180    // =16768
ffffff8008a8ae6c:      	b	0xffffff8008a8ae7c <gup_enter_update_mode+0x94>
ffffff8008a8ae70:      	add	w21, w21, #0x1
ffffff8008a8ae74:      	cmp	w21, #0xc9
ffffff8008a8ae78:      	b.eq	0xffffff8008a8aec4 <gup_enter_update_mode+0xdc>
ffffff8008a8ae7c:      	mov	x0, x19
ffffff8008a8ae80:      	mov	w1, w20
ffffff8008a8ae84:      	mov	w2, #0xc        // =12
ffffff8008a8ae88:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8ae8c:      	tst	w0, #0xff
ffffff8008a8ae90:      	b.eq	0xffffff8008a8ae70 <gup_enter_update_mode+0x88>
ffffff8008a8ae94:      	add	x2, sp, #0x4
ffffff8008a8ae98:      	mov	x0, x19
ffffff8008a8ae9c:      	mov	w1, w20
ffffff8008a8aea0:      	mov	w3, #0x1        // =1
ffffff8008a8aea4:      	bl	0xffffff8008a8b008 <gup_get_ic_msg>
ffffff8008a8aea8:      	tst	w0, #0xff
ffffff8008a8aeac:      	b.eq	0xffffff8008a8ae70 <gup_enter_update_mode+0x88>
ffffff8008a8aeb0:      	ldrb	w8, [sp, #0x6]
ffffff8008a8aeb4:      	cmp	w8, #0xc
ffffff8008a8aeb8:      	b.ne	0xffffff8008a8ae70 <gup_enter_update_mode+0x88>
ffffff8008a8aebc:      	cmp	w21, #0xc8
ffffff8008a8aec0:      	b.lo	0xffffff8008a8aefc <gup_enter_update_mode+0x114>
ffffff8008a8aec4:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8aec8:      	add	x0, x0, #0x211
ffffff8008a8aecc:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8aed0:      	mov	w0, wzr
ffffff8008a8aed4:      	adrp	x9, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a8aed8:      	ldr	x8, [sp, #0x8]
ffffff8008a8aedc:      	ldr	x9, [x9, #0xf08]
ffffff8008a8aee0:      	cmp	x9, x8
ffffff8008a8aee4:      	b.ne	0xffffff8008a8af14 <gup_enter_update_mode+0x12c>
ffffff8008a8aee8:      	ldp	x20, x19, [sp, #0x30]
ffffff8008a8aeec:      	ldr	x21, [sp, #0x20]
ffffff8008a8aef0:      	ldp	x29, x30, [sp, #0x10]
ffffff8008a8aef4:      	add	sp, sp, #0x40
ffffff8008a8aef8:      	ret
ffffff8008a8aefc:      	mov	w1, #0x4010     // =16400
ffffff8008a8af00:      	mov	x0, x19
ffffff8008a8af04:      	mov	w2, wzr
ffffff8008a8af08:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8af0c:      	and	w0, w0, #0xff
ffffff8008a8af10:      	b	0xffffff8008a8aed4 <gup_enter_update_mode+0xec>
ffffff8008a8af14:      	bl	0xffffff80080bd628 <__stack_chk_fail>

ffffff8008a8af18 <gup_set_ic_msg>:
ffffff8008a8af18:      	sub	sp, sp, #0x30
ffffff8008a8af1c:      	stp	x29, x30, [sp, #0x10]
ffffff8008a8af20:      	add	x29, sp, #0x10
ffffff8008a8af24:      	str	x19, [sp, #0x20]
ffffff8008a8af28:      	adrp	x8, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a8af2c:      	lsr	w9, w1, #8
ffffff8008a8af30:      	mov	x19, x0
ffffff8008a8af34:      	ldr	x8, [x8, #0xf08]
ffffff8008a8af38:      	str	x8, [sp, #0x8]
ffffff8008a8af3c:      	strb	w1, [sp, #0x5]
ffffff8008a8af40:      	add	x1, sp, #0x4
ffffff8008a8af44:      	strb	w2, [sp, #0x6]
ffffff8008a8af48:      	mov	w2, #0x3        // =3
ffffff8008a8af4c:      	strb	w9, [sp, #0x4]
ffffff8008a8af50:      	bl	0xffffff8008a8ad00 <gup_i2c_write>
ffffff8008a8af54:      	cmp	w0, #0x0
ffffff8008a8af58:      	b.gt	0xffffff8008a8afbc <gup_set_ic_msg+0xa4>
ffffff8008a8af5c:      	add	x1, sp, #0x4
ffffff8008a8af60:      	mov	x0, x19
ffffff8008a8af64:      	mov	w2, #0x3        // =3
ffffff8008a8af68:      	bl	0xffffff8008a8ad00 <gup_i2c_write>
ffffff8008a8af6c:      	cmp	w0, #0x1
ffffff8008a8af70:      	b.ge	0xffffff8008a8afbc <gup_set_ic_msg+0xa4>
ffffff8008a8af74:      	add	x1, sp, #0x4
ffffff8008a8af78:      	mov	x0, x19
ffffff8008a8af7c:      	mov	w2, #0x3        // =3
ffffff8008a8af80:      	bl	0xffffff8008a8ad00 <gup_i2c_write>
ffffff8008a8af84:      	cmp	w0, #0x0
ffffff8008a8af88:      	b.gt	0xffffff8008a8afbc <gup_set_ic_msg+0xa4>
ffffff8008a8af8c:      	add	x1, sp, #0x4
ffffff8008a8af90:      	mov	x0, x19
ffffff8008a8af94:      	mov	w2, #0x3        // =3
ffffff8008a8af98:      	bl	0xffffff8008a8ad00 <gup_i2c_write>
ffffff8008a8af9c:      	cmp	w0, #0x0
ffffff8008a8afa0:      	b.gt	0xffffff8008a8afbc <gup_set_ic_msg+0xa4>
ffffff8008a8afa4:      	add	x1, sp, #0x4
ffffff8008a8afa8:      	mov	x0, x19
ffffff8008a8afac:      	mov	w2, #0x3        // =3
ffffff8008a8afb0:      	bl	0xffffff8008a8ad00 <gup_i2c_write>
ffffff8008a8afb4:      	cmp	w0, #0x0
ffffff8008a8afb8:      	b.le	0xffffff8008a8afe4 <gup_set_ic_msg+0xcc>
ffffff8008a8afbc:      	mov	w0, #0x1        // =1
ffffff8008a8afc0:      	adrp	x9, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a8afc4:      	ldr	x8, [sp, #0x8]
ffffff8008a8afc8:      	ldr	x9, [x9, #0xf08]
ffffff8008a8afcc:      	cmp	x9, x8
ffffff8008a8afd0:      	b.ne	0xffffff8008a8b000 <gup_set_ic_msg+0xe8>
ffffff8008a8afd4:      	ldr	x19, [sp, #0x20]
ffffff8008a8afd8:      	ldp	x29, x30, [sp, #0x10]
ffffff8008a8afdc:      	add	sp, sp, #0x30
ffffff8008a8afe0:      	ret
ffffff8008a8afe4:      	ldrb	w1, [sp, #0x4]
ffffff8008a8afe8:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8afec:      	ldrb	w2, [sp, #0x5]
ffffff8008a8aff0:      	add	x0, x0, #0x536
ffffff8008a8aff4:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8aff8:      	mov	w0, wzr
ffffff8008a8affc:      	b	0xffffff8008a8afc0 <gup_set_ic_msg+0xa8>
ffffff8008a8b000:      	bl	0xffffff80080bd628 <__stack_chk_fail>
ffffff8008a8b004:      	nop

ffffff8008a8b008 <gup_get_ic_msg>:
ffffff8008a8b008:      	stp	x29, x30, [sp, #-0x30]!
ffffff8008a8b00c:      	str	x21, [sp, #0x10]
ffffff8008a8b010:      	mov	x29, sp
ffffff8008a8b014:      	stp	x20, x19, [sp, #0x20]
ffffff8008a8b018:      	rev	w8, w1
ffffff8008a8b01c:      	add	w21, w3, #0x2
ffffff8008a8b020:      	lsr	w8, w8, #16
ffffff8008a8b024:      	mov	x19, x2
ffffff8008a8b028:      	mov	x1, x2
ffffff8008a8b02c:      	mov	x20, x0
ffffff8008a8b030:      	strh	w8, [x2]
ffffff8008a8b034:      	mov	w2, w21
ffffff8008a8b038:      	bl	0xffffff8008a8ac00 <gup_i2c_read>
ffffff8008a8b03c:      	cmp	w0, #0x0
ffffff8008a8b040:      	b.gt	0xffffff8008a8b0a4 <gup_get_ic_msg+0x9c>
ffffff8008a8b044:      	mov	x0, x20
ffffff8008a8b048:      	mov	x1, x19
ffffff8008a8b04c:      	mov	w2, w21
ffffff8008a8b050:      	bl	0xffffff8008a8ac00 <gup_i2c_read>
ffffff8008a8b054:      	cmp	w0, #0x1
ffffff8008a8b058:      	b.ge	0xffffff8008a8b0a4 <gup_get_ic_msg+0x9c>
ffffff8008a8b05c:      	mov	x0, x20
ffffff8008a8b060:      	mov	x1, x19
ffffff8008a8b064:      	mov	w2, w21
ffffff8008a8b068:      	bl	0xffffff8008a8ac00 <gup_i2c_read>
ffffff8008a8b06c:      	cmp	w0, #0x0
ffffff8008a8b070:      	b.gt	0xffffff8008a8b0a4 <gup_get_ic_msg+0x9c>
ffffff8008a8b074:      	mov	x0, x20
ffffff8008a8b078:      	mov	x1, x19
ffffff8008a8b07c:      	mov	w2, w21
ffffff8008a8b080:      	bl	0xffffff8008a8ac00 <gup_i2c_read>
ffffff8008a8b084:      	cmp	w0, #0x0
ffffff8008a8b088:      	b.gt	0xffffff8008a8b0a4 <gup_get_ic_msg+0x9c>
ffffff8008a8b08c:      	mov	x0, x20
ffffff8008a8b090:      	mov	x1, x19
ffffff8008a8b094:      	mov	w2, w21
ffffff8008a8b098:      	bl	0xffffff8008a8ac00 <gup_i2c_read>
ffffff8008a8b09c:      	cmp	w0, #0x0
ffffff8008a8b0a0:      	b.le	0xffffff8008a8b0b8 <gup_get_ic_msg+0xb0>
ffffff8008a8b0a4:      	mov	w0, #0x1        // =1
ffffff8008a8b0a8:      	ldp	x20, x19, [sp, #0x20]
ffffff8008a8b0ac:      	ldr	x21, [sp, #0x10]
ffffff8008a8b0b0:      	ldp	x29, x30, [sp], #0x30
ffffff8008a8b0b4:      	ret
ffffff8008a8b0b8:      	ldrb	w1, [x19]
ffffff8008a8b0bc:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8b0c0:      	ldrb	w2, [x19, #0x1]
ffffff8008a8b0c4:      	add	x0, x0, #0x566
ffffff8008a8b0c8:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8b0cc:      	mov	w0, wzr
ffffff8008a8b0d0:      	b	0xffffff8008a8b0a8 <gup_get_ic_msg+0xa0>
ffffff8008a8b0d4:      	nop

ffffff8008a8b0d8 <gup_leave_update_mode>:
ffffff8008a8b0d8:      	stp	x29, x30, [sp, #-0x10]!
ffffff8008a8b0dc:      	mov	x29, sp
ffffff8008a8b0e0:      	ldr	w0, [x0, #0xdc]
ffffff8008a8b0e4:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff8008a8b0e8:      	bl	0xffffff80085342c8 <gpiod_direction_input>
ffffff8008a8b0ec:      	adrp	x8, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a8b0f0:      	mov	w1, #0x14       // =20
ffffff8008a8b0f4:      	ldr	x0, [x8, #0xf40]
ffffff8008a8b0f8:      	bl	0xffffff8008a88be8 <gtp_reset_guitar>
ffffff8008a8b0fc:      	ldp	x29, x30, [sp], #0x10
ffffff8008a8b100:      	ret
ffffff8008a8b104:      	nop

ffffff8008a8b108 <gup_update_proc>:
ffffff8008a8b108:      	sub	sp, sp, #0x1c0
ffffff8008a8b10c:      	stp	x29, x30, [sp, #0x160]
ffffff8008a8b110:      	add	x29, sp, #0x160
ffffff8008a8b114:      	stp	x28, x27, [sp, #0x170]
ffffff8008a8b118:      	stp	x26, x25, [sp, #0x180]
ffffff8008a8b11c:      	stp	x24, x23, [sp, #0x190]
ffffff8008a8b120:      	stp	x22, x21, [sp, #0x1a0]
ffffff8008a8b124:      	stp	x20, x19, [sp, #0x1b0]
ffffff8008a8b128:      	adrp	x8, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a8b12c:      	adrp	x19, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a8b130:      	adrp	x23, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a8b134:      	adrp	x28, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a8b138:      	adrp	x25, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a8b13c:      	mov	w24, #0x64      // =100
ffffff8008a8b140:      	ldr	x8, [x8, #0xf08]
ffffff8008a8b144:      	adrp	x21, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a8b148:      	add	x23, x23, #0xf98
ffffff8008a8b14c:      	stur	x8, [x29, #-0x10]
ffffff8008a8b150:      	mov	w8, #0x1        // =1
ffffff8008a8b154:      	ldr	x9, [x19, #0xf40]
ffffff8008a8b158:      	strh	w24, [x25, #0xf90]
ffffff8008a8b15c:      	strh	w8, [x28, #0xf8c]
ffffff8008a8b160:      	str	xzr, [x23, #0x8]
ffffff8008a8b164:      	ldr	x22, [x9, #0xb8]
ffffff8008a8b168:      	strb	wzr, [x21, #0xf88]
ffffff8008a8b16c:      	cbz	x0, 0xffffff8008a8b1a0 <gup_update_proc+0x98>
ffffff8008a8b170:      	mov	w1, wzr
ffffff8008a8b174:      	mov	w2, wzr
ffffff8008a8b178:      	mov	x20, x0
ffffff8008a8b17c:      	bl	0xffffff800827e2a0 <filp_open>
ffffff8008a8b180:      	cmn	x0, #0xfff
ffffff8008a8b184:      	str	x0, [x23, #0x8]
ffffff8008a8b188:      	b.lo	0xffffff8008a8b1b0 <gup_update_proc+0xa8>
ffffff8008a8b18c:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8b190:      	mov	x1, x20
ffffff8008a8b194:      	add	x0, x0, #0x599
ffffff8008a8b198:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8b19c:      	b	0xffffff8008a8b230 <gup_update_proc+0x128>
ffffff8008a8b1a0:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8b1a4:      	add	x0, x0, #0x5c6
ffffff8008a8b1a8:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8b1ac:      	b	0xffffff8008a8b230 <gup_update_proc+0x128>
ffffff8008a8b1b0:      	mrs	x1, SP_EL0
ffffff8008a8b1b4:      	ldr	x9, [x1, #0x40]
ffffff8008a8b1b8:      	mov	w8, #0x80       // =128
ffffff8008a8b1bc:      	mov	x10, #-0x1      // =-1
ffffff8008a8b1c0:      	mov	w0, #0x5        // =5
ffffff8008a8b1c4:      	strb	w8, [x21, #0xf88]
ffffff8008a8b1c8:      	str	x9, [x23, #0x28]
ffffff8008a8b1cc:      	str	x10, [x1, #0x40]
ffffff8008a8b1d0:      	dsb	nsh
ffffff8008a8b1d4:      	isb
ffffff8008a8b1d8:      	bl	0xffffff80091d3bb8 <set_bit>
ffffff8008a8b1dc:      	nop
ffffff8008a8b1e0:      	ldr	x0, [x23, #0x8]
ffffff8008a8b1e4:      	mov	x1, xzr
ffffff8008a8b1e8:      	mov	w2, wzr
ffffff8008a8b1ec:      	ldr	x8, [x0, #0x28]
ffffff8008a8b1f0:      	ldr	x8, [x8, #0x8]
ffffff8008a8b1f4:      	blr	x8
ffffff8008a8b1f8:      	ldr	x0, [x23, #0x8]
ffffff8008a8b1fc:      	mov	x1, xzr
ffffff8008a8b200:      	mov	w2, #0x2        // =2
ffffff8008a8b204:      	ldr	x8, [x0, #0x28]
ffffff8008a8b208:      	ldr	x8, [x8, #0x8]
ffffff8008a8b20c:      	blr	x8
ffffff8008a8b210:      	mov	x1, x0
ffffff8008a8b214:      	mov	w8, #0xa80e     // =43022
ffffff8008a8b218:      	cmp	w1, w8
ffffff8008a8b21c:      	str	w1, [x23, #0x30]
ffffff8008a8b220:      	b.hs	0xffffff8008a8b280 <gup_update_proc+0x178>
ffffff8008a8b224:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8b228:      	add	x0, x0, #0x5f5
ffffff8008a8b22c:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8b230:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8b234:      	add	x0, x0, #0x241
ffffff8008a8b238:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8b23c:      	mov	w20, wzr
ffffff8008a8b240:      	ldr	x8, [x23, #0x8]
ffffff8008a8b244:      	cbz	x8, 0xffffff8008a8b344 <gup_update_proc+0x23c>
ffffff8008a8b248:      	cmn	x8, #0x1, lsl #12 // =0x1000
ffffff8008a8b24c:      	b.hi	0xffffff8008a8b344 <gup_update_proc+0x23c>
ffffff8008a8b250:      	ldr	x19, [x23, #0x28]
ffffff8008a8b254:      	cbz	x19, 0xffffff8008a8b338 <gup_update_proc+0x230>
ffffff8008a8b258:      	mrs	x1, SP_EL0
ffffff8008a8b25c:      	str	x19, [x1, #0x40]
ffffff8008a8b260:      	dsb	nsh
ffffff8008a8b264:      	mov	w0, #0x5        // =5
ffffff8008a8b268:      	isb
ffffff8008a8b26c:      	bl	0xffffff80091d3bb8 <set_bit>
ffffff8008a8b270:      	cmn	x19, #0x1
ffffff8008a8b274:      	b.eq	0xffffff8008a8b334 <gup_update_proc+0x22c>
ffffff8008a8b278:      	nop
ffffff8008a8b27c:      	b	0xffffff8008a8b338 <gup_update_proc+0x230>
ffffff8008a8b280:      	sub	w8, w1, #0xe
ffffff8008a8b284:      	ldr	x0, [x23, #0x8]
ffffff8008a8b288:      	mov	x1, xzr
ffffff8008a8b28c:      	mov	w2, wzr
ffffff8008a8b290:      	str	w8, [x23, #0x30]
ffffff8008a8b294:      	ldr	x8, [x0, #0x28]
ffffff8008a8b298:      	ldr	x8, [x8, #0x8]
ffffff8008a8b29c:      	blr	x8
ffffff8008a8b2a0:      	ldr	x0, [x23, #0x8]
ffffff8008a8b2a4:      	add	x1, sp, #0x4c
ffffff8008a8b2a8:      	mov	w2, #0xe        // =14
ffffff8008a8b2ac:      	ldr	x8, [x0, #0x28]
ffffff8008a8b2b0:      	add	x3, x0, #0x68
ffffff8008a8b2b4:      	ldr	x8, [x8, #0x10]
ffffff8008a8b2b8:      	blr	x8
ffffff8008a8b2bc:      	tbnz	w0, #0x1f, 0xffffff8008a8b390 <gup_update_proc+0x288>
ffffff8008a8b2c0:      	add	x0, sp, #0x28
ffffff8008a8b2c4:      	add	x1, sp, #0x4c
ffffff8008a8b2c8:      	mov	w2, #0xe        // =14
ffffff8008a8b2cc:      	bl	0xffffff80091d4a00 <memcpy>
ffffff8008a8b2d0:      	ldr	w8, [x23, #0x30]
ffffff8008a8b2d4:      	cbz	w8, 0xffffff8008a8b39c <gup_update_proc+0x294>
ffffff8008a8b2d8:      	mov	w20, wzr
ffffff8008a8b2dc:      	mov	w21, wzr
ffffff8008a8b2e0:      	ldr	x0, [x23, #0x8]
ffffff8008a8b2e4:      	add	x1, sp, #0x4c
ffffff8008a8b2e8:      	mov	w2, #0x2        // =2
ffffff8008a8b2ec:      	ldr	x8, [x0, #0x28]
ffffff8008a8b2f0:      	add	x3, x0, #0x68
ffffff8008a8b2f4:      	ldr	x8, [x8, #0x10]
ffffff8008a8b2f8:      	blr	x8
ffffff8008a8b2fc:      	tbnz	w0, #0x1f, 0xffffff8008a8b508 <gup_update_proc+0x400>
ffffff8008a8b300:      	ldrh	w8, [sp, #0x4c]
ffffff8008a8b304:      	add	w21, w21, #0x2
ffffff8008a8b308:      	ldr	w9, [x23, #0x30]
ffffff8008a8b30c:      	lsl	w8, w8, #16
ffffff8008a8b310:      	rev	w8, w8
ffffff8008a8b314:      	cmp	w21, w9
ffffff8008a8b318:      	add	w20, w8, w20
ffffff8008a8b31c:      	b.lo	0xffffff8008a8b2e0 <gup_update_proc+0x1d8>
ffffff8008a8b320:      	tst	w20, #0xffff
ffffff8008a8b324:      	b.eq	0xffffff8008a8b39c <gup_update_proc+0x294>
ffffff8008a8b328:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8b32c:      	add	x0, x0, #0x697
ffffff8008a8b330:      	b	0xffffff8008a8b1a8 <gup_update_proc+0xa0>
ffffff8008a8b334:      	nop
ffffff8008a8b338:      	ldr	x0, [x23, #0x8]
ffffff8008a8b33c:      	mov	x1, xzr
ffffff8008a8b340:      	bl	0xffffff800827e7c0 <filp_close>
ffffff8008a8b344:      	cmp	w20, #0x0
ffffff8008a8b348:      	mov	w8, #0xc8       // =200
ffffff8008a8b34c:      	csel	w8, w24, w8, ne
ffffff8008a8b350:      	adrp	x9, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a8b354:      	strh	w24, [x25, #0xf90]
ffffff8008a8b358:      	strh	w8, [x28, #0xf8c]
ffffff8008a8b35c:      	ldur	x8, [x29, #-0x10]
ffffff8008a8b360:      	ldr	x9, [x9, #0xf08]
ffffff8008a8b364:      	cmp	x9, x8
ffffff8008a8b368:      	b.ne	0xffffff8008a8cb38 <gup_update_proc+0x1a30>
ffffff8008a8b36c:      	mov	w0, w20
ffffff8008a8b370:      	ldp	x20, x19, [sp, #0x1b0]
ffffff8008a8b374:      	ldp	x22, x21, [sp, #0x1a0]
ffffff8008a8b378:      	ldp	x24, x23, [sp, #0x190]
ffffff8008a8b37c:      	ldp	x26, x25, [sp, #0x180]
ffffff8008a8b380:      	ldp	x28, x27, [sp, #0x170]
ffffff8008a8b384:      	ldp	x29, x30, [sp, #0x160]
ffffff8008a8b388:      	add	sp, sp, #0x1c0
ffffff8008a8b38c:      	ret
ffffff8008a8b390:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8b394:      	add	x0, x0, #0x632
ffffff8008a8b398:      	b	0xffffff8008a8b1a8 <gup_update_proc+0xa0>
ffffff8008a8b39c:      	ldr	x21, [x19, #0xf40]
ffffff8008a8b3a0:      	add	x8, sp, #0x3c
ffffff8008a8b3a4:      	orr	x20, x8, #0x2
ffffff8008a8b3a8:      	mov	w1, #0x4220     // =16928
ffffff8008a8b3ac:      	mov	x2, x20
ffffff8008a8b3b0:      	mov	w3, #0x4        // =4
ffffff8008a8b3b4:      	mov	x0, x21
ffffff8008a8b3b8:      	bl	0xffffff8008a88e08 <gtp_i2c_read_dbl_check>
ffffff8008a8b3bc:      	cbz	w0, 0xffffff8008a8b514 <gup_update_proc+0x40c>
ffffff8008a8b3c0:      	ldrb	w8, [sp, #0x41]
ffffff8008a8b3c4:      	mov	w27, wzr
ffffff8008a8b3c8:      	ldrb	w9, [sp, #0x40]
ffffff8008a8b3cc:      	adrp	x26, 0xffffff800a2c0000 <debug_buffer+0x228>
ffffff8008a8b3d0:      	ldrb	w10, [sp, #0x3f]
ffffff8008a8b3d4:      	ldrb	w11, [sp, #0x3e]
ffffff8008a8b3d8:      	str	x22, [sp, #0x18]
ffffff8008a8b3dc:      	mov	w22, #0x41e4    // =16868
ffffff8008a8b3e0:      	strb	w8, [x23, #0x18]
ffffff8008a8b3e4:      	strb	w9, [x23, #0x19]
ffffff8008a8b3e8:      	strb	w10, [x23, #0x1a]
ffffff8008a8b3ec:      	strb	w11, [x23, #0x1b]
ffffff8008a8b3f0:      	add	x2, sp, #0x3c
ffffff8008a8b3f4:      	mov	x0, x21
ffffff8008a8b3f8:      	mov	w1, w22
ffffff8008a8b3fc:      	mov	w3, #0x1        // =1
ffffff8008a8b400:      	bl	0xffffff8008a8b008 <gup_get_ic_msg>
ffffff8008a8b404:      	tst	w0, #0xff
ffffff8008a8b408:      	b.eq	0xffffff8008a8b520 <gup_update_proc+0x418>
ffffff8008a8b40c:      	ldrb	w8, [sp, #0x3e]
ffffff8008a8b410:      	tst	w27, #0xff
ffffff8008a8b414:      	strb	w8, [x26, #0xf98]
ffffff8008a8b418:      	b.ne	0xffffff8008a8b428 <gup_update_proc+0x320>
ffffff8008a8b41c:      	mov	w27, #0x1       // =1
ffffff8008a8b420:      	cmp	w8, #0xbe
ffffff8008a8b424:      	b.ne	0xffffff8008a8b3f0 <gup_update_proc+0x2e8>
ffffff8008a8b428:      	mov	w1, #0x8140     // =33088
ffffff8008a8b42c:      	mov	x0, x21
ffffff8008a8b430:      	mov	x2, x20
ffffff8008a8b434:      	mov	w3, #0x6        // =6
ffffff8008a8b438:      	bl	0xffffff8008a88e08 <gtp_i2c_read_dbl_check>
ffffff8008a8b43c:      	cbz	w0, 0xffffff8008a8b52c <gup_update_proc+0x424>
ffffff8008a8b440:      	add	x21, x23, #0x1c
ffffff8008a8b444:      	mov	w1, wzr
ffffff8008a8b448:      	mov	x0, x21
ffffff8008a8b44c:      	mov	w2, #0x8        // =8
ffffff8008a8b450:      	bl	0xffffff80091d4d00 <memset>
ffffff8008a8b454:      	mov	x0, x21
ffffff8008a8b458:      	mov	x1, x20
ffffff8008a8b45c:      	mov	w2, #0x4        // =4
ffffff8008a8b460:      	bl	0xffffff80091d4a00 <memcpy>
ffffff8008a8b464:      	ldrb	w8, [x23, #0x1c]
ffffff8008a8b468:      	cbz	w8, 0xffffff8008a8b498 <gup_update_proc+0x390>
ffffff8008a8b46c:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8b470:      	mov	x0, x21
ffffff8008a8b474:      	add	x1, x1, #0x75e
ffffff8008a8b478:      	mov	w2, #0x4        // =4
ffffff8008a8b47c:      	bl	0xffffff80091d4824 <memcmp>
ffffff8008a8b480:      	cbnz	w0, 0xffffff8008a8b498 <gup_update_proc+0x390>
ffffff8008a8b484:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8b488:      	add	x0, x23, #0x1c
ffffff8008a8b48c:      	mov	w2, #0x5        // =5
ffffff8008a8b490:      	add	x1, x1, #0x763
ffffff8008a8b494:      	bl	0xffffff80091d4a00 <memcpy>
ffffff8008a8b498:      	ldrh	w8, [sp, #0x34]
ffffff8008a8b49c:      	add	x10, sp, #0x28
ffffff8008a8b4a0:      	ldrh	w9, [sp, #0x42]
ffffff8008a8b4a4:      	orr	x20, x10, #0x4
ffffff8008a8b4a8:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8b4ac:      	mov	x0, x20
ffffff8008a8b4b0:      	add	x1, x1, #0x769
ffffff8008a8b4b4:      	mov	w2, #0x4        // =4
ffffff8008a8b4b8:      	rev	w8, w8
ffffff8008a8b4bc:      	lsr	w8, w8, #16
ffffff8008a8b4c0:      	strh	w9, [x23, #0x24]
ffffff8008a8b4c4:      	strh	w8, [sp, #0x34]
ffffff8008a8b4c8:      	bl	0xffffff80091d4824 <memcmp>
ffffff8008a8b4cc:      	cbnz	w0, 0xffffff8008a8b4e8 <gup_update_proc+0x3e0>
ffffff8008a8b4d0:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8b4d4:      	add	x0, x23, #0x1c
ffffff8008a8b4d8:      	add	x1, x1, #0x76e
ffffff8008a8b4dc:      	mov	w2, #0x4        // =4
ffffff8008a8b4e0:      	bl	0xffffff80091d4824 <memcmp>
ffffff8008a8b4e4:      	cbz	w0, 0xffffff8008a8b660 <gup_update_proc+0x558>
ffffff8008a8b4e8:      	add	x1, x23, #0x18
ffffff8008a8b4ec:      	add	x0, sp, #0x28
ffffff8008a8b4f0:      	mov	w2, #0x4        // =4
ffffff8008a8b4f4:      	bl	0xffffff80091d4824 <memcmp>
ffffff8008a8b4f8:      	cbz	w0, 0xffffff8008a8b544 <gup_update_proc+0x43c>
ffffff8008a8b4fc:      	ldr	w8, [sp, #0x28]
ffffff8008a8b500:      	rev	w1, w8
ffffff8008a8b504:      	b	0xffffff8008a8b548 <gup_update_proc+0x440>
ffffff8008a8b508:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8b50c:      	add	x0, x0, #0x66c
ffffff8008a8b510:      	b	0xffffff8008a8b1a8 <gup_update_proc+0xa0>
ffffff8008a8b514:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8b518:      	add	x0, x0, #0x6bf
ffffff8008a8b51c:      	b	0xffffff8008a8b534 <gup_update_proc+0x42c>
ffffff8008a8b520:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8b524:      	add	x0, x0, #0x6f7
ffffff8008a8b528:      	b	0xffffff8008a8b534 <gup_update_proc+0x42c>
ffffff8008a8b52c:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8b530:      	add	x0, x0, #0x724
ffffff8008a8b534:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8b538:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8b53c:      	add	x0, x0, #0x277
ffffff8008a8b540:      	b	0xffffff8008a8b238 <gup_update_proc+0x130>
ffffff8008a8b544:      	mov	w1, #0xa800     // =43008
ffffff8008a8b548:      	ldr	w3, [x23, #0x30]
ffffff8008a8b54c:      	cmp	w3, w1
ffffff8008a8b550:      	b.ne	0xffffff8008a8b61c <gup_update_proc+0x514>
ffffff8008a8b554:      	ldrb	w8, [x26, #0xf98]
ffffff8008a8b558:      	cmp	w8, #0xbe
ffffff8008a8b55c:      	b.ne	0xffffff8008a8b660 <gup_update_proc+0x558>
ffffff8008a8b560:      	add	x0, x23, #0x1c
ffffff8008a8b564:      	bl	0xffffff80091d5040 <strlen>
ffffff8008a8b568:      	cmp	x0, #0x3
ffffff8008a8b56c:      	b.lo	0xffffff8008a8b660 <gup_update_proc+0x558>
ffffff8008a8b570:      	ldrb	w8, [x23, #0x1c]
ffffff8008a8b574:      	sub	w8, w8, #0x30
ffffff8008a8b578:      	cmp	w8, #0x9
ffffff8008a8b57c:      	b.hi	0xffffff8008a8b660 <gup_update_proc+0x558>
ffffff8008a8b580:      	ldrb	w8, [x23, #0x1d]
ffffff8008a8b584:      	sub	w8, w8, #0x30
ffffff8008a8b588:      	cmp	w8, #0x9
ffffff8008a8b58c:      	b.hi	0xffffff8008a8b660 <gup_update_proc+0x558>
ffffff8008a8b590:      	ldrb	w8, [x23, #0x1e]
ffffff8008a8b594:      	sub	w8, w8, #0x30
ffffff8008a8b598:      	cmp	w8, #0x9
ffffff8008a8b59c:      	b.hi	0xffffff8008a8b660 <gup_update_proc+0x558>
ffffff8008a8b5a0:      	mov	x0, x20
ffffff8008a8b5a4:      	bl	0xffffff80091d5040 <strlen>
ffffff8008a8b5a8:      	add	x21, x23, #0x1c
ffffff8008a8b5ac:      	mov	x22, x0
ffffff8008a8b5b0:      	mov	x0, x21
ffffff8008a8b5b4:      	bl	0xffffff80091d5040 <strlen>
ffffff8008a8b5b8:      	cmp	x0, w22, sxtw
ffffff8008a8b5bc:      	b.ls	0xffffff8008a8b5cc <gup_update_proc+0x4c4>
ffffff8008a8b5c0:      	mov	x0, x21
ffffff8008a8b5c4:      	bl	0xffffff80091d5040 <strlen>
ffffff8008a8b5c8:      	mov	x22, x0
ffffff8008a8b5cc:      	mov	x0, x20
ffffff8008a8b5d0:      	mov	x1, x21
ffffff8008a8b5d4:      	sxtw	x2, w22
ffffff8008a8b5d8:      	bl	0xffffff80091d4824 <memcmp>
ffffff8008a8b5dc:      	cbz	w0, 0xffffff8008a8b63c <gup_update_proc+0x534>
ffffff8008a8b5e0:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8b5e4:      	add	x0, x23, #0x1c
ffffff8008a8b5e8:      	add	x1, x1, #0x7dc
ffffff8008a8b5ec:      	mov	w2, #0x4        // =4
ffffff8008a8b5f0:      	bl	0xffffff80091d4824 <memcmp>
ffffff8008a8b5f4:      	cbz	w0, 0xffffff8008a8b63c <gup_update_proc+0x534>
ffffff8008a8b5f8:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8b5fc:      	mov	x0, x20
ffffff8008a8b600:      	add	x1, x1, #0x7dc
ffffff8008a8b604:      	mov	w2, #0x4        // =4
ffffff8008a8b608:      	bl	0xffffff80091d4824 <memcmp>
ffffff8008a8b60c:      	cbz	w0, 0xffffff8008a8b63c <gup_update_proc+0x534>
ffffff8008a8b610:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8b614:      	add	x0, x0, #0x847
ffffff8008a8b618:      	b	0xffffff8008a8cb30 <gup_update_proc+0x1a28>
ffffff8008a8b61c:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8b620:      	lsr	w2, w1, #10
ffffff8008a8b624:      	add	x0, x0, #0x773
ffffff8008a8b628:      	lsr	w4, w3, #10
ffffff8008a8b62c:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8b630:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8b634:      	add	x0, x0, #0x2aa
ffffff8008a8b638:      	b	0xffffff8008a8b238 <gup_update_proc+0x130>
ffffff8008a8b63c:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8b640:      	mov	x0, x20
ffffff8008a8b644:      	add	x1, x1, #0x7dc
ffffff8008a8b648:      	mov	w2, #0x4        // =4
ffffff8008a8b64c:      	bl	0xffffff80091d4824 <memcmp>
ffffff8008a8b650:      	ldrh	w8, [sp, #0x34]
ffffff8008a8b654:      	ldrh	w9, [x23, #0x24]
ffffff8008a8b658:      	cmp	w8, w9
ffffff8008a8b65c:      	b.ls	0xffffff8008a8cb1c <gup_update_proc+0x1a14>
ffffff8008a8b660:      	ldr	x22, [sp, #0x18]
ffffff8008a8b664:      	mov	w8, #0x1        // =1
ffffff8008a8b668:      	mov	x0, x22
ffffff8008a8b66c:      	strb	w8, [x22, #0x87]
ffffff8008a8b670:      	bl	0xffffff8008a88f48 <gtp_irq_disable>
ffffff8008a8b674:      	ldr	x0, [x19, #0xf40]
ffffff8008a8b678:      	bl	0xffffff8008a8ade8 <gup_enter_update_mode>
ffffff8008a8b67c:      	cbz	w0, 0xffffff8008a8c9ac <gup_update_proc+0x18a4>
ffffff8008a8b680:      	mov	w20, #0x80c0    // =32960
ffffff8008a8b684:      	add	x8, sp, #0x4c
ffffff8008a8b688:      	movk	w20, #0x140, lsl #16
ffffff8008a8b68c:      	mov	w21, #0x1       // =1
ffffff8008a8b690:      	orr	x8, x8, #0x2
ffffff8008a8b694:      	str	x8, [sp, #0x10]
ffffff8008a8b698:      	ldr	x27, [x19, #0xf40]
ffffff8008a8b69c:      	mov	w8, #0xa        // =10
ffffff8008a8b6a0:      	str	w21, [sp, #0x20]
ffffff8008a8b6a4:      	mov	w21, wzr
ffffff8008a8b6a8:      	mov	w22, #0xff      // =255
ffffff8008a8b6ac:      	strh	w24, [x25, #0xf90]
ffffff8008a8b6b0:      	strh	w8, [x28, #0xf8c]
ffffff8008a8b6b4:      	str	wzr, [x23, #0x34]
ffffff8008a8b6b8:      	and	w8, w21, #0xff
ffffff8008a8b6bc:      	cmp	w8, #0x5
ffffff8008a8b6c0:      	b.eq	0xffffff8008a8bfdc <gup_update_proc+0xed4>
ffffff8008a8b6c4:      	adrp	x8, 0xffffff8009add000 <iw_priv_type_size+0xc73>
ffffff8008a8b6c8:      	mov	w1, w20
ffffff8008a8b6cc:      	add	x8, x8, #0x5f0
ffffff8008a8b6d0:      	mov	w2, #0x1000     // =4096
ffffff8008a8b6d4:      	add	w21, w21, #0x1
ffffff8008a8b6d8:      	ldr	x0, [x8, #0x60]
ffffff8008a8b6dc:      	bl	0xffffff8008260708 <kmem_cache_alloc_trace>
ffffff8008a8b6e0:      	add	w22, w22, #0x1
ffffff8008a8b6e4:      	cbz	x0, 0xffffff8008a8b6b8 <gup_update_proc+0x5b0>
ffffff8008a8b6e8:      	mov	x26, x0
ffffff8008a8b6ec:      	and	w8, w22, #0xff
ffffff8008a8b6f0:      	cmp	w8, #0x4
ffffff8008a8b6f4:      	b.hs	0xffffff8008a8bfe0 <gup_update_proc+0xed8>
ffffff8008a8b6f8:      	ldr	x0, [x23, #0x8]
ffffff8008a8b6fc:      	cbz	x0, 0xffffff8008a8c018 <gup_update_proc+0xf10>
ffffff8008a8b700:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8b704:      	cmn	x0, #0x1, lsl #12 // =0x1000
ffffff8008a8b708:      	add	x1, x1, #0xaca
ffffff8008a8b70c:      	b.hi	0xffffff8008a8c02c <gup_update_proc+0xf24>
ffffff8008a8b710:      	ldr	w8, [x23, #0x30]
ffffff8008a8b714:      	mov	x3, x0
ffffff8008a8b718:      	ldr	x9, [x0, #0x28]
ffffff8008a8b71c:      	mov	x1, x26
ffffff8008a8b720:      	mov	w2, #0x1000     // =4096
ffffff8008a8b724:      	sub	w8, w8, #0xff2
ffffff8008a8b728:      	str	x8, [x3, #0x68]!
ffffff8008a8b72c:      	ldr	x8, [x9, #0x10]
ffffff8008a8b730:      	blr	x8
ffffff8008a8b734:      	tbnz	w0, #0x1f, 0xffffff8008a8c024 <gup_update_proc+0xf1c>
ffffff8008a8b738:      	mov	x0, x27
ffffff8008a8b73c:      	mov	w1, #0x40b0     // =16560
ffffff8008a8b740:      	mov	w2, wzr
ffffff8008a8b744:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8b748:      	tst	w0, #0xff
ffffff8008a8b74c:      	b.eq	0xffffff8008a8c040 <gup_update_proc+0xf38>
ffffff8008a8b750:      	mov	x0, x27
ffffff8008a8b754:      	mov	w1, #0x404b     // =16459
ffffff8008a8b758:      	mov	w2, wzr
ffffff8008a8b75c:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8b760:      	tst	w0, #0xff
ffffff8008a8b764:      	b.eq	0xffffff8008a8c04c <gup_update_proc+0xf44>
ffffff8008a8b768:      	mov	x0, x27
ffffff8008a8b76c:      	mov	w1, #0x4180     // =16768
ffffff8008a8b770:      	mov	w2, #0xc        // =12
ffffff8008a8b774:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8b778:      	tst	w0, #0xff
ffffff8008a8b77c:      	b.eq	0xffffff8008a8c058 <gup_update_proc+0xf50>
ffffff8008a8b780:      	mov	x0, x27
ffffff8008a8b784:      	mov	w1, #0x4190     // =16784
ffffff8008a8b788:      	mov	w2, #0x2        // =2
ffffff8008a8b78c:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8b790:      	tst	w0, #0xff
ffffff8008a8b794:      	b.eq	0xffffff8008a8c064 <gup_update_proc+0xf5c>
ffffff8008a8b798:      	mov	x0, x27
ffffff8008a8b79c:      	mov	w1, #0x4184     // =16772
ffffff8008a8b7a0:      	mov	w2, #0x1        // =1
ffffff8008a8b7a4:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8b7a8:      	tst	w0, #0xff
ffffff8008a8b7ac:      	b.eq	0xffffff8008a8c070 <gup_update_proc+0xf68>
ffffff8008a8b7b0:      	mov	x0, x27
ffffff8008a8b7b4:      	mov	w1, #0x4048     // =16456
ffffff8008a8b7b8:      	mov	w2, #0x2        // =2
ffffff8008a8b7bc:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8b7c0:      	tst	w0, #0xff
ffffff8008a8b7c4:      	b.eq	0xffffff8008a8c07c <gup_update_proc+0xf74>
ffffff8008a8b7c8:      	mov	x0, x27
ffffff8008a8b7cc:      	mov	w1, #0x4049     // =16457
ffffff8008a8b7d0:      	mov	w2, #0x1        // =1
ffffff8008a8b7d4:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8b7d8:      	tst	w0, #0xff
ffffff8008a8b7dc:      	b.eq	0xffffff8008a8c088 <gup_update_proc+0xf80>
ffffff8008a8b7e0:      	mov	x0, x27
ffffff8008a8b7e4:      	mov	x1, x26
ffffff8008a8b7e8:      	mov	w2, #0xc000     // =49152
ffffff8008a8b7ec:      	mov	w3, #0x1000     // =4096
ffffff8008a8b7f0:      	bl	0xffffff8008a8cb58 <gup_burn_proc>
ffffff8008a8b7f4:      	tst	w0, #0xff
ffffff8008a8b7f8:      	b.eq	0xffffff8008a8c094 <gup_update_proc+0xf8c>
ffffff8008a8b7fc:      	mov	x0, x27
ffffff8008a8b800:      	mov	w1, #0x4218     // =16920
ffffff8008a8b804:      	mov	w2, wzr
ffffff8008a8b808:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8b80c:      	tst	w0, #0xff
ffffff8008a8b810:      	b.eq	0xffffff8008a8c0a0 <gup_update_proc+0xf98>
ffffff8008a8b814:      	ldr	w8, [x23, #0x34]
ffffff8008a8b818:      	mov	x0, x26
ffffff8008a8b81c:      	add	w8, w8, #0x1, lsl #12 // =0x1000
ffffff8008a8b820:      	str	w8, [x23, #0x34]
ffffff8008a8b824:      	bl	0xffffff8008262de8 <kfree>
ffffff8008a8b828:      	ldr	x22, [x19, #0xf40]
ffffff8008a8b82c:      	mov	w21, wzr
ffffff8008a8b830:      	mov	w27, #0xff      // =255
ffffff8008a8b834:      	mov	w8, #0x14       // =20
ffffff8008a8b838:      	strh	w8, [x28, #0xf8c]
ffffff8008a8b83c:      	and	w8, w21, #0xff
ffffff8008a8b840:      	cmp	w8, #0x5
ffffff8008a8b844:      	b.eq	0xffffff8008a8c0ac <gup_update_proc+0xfa4>
ffffff8008a8b848:      	adrp	x8, 0xffffff8009add000 <iw_priv_type_size+0xc73>
ffffff8008a8b84c:      	mov	w1, w20
ffffff8008a8b850:      	add	x8, x8, #0x5f0
ffffff8008a8b854:      	mov	w2, #0x2000     // =8192
ffffff8008a8b858:      	add	w21, w21, #0x1
ffffff8008a8b85c:      	ldr	x0, [x8, #0x68]
ffffff8008a8b860:      	bl	0xffffff8008260708 <kmem_cache_alloc_trace>
ffffff8008a8b864:      	add	w27, w27, #0x1
ffffff8008a8b868:      	cbz	x0, 0xffffff8008a8b83c <gup_update_proc+0x734>
ffffff8008a8b86c:      	mov	x26, x0
ffffff8008a8b870:      	and	w8, w27, #0xff
ffffff8008a8b874:      	cmp	w8, #0x4
ffffff8008a8b878:      	b.hs	0xffffff8008a8c0b0 <gup_update_proc+0xfa8>
ffffff8008a8b87c:      	mov	x0, x26
ffffff8008a8b880:      	mov	w1, #0xff       // =255
ffffff8008a8b884:      	mov	w2, #0x2000     // =8192
ffffff8008a8b888:      	bl	0xffffff80091d4d00 <memset>
ffffff8008a8b88c:      	mov	x0, x22
ffffff8008a8b890:      	mov	w1, #0x5094     // =20628
ffffff8008a8b894:      	mov	w2, wzr
ffffff8008a8b898:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8b89c:      	tst	w0, #0xff
ffffff8008a8b8a0:      	b.eq	0xffffff8008a8c0d0 <gup_update_proc+0xfc8>
ffffff8008a8b8a4:      	mov	x0, x22
ffffff8008a8b8a8:      	mov	x1, x26
ffffff8008a8b8ac:      	mov	w2, #0xc000     // =49152
ffffff8008a8b8b0:      	mov	w3, #0x1        // =1
ffffff8008a8b8b4:      	bl	0xffffff8008a8ce70 <gup_burn_fw_section>
ffffff8008a8b8b8:      	tst	w0, #0xff
ffffff8008a8b8bc:      	b.eq	0xffffff8008a8c0dc <gup_update_proc+0xfd4>
ffffff8008a8b8c0:      	ldr	x0, [x23, #0x8]
ffffff8008a8b8c4:      	cbz	x0, 0xffffff8008a8c0e8 <gup_update_proc+0xfe0>
ffffff8008a8b8c8:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8b8cc:      	cmn	x0, #0x1, lsl #12 // =0x1000
ffffff8008a8b8d0:      	add	x1, x1, #0xaca
ffffff8008a8b8d4:      	b.hi	0xffffff8008a8c0fc <gup_update_proc+0xff4>
ffffff8008a8b8d8:      	mov	x3, x0
ffffff8008a8b8dc:      	ldr	x8, [x0, #0x28]
ffffff8008a8b8e0:      	mov	w9, #0x200e     // =8206
ffffff8008a8b8e4:      	mov	x1, x26
ffffff8008a8b8e8:      	mov	w2, #0x2000     // =8192
ffffff8008a8b8ec:      	str	x9, [x3, #0x68]!
ffffff8008a8b8f0:      	ldr	x8, [x8, #0x10]
ffffff8008a8b8f4:      	blr	x8
ffffff8008a8b8f8:      	tbnz	w0, #0x1f, 0xffffff8008a8c0f4 <gup_update_proc+0xfec>
ffffff8008a8b8fc:      	mov	x0, x22
ffffff8008a8b900:      	mov	x1, x26
ffffff8008a8b904:      	mov	w2, #0xe000     // =57344
ffffff8008a8b908:      	mov	w3, #0x2        // =2
ffffff8008a8b90c:      	bl	0xffffff8008a8ce70 <gup_burn_fw_section>
ffffff8008a8b910:      	tst	w0, #0xff
ffffff8008a8b914:      	b.eq	0xffffff8008a8c110 <gup_update_proc+0x1008>
ffffff8008a8b918:      	ldr	x0, [x23, #0x8]
ffffff8008a8b91c:      	cbz	x0, 0xffffff8008a8c11c <gup_update_proc+0x1014>
ffffff8008a8b920:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8b924:      	cmn	x0, #0x1, lsl #12 // =0x1000
ffffff8008a8b928:      	add	x1, x1, #0xaca
ffffff8008a8b92c:      	b.hi	0xffffff8008a8c130 <gup_update_proc+0x1028>
ffffff8008a8b930:      	mov	x3, x0
ffffff8008a8b934:      	ldr	x8, [x0, #0x28]
ffffff8008a8b938:      	mov	w9, #0x400e     // =16398
ffffff8008a8b93c:      	mov	x1, x26
ffffff8008a8b940:      	mov	w2, #0x2000     // =8192
ffffff8008a8b944:      	str	x9, [x3, #0x68]!
ffffff8008a8b948:      	ldr	x8, [x8, #0x10]
ffffff8008a8b94c:      	blr	x8
ffffff8008a8b950:      	tbnz	w0, #0x1f, 0xffffff8008a8c128 <gup_update_proc+0x1020>
ffffff8008a8b954:      	mov	x0, x22
ffffff8008a8b958:      	mov	x1, x26
ffffff8008a8b95c:      	mov	w2, #0xc000     // =49152
ffffff8008a8b960:      	mov	w3, #0x13       // =19
ffffff8008a8b964:      	bl	0xffffff8008a8ce70 <gup_burn_fw_section>
ffffff8008a8b968:      	tst	w0, #0xff
ffffff8008a8b96c:      	b.eq	0xffffff8008a8c144 <gup_update_proc+0x103c>
ffffff8008a8b970:      	ldr	x0, [x23, #0x8]
ffffff8008a8b974:      	cbz	x0, 0xffffff8008a8c150 <gup_update_proc+0x1048>
ffffff8008a8b978:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8b97c:      	cmn	x0, #0x1, lsl #12 // =0x1000
ffffff8008a8b980:      	add	x1, x1, #0xaca
ffffff8008a8b984:      	b.hi	0xffffff8008a8c164 <gup_update_proc+0x105c>
ffffff8008a8b988:      	mov	x3, x0
ffffff8008a8b98c:      	ldr	x8, [x0, #0x28]
ffffff8008a8b990:      	mov	w9, #0x600e     // =24590
ffffff8008a8b994:      	mov	x1, x26
ffffff8008a8b998:      	mov	w2, #0x2000     // =8192
ffffff8008a8b99c:      	str	x9, [x3, #0x68]!
ffffff8008a8b9a0:      	ldr	x8, [x8, #0x10]
ffffff8008a8b9a4:      	blr	x8
ffffff8008a8b9a8:      	tbnz	w0, #0x1f, 0xffffff8008a8c15c <gup_update_proc+0x1054>
ffffff8008a8b9ac:      	mov	x0, x22
ffffff8008a8b9b0:      	mov	x1, x26
ffffff8008a8b9b4:      	mov	w2, #0xe000     // =57344
ffffff8008a8b9b8:      	mov	w3, #0x14       // =20
ffffff8008a8b9bc:      	bl	0xffffff8008a8ce70 <gup_burn_fw_section>
ffffff8008a8b9c0:      	tst	w0, #0xff
ffffff8008a8b9c4:      	b.eq	0xffffff8008a8c178 <gup_update_proc+0x1070>
ffffff8008a8b9c8:      	ldr	w8, [x23, #0x34]
ffffff8008a8b9cc:      	mov	x0, x26
ffffff8008a8b9d0:      	add	w8, w8, #0x8, lsl #12 // =0x8000
ffffff8008a8b9d4:      	str	w8, [x23, #0x34]
ffffff8008a8b9d8:      	bl	0xffffff8008262de8 <kfree>
ffffff8008a8b9dc:      	ldr	x26, [x19, #0xf40]
ffffff8008a8b9e0:      	mov	w21, wzr
ffffff8008a8b9e4:      	mov	w22, #0xff      // =255
ffffff8008a8b9e8:      	mov	w8, #0x1e       // =30
ffffff8008a8b9ec:      	strh	w8, [x28, #0xf8c]
ffffff8008a8b9f0:      	and	w8, w21, #0xff
ffffff8008a8b9f4:      	cmp	w8, #0x5
ffffff8008a8b9f8:      	b.eq	0xffffff8008a8c184 <gup_update_proc+0x107c>
ffffff8008a8b9fc:      	adrp	x8, 0xffffff8009add000 <iw_priv_type_size+0xc73>
ffffff8008a8ba00:      	mov	w1, w20
ffffff8008a8ba04:      	add	x8, x8, #0x5f0
ffffff8008a8ba08:      	mov	w2, #0x1000     // =4096
ffffff8008a8ba0c:      	add	w21, w21, #0x1
ffffff8008a8ba10:      	ldr	x0, [x8, #0x60]
ffffff8008a8ba14:      	bl	0xffffff8008260708 <kmem_cache_alloc_trace>
ffffff8008a8ba18:      	add	w22, w22, #0x1
ffffff8008a8ba1c:      	cbz	x0, 0xffffff8008a8b9f0 <gup_update_proc+0x8e8>
ffffff8008a8ba20:      	mov	x27, x0
ffffff8008a8ba24:      	and	w8, w22, #0xff
ffffff8008a8ba28:      	cmp	w8, #0x4
ffffff8008a8ba2c:      	b.hs	0xffffff8008a8c188 <gup_update_proc+0x1080>
ffffff8008a8ba30:      	ldr	x0, [x23, #0x8]
ffffff8008a8ba34:      	cbz	x0, 0xffffff8008a8c1a8 <gup_update_proc+0x10a0>
ffffff8008a8ba38:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8ba3c:      	cmn	x0, #0x1, lsl #12 // =0x1000
ffffff8008a8ba40:      	add	x1, x1, #0xaca
ffffff8008a8ba44:      	b.hi	0xffffff8008a8c1bc <gup_update_proc+0x10b4>
ffffff8008a8ba48:      	mov	x3, x0
ffffff8008a8ba4c:      	ldr	x8, [x0, #0x28]
ffffff8008a8ba50:      	mov	w9, #0x800e     // =32782
ffffff8008a8ba54:      	mov	x1, x27
ffffff8008a8ba58:      	mov	w2, #0x1000     // =4096
ffffff8008a8ba5c:      	str	x9, [x3, #0x68]!
ffffff8008a8ba60:      	ldr	x8, [x8, #0x10]
ffffff8008a8ba64:      	blr	x8
ffffff8008a8ba68:      	tbnz	w0, #0x1f, 0xffffff8008a8c1b4 <gup_update_proc+0x10ac>
ffffff8008a8ba6c:      	mov	x0, x26
ffffff8008a8ba70:      	mov	w1, #0x4048     // =16456
ffffff8008a8ba74:      	mov	w2, #0x3        // =3
ffffff8008a8ba78:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8ba7c:      	tst	w0, #0xff
ffffff8008a8ba80:      	b.eq	0xffffff8008a8c1d0 <gup_update_proc+0x10c8>
ffffff8008a8ba84:      	mov	x0, x26
ffffff8008a8ba88:      	mov	w1, #0x4180     // =16768
ffffff8008a8ba8c:      	mov	w2, #0xc        // =12
ffffff8008a8ba90:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8ba94:      	tst	w0, #0xff
ffffff8008a8ba98:      	b.eq	0xffffff8008a8c1dc <gup_update_proc+0x10d4>
ffffff8008a8ba9c:      	mov	x0, x26
ffffff8008a8baa0:      	mov	w1, #0x4218     // =16920
ffffff8008a8baa4:      	mov	w2, wzr
ffffff8008a8baa8:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8baac:      	tst	w0, #0xff
ffffff8008a8bab0:      	b.eq	0xffffff8008a8c1e8 <gup_update_proc+0x10e0>
ffffff8008a8bab4:      	mov	x0, x26
ffffff8008a8bab8:      	mov	w1, #0x4180     // =16768
ffffff8008a8babc:      	mov	w2, #0x4        // =4
ffffff8008a8bac0:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8bac4:      	tst	w0, #0xff
ffffff8008a8bac8:      	b.eq	0xffffff8008a8c1f4 <gup_update_proc+0x10ec>
ffffff8008a8bacc:      	mov	w0, #0x1        // =1
ffffff8008a8bad0:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8bad4:      	mov	x0, x26
ffffff8008a8bad8:      	mov	x1, x27
ffffff8008a8badc:      	mov	w2, #0x9000     // =36864
ffffff8008a8bae0:      	mov	w3, #0x1000     // =4096
ffffff8008a8bae4:      	bl	0xffffff8008a8cb58 <gup_burn_proc>
ffffff8008a8bae8:      	tst	w0, #0xff
ffffff8008a8baec:      	b.eq	0xffffff8008a8c200 <gup_update_proc+0x10f8>
ffffff8008a8baf0:      	mov	x0, x26
ffffff8008a8baf4:      	mov	w1, #0x5094     // =20628
ffffff8008a8baf8:      	mov	w2, #0x5        // =5
ffffff8008a8bafc:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8bb00:      	tst	w0, #0xff
ffffff8008a8bb04:      	b.eq	0xffffff8008a8c20c <gup_update_proc+0x1104>
ffffff8008a8bb08:      	add	x2, sp, #0x3c
ffffff8008a8bb0c:      	mov	x0, x26
ffffff8008a8bb10:      	mov	w1, #0x5094     // =20628
ffffff8008a8bb14:      	mov	w3, #0x1        // =1
ffffff8008a8bb18:      	bl	0xffffff8008a8b008 <gup_get_ic_msg>
ffffff8008a8bb1c:      	tst	w0, #0xff
ffffff8008a8bb20:      	b.eq	0xffffff8008a8c218 <gup_update_proc+0x1110>
ffffff8008a8bb24:      	mov	w0, #0xa        // =10
ffffff8008a8bb28:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8bb2c:      	ldrb	w8, [sp, #0x3e]
ffffff8008a8bb30:      	cbnz	w8, 0xffffff8008a8bb08 <gup_update_proc+0xa00>
ffffff8008a8bb34:      	mov	w21, wzr
ffffff8008a8bb38:      	mov	w8, #0x9000     // =36864
ffffff8008a8bb3c:      	str	w8, [sp, #0x8]
ffffff8008a8bb40:      	mov	w8, #0x1000     // =4096
ffffff8008a8bb44:      	mov	w9, #0x100      // =256
ffffff8008a8bb48:      	sub	w8, w8, w21, uxth
ffffff8008a8bb4c:      	ldr	w1, [sp, #0x8]
ffffff8008a8bb50:      	cmp	w8, #0x100
ffffff8008a8bb54:      	add	x2, sp, #0x4c
ffffff8008a8bb58:      	csel	w3, w8, w9, lt
ffffff8008a8bb5c:      	mov	x0, x26
ffffff8008a8bb60:      	mov	w22, w3
ffffff8008a8bb64:      	bl	0xffffff8008a8b008 <gup_get_ic_msg>
ffffff8008a8bb68:      	tst	w0, #0xff
ffffff8008a8bb6c:      	b.eq	0xffffff8008a8c224 <gup_update_proc+0x111c>
ffffff8008a8bb70:      	ldr	x0, [sp, #0x10]
ffffff8008a8bb74:      	add	x1, x27, w21, uxth
ffffff8008a8bb78:      	mov	w2, w22
ffffff8008a8bb7c:      	bl	0xffffff80091d4824 <memcmp>
ffffff8008a8bb80:      	cbnz	w0, 0xffffff8008a8c230 <gup_update_proc+0x1128>
ffffff8008a8bb84:      	ldr	w9, [sp, #0x8]
ffffff8008a8bb88:      	add	w21, w21, w22
ffffff8008a8bb8c:      	and	w8, w21, #0xffff
ffffff8008a8bb90:      	cmp	w8, #0x1, lsl #12 // =0x1000
ffffff8008a8bb94:      	add	w9, w9, w22
ffffff8008a8bb98:      	str	w9, [sp, #0x8]
ffffff8008a8bb9c:      	b.lo	0xffffff8008a8bb40 <gup_update_proc+0xa38>
ffffff8008a8bba0:      	ldr	w8, [x23, #0x34]
ffffff8008a8bba4:      	mov	x0, x27
ffffff8008a8bba8:      	add	w8, w8, #0x1, lsl #12 // =0x1000
ffffff8008a8bbac:      	str	w8, [x23, #0x34]
ffffff8008a8bbb0:      	bl	0xffffff8008262de8 <kfree>
ffffff8008a8bbb4:      	ldr	x26, [x19, #0xf40]
ffffff8008a8bbb8:      	mov	w21, wzr
ffffff8008a8bbbc:      	mov	w22, #0xff      // =255
ffffff8008a8bbc0:      	mov	w8, #0x28       // =40
ffffff8008a8bbc4:      	strh	w8, [x28, #0xf8c]
ffffff8008a8bbc8:      	and	w8, w21, #0xff
ffffff8008a8bbcc:      	cmp	w8, #0x5
ffffff8008a8bbd0:      	b.eq	0xffffff8008a8c248 <gup_update_proc+0x1140>
ffffff8008a8bbd4:      	adrp	x8, 0xffffff8009add000 <iw_priv_type_size+0xc73>
ffffff8008a8bbd8:      	mov	w1, w20
ffffff8008a8bbdc:      	add	x8, x8, #0x5f0
ffffff8008a8bbe0:      	mov	w2, #0x800      // =2048
ffffff8008a8bbe4:      	add	w21, w21, #0x1
ffffff8008a8bbe8:      	ldr	x0, [x8, #0x58]
ffffff8008a8bbec:      	bl	0xffffff8008260708 <kmem_cache_alloc_trace>
ffffff8008a8bbf0:      	add	w22, w22, #0x1
ffffff8008a8bbf4:      	cbz	x0, 0xffffff8008a8bbc8 <gup_update_proc+0xac0>
ffffff8008a8bbf8:      	mov	x27, x0
ffffff8008a8bbfc:      	and	w8, w22, #0xff
ffffff8008a8bc00:      	cmp	w8, #0x4
ffffff8008a8bc04:      	b.hs	0xffffff8008a8c24c <gup_update_proc+0x1144>
ffffff8008a8bc08:      	ldr	x0, [x23, #0x8]
ffffff8008a8bc0c:      	cbz	x0, 0xffffff8008a8c26c <gup_update_proc+0x1164>
ffffff8008a8bc10:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8bc14:      	cmn	x0, #0x1, lsl #12 // =0x1000
ffffff8008a8bc18:      	add	x1, x1, #0xaca
ffffff8008a8bc1c:      	b.hi	0xffffff8008a8c280 <gup_update_proc+0x1178>
ffffff8008a8bc20:      	mov	x3, x0
ffffff8008a8bc24:      	ldr	x8, [x0, #0x28]
ffffff8008a8bc28:      	mov	w9, #0x900e     // =36878
ffffff8008a8bc2c:      	mov	x1, x27
ffffff8008a8bc30:      	mov	w2, #0x800      // =2048
ffffff8008a8bc34:      	str	x9, [x3, #0x68]!
ffffff8008a8bc38:      	ldr	x8, [x8, #0x10]
ffffff8008a8bc3c:      	blr	x8
ffffff8008a8bc40:      	tbnz	w0, #0x1f, 0xffffff8008a8c278 <gup_update_proc+0x1170>
ffffff8008a8bc44:      	mov	x0, x26
ffffff8008a8bc48:      	mov	w1, #0x4180     // =16768
ffffff8008a8bc4c:      	mov	w2, #0xc        // =12
ffffff8008a8bc50:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8bc54:      	tst	w0, #0xff
ffffff8008a8bc58:      	b.eq	0xffffff8008a8c294 <gup_update_proc+0x118c>
ffffff8008a8bc5c:      	mov	x0, x26
ffffff8008a8bc60:      	mov	w1, #0x4218     // =16920
ffffff8008a8bc64:      	mov	w2, wzr
ffffff8008a8bc68:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8bc6c:      	tst	w0, #0xff
ffffff8008a8bc70:      	b.eq	0xffffff8008a8c2a0 <gup_update_proc+0x1198>
ffffff8008a8bc74:      	mov	x0, x26
ffffff8008a8bc78:      	mov	w1, #0x4180     // =16768
ffffff8008a8bc7c:      	mov	w2, #0x4        // =4
ffffff8008a8bc80:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8bc84:      	tst	w0, #0xff
ffffff8008a8bc88:      	b.eq	0xffffff8008a8c2ac <gup_update_proc+0x11a4>
ffffff8008a8bc8c:      	mov	w0, #0x1        // =1
ffffff8008a8bc90:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8bc94:      	mov	x0, x26
ffffff8008a8bc98:      	mov	w1, #0x4048     // =16456
ffffff8008a8bc9c:      	mov	w2, #0x3        // =3
ffffff8008a8bca0:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8bca4:      	tst	w0, #0xff
ffffff8008a8bca8:      	b.eq	0xffffff8008a8c2b8 <gup_update_proc+0x11b0>
ffffff8008a8bcac:      	mov	x0, x26
ffffff8008a8bcb0:      	mov	x1, x27
ffffff8008a8bcb4:      	mov	w2, #0x9000     // =36864
ffffff8008a8bcb8:      	mov	w3, #0x800      // =2048
ffffff8008a8bcbc:      	bl	0xffffff8008a8cb58 <gup_burn_proc>
ffffff8008a8bcc0:      	tst	w0, #0xff
ffffff8008a8bcc4:      	b.eq	0xffffff8008a8c2c4 <gup_update_proc+0x11bc>
ffffff8008a8bcc8:      	mov	x0, x26
ffffff8008a8bccc:      	mov	w1, #0x5094     // =20628
ffffff8008a8bcd0:      	mov	w2, #0x6        // =6
ffffff8008a8bcd4:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8bcd8:      	tst	w0, #0xff
ffffff8008a8bcdc:      	b.eq	0xffffff8008a8c2d0 <gup_update_proc+0x11c8>
ffffff8008a8bce0:      	add	x2, sp, #0x3c
ffffff8008a8bce4:      	mov	x0, x26
ffffff8008a8bce8:      	mov	w1, #0x5094     // =20628
ffffff8008a8bcec:      	mov	w3, #0x1        // =1
ffffff8008a8bcf0:      	bl	0xffffff8008a8b008 <gup_get_ic_msg>
ffffff8008a8bcf4:      	tst	w0, #0xff
ffffff8008a8bcf8:      	b.eq	0xffffff8008a8c2dc <gup_update_proc+0x11d4>
ffffff8008a8bcfc:      	mov	w0, #0xa        // =10
ffffff8008a8bd00:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8bd04:      	ldrb	w8, [sp, #0x3e]
ffffff8008a8bd08:      	cbnz	w8, 0xffffff8008a8bce0 <gup_update_proc+0xbd8>
ffffff8008a8bd0c:      	mov	w21, wzr
ffffff8008a8bd10:      	mov	w8, #0x9000     // =36864
ffffff8008a8bd14:      	str	w8, [sp, #0x8]
ffffff8008a8bd18:      	mov	w8, #0x800      // =2048
ffffff8008a8bd1c:      	mov	w9, #0x100      // =256
ffffff8008a8bd20:      	sub	w8, w8, w21, uxth
ffffff8008a8bd24:      	ldr	w1, [sp, #0x8]
ffffff8008a8bd28:      	cmp	w8, #0x100
ffffff8008a8bd2c:      	add	x2, sp, #0x4c
ffffff8008a8bd30:      	csel	w3, w8, w9, lt
ffffff8008a8bd34:      	mov	x0, x26
ffffff8008a8bd38:      	mov	w22, w3
ffffff8008a8bd3c:      	bl	0xffffff8008a8b008 <gup_get_ic_msg>
ffffff8008a8bd40:      	tst	w0, #0xff
ffffff8008a8bd44:      	b.eq	0xffffff8008a8c2e8 <gup_update_proc+0x11e0>
ffffff8008a8bd48:      	ldr	x0, [sp, #0x10]
ffffff8008a8bd4c:      	add	x1, x27, w21, uxth
ffffff8008a8bd50:      	mov	w2, w22
ffffff8008a8bd54:      	bl	0xffffff80091d4824 <memcmp>
ffffff8008a8bd58:      	cbnz	w0, 0xffffff8008a8c2f4 <gup_update_proc+0x11ec>
ffffff8008a8bd5c:      	ldr	w9, [sp, #0x8]
ffffff8008a8bd60:      	add	w21, w21, w22
ffffff8008a8bd64:      	and	w8, w21, #0xffff
ffffff8008a8bd68:      	cmp	w8, #0x800
ffffff8008a8bd6c:      	add	w9, w9, w22
ffffff8008a8bd70:      	str	w9, [sp, #0x8]
ffffff8008a8bd74:      	b.lo	0xffffff8008a8bd18 <gup_update_proc+0xc10>
ffffff8008a8bd78:      	ldr	w8, [x23, #0x34]
ffffff8008a8bd7c:      	mov	x0, x27
ffffff8008a8bd80:      	add	w8, w8, #0x800
ffffff8008a8bd84:      	str	w8, [x23, #0x34]
ffffff8008a8bd88:      	bl	0xffffff8008262de8 <kfree>
ffffff8008a8bd8c:      	ldr	x10, [x19, #0xf40]
ffffff8008a8bd90:      	ldp	w9, w8, [x23, #0x30]
ffffff8008a8bd94:      	str	x10, [sp, #0x8]
ffffff8008a8bd98:      	mov	w10, #0x32      // =50
ffffff8008a8bd9c:      	cmp	w8, w9
ffffff8008a8bda0:      	strh	w10, [x28, #0xf8c]
ffffff8008a8bda4:      	b.hs	0xffffff8008a8bf78 <gup_update_proc+0xe70>
ffffff8008a8bda8:      	mov	w21, wzr
ffffff8008a8bdac:      	mov	w26, #0xff      // =255
ffffff8008a8bdb0:      	and	w8, w21, #0xff
ffffff8008a8bdb4:      	cmp	w8, #0x5
ffffff8008a8bdb8:      	b.eq	0xffffff8008a8c30c <gup_update_proc+0x1204>
ffffff8008a8bdbc:      	adrp	x8, 0xffffff8009add000 <iw_priv_type_size+0xc73>
ffffff8008a8bdc0:      	mov	w1, w20
ffffff8008a8bdc4:      	add	x8, x8, #0x5f0
ffffff8008a8bdc8:      	mov	w2, #0x800      // =2048
ffffff8008a8bdcc:      	add	w21, w21, #0x1
ffffff8008a8bdd0:      	ldr	x0, [x8, #0x58]
ffffff8008a8bdd4:      	bl	0xffffff8008260708 <kmem_cache_alloc_trace>
ffffff8008a8bdd8:      	add	w26, w26, #0x1
ffffff8008a8bddc:      	cbz	x0, 0xffffff8008a8bdb0 <gup_update_proc+0xca8>
ffffff8008a8bde0:      	mov	x22, x0
ffffff8008a8bde4:      	and	w8, w26, #0xff
ffffff8008a8bde8:      	cmp	w8, #0x4
ffffff8008a8bdec:      	b.hs	0xffffff8008a8c310 <gup_update_proc+0x1208>
ffffff8008a8bdf0:      	ldr	x0, [x23, #0x8]
ffffff8008a8bdf4:      	cbz	x0, 0xffffff8008a8c734 <gup_update_proc+0x162c>
ffffff8008a8bdf8:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8bdfc:      	cmn	x0, #0x1, lsl #12 // =0x1000
ffffff8008a8be00:      	add	x1, x1, #0xaca
ffffff8008a8be04:      	b.hi	0xffffff8008a8c748 <gup_update_proc+0x1640>
ffffff8008a8be08:      	ldr	w8, [x23, #0x34]
ffffff8008a8be0c:      	mov	x3, x0
ffffff8008a8be10:      	ldr	x9, [x0, #0x28]
ffffff8008a8be14:      	mov	x1, x22
ffffff8008a8be18:      	mov	w2, #0x800      // =2048
ffffff8008a8be1c:      	sub	w8, w8, #0xff2
ffffff8008a8be20:      	str	x8, [x3, #0x68]!
ffffff8008a8be24:      	ldr	x8, [x9, #0x10]
ffffff8008a8be28:      	blr	x8
ffffff8008a8be2c:      	tbnz	w0, #0x1f, 0xffffff8008a8c740 <gup_update_proc+0x1638>
ffffff8008a8be30:      	ldr	x0, [sp, #0x8]
ffffff8008a8be34:      	mov	w1, #0x4180     // =16768
ffffff8008a8be38:      	mov	w2, #0xc        // =12
ffffff8008a8be3c:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8be40:      	tst	w0, #0xff
ffffff8008a8be44:      	b.eq	0xffffff8008a8c768 <gup_update_proc+0x1660>
ffffff8008a8be48:      	ldr	x0, [sp, #0x8]
ffffff8008a8be4c:      	mov	w1, #0x4218     // =16920
ffffff8008a8be50:      	mov	w2, wzr
ffffff8008a8be54:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8be58:      	tst	w0, #0xff
ffffff8008a8be5c:      	b.eq	0xffffff8008a8c7a4 <gup_update_proc+0x169c>
ffffff8008a8be60:      	ldr	x0, [sp, #0x8]
ffffff8008a8be64:      	mov	w1, #0x4180     // =16768
ffffff8008a8be68:      	mov	w2, #0x4        // =4
ffffff8008a8be6c:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8be70:      	tst	w0, #0xff
ffffff8008a8be74:      	b.eq	0xffffff8008a8c834 <gup_update_proc+0x172c>
ffffff8008a8be78:      	mov	w0, #0x1        // =1
ffffff8008a8be7c:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8be80:      	ldr	x0, [sp, #0x8]
ffffff8008a8be84:      	mov	w1, #0x4048     // =16456
ffffff8008a8be88:      	mov	w2, #0x3        // =3
ffffff8008a8be8c:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8be90:      	tst	w0, #0xff
ffffff8008a8be94:      	b.eq	0xffffff8008a8c858 <gup_update_proc+0x1750>
ffffff8008a8be98:      	ldr	x0, [sp, #0x8]
ffffff8008a8be9c:      	mov	x1, x22
ffffff8008a8bea0:      	mov	w2, #0x9000     // =36864
ffffff8008a8bea4:      	mov	w3, #0x800      // =2048
ffffff8008a8bea8:      	bl	0xffffff8008a8cb58 <gup_burn_proc>
ffffff8008a8beac:      	tst	w0, #0xff
ffffff8008a8beb0:      	b.eq	0xffffff8008a8c898 <gup_update_proc+0x1790>
ffffff8008a8beb4:      	ldr	x0, [sp, #0x8]
ffffff8008a8beb8:      	mov	w1, #0x5094     // =20628
ffffff8008a8bebc:      	mov	w2, #0x7        // =7
ffffff8008a8bec0:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8bec4:      	tst	w0, #0xff
ffffff8008a8bec8:      	b.eq	0xffffff8008a8c8c8 <gup_update_proc+0x17c0>
ffffff8008a8becc:      	ldr	x0, [sp, #0x8]
ffffff8008a8bed0:      	add	x2, sp, #0x3c
ffffff8008a8bed4:      	mov	w1, #0x5094     // =20628
ffffff8008a8bed8:      	mov	w3, #0x1        // =1
ffffff8008a8bedc:      	bl	0xffffff8008a8b008 <gup_get_ic_msg>
ffffff8008a8bee0:      	tst	w0, #0xff
ffffff8008a8bee4:      	b.eq	0xffffff8008a8c8d4 <gup_update_proc+0x17cc>
ffffff8008a8bee8:      	mov	w0, #0xa        // =10
ffffff8008a8beec:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8bef0:      	ldrb	w8, [sp, #0x3e]
ffffff8008a8bef4:      	cbnz	w8, 0xffffff8008a8becc <gup_update_proc+0xdc4>
ffffff8008a8bef8:      	mov	w26, wzr
ffffff8008a8befc:      	mov	w21, #0x9000    // =36864
ffffff8008a8bf00:      	mov	w8, #0x800      // =2048
ffffff8008a8bf04:      	mov	w9, #0x100      // =256
ffffff8008a8bf08:      	sub	w8, w8, w26, uxth
ffffff8008a8bf0c:      	ldr	x0, [sp, #0x8]
ffffff8008a8bf10:      	cmp	w8, #0x100
ffffff8008a8bf14:      	add	x2, sp, #0x4c
ffffff8008a8bf18:      	csel	w27, w8, w9, lt
ffffff8008a8bf1c:      	mov	w1, w21
ffffff8008a8bf20:      	mov	w3, w27
ffffff8008a8bf24:      	bl	0xffffff8008a8b008 <gup_get_ic_msg>
ffffff8008a8bf28:      	tst	w0, #0xff
ffffff8008a8bf2c:      	b.eq	0xffffff8008a8c908 <gup_update_proc+0x1800>
ffffff8008a8bf30:      	ldr	x0, [sp, #0x10]
ffffff8008a8bf34:      	add	x1, x22, w26, uxth
ffffff8008a8bf38:      	mov	w2, w27
ffffff8008a8bf3c:      	bl	0xffffff80091d4824 <memcmp>
ffffff8008a8bf40:      	cbnz	w0, 0xffffff8008a8c914 <gup_update_proc+0x180c>
ffffff8008a8bf44:      	add	w26, w26, w27
ffffff8008a8bf48:      	add	w21, w21, w27
ffffff8008a8bf4c:      	and	w8, w26, #0xffff
ffffff8008a8bf50:      	cmp	w8, #0x800
ffffff8008a8bf54:      	b.lo	0xffffff8008a8bf00 <gup_update_proc+0xdf8>
ffffff8008a8bf58:      	ldr	w8, [x23, #0x34]
ffffff8008a8bf5c:      	mov	x0, x22
ffffff8008a8bf60:      	add	w8, w8, #0x800
ffffff8008a8bf64:      	str	w8, [x23, #0x34]
ffffff8008a8bf68:      	bl	0xffffff8008262de8 <kfree>
ffffff8008a8bf6c:      	ldr	x8, [x19, #0xf40]
ffffff8008a8bf70:      	str	x8, [sp, #0x8]
ffffff8008a8bf74:      	ldp	w9, w8, [x23, #0x30]
ffffff8008a8bf78:      	mov	w10, #0x3c      // =60
ffffff8008a8bf7c:      	cmp	w8, w9
ffffff8008a8bf80:      	strh	w10, [x28, #0xf8c]
ffffff8008a8bf84:      	b.hs	0xffffff8008a8c418 <gup_update_proc+0x1310>
ffffff8008a8bf88:      	mov	w21, wzr
ffffff8008a8bf8c:      	mov	w22, #0xff      // =255
ffffff8008a8bf90:      	and	w8, w21, #0xff
ffffff8008a8bf94:      	cmp	w8, #0x5
ffffff8008a8bf98:      	b.eq	0xffffff8008a8c330 <gup_update_proc+0x1228>
ffffff8008a8bf9c:      	adrp	x8, 0xffffff8009add000 <iw_priv_type_size+0xc73>
ffffff8008a8bfa0:      	mov	w1, w20
ffffff8008a8bfa4:      	add	x8, x8, #0x5f0
ffffff8008a8bfa8:      	mov	w2, #0x2000     // =8192
ffffff8008a8bfac:      	add	w21, w21, #0x1
ffffff8008a8bfb0:      	ldr	x0, [x8, #0x68]
ffffff8008a8bfb4:      	bl	0xffffff8008260708 <kmem_cache_alloc_trace>
ffffff8008a8bfb8:      	add	w22, w22, #0x1
ffffff8008a8bfbc:      	cbz	x0, 0xffffff8008a8bf90 <gup_update_proc+0xe88>
ffffff8008a8bfc0:      	mov	x26, x0
ffffff8008a8bfc4:      	and	w8, w22, #0xff
ffffff8008a8bfc8:      	cmp	w8, #0x3
ffffff8008a8bfcc:      	b.ls	0xffffff8008a8c340 <gup_update_proc+0x1238>
ffffff8008a8bfd0:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8bfd4:      	add	x0, x0, #0x758
ffffff8008a8bfd8:      	b	0xffffff8008a8c78c <gup_update_proc+0x1684>
ffffff8008a8bfdc:      	mov	x26, xzr
ffffff8008a8bfe0:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8bfe4:      	add	x0, x0, #0x87c
ffffff8008a8bfe8:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8bfec:      	mov	x0, x26
ffffff8008a8bff0:      	bl	0xffffff8008262de8 <kfree>
ffffff8008a8bff4:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8bff8:      	add	x0, x0, #0x315
ffffff8008a8bffc:      	ldr	w21, [sp, #0x20]
ffffff8008a8c000:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8c004:      	add	w21, w21, #0x1
ffffff8008a8c008:      	and	w8, w21, #0xff
ffffff8008a8c00c:      	cmp	w8, #0x6
ffffff8008a8c010:      	b.ne	0xffffff8008a8b698 <gup_update_proc+0x590>
ffffff8008a8c014:      	b	0xffffff8008a8c994 <gup_update_proc+0x188c>
ffffff8008a8c018:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c01c:      	add	x1, x1, #0xaca
ffffff8008a8c020:      	b	0xffffff8008a8c02c <gup_update_proc+0xf24>
ffffff8008a8c024:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c028:      	add	x1, x1, #0xb0b
ffffff8008a8c02c:      	mov	x0, x1
ffffff8008a8c030:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8c034:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c038:      	add	x0, x0, #0x8b3
ffffff8008a8c03c:      	b	0xffffff8008a8bfe8 <gup_update_proc+0xee0>
ffffff8008a8c040:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c044:      	add	x0, x0, #0x8ee
ffffff8008a8c048:      	b	0xffffff8008a8bfe8 <gup_update_proc+0xee0>
ffffff8008a8c04c:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c050:      	add	x0, x0, #0x91f
ffffff8008a8c054:      	b	0xffffff8008a8bfe8 <gup_update_proc+0xee0>
ffffff8008a8c058:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c05c:      	add	x0, x0, #0x957
ffffff8008a8c060:      	b	0xffffff8008a8bfe8 <gup_update_proc+0xee0>
ffffff8008a8c064:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c068:      	add	x0, x0, #0x98c
ffffff8008a8c06c:      	b	0xffffff8008a8bfe8 <gup_update_proc+0xee0>
ffffff8008a8c070:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c074:      	add	x0, x0, #0x9c4
ffffff8008a8c078:      	b	0xffffff8008a8bfe8 <gup_update_proc+0xee0>
ffffff8008a8c07c:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c080:      	add	x0, x0, #0x9f9
ffffff8008a8c084:      	b	0xffffff8008a8bfe8 <gup_update_proc+0xee0>
ffffff8008a8c088:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c08c:      	add	x0, x0, #0xa2b
ffffff8008a8c090:      	b	0xffffff8008a8bfe8 <gup_update_proc+0xee0>
ffffff8008a8c094:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c098:      	add	x0, x0, #0xa66
ffffff8008a8c09c:      	b	0xffffff8008a8bfe8 <gup_update_proc+0xee0>
ffffff8008a8c0a0:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c0a4:      	add	x0, x0, #0xa98
ffffff8008a8c0a8:      	b	0xffffff8008a8bfe8 <gup_update_proc+0xee0>
ffffff8008a8c0ac:      	mov	x26, xzr
ffffff8008a8c0b0:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c0b4:      	add	x0, x0, #0xbf3
ffffff8008a8c0b8:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8c0bc:      	mov	x0, x26
ffffff8008a8c0c0:      	bl	0xffffff8008262de8 <kfree>
ffffff8008a8c0c4:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c0c8:      	add	x0, x0, #0x346
ffffff8008a8c0cc:      	b	0xffffff8008a8bffc <gup_update_proc+0xef4>
ffffff8008a8c0d0:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c0d4:      	add	x0, x0, #0xc2a
ffffff8008a8c0d8:      	b	0xffffff8008a8c0b8 <gup_update_proc+0xfb0>
ffffff8008a8c0dc:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c0e0:      	add	x0, x0, #0xc62
ffffff8008a8c0e4:      	b	0xffffff8008a8c0b8 <gup_update_proc+0xfb0>
ffffff8008a8c0e8:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c0ec:      	add	x1, x1, #0xaca
ffffff8008a8c0f0:      	b	0xffffff8008a8c0fc <gup_update_proc+0xff4>
ffffff8008a8c0f4:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c0f8:      	add	x1, x1, #0xb0b
ffffff8008a8c0fc:      	mov	x0, x1
ffffff8008a8c100:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8c104:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c108:      	add	x0, x0, #0xca4
ffffff8008a8c10c:      	b	0xffffff8008a8c0b8 <gup_update_proc+0xfb0>
ffffff8008a8c110:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c114:      	add	x0, x0, #0xce6
ffffff8008a8c118:      	b	0xffffff8008a8c0b8 <gup_update_proc+0xfb0>
ffffff8008a8c11c:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c120:      	add	x1, x1, #0xaca
ffffff8008a8c124:      	b	0xffffff8008a8c130 <gup_update_proc+0x1028>
ffffff8008a8c128:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c12c:      	add	x1, x1, #0xb0b
ffffff8008a8c130:      	mov	x0, x1
ffffff8008a8c134:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8c138:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c13c:      	add	x0, x0, #0xd28
ffffff8008a8c140:      	b	0xffffff8008a8c0b8 <gup_update_proc+0xfb0>
ffffff8008a8c144:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c148:      	add	x0, x0, #0xd6a
ffffff8008a8c14c:      	b	0xffffff8008a8c0b8 <gup_update_proc+0xfb0>
ffffff8008a8c150:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c154:      	add	x1, x1, #0xaca
ffffff8008a8c158:      	b	0xffffff8008a8c164 <gup_update_proc+0x105c>
ffffff8008a8c15c:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c160:      	add	x1, x1, #0xb0b
ffffff8008a8c164:      	mov	x0, x1
ffffff8008a8c168:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8c16c:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c170:      	add	x0, x0, #0xdac
ffffff8008a8c174:      	b	0xffffff8008a8c0b8 <gup_update_proc+0xfb0>
ffffff8008a8c178:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c17c:      	add	x0, x0, #0xdee
ffffff8008a8c180:      	b	0xffffff8008a8c0b8 <gup_update_proc+0xfb0>
ffffff8008a8c184:      	mov	x27, xzr
ffffff8008a8c188:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c18c:      	add	x0, x0, #0xd1
ffffff8008a8c190:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8c194:      	mov	x0, x27
ffffff8008a8c198:      	bl	0xffffff8008262de8 <kfree>
ffffff8008a8c19c:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c1a0:      	add	x0, x0, #0x37d
ffffff8008a8c1a4:      	b	0xffffff8008a8bffc <gup_update_proc+0xef4>
ffffff8008a8c1a8:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c1ac:      	add	x1, x1, #0xaca
ffffff8008a8c1b0:      	b	0xffffff8008a8c1bc <gup_update_proc+0x10b4>
ffffff8008a8c1b4:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c1b8:      	add	x1, x1, #0xb0b
ffffff8008a8c1bc:      	mov	x0, x1
ffffff8008a8c1c0:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8c1c4:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c1c8:      	add	x0, x0, #0x107
ffffff8008a8c1cc:      	b	0xffffff8008a8c190 <gup_update_proc+0x1088>
ffffff8008a8c1d0:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c1d4:      	add	x0, x0, #0x13d
ffffff8008a8c1d8:      	b	0xffffff8008a8c190 <gup_update_proc+0x1088>
ffffff8008a8c1dc:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c1e0:      	add	x0, x0, #0x16e
ffffff8008a8c1e4:      	b	0xffffff8008a8c190 <gup_update_proc+0x1088>
ffffff8008a8c1e8:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c1ec:      	add	x0, x0, #0x1a2
ffffff8008a8c1f0:      	b	0xffffff8008a8c190 <gup_update_proc+0x1088>
ffffff8008a8c1f4:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c1f8:      	add	x0, x0, #0x1d3
ffffff8008a8c1fc:      	b	0xffffff8008a8c190 <gup_update_proc+0x1088>
ffffff8008a8c200:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c204:      	add	x0, x0, #0x20a
ffffff8008a8c208:      	b	0xffffff8008a8c190 <gup_update_proc+0x1088>
ffffff8008a8c20c:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c210:      	add	x0, x0, #0x23e
ffffff8008a8c214:      	b	0xffffff8008a8c190 <gup_update_proc+0x1088>
ffffff8008a8c218:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c21c:      	add	x0, x0, #0x270
ffffff8008a8c220:      	b	0xffffff8008a8c190 <gup_update_proc+0x1088>
ffffff8008a8c224:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c228:      	add	x0, x0, #0x77
ffffff8008a8c22c:      	b	0xffffff8008a8c238 <gup_update_proc+0x1130>
ffffff8008a8c230:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c234:      	add	x0, x0, #0x9e
ffffff8008a8c238:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8c23c:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c240:      	add	x0, x0, #0x2a2
ffffff8008a8c244:      	b	0xffffff8008a8c190 <gup_update_proc+0x1088>
ffffff8008a8c248:      	mov	x27, xzr
ffffff8008a8c24c:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c250:      	add	x0, x0, #0x2e3
ffffff8008a8c254:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8c258:      	mov	x0, x27
ffffff8008a8c25c:      	bl	0xffffff8008262de8 <kfree>
ffffff8008a8c260:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c264:      	add	x0, x0, #0x3b3
ffffff8008a8c268:      	b	0xffffff8008a8bffc <gup_update_proc+0xef4>
ffffff8008a8c26c:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c270:      	add	x1, x1, #0xaca
ffffff8008a8c274:      	b	0xffffff8008a8c280 <gup_update_proc+0x1178>
ffffff8008a8c278:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c27c:      	add	x1, x1, #0xb0b
ffffff8008a8c280:      	mov	x0, x1
ffffff8008a8c284:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8c288:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c28c:      	add	x0, x0, #0x31a
ffffff8008a8c290:      	b	0xffffff8008a8c254 <gup_update_proc+0x114c>
ffffff8008a8c294:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c298:      	add	x0, x0, #0x356
ffffff8008a8c29c:      	b	0xffffff8008a8c254 <gup_update_proc+0x114c>
ffffff8008a8c2a0:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c2a4:      	add	x0, x0, #0x38b
ffffff8008a8c2a8:      	b	0xffffff8008a8c254 <gup_update_proc+0x114c>
ffffff8008a8c2ac:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c2b0:      	add	x0, x0, #0x3bd
ffffff8008a8c2b4:      	b	0xffffff8008a8c254 <gup_update_proc+0x114c>
ffffff8008a8c2b8:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c2bc:      	add	x0, x0, #0x3f5
ffffff8008a8c2c0:      	b	0xffffff8008a8c254 <gup_update_proc+0x114c>
ffffff8008a8c2c4:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c2c8:      	add	x0, x0, #0x427
ffffff8008a8c2cc:      	b	0xffffff8008a8c254 <gup_update_proc+0x114c>
ffffff8008a8c2d0:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c2d4:      	add	x0, x0, #0x459
ffffff8008a8c2d8:      	b	0xffffff8008a8c254 <gup_update_proc+0x114c>
ffffff8008a8c2dc:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c2e0:      	add	x0, x0, #0x48c
ffffff8008a8c2e4:      	b	0xffffff8008a8c254 <gup_update_proc+0x114c>
ffffff8008a8c2e8:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c2ec:      	add	x0, x0, #0x77
ffffff8008a8c2f0:      	b	0xffffff8008a8c2fc <gup_update_proc+0x11f4>
ffffff8008a8c2f4:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c2f8:      	add	x0, x0, #0x9e
ffffff8008a8c2fc:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8c300:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c304:      	add	x0, x0, #0x4bf
ffffff8008a8c308:      	b	0xffffff8008a8c254 <gup_update_proc+0x114c>
ffffff8008a8c30c:      	mov	x22, xzr
ffffff8008a8c310:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c314:      	add	x0, x0, #0x506
ffffff8008a8c318:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8c31c:      	mov	x0, x22
ffffff8008a8c320:      	bl	0xffffff8008262de8 <kfree>
ffffff8008a8c324:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c328:      	add	x0, x0, #0x3f0
ffffff8008a8c32c:      	b	0xffffff8008a8bffc <gup_update_proc+0xef4>
ffffff8008a8c330:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c334:      	mov	x26, xzr
ffffff8008a8c338:      	add	x0, x0, #0x758
ffffff8008a8c33c:      	b	0xffffff8008a8c78c <gup_update_proc+0x1684>
ffffff8008a8c340:      	ldr	x0, [x23, #0x8]
ffffff8008a8c344:      	cbz	x0, 0xffffff8008a8c75c <gup_update_proc+0x1654>
ffffff8008a8c348:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c34c:      	cmn	x0, #0x1, lsl #12 // =0x1000
ffffff8008a8c350:      	add	x1, x1, #0xaca
ffffff8008a8c354:      	b.hi	0xffffff8008a8c77c <gup_update_proc+0x1674>
ffffff8008a8c358:      	ldr	w27, [x23, #0x34]
ffffff8008a8c35c:      	mov	x3, x0
ffffff8008a8c360:      	ldr	x9, [x0, #0x28]
ffffff8008a8c364:      	mov	x1, x26
ffffff8008a8c368:      	mov	w2, #0x2000     // =8192
ffffff8008a8c36c:      	sub	w8, w27, #0xff2
ffffff8008a8c370:      	str	x8, [x3, #0x68]!
ffffff8008a8c374:      	ldr	x8, [x9, #0x10]
ffffff8008a8c378:      	blr	x8
ffffff8008a8c37c:      	tbnz	w0, #0x1f, 0xffffff8008a8c774 <gup_update_proc+0x166c>
ffffff8008a8c380:      	ldr	x0, [sp, #0x8]
ffffff8008a8c384:      	mov	x1, x26
ffffff8008a8c388:      	mov	w2, #0x2000     // =8192
ffffff8008a8c38c:      	mov	w3, #0x38       // =56
ffffff8008a8c390:      	bl	0xffffff8008a8d128 <gup_burn_fw_gwake_section>
ffffff8008a8c394:      	tst	w0, #0xff
ffffff8008a8c398:      	b.eq	0xffffff8008a8c7c8 <gup_update_proc+0x16c0>
ffffff8008a8c39c:      	ldr	x0, [x23, #0x8]
ffffff8008a8c3a0:      	cbz	x0, 0xffffff8008a8c864 <gup_update_proc+0x175c>
ffffff8008a8c3a4:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c3a8:      	cmn	x0, #0x1, lsl #12 // =0x1000
ffffff8008a8c3ac:      	add	x1, x1, #0xaca
ffffff8008a8c3b0:      	b.hi	0xffffff8008a8c884 <gup_update_proc+0x177c>
ffffff8008a8c3b4:      	mov	w8, #0x100e     // =4110
ffffff8008a8c3b8:      	mov	x3, x0
ffffff8008a8c3bc:      	add	w8, w27, w8
ffffff8008a8c3c0:      	ldr	x9, [x0, #0x28]
ffffff8008a8c3c4:      	mov	x1, x26
ffffff8008a8c3c8:      	mov	w2, #0x1000     // =4096
ffffff8008a8c3cc:      	str	x8, [x3, #0x68]!
ffffff8008a8c3d0:      	ldr	x8, [x9, #0x10]
ffffff8008a8c3d4:      	blr	x8
ffffff8008a8c3d8:      	tbnz	w0, #0x1f, 0xffffff8008a8c87c <gup_update_proc+0x1774>
ffffff8008a8c3dc:      	ldr	x0, [sp, #0x8]
ffffff8008a8c3e0:      	mov	x1, x26
ffffff8008a8c3e4:      	mov	w2, #0x1000     // =4096
ffffff8008a8c3e8:      	mov	w3, #0x39       // =57
ffffff8008a8c3ec:      	bl	0xffffff8008a8d128 <gup_burn_fw_gwake_section>
ffffff8008a8c3f0:      	tst	w0, #0xff
ffffff8008a8c3f4:      	b.eq	0xffffff8008a8c8bc <gup_update_proc+0x17b4>
ffffff8008a8c3f8:      	ldr	w8, [x23, #0x34]
ffffff8008a8c3fc:      	mov	x0, x26
ffffff8008a8c400:      	add	w8, w8, #0x3, lsl #12 // =0x3000
ffffff8008a8c404:      	str	w8, [x23, #0x34]
ffffff8008a8c408:      	bl	0xffffff8008262de8 <kfree>
ffffff8008a8c40c:      	ldr	x8, [x19, #0xf40]
ffffff8008a8c410:      	str	x8, [sp, #0x8]
ffffff8008a8c414:      	ldp	w9, w8, [x23, #0x30]
ffffff8008a8c418:      	cmp	w8, w9
ffffff8008a8c41c:      	mov	w9, #0x46       // =70
ffffff8008a8c420:      	strh	w9, [x28, #0xf8c]
ffffff8008a8c424:      	b.hs	0xffffff8008a8c61c <gup_update_proc+0x1514>
ffffff8008a8c428:      	mov	w21, wzr
ffffff8008a8c42c:      	add	w26, w8, #0xf, lsl #12 // =0xf000
ffffff8008a8c430:      	mov	w22, #0xff      // =255
ffffff8008a8c434:      	and	w8, w21, #0xff
ffffff8008a8c438:      	cmp	w8, #0x5
ffffff8008a8c43c:      	b.eq	0xffffff8008a8c480 <gup_update_proc+0x1378>
ffffff8008a8c440:      	adrp	x8, 0xffffff8009add000 <iw_priv_type_size+0xc73>
ffffff8008a8c444:      	mov	w1, w20
ffffff8008a8c448:      	add	x8, x8, #0x5f0
ffffff8008a8c44c:      	mov	w2, #0x2000     // =8192
ffffff8008a8c450:      	add	w21, w21, #0x1
ffffff8008a8c454:      	ldr	x0, [x8, #0x68]
ffffff8008a8c458:      	bl	0xffffff8008260708 <kmem_cache_alloc_trace>
ffffff8008a8c45c:      	add	w22, w22, #0x1
ffffff8008a8c460:      	cbz	x0, 0xffffff8008a8c434 <gup_update_proc+0x132c>
ffffff8008a8c464:      	mov	x27, x0
ffffff8008a8c468:      	and	w8, w22, #0xff
ffffff8008a8c46c:      	cmp	w8, #0x3
ffffff8008a8c470:      	b.ls	0xffffff8008a8c490 <gup_update_proc+0x1388>
ffffff8008a8c474:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c478:      	add	x0, x0, #0xa46
ffffff8008a8c47c:      	b	0xffffff8008a8c7ec <gup_update_proc+0x16e4>
ffffff8008a8c480:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c484:      	mov	x27, xzr
ffffff8008a8c488:      	add	x0, x0, #0xa46
ffffff8008a8c48c:      	b	0xffffff8008a8c7ec <gup_update_proc+0x16e4>
ffffff8008a8c490:      	ldr	x0, [x23, #0x8]
ffffff8008a8c494:      	cbz	x0, 0xffffff8008a8c7b0 <gup_update_proc+0x16a8>
ffffff8008a8c498:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c49c:      	cmn	x0, #0x1, lsl #12 // =0x1000
ffffff8008a8c4a0:      	add	x1, x1, #0xaca
ffffff8008a8c4a4:      	b.hi	0xffffff8008a8c7dc <gup_update_proc+0x16d4>
ffffff8008a8c4a8:      	and	w26, w26, #0xffff
ffffff8008a8c4ac:      	mov	x3, x0
ffffff8008a8c4b0:      	add	w8, w26, #0xe
ffffff8008a8c4b4:      	ldr	x9, [x0, #0x28]
ffffff8008a8c4b8:      	mov	x1, x27
ffffff8008a8c4bc:      	mov	w2, #0x2000     // =8192
ffffff8008a8c4c0:      	str	x8, [x3, #0x68]!
ffffff8008a8c4c4:      	ldr	x8, [x9, #0x10]
ffffff8008a8c4c8:      	blr	x8
ffffff8008a8c4cc:      	tbnz	w0, #0x1f, 0xffffff8008a8c7d4 <gup_update_proc+0x16cc>
ffffff8008a8c4d0:      	ldr	x0, [sp, #0x8]
ffffff8008a8c4d4:      	mov	x1, x27
ffffff8008a8c4d8:      	mov	w2, #0x2000     // =8192
ffffff8008a8c4dc:      	mov	w3, #0x3a       // =58
ffffff8008a8c4e0:      	bl	0xffffff8008a8d128 <gup_burn_fw_gwake_section>
ffffff8008a8c4e4:      	tst	w0, #0xff
ffffff8008a8c4e8:      	b.eq	0xffffff8008a8c84c <gup_update_proc+0x1744>
ffffff8008a8c4ec:      	ldr	x0, [x23, #0x8]
ffffff8008a8c4f0:      	cbz	x0, 0xffffff8008a8c8a4 <gup_update_proc+0x179c>
ffffff8008a8c4f4:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c4f8:      	cmn	x0, #0x1, lsl #12 // =0x1000
ffffff8008a8c4fc:      	add	x1, x1, #0xaca
ffffff8008a8c500:      	b.hi	0xffffff8008a8c8e8 <gup_update_proc+0x17e0>
ffffff8008a8c504:      	mov	w8, #0x200e     // =8206
ffffff8008a8c508:      	mov	x3, x0
ffffff8008a8c50c:      	add	w8, w26, w8
ffffff8008a8c510:      	ldr	x9, [x0, #0x28]
ffffff8008a8c514:      	mov	x1, x27
ffffff8008a8c518:      	mov	w2, #0x2000     // =8192
ffffff8008a8c51c:      	str	x8, [x3, #0x68]!
ffffff8008a8c520:      	ldr	x8, [x9, #0x10]
ffffff8008a8c524:      	blr	x8
ffffff8008a8c528:      	tbnz	w0, #0x1f, 0xffffff8008a8c8e0 <gup_update_proc+0x17d8>
ffffff8008a8c52c:      	ldr	x0, [sp, #0x8]
ffffff8008a8c530:      	mov	x1, x27
ffffff8008a8c534:      	mov	w2, #0x2000     // =8192
ffffff8008a8c538:      	mov	w3, #0x3b       // =59
ffffff8008a8c53c:      	bl	0xffffff8008a8d128 <gup_burn_fw_gwake_section>
ffffff8008a8c540:      	tst	w0, #0xff
ffffff8008a8c544:      	b.eq	0xffffff8008a8c8fc <gup_update_proc+0x17f4>
ffffff8008a8c548:      	ldr	x0, [x23, #0x8]
ffffff8008a8c54c:      	cbz	x0, 0xffffff8008a8c92c <gup_update_proc+0x1824>
ffffff8008a8c550:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c554:      	cmn	x0, #0x1, lsl #12 // =0x1000
ffffff8008a8c558:      	add	x1, x1, #0xaca
ffffff8008a8c55c:      	b.hi	0xffffff8008a8c940 <gup_update_proc+0x1838>
ffffff8008a8c560:      	mov	w8, #0x400e     // =16398
ffffff8008a8c564:      	mov	x3, x0
ffffff8008a8c568:      	add	w8, w26, w8
ffffff8008a8c56c:      	ldr	x9, [x0, #0x28]
ffffff8008a8c570:      	mov	x1, x27
ffffff8008a8c574:      	mov	w2, #0x2000     // =8192
ffffff8008a8c578:      	str	x8, [x3, #0x68]!
ffffff8008a8c57c:      	ldr	x8, [x9, #0x10]
ffffff8008a8c580:      	blr	x8
ffffff8008a8c584:      	tbnz	w0, #0x1f, 0xffffff8008a8c938 <gup_update_proc+0x1830>
ffffff8008a8c588:      	ldr	x0, [sp, #0x8]
ffffff8008a8c58c:      	mov	x1, x27
ffffff8008a8c590:      	mov	w2, #0x2000     // =8192
ffffff8008a8c594:      	mov	w3, #0x3c       // =60
ffffff8008a8c598:      	bl	0xffffff8008a8d128 <gup_burn_fw_gwake_section>
ffffff8008a8c59c:      	tst	w0, #0xff
ffffff8008a8c5a0:      	b.eq	0xffffff8008a8c954 <gup_update_proc+0x184c>
ffffff8008a8c5a4:      	ldr	x0, [x23, #0x8]
ffffff8008a8c5a8:      	cbz	x0, 0xffffff8008a8c960 <gup_update_proc+0x1858>
ffffff8008a8c5ac:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c5b0:      	cmn	x0, #0x1, lsl #12 // =0x1000
ffffff8008a8c5b4:      	add	x1, x1, #0xaca
ffffff8008a8c5b8:      	b.hi	0xffffff8008a8c974 <gup_update_proc+0x186c>
ffffff8008a8c5bc:      	mov	w8, #0x600e     // =24590
ffffff8008a8c5c0:      	mov	x3, x0
ffffff8008a8c5c4:      	add	w8, w26, w8
ffffff8008a8c5c8:      	ldr	x9, [x0, #0x28]
ffffff8008a8c5cc:      	mov	x1, x27
ffffff8008a8c5d0:      	mov	w2, #0x2000     // =8192
ffffff8008a8c5d4:      	str	x8, [x3, #0x68]!
ffffff8008a8c5d8:      	ldr	x8, [x9, #0x10]
ffffff8008a8c5dc:      	blr	x8
ffffff8008a8c5e0:      	tbnz	w0, #0x1f, 0xffffff8008a8c96c <gup_update_proc+0x1864>
ffffff8008a8c5e4:      	ldr	x0, [sp, #0x8]
ffffff8008a8c5e8:      	mov	x1, x27
ffffff8008a8c5ec:      	mov	w2, #0x2000     // =8192
ffffff8008a8c5f0:      	mov	w3, #0x3d       // =61
ffffff8008a8c5f4:      	bl	0xffffff8008a8d128 <gup_burn_fw_gwake_section>
ffffff8008a8c5f8:      	tst	w0, #0xff
ffffff8008a8c5fc:      	b.eq	0xffffff8008a8c988 <gup_update_proc+0x1880>
ffffff8008a8c600:      	ldr	w8, [x23, #0x34]
ffffff8008a8c604:      	mov	x0, x27
ffffff8008a8c608:      	add	w8, w8, #0x8, lsl #12 // =0x8000
ffffff8008a8c60c:      	str	w8, [x23, #0x34]
ffffff8008a8c610:      	bl	0xffffff8008262de8 <kfree>
ffffff8008a8c614:      	ldr	x8, [x19, #0xf40]
ffffff8008a8c618:      	str	x8, [sp, #0x8]
ffffff8008a8c61c:      	mov	w21, wzr
ffffff8008a8c620:      	mov	w27, #0xff      // =255
ffffff8008a8c624:      	mov	w8, #0x50       // =80
ffffff8008a8c628:      	strh	w8, [x28, #0xf8c]
ffffff8008a8c62c:      	and	w8, w21, #0xff
ffffff8008a8c630:      	cmp	w8, #0x5
ffffff8008a8c634:      	b.eq	0xffffff8008a8c724 <gup_update_proc+0x161c>
ffffff8008a8c638:      	adrp	x8, 0xffffff8009add000 <iw_priv_type_size+0xc73>
ffffff8008a8c63c:      	mov	w1, w20
ffffff8008a8c640:      	add	x8, x8, #0x5f0
ffffff8008a8c644:      	mov	w2, #0x2000     // =8192
ffffff8008a8c648:      	add	w21, w21, #0x1
ffffff8008a8c64c:      	ldr	x0, [x8, #0x68]
ffffff8008a8c650:      	bl	0xffffff8008260708 <kmem_cache_alloc_trace>
ffffff8008a8c654:      	add	w27, w27, #0x1
ffffff8008a8c658:      	cbz	x0, 0xffffff8008a8c62c <gup_update_proc+0x1524>
ffffff8008a8c65c:      	mov	x26, x0
ffffff8008a8c660:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c664:      	add	x0, x0, #0xcb6
ffffff8008a8c668:      	and	w8, w27, #0xff
ffffff8008a8c66c:      	cmp	w8, #0x3
ffffff8008a8c670:      	b.hi	0xffffff8008a8c81c <gup_update_proc+0x1714>
ffffff8008a8c674:      	ldr	x0, [x23, #0x8]
ffffff8008a8c678:      	cbz	x0, 0xffffff8008a8c7bc <gup_update_proc+0x16b4>
ffffff8008a8c67c:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c680:      	cmn	x0, #0x1, lsl #12 // =0x1000
ffffff8008a8c684:      	add	x1, x1, #0xaca
ffffff8008a8c688:      	b.hi	0xffffff8008a8c80c <gup_update_proc+0x1704>
ffffff8008a8c68c:      	mov	x3, x0
ffffff8008a8c690:      	ldr	x8, [x0, #0x28]
ffffff8008a8c694:      	mov	w9, #0xe        // =14
ffffff8008a8c698:      	mov	x1, x26
ffffff8008a8c69c:      	mov	w2, #0x2000     // =8192
ffffff8008a8c6a0:      	str	x9, [x3, #0x68]!
ffffff8008a8c6a4:      	ldr	x8, [x8, #0x10]
ffffff8008a8c6a8:      	blr	x8
ffffff8008a8c6ac:      	tbnz	w0, #0x1f, 0xffffff8008a8c804 <gup_update_proc+0x16fc>
ffffff8008a8c6b0:      	ldr	x0, [sp, #0x8]
ffffff8008a8c6b4:      	mov	w1, #0x5094     // =20628
ffffff8008a8c6b8:      	mov	w2, wzr
ffffff8008a8c6bc:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8c6c0:      	tst	w0, #0xff
ffffff8008a8c6c4:      	b.eq	0xffffff8008a8c840 <gup_update_proc+0x1738>
ffffff8008a8c6c8:      	ldr	x0, [sp, #0x8]
ffffff8008a8c6cc:      	mov	x1, x26
ffffff8008a8c6d0:      	mov	w2, #0xc000     // =49152
ffffff8008a8c6d4:      	mov	w3, #0x1        // =1
ffffff8008a8c6d8:      	bl	0xffffff8008a8ce70 <gup_burn_fw_section>
ffffff8008a8c6dc:      	tst	w0, #0xff
ffffff8008a8c6e0:      	b.eq	0xffffff8008a8c870 <gup_update_proc+0x1768>
ffffff8008a8c6e4:      	ldr	x0, [sp, #0x8]
ffffff8008a8c6e8:      	mov	w1, #0x5094     // =20628
ffffff8008a8c6ec:      	mov	w2, #0x99       // =153
ffffff8008a8c6f0:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8c6f4:      	tst	w0, #0xff
ffffff8008a8c6f8:      	b.eq	0xffffff8008a8c8b0 <gup_update_proc+0x17a8>
ffffff8008a8c6fc:      	ldr	x0, [sp, #0x8]
ffffff8008a8c700:      	mov	w1, #0x4180     // =16768
ffffff8008a8c704:      	mov	w2, #0x8        // =8
ffffff8008a8c708:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8c70c:      	mov	w8, w0
ffffff8008a8c710:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c714:      	add	x0, x0, #0xdf1
ffffff8008a8c718:      	tst	w8, #0xff
ffffff8008a8c71c:      	b.eq	0xffffff8008a8c81c <gup_update_proc+0x1714>
ffffff8008a8c720:      	b	0xffffff8008a8cb3c <gup_update_proc+0x1a34>
ffffff8008a8c724:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c728:      	add	x0, x0, #0xcb6
ffffff8008a8c72c:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8c730:      	b	0xffffff8008a8c828 <gup_update_proc+0x1720>
ffffff8008a8c734:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c738:      	add	x1, x1, #0xaca
ffffff8008a8c73c:      	b	0xffffff8008a8c748 <gup_update_proc+0x1640>
ffffff8008a8c740:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c744:      	add	x1, x1, #0xb0b
ffffff8008a8c748:      	mov	x0, x1
ffffff8008a8c74c:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8c750:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c754:      	add	x0, x0, #0x541
ffffff8008a8c758:      	b	0xffffff8008a8c318 <gup_update_proc+0x1210>
ffffff8008a8c75c:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c760:      	add	x1, x1, #0xaca
ffffff8008a8c764:      	b	0xffffff8008a8c77c <gup_update_proc+0x1674>
ffffff8008a8c768:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c76c:      	add	x0, x0, #0x581
ffffff8008a8c770:      	b	0xffffff8008a8c318 <gup_update_proc+0x1210>
ffffff8008a8c774:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c778:      	add	x1, x1, #0xb0b
ffffff8008a8c77c:      	mov	x0, x1
ffffff8008a8c780:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8c784:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c788:      	add	x0, x0, #0x78f
ffffff8008a8c78c:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8c790:      	mov	x0, x26
ffffff8008a8c794:      	bl	0xffffff8008262de8 <kfree>
ffffff8008a8c798:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c79c:      	add	x0, x0, #0x42b
ffffff8008a8c7a0:      	b	0xffffff8008a8bffc <gup_update_proc+0xef4>
ffffff8008a8c7a4:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c7a8:      	add	x0, x0, #0x5ba
ffffff8008a8c7ac:      	b	0xffffff8008a8c318 <gup_update_proc+0x1210>
ffffff8008a8c7b0:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c7b4:      	add	x1, x1, #0xaca
ffffff8008a8c7b8:      	b	0xffffff8008a8c7dc <gup_update_proc+0x16d4>
ffffff8008a8c7bc:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c7c0:      	add	x1, x1, #0xaca
ffffff8008a8c7c4:      	b	0xffffff8008a8c80c <gup_update_proc+0x1704>
ffffff8008a8c7c8:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c7cc:      	add	x0, x0, #0x7d1
ffffff8008a8c7d0:      	b	0xffffff8008a8c78c <gup_update_proc+0x1684>
ffffff8008a8c7d4:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c7d8:      	add	x1, x1, #0xb0b
ffffff8008a8c7dc:      	mov	x0, x1
ffffff8008a8c7e0:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8c7e4:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c7e8:      	add	x0, x0, #0xa7e
ffffff8008a8c7ec:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8c7f0:      	mov	x0, x27
ffffff8008a8c7f4:      	bl	0xffffff8008262de8 <kfree>
ffffff8008a8c7f8:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c7fc:      	add	x0, x0, #0x462
ffffff8008a8c800:      	b	0xffffff8008a8bffc <gup_update_proc+0xef4>
ffffff8008a8c804:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c808:      	add	x1, x1, #0xb0b
ffffff8008a8c80c:      	mov	x0, x1
ffffff8008a8c810:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8c814:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c818:      	add	x0, x0, #0xcef
ffffff8008a8c81c:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8c820:      	mov	x0, x26
ffffff8008a8c824:      	bl	0xffffff8008262de8 <kfree>
ffffff8008a8c828:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c82c:      	add	x0, x0, #0x49d
ffffff8008a8c830:      	b	0xffffff8008a8bffc <gup_update_proc+0xef4>
ffffff8008a8c834:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c838:      	add	x0, x0, #0x5f0
ffffff8008a8c83c:      	b	0xffffff8008a8c318 <gup_update_proc+0x1210>
ffffff8008a8c840:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c844:      	add	x0, x0, #0xd33
ffffff8008a8c848:      	b	0xffffff8008a8c81c <gup_update_proc+0x1714>
ffffff8008a8c84c:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c850:      	add	x0, x0, #0xac5
ffffff8008a8c854:      	b	0xffffff8008a8c7ec <gup_update_proc+0x16e4>
ffffff8008a8c858:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c85c:      	add	x0, x0, #0x62c
ffffff8008a8c860:      	b	0xffffff8008a8c318 <gup_update_proc+0x1210>
ffffff8008a8c864:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c868:      	add	x1, x1, #0xaca
ffffff8008a8c86c:      	b	0xffffff8008a8c884 <gup_update_proc+0x177c>
ffffff8008a8c870:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c874:      	add	x0, x0, #0xd6d
ffffff8008a8c878:      	b	0xffffff8008a8c81c <gup_update_proc+0x1714>
ffffff8008a8c87c:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c880:      	add	x1, x1, #0xb0b
ffffff8008a8c884:      	mov	x0, x1
ffffff8008a8c888:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8c88c:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c890:      	add	x0, x0, #0x813
ffffff8008a8c894:      	b	0xffffff8008a8c78c <gup_update_proc+0x1684>
ffffff8008a8c898:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c89c:      	add	x0, x0, #0x662
ffffff8008a8c8a0:      	b	0xffffff8008a8c318 <gup_update_proc+0x1210>
ffffff8008a8c8a4:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c8a8:      	add	x1, x1, #0xaca
ffffff8008a8c8ac:      	b	0xffffff8008a8c8e8 <gup_update_proc+0x17e0>
ffffff8008a8c8b0:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c8b4:      	add	x0, x0, #0xdb1
ffffff8008a8c8b8:      	b	0xffffff8008a8c81c <gup_update_proc+0x1714>
ffffff8008a8c8bc:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c8c0:      	add	x0, x0, #0x855
ffffff8008a8c8c4:      	b	0xffffff8008a8c78c <gup_update_proc+0x1684>
ffffff8008a8c8c8:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c8cc:      	add	x0, x0, #0x69b
ffffff8008a8c8d0:      	b	0xffffff8008a8c318 <gup_update_proc+0x1210>
ffffff8008a8c8d4:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c8d8:      	add	x0, x0, #0x6d2
ffffff8008a8c8dc:      	b	0xffffff8008a8c318 <gup_update_proc+0x1210>
ffffff8008a8c8e0:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c8e4:      	add	x1, x1, #0xb0b
ffffff8008a8c8e8:      	mov	x0, x1
ffffff8008a8c8ec:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8c8f0:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c8f4:      	add	x0, x0, #0xb0c
ffffff8008a8c8f8:      	b	0xffffff8008a8c7ec <gup_update_proc+0x16e4>
ffffff8008a8c8fc:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c900:      	add	x0, x0, #0xb53
ffffff8008a8c904:      	b	0xffffff8008a8c7ec <gup_update_proc+0x16e4>
ffffff8008a8c908:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c90c:      	add	x0, x0, #0x77
ffffff8008a8c910:      	b	0xffffff8008a8c91c <gup_update_proc+0x1814>
ffffff8008a8c914:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c918:      	add	x0, x0, #0x9e
ffffff8008a8c91c:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8c920:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c924:      	add	x0, x0, #0x709
ffffff8008a8c928:      	b	0xffffff8008a8c318 <gup_update_proc+0x1210>
ffffff8008a8c92c:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c930:      	add	x1, x1, #0xaca
ffffff8008a8c934:      	b	0xffffff8008a8c940 <gup_update_proc+0x1838>
ffffff8008a8c938:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c93c:      	add	x1, x1, #0xb0b
ffffff8008a8c940:      	mov	x0, x1
ffffff8008a8c944:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8c948:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c94c:      	add	x0, x0, #0xb9a
ffffff8008a8c950:      	b	0xffffff8008a8c7ec <gup_update_proc+0x16e4>
ffffff8008a8c954:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c958:      	add	x0, x0, #0xbe1
ffffff8008a8c95c:      	b	0xffffff8008a8c7ec <gup_update_proc+0x16e4>
ffffff8008a8c960:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c964:      	add	x1, x1, #0xaca
ffffff8008a8c968:      	b	0xffffff8008a8c974 <gup_update_proc+0x186c>
ffffff8008a8c96c:      	adrp	x1, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c970:      	add	x1, x1, #0xb0b
ffffff8008a8c974:      	mov	x0, x1
ffffff8008a8c978:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8c97c:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c980:      	add	x0, x0, #0xc28
ffffff8008a8c984:      	b	0xffffff8008a8c7ec <gup_update_proc+0x16e4>
ffffff8008a8c988:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8c98c:      	add	x0, x0, #0xc6f
ffffff8008a8c990:      	b	0xffffff8008a8c7ec <gup_update_proc+0x16e4>
ffffff8008a8c994:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c998:      	add	x0, x0, #0x4cd
ffffff8008a8c99c:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8c9a0:      	mov	w20, wzr
ffffff8008a8c9a4:      	ldr	x22, [sp, #0x18]
ffffff8008a8c9a8:      	b	0xffffff8008a8c9bc <gup_update_proc+0x18b4>
ffffff8008a8c9ac:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8c9b0:      	add	x0, x0, #0x2df
ffffff8008a8c9b4:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8c9b8:      	mov	w20, wzr
ffffff8008a8c9bc:      	ldr	w0, [x22, #0xdc]
ffffff8008a8c9c0:      	bl	0xffffff8008532a18 <gpio_to_desc>
ffffff8008a8c9c4:      	bl	0xffffff80085342c8 <gpiod_direction_input>
ffffff8008a8c9c8:      	ldr	x0, [x19, #0xf40]
ffffff8008a8c9cc:      	mov	w1, #0x14       // =20
ffffff8008a8c9d0:      	bl	0xffffff8008a88be8 <gtp_reset_guitar>
ffffff8008a8c9d4:      	mov	w0, #0x64       // =100
ffffff8008a8c9d8:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8c9dc:      	cbz	w20, 0xffffff8008a8cb04 <gup_update_proc+0x19fc>
ffffff8008a8c9e0:      	ldrb	w8, [x22, #0x8c]
ffffff8008a8c9e4:      	cbz	w8, 0xffffff8008a8cad4 <gup_update_proc+0x19cc>
ffffff8008a8c9e8:      	mov	w21, #0xba      // =186
ffffff8008a8c9ec:      	adrp	x1, 0xffffff80095e6000 <xboxone_init_packets+0xa0>
ffffff8008a8c9f0:      	add	x1, x1, #0x21b
ffffff8008a8c9f4:      	add	x0, sp, #0x4c
ffffff8008a8c9f8:      	mov	x2, x21
ffffff8008a8c9fc:      	strh	wzr, [sp, #0x24]
ffffff8008a8ca00:      	bl	0xffffff80091d4a00 <memcpy>
ffffff8008a8ca04:      	ldr	x0, [x22, #0x8]
ffffff8008a8ca08:      	mov	w1, #0x8047     // =32839
ffffff8008a8ca0c:      	add	x2, sp, #0x3c
ffffff8008a8ca10:      	mov	w3, #0x1        // =1
ffffff8008a8ca14:      	strb	w21, [x22, #0x8a]
ffffff8008a8ca18:      	bl	0xffffff8008a88e08 <gtp_i2c_read_dbl_check>
ffffff8008a8ca1c:      	cmp	w0, #0x1
ffffff8008a8ca20:      	b.ne	0xffffff8008a8caec <gup_update_proc+0x19e4>
ffffff8008a8ca24:      	adrp	x19, 0xffffff800a11e000 <input_ida>
ffffff8008a8ca28:      	ldrb	w8, [sp, #0x3c]
ffffff8008a8ca2c:      	add	x19, x19, #0xdce
ffffff8008a8ca30:      	mov	w1, wzr
ffffff8008a8ca34:      	add	x21, x19, #0x2
ffffff8008a8ca38:      	mov	w2, #0xf0       // =240
ffffff8008a8ca3c:      	mov	x0, x21
ffffff8008a8ca40:      	strb	wzr, [x22, #0x8b]
ffffff8008a8ca44:      	strb	w8, [sp, #0x4c]
ffffff8008a8ca48:      	bl	0xffffff80091d4d00 <memset>
ffffff8008a8ca4c:      	ldrb	w2, [x22, #0x8a]
ffffff8008a8ca50:      	add	x1, sp, #0x4c
ffffff8008a8ca54:      	mov	x0, x21
ffffff8008a8ca58:      	bl	0xffffff80091d4a00 <memcpy>
ffffff8008a8ca5c:      	ldrb	w10, [x19, #0x8]
ffffff8008a8ca60:      	mov	w9, wzr
ffffff8008a8ca64:      	ldrb	w8, [x22, #0x8a]
ffffff8008a8ca68:      	mov	w11, #0x10001000 // =268439552
ffffff8008a8ca6c:      	orr	w10, w10, #0x1
ffffff8008a8ca70:      	stur	w11, [x19, #0x3]
ffffff8008a8ca74:      	cmp	x8, #0x3
ffffff8008a8ca78:      	strb	w10, [x19, #0x8]
ffffff8008a8ca7c:      	b.lo	0xffffff8008a8caa4 <gup_update_proc+0x199c>
ffffff8008a8ca80:      	mov	w10, wzr
ffffff8008a8ca84:      	mov	w9, #0x2        // =2
ffffff8008a8ca88:      	ldrb	w11, [x21], #0x1
ffffff8008a8ca8c:      	add	w11, w10, w11
ffffff8008a8ca90:      	add	x9, x9, #0x1
ffffff8008a8ca94:      	and	w10, w11, #0xff
ffffff8008a8ca98:      	cmp	x9, x8
ffffff8008a8ca9c:      	b.ne	0xffffff8008a8ca88 <gup_update_proc+0x1980>
ffffff8008a8caa0:      	neg	w9, w11
ffffff8008a8caa4:      	strb	w9, [x19, x8]
ffffff8008a8caa8:      	ldr	x0, [x22, #0x8]
ffffff8008a8caac:      	bl	0xffffff8008a88f40 <gtp_send_cfg>
ffffff8008a8cab0:      	tbz	w0, #0x1f, 0xffffff8008a8cac0 <gup_update_proc+0x19b8>
ffffff8008a8cab4:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8cab8:      	add	x0, x0, #0xe71
ffffff8008a8cabc:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8cac0:      	ldr	x0, [x22, #0x8]
ffffff8008a8cac4:      	add	x1, sp, #0x24
ffffff8008a8cac8:      	bl	0xffffff8008a89200 <gtp_read_version>
ffffff8008a8cacc:      	mov	w0, #0xa        // =10
ffffff8008a8cad0:      	b	0xffffff8008a8cae4 <gup_update_proc+0x19dc>
ffffff8008a8cad4:      	ldr	x0, [x19, #0xf40]
ffffff8008a8cad8:      	bl	0xffffff8008a88f40 <gtp_send_cfg>
ffffff8008a8cadc:      	tbnz	w0, #0x1f, 0xffffff8008a8caf8 <gup_update_proc+0x19f0>
ffffff8008a8cae0:      	mov	w0, #0x64       // =100
ffffff8008a8cae4:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8cae8:      	b	0xffffff8008a8cb04 <gup_update_proc+0x19fc>
ffffff8008a8caec:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8caf0:      	add	x0, x0, #0xe30
ffffff8008a8caf4:      	b	0xffffff8008a8cb00 <gup_update_proc+0x19f8>
ffffff8008a8caf8:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8cafc:      	add	x0, x0, #0x506
ffffff8008a8cb00:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8cb04:      	mov	x0, x22
ffffff8008a8cb08:      	strb	wzr, [x22, #0x87]
ffffff8008a8cb0c:      	bl	0xffffff8008a88f98 <gtp_irq_enable>
ffffff8008a8cb10:      	ldr	x8, [x23, #0x8]
ffffff8008a8cb14:      	cbnz	x8, 0xffffff8008a8b248 <gup_update_proc+0x140>
ffffff8008a8cb18:      	b	0xffffff8008a8b344 <gup_update_proc+0x23c>
ffffff8008a8cb1c:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8cb20:      	add	x0, x0, #0x7e1
ffffff8008a8cb24:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8cb28:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8cb2c:      	add	x0, x0, #0x812
ffffff8008a8cb30:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8cb34:      	b	0xffffff8008a8b630 <gup_update_proc+0x528>
ffffff8008a8cb38:      	bl	0xffffff80080bd628 <__stack_chk_fail>
ffffff8008a8cb3c:      	mov	x0, x26
ffffff8008a8cb40:      	bl	0xffffff8008262de8 <kfree>
ffffff8008a8cb44:      	mov	w8, #0x5a       // =90
ffffff8008a8cb48:      	mov	w20, #0x1       // =1
ffffff8008a8cb4c:      	strh	w8, [x28, #0xf8c]
ffffff8008a8cb50:      	b	0xffffff8008a8c9a4 <gup_update_proc+0x189c>
ffffff8008a8cb54:      	nop

ffffff8008a8cb58 <gup_burn_proc>:
ffffff8008a8cb58:      	stp	x29, x30, [sp, #-0x60]!
ffffff8008a8cb5c:      	stp	x28, x27, [sp, #0x10]
ffffff8008a8cb60:      	mov	x29, sp
ffffff8008a8cb64:      	stp	x26, x25, [sp, #0x20]
ffffff8008a8cb68:      	stp	x24, x23, [sp, #0x30]
ffffff8008a8cb6c:      	stp	x22, x21, [sp, #0x40]
ffffff8008a8cb70:      	stp	x20, x19, [sp, #0x50]
ffffff8008a8cb74:      	sub	sp, sp, #0x230
ffffff8008a8cb78:      	adrp	x8, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a8cb7c:      	tst	w3, #0xffff
ffffff8008a8cb80:      	str	x1, [sp, #0x10]
ffffff8008a8cb84:      	ldr	x8, [x8, #0xf08]
ffffff8008a8cb88:      	stur	x8, [x29, #-0x10]
ffffff8008a8cb8c:      	b.eq	0xffffff8008a8ce0c <gup_burn_proc+0x2b4>
ffffff8008a8cb90:      	and	w8, w3, #0xffff
ffffff8008a8cb94:      	adrp	x23, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8cb98:      	mov	w19, w3
ffffff8008a8cb9c:      	mov	w20, w2
ffffff8008a8cba0:      	mov	x22, x0
ffffff8008a8cba4:      	mov	w28, wzr
ffffff8008a8cba8:      	str	w8, [sp, #0xc]
ffffff8008a8cbac:      	add	x8, sp, #0x11c
ffffff8008a8cbb0:      	orr	x24, x8, #0x2
ffffff8008a8cbb4:      	add	x8, sp, #0x18
ffffff8008a8cbb8:      	orr	x25, x8, #0x2
ffffff8008a8cbbc:      	add	x23, x23, #0xb33
ffffff8008a8cbc0:      	b	0xffffff8008a8cbd8 <gup_burn_proc+0x80>
ffffff8008a8cbc4:      	add	w28, w28, w21
ffffff8008a8cbc8:      	add	w20, w20, w21
ffffff8008a8cbcc:      	and	w8, w28, #0xffff
ffffff8008a8cbd0:      	cmp	w8, w19, uxth
ffffff8008a8cbd4:      	b.hs	0xffffff8008a8ce0c <gup_burn_proc+0x2b4>
ffffff8008a8cbd8:      	ldr	w9, [sp, #0xc]
ffffff8008a8cbdc:      	lsr	w8, w20, #8
ffffff8008a8cbe0:      	mov	w10, #0x100     // =256
ffffff8008a8cbe4:      	mov	x0, x24
ffffff8008a8cbe8:      	strb	w8, [sp, #0x11c]
ffffff8008a8cbec:      	strb	w8, [sp, #0x18]
ffffff8008a8cbf0:      	sub	w9, w9, w28, uxth
ffffff8008a8cbf4:      	ldr	x8, [sp, #0x10]
ffffff8008a8cbf8:      	cmp	w9, #0x100
ffffff8008a8cbfc:      	strb	w20, [sp, #0x11d]
ffffff8008a8cc00:      	csel	w21, w9, w10, lt
ffffff8008a8cc04:      	strb	w20, [sp, #0x19]
ffffff8008a8cc08:      	and	w26, w21, #0xffff
ffffff8008a8cc0c:      	add	x1, x8, w28, uxth
ffffff8008a8cc10:      	mov	x2, x26
ffffff8008a8cc14:      	bl	0xffffff80091d4a00 <memcpy>
ffffff8008a8cc18:      	add	w27, w26, #0x2
ffffff8008a8cc1c:      	add	x1, sp, #0x11c
ffffff8008a8cc20:      	mov	x0, x22
ffffff8008a8cc24:      	mov	w2, w27
ffffff8008a8cc28:      	bl	0xffffff8008a8ad00 <gup_i2c_write>
ffffff8008a8cc2c:      	cmp	w0, #0x1
ffffff8008a8cc30:      	b.lt	0xffffff8008a8cc70 <gup_burn_proc+0x118>
ffffff8008a8cc34:      	add	x1, sp, #0x18
ffffff8008a8cc38:      	mov	x0, x22
ffffff8008a8cc3c:      	mov	w2, w27
ffffff8008a8cc40:      	bl	0xffffff8008a8ac00 <gup_i2c_read>
ffffff8008a8cc44:      	cmp	w0, #0x1
ffffff8008a8cc48:      	b.lt	0xffffff8008a8cc78 <gup_burn_proc+0x120>
ffffff8008a8cc4c:      	mov	x0, x24
ffffff8008a8cc50:      	mov	x1, x25
ffffff8008a8cc54:      	mov	x2, x26
ffffff8008a8cc58:      	bl	0xffffff80091d4824 <memcmp>
ffffff8008a8cc5c:      	mov	w8, w0
ffffff8008a8cc60:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8cc64:      	add	x0, x0, #0xb91
ffffff8008a8cc68:      	cbnz	w8, 0xffffff8008a8cc80 <gup_burn_proc+0x128>
ffffff8008a8cc6c:      	b	0xffffff8008a8cbc4 <gup_burn_proc+0x6c>
ffffff8008a8cc70:      	mov	x0, x23
ffffff8008a8cc74:      	b	0xffffff8008a8cc80 <gup_burn_proc+0x128>
ffffff8008a8cc78:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8cc7c:      	add	x0, x0, #0xb60
ffffff8008a8cc80:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8cc84:      	add	x1, sp, #0x11c
ffffff8008a8cc88:      	mov	x0, x22
ffffff8008a8cc8c:      	mov	w2, w27
ffffff8008a8cc90:      	bl	0xffffff8008a8ad00 <gup_i2c_write>
ffffff8008a8cc94:      	cmp	w0, #0x1
ffffff8008a8cc98:      	b.lt	0xffffff8008a8ccd8 <gup_burn_proc+0x180>
ffffff8008a8cc9c:      	add	x1, sp, #0x18
ffffff8008a8cca0:      	mov	x0, x22
ffffff8008a8cca4:      	mov	w2, w27
ffffff8008a8cca8:      	bl	0xffffff8008a8ac00 <gup_i2c_read>
ffffff8008a8ccac:      	cmp	w0, #0x1
ffffff8008a8ccb0:      	b.lt	0xffffff8008a8cce0 <gup_burn_proc+0x188>
ffffff8008a8ccb4:      	mov	x0, x24
ffffff8008a8ccb8:      	mov	x1, x25
ffffff8008a8ccbc:      	mov	x2, x26
ffffff8008a8ccc0:      	bl	0xffffff80091d4824 <memcmp>
ffffff8008a8ccc4:      	mov	w8, w0
ffffff8008a8ccc8:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8cccc:      	add	x0, x0, #0xb91
ffffff8008a8ccd0:      	cbnz	w8, 0xffffff8008a8cce8 <gup_burn_proc+0x190>
ffffff8008a8ccd4:      	b	0xffffff8008a8cbc4 <gup_burn_proc+0x6c>
ffffff8008a8ccd8:      	mov	x0, x23
ffffff8008a8ccdc:      	b	0xffffff8008a8cce8 <gup_burn_proc+0x190>
ffffff8008a8cce0:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8cce4:      	add	x0, x0, #0xb60
ffffff8008a8cce8:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8ccec:      	add	x1, sp, #0x11c
ffffff8008a8ccf0:      	mov	x0, x22
ffffff8008a8ccf4:      	mov	w2, w27
ffffff8008a8ccf8:      	bl	0xffffff8008a8ad00 <gup_i2c_write>
ffffff8008a8ccfc:      	cmp	w0, #0x1
ffffff8008a8cd00:      	b.lt	0xffffff8008a8cd40 <gup_burn_proc+0x1e8>
ffffff8008a8cd04:      	add	x1, sp, #0x18
ffffff8008a8cd08:      	mov	x0, x22
ffffff8008a8cd0c:      	mov	w2, w27
ffffff8008a8cd10:      	bl	0xffffff8008a8ac00 <gup_i2c_read>
ffffff8008a8cd14:      	cmp	w0, #0x1
ffffff8008a8cd18:      	b.lt	0xffffff8008a8cd48 <gup_burn_proc+0x1f0>
ffffff8008a8cd1c:      	mov	x0, x24
ffffff8008a8cd20:      	mov	x1, x25
ffffff8008a8cd24:      	mov	x2, x26
ffffff8008a8cd28:      	bl	0xffffff80091d4824 <memcmp>
ffffff8008a8cd2c:      	mov	w8, w0
ffffff8008a8cd30:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8cd34:      	add	x0, x0, #0xb91
ffffff8008a8cd38:      	cbnz	w8, 0xffffff8008a8cd50 <gup_burn_proc+0x1f8>
ffffff8008a8cd3c:      	b	0xffffff8008a8cbc4 <gup_burn_proc+0x6c>
ffffff8008a8cd40:      	mov	x0, x23
ffffff8008a8cd44:      	b	0xffffff8008a8cd50 <gup_burn_proc+0x1f8>
ffffff8008a8cd48:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8cd4c:      	add	x0, x0, #0xb60
ffffff8008a8cd50:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8cd54:      	add	x1, sp, #0x11c
ffffff8008a8cd58:      	mov	x0, x22
ffffff8008a8cd5c:      	mov	w2, w27
ffffff8008a8cd60:      	bl	0xffffff8008a8ad00 <gup_i2c_write>
ffffff8008a8cd64:      	cmp	w0, #0x1
ffffff8008a8cd68:      	b.lt	0xffffff8008a8cda8 <gup_burn_proc+0x250>
ffffff8008a8cd6c:      	add	x1, sp, #0x18
ffffff8008a8cd70:      	mov	x0, x22
ffffff8008a8cd74:      	mov	w2, w27
ffffff8008a8cd78:      	bl	0xffffff8008a8ac00 <gup_i2c_read>
ffffff8008a8cd7c:      	cmp	w0, #0x1
ffffff8008a8cd80:      	b.lt	0xffffff8008a8cdb0 <gup_burn_proc+0x258>
ffffff8008a8cd84:      	mov	x0, x24
ffffff8008a8cd88:      	mov	x1, x25
ffffff8008a8cd8c:      	mov	x2, x26
ffffff8008a8cd90:      	bl	0xffffff80091d4824 <memcmp>
ffffff8008a8cd94:      	mov	w8, w0
ffffff8008a8cd98:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8cd9c:      	add	x0, x0, #0xb91
ffffff8008a8cda0:      	cbnz	w8, 0xffffff8008a8cdb8 <gup_burn_proc+0x260>
ffffff8008a8cda4:      	b	0xffffff8008a8cbc4 <gup_burn_proc+0x6c>
ffffff8008a8cda8:      	mov	x0, x23
ffffff8008a8cdac:      	b	0xffffff8008a8cdb8 <gup_burn_proc+0x260>
ffffff8008a8cdb0:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8cdb4:      	add	x0, x0, #0xb60
ffffff8008a8cdb8:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8cdbc:      	add	x1, sp, #0x11c
ffffff8008a8cdc0:      	mov	x0, x22
ffffff8008a8cdc4:      	mov	w2, w27
ffffff8008a8cdc8:      	bl	0xffffff8008a8ad00 <gup_i2c_write>
ffffff8008a8cdcc:      	cmp	w0, #0x1
ffffff8008a8cdd0:      	b.lt	0xffffff8008a8ce1c <gup_burn_proc+0x2c4>
ffffff8008a8cdd4:      	add	x1, sp, #0x18
ffffff8008a8cdd8:      	mov	x0, x22
ffffff8008a8cddc:      	mov	w2, w27
ffffff8008a8cde0:      	bl	0xffffff8008a8ac00 <gup_i2c_read>
ffffff8008a8cde4:      	cmp	w0, #0x1
ffffff8008a8cde8:      	b.lt	0xffffff8008a8ce14 <gup_burn_proc+0x2bc>
ffffff8008a8cdec:      	mov	x0, x24
ffffff8008a8cdf0:      	mov	x1, x25
ffffff8008a8cdf4:      	mov	x2, x26
ffffff8008a8cdf8:      	bl	0xffffff80091d4824 <memcmp>
ffffff8008a8cdfc:      	cbz	w0, 0xffffff8008a8cbc4 <gup_burn_proc+0x6c>
ffffff8008a8ce00:      	adrp	x23, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8ce04:      	add	x23, x23, #0xb91
ffffff8008a8ce08:      	b	0xffffff8008a8ce1c <gup_burn_proc+0x2c4>
ffffff8008a8ce0c:      	mov	w0, #0x1        // =1
ffffff8008a8ce10:      	b	0xffffff8008a8ce34 <gup_burn_proc+0x2dc>
ffffff8008a8ce14:      	adrp	x23, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8ce18:      	add	x23, x23, #0xb60
ffffff8008a8ce1c:      	mov	x0, x23
ffffff8008a8ce20:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8ce24:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8ce28:      	add	x0, x0, #0xbc3
ffffff8008a8ce2c:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8ce30:      	mov	w0, wzr
ffffff8008a8ce34:      	adrp	x9, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a8ce38:      	ldur	x8, [x29, #-0x10]
ffffff8008a8ce3c:      	ldr	x9, [x9, #0xf08]
ffffff8008a8ce40:      	cmp	x9, x8
ffffff8008a8ce44:      	b.ne	0xffffff8008a8ce68 <gup_burn_proc+0x310>
ffffff8008a8ce48:      	add	sp, sp, #0x230
ffffff8008a8ce4c:      	ldp	x20, x19, [sp, #0x50]
ffffff8008a8ce50:      	ldp	x22, x21, [sp, #0x40]
ffffff8008a8ce54:      	ldp	x24, x23, [sp, #0x30]
ffffff8008a8ce58:      	ldp	x26, x25, [sp, #0x20]
ffffff8008a8ce5c:      	ldp	x28, x27, [sp, #0x10]
ffffff8008a8ce60:      	ldp	x29, x30, [sp], #0x60
ffffff8008a8ce64:      	ret
ffffff8008a8ce68:      	bl	0xffffff80080bd628 <__stack_chk_fail>
ffffff8008a8ce6c:      	nop

ffffff8008a8ce70 <gup_burn_fw_section>:
ffffff8008a8ce70:      	sub	sp, sp, #0x180
ffffff8008a8ce74:      	stp	x29, x30, [sp, #0x120]
ffffff8008a8ce78:      	add	x29, sp, #0x120
ffffff8008a8ce7c:      	str	x28, [sp, #0x130]
ffffff8008a8ce80:      	stp	x26, x25, [sp, #0x140]
ffffff8008a8ce84:      	stp	x24, x23, [sp, #0x150]
ffffff8008a8ce88:      	stp	x22, x21, [sp, #0x160]
ffffff8008a8ce8c:      	stp	x20, x19, [sp, #0x170]
ffffff8008a8ce90:      	adrp	x8, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a8ce94:      	mov	w20, w2
ffffff8008a8ce98:      	mov	x21, x1
ffffff8008a8ce9c:      	mov	w1, #0x4180     // =16768
ffffff8008a8cea0:      	mov	w2, #0xc        // =12
ffffff8008a8cea4:      	mov	w23, w3
ffffff8008a8cea8:      	ldr	x8, [x8, #0xf08]
ffffff8008a8ceac:      	mov	x19, x0
ffffff8008a8ceb0:      	stur	x8, [x29, #-0x8]
ffffff8008a8ceb4:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8ceb8:      	tst	w0, #0xff
ffffff8008a8cebc:      	b.eq	0xffffff8008a8d048 <gup_burn_fw_section+0x1d8>
ffffff8008a8cec0:      	mov	w1, #0x4218     // =16920
ffffff8008a8cec4:      	mov	x0, x19
ffffff8008a8cec8:      	mov	w2, wzr
ffffff8008a8cecc:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8ced0:      	tst	w0, #0xff
ffffff8008a8ced4:      	b.eq	0xffffff8008a8d054 <gup_burn_fw_section+0x1e4>
ffffff8008a8ced8:      	ubfx	w22, w23, #4, #4
ffffff8008a8cedc:      	mov	w1, #0x4048     // =16456
ffffff8008a8cee0:      	mov	x0, x19
ffffff8008a8cee4:      	mov	w2, w22
ffffff8008a8cee8:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8ceec:      	tst	w0, #0xff
ffffff8008a8cef0:      	b.eq	0xffffff8008a8d060 <gup_burn_fw_section+0x1f0>
ffffff8008a8cef4:      	mov	w1, #0x4049     // =16457
ffffff8008a8cef8:      	mov	x0, x19
ffffff8008a8cefc:      	mov	w2, #0x1        // =1
ffffff8008a8cf00:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8cf04:      	tst	w0, #0xff
ffffff8008a8cf08:      	b.eq	0xffffff8008a8d074 <gup_burn_fw_section+0x204>
ffffff8008a8cf0c:      	mov	x0, x19
ffffff8008a8cf10:      	mov	x1, x21
ffffff8008a8cf14:      	mov	w2, w20
ffffff8008a8cf18:      	mov	w3, #0x2000     // =8192
ffffff8008a8cf1c:      	bl	0xffffff8008a8cb58 <gup_burn_proc>
ffffff8008a8cf20:      	tst	w0, #0xff
ffffff8008a8cf24:      	b.eq	0xffffff8008a8d080 <gup_burn_fw_section+0x210>
ffffff8008a8cf28:      	mov	w1, #0x4180     // =16768
ffffff8008a8cf2c:      	mov	x0, x19
ffffff8008a8cf30:      	mov	w2, #0x4        // =4
ffffff8008a8cf34:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8cf38:      	tst	w0, #0xff
ffffff8008a8cf3c:      	b.eq	0xffffff8008a8d08c <gup_burn_fw_section+0x21c>
ffffff8008a8cf40:      	mov	w0, #0x1        // =1
ffffff8008a8cf44:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8cf48:      	and	w2, w23, #0xf
ffffff8008a8cf4c:      	mov	w1, #0x5094     // =20628
ffffff8008a8cf50:      	mov	x0, x19
ffffff8008a8cf54:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8cf58:      	tst	w0, #0xff
ffffff8008a8cf5c:      	b.eq	0xffffff8008a8d098 <gup_burn_fw_section+0x228>
ffffff8008a8cf60:      	mov	w23, #0x5094    // =20628
ffffff8008a8cf64:      	mov	w24, #0xa       // =10
ffffff8008a8cf68:      	add	x2, sp, #0xc
ffffff8008a8cf6c:      	mov	x0, x19
ffffff8008a8cf70:      	mov	w1, w23
ffffff8008a8cf74:      	mov	w3, #0x1        // =1
ffffff8008a8cf78:      	bl	0xffffff8008a8b008 <gup_get_ic_msg>
ffffff8008a8cf7c:      	tst	w0, #0xff
ffffff8008a8cf80:      	b.eq	0xffffff8008a8d0a4 <gup_burn_fw_section+0x234>
ffffff8008a8cf84:      	mov	w0, w24
ffffff8008a8cf88:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8cf8c:      	ldrb	w8, [sp, #0xe]
ffffff8008a8cf90:      	cbnz	w8, 0xffffff8008a8cf68 <gup_burn_fw_section+0xf8>
ffffff8008a8cf94:      	mov	w1, #0x4048     // =16456
ffffff8008a8cf98:      	mov	x0, x19
ffffff8008a8cf9c:      	mov	w2, w22
ffffff8008a8cfa0:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8cfa4:      	tst	w0, #0xff
ffffff8008a8cfa8:      	b.eq	0xffffff8008a8d060 <gup_burn_fw_section+0x1f0>
ffffff8008a8cfac:      	mov	w1, #0x4049     // =16457
ffffff8008a8cfb0:      	mov	x0, x19
ffffff8008a8cfb4:      	mov	w2, #0x1        // =1
ffffff8008a8cfb8:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8cfbc:      	tst	w0, #0xff
ffffff8008a8cfc0:      	b.eq	0xffffff8008a8d074 <gup_burn_fw_section+0x204>
ffffff8008a8cfc4:      	add	x8, sp, #0x14
ffffff8008a8cfc8:      	mov	w24, wzr
ffffff8008a8cfcc:      	orr	x22, x8, #0x2
ffffff8008a8cfd0:      	mov	w25, #0x2000    // =8192
ffffff8008a8cfd4:      	mov	w26, #0x100     // =256
ffffff8008a8cfd8:      	sub	w8, w25, w24, uxth
ffffff8008a8cfdc:      	add	x2, sp, #0x14
ffffff8008a8cfe0:      	cmp	w8, #0x100
ffffff8008a8cfe4:      	mov	x0, x19
ffffff8008a8cfe8:      	csel	w23, w8, w26, lt
ffffff8008a8cfec:      	mov	w1, w20
ffffff8008a8cff0:      	mov	w3, w23
ffffff8008a8cff4:      	bl	0xffffff8008a8b008 <gup_get_ic_msg>
ffffff8008a8cff8:      	tst	w0, #0xff
ffffff8008a8cffc:      	b.eq	0xffffff8008a8d0e8 <gup_burn_fw_section+0x278>
ffffff8008a8d000:      	add	x1, x21, w24, uxth
ffffff8008a8d004:      	mov	w2, w23
ffffff8008a8d008:      	mov	x0, x22
ffffff8008a8d00c:      	bl	0xffffff80091d4824 <memcmp>
ffffff8008a8d010:      	cbnz	w0, 0xffffff8008a8d0f4 <gup_burn_fw_section+0x284>
ffffff8008a8d014:      	add	w24, w24, w23
ffffff8008a8d018:      	add	w20, w20, w23
ffffff8008a8d01c:      	and	w8, w24, #0xffff
ffffff8008a8d020:      	cmp	w8, #0x2, lsl #12 // =0x2000
ffffff8008a8d024:      	b.lo	0xffffff8008a8cfd8 <gup_burn_fw_section+0x168>
ffffff8008a8d028:      	mov	w1, #0x4049     // =16457
ffffff8008a8d02c:      	mov	x0, x19
ffffff8008a8d030:      	mov	w2, wzr
ffffff8008a8d034:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8d038:      	tst	w0, #0xff
ffffff8008a8d03c:      	b.eq	0xffffff8008a8d114 <gup_burn_fw_section+0x2a4>
ffffff8008a8d040:      	mov	w0, #0x1        // =1
ffffff8008a8d044:      	b	0xffffff8008a8d0b4 <gup_burn_fw_section+0x244>
ffffff8008a8d048:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8d04c:      	add	x0, x0, #0xe30
ffffff8008a8d050:      	b	0xffffff8008a8d0ac <gup_burn_fw_section+0x23c>
ffffff8008a8d054:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8d058:      	add	x0, x0, #0xe68
ffffff8008a8d05c:      	b	0xffffff8008a8d0ac <gup_burn_fw_section+0x23c>
ffffff8008a8d060:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8d064:      	mov	w1, w22
ffffff8008a8d068:      	add	x0, x0, #0xe9d
ffffff8008a8d06c:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8d070:      	b	0xffffff8008a8d0b0 <gup_burn_fw_section+0x240>
ffffff8008a8d074:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8d078:      	add	x0, x0, #0xed4
ffffff8008a8d07c:      	b	0xffffff8008a8d0ac <gup_burn_fw_section+0x23c>
ffffff8008a8d080:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8d084:      	add	x0, x0, #0xf12
ffffff8008a8d088:      	b	0xffffff8008a8d0ac <gup_burn_fw_section+0x23c>
ffffff8008a8d08c:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8d090:      	add	x0, x0, #0xf4a
ffffff8008a8d094:      	b	0xffffff8008a8d0ac <gup_burn_fw_section+0x23c>
ffffff8008a8d098:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8d09c:      	add	x0, x0, #0xf8a
ffffff8008a8d0a0:      	b	0xffffff8008a8d0ac <gup_burn_fw_section+0x23c>
ffffff8008a8d0a4:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8d0a8:      	add	x0, x0, #0xfc0
ffffff8008a8d0ac:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8d0b0:      	mov	w0, wzr
ffffff8008a8d0b4:      	adrp	x9, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a8d0b8:      	ldur	x8, [x29, #-0x8]
ffffff8008a8d0bc:      	ldr	x9, [x9, #0xf08]
ffffff8008a8d0c0:      	cmp	x9, x8
ffffff8008a8d0c4:      	b.ne	0xffffff8008a8d120 <gup_burn_fw_section+0x2b0>
ffffff8008a8d0c8:      	ldp	x20, x19, [sp, #0x170]
ffffff8008a8d0cc:      	ldr	x28, [sp, #0x130]
ffffff8008a8d0d0:      	ldp	x22, x21, [sp, #0x160]
ffffff8008a8d0d4:      	ldp	x24, x23, [sp, #0x150]
ffffff8008a8d0d8:      	ldp	x26, x25, [sp, #0x140]
ffffff8008a8d0dc:      	ldp	x29, x30, [sp, #0x120]
ffffff8008a8d0e0:      	add	sp, sp, #0x180
ffffff8008a8d0e4:      	ret
ffffff8008a8d0e8:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8d0ec:      	add	x0, x0, #0x77
ffffff8008a8d0f0:      	b	0xffffff8008a8d0fc <gup_burn_fw_section+0x28c>
ffffff8008a8d0f4:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8d0f8:      	add	x0, x0, #0x9e
ffffff8008a8d0fc:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8d100:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8d104:      	mov	w1, #0x8        // =8
ffffff8008a8d108:      	add	x0, x0, #0xff6
ffffff8008a8d10c:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8d110:      	b	0xffffff8008a8d0b0 <gup_burn_fw_section+0x240>
ffffff8008a8d114:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8d118:      	add	x0, x0, #0x38
ffffff8008a8d11c:      	b	0xffffff8008a8d0ac <gup_burn_fw_section+0x23c>
ffffff8008a8d120:      	bl	0xffffff80080bd628 <__stack_chk_fail>
ffffff8008a8d124:      	nop

ffffff8008a8d128 <gup_burn_fw_gwake_section>:
ffffff8008a8d128:      	sub	sp, sp, #0x180
ffffff8008a8d12c:      	stp	x29, x30, [sp, #0x120]
ffffff8008a8d130:      	add	x29, sp, #0x120
ffffff8008a8d134:      	stp	x28, x27, [sp, #0x130]
ffffff8008a8d138:      	stp	x26, x25, [sp, #0x140]
ffffff8008a8d13c:      	stp	x24, x23, [sp, #0x150]
ffffff8008a8d140:      	stp	x22, x21, [sp, #0x160]
ffffff8008a8d144:      	stp	x20, x19, [sp, #0x170]
ffffff8008a8d148:      	adrp	x8, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a8d14c:      	mov	w19, w2
ffffff8008a8d150:      	mov	x20, x1
ffffff8008a8d154:      	mov	w1, #0x4180     // =16768
ffffff8008a8d158:      	mov	w2, #0xc        // =12
ffffff8008a8d15c:      	mov	w22, w3
ffffff8008a8d160:      	ldr	x8, [x8, #0xf08]
ffffff8008a8d164:      	mov	x21, x0
ffffff8008a8d168:      	stur	x8, [x29, #-0x10]
ffffff8008a8d16c:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8d170:      	tst	w0, #0xff
ffffff8008a8d174:      	b.eq	0xffffff8008a8d2b0 <gup_burn_fw_gwake_section+0x188>
ffffff8008a8d178:      	mov	w1, #0x4218     // =16920
ffffff8008a8d17c:      	mov	x0, x21
ffffff8008a8d180:      	mov	w2, wzr
ffffff8008a8d184:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8d188:      	tst	w0, #0xff
ffffff8008a8d18c:      	b.eq	0xffffff8008a8d2bc <gup_burn_fw_gwake_section+0x194>
ffffff8008a8d190:      	mov	w1, #0x4180     // =16768
ffffff8008a8d194:      	mov	x0, x21
ffffff8008a8d198:      	mov	w2, #0x4        // =4
ffffff8008a8d19c:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8d1a0:      	tst	w0, #0xff
ffffff8008a8d1a4:      	b.eq	0xffffff8008a8d2c8 <gup_burn_fw_gwake_section+0x1a0>
ffffff8008a8d1a8:      	mov	w0, #0x1        // =1
ffffff8008a8d1ac:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8d1b0:      	ubfx	w23, w22, #4, #4
ffffff8008a8d1b4:      	mov	w1, #0x4048     // =16456
ffffff8008a8d1b8:      	mov	x0, x21
ffffff8008a8d1bc:      	mov	w2, w23
ffffff8008a8d1c0:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8d1c4:      	tst	w0, #0xff
ffffff8008a8d1c8:      	b.eq	0xffffff8008a8d2d4 <gup_burn_fw_gwake_section+0x1ac>
ffffff8008a8d1cc:      	mov	w2, #0x9000     // =36864
ffffff8008a8d1d0:      	mov	x0, x21
ffffff8008a8d1d4:      	mov	x1, x20
ffffff8008a8d1d8:      	mov	w3, w19
ffffff8008a8d1dc:      	bl	0xffffff8008a8cb58 <gup_burn_proc>
ffffff8008a8d1e0:      	tst	w0, #0xff
ffffff8008a8d1e4:      	b.eq	0xffffff8008a8d2e8 <gup_burn_fw_gwake_section+0x1c0>
ffffff8008a8d1e8:      	and	w2, w22, #0xf
ffffff8008a8d1ec:      	mov	w1, #0x5094     // =20628
ffffff8008a8d1f0:      	mov	x0, x21
ffffff8008a8d1f4:      	bl	0xffffff8008a8af18 <gup_set_ic_msg>
ffffff8008a8d1f8:      	tst	w0, #0xff
ffffff8008a8d1fc:      	b.eq	0xffffff8008a8d2f4 <gup_burn_fw_gwake_section+0x1cc>
ffffff8008a8d200:      	mov	w22, #0x5094    // =20628
ffffff8008a8d204:      	mov	w23, #0xa       // =10
ffffff8008a8d208:      	add	x2, sp, #0x4
ffffff8008a8d20c:      	mov	x0, x21
ffffff8008a8d210:      	mov	w1, w22
ffffff8008a8d214:      	mov	w3, #0x1        // =1
ffffff8008a8d218:      	bl	0xffffff8008a8b008 <gup_get_ic_msg>
ffffff8008a8d21c:      	tst	w0, #0xff
ffffff8008a8d220:      	b.eq	0xffffff8008a8d300 <gup_burn_fw_gwake_section+0x1d8>
ffffff8008a8d224:      	mov	w0, w23
ffffff8008a8d228:      	bl	0xffffff8008163100 <msleep>
ffffff8008a8d22c:      	ldrb	w8, [sp, #0x6]
ffffff8008a8d230:      	cbnz	w8, 0xffffff8008a8d208 <gup_burn_fw_gwake_section+0xe0>
ffffff8008a8d234:      	tst	w19, #0xffff
ffffff8008a8d238:      	b.eq	0xffffff8008a8d2a8 <gup_burn_fw_gwake_section+0x180>
ffffff8008a8d23c:      	add	x8, sp, #0xc
ffffff8008a8d240:      	mov	w25, wzr
ffffff8008a8d244:      	and	w26, w19, #0xffff
ffffff8008a8d248:      	orr	x22, x8, #0x2
ffffff8008a8d24c:      	mov	w23, #0x9000    // =36864
ffffff8008a8d250:      	mov	w27, #0x100     // =256
ffffff8008a8d254:      	sub	w8, w26, w25, uxth
ffffff8008a8d258:      	add	x2, sp, #0xc
ffffff8008a8d25c:      	cmp	w8, #0x100
ffffff8008a8d260:      	mov	x0, x21
ffffff8008a8d264:      	csel	w28, w8, w27, lt
ffffff8008a8d268:      	mov	w1, w23
ffffff8008a8d26c:      	and	w24, w28, #0xffff
ffffff8008a8d270:      	mov	w3, w24
ffffff8008a8d274:      	bl	0xffffff8008a8b008 <gup_get_ic_msg>
ffffff8008a8d278:      	tst	w0, #0xff
ffffff8008a8d27c:      	b.eq	0xffffff8008a8d344 <gup_burn_fw_gwake_section+0x21c>
ffffff8008a8d280:      	add	x1, x20, w25, uxth
ffffff8008a8d284:      	mov	x0, x22
ffffff8008a8d288:      	mov	x2, x24
ffffff8008a8d28c:      	bl	0xffffff80091d4824 <memcmp>
ffffff8008a8d290:      	cbnz	w0, 0xffffff8008a8d350 <gup_burn_fw_gwake_section+0x228>
ffffff8008a8d294:      	add	w25, w25, w28
ffffff8008a8d298:      	add	w23, w23, w28
ffffff8008a8d29c:      	and	w8, w25, #0xffff
ffffff8008a8d2a0:      	cmp	w8, w19, uxth
ffffff8008a8d2a4:      	b.lo	0xffffff8008a8d254 <gup_burn_fw_gwake_section+0x12c>
ffffff8008a8d2a8:      	mov	w0, #0x1        // =1
ffffff8008a8d2ac:      	b	0xffffff8008a8d310 <gup_burn_fw_gwake_section+0x1e8>
ffffff8008a8d2b0:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8d2b4:      	add	x0, x0, #0x897
ffffff8008a8d2b8:      	b	0xffffff8008a8d308 <gup_burn_fw_gwake_section+0x1e0>
ffffff8008a8d2bc:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8d2c0:      	add	x0, x0, #0x8d3
ffffff8008a8d2c4:      	b	0xffffff8008a8d308 <gup_burn_fw_gwake_section+0x1e0>
ffffff8008a8d2c8:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8d2cc:      	add	x0, x0, #0x90c
ffffff8008a8d2d0:      	b	0xffffff8008a8d308 <gup_burn_fw_gwake_section+0x1e0>
ffffff8008a8d2d4:      	adrp	x0, 0xffffff80099f1000 <f_midi_cin_length+0x95e8>
ffffff8008a8d2d8:      	mov	w1, w23
ffffff8008a8d2dc:      	add	x0, x0, #0xe9d
ffffff8008a8d2e0:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8d2e4:      	b	0xffffff8008a8d30c <gup_burn_fw_gwake_section+0x1e4>
ffffff8008a8d2e8:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8d2ec:      	add	x0, x0, #0x950
ffffff8008a8d2f0:      	b	0xffffff8008a8d308 <gup_burn_fw_gwake_section+0x1e0>
ffffff8008a8d2f4:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8d2f8:      	add	x0, x0, #0x98c
ffffff8008a8d2fc:      	b	0xffffff8008a8d308 <gup_burn_fw_gwake_section+0x1e0>
ffffff8008a8d300:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8d304:      	add	x0, x0, #0x9c6
ffffff8008a8d308:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8d30c:      	mov	w0, wzr
ffffff8008a8d310:      	adrp	x9, 0xffffff800a00d000 <nf_conntrack_locks+0x580>
ffffff8008a8d314:      	ldur	x8, [x29, #-0x10]
ffffff8008a8d318:      	ldr	x9, [x9, #0xf08]
ffffff8008a8d31c:      	cmp	x9, x8
ffffff8008a8d320:      	b.ne	0xffffff8008a8d36c <gup_burn_fw_gwake_section+0x244>
ffffff8008a8d324:      	ldp	x20, x19, [sp, #0x170]
ffffff8008a8d328:      	ldp	x22, x21, [sp, #0x160]
ffffff8008a8d32c:      	ldp	x24, x23, [sp, #0x150]
ffffff8008a8d330:      	ldp	x26, x25, [sp, #0x140]
ffffff8008a8d334:      	ldp	x28, x27, [sp, #0x130]
ffffff8008a8d338:      	ldp	x29, x30, [sp, #0x120]
ffffff8008a8d33c:      	add	sp, sp, #0x180
ffffff8008a8d340:      	ret
ffffff8008a8d344:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8d348:      	add	x0, x0, #0x77
ffffff8008a8d34c:      	b	0xffffff8008a8d358 <gup_burn_fw_gwake_section+0x230>
ffffff8008a8d350:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8d354:      	add	x0, x0, #0x9e
ffffff8008a8d358:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8d35c:      	adrp	x0, 0xffffff80099f2000 <f_midi_cin_length+0xa5e8>
ffffff8008a8d360:      	lsr	w1, w19, #10
ffffff8008a8d364:      	add	x0, x0, #0xa00
ffffff8008a8d368:      	b	0xffffff8008a8d2e0 <gup_burn_fw_gwake_section+0x1b8>
ffffff8008a8d36c:      	bl	0xffffff80080bd628 <__stack_chk_fail>
