
/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs/vmlinux54.elf:	file format elf64-littleaarch64

Disassembly of section .kernel:

ffffff8008b9ca68 <msm_csiphy_2phase_lane_config>:
ffffff8008b9ca68:      	stp	x29, x30, [sp, #-0x60]!
ffffff8008b9ca6c:      	stp	x28, x27, [sp, #0x10]
ffffff8008b9ca70:      	mov	x29, sp
ffffff8008b9ca74:      	stp	x26, x25, [sp, #0x20]
ffffff8008b9ca78:      	stp	x24, x23, [sp, #0x30]
ffffff8008b9ca7c:      	stp	x22, x21, [sp, #0x40]
ffffff8008b9ca80:      	stp	x20, x19, [sp, #0x50]
ffffff8008b9ca84:      	ldr	w8, [x0, #0x2c8]
ffffff8008b9ca88:      	mov	x20, x1
ffffff8008b9ca8c:      	ldr	x23, [x0, #0x298]
ffffff8008b9ca90:      	mov	x19, x0
ffffff8008b9ca94:      	ldrh	w21, [x1, #0x2]
ffffff8008b9ca98:      	mov	w22, #0x3421    // =13345
ffffff8008b9ca9c:      	cmp	w8, w22
ffffff8008b9caa0:      	b.ne	0xffffff8008b9cab8 <msm_csiphy_2phase_lane_config+0x50>
ffffff8008b9caa4:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9caa8:      	ldr	w8, [x8, #0x70]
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
ffffff8008b9cb1c:      	ldr	w8, [x8, #0x70]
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
ffffff8008b9cb48:      	ldr	w9, [x8, #0x260]
ffffff8008b9cb4c:      	ldr	w0, [x8, #0x264]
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
ffffff8008b9cbc8:      	ldr	w10, [x9, #0x64]
ffffff8008b9cbcc:      	cmp	w26, w10
ffffff8008b9cbd0:      	mov	w10, #0xe       // =14
ffffff8008b9cbd4:      	csinc	w28, w28, wzr, ne
ffffff8008b9cbd8:      	csel	w21, w10, w11, eq
ffffff8008b9cbdc:      	b	0xffffff8008b9cbe4 <msm_csiphy_2phase_lane_config+0x17c>
ffffff8008b9cbe0:      	ldr	x9, [x19, #0x2d8]
ffffff8008b9cbe4:      	ldr	w10, [x9, #0x230]
ffffff8008b9cbe8:      	and	x27, x8, #0xffff
ffffff8008b9cbec:      	ldr	w0, [x9, #0x234]
ffffff8008b9cbf0:      	add	x9, x23, x10
ffffff8008b9cbf4:      	add	x1, x9, x27
ffffff8008b9cbf8:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cbfc:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cc00:      	ldr	w9, [x8, #0x228]
ffffff8008b9cc04:      	ldr	w0, [x8, #0x22c]
ffffff8008b9cc08:      	add	x8, x23, x9
ffffff8008b9cc0c:      	add	x1, x8, x27
ffffff8008b9cc10:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cc14:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cc18:      	ldr	w9, [x8, #0x238]
ffffff8008b9cc1c:      	ldr	w0, [x8, #0x23c]
ffffff8008b9cc20:      	add	x8, x23, x9
ffffff8008b9cc24:      	add	x1, x8, x27
ffffff8008b9cc28:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cc2c:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cc30:      	mov	w0, w21
ffffff8008b9cc34:      	ldr	w8, [x8, #0x1f0]
ffffff8008b9cc38:      	add	x8, x23, x8
ffffff8008b9cc3c:      	add	x1, x8, x27
ffffff8008b9cc40:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cc44:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cc48:      	ldr	w9, [x8, #0x248]
ffffff8008b9cc4c:      	ldr	w0, [x8, #0x24c]
ffffff8008b9cc50:      	add	x8, x23, x9
ffffff8008b9cc54:      	add	x1, x8, x27
ffffff8008b9cc58:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cc5c:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cc60:      	ldr	w9, [x8, #0x208]
ffffff8008b9cc64:      	ldr	w0, [x8, #0x20c]
ffffff8008b9cc68:      	add	x8, x23, x9
ffffff8008b9cc6c:      	add	x1, x8, x27
ffffff8008b9cc70:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cc74:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cc78:      	ldrb	w0, [x20, #0x1]
ffffff8008b9cc7c:      	ldr	w8, [x8, #0x210]
ffffff8008b9cc80:      	add	x8, x23, x8
ffffff8008b9cc84:      	add	x1, x8, x27
ffffff8008b9cc88:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cc8c:      	ldr	x9, [x19, #0x2d8]
ffffff8008b9cc90:      	cbz	w28, 0xffffff8008b9ccb4 <msm_csiphy_2phase_lane_config+0x24c>
ffffff8008b9cc94:      	ldr	w8, [x9, #0x268]
ffffff8008b9cc98:      	ldr	w0, [x9, #0x26c]
ffffff8008b9cc9c:      	add	x1, x23, x8
ffffff8008b9cca0:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cca4:      	ldr	x9, [x19, #0x2d8]
ffffff8008b9cca8:      	add	x8, x9, #0x21c
ffffff8008b9ccac:      	add	x9, x9, #0x218
ffffff8008b9ccb0:      	b	0xffffff8008b9ccbc <msm_csiphy_2phase_lane_config+0x254>
ffffff8008b9ccb4:      	add	x8, x9, #0x204
ffffff8008b9ccb8:      	add	x9, x9, #0x200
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
ffffff8008b9cd00:      	ldr	w0, [x8, #0x224]
ffffff8008b9cd04:      	ldr	w8, [x8, #0x220]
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
ffffff8008b9cd3c:      	ldr	w0, [x8, #0x244]
ffffff8008b9cd40:      	ldr	w8, [x8, #0x240]
ffffff8008b9cd44:      	add	x8, x23, x8
ffffff8008b9cd48:      	add	x1, x8, x27
ffffff8008b9cd4c:      	bl	0xffffff8008b823d8 <msm_camera_io_w> ; msm_camera_io_w
ffffff8008b9cd50:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9cd54:      	ldr	w9, [x8, #0x250]
ffffff8008b9cd58:      	ldr	w0, [x8, #0x254]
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
ffffff8008b9cda8:      	ldr	w10, [x8, #0x1f8]
ffffff8008b9cdac:      	ldr	w0, [x8, #0x1fc]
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
