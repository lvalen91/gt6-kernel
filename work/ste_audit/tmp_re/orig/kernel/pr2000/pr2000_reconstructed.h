/* SPDX-License-Identifier: GPL-2.0 */
/*
 * pr2000_reconstructed.h - reconstruction of the Techpoint PR2000 glue driver
 * built into kernel 4.14.190-perf #54 (vmlinux54.elf, sha256
 * 677aef0735e5272ab76c820cbbc4f12a3744001dd70b85644544c8e8b9901c04).
 *
 * All names come from kallsyms_54.map. Types and widths come from the
 * load/store widths in the disassembly (see method.tsv, step "widths").
 * The original header name is UNKNOWN.
 */
#ifndef PR2000_RECONSTRUCTED_H
#define PR2000_RECONSTRUCTED_H

#include <linux/types.h>

/*
 * Signal codes. The numeric values come from get_pr2000_signal
 * (0xffffff8008bb5fb8) and from the printk strings that
 * check_pr2000_signal (0xffffff8008bb63b0) selects per value
 * (0xffffff8009a3161c..0xffffff8009a31723). The enum name is UNKNOWN.
 */
enum pr2000_signal {
	SIGNAL_NONE           = 0,	/* "pr2000 read SIGNAL_NONE" */
	SIGNAL_NTSC           = 1,	/* table NTSC_480I_25HZ */
	SIGNAL_PAL            = 2,	/* table PAL_576I_25HZ */
	SIGNAL_AHD_720P_25HZ  = 3,	/* table AHD_720P_25HZ */
	SIGNAL_AHD_1080P_25HZ = 4,	/* table AHD_1080P_25HZ */
	SIGNAL_AHD_720P_60HZ  = 5,	/* table AHD_720P_60HZ */
	SIGNAL_AHD_1080P_30HZ = 6,	/* table AHD_1080P_30HZ */
	SIGNAL_AHD_720P_30HZ  = 7,	/* table AHD_720P_30HZ */
	SIGNAL_PAL60          = 8,	/* table PAL60_480I_60HZ */
};

/*
 * Register table entry: {reg, val}; 0xff in reg = page select;
 * {0xff,0xff} = end. Layout from i2c_write_array (0xffffff8008bb1888):
 * stride 2, byte loads at +0 and +1. The struct name is UNKNOWN.
 */
struct pr2000_reg {
	u8 reg;
	u8 val;
};

/* .rodata tables (kallsyms type R = global const) */
extern const struct pr2000_reg REG_INIT_ARRAY[];            /* 0xffffff80095fdeb4 */
extern const struct pr2000_reg AHD_720P_25HZ_STOP_START[];  /* 0xffffff80095fdeea, not referenced */
extern const struct pr2000_reg AHD_720P_25HZ[];             /* 0xffffff80095fdf00 */
extern const struct pr2000_reg AHD_720P_30HZ[];             /* 0xffffff80095fe09a */
extern const struct pr2000_reg AHD_720P_60HZ_STOP_START[];  /* 0xffffff80095fe234, not referenced */
extern const struct pr2000_reg AHD_720P_60HZ[];             /* 0xffffff80095fe24a */
extern const struct pr2000_reg AHD_1080P_25HZ_STOP_START[]; /* 0xffffff80095fe3e6, not referenced */
extern const struct pr2000_reg AHD_1080P_25HZ[];            /* 0xffffff80095fe3fc */
extern const struct pr2000_reg NTSC_480I_25HZ_STOP_START[]; /* 0xffffff80095fe596, not referenced */
extern const struct pr2000_reg NTSC_480I_25HZ[];            /* 0xffffff80095fe5ac */
extern const struct pr2000_reg PAL_576I_25HZ_STOP_START[];  /* 0xffffff80095fe746, not referenced */
extern const struct pr2000_reg PAL_576I_25HZ[];             /* 0xffffff80095fe75c */
extern const struct pr2000_reg PAL60_480I_60HZ[];           /* 0xffffff80095fe8f6 */
extern const struct pr2000_reg AHD_1080P_30HZ[];            /* 0xffffff80095fea90 */

struct msm_sensor_ctrl_t;

/* Exported (kallsyms type T) */
void reset_pr2000(void);                                   /* 0xffffff8008bb1560 */
int  pr2000_read_btye(u8 reg, u8 *val);                    /* 0xffffff8008bb1610 */
int  pr2000_write_byte(u8 reg, u8 val);                    /* 0xffffff8008bb1690 */
int  char2hex(u8 c);                                       /* 0xffffff8008bb16f0 */
u32  read_cbsh(void);                                      /* 0xffffff8008bb1748 */
void write_cbsh(u32 cbsh);                                 /* 0xffffff8008bb17e8 */
int  myatoi(const char *s, int n);                         /* 0xffffff8008bb19e0 */
void init_sensor_pr2000(struct msm_sensor_ctrl_t *s_ctrl);  /* 0xffffff8008bb1a30 */
void dump_reg_array(void);                                 /* 0xffffff8008bb1aa8 */
int  get_pr2000_signal(void);                              /* 0xffffff8008bb5fb8 */
void fresh_camera_param(void);                             /* 0xffffff8008bb6180 */
int  check_pr2000_signal(void);                            /* 0xffffff8008bb63b0 */

/* Shared CCI helpers (bodies: ../lt8918/icci_reconstructed.c) */
int icci_smbus_read_byte_data(struct msm_sensor_ctrl_t *s_ctrl, u8 reg, u8 *val);           /* 0xffffff8008bb8b90 */
int icci_smbus_read_bytes_data(struct msm_sensor_ctrl_t *s_ctrl, u8 reg, u8 *buf, u32 num); /* 0xffffff8008bb8d00 */
int icci_smbus_write_byte_data(struct msm_sensor_ctrl_t *s_ctrl, u8 reg, u8 val);           /* 0xffffff8008bb8e40 */
void init_cci_i2c_dev(struct msm_sensor_ctrl_t *s_ctrl);                                    /* 0xffffff8008bb8a98 */
void release_cci_i2c_dev(struct msm_sensor_ctrl_t *s_ctrl);                                 /* 0xffffff8008bb8b10 */

/* Globals written by other kernel code (not in this object) */
extern int sof_freeze;              /* B 0xffffff800a2def20, written by msm_private_ioctl */
extern int signal_overflow_value;   /* B 0xffffff800a2dfa78, written by msm_isp_process_irq */

#endif /* PR2000_RECONSTRUCTED_H */
