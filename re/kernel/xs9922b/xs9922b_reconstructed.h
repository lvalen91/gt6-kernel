/* SPDX-License-Identifier: GPL-2.0 */
/*
 * xs9922b_reconstructed.h - reconstruction of the XS9922B glue driver
 * built into kernel 4.14.190-perf #54 (vmlinux54.elf, sha256
 * 677aef0735e5272ab76c820cbbc4f12a3744001dd70b85644544c8e8b9901c04).
 * Names from kallsyms_54.map. Original header name UNKNOWN.
 */
#ifndef XS9922B_RECONSTRUCTED_H
#define XS9922B_RECONSTRUCTED_H

#include <linux/types.h>
#include <linux/ioctl.h>

/*
 * ioctl ABI of /dev/xs9922b0 (xs9922b_ioctl 0xffffff8008bb93c0).
 * The binary compares the numeric command values literally:
 *   0x80017800  (cmp at 0xffffff8008bb9520)  read register
 *   0x40017801  (cmp at 0xffffff8008bb9510)  write register
 *   0x40017802  (cmp at 0xffffff8008bb9500)  copy_from_user only, then -ENOTTY
 * Decoded: type 'x' (0x78), size field 1, nr 0/1/2. The size field (1)
 * does not match the 4-byte copy_from_user/copy_to_user length.
 * UNKNOWN: the macro names and the type argument of _IOR/_IOW.
 */
#define XS9922B_IOC_MAGIC	'x'
#define XS9922B_IOC_MAXNR	2		/* "nr > 2" -> -ENOTTY (cmp #3 at 0xffffff8008bb9404) */
#define XS9922B_IOC_READ_REG	0x80017800u	/* _IOR('x', 0, <1-byte type>) */
#define XS9922B_IOC_WRITE_REG	0x40017801u	/* _IOW('x', 1, <1-byte type>) */
#define XS9922B_IOC_CMD2	0x40017802u	/* _IOW('x', 2, <1-byte type>) */

/*
 * ioctl argument, 4 bytes (copy length 4; reg = ldrh [sp], val = ldrb [sp,#2]).
 * UNKNOWN: struct name and the name of byte 3.
 */
struct xs9922b_ioctl_arg {
	__u16 reg;	/* +0 register address (16-bit) */
	__u8  val;	/* +2 data byte (out for READ_REG, in for WRITE_REG) */
	__u8  pad;	/* +3 not used */
};

/*
 * Register table entry (INIT0_REG_ARRAY, xs9922b_i2c_write_array
 * 0xffffff8008bb91d8): stride 4; end when reg == 0xffff and val == 0xff.
 * The driver copies delay into msm_camera_i2c_reg_array.delay.
 */
struct xs9922b_reg {
	u16 reg;
	u8  val;
	u8  delay;
};

/*
 * my_hello_dev (b 0xffffff800a2df760): kzalloc(0x78).
 * +0x08 dev_t, +0x10 struct cdev (0x68 bytes in 4.14).
 * UNKNOWN: field at +0x00 (no access found).
 */
struct xs9922b_char_dev {
	u64 unknown0;		/* UNKNOWN */
	dev_t devno;		/* +0x08 */
	struct cdev cdev;	/* +0x10 */
};

struct msm_sensor_ctrl_t;

void init_sensor_xs9922b(struct msm_sensor_ctrl_t *s_ctrl);			/* 0xffffff8008bb9340 */
int  xs9922b_read_byte_data(struct msm_sensor_ctrl_t *s_ctrl, u16 reg, u8 *val);	/* 0xffffff8008bb8f78 */
int  xs9922b_write_byte_data(struct msm_sensor_ctrl_t *s_ctrl, u16 reg, u8 val);	/* 0xffffff8008bb90c0 */
int  xs9922b_i2c_write_array(struct xs9922b_reg *array, struct msm_sensor_ctrl_t *s_ctrl);	/* 0xffffff8008bb91d8 */

void init_cci_i2c_dev(struct msm_sensor_ctrl_t *s_ctrl);	/* ../lt8918/icci_reconstructed.c */
void release_cci_i2c_dev(struct msm_sensor_ctrl_t *s_ctrl);
void reset_camera2(void);					/* zxw_io, 0xffffff80088b57e0 */

#endif /* XS9922B_RECONSTRUCTED_H */
