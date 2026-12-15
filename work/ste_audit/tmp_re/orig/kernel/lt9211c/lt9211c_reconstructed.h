/* SPDX-License-Identifier: GPL-2.0 */
/*
 * lt9211c_reconstructed.h - types and globals of the two LT9211 drivers in
 * vmlinux54.elf (4.14.190-perf #54), sha256
 * 677aef0735e5272ab76c820cbbc4f12a3744001dd70b85644544c8e8b9901c04
 *
 *  A) "zxw_lt9211c_csi" platform driver + Lontium LT9211C library
 *     code range 0xffffff8008bb9c30 .. 0xffffff8008bc5320 (lt9211c_reconstructed.c)
 *  B) "lt9211c" I2C driver + lt9211d_mipi2lvds_init (DSI panel bridge)
 *     code range 0xffffff80087ac1c8 .. 0xffffff80087aedc8 (lt9211c_i2c_dsi_reconstructed.c)
 *
 * Field names marked (inferred) come from the consumer function name or a
 * printk format, not from a symbol. Offsets are exact (disassembly).
 */
#ifndef _LT9211C_RECONSTRUCTED_H
#define _LT9211C_RECONSTRUCTED_H

#include <linux/types.h>

/* Ghidra helper macros used by the decompiler-derived sections */
#define GV8(s, off)   (*(u8  *)((u8 *)&(s) + (off)))
#define GV16(s, off)  (*(u16 *)((u8 *)&(s) + (off)))
#define GV32(s, off)  (*(u32 *)((u8 *)&(s) + (off)))
#define GV64(s, off)  (*(u64 *)((u8 *)&(s) + (off)))
#define GV(s, off)    GV8(s, off)   /* UNKNOWN width in Ghidra output ("uRam"): check disassembly */
#define SUB21(x, b)   ((u8)((x) >> (8 * (b))))
#define SUB41(x, b)   ((u8)((x) >> (8 * (b))))
#define SUB42(x, b)   ((u16)((x) >> (8 * (b))))
#define SUB81(x, b)   ((u8)((x) >> (8 * (b))))
#define SUB84(x, b)   ((u32)((x) >> (8 * (b))))
#define CONCAT11(h, l) ((u16)(((u16)(u8)(h) << 8) | (u8)(l)))
#define CONCAT22(h, l) ((u32)(((u32)(u16)(h) << 16) | (u16)(l)))
#define CONCAT44(h, l) ((u64)(((u64)(u32)(h) << 32) | (u32)(l)))

/*
 * g_mstLt9211cVideoTiming @0xffffff800a2df82c, 0x3c bytes (next symbol
 * g_lt9211c_ctrl @0xffffff800a2df868); lt9211c_probe clears 0x38 bytes.
 * Written only by setup_camera_param (0xffffff8008bc3e28) from the text that
 * user space writes to /sys/lt9211/lt9211.
 */
struct lt9211c_video_timing {
	u16 hfp;          /* +0x00 token[2]                                    */
	u16 hbp;          /* +0x02 token[3] (inferred: copied to +0x04 of g_stTtlRxResolution) */
	u16 hs;           /* +0x04 token[4] (inferred: copied to +0x02 of g_stTtlRxResolution) */
	u16 hact;         /* +0x06 token[0]  printed "Hact=%d"                 */
	u16 htotal;       /* +0x08 = hfp + hbp + hs + hact (computed)          */
	u16 vfp;          /* +0x0a token[5]                                    */
	u16 vbp;          /* +0x0c token[6] (inferred, same swap as horizontal)*/
	u16 vs;           /* +0x0e token[7] (inferred)                         */
	u16 vact;         /* +0x10 token[1]  printed "Vact=%d"                 */
	u16 vtotal;       /* +0x12 = vfp + vbp + vs + vact (computed)          */
	u32 pclk;         /* +0x14 token[11] (u32 store)                       */
	u8  ttlrx_c7_a;   /* +0x18 token[9]  Drv_TtlRxDig_Set: reg 0xc7=0x37 if a==1 && b==1 else 0x07 */
	u8  ttlrx_c7_b;   /* +0x19 token[10]                                   */
	u8  mipi_lanes;   /* +0x1a token[12] printed "Lane=%d"; -> g_stMipiTx[5] */
	u8  frame_rate;   /* +0x1b = pclk / htotal / vtotal (computed)          */
	u8  chip_mode;    /* +0x1c token[13] selects Rx/Tx handler, see fresh_camera_param */
	u8  ttlrx_ddr_mode;      /* +0x1d token[14] Drv_TtlRxDdrMode_Set (0..2)   */
	u8  ttlrx_self_timing;   /* +0x1e token[15] Drv_TtlRx_SelfTimingSet       */
	u8  ttlrx_de_sync_mode;  /* +0x1f token[16] Drv_TtlRx_DeSyncModeSet       */
	u8  ttlrx_interlace;     /* +0x20 token[17] "I Format"/"P Format"         */
	u8  csc_in;              /* +0x21 token[18] (mode 7/12) or token[19] (mode 1), Drv_Csc_Set */
	u8  ttlrx_embedded_sync; /* +0x22 token[19] "Sync Mode: Embedded"        */
	u8  ttlrx_mapping;       /* +0x23 token[20] Drv_TtlRxHalfBit_Set/Mapping  */
	u8  lvdsrx[12];          /* +0x24..+0x2f tokens 14..18,20..26 (mode 1 only) */
	u8  mipitx_0x30;         /* +0x30 token[21] (7/12) / [27] (1)             */
	u8  mipitx_port;         /* +0x31 token[22]/[28] 0=PortA 1=PortB 2=PortA&B (Mod_LT9211C_MipiTx_Enable) */
	u8  mipitx_burst;        /* +0x32 token[23]/[29] "burst:%s"               */
	u8  csi_frame_cnt;       /* +0x33 token[24]/[30] Drv_MipiTx_CsiFrameCntSet */
	u8  csc_out;             /* +0x34 token[25]/[31] Drv_Csc_Set              */
	u8  mipitx_format;       /* +0x35 token[26]/[32] -> g_stMipiTx[2] "TxFormat" */
	u8  pad[6];              /* +0x36..+0x3b                                  */
};

/* chip_mode values, from the switch in fresh_camera_param (0xffffff8008bc3bf0) */
enum lt9211c_chip_mode {
	LT_LVDSRX_LVDSTX = 0, LT_LVDSRX_MIPITX = 1, LT_LVDSRX_TTLTX = 2,
	LT_MIPIRX_LVDSTX = 3, LT_MIPIRX_MIPITX = 4, LT_MIPIRX_TTLTX = 5,
	LT_TTLRX_LVDSTX  = 6, LT_TTLRX_MIPITX  = 7, LT_TTLRX_TTLTX  = 8,
	LT_MIPI_REPEATER = 9, LT_MIPI_LEVELSHIFT = 10, LT_PATTERN_OUT = 11,
	LT_TTLRX_MIPITX_B = 12,  /* same handlers as 7; default of the dummy setup */
};

/* Lontium timing record (22 bytes) used by pattern_* and g_stMipiRxResolution */
struct lt_video_timing_def {
	u16 hfp, hs, hbp, hact, htotal;
	u16 vfp, vs, vbp, vact, vtotal;
	u8  frame_rate;
	u8  pad;
};

/* ---- CSI driver (A) ---- */
int  HDMI_WriteI2C_Byte(u8 reg, u8 val);          /* 0xffffff8008bc3628 */
u8   HDMI_ReadI2C_Byte(u8 reg);                   /* 0xffffff8008bc35c0 */
void init_sensor_lt9211(void *s_ctrl);            /* 0xffffff8008bc3668, called by msm_sensor_driver_probe+0x580 */
u8   get_sensor_lt9211(void);                     /* 0xffffff8008bc3698, no caller found */
void Ocm_Timer0_Delay1ms(unsigned int ms);        /* 0xffffff8008bb9c30 */
void Mod_LT9211C_System_Init(struct platform_device *pdev); /* 0xffffff8008bbbe60 */
void Mod_LT9211C_Reset(void);                     /* 0xffffff8008bbbeb8 */
void Mod_LT9211C_MipiTx_Enable(u8 enable);        /* 0xffffff8008bbbf28 */
void Mod_LT9211C_Suspend(void);                   /* 0xffffff8008bbc010 */
void Mod_LT9211C_Resume(void);                    /* 0xffffff8008bbc040 */
bool Mod_LT9211C_ChipID_Read(void);               /* 0xffffff8008bbc070 */
u8   Mod_LT9211C_TtlRx_VidChk(void);              /* 0xffffff8008bbc108 */

/* msm camera helpers (xs9922b compilation unit) used for every LT9211C register access */
int icci_smbus_read_byte_data(void *s_ctrl, u8 reg, u8 *val);   /* 0xffffff8008bb8b90 */
int icci_smbus_write_byte_data(void *s_ctrl, u8 reg, u8 val);   /* 0xffffff8008bb8e40 */

/* ---- DSI driver (B) ---- */
void set_i2c_client(struct i2c_client *client);   /* 0xffffff80087abd60 (lt8911exb unit) */
u8   ReadI2C_Byte(u8 addr7, u8 reg);              /* 0xffffff80087abda0 (lt8911exb unit) */
int  WriteI2C_Byte(u8 addr7, u8 reg, u8 val);     /* 0xffffff80087abe48 (lt8911exb unit) */
void lt9211d_mipi2lvds_init(void);                /* 0xffffff80087aecb0, called by dsi_panel_post_enable+0x11c */
extern int panel_chip_type;                       /* 0xffffff800a2b0870, set by early_param zxw.config_mipi_chip */

#endif /* _LT9211C_RECONSTRUCTED_H */
