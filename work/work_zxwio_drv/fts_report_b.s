
vmlinux54.elf:	file format elf64-littleaarch64

Disassembly of section .kernel:

ffffff8008a8f500 <fts_input_report_b>:
ffffff8008a8f500:      	sub	sp, sp, #0xa0
ffffff8008a8f504:      	stp	x29, x30, [sp, #0x40]
ffffff8008a8f508:      	add	x29, sp, #0x40
ffffff8008a8f50c:      	stp	x28, x27, [sp, #0x50]
ffffff8008a8f510:      	stp	x26, x25, [sp, #0x60]
ffffff8008a8f514:      	stp	x24, x23, [sp, #0x70]
ffffff8008a8f518:      	stp	x22, x21, [sp, #0x80]
ffffff8008a8f51c:      	stp	x20, x19, [sp, #0x90]
ffffff8008a8f520:      	ldr	x9, [x0, #0x28]
ffffff8008a8f524:      	mov	x20, x0
ffffff8008a8f528:      	ldr	w8, [x0, #0x354]
ffffff8008a8f52c:      	mov	x21, x1
ffffff8008a8f530:      	ldr	x28, [x0, #0x18]
ffffff8008a8f534:      	str	x9, [sp, #0x20]
ffffff8008a8f538:      	stur	w8, [x29, #-0x4]
ffffff8008a8f53c:      	ldr	w8, [x9, #0x58]
ffffff8008a8f540:      	str	w8, [sp, #0x4]
ffffff8008a8f544:      	bl	0xffffff80088b5e60 <zxw_get_touch_swap>
ffffff8008a8f548:      	mov	w19, w0
ffffff8008a8f54c:      	bl	0xffffff80088b5f70 <zxw_get_touch_mirror>
ffffff8008a8f550:      	ldr	w8, [x20, #0x350]
ffffff8008a8f554:      	cmp	w8, #0x1
ffffff8008a8f558:      	b.lt	0xffffff8008a8f954 <fts_input_report_b+0x454>
ffffff8008a8f55c:      	mov	w25, wzr
ffffff8008a8f560:      	mov	x23, xzr
ffffff8008a8f564:      	and	w8, w0, #0xff
ffffff8008a8f568:      	mov	w13, #0x18      // =24
ffffff8008a8f56c:      	stp	w19, wzr, [x29, #-0x18]
ffffff8008a8f570:      	str	x20, [sp, #0x18]
ffffff8008a8f574:      	stp	w8, w0, [sp, #0x10]
ffffff8008a8f578:      	stur	x28, [x29, #-0x10]
ffffff8008a8f57c:      	str	x21, [sp, #0x8]
ffffff8008a8f580:      	madd	x26, x23, x13, x21
ffffff8008a8f584:      	mov	x22, x26
ffffff8008a8f588:      	ldr	w27, [x26]
ffffff8008a8f58c:      	ldr	w24, [x22, #0x4]!
ffffff8008a8f590:      	ldr	x9, [x20, #0x28]
ffffff8008a8f594:      	ldrb	w8, [x9, #0x10]
ffffff8008a8f598:      	cbz	w8, 0xffffff8008a8f618 <fts_input_report_b+0x118>
ffffff8008a8f59c:      	ldr	w10, [x9, #0x14]
ffffff8008a8f5a0:      	cbz	w10, 0xffffff8008a8f618 <fts_input_report_b+0x118>
ffffff8008a8f5a4:      	mov	w8, wzr
ffffff8008a8f5a8:      	b	0xffffff8008a8f5b8 <fts_input_report_b+0xb8>
ffffff8008a8f5ac:      	add	w8, w28, #0x1
ffffff8008a8f5b0:      	cmp	w8, w10
ffffff8008a8f5b4:      	b.eq	0xffffff8008a8f618 <fts_input_report_b+0x118>
ffffff8008a8f5b8:      	add	x11, x9, w8, sxtw #2
ffffff8008a8f5bc:      	sxtw	x28, w8
ffffff8008a8f5c0:      	ldr	w11, [x11, #0x38]
ffffff8008a8f5c4:      	sub	w12, w11, #0xa
ffffff8008a8f5c8:      	add	w11, w11, #0xa
ffffff8008a8f5cc:      	cmp	w27, w12
ffffff8008a8f5d0:      	ccmp	w27, w11, #0x0, ge
ffffff8008a8f5d4:      	b.gt	0xffffff8008a8f5ac <fts_input_report_b+0xac>
ffffff8008a8f5d8:      	add	x8, x9, x28, lsl #2
ffffff8008a8f5dc:      	ldr	w11, [x8, #0x28]
ffffff8008a8f5e0:      	sub	w12, w11, #0xa
ffffff8008a8f5e4:      	add	w11, w11, #0xa
ffffff8008a8f5e8:      	cmp	w24, w12
ffffff8008a8f5ec:      	ccmp	w24, w11, #0x0, ge
ffffff8008a8f5f0:      	b.gt	0xffffff8008a8f5ac <fts_input_report_b+0xac>
ffffff8008a8f5f4:      	madd	x9, x23, x13, x21
ffffff8008a8f5f8:      	ldr	w10, [x9, #0xc]
ffffff8008a8f5fc:      	cbz	w10, 0xffffff8008a8f8b0 <fts_input_report_b+0x3b0>
ffffff8008a8f600:      	cmp	w10, #0x2
ffffff8008a8f604:      	b.eq	0xffffff8008a8f8b0 <fts_input_report_b+0x3b0>
ffffff8008a8f608:      	cmp	w10, #0x1
ffffff8008a8f60c:      	b.ne	0xffffff8008a8f904 <fts_input_report_b+0x404>
ffffff8008a8f610:      	ldr	w9, [x20, #0x358]
ffffff8008a8f614:      	b	0xffffff8008a8f8cc <fts_input_report_b+0x3cc>
ffffff8008a8f618:      	madd	x25, x23, x13, x21
ffffff8008a8f61c:      	ldr	w8, [x25, #0xc]!
ffffff8008a8f620:      	orr	w8, w8, #0x2
ffffff8008a8f624:      	cmp	w8, #0x2
ffffff8008a8f628:      	b.ne	0xffffff8008a8f700 <fts_input_report_b+0x200>
ffffff8008a8f62c:      	madd	x19, x23, x13, x21
ffffff8008a8f630:      	mov	w1, #0x3        // =3
ffffff8008a8f634:      	mov	w2, #0x2f       // =47
ffffff8008a8f638:      	mov	x20, x19
ffffff8008a8f63c:      	ldr	w3, [x20, #0x10]!
ffffff8008a8f640:      	ldur	x28, [x29, #-0x10]
ffffff8008a8f644:      	mov	x0, x28
ffffff8008a8f648:      	bl	0xffffff8008a79e18 <input_event>
ffffff8008a8f64c:      	mov	x0, x28
ffffff8008a8f650:      	mov	w1, wzr
ffffff8008a8f654:      	mov	w2, #0x1        // =1
ffffff8008a8f658:      	bl	0xffffff8008a7e9a0 <input_mt_report_slot_state>
ffffff8008a8f65c:      	mov	x21, x19
ffffff8008a8f660:      	mov	x0, x28
ffffff8008a8f664:      	mov	w1, #0x3        // =3
ffffff8008a8f668:      	mov	w2, #0x3a       // =58
ffffff8008a8f66c:      	ldr	w3, [x21, #0x8]!
ffffff8008a8f670:      	bl	0xffffff8008a79e18 <input_event>
ffffff8008a8f674:      	ldr	w3, [x19, #0x14]!
ffffff8008a8f678:      	mov	x0, x28
ffffff8008a8f67c:      	mov	w1, #0x3        // =3
ffffff8008a8f680:      	mov	w2, #0x30       // =48
ffffff8008a8f684:      	bl	0xffffff8008a79e18 <input_event>
ffffff8008a8f688:      	bl	0xffffff80088b6650 <zxw_get_touch_debug>
ffffff8008a8f68c:      	cmp	w0, #0x8
ffffff8008a8f690:      	b.ne	0xffffff8008a8f6b4 <fts_input_report_b+0x1b4>
ffffff8008a8f694:      	ldr	w2, [x20]
ffffff8008a8f698:      	adrp	x0, 0xffffff80099f4000 <f_midi_cin_length+0xc5e8>
ffffff8008a8f69c:      	ldr	w3, [x26]
ffffff8008a8f6a0:      	adrp	x1, 0xffffff80099f4000 <f_midi_cin_length+0xc5e8>
ffffff8008a8f6a4:      	ldr	w4, [x22]
ffffff8008a8f6a8:      	add	x0, x0, #0xae
ffffff8008a8f6ac:      	add	x1, x1, #0xd0
ffffff8008a8f6b0:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8f6b4:      	ldr	w24, [x26]
ffffff8008a8f6b8:      	ldr	w8, [x22]
ffffff8008a8f6bc:      	ldur	w9, [x29, #-0x18]
ffffff8008a8f6c0:      	cbz	w9, 0xffffff8008a8f768 <fts_input_report_b+0x268>
ffffff8008a8f6c4:      	ldr	w9, [sp, #0x14]
ffffff8008a8f6c8:      	cmp	w9, #0x10, lsl #12 // =0x10000
ffffff8008a8f6cc:      	b.lo	0xffffff8008a8f6e0 <fts_input_report_b+0x1e0>
ffffff8008a8f6d0:      	ldr	x9, [sp, #0x20]
ffffff8008a8f6d4:      	ldr	w9, [x9, #0x4c]
ffffff8008a8f6d8:      	subs	w9, w9, w24
ffffff8008a8f6dc:      	csel	w24, w24, w9, lo
ffffff8008a8f6e0:      	ldr	w9, [sp, #0x10]
ffffff8008a8f6e4:      	cbz	w9, 0xffffff8008a8f7a4 <fts_input_report_b+0x2a4>
ffffff8008a8f6e8:      	ldr	x9, [sp, #0x20]
ffffff8008a8f6ec:      	stur	w24, [x29, #-0x18]
ffffff8008a8f6f0:      	ldr	w9, [x9, #0x48]
ffffff8008a8f6f4:      	subs	w9, w9, w8
ffffff8008a8f6f8:      	csel	w27, w8, w9, lo
ffffff8008a8f6fc:      	b	0xffffff8008a8f7bc <fts_input_report_b+0x2bc>
ffffff8008a8f700:      	madd	x19, x23, x13, x21
ffffff8008a8f704:      	ldur	x28, [x29, #-0x10]
ffffff8008a8f708:      	mov	w1, #0x3        // =3
ffffff8008a8f70c:      	mov	w2, #0x2f       // =47
ffffff8008a8f710:      	ldr	w3, [x19, #0x10]
ffffff8008a8f714:      	mov	x0, x28
ffffff8008a8f718:      	bl	0xffffff8008a79e18 <input_event>
ffffff8008a8f71c:      	mov	x0, x28
ffffff8008a8f720:      	mov	w1, wzr
ffffff8008a8f724:      	mov	w2, wzr
ffffff8008a8f728:      	bl	0xffffff8008a7e9a0 <input_mt_report_slot_state>
ffffff8008a8f72c:      	ldr	w2, [x19, #0x10]
ffffff8008a8f730:      	mov	w25, #0x1       // =1
ffffff8008a8f734:      	ldur	w10, [x29, #-0x4]
ffffff8008a8f738:      	ldr	w8, [x20, #0x204]
ffffff8008a8f73c:      	lsl	w9, w25, w2
ffffff8008a8f740:      	bic	w10, w10, w9
ffffff8008a8f744:      	cmp	w8, #0x1
ffffff8008a8f748:      	stur	w10, [x29, #-0x4]
ffffff8008a8f74c:      	b.lt	0xffffff8008a8f898 <fts_input_report_b+0x398>
ffffff8008a8f750:      	adrp	x0, 0xffffff80099f4000 <f_midi_cin_length+0xc5e8>
ffffff8008a8f754:      	adrp	x1, 0xffffff80099f4000 <f_midi_cin_length+0xc5e8>
ffffff8008a8f758:      	add	x0, x0, #0x158
ffffff8008a8f75c:      	add	x1, x1, #0xd0
ffffff8008a8f760:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8f764:      	b	0xffffff8008a8f894 <fts_input_report_b+0x394>
ffffff8008a8f768:      	ldr	w9, [sp, #0x14]
ffffff8008a8f76c:      	cmp	w9, #0x10, lsl #12 // =0x10000
ffffff8008a8f770:      	b.lo	0xffffff8008a8f784 <fts_input_report_b+0x284>
ffffff8008a8f774:      	ldr	x9, [sp, #0x20]
ffffff8008a8f778:      	ldr	w9, [x9, #0x48]
ffffff8008a8f77c:      	subs	w9, w9, w24
ffffff8008a8f780:      	csel	w24, w24, w9, lo
ffffff8008a8f784:      	ldr	w9, [sp, #0x10]
ffffff8008a8f788:      	cbz	w9, 0xffffff8008a8f7b0 <fts_input_report_b+0x2b0>
ffffff8008a8f78c:      	ldr	x9, [sp, #0x20]
ffffff8008a8f790:      	stur	wzr, [x29, #-0x18]
ffffff8008a8f794:      	ldr	w9, [x9, #0x4c]
ffffff8008a8f798:      	subs	w9, w9, w8
ffffff8008a8f79c:      	csel	w8, w8, w9, lo
ffffff8008a8f7a0:      	b	0xffffff8008a8f7b4 <fts_input_report_b+0x2b4>
ffffff8008a8f7a4:      	stur	w24, [x29, #-0x18]
ffffff8008a8f7a8:      	mov	w27, w8
ffffff8008a8f7ac:      	b	0xffffff8008a8f7bc <fts_input_report_b+0x2bc>
ffffff8008a8f7b0:      	stur	wzr, [x29, #-0x18]
ffffff8008a8f7b4:      	mov	w27, w24
ffffff8008a8f7b8:      	mov	w24, w8
ffffff8008a8f7bc:      	mov	x0, x28
ffffff8008a8f7c0:      	mov	w1, #0x3        // =3
ffffff8008a8f7c4:      	mov	w2, #0x35       // =53
ffffff8008a8f7c8:      	mov	w3, w27
ffffff8008a8f7cc:      	bl	0xffffff8008a79e18 <input_event>
ffffff8008a8f7d0:      	mov	x0, x28
ffffff8008a8f7d4:      	mov	w1, #0x3        // =3
ffffff8008a8f7d8:      	mov	w2, #0x36       // =54
ffffff8008a8f7dc:      	mov	w3, w24
ffffff8008a8f7e0:      	bl	0xffffff8008a79e18 <input_event>
ffffff8008a8f7e4:      	bl	0xffffff80088b6650 <zxw_get_touch_debug>
ffffff8008a8f7e8:      	cmp	w0, #0x8
ffffff8008a8f7ec:      	b.ne	0xffffff8008a8f828 <fts_input_report_b+0x328>
ffffff8008a8f7f0:      	ldr	w28, [x20]
ffffff8008a8f7f4:      	bl	0xffffff80088b5e60 <zxw_get_touch_swap>
ffffff8008a8f7f8:      	ldr	x8, [sp, #0x20]
ffffff8008a8f7fc:      	mov	w3, w0
ffffff8008a8f800:      	adrp	x0, 0xffffff80099f4000 <f_midi_cin_length+0xc5e8>
ffffff8008a8f804:      	adrp	x1, 0xffffff80099f4000 <f_midi_cin_length+0xc5e8>
ffffff8008a8f808:      	add	x0, x0, #0xe3
ffffff8008a8f80c:      	add	x1, x1, #0xd0
ffffff8008a8f810:      	mov	w2, w28
ffffff8008a8f814:      	ldur	x28, [x29, #-0x10]
ffffff8008a8f818:      	ldp	w4, w5, [x8, #0x48]
ffffff8008a8f81c:      	mov	w6, w27
ffffff8008a8f820:      	mov	w7, w24
ffffff8008a8f824:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8f828:      	ldr	w2, [x20]
ffffff8008a8f82c:      	mov	w9, #0x1        // =1
ffffff8008a8f830:      	ldur	w10, [x29, #-0x14]
ffffff8008a8f834:      	ldr	x20, [sp, #0x18]
ffffff8008a8f838:      	lsl	w9, w9, w2
ffffff8008a8f83c:      	orr	w10, w9, w10
ffffff8008a8f840:      	ldr	w8, [x20, #0x204]
ffffff8008a8f844:      	stur	w10, [x29, #-0x14]
ffffff8008a8f848:      	ldur	w10, [x29, #-0x4]
ffffff8008a8f84c:      	cmp	w8, #0x1
ffffff8008a8f850:      	orr	w10, w9, w10
ffffff8008a8f854:      	stur	w10, [x29, #-0x4]
ffffff8008a8f858:      	b.le	0xffffff8008a8f884 <fts_input_report_b+0x384>
ffffff8008a8f85c:      	ldr	w3, [x26]
ffffff8008a8f860:      	adrp	x0, 0xffffff80099f4000 <f_midi_cin_length+0xc5e8>
ffffff8008a8f864:      	ldr	w4, [x22]
ffffff8008a8f868:      	adrp	x1, 0xffffff80099f4000 <f_midi_cin_length+0xc5e8>
ffffff8008a8f86c:      	ldr	w5, [x21]
ffffff8008a8f870:      	add	x0, x0, #0x12b
ffffff8008a8f874:      	ldr	w6, [x19]
ffffff8008a8f878:      	add	x1, x1, #0xd0
ffffff8008a8f87c:      	bl	0xffffff8008142ee8 <printk>
ffffff8008a8f880:      	b	0xffffff8008a8f890 <fts_input_report_b+0x390>
ffffff8008a8f884:      	b.ne	0xffffff8008a8f890 <fts_input_report_b+0x390>
ffffff8008a8f888:      	ldr	w8, [x25]
ffffff8008a8f88c:      	cbz	w8, 0xffffff8008a8f85c <fts_input_report_b+0x35c>
ffffff8008a8f890:      	ldr	x21, [sp, #0x8]
ffffff8008a8f894:      	mov	w25, #0x1       // =1
ffffff8008a8f898:      	mov	w13, #0x18      // =24
ffffff8008a8f89c:      	ldrsw	x8, [x20, #0x350]
ffffff8008a8f8a0:      	add	x23, x23, #0x1
ffffff8008a8f8a4:      	cmp	x23, x8
ffffff8008a8f8a8:      	b.lt	0xffffff8008a8f580 <fts_input_report_b+0x80>
ffffff8008a8f8ac:      	b	0xffffff8008a8f95c <fts_input_report_b+0x45c>
ffffff8008a8f8b0:      	ldr	w9, [x20, #0x358]
ffffff8008a8f8b4:      	mov	w11, #0x1       // =1
ffffff8008a8f8b8:      	lsl	w19, w11, w28
ffffff8008a8f8bc:      	tst	w9, w19
ffffff8008a8f8c0:      	b.eq	0xffffff8008a8f90c <fts_input_report_b+0x40c>
ffffff8008a8f8c4:      	cmp	w10, #0x1
ffffff8008a8f8c8:      	b.ne	0xffffff8008a8f904 <fts_input_report_b+0x404>
ffffff8008a8f8cc:      	mov	w10, #0x1       // =1
ffffff8008a8f8d0:      	lsl	w19, w10, w28
ffffff8008a8f8d4:      	tst	w9, w19
ffffff8008a8f8d8:      	b.eq	0xffffff8008a8f904 <fts_input_report_b+0x404>
ffffff8008a8f8dc:      	ldr	x0, [x20, #0x18]
ffffff8008a8f8e0:      	mov	w1, #0x1        // =1
ffffff8008a8f8e4:      	ldr	w2, [x8, #0x18]
ffffff8008a8f8e8:      	mov	w3, wzr
ffffff8008a8f8ec:      	bl	0xffffff8008a79e18 <input_event>
ffffff8008a8f8f0:      	ldr	w8, [x20, #0x358]
ffffff8008a8f8f4:      	adrp	x0, 0xffffff80099f4000 <f_midi_cin_length+0xc5e8>
ffffff8008a8f8f8:      	add	x0, x0, #0x1c1
ffffff8008a8f8fc:      	bic	w8, w8, w19
