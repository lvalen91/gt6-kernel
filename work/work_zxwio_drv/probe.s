
vmlinux54.elf:	file format elf64-littleaarch64

Disassembly of section .kernel:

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
