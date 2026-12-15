
vmlinux54.elf:	file format elf64-littleaarch64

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
