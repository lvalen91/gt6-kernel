
/Volumes/stuff/projects/GT6_capture_20261209/software/re_drivers/inputs/vmlinux54.elf:	file format elf64-littleaarch64

Disassembly of section .kernel:

ffffff8008b99eb8 <csiphy_probe>:
ffffff8008b99eb8:      	sub	sp, sp, #0x70
ffffff8008b99ebc:      	stp	x29, x30, [sp, #0x10]
ffffff8008b99ec0:      	add	x29, sp, #0x10
ffffff8008b99ec4:      	stp	x28, x27, [sp, #0x20]
ffffff8008b99ec8:      	stp	x26, x25, [sp, #0x30]
ffffff8008b99ecc:      	stp	x24, x23, [sp, #0x40]
ffffff8008b99ed0:      	stp	x22, x21, [sp, #0x50]
ffffff8008b99ed4:      	stp	x20, x19, [sp, #0x60]
ffffff8008b99ed8:      	adrp	x20, 0xffffff8009add000 <iw_priv_type_size+0xc73>
ffffff8008b99edc:      	mov	w21, #0x80c0    // =32960
ffffff8008b99ee0:      	add	x20, x20, #0x5f0 ; =ffffff8009add5f0 kmalloc_caches ''
ffffff8008b99ee4:      	mov	x24, x0
ffffff8008b99ee8:      	movk	w21, #0x140, lsl #16
ffffff8008b99eec:      	mov	w2, #0x5b0      // =1456
ffffff8008b99ef0:      	mov	w1, w21
ffffff8008b99ef4:      	ldr	x0, [x20, #0x58] ; [ffffff8009add648 kmalloc_caches+0x58]
ffffff8008b99ef8:      	bl	0xffffff8008260708 <kmem_cache_alloc_trace> ; kmem_cache_alloc_trace
ffffff8008b99efc:      	cbz	x0, 0xffffff8008b9a044 <csiphy_probe+0x18c>
ffffff8008b99f00:      	mov	x19, x0
ffffff8008b99f04:      	ldr	x0, [x20, #0x58] ; [ffffff8009add648 kmalloc_caches+0x58]
ffffff8008b99f08:      	mov	w2, #0x778      // =1912
ffffff8008b99f0c:      	mov	w1, w21
ffffff8008b99f10:      	str	wzr, [x19, #0x550]
ffffff8008b99f14:      	str	xzr, [x19, #0x2d8]
ffffff8008b99f18:      	bl	0xffffff8008260708 <kmem_cache_alloc_trace> ; kmem_cache_alloc_trace
ffffff8008b99f1c:      	str	x0, [x19, #0x2d8]
ffffff8008b99f20:      	cbz	x0, 0xffffff8008b9a04c <csiphy_probe+0x194>
ffffff8008b99f24:      	add	x21, x19, #0x8
ffffff8008b99f28:      	adrp	x1, 0xffffff80095fa000 <camera_v4l2_ioctl_ops+0x258>
ffffff8008b99f2c:      	add	x1, x1, #0x5b8 ; =ffffff80095fa5b8 msm_csiphy_subdev_ops ''
ffffff8008b99f30:      	mov	x0, x21
ffffff8008b99f34:      	bl	0xffffff8008ae4488 <v4l2_subdev_init> ; v4l2_subdev_init
ffffff8008b99f38:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b99f3c:      	adrp	x2, 0xffffff800a2df000 <msm_v4l2_pm_qos_request+0xd8>
ffffff8008b99f40:      	add	x0, x19, #0x2a8
ffffff8008b99f44:      	add	x1, x1, #0x2d6 ; =ffffff8009a2c2d6 statistics_mode+0x738e '&new_csiphy_dev->mutex'
ffffff8008b99f48:      	add	x2, x2, #0x1d8 ; =ffffff800a2df1d8 csiphy_probe.__key ''
ffffff8008b99f4c:      	str	x19, [x19, #0xf0]
ffffff8008b99f50:      	str	x21, [x24, #0xa8]
ffffff8008b99f54:      	bl	0xffffff800813b300 <__mutex_init> ; __mutex_init
ffffff8008b99f58:      	ldr	x0, [x24, #0x288]
ffffff8008b99f5c:      	cbz	x0, 0xffffff8008b99f78 <csiphy_probe+0xc0>
ffffff8008b99f60:      	adrp	x1, 0xffffff8009937000 <pcix_bus_speed+0x9455>
ffffff8008b99f64:      	add	x2, x24, #0x8
ffffff8008b99f68:      	add	x1, x1, #0x4c2 ; =ffffff80099374c2 pcix_bus_speed+0x9917 'cell-index'
ffffff8008b99f6c:      	mov	w3, #0x1        // =1
ffffff8008b99f70:      	mov	x4, xzr
ffffff8008b99f74:      	bl	0xffffff8008cf8870 <of_property_read_variable_u32_array> ; of_property_read_variable_u32_array
ffffff8008b99f78:      	ldr	w8, [x19, #0xa4]
ffffff8008b99f7c:      	adrp	x9, 0xffffff80095fa000 <camera_v4l2_ioctl_ops+0x258>
ffffff8008b99f80:      	adrp	x2, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b99f84:      	add	x9, x9, #0x5f8 ; =ffffff80095fa5f8 msm_csiphy_internal_ops ''
ffffff8008b99f88:      	add	x0, x19, #0xc8
ffffff8008b99f8c:      	add	x2, x2, #0x2cb ; =ffffff8009a2c2cb statistics_mode+0x7383 'msm_csiphy'
ffffff8008b99f90:      	mov	w1, #0x20       // =32
ffffff8008b99f94:      	str	x24, [x19]
ffffff8008b99f98:      	orr	w8, w8, #0x4
ffffff8008b99f9c:      	str	x9, [x19, #0xb8]
ffffff8008b99fa0:      	str	w8, [x19, #0xa4]
ffffff8008b99fa4:      	bl	0xffffff80091e7290 <snprintf> ; snprintf
ffffff8008b99fa8:      	mov	x0, x21
ffffff8008b99fac:      	mov	w1, wzr
ffffff8008b99fb0:      	mov	x2, xzr
ffffff8008b99fb4:      	bl	0xffffff8008ad2648 <media_entity_pads_init> ; media_entity_pads_init
ffffff8008b99fb8:      	mov	w8, #0xf00      // =3840
ffffff8008b99fbc:      	mov	w9, #0x4        // =4
ffffff8008b99fc0:      	movk	w8, #0x1, lsl #16
ffffff8008b99fc4:      	movk	w9, #0x2, lsl #16
ffffff8008b99fc8:      	mov	x0, x21
ffffff8008b99fcc:      	str	w8, [x19, #0x34]
ffffff8008b99fd0:      	str	w9, [x19, #0x140]
ffffff8008b99fd4:      	bl	0xffffff8008b8ac88 <msm_sd_register> ; msm_sd_register
ffffff8008b99fd8:      	mov	w8, #0x800      // =2048
ffffff8008b99fdc:      	ldr	x9, [x19]
ffffff8008b99fe0:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b99fe4:      	add	x1, x1, #0x2ed ; =ffffff8009a2c2ed statistics_mode+0x73a5 'qcom,csiphy-v2.0'
ffffff8008b99fe8:      	strh	w8, [x19, #0x55c]
ffffff8008b99fec:      	ldr	x0, [x9, #0x288] ; [ffffff80095fa880 csiphy_v3_4_2_3ph+0x38]
ffffff8008b99ff0:      	bl	0xffffff8008cf5138 <of_device_is_compatible> ; of_device_is_compatible
ffffff8008b99ff4:      	cbz	w0, 0xffffff8008b9a05c <csiphy_probe+0x1a4>
ffffff8008b99ff8:      	adrp	x9, 0xffffff80095fa000 <camera_v4l2_ioctl_ops+0x258>
ffffff8008b99ffc:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9a000:      	add	x9, x9, #0x618 ; =ffffff80095fa618 csiphy_v2_0 ''
ffffff8008b9a004:      	ldp	x11, x10, [x9]
ffffff8008b9a008:      	ldp	x12, x13, [x9, #0x20]
ffffff8008b9a00c:      	stp	x11, x10, [x8]
ffffff8008b9a010:      	ldp	x10, x11, [x9, #0x10]
ffffff8008b9a014:      	stp	x12, x13, [x8, #0x20]
ffffff8008b9a018:      	ldp	x12, x13, [x9, #0x40]
ffffff8008b9a01c:      	stp	x10, x11, [x8, #0x10]
ffffff8008b9a020:      	ldp	x10, x11, [x9, #0x30]
ffffff8008b9a024:      	stp	x12, x13, [x8, #0x40]
ffffff8008b9a028:      	ldp	x12, x13, [x9, #0x60]
ffffff8008b9a02c:      	ldp	x14, x9, [x9, #0x50]
ffffff8008b9a030:      	stp	x10, x11, [x8, #0x30]
ffffff8008b9a034:      	stp	x12, x13, [x8, #0x60]
ffffff8008b9a038:      	stp	x14, x9, [x8, #0x50]
ffffff8008b9a03c:      	str	wzr, [x19, #0x2cc]
ffffff8008b9a040:      	b	0xffffff8008b9a178 <csiphy_probe+0x2c0>
ffffff8008b9a044:      	mov	w21, #-0xc      // =-12
ffffff8008b9a048:      	b	0xffffff8008b9a238 <csiphy_probe+0x380>
ffffff8008b9a04c:      	mov	x0, x19
ffffff8008b9a050:      	bl	0xffffff8008262de8 <kfree> ; kfree
ffffff8008b9a054:      	mov	w21, #-0xc      // =-12
ffffff8008b9a058:      	b	0xffffff8008b9a238 <csiphy_probe+0x380>
ffffff8008b9a05c:      	ldr	x8, [x19]
ffffff8008b9a060:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a064:      	add	x1, x1, #0x2fe ; =ffffff8009a2c2fe statistics_mode+0x73b6 'qcom,csiphy-v2.2'
ffffff8008b9a068:      	ldr	x0, [x8, #0x288]
ffffff8008b9a06c:      	bl	0xffffff8008cf5138 <of_device_is_compatible> ; of_device_is_compatible
ffffff8008b9a070:      	cbz	w0, 0xffffff8008b9a0b8 <csiphy_probe+0x200>
ffffff8008b9a074:      	adrp	x9, 0xffffff80095fa000 <camera_v4l2_ioctl_ops+0x258>
ffffff8008b9a078:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9a07c:      	add	x9, x9, #0x688 ; =ffffff80095fa688 csiphy_v2_2 ''
ffffff8008b9a080:      	ldp	x11, x10, [x9]
ffffff8008b9a084:      	ldp	x12, x13, [x9, #0x20]
ffffff8008b9a088:      	stp	x11, x10, [x8]
ffffff8008b9a08c:      	ldp	x10, x11, [x9, #0x10]
ffffff8008b9a090:      	stp	x12, x13, [x8, #0x20]
ffffff8008b9a094:      	ldp	x12, x13, [x9, #0x40]
ffffff8008b9a098:      	stp	x10, x11, [x8, #0x10]
ffffff8008b9a09c:      	ldp	x10, x11, [x9, #0x30]
ffffff8008b9a0a0:      	stp	x12, x13, [x8, #0x40]
ffffff8008b9a0a4:      	ldp	x12, x13, [x9, #0x60]
ffffff8008b9a0a8:      	ldp	x14, x9, [x9, #0x50]
ffffff8008b9a0ac:      	stp	x10, x11, [x8, #0x30]
ffffff8008b9a0b0:      	mov	w10, #0x1       // =1
ffffff8008b9a0b4:      	b	0xffffff8008b9a16c <csiphy_probe+0x2b4>
ffffff8008b9a0b8:      	ldr	x8, [x19]
ffffff8008b9a0bc:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a0c0:      	add	x1, x1, #0x30f ; =ffffff8009a2c30f statistics_mode+0x73c7 'qcom,csiphy-v3.0'
ffffff8008b9a0c4:      	ldr	x0, [x8, #0x288]
ffffff8008b9a0c8:      	bl	0xffffff8008cf5138 <of_device_is_compatible> ; of_device_is_compatible
ffffff8008b9a0cc:      	cbz	w0, 0xffffff8008b9a114 <csiphy_probe+0x25c>
ffffff8008b9a0d0:      	adrp	x9, 0xffffff80095fa000 <camera_v4l2_ioctl_ops+0x258>
ffffff8008b9a0d4:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9a0d8:      	add	x9, x9, #0x6f8 ; =ffffff80095fa6f8 csiphy_v3_0 ''
ffffff8008b9a0dc:      	ldp	x11, x10, [x9]
ffffff8008b9a0e0:      	ldp	x12, x13, [x9, #0x20]
ffffff8008b9a0e4:      	stp	x11, x10, [x8]
ffffff8008b9a0e8:      	ldp	x10, x11, [x9, #0x10]
ffffff8008b9a0ec:      	stp	x12, x13, [x8, #0x20]
ffffff8008b9a0f0:      	ldp	x12, x13, [x9, #0x40]
ffffff8008b9a0f4:      	stp	x10, x11, [x8, #0x10]
ffffff8008b9a0f8:      	ldp	x10, x11, [x9, #0x30]
ffffff8008b9a0fc:      	stp	x12, x13, [x8, #0x40]
ffffff8008b9a100:      	ldp	x12, x13, [x9, #0x60]
ffffff8008b9a104:      	ldp	x14, x9, [x9, #0x50]
ffffff8008b9a108:      	stp	x10, x11, [x8, #0x30]
ffffff8008b9a10c:      	mov	w10, #0x10      // =16
ffffff8008b9a110:      	b	0xffffff8008b9a16c <csiphy_probe+0x2b4>
ffffff8008b9a114:      	ldr	x8, [x19]
ffffff8008b9a118:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a11c:      	add	x1, x1, #0x320 ; =ffffff8009a2c320 statistics_mode+0x73d8 'qcom,csiphy-v3.1'
ffffff8008b9a120:      	ldr	x0, [x8, #0x288]
ffffff8008b9a124:      	bl	0xffffff8008cf5138 <of_device_is_compatible> ; of_device_is_compatible
ffffff8008b9a128:      	cbz	w0, 0xffffff8008b9a4dc <csiphy_probe+0x624>
ffffff8008b9a12c:      	adrp	x9, 0xffffff80095fa000 <camera_v4l2_ioctl_ops+0x258>
ffffff8008b9a130:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9a134:      	add	x9, x9, #0x768 ; =ffffff80095fa768 csiphy_v3_1 ''
ffffff8008b9a138:      	ldp	x11, x10, [x9]
ffffff8008b9a13c:      	ldp	x12, x13, [x9, #0x20]
ffffff8008b9a140:      	stp	x11, x10, [x8]
ffffff8008b9a144:      	ldp	x10, x11, [x9, #0x10]
ffffff8008b9a148:      	stp	x12, x13, [x8, #0x20]
ffffff8008b9a14c:      	ldp	x12, x13, [x9, #0x40]
ffffff8008b9a150:      	stp	x10, x11, [x8, #0x10]
ffffff8008b9a154:      	ldp	x10, x11, [x9, #0x30]
ffffff8008b9a158:      	stp	x12, x13, [x8, #0x40]
ffffff8008b9a15c:      	ldp	x12, x13, [x9, #0x60]
ffffff8008b9a160:      	ldp	x14, x9, [x9, #0x50]
ffffff8008b9a164:      	stp	x10, x11, [x8, #0x30]
ffffff8008b9a168:      	mov	w10, #0x31      // =49
ffffff8008b9a16c:      	stp	x12, x13, [x8, #0x60]
ffffff8008b9a170:      	stp	x14, x9, [x8, #0x50]
ffffff8008b9a174:      	str	w10, [x19, #0x2cc]
ffffff8008b9a178:      	ldr	x0, [x24, #0x288]
ffffff8008b9a17c:      	add	x1, x19, #0x568
ffffff8008b9a180:      	add	x2, x19, #0x598
ffffff8008b9a184:      	bl	0xffffff8008b982b0 <msm_camera_get_dt_vreg_data> ; msm_camera_get_dt_vreg_data
ffffff8008b9a188:      	tbnz	w0, #0x1f, 0xffffff8008b9a1ec <csiphy_probe+0x334>
ffffff8008b9a18c:      	ldr	x0, [x19]
ffffff8008b9a190:      	add	x21, x19, #0x2f0
ffffff8008b9a194:      	add	x23, x19, #0x2e8
ffffff8008b9a198:      	add	x22, x19, #0x2e0
ffffff8008b9a19c:      	mov	x1, x21
ffffff8008b9a1a0:      	mov	x2, x23
ffffff8008b9a1a4:      	mov	x3, x22
ffffff8008b9a1a8:      	bl	0xffffff8008b880e0 <msm_camera_get_clk_info> ; msm_camera_get_clk_info
ffffff8008b9a1ac:      	tbnz	w0, #0x1f, 0xffffff8008b9a1f8 <csiphy_probe+0x340>
ffffff8008b9a1b0:      	ldr	x2, [x22]
ffffff8008b9a1b4:      	cmp	x2, #0x10
ffffff8008b9a1b8:      	b.ls	0xffffff8008b9a25c <csiphy_probe+0x3a4>
ffffff8008b9a1bc:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a1c0:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a1c4:      	add	x0, x0, #0x792 ; =ffffff8009a2c792 statistics_mode+0x784a ''
ffffff8008b9a1c8:      	add	x1, x1, #0x77a ; =ffffff8009a2c77a statistics_mode+0x7832 'msm_csiphy_get_clk_info'
ffffff8008b9a1cc:      	mov	w3, #0x10       // =16
ffffff8008b9a1d0:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9a1d4:      	ldr	x0, [x19]
ffffff8008b9a1d8:      	mov	x1, x21
ffffff8008b9a1dc:      	ldr	w3, [x19, #0x2e0]
ffffff8008b9a1e0:      	mov	x2, x23
ffffff8008b9a1e4:      	bl	0xffffff8008b888c0 <msm_camera_put_clk_info> ; msm_camera_put_clk_info
ffffff8008b9a1e8:      	b	0xffffff8008b9a210 <csiphy_probe+0x358>
ffffff8008b9a1ec:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a1f0:      	add	x0, x0, #0x3f5 ; =ffffff8009a2c3f5 statistics_mode+0x74ad ''
ffffff8008b9a1f4:      	b	0xffffff8008b9a218 <csiphy_probe+0x360>
ffffff8008b9a1f8:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a1fc:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a200:      	add	x0, x0, #0x769 ; =ffffff8009a2c769 statistics_mode+0x7821 ''
ffffff8008b9a204:      	mov	w2, #0x8c5      // =2245
ffffff8008b9a208:      	add	x1, x1, #0x77a ; =ffffff8009a2c77a statistics_mode+0x7832 'msm_csiphy_get_clk_info'
ffffff8008b9a20c:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9a210:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a214:      	add	x0, x0, #0x419 ; =ffffff8009a2c419 statistics_mode+0x74d1 ''
ffffff8008b9a218:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a21c:      	add	x1, x1, #0x3e8 ; =ffffff8009a2c3e8 statistics_mode+0x74a0 'csiphy_probe'
ffffff8008b9a220:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9a224:      	mov	w21, #-0xe      // =-14
ffffff8008b9a228:      	ldr	x0, [x19, #0x2d8]
ffffff8008b9a22c:      	bl	0xffffff8008262de8 <kfree> ; kfree
ffffff8008b9a230:      	mov	x0, x19
ffffff8008b9a234:      	bl	0xffffff8008262de8 <kfree> ; kfree
ffffff8008b9a238:      	mov	w0, w21
ffffff8008b9a23c:      	ldp	x20, x19, [sp, #0x60]
ffffff8008b9a240:      	ldp	x22, x21, [sp, #0x50]
ffffff8008b9a244:      	ldp	x24, x23, [sp, #0x40]
ffffff8008b9a248:      	ldp	x26, x25, [sp, #0x30]
ffffff8008b9a24c:      	ldp	x28, x27, [sp, #0x20]
ffffff8008b9a250:      	ldp	x29, x30, [sp, #0x10]
ffffff8008b9a254:      	add	sp, sp, #0x70
ffffff8008b9a258:      	ret
ffffff8008b9a25c:      	cbz	x2, 0xffffff8008b9a37c <csiphy_probe+0x4c4>
ffffff8008b9a260:      	str	x24, [sp, #0x8]
ffffff8008b9a264:      	adrp	x23, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a268:      	adrp	x24, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a26c:      	mov	w26, wzr
ffffff8008b9a270:      	mov	x25, xzr
ffffff8008b9a274:      	add	x23, x23, #0x757 ; =ffffff8009a2c757 statistics_mode+0x780f 'csiphy_3p_clk_src'
ffffff8008b9a278:      	mov	w27, #0x1       // =1
ffffff8008b9a27c:      	mov	w28, #0x18      // =24
ffffff8008b9a280:      	add	x24, x24, #0x748 ; =ffffff8009a2c748 statistics_mode+0x7800 'csi_phy_3p_clk'
ffffff8008b9a284:      	b	0xffffff8008b9a2b8 <csiphy_probe+0x400>
ffffff8008b9a288:      	madd	x8, x25, x28, x9
ffffff8008b9a28c:      	str	x0, [x19, #0x510]
ffffff8008b9a290:      	ldr	x9, [x19, #0x2e8]
ffffff8008b9a294:      	ldr	x8, [x8, #0x8]
ffffff8008b9a298:      	str	x8, [x19, #0x518]
ffffff8008b9a29c:      	ldr	x8, [x9, x25, lsl #3]
ffffff8008b9a2a0:      	str	x8, [x19, #0x500]
ffffff8008b9a2a4:      	ldr	x8, [x22]
ffffff8008b9a2a8:      	sxtw	x25, w27
ffffff8008b9a2ac:      	add	w27, w27, #0x1
ffffff8008b9a2b0:      	cmp	x8, x25
ffffff8008b9a2b4:      	b.ls	0xffffff8008b9a370 <csiphy_probe+0x4b8>
ffffff8008b9a2b8:      	ldr	x8, [x21]
ffffff8008b9a2bc:      	add	x9, x25, x25, lsl #1
ffffff8008b9a2c0:      	lsl	x20, x9, #3
ffffff8008b9a2c4:      	mov	x1, x23
ffffff8008b9a2c8:      	ldr	x0, [x8, x20]
ffffff8008b9a2cc:      	bl	0xffffff80091d4eec <strcmp> ; strcmp
ffffff8008b9a2d0:      	ldr	x9, [x21]
ffffff8008b9a2d4:      	mov	w8, w0
ffffff8008b9a2d8:      	ldr	x0, [x9, x20]
ffffff8008b9a2dc:      	cbz	w8, 0xffffff8008b9a288 <csiphy_probe+0x3d0>
ffffff8008b9a2e0:      	mov	x1, x24
ffffff8008b9a2e4:      	bl	0xffffff80091d4eec <strcmp> ; strcmp
ffffff8008b9a2e8:      	ldr	x9, [x21]
ffffff8008b9a2ec:      	mul	x10, x25, x28
ffffff8008b9a2f0:      	mov	w8, w0
ffffff8008b9a2f4:      	ldr	x0, [x9, x10]
ffffff8008b9a2f8:      	cbz	w8, 0xffffff8008b9a350 <csiphy_probe+0x498>
ffffff8008b9a2fc:      	umaddl	x20, w26, w28, x19
ffffff8008b9a300:      	mov	w10, w26
ffffff8008b9a304:      	madd	x8, x25, x28, x9
ffffff8008b9a308:      	ldr	x9, [x19, #0x2e8]
ffffff8008b9a30c:      	lsl	x10, x10, #3
ffffff8008b9a310:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a314:      	add	x1, x1, #0x7b6 ; =ffffff8009a2c7b6 statistics_mode+0x786e 'csiphy_timer_src_clk'
ffffff8008b9a318:      	str	x0, [x20, #0x380] ; [ffffff8009add970 capability_hooks+0x148]
ffffff8008b9a31c:      	ldr	x8, [x8, #0x8]
ffffff8008b9a320:      	str	x8, [x20, #0x388] ; [ffffff8009add978 capability_hooks+0x150]
ffffff8008b9a324:      	ldr	x8, [x9, x10]
ffffff8008b9a328:      	add	x9, x19, x10
ffffff8008b9a32c:      	str	x8, [x9, #0x300] ; [ffffff80095faa68 csiphy_v3_4_2_3ph+0x220]
ffffff8008b9a330:      	bl	0xffffff80091d4eec <strcmp> ; strcmp
ffffff8008b9a334:      	cbnz	w0, 0xffffff8008b9a348 <csiphy_probe+0x490>
ffffff8008b9a338:      	add	x8, x20, #0x388 ; =ffffff8009add978 capability_hooks+0x150 ''
ffffff8008b9a33c:      	ldr	x8, [x8]
ffffff8008b9a340:      	str	w26, [x19, #0x554]
ffffff8008b9a344:      	str	w8, [x19, #0x558]
ffffff8008b9a348:      	add	w26, w26, #0x1
ffffff8008b9a34c:      	b	0xffffff8008b9a2a4 <csiphy_probe+0x3ec>
ffffff8008b9a350:      	madd	x8, x25, x28, x9
ffffff8008b9a354:      	str	x0, [x19, #0x528]
ffffff8008b9a358:      	ldr	x9, [x19, #0x2e8]
ffffff8008b9a35c:      	ldr	x8, [x8, #0x8] ; [ffffff8009add980 capability_hooks+0x158]
ffffff8008b9a360:      	str	x8, [x19, #0x530]
ffffff8008b9a364:      	ldr	x8, [x9, x25, lsl #3]
ffffff8008b9a368:      	str	x8, [x19, #0x508]
ffffff8008b9a36c:      	b	0xffffff8008b9a2a4 <csiphy_probe+0x3ec>
ffffff8008b9a370:      	ldr	x24, [sp, #0x8]
ffffff8008b9a374:      	str	w26, [x19, #0x2f8]
ffffff8008b9a378:      	b	0xffffff8008b9a380 <csiphy_probe+0x4c8>
ffffff8008b9a37c:      	str	wzr, [x19, #0x2f8]
ffffff8008b9a380:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a384:      	mov	x0, x24
ffffff8008b9a388:      	add	x1, x1, #0x2cf ; =ffffff8009a2c2cf statistics_mode+0x7387 'csiphy'
ffffff8008b9a38c:      	mov	w2, #0x1        // =1
ffffff8008b9a390:      	bl	0xffffff8008b89290 <msm_camera_get_reg_base> ; msm_camera_get_reg_base
ffffff8008b9a394:      	str	x0, [x19, #0x298]
ffffff8008b9a398:      	cbz	x0, 0xffffff8008b9a458 <csiphy_probe+0x5a0>
ffffff8008b9a39c:      	ldr	w8, [x19, #0x2cc]
ffffff8008b9a3a0:      	cmp	w8, #0x10
ffffff8008b9a3a4:      	b.lo	0xffffff8008b9a3d8 <csiphy_probe+0x520>
ffffff8008b9a3a8:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a3ac:      	mov	x0, x24
ffffff8008b9a3b0:      	add	x1, x1, #0x440 ; =ffffff8009a2c440 statistics_mode+0x74f8 'csiphy_clk_mux'
ffffff8008b9a3b4:      	mov	w2, #0x1        // =1
ffffff8008b9a3b8:      	bl	0xffffff8008b89290 <msm_camera_get_reg_base> ; msm_camera_get_reg_base
ffffff8008b9a3bc:      	str	x0, [x19, #0x2a0]
ffffff8008b9a3c0:      	cbnz	x0, 0xffffff8008b9a3d8 <csiphy_probe+0x520>
ffffff8008b9a3c4:      	adrp	x0, 0xffffff8009a2a000 <statistics_mode+0x50b8>
ffffff8008b9a3c8:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a3cc:      	add	x0, x0, #0x187 ; =ffffff8009a2a187 statistics_mode+0x523f ''
ffffff8008b9a3d0:      	add	x1, x1, #0x3e8 ; =ffffff8009a2c3e8 statistics_mode+0x74a0 'csiphy_probe'
ffffff8008b9a3d4:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9a3d8:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a3dc:      	mov	x0, x24
ffffff8008b9a3e0:      	add	x1, x1, #0x2cf ; =ffffff8009a2c2cf statistics_mode+0x7387 'csiphy'
ffffff8008b9a3e4:      	bl	0xffffff8008b890c8 <msm_camera_get_irq> ; msm_camera_get_irq
ffffff8008b9a3e8:      	str	x0, [x19, #0x290]
ffffff8008b9a3ec:      	cbz	x0, 0xffffff8008b9a474 <csiphy_probe+0x5bc>
ffffff8008b9a3f0:      	adrp	x2, 0xffffff8008b9a000 <csiphy_probe+0x148>
ffffff8008b9a3f4:      	adrp	x4, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a3f8:      	mov	x1, x0
ffffff8008b9a3fc:      	add	x2, x2, #0x978 ; =ffffff8008b9a978 msm_csiphy_irq ''
ffffff8008b9a400:      	add	x4, x4, #0x2cf ; =ffffff8009a2c2cf statistics_mode+0x7387 'csiphy'
ffffff8008b9a404:      	mov	x0, x24
ffffff8008b9a408:      	mov	w3, #0x1        // =1
ffffff8008b9a40c:      	mov	x5, x19
ffffff8008b9a410:      	mov	w22, #0x1       // =1
ffffff8008b9a414:      	bl	0xffffff8008b89110 <msm_camera_register_irq> ; msm_camera_register_irq
ffffff8008b9a418:      	tbnz	w0, #0x1f, 0xffffff8008b9a484 <csiphy_probe+0x5cc>
ffffff8008b9a41c:      	ldr	x0, [x19, #0x290]
ffffff8008b9a420:      	mov	w1, wzr
ffffff8008b9a424:      	bl	0xffffff8008b891f0 <msm_camera_enable_irq> ; msm_camera_enable_irq
ffffff8008b9a428:      	adrp	x20, 0xffffff800a2df000 <msm_v4l2_pm_qos_request+0xd8>
ffffff8008b9a42c:      	add	x20, x20, #0x1e0 ; =ffffff800a2df1e0 msm_csiphy_v4l2_subdev_fops ''
ffffff8008b9a430:      	mov	x0, x20
ffffff8008b9a434:      	bl	0xffffff8008b8a848 <msm_cam_copy_v4l2_subdev_fops> ; msm_cam_copy_v4l2_subdev_fops
ffffff8008b9a438:      	ldr	x8, [x19, #0x100]
ffffff8008b9a43c:      	adrp	x9, 0xffffff8008b9a000 <csiphy_probe+0x148>
ffffff8008b9a440:      	add	x9, x9, #0xcf0 ; =ffffff8008b9acf0 msm_csiphy_subdev_fops_ioctl ''
ffffff8008b9a444:      	mov	w21, wzr
ffffff8008b9a448:      	str	x9, [x20, #0x28] ; [ffffff800a2df208 msm_csiphy_v4l2_subdev_fops+0x28]
ffffff8008b9a44c:      	str	x20, [x8, #0x1a8] ; [ffffff8009addb20 security_hook_heads+0x28]
ffffff8008b9a450:      	str	w22, [x19, #0x2d0]
ffffff8008b9a454:      	b	0xffffff8008b9a238 <csiphy_probe+0x380>
ffffff8008b9a458:      	adrp	x0, 0xffffff8009a2a000 <statistics_mode+0x50b8>
ffffff8008b9a45c:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a460:      	add	x0, x0, #0x187 ; =ffffff8009a2a187 statistics_mode+0x523f ''
ffffff8008b9a464:      	add	x1, x1, #0x3e8 ; =ffffff8009a2c3e8 statistics_mode+0x74a0 'csiphy_probe'
ffffff8008b9a468:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9a46c:      	mov	w21, #-0x13     // =-19
ffffff8008b9a470:      	b	0xffffff8008b9a228 <csiphy_probe+0x370>
ffffff8008b9a474:      	adrp	x0, 0xffffff8009a2a000 <statistics_mode+0x50b8>
ffffff8008b9a478:      	mov	w21, #-0x13     // =-19
ffffff8008b9a47c:      	add	x0, x0, #0x19f ; =ffffff8009a2a19f statistics_mode+0x5257 ''
ffffff8008b9a480:      	b	0xffffff8008b9a490 <csiphy_probe+0x5d8>
ffffff8008b9a484:      	adrp	x0, 0xffffff8009a2a000 <statistics_mode+0x50b8>
ffffff8008b9a488:      	mov	w21, #-0x10     // =-16
ffffff8008b9a48c:      	add	x0, x0, #0x1b7 ; =ffffff8009a2a1b7 statistics_mode+0x526f ''
ffffff8008b9a490:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a494:      	add	x1, x1, #0x3e8 ; =ffffff8009a2c3e8 statistics_mode+0x74a0 'csiphy_probe'
ffffff8008b9a498:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9a49c:      	ldr	w8, [x19, #0x2cc]
ffffff8008b9a4a0:      	cmp	w8, #0x10
ffffff8008b9a4a4:      	b.lo	0xffffff8008b9a4c0 <csiphy_probe+0x608>
ffffff8008b9a4a8:      	ldr	x1, [x19, #0x2a0]
ffffff8008b9a4ac:      	adrp	x2, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a4b0:      	add	x2, x2, #0x440 ; =ffffff8009a2c440 statistics_mode+0x74f8 'csiphy_clk_mux'
ffffff8008b9a4b4:      	mov	x0, x24
ffffff8008b9a4b8:      	mov	w3, #0x1        // =1
ffffff8008b9a4bc:      	bl	0xffffff8008b89420 <msm_camera_put_reg_base> ; msm_camera_put_reg_base
ffffff8008b9a4c0:      	ldr	x1, [x19, #0x298]
ffffff8008b9a4c4:      	adrp	x2, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a4c8:      	add	x2, x2, #0x2cf ; =ffffff8009a2c2cf statistics_mode+0x7387 'csiphy'
ffffff8008b9a4cc:      	mov	x0, x24
ffffff8008b9a4d0:      	mov	w3, #0x1        // =1
ffffff8008b9a4d4:      	bl	0xffffff8008b89420 <msm_camera_put_reg_base> ; msm_camera_put_reg_base
ffffff8008b9a4d8:      	b	0xffffff8008b9a228 <csiphy_probe+0x370>
ffffff8008b9a4dc:      	ldr	x8, [x19]
ffffff8008b9a4e0:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a4e4:      	add	x1, x1, #0x331 ; =ffffff8009a2c331 statistics_mode+0x73e9 'qcom,csiphy-v3.1.1'
ffffff8008b9a4e8:      	ldr	x0, [x8, #0x288] ; [ffffff8009addc00 security_hook_heads+0x108]
ffffff8008b9a4ec:      	bl	0xffffff8008cf5138 <of_device_is_compatible> ; of_device_is_compatible
ffffff8008b9a4f0:      	cbz	w0, 0xffffff8008b9a54c <csiphy_probe+0x694>
ffffff8008b9a4f4:      	adrp	x9, 0xffffff80095fa000 <camera_v4l2_ioctl_ops+0x258>
ffffff8008b9a4f8:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9a4fc:      	add	x9, x9, #0x768 ; =ffffff80095fa768 csiphy_v3_1 ''
ffffff8008b9a500:      	ldp	x11, x10, [x9]
ffffff8008b9a504:      	ldp	x12, x13, [x9, #0x20]
ffffff8008b9a508:      	stp	x11, x10, [x8]
ffffff8008b9a50c:      	ldp	x10, x11, [x9, #0x10]
ffffff8008b9a510:      	stp	x12, x13, [x8, #0x20]
ffffff8008b9a514:      	ldp	x12, x13, [x9, #0x40]
ffffff8008b9a518:      	stp	x10, x11, [x8, #0x10]
ffffff8008b9a51c:      	ldp	x10, x11, [x9, #0x30]
ffffff8008b9a520:      	stp	x12, x13, [x8, #0x40]
ffffff8008b9a524:      	ldp	x12, x13, [x9, #0x60]
ffffff8008b9a528:      	ldp	x14, x9, [x9, #0x50]
ffffff8008b9a52c:      	stp	x10, x11, [x8, #0x30]
ffffff8008b9a530:      	mov	w10, #0x31      // =49
ffffff8008b9a534:      	mov	w11, #0x1       // =1
ffffff8008b9a538:      	stp	x12, x13, [x8, #0x60]
ffffff8008b9a53c:      	stp	x14, x9, [x8, #0x50]
ffffff8008b9a540:      	str	w10, [x19, #0x2cc]
ffffff8008b9a544:      	str	w11, [x19, #0x550]
ffffff8008b9a548:      	b	0xffffff8008b9a178 <csiphy_probe+0x2c0>
ffffff8008b9a54c:      	ldr	x8, [x19]
ffffff8008b9a550:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a554:      	add	x1, x1, #0x344 ; =ffffff8009a2c344 statistics_mode+0x73fc 'qcom,csiphy-v3.2'
ffffff8008b9a558:      	ldr	x0, [x8, #0x288] ; [ffffff8009addc00 security_hook_heads+0x108]
ffffff8008b9a55c:      	bl	0xffffff8008cf5138 <of_device_is_compatible> ; of_device_is_compatible
ffffff8008b9a560:      	cbz	w0, 0xffffff8008b9a5a8 <csiphy_probe+0x6f0>
ffffff8008b9a564:      	adrp	x9, 0xffffff80095fa000 <camera_v4l2_ioctl_ops+0x258>
ffffff8008b9a568:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9a56c:      	add	x9, x9, #0x7d8 ; =ffffff80095fa7d8 csiphy_v3_2 ''
ffffff8008b9a570:      	ldp	x11, x10, [x9]
ffffff8008b9a574:      	ldp	x12, x13, [x9, #0x20]
ffffff8008b9a578:      	stp	x11, x10, [x8]
ffffff8008b9a57c:      	ldp	x10, x11, [x9, #0x10]
ffffff8008b9a580:      	stp	x12, x13, [x8, #0x20]
ffffff8008b9a584:      	ldp	x12, x13, [x9, #0x40]
ffffff8008b9a588:      	stp	x10, x11, [x8, #0x10]
ffffff8008b9a58c:      	ldp	x10, x11, [x9, #0x30]
ffffff8008b9a590:      	stp	x12, x13, [x8, #0x40]
ffffff8008b9a594:      	ldp	x12, x13, [x9, #0x60]
ffffff8008b9a598:      	ldp	x14, x9, [x9, #0x50]
ffffff8008b9a59c:      	stp	x10, x11, [x8, #0x30]
ffffff8008b9a5a0:      	mov	w10, #0x32      // =50
ffffff8008b9a5a4:      	b	0xffffff8008b9a16c <csiphy_probe+0x2b4>
ffffff8008b9a5a8:      	ldr	x8, [x19]
ffffff8008b9a5ac:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a5b0:      	add	x1, x1, #0x355 ; =ffffff8009a2c355 statistics_mode+0x740d 'qcom,csiphy-v3.4.2'
ffffff8008b9a5b4:      	ldr	x0, [x8, #0x288] ; [ffffff8009addc00 security_hook_heads+0x108]
ffffff8008b9a5b8:      	bl	0xffffff8008cf5138 <of_device_is_compatible> ; of_device_is_compatible
ffffff8008b9a5bc:      	cbz	w0, 0xffffff8008b9a620 <csiphy_probe+0x768>
ffffff8008b9a5c0:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9a5c4:      	adrp	x1, 0xffffff80095fa000 <camera_v4l2_ioctl_ops+0x258>
ffffff8008b9a5c8:      	mov	w2, #0x260      // =608
ffffff8008b9a5cc:      	add	x1, x1, #0x848 ; =ffffff80095fa848 csiphy_v3_4_2_3ph ''
ffffff8008b9a5d0:      	add	x0, x8, #0x70 ; =ffffff8009add9e8 capability_hooks+0x1c0 ''
ffffff8008b9a5d4:      	bl	0xffffff80091d4a00 <memcpy> ; memcpy
ffffff8008b9a5d8:      	adrp	x9, 0xffffff80095fb000 <csiphy_v5_0_3ph+0x98>
ffffff8008b9a5dc:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9a5e0:      	add	x9, x9, #0x428 ; =ffffff80095fb428 csiphy_v5_0_1 ''
ffffff8008b9a5e4:      	ldp	x11, x10, [x9, #0x20]
ffffff8008b9a5e8:      	ldp	x12, x13, [x9, #0x10]
ffffff8008b9a5ec:      	ldp	x14, x15, [x9, #0x30]
ffffff8008b9a5f0:      	stp	x11, x10, [x8, #0x20]
ffffff8008b9a5f4:      	ldp	x10, x11, [x9, #0x40]
ffffff8008b9a5f8:      	stp	x12, x13, [x8, #0x10]
ffffff8008b9a5fc:      	stp	x14, x15, [x8, #0x30]
ffffff8008b9a600:      	stp	x10, x11, [x8, #0x40]
ffffff8008b9a604:      	ldp	x10, x11, [x9, #0x60]
ffffff8008b9a608:      	ldp	x12, x13, [x9, #0x50]
ffffff8008b9a60c:      	ldp	x14, x9, [x9]
ffffff8008b9a610:      	stp	x10, x11, [x8, #0x60]
ffffff8008b9a614:      	mov	w10, #0x342     // =834
ffffff8008b9a618:      	stp	x12, x13, [x8, #0x50]
ffffff8008b9a61c:      	b	0xffffff8008b9a70c <csiphy_probe+0x854>
ffffff8008b9a620:      	ldr	x8, [x19]
ffffff8008b9a624:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a628:      	add	x1, x1, #0x368 ; =ffffff8009a2c368 statistics_mode+0x7420 'qcom,csiphy-v3.4.2.1'
ffffff8008b9a62c:      	ldr	x0, [x8, #0x288] ; [ffffff8009addc00 security_hook_heads+0x108]
ffffff8008b9a630:      	bl	0xffffff8008cf5138 <of_device_is_compatible> ; of_device_is_compatible
ffffff8008b9a634:      	cbz	w0, 0xffffff8008b9a698 <csiphy_probe+0x7e0>
ffffff8008b9a638:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9a63c:      	adrp	x1, 0xffffff80095fa000 <camera_v4l2_ioctl_ops+0x258>
ffffff8008b9a640:      	mov	w2, #0x260      // =608
ffffff8008b9a644:      	add	x1, x1, #0xaa8 ; =ffffff80095faaa8 csiphy_v3_4_2_1_3ph ''
ffffff8008b9a648:      	add	x0, x8, #0x70 ; =ffffff8009add9e8 capability_hooks+0x1c0 ''
ffffff8008b9a64c:      	bl	0xffffff80091d4a00 <memcpy> ; memcpy
ffffff8008b9a650:      	adrp	x9, 0xffffff80095fb000 <csiphy_v5_0_3ph+0x98>
ffffff8008b9a654:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9a658:      	add	x9, x9, #0x428 ; =ffffff80095fb428 csiphy_v5_0_1 ''
ffffff8008b9a65c:      	ldp	x11, x10, [x9, #0x20]
ffffff8008b9a660:      	ldp	x12, x13, [x9, #0x10]
ffffff8008b9a664:      	ldp	x14, x15, [x9, #0x30]
ffffff8008b9a668:      	stp	x11, x10, [x8, #0x20]
ffffff8008b9a66c:      	ldp	x10, x11, [x9, #0x40]
ffffff8008b9a670:      	stp	x12, x13, [x8, #0x10]
ffffff8008b9a674:      	ldp	x12, x13, [x9, #0x50]
ffffff8008b9a678:      	stp	x14, x15, [x8, #0x30]
ffffff8008b9a67c:      	stp	x10, x11, [x8, #0x40]
ffffff8008b9a680:      	ldp	x10, x11, [x9, #0x60]
ffffff8008b9a684:      	stp	x12, x13, [x8, #0x50]
ffffff8008b9a688:      	ldp	x14, x9, [x9]
ffffff8008b9a68c:      	stp	x10, x11, [x8, #0x60]
ffffff8008b9a690:      	mov	w10, #0x3421    // =13345
ffffff8008b9a694:      	b	0xffffff8008b9a70c <csiphy_probe+0x854>
ffffff8008b9a698:      	ldr	x8, [x19]
ffffff8008b9a69c:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a6a0:      	add	x1, x1, #0x37d ; =ffffff8009a2c37d statistics_mode+0x7435 'qcom,csiphy-v3.5'
ffffff8008b9a6a4:      	ldr	x0, [x8, #0x288] ; [ffffff8009addc00 security_hook_heads+0x108]
ffffff8008b9a6a8:      	bl	0xffffff8008cf5138 <of_device_is_compatible> ; of_device_is_compatible
ffffff8008b9a6ac:      	cbz	w0, 0xffffff8008b9a720 <csiphy_probe+0x868>
ffffff8008b9a6b0:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9a6b4:      	adrp	x1, 0xffffff80095fa000 <camera_v4l2_ioctl_ops+0x258>
ffffff8008b9a6b8:      	mov	w2, #0x260      // =608
ffffff8008b9a6bc:      	add	x1, x1, #0xd08 ; =ffffff80095fad08 csiphy_v3_5_3ph ''
ffffff8008b9a6c0:      	add	x0, x8, #0x70 ; =ffffff8009add9e8 capability_hooks+0x1c0 ''
ffffff8008b9a6c4:      	bl	0xffffff80091d4a00 <memcpy> ; memcpy
ffffff8008b9a6c8:      	adrp	x9, 0xffffff80095fb000 <csiphy_v5_0_3ph+0x98>
ffffff8008b9a6cc:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9a6d0:      	add	x9, x9, #0x428 ; =ffffff80095fb428 csiphy_v5_0_1 ''
ffffff8008b9a6d4:      	ldp	x11, x10, [x9, #0x20]
ffffff8008b9a6d8:      	ldp	x12, x13, [x9, #0x10]
ffffff8008b9a6dc:      	ldp	x14, x15, [x9, #0x30]
ffffff8008b9a6e0:      	stp	x11, x10, [x8, #0x20]
ffffff8008b9a6e4:      	ldp	x10, x11, [x9, #0x40]
ffffff8008b9a6e8:      	stp	x12, x13, [x8, #0x10]
ffffff8008b9a6ec:      	ldp	x12, x13, [x9, #0x50]
ffffff8008b9a6f0:      	stp	x14, x15, [x8, #0x30]
ffffff8008b9a6f4:      	stp	x10, x11, [x8, #0x40]
ffffff8008b9a6f8:      	ldp	x10, x11, [x9, #0x60]
ffffff8008b9a6fc:      	stp	x12, x13, [x8, #0x50]
ffffff8008b9a700:      	ldp	x14, x9, [x9]
ffffff8008b9a704:      	stp	x10, x11, [x8, #0x60]
ffffff8008b9a708:      	mov	w10, #0x35      // =53
ffffff8008b9a70c:      	mov	w11, #0x1       // =1
ffffff8008b9a710:      	stp	x14, x9, [x8]
ffffff8008b9a714:      	str	w10, [x19, #0x2cc]
ffffff8008b9a718:      	strb	w11, [x19, #0x55c]
ffffff8008b9a71c:      	b	0xffffff8008b9a178 <csiphy_probe+0x2c0>
ffffff8008b9a720:      	ldr	x8, [x19]
ffffff8008b9a724:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a728:      	add	x1, x1, #0x38e ; =ffffff8009a2c38e statistics_mode+0x7446 'qcom,csiphy-v5.0'
ffffff8008b9a72c:      	ldr	x0, [x8, #0x288] ; [ffffff8009addc00 security_hook_heads+0x108]
ffffff8008b9a730:      	bl	0xffffff8008cf5138 <of_device_is_compatible> ; of_device_is_compatible
ffffff8008b9a734:      	cbz	w0, 0xffffff8008b9a7a8 <csiphy_probe+0x8f0>
ffffff8008b9a738:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9a73c:      	adrp	x1, 0xffffff80095fa000 <camera_v4l2_ioctl_ops+0x258>
ffffff8008b9a740:      	mov	w2, #0x260      // =608
ffffff8008b9a744:      	add	x1, x1, #0xf68 ; =ffffff80095faf68 csiphy_v5_0_3ph ''
ffffff8008b9a748:      	add	x0, x8, #0x70 ; =ffffff8009add9e8 capability_hooks+0x1c0 ''
ffffff8008b9a74c:      	bl	0xffffff80091d4a00 <memcpy> ; memcpy
ffffff8008b9a750:      	adrp	x9, 0xffffff80095fb000 <csiphy_v5_0_3ph+0x98>
ffffff8008b9a754:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9a758:      	add	x9, x9, #0x428 ; =ffffff80095fb428 csiphy_v5_0_1 ''
ffffff8008b9a75c:      	adrp	x1, 0xffffff80095fb000 <csiphy_v5_0_3ph+0x98>
ffffff8008b9a760:      	add	x1, x1, #0x7e8 ; =ffffff80095fb7e8 csiphy_combo_mode_v5_0 ''
ffffff8008b9a764:      	ldp	x11, x10, [x9, #0x20]
ffffff8008b9a768:      	ldp	x12, x13, [x9, #0x10]
ffffff8008b9a76c:      	ldp	x14, x15, [x9, #0x30]
ffffff8008b9a770:      	stp	x11, x10, [x8, #0x20]
ffffff8008b9a774:      	ldp	x10, x11, [x9, #0x40]
ffffff8008b9a778:      	stp	x12, x13, [x8, #0x10]
ffffff8008b9a77c:      	stp	x14, x15, [x8, #0x30]
ffffff8008b9a780:      	stp	x10, x11, [x8, #0x40]
ffffff8008b9a784:      	ldp	x10, x11, [x9, #0x60]
ffffff8008b9a788:      	ldp	x12, x13, [x9, #0x50]
ffffff8008b9a78c:      	ldp	x14, x9, [x9]
ffffff8008b9a790:      	stp	x10, x11, [x8, #0x60]
ffffff8008b9a794:      	mov	w10, #0x1       // =1
ffffff8008b9a798:      	stp	x12, x13, [x8, #0x50]
ffffff8008b9a79c:      	stp	x14, x9, [x8]
ffffff8008b9a7a0:      	mov	w9, #0x500      // =1280
ffffff8008b9a7a4:      	b	0xffffff8008b9a82c <csiphy_probe+0x974>
ffffff8008b9a7a8:      	ldr	x8, [x19]
ffffff8008b9a7ac:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a7b0:      	add	x1, x1, #0x39f ; =ffffff8009a2c39f statistics_mode+0x7457 'qcom,csiphy-v5.01'
ffffff8008b9a7b4:      	ldr	x0, [x8, #0x288] ; [ffffff8009addc00 security_hook_heads+0x108]
ffffff8008b9a7b8:      	bl	0xffffff8008cf5138 <of_device_is_compatible> ; of_device_is_compatible
ffffff8008b9a7bc:      	cbz	w0, 0xffffff8008b9a848 <csiphy_probe+0x990>
ffffff8008b9a7c0:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9a7c4:      	adrp	x1, 0xffffff80095fb000 <csiphy_v5_0_3ph+0x98>
ffffff8008b9a7c8:      	mov	w2, #0x260      // =608
ffffff8008b9a7cc:      	add	x1, x1, #0x1c8 ; =ffffff80095fb1c8 csiphy_v5_0_1_3ph ''
ffffff8008b9a7d0:      	add	x0, x8, #0x70 ; =ffffff8009add9e8 capability_hooks+0x1c0 ''
ffffff8008b9a7d4:      	bl	0xffffff80091d4a00 <memcpy> ; memcpy
ffffff8008b9a7d8:      	adrp	x9, 0xffffff80095fb000 <csiphy_v5_0_3ph+0x98>
ffffff8008b9a7dc:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9a7e0:      	add	x9, x9, #0x428 ; =ffffff80095fb428 csiphy_v5_0_1 ''
ffffff8008b9a7e4:      	adrp	x1, 0xffffff80095fb000 <csiphy_v5_0_3ph+0x98>
ffffff8008b9a7e8:      	add	x1, x1, #0xba8 ; =ffffff80095fbba8 csiphy_combo_mode_v5_0_1 ''
ffffff8008b9a7ec:      	ldp	x11, x10, [x9, #0x20]
ffffff8008b9a7f0:      	ldp	x12, x13, [x9, #0x10]
ffffff8008b9a7f4:      	ldp	x14, x15, [x9, #0x30]
ffffff8008b9a7f8:      	stp	x11, x10, [x8, #0x20]
ffffff8008b9a7fc:      	ldp	x10, x11, [x9, #0x40]
ffffff8008b9a800:      	stp	x12, x13, [x8, #0x10]
ffffff8008b9a804:      	stp	x14, x15, [x8, #0x30]
ffffff8008b9a808:      	stp	x10, x11, [x8, #0x40]
ffffff8008b9a80c:      	ldp	x10, x11, [x9, #0x60]
ffffff8008b9a810:      	ldp	x12, x13, [x9, #0x50]
ffffff8008b9a814:      	ldp	x14, x9, [x9]
ffffff8008b9a818:      	stp	x10, x11, [x8, #0x60]
ffffff8008b9a81c:      	mov	w10, #0x1       // =1
ffffff8008b9a820:      	stp	x12, x13, [x8, #0x50]
ffffff8008b9a824:      	stp	x14, x9, [x8]
ffffff8008b9a828:      	mov	w9, #0x501      // =1281
ffffff8008b9a82c:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9a830:      	strb	w10, [x19, #0x55c]
ffffff8008b9a834:      	str	w9, [x19, #0x2cc]
ffffff8008b9a838:      	add	x0, x8, #0x2d0 ; =ffffff8009addc48 security_hook_heads+0x150 ''
ffffff8008b9a83c:      	mov	w2, #0x3c0      // =960
ffffff8008b9a840:      	bl	0xffffff80091d4a00 <memcpy> ; memcpy
ffffff8008b9a844:      	b	0xffffff8008b9a178 <csiphy_probe+0x2c0>
ffffff8008b9a848:      	ldr	x8, [x19]
ffffff8008b9a84c:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a850:      	add	x1, x1, #0x3b1 ; =ffffff8009a2c3b1 statistics_mode+0x7469 'qcom,csiphy-v10.00'
ffffff8008b9a854:      	ldr	x0, [x8, #0x288] ; [ffffff8009addc00 security_hook_heads+0x108]
ffffff8008b9a858:      	bl	0xffffff8008cf5138 <of_device_is_compatible> ; of_device_is_compatible
ffffff8008b9a85c:      	cbz	w0, 0xffffff8008b9a8d0 <csiphy_probe+0xa18>
ffffff8008b9a860:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9a864:      	adrp	x1, 0xffffff80095fb000 <csiphy_v5_0_3ph+0x98>
ffffff8008b9a868:      	mov	w2, #0xe8       // =232
ffffff8008b9a86c:      	add	x1, x1, #0x498 ; =ffffff80095fb498 csiphy_v10_0_0_snps ''
ffffff8008b9a870:      	add	x0, x8, #0x690 ; =ffffff8009ade008 security_hook_heads+0x510 ''
ffffff8008b9a874:      	bl	0xffffff80091d4a00 <memcpy> ; memcpy
ffffff8008b9a878:      	adrp	x9, 0xffffff80095fb000 <csiphy_v5_0_3ph+0x98>
ffffff8008b9a87c:      	ldr	x8, [x19, #0x2d8]
ffffff8008b9a880:      	add	x9, x9, #0x580 ; =ffffff80095fb580 csiphy_v10_0_0 ''
ffffff8008b9a884:      	ldp	x11, x10, [x9, #0x20]
ffffff8008b9a888:      	ldp	x12, x13, [x9, #0x10]
ffffff8008b9a88c:      	ldp	x14, x15, [x9, #0x30]
ffffff8008b9a890:      	stp	x11, x10, [x8, #0x20]
ffffff8008b9a894:      	ldp	x10, x11, [x9, #0x40]
ffffff8008b9a898:      	stp	x12, x13, [x8, #0x10]
ffffff8008b9a89c:      	stp	x14, x15, [x8, #0x30]
ffffff8008b9a8a0:      	stp	x10, x11, [x8, #0x40]
ffffff8008b9a8a4:      	ldp	x10, x11, [x9, #0x60]
ffffff8008b9a8a8:      	ldp	x12, x13, [x9, #0x50]
ffffff8008b9a8ac:      	ldp	x14, x9, [x9]
ffffff8008b9a8b0:      	stp	x10, x11, [x8, #0x60]
ffffff8008b9a8b4:      	mov	w10, #0x1000    // =4096
ffffff8008b9a8b8:      	mov	w11, #0x1       // =1
ffffff8008b9a8bc:      	stp	x12, x13, [x8, #0x50]
ffffff8008b9a8c0:      	stp	x14, x9, [x8]
ffffff8008b9a8c4:      	str	w10, [x19, #0x2cc]
ffffff8008b9a8c8:      	strb	w11, [x19, #0x59c]
ffffff8008b9a8cc:      	b	0xffffff8008b9a178 <csiphy_probe+0x2c0>
ffffff8008b9a8d0:      	ldr	w3, [x19, #0x2cc]
ffffff8008b9a8d4:      	adrp	x0, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a8d8:      	adrp	x1, 0xffffff8009a2c000 <statistics_mode+0x70b8>
ffffff8008b9a8dc:      	add	x0, x0, #0x3c4 ; =ffffff8009a2c3c4 statistics_mode+0x747c ''
ffffff8008b9a8e0:      	mov	w2, #0x96d      // =2413
ffffff8008b9a8e4:      	add	x1, x1, #0x3e8 ; =ffffff8009a2c3e8 statistics_mode+0x74a0 'csiphy_probe'
ffffff8008b9a8e8:      	bl	0xffffff8008142ee8 <printk> ; printk
ffffff8008b9a8ec:      	mov	w21, #-0x16     // =-22
ffffff8008b9a8f0:      	b	0xffffff8008b9a228 <csiphy_probe+0x370>
ffffff8008b9a8f4:      	nop
