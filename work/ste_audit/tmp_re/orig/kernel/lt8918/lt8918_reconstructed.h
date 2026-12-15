/* SPDX-License-Identifier: GPL-2.0 */
/*
 * lt8918_reconstructed.h - reconstruction of the Lontium LT8918(L) glue
 * driver built into kernel 4.14.190-perf #54 (vmlinux54.elf, sha256
 * 677aef0735e5272ab76c820cbbc4f12a3744001dd70b85644544c8e8b9901c04).
 * Names from kallsyms_54.map. Original header name UNKNOWN.
 */
#ifndef LT8918_RECONSTRUCTED_H
#define LT8918_RECONSTRUCTED_H

#include <linux/types.h>

/*
 * D 0xffffff800a14d0f8 "timing", 10 x s32 (0x28 bytes).
 * Field order from the printk "timing:hfp %d, hs %d, hbp %d, hact %d,
 * htotal %d,\nvfp %d, vs %d, vbp %d, vact %d, vtotal %d, rd_dly %d\n"
 * (0xffffff8009a31c14) and the store offsets in lt8918_status_store
 * (0xffffff8008bb8804..0xffffff8008bb883c). The struct tag is UNKNOWN.
 */
struct lt8918_video_timing {
	int hfp;	/* +0x00 default 20  */
	int hs;		/* +0x04 default 4   */
	int hbp;	/* +0x08 default 3   */
	int hact;	/* +0x0c default 800 */
	int htotal;	/* +0x10 default 827 */
	int vfp;	/* +0x14 default 6   */
	int vs;		/* +0x18 default 8   */
	int vbp;	/* +0x1c default 8   */
	int vact;	/* +0x20 default 480 */
	int vtotal;	/* +0x24 default 502 */
};

struct msm_sensor_ctrl_t;
struct msm_camera_i2c_reg_setting;

extern struct lt8918_video_timing timing;		/* D 0xffffff800a14d0f8 */
extern u16 rd_dly;					/* D 0xffffff800a14d120 = 0x0228 */
extern struct msm_sensor_ctrl_t *g_lt8918_ctrl;		/* B 0xffffff800a2df6f8 */
extern int sof_freeze_lt8918;				/* B 0xffffff800a2def24 (msm_private_ioctl writes) */
extern int signal_overflow_value_lt8918;		/* B 0xffffff800a2dfa7c (msm_isp_process_irq writes) */
extern int lt8918_match;				/* B 0xffffff800a2df668 (msm_sensor_match_id writes) */
extern struct msm_camera_i2c_reg_setting lt8918_probe_setting;	/* D 0xffffff800a14ce00 */

void init_sensor_lt8918(struct msm_sensor_ctrl_t *s_ctrl);	/* 0xffffff8008bb7080 */
void Write_I2C_Byte(u8 reg, u8 val);				/* 0xffffff8008bb70b0 */
u8   Read_I2C_Byte(u8 reg);					/* 0xffffff8008bb70d8 */
void vdSet_Reg_Bank(u8 bank);					/* 0xffffff8008bb7138 */
void vdLT8918L_I2c_Enable(void);				/* 0xffffff8008bb7170 */
bool vdLT8918L_CheckID(void);					/* 0xffffff8008bb71b8 */
void vdLT8918L_DesscPll_Init(void);				/* 0xffffff8008bb72a0 */
void vdLT8918L_TxPll_Output_Config(void);			/* 0xffffff8008bb7388 */
void vdLT8918L_PtnData_Config(void);				/* 0xffffff8008bb75b0 */
void vdLT8918L_TxDPhy_Config(void);				/* 0xffffff8008bb7748 */
void vdLT8918L_MLRX_Init(void);					/* 0xffffff8008bb79a8 */
void vdLT8918L_Input_Config(void);				/* 0xffffff8008bb7a60 */
void vdLT8918L_TxPrtcl_Config(void);				/* 0xffffff8008bb7bf0 */
void vdLT8918L_Loop(void);					/* 0xffffff8008bb7e00 */
void vdLT8918L_Video_check(void);				/* 0xffffff8008bb7e20 */
void vdLT8918L_Normal_Mode(void);				/* 0xffffff8008bb8380 */
void vdLT8918L_RX_Reset(void);					/* 0xffffff8008bb8448 */
void vdLT8918L_TX_DPHY_Logic_Reset(void);			/* 0xffffff8008bb84a8 */
void vdLT8918L_Pattern_Mode(void);				/* 0xffffff8008bb8508 */
void vdInit_LT8918L_State(void);				/* 0xffffff8008bb8580 */
int  lt8918_suspend(struct device *dev);			/* 0xffffff8008bb8608 */
int  lt8918_resume(struct device *dev);				/* 0xffffff8008bb8610 */

/* icci_reconstructed.c (0xffffff8008bb8a98 .. 0xffffff8008bb8f78) */
void init_cci_i2c_dev(struct msm_sensor_ctrl_t *s_ctrl);
void release_cci_i2c_dev(struct msm_sensor_ctrl_t *s_ctrl);
int  icci_smbus_read_byte_data(struct msm_sensor_ctrl_t *s_ctrl, u8 reg, u8 *val);
int  icci_smbus_read_bytes_data(struct msm_sensor_ctrl_t *s_ctrl, u8 reg, u8 *buf, u32 num);
int  icci_smbus_write_byte_data(struct msm_sensor_ctrl_t *s_ctrl, u8 reg, u8 val);

/* zxw_io driver (not in scope): toggles DT camera2-reset-gpio */
void reset_camera2(void);					/* 0xffffff80088b57e0 */

#endif /* LT8918_RECONSTRUCTED_H */
