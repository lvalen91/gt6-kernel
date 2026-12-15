// SPDX-License-Identifier: GPL-2.0
/*
 * lt8911exb_reconstructed.c
 *
 * Reconstruction of the built-in LT8911EXB (MIPI DSI to eDP bridge) driver
 * of kernel 4.14.190-perf #54 (vmlinux54.elf, sha256 677aef07...1c04,
 * load base 0xffffff8008080000).
 *
 * Rules used in this file:
 *  - Each function has its vmlinux start address in the comment above it.
 *  - Register values come from the binary only. The full per-write list
 *    with the address of each "bl i2c_write" is in spec_registers.tsv.
 *  - "INFERENCE:" marks a name or a type that the binary does not give
 *    directly (for example a local variable name).
 *  - "UNKNOWN:" marks a part that is not recoverable from the binary.
 *  - The compiler inlined LT8911EXB_IIC_Write_byte()/LT8911EXB_IIC_Read_byte()
 *    into most callers. The C below calls the helpers. The behaviour is the
 *    same: each inlined copy tests g_client != NULL before i2c_write().
 *
 * Original source file name: UNKNOWN (no debug info, no __FILE__ string found).
 */

#include <linux/module.h>
#include <linux/kernel.h>
#include <linux/i2c.h>
#include <linux/slab.h>
#include <linux/delay.h>
#include <linux/gpio.h>
#include <linux/of.h>
#include <linux/string.h>
#include <linux/ctype.h>
#include <linux/kobject.h>
#include <linux/sysfs.h>
#include <linux/pm.h>

/* ------------------------------------------------------------------ */
/* External symbols that this driver uses (defined in other objects)   */
/* ------------------------------------------------------------------ */

/* 0xffffff800a2b0870 (B). early_param "zxw.config_mipi_chip" sets it
 * (parse_chip_cmd_lines 0xffffff8009c4d090, simple_strtol base 10). */
extern int panel_chip_type;

/* 0xffffff80088b5b90. Section/key lookup in an ini buffer (zxw_io code).
 * INFERENCE: prototype from call sites (x0 = section, x1 = key, w0 = int). */
extern int GetIniKeyInt(char *title, char *key);

/* ------------------------------------------------------------------ */
/* Data                                                                */
/* ------------------------------------------------------------------ */

/*
 * Timing record: 11 x int = 0x2c bytes (tables are 0x2c apart).
 * Field names come from the get_timing() printk strings
 * 0xffffff800999f9b7 .. 0xffffff800999fa3f ("hfp is:%d" ... "pclk_10khz is:%d").
 * Field use was checked in LT8911EXB_MIPI_Video_Timing / eDP_Video_cfg.
 */
struct video_timing {
	int hfp;		/* +0x00 */
	int hs;			/* +0x04 */
	int hbp;		/* +0x08 */
	int hact;		/* +0x0c */
	int htotal;		/* +0x10 */
	int vfp;		/* +0x14 */
	int vs;			/* +0x18 */
	int vbp;		/* +0x1c */
	int vact;		/* +0x20 */
	int vtotal;		/* +0x24 */
	int pclk_10khz;		/* +0x28 */
};

/* 0xffffff800a0d6bcc (D) = 1. dsi_panel_post_enable reads and clears it
 * (0xffffff80087a12f8 / 0xffffff80087a1300).
 * INFERENCE: defined in this driver object (it sits in the same .data block). */
int first_init = 1;

/* 0xffffff800a0d6bd0 (D) = 0xffffffff (-1). No instruction in .kernel stores to it
 * (xref scan, method C09). As a result, every "if (chip_reset_gpio >= 0)" is false. */
int chip_reset_gpio = -1;

/* 0xffffff800a0d6bd4 (D) = 1. Suspend clears it. Resume sets it. */
int lt8911exb_active = 1;

/* 0xffffff800a0d6bd8 (D), 13 bytes before Swing_Setting2. */
u8 Swing_Setting1[] = {
	0x83, 0x82, 0x82, 0x82, 0x82, 0x82, 0x82, 0x82, 0x81, 0x80, 0x80, 0x80, 0x80
};

/* 0xffffff800a0d6be5 (D). 15 bytes until Level (0xffffff800a0d6bf4).
 * UNKNOWN: array length is 13 or 15 (last two bytes are 0x00 either way;
 * the symbol table has no sizes). */
u8 Swing_Setting2[] = {
	0x00, 0xe0, 0xc0, 0xa0, 0x80, 0x40, 0x20, 0x00, 0x00, 0xe0, 0xc0, 0xa0, 0x80,
	0x00, 0x00
};

/* 0xffffff800a0d6bf4 (D) = 6. Accessed with ldrb/strb -> u8. */
u8 Level = 6;

/* 0xffffff800a0d6bf8 (d): 68,32,100,1920,2120,20,10,30,1200,1260,16027 */
static struct video_timing MIPI_Timing_kw_NV1_1920x1200 = {
	68, 32, 100, 1920, 2120, 20, 10, 30, 1200, 1260, 16027
};
/* 0xffffff800a0d6c24 (d): 138,32,170,1920,2260,10,5,25,1200,1240,16814 */
static struct video_timing MIPI_Timing_kw_NV2_1920x1200 = {
	138, 32, 170, 1920, 2260, 10, 5, 25, 1200, 1240, 16814
};
/* 0xffffff800a0d6c50 (d): 48,32,80,1920,2080,5,5,20,1200,1230,15350 */
static struct video_timing MIPI_Timing_1920x1200 = {
	48, 32, 80, 1920, 2080, 5, 5, 20, 1200, 1230, 15350
};
/* 0xffffff800a0d6c7c (d): 88,44,148,1920,2200,4,5,36,1080,1125,14850 */
static struct video_timing MIPI_Timing_1920x1080 = {
	88, 44, 148, 1920, 2200, 4, 5, 36, 1080, 1125, 14850
};

/* .bss */
u8 Read_DPCD010A;			/* 0xffffff800a2b0ca8 (B), ldrb/strb */
u8 ScrambleMode;			/* 0xffffff800a2b0cac (B), ldrb/strb */
u8 flag_mipi_on;			/* 0xffffff800a2b0cb0 (B), ldrb/strb */
int lt8911_probe_success;		/* 0xffffff800a2b0cb4 (B), ldr/str w */
static struct i2c_client *g_client;	/* 0xffffff800a2b0cb8 (b) */
static struct video_timing *MIPI_Timing;/* 0xffffff800a2b0cc0 (b), NULL until init_lt8911exb */

#include "lt8911exb_test_tables.h"

/* ------------------------------------------------------------------ */
/* I2C access                                                          */
/* ------------------------------------------------------------------ */

/* 0xffffff80087a3498 */
int i2c_write(struct i2c_client *client, u8 reg, u8 *data)
{
	struct i2c_msg msg;
	u8 *buf;
	int ret;

	/* kmalloc(2, GFP_KERNEL): kmem_cache_alloc_trace(kmalloc_caches[7],
	 * 0x14000c0, 2) at 0xffffff80087a34e0. The code allocates the buffer
	 * before the checks below. As a result, the two "return -1" paths leak
	 * it (as in the binary). */
	buf = kmalloc(2, GFP_KERNEL);
	if (!lt8911exb_active)
		return -1;			/* 0xffffff80087a355c */
	if (!buf)
		return -ENOMEM;			/* 0xffffff80087a3564 */
	if (!client)
		return -1;

	memcpy(buf, &reg, 1);
	memcpy(buf + 1, data, 1);

	msg.addr = client->addr;
	msg.flags = 0;
	msg.len = 2;
	msg.buf = buf;

	ret = i2c_transfer(client->adapter, &msg, 1);
	kfree(buf);

	/* "cmp w19,#1; mov w8,#4; csel" at 0xffffff80087a354c */
	return (ret == 1) ? 4 : ret;
}

/* 0xffffff80087a3598 (no direct caller; the compiler inlined the same code
 * in LT8911EXB_IIC_Read_byte and lt8911exb_i2c_test) */
int i2c_read(struct i2c_client *client, u8 reg)
{
	struct i2c_msg msgs[2];
	u8 val;
	int ret;

	if (!client || !lt8911exb_active)
		return -1;

	msgs[0].addr = client->addr;
	msgs[0].flags = 0;
	msgs[0].len = 1;
	msgs[0].buf = &reg;
	msgs[1].addr = client->addr;
	msgs[1].flags = I2C_M_RD;
	msgs[1].len = 1;
	msgs[1].buf = &val;

	ret = i2c_transfer(client->adapter, msgs, 2);
	if (ret < 0)
		return ret;
	return val;	/* also the return value when ret is 0 or 1 */
}

/* 0xffffff80087a3638 (no caller; inlined everywhere) */
void LT8911EXB_IIC_Write_byte(u8 reg, u8 val)
{
	if (g_client)
		i2c_write(g_client, reg, &val);
}

/* 0xffffff80087a3698 (no caller; inlined everywhere)
 * INFERENCE: return type u8; the value range is 0..255 after the clamp. */
u8 LT8911EXB_IIC_Read_byte(u8 reg)
{
	int ret;

	if (!g_client)
		return 0;
	ret = i2c_read(g_client, reg);	/* inlined: -1 when !lt8911exb_active */
	return ret < 0 ? 0 : ret;	/* "bic w0,w0,w0,asr #31" */
}

/* 0xffffff80087a3748 (no caller) */
void Delay_ms(unsigned int ms)
{
	msleep(ms);
}

/* 0xffffff80087a3760 (no caller), format 0xffffff800999f5cc */
void Debug_DispNum(int num)
{
	printk(KERN_ERR "%d", num);
}

/* 0xffffff80087a3780, format 0xffffff800999f5d1 */
void Debug_DispStrNum(char *str, int num)
{
	printk(KERN_ERR "%s%d\n", str, num);
}

/* 0xffffff80087ab3f0 (no caller) */
void delay1ms(unsigned int ms)
{
	msleep(ms);
}

/* ------------------------------------------------------------------ */
/* Chip helpers                                                        */
/* ------------------------------------------------------------------ */

/* 0xffffff80087a37a8 (no caller found, method C22) */
void LT8911EX_ChipID(void)
{
	LT8911EXB_IIC_Write_byte(0xff, 0x81);	/* 0xffffff80087a37e0 */
	LT8911EXB_IIC_Write_byte(0x08, 0x7f);	/* 0xffffff80087a37fc */
	Debug_DispStrNum("\r\nLT8911EXB chip ID:", LT8911EXB_IIC_Read_byte(0x00));
	Debug_DispStrNum(", ", LT8911EXB_IIC_Read_byte(0x01));
	Debug_DispStrNum(", ", LT8911EXB_IIC_Read_byte(0x02));
}

/* 0xffffff80087a39c0: body is a single "ret" */
void LT8911EXB_read_edid(void)
{
}

/* 0xffffff80087a39c8: MIPI RX timing, page 0xD0 */
void LT8911EXB_MIPI_Video_Timing(void)
{
	LT8911EXB_IIC_Write_byte(0xff, 0xd0);
	LT8911EXB_IIC_Write_byte(0x0d, MIPI_Timing->vtotal / 256);
	LT8911EXB_IIC_Write_byte(0x0e, (u8)MIPI_Timing->vtotal);
	LT8911EXB_IIC_Write_byte(0x0f, MIPI_Timing->vact / 256);
	LT8911EXB_IIC_Write_byte(0x10, (u8)MIPI_Timing->vact);
	LT8911EXB_IIC_Write_byte(0x11, MIPI_Timing->htotal / 256);
	LT8911EXB_IIC_Write_byte(0x12, (u8)MIPI_Timing->htotal);
	LT8911EXB_IIC_Write_byte(0x13, MIPI_Timing->hact / 256);
	LT8911EXB_IIC_Write_byte(0x14, (u8)MIPI_Timing->hact);
	LT8911EXB_IIC_Write_byte(0x15, (u8)MIPI_Timing->vs);
	LT8911EXB_IIC_Write_byte(0x16, (u8)MIPI_Timing->hs);
	LT8911EXB_IIC_Write_byte(0x17, MIPI_Timing->vfp / 256);
	LT8911EXB_IIC_Write_byte(0x18, (u8)MIPI_Timing->vfp);
	LT8911EXB_IIC_Write_byte(0x19, MIPI_Timing->hfp / 256);
	LT8911EXB_IIC_Write_byte(0x1a, (u8)MIPI_Timing->hfp);
}

/* 0xffffff80087a3c50: eDP TX timing, page 0xA8 */
void LT8911EXB_eDP_Video_cfg(void)
{
	LT8911EXB_IIC_Write_byte(0xff, 0xa8);
	LT8911EXB_IIC_Write_byte(0x2d, 0x88);
	LT8911EXB_IIC_Write_byte(0x05, MIPI_Timing->htotal / 256);
	LT8911EXB_IIC_Write_byte(0x06, (u8)MIPI_Timing->htotal);
	LT8911EXB_IIC_Write_byte(0x07, (MIPI_Timing->hs + MIPI_Timing->hbp) / 256);
	LT8911EXB_IIC_Write_byte(0x08, (u8)(MIPI_Timing->hs + MIPI_Timing->hbp));
	LT8911EXB_IIC_Write_byte(0x09, MIPI_Timing->hs / 256);
	LT8911EXB_IIC_Write_byte(0x0a, (u8)MIPI_Timing->hs);
	LT8911EXB_IIC_Write_byte(0x0b, MIPI_Timing->hact / 256);
	LT8911EXB_IIC_Write_byte(0x0c, (u8)MIPI_Timing->hact);
	LT8911EXB_IIC_Write_byte(0x0d, MIPI_Timing->vtotal / 256);
	LT8911EXB_IIC_Write_byte(0x0e, (u8)MIPI_Timing->vtotal);
	LT8911EXB_IIC_Write_byte(0x11, (MIPI_Timing->vs + MIPI_Timing->vbp) / 256);
	LT8911EXB_IIC_Write_byte(0x12, (u8)(MIPI_Timing->vs + MIPI_Timing->vbp));
	LT8911EXB_IIC_Write_byte(0x14, (u8)MIPI_Timing->vs);
	LT8911EXB_IIC_Write_byte(0x15, MIPI_Timing->vact / 256);
	LT8911EXB_IIC_Write_byte(0x16, (u8)MIPI_Timing->vact);
}

/* 0xffffff80087a3f40 */
void LT8911EXB_init(void)
{
	int panel_type;
	u8 postdiv, pcr_m;
	u8 i;

	panel_type = GetIniKeyInt("zxw_Config", "PanelType");	/* 0xffffff80087a3f7c */

	LT8911EXB_IIC_Write_byte(0xff, 0x81);	/* 0xffffff80087a3fa8 */
	LT8911EXB_IIC_Write_byte(0x08, 0x7f);	/* 0xffffff80087a3fc4 */
	LT8911EXB_IIC_Write_byte(0x49, 0xff);	/* 0xffffff80087a3fdc */
	LT8911EXB_IIC_Write_byte(0xff, 0x82);	/* 0xffffff80087a3ff8 */
	LT8911EXB_IIC_Write_byte(0x5a, 0x0e);	/* 0xffffff80087a4014 */
	LT8911EXB_IIC_Write_byte(0xff, 0x81);	/* 0xffffff80087a4030 */
	LT8911EXB_IIC_Write_byte(0x05, 0x06);	/* 0xffffff80087a404c */
	LT8911EXB_IIC_Write_byte(0x43, 0x00);	/* 0xffffff80087a4064 */
	LT8911EXB_IIC_Write_byte(0x44, 0x1f);	/* 0xffffff80087a4080 */
	LT8911EXB_IIC_Write_byte(0x45, 0xf7);	/* 0xffffff80087a409c */
	LT8911EXB_IIC_Write_byte(0x46, 0xf6);	/* 0xffffff80087a40b8 */
	LT8911EXB_IIC_Write_byte(0x49, 0x7f);	/* 0xffffff80087a40d4 */
	LT8911EXB_IIC_Write_byte(0xff, 0x82);	/* 0xffffff80087a40ec */
	LT8911EXB_IIC_Write_byte(0x12, 0x33);	/* 0xffffff80087a4108 */
	LT8911EXB_IIC_Write_byte(0xff, 0x82);	/* 0xffffff80087a4120 */
	LT8911EXB_IIC_Write_byte(0x32, 0x51);	/* 0xffffff80087a413c */
	LT8911EXB_IIC_Write_byte(0x35, 0x22);	/* 0xffffff80087a4158 */
	LT8911EXB_IIC_Write_byte(0x3a, 0x77);	/* 0xffffff80087a4174 */
	LT8911EXB_IIC_Write_byte(0x3b, 0x77);	/* 0xffffff80087a418c */
	LT8911EXB_IIC_Write_byte(0x4c, 0x0c);	/* 0xffffff80087a41a8 */
	LT8911EXB_IIC_Write_byte(0x4d, 0x00);	/* 0xffffff80087a41c0 */
	LT8911EXB_IIC_Write_byte(0xff, 0x82);	/* 0xffffff80087a41d8 */
	LT8911EXB_IIC_Write_byte(0x6a, 0x40);	/* 0xffffff80087a41f4 */
	LT8911EXB_IIC_Write_byte(0x6b, 0x40);	/* 0xffffff80087a420c */

	/* cmp w20,#0x225f ; b.gt  at 0xffffff80087a42cc */
	if (MIPI_Timing->pclk_10khz < 8800) {
		LT8911EXB_IIC_Write_byte(0x6e, 0x82);	/* 0xffffff80087a42ec */
		postdiv = 8;
	} else {
		LT8911EXB_IIC_Write_byte(0x6e, 0x81);	/* 0xffffff80087a4310 */
		postdiv = 4;
	}
	/* and #0xffff ; mul ; umull 0xd1b71759 ; lsr #43  (= / 2500) */
	pcr_m = (u8)((u16)MIPI_Timing->pclk_10khz * postdiv / 2500);

	LT8911EXB_IIC_Write_byte(0xff, 0x85);	/* 0xffffff80087a4348 */
	LT8911EXB_IIC_Write_byte(0xa9, 0x31);	/* 0xffffff80087a4364 */
	LT8911EXB_IIC_Write_byte(0xaa, 0x17);	/* 0xffffff80087a4380 */
	LT8911EXB_IIC_Write_byte(0xab, 0xba);	/* 0xffffff80087a439c */
	LT8911EXB_IIC_Write_byte(0xac, 0xe1);	/* 0xffffff80087a43b8 */
	LT8911EXB_IIC_Write_byte(0xad, 0x47);	/* 0xffffff80087a43d4 */
	LT8911EXB_IIC_Write_byte(0xae, 0x01);	/* 0xffffff80087a43f0 */
	LT8911EXB_IIC_Write_byte(0xae, 0x11);	/* 0xffffff80087a440c */
	LT8911EXB_IIC_Write_byte(0xff, 0x85);	/* 0xffffff80087a4424 */
	LT8911EXB_IIC_Write_byte(0xc0, 0x01);	/* 0xffffff80087a4440 */
	LT8911EXB_IIC_Write_byte(0xb0, 0x00);	/* 0xffffff80087a4458 */
	LT8911EXB_IIC_Write_byte(0xff, 0xd0);	/* 0xffffff80087a4474 */
	LT8911EXB_IIC_Write_byte(0x00, 0x00);	/* 0xffffff80087a448c */
	LT8911EXB_IIC_Write_byte(0x02, 0x08);	/* 0xffffff80087a44a8 */
	LT8911EXB_IIC_Write_byte(0x08, 0x00);	/* 0xffffff80087a44c0 */
	LT8911EXB_IIC_Write_byte(0x0c, 0x80);	/* 0xffffff80087a44dc */
	LT8911EXB_IIC_Write_byte(0x1c, 0x80);	/* 0xffffff80087a44f4 */
	LT8911EXB_IIC_Write_byte(0x24, 0x70);	/* 0xffffff80087a4510 */
	LT8911EXB_IIC_Write_byte(0x31, 0x0a);	/* 0xffffff80087a452c */
	LT8911EXB_IIC_Write_byte(0x25, 0x90);	/* 0xffffff80087a4548 */
	LT8911EXB_IIC_Write_byte(0x2a, 0x3a);	/* 0xffffff80087a4564 */
	LT8911EXB_IIC_Write_byte(0x21, 0x4f);	/* 0xffffff80087a4580 */
	LT8911EXB_IIC_Write_byte(0x22, 0xff);	/* 0xffffff80087a459c */
	LT8911EXB_IIC_Write_byte(0x0a, 0x02);	/* 0xffffff80087a45bc */
	LT8911EXB_IIC_Write_byte(0x38, 0x02);	/* 0xffffff80087a45d4 */
	LT8911EXB_IIC_Write_byte(0x39, 0x04);	/* 0xffffff80087a45f0 */
	LT8911EXB_IIC_Write_byte(0x3a, 0x08);	/* 0xffffff80087a460c */
	LT8911EXB_IIC_Write_byte(0x3b, 0x10);	/* 0xffffff80087a4628 */
	LT8911EXB_IIC_Write_byte(0x3f, 0x04);	/* 0xffffff80087a4644 */
	LT8911EXB_IIC_Write_byte(0x40, 0x08);	/* 0xffffff80087a4660 */
	LT8911EXB_IIC_Write_byte(0x41, 0x10);	/* 0xffffff80087a467c */
	LT8911EXB_IIC_Write_byte(0x42, 0x60);	/* 0xffffff80087a4698 */
	LT8911EXB_IIC_Write_byte(0x1e, 0x0a);	/* 0xffffff80087a46b0 */
	LT8911EXB_IIC_Write_byte(0x23, 0xf0);	/* 0xffffff80087a46cc */
	LT8911EXB_IIC_Write_byte(0x2b, 0x80);	/* 0xffffff80087a46e8 */
	LT8911EXB_IIC_Write_byte(0x26, pcr_m);	/* 0xffffff80087a4700 */

	LT8911EXB_MIPI_Video_Timing();		/* 0xffffff80087a4804 */

	LT8911EXB_IIC_Write_byte(0xff, 0x81);	/* 0xffffff80087a4824 */
	LT8911EXB_IIC_Write_byte(0x03, 0x7b);	/* 0xffffff80087a4840 */
	LT8911EXB_IIC_Write_byte(0x03, 0xff);	/* 0xffffff80087a4858 */
	LT8911EXB_IIC_Write_byte(0xff, 0x87);	/* 0xffffff80087a4874 */
	LT8911EXB_IIC_Write_byte(0x19, 0x31);	/* 0xffffff80087a4890 */
	LT8911EXB_IIC_Write_byte(0x1a, 0x1b);	/* 0xffffff80087a48ac */
	LT8911EXB_IIC_Write_byte(0x1b, 0x00);	/* 0xffffff80087a48c4 */
	LT8911EXB_IIC_Write_byte(0x1c, 0x00);	/* 0xffffff80087a48dc */
	LT8911EXB_IIC_Write_byte(0xff, 0x82);	/* 0xffffff80087a48f8 */
	if (panel_type != 12)			/* cmp w19,#0xc at 0xffffff80087a492c */
		LT8911EXB_IIC_Write_byte(0x09, 0x00);	/* 0xffffff80087a4948 */
	LT8911EXB_IIC_Write_byte(0x02, 0x42);	/* 0xffffff80087a4964 */
	LT8911EXB_IIC_Write_byte(0x03, 0x00);	/* 0xffffff80087a497c */
	LT8911EXB_IIC_Write_byte(0x03, 0x01);	/* 0xffffff80087a4998 */
	LT8911EXB_IIC_Write_byte(0x0a, 0x1b);	/* 0xffffff80087a49b4 */
	LT8911EXB_IIC_Write_byte(0x04, 0x2a);	/* 0xffffff80087a49d0 */
	LT8911EXB_IIC_Write_byte(0xff, 0x87);	/* 0xffffff80087a49ec */
	LT8911EXB_IIC_Write_byte(0x0c, 0x10);	/* 0xffffff80087a4a08 */
	LT8911EXB_IIC_Write_byte(0xff, 0x81);	/* 0xffffff80087a4a24 */
	LT8911EXB_IIC_Write_byte(0x09, 0xfc);	/* 0xffffff80087a4a40 */
	LT8911EXB_IIC_Write_byte(0x09, 0xfd);	/* 0xffffff80087a4a5c */
	LT8911EXB_IIC_Write_byte(0xff, 0x87);	/* 0xffffff80087a4a74 */
	LT8911EXB_IIC_Write_byte(0x0c, 0x11);	/* 0xffffff80087a4a90 */
	if (panel_type != 12) {			/* cmp w19,#0xc at 0xffffff80087a4ae8 */
		LT8911EXB_IIC_Write_byte(0xff, 0x87);	/* 0xffffff80087a4b08 */
		LT8911EXB_IIC_Write_byte(0x13, 0x83);	/* 0xffffff80087a4b24 */
		LT8911EXB_IIC_Write_byte(0x14, 0x41);	/* 0xffffff80087a4b40 */
		LT8911EXB_IIC_Write_byte(0x16, 0x0a);	/* 0xffffff80087a4b5c */
		LT8911EXB_IIC_Write_byte(0x18, 0x0a);	/* 0xffffff80087a4b74 */
		LT8911EXB_IIC_Write_byte(0x19, 0x33);	/* 0xffffff80087a4b90 */
	}
	LT8911EXB_IIC_Write_byte(0xff, 0x87);	/* 0xffffff80087a4bcc */

	/* TX PLL lock poll: 5 tries, counter is u8 ("and w8,w25,#0xff") */
	for (i = 0; i < 5; i++) {
		msleep(5);				/* 0xffffff80087a4bf8 */
		if (LT8911EXB_IIC_Read_byte(0x37) & 0x02) {	/* 0xffffff80087a4c4c / tbnz #1 */
			printk(KERN_ERR "\r\nLT8911 tx pll locked");	/* 0xffffff80087a4d54 */
			LT8911EXB_IIC_Write_byte(0xff, 0x87);	/* 0xffffff80087a4d74 */
			LT8911EXB_IIC_Write_byte(0x1a, 0x36);	/* 0xffffff80087a4d90 */
			LT8911EXB_IIC_Write_byte(0xff, 0x82);	/* 0xffffff80087a4dac */
			LT8911EXB_IIC_Write_byte(0x0a, 0x36);	/* 0xffffff80087a4dc4 */
			LT8911EXB_IIC_Write_byte(0x04, 0x3a);	/* 0xffffff80087a4de0 */
			break;
		}
		printk(KERN_ERR "\r\nLT8911 tx pll unlocked");	/* 0xffffff80087a4c78 */
		LT8911EXB_IIC_Write_byte(0xff, 0x81);	/* 0xffffff80087a4c98 */
		LT8911EXB_IIC_Write_byte(0x09, 0xfc);	/* 0xffffff80087a4cb4 */
		LT8911EXB_IIC_Write_byte(0x09, 0xfd);	/* 0xffffff80087a4ccc */
		LT8911EXB_IIC_Write_byte(0xff, 0x87);	/* 0xffffff80087a4ce8 */
		LT8911EXB_IIC_Write_byte(0x0c, 0x10);	/* 0xffffff80087a4d00 */
		LT8911EXB_IIC_Write_byte(0x0c, 0x11);	/* 0xffffff80087a4d18 */
	}

	LT8911EXB_IIC_Write_byte(0xff, 0x81);	/* 0xffffff80087a4e1c */
	LT8911EXB_IIC_Write_byte(0x07, 0xfe);	/* 0xffffff80087a4e38 */
	LT8911EXB_IIC_Write_byte(0x07, 0xff);	/* 0xffffff80087a4e50 */
	LT8911EXB_IIC_Write_byte(0x0a, 0xfc);	/* 0xffffff80087a4e6c */
	LT8911EXB_IIC_Write_byte(0x0a, 0xfe);	/* 0xffffff80087a4e88 */
	LT8911EXB_IIC_Write_byte(0xff, 0x82);	/* 0xffffff80087a4ea4 */
	LT8911EXB_IIC_Write_byte(0x11, 0x00);	/* 0xffffff80087a4ebc */
	LT8911EXB_IIC_Write_byte(0x13, 0x10);	/* 0xffffff80087a4ed8 */
	LT8911EXB_IIC_Write_byte(0x14, 0x0c);	/* 0xffffff80087a4ef4 */
	LT8911EXB_IIC_Write_byte(0x14, 0x08);	/* 0xffffff80087a4f10 */
	LT8911EXB_IIC_Write_byte(0x13, 0x20);	/* 0xffffff80087a4f2c */
	LT8911EXB_IIC_Write_byte(0xff, 0x82);	/* 0xffffff80087a4f44 */
	LT8911EXB_IIC_Write_byte(0x0e, 0x35);	/* 0xffffff80087a4f60 */
	LT8911EXB_IIC_Write_byte(0xff, 0xa8);	/* 0xffffff80087a4f7c */
	LT8911EXB_IIC_Write_byte(0x27, 0x10);	/* 0xffffff80087a4f98 */
	LT8911EXB_IIC_Write_byte(0x17, 0x10);	/* 0xffffff80087a4fb0 */
	LT8911EXB_IIC_Write_byte(0x18, 0x20);	/* 0xffffff80087a4fcc */
	LT8911EXB_IIC_Write_byte(0xff, 0xa0);	/* 0xffffff80087a4fe8 */
	LT8911EXB_IIC_Write_byte(0x00, 0x00);	/* 0xffffff80087a5000 */
	LT8911EXB_IIC_Write_byte(0x01, 0x80);	/* 0xffffff80087a501c */
}

/* 0xffffff80087a50f0 */
void LT8911EXB_video_check(void)
{
	u32 reg;

	LT8911EXB_IIC_Write_byte(0xff, 0x85);
	LT8911EXB_IIC_Write_byte(0x1d, 0x00);
	LT8911EXB_IIC_Write_byte(0x40, 0xf7);
	LT8911EXB_IIC_Write_byte(0x41, 0x30);
	if (ScrambleMode)				/* ldrb [..#0xcac] 0xffffff80087a5198 */
		LT8911EXB_IIC_Write_byte(0xa1, 0x82);
	else
		LT8911EXB_IIC_Write_byte(0xa1, 0x02);
	LT8911EXB_IIC_Write_byte(0xff, 0x81);
	LT8911EXB_IIC_Write_byte(0x09, 0x7d);
	LT8911EXB_IIC_Write_byte(0x09, 0xfd);
	LT8911EXB_IIC_Write_byte(0xff, 0x85);
	msleep(200);					/* 0xffffff80087a5250 */

	if (LT8911EXB_IIC_Read_byte(0x50) == 0x03) {	/* 0xffffff80087a52d0 */
		reg = LT8911EXB_IIC_Read_byte(0x4d);
		reg = reg * 256 + LT8911EXB_IIC_Read_byte(0x4e);
		reg = reg * 256 + LT8911EXB_IIC_Read_byte(0x4f);
		printk(KERN_ERR "\r\nvideo check: mipi byteclk =  ");
		Debug_DispNum(reg);		/* inlined printk "%d" 0xffffff80087a552c */
	} else {
		printk(KERN_ERR "\r\nvideo check: mipi clk unstable");
	}

	reg = LT8911EXB_IIC_Read_byte(0x76);
	reg = reg * 256 + LT8911EXB_IIC_Read_byte(0x77);
	printk(KERN_ERR "\r\nvideo check: Vtotal =  ");
	Debug_DispNum(reg);

	LT8911EXB_IIC_Write_byte(0xff, 0xd0);
	reg = LT8911EXB_IIC_Read_byte(0x82);
	reg = reg * 256 + LT8911EXB_IIC_Read_byte(0x83);
	reg = reg / 3;					/* umull 0xaaaaaaab >>33 */
	printk(KERN_ERR "\r\nvideo check: Hact(word counter) =  ");
	Debug_DispNum(reg);

	reg = LT8911EXB_IIC_Read_byte(0x85);
	reg = reg * 256 + LT8911EXB_IIC_Read_byte(0x86);
	printk(KERN_ERR "\r\nvideo check: Vact =  ");
	Debug_DispNum(reg);
}

/* 0xffffff80087a57b8 (no caller found; the sysfs test paths inline a copy
 * without the msleep and the read) */
void DpcdWrite(u32 address, u8 Data)
{
	u8 AddressH = 0x0f & (address >> 16);
	u8 AddressM = 0xff & (address >> 8);
	u8 AddressL = 0xff & address;

	LT8911EXB_IIC_Write_byte(0xff, 0xa6);
	LT8911EXB_IIC_Write_byte(0x2b, (0x80 | AddressH));	/* bfxil, 0xffffff80087a5814 */
	LT8911EXB_IIC_Write_byte(0x2b, AddressM);
	LT8911EXB_IIC_Write_byte(0x2b, AddressL);
	LT8911EXB_IIC_Write_byte(0x2b, 0x00);
	LT8911EXB_IIC_Write_byte(0x2b, Data);
	LT8911EXB_IIC_Write_byte(0x2c, 0x00);
	msleep(20);						/* 0xffffff80087a58c0 */
	LT8911EXB_IIC_Read_byte(0x25);				/* result unused */
}

/* 0xffffff80087a5948 */
u8 DpcdRead(u32 address)
{
	u8 DpcdValue = 0x00;
	u8 AddressH = 0x0f & (address >> 16);
	u8 AddressM = 0xff & (address >> 8);
	u8 AddressL = 0xff & address;

	LT8911EXB_IIC_Write_byte(0xff, 0xac);
	LT8911EXB_IIC_Write_byte(0x00, 0x20);
	LT8911EXB_IIC_Write_byte(0xff, 0xa6);
	LT8911EXB_IIC_Write_byte(0x2a, 0x01);
	LT8911EXB_IIC_Write_byte(0xff, 0xa6);
	LT8911EXB_IIC_Write_byte(0x2b, (0x90 | AddressH));	/* bfxil, 0xffffff80087a5a24 */
	LT8911EXB_IIC_Write_byte(0x2b, AddressM);
	LT8911EXB_IIC_Write_byte(0x2b, AddressL);
	LT8911EXB_IIC_Write_byte(0x2b, 0x00);
	LT8911EXB_IIC_Write_byte(0x2c, 0x00);
	msleep(50);						/* 0xffffff80087a5ab0 */

	if ((LT8911EXB_IIC_Read_byte(0x25) & 0x0f) == 0x0c) {
		if (LT8911EXB_IIC_Read_byte(0x39) == 0x22) {
			LT8911EXB_IIC_Read_byte(0x2b);
			DpcdValue = LT8911EXB_IIC_Read_byte(0x2b);
		}
	} else {
		LT8911EXB_IIC_Write_byte(0xff, 0x81);
		LT8911EXB_IIC_Write_byte(0x07, 0xfe);
		LT8911EXB_IIC_Write_byte(0x07, 0xff);
		LT8911EXB_IIC_Write_byte(0x0a, 0xfc);
		LT8911EXB_IIC_Write_byte(0x0a, 0xfe);
	}
	return DpcdValue;
}

/* 0xffffff80087a5d60 */
void LT8911EX_link_train(void)
{
	LT8911EXB_IIC_Write_byte(0xff, 0x85);
	if (ScrambleMode)				/* 0xffffff80087a5da4 */
		LT8911EXB_IIC_Write_byte(0xa1, 0x82);
	else
		LT8911EXB_IIC_Write_byte(0xa1, 0x02);
	LT8911EXB_IIC_Write_byte(0xff, 0xac);
	LT8911EXB_IIC_Write_byte(0x00, 0x60);
	LT8911EXB_IIC_Write_byte(0xff, 0xa6);
	LT8911EXB_IIC_Write_byte(0x2a, 0x00);
	LT8911EXB_IIC_Write_byte(0xff, 0x81);
	LT8911EXB_IIC_Write_byte(0x07, 0xfe);
	LT8911EXB_IIC_Write_byte(0x07, 0xff);
	LT8911EXB_IIC_Write_byte(0x0a, 0xfc);
	LT8911EXB_IIC_Write_byte(0x0a, 0xfe);
	LT8911EXB_IIC_Write_byte(0xff, 0x85);
	LT8911EXB_IIC_Write_byte(0x1a, 0x02);
	LT8911EXB_IIC_Write_byte(0xff, 0xac);
	LT8911EXB_IIC_Write_byte(0x00, 0x64);
	LT8911EXB_IIC_Write_byte(0x01, 0x0a);
	LT8911EXB_IIC_Write_byte(0x0c, 0x85);
	LT8911EXB_IIC_Write_byte(0x0c, 0xc5);
}

/* 0xffffff80087a6028 */
void LT8911EX_link_train_result(void)
{
	u8 i, val;

	LT8911EXB_IIC_Write_byte(0xff, 0xac);
	for (i = 0; i < 10; i++) {
		val = LT8911EXB_IIC_Read_byte(0x82);		/* 0xffffff80087a60fc */
		if (val & 0x20) {				/* tbz #5 0xffffff80087a6130 */
			if ((val & 0x1f) == 0x1e)
				Debug_DispStrNum("\r\nLink train success, 0x82 = ", val);
			else
				Debug_DispStrNum("\r\nLink train fail, 0x82 = ", val);
			Debug_DispStrNum("\r\npanel link rate: ", LT8911EXB_IIC_Read_byte(0x83));
			Debug_DispStrNum("\r\npanel link count: ", LT8911EXB_IIC_Read_byte(0x84));
			break;
		}
		printk(KERN_ERR "\r\nlink trian on going...");
		msleep(100);					/* 0xffffff80087a60ac */
	}
}

/* 0xffffff80087a62a0 (no caller found, method C09/C15) */
void LT8911EXB_MainLoop(void)
{
	int reg;	/* signed compare: b.le/b.ge at 0xffffff80087a64a0/0xffffff80087a64ac */
	u8 val;

	LT8911EXB_IIC_Write_byte(0xff, 0x85);
	if (ScrambleMode)
		LT8911EXB_IIC_Write_byte(0xa1, 0x82);
	else
		LT8911EXB_IIC_Write_byte(0xa1, 0x02);
	LT8911EXB_IIC_Write_byte(0xff, 0x81);
	LT8911EXB_IIC_Write_byte(0x09, 0x7d);
	LT8911EXB_IIC_Write_byte(0x09, 0xfd);
	msleep(50);						/* 0xffffff80087a636c */

	LT8911EXB_IIC_Write_byte(0xff, 0x85);
	reg = LT8911EXB_IIC_Read_byte(0x76);
	reg = reg * 256 + LT8911EXB_IIC_Read_byte(0x77);

	if ((reg > MIPI_Timing->vtotal - 5) && (reg < MIPI_Timing->vtotal + 5)) {
		if (!flag_mipi_on) {
			LT8911EXB_IIC_Write_byte(0xff, 0x81);
			LT8911EXB_IIC_Write_byte(0x03, 0x7b);
			LT8911EXB_IIC_Write_byte(0x03, 0xff);
			LT8911EXB_IIC_Write_byte(0xff, 0xa8);
			LT8911EXB_IIC_Write_byte(0x2d, 0x88);
			flag_mipi_on = 1;
			printk(KERN_ERR "\r\nPCR reset");
		}
	} else {
		LT8911EXB_IIC_Write_byte(0xff, 0xa8);
		LT8911EXB_IIC_Write_byte(0x2d, 0x8c);
		flag_mipi_on = 0;
	}

	LT8911EXB_IIC_Write_byte(0xff, 0xd0);
	val = LT8911EXB_IIC_Read_byte(0x87);
	printk(KERN_ERR "\r\nReg0xD087 =  ");
	Debug_DispStrNum(" ", val);
	printk(KERN_ERR "\r\n ");
	if (val & 0x10)
		printk(KERN_ERR "\r\nPCR Clock stable");
	else
		printk(KERN_ERR "\r\nPCR Clock unstable");
	printk(KERN_ERR "\r\n ");
}

/* 0xffffff80087a66d8 */
void LT8911EX_TxSwingPreSet(void)
{
	LT8911EXB_IIC_Write_byte(0xff, 0x82);
	LT8911EXB_IIC_Write_byte(0x22, Swing_Setting1[Level]);	/* lane 0 */
	LT8911EXB_IIC_Write_byte(0x23, Swing_Setting2[Level]);
	LT8911EXB_IIC_Write_byte(0x24, 0x80);
	LT8911EXB_IIC_Write_byte(0x25, 0x00);
	LT8911EXB_IIC_Write_byte(0x26, Swing_Setting1[Level]);	/* lane 1 */
	LT8911EXB_IIC_Write_byte(0x27, Swing_Setting2[Level]);
	LT8911EXB_IIC_Write_byte(0x28, 0x80);
	LT8911EXB_IIC_Write_byte(0x29, 0x00);
	/* INFERENCE: "lane 0"/"lane 1" names; the binary gives only the regs. */
}

/* 0xffffff80087a6850 */
void PCR_Status(void)
{
	u8 val;

	LT8911EXB_IIC_Write_byte(0xff, 0xd0);
	val = LT8911EXB_IIC_Read_byte(0x87);
	printk(KERN_ERR "\r\nReg0xD087 =\t");
	Debug_DispStrNum(" ", val);
	printk(KERN_ERR "\r\n ");
	if (val & 0x10)
		printk(KERN_ERR "\r\nPCR Clock stable");
	else
		printk(KERN_ERR "\r\nPCR Clock unstable");
	printk(KERN_ERR "\r\n ");
}

/* 0xffffff80087a6980 (no caller; the compiler inlined the same code in
 * init_lt8911exb and lt8911exb_store) */
void Reset_LT8911EXB(void)
{
	if (chip_reset_gpio >= 0) {	/* never true: chip_reset_gpio == -1 */
		gpio_set_value(chip_reset_gpio, 0);	/* gpiod_set_raw_value(gpio_to_desc(), 0) */
		msleep(100);
		gpio_set_value(chip_reset_gpio, 1);
		msleep(100);
	}
}

/* 0xffffff80087a69d8 (no caller found, method C09/C15) */
void LT8911_MainLoop(void)
{
	u16 reg16;
	int reg;	/* signed compare: b.le/b.ge at 0xffffff80087a6e4c/0xffffff80087a6e58 */
	u8 val;

	LT8911EXB_IIC_Write_byte(0xff, 0x85);
	if (ScrambleMode)
		LT8911EXB_IIC_Write_byte(0xa1, 0x82);
	else
		LT8911EXB_IIC_Write_byte(0xa1, 0x02);
	LT8911EXB_IIC_Write_byte(0xff, 0x81);
	LT8911EXB_IIC_Write_byte(0x09, 0x7d);
	LT8911EXB_IIC_Write_byte(0x09, 0xfd);
	msleep(50);						/* 0xffffff80087a6aa8 */

	LT8911EXB_IIC_Write_byte(0xff, 0xd0);
	reg16 = LT8911EXB_IIC_Read_byte(0x82);
	reg16 = reg16 * 256 + LT8911EXB_IIC_Read_byte(0x83);	/* "and #0xffff" */
	reg16 = reg16 / 3;
	printk(KERN_ERR "\r\nHact(word counter) =  ");
	Debug_DispNum(reg16);
	printk(KERN_ERR "\r\n ");

	reg = LT8911EXB_IIC_Read_byte(0x85);
	reg = reg * 256 + LT8911EXB_IIC_Read_byte(0x86);
	printk(KERN_ERR "\r\nVact =  ");
	Debug_DispNum(reg);
	printk(KERN_ERR "\r\n ");

	LT8911EXB_IIC_Write_byte(0xff, 0x85);
	reg = LT8911EXB_IIC_Read_byte(0x76);
	reg = reg * 256 + LT8911EXB_IIC_Read_byte(0x77);
	printk(KERN_ERR "\r\nvideo check: Vtotal =  ");
	Debug_DispNum(reg);
	printk(KERN_ERR "\r\n ");

	if ((reg > MIPI_Timing->vtotal - 5) && (reg < MIPI_Timing->vtotal + 5)) {
		if (!flag_mipi_on) {
			LT8911EXB_IIC_Write_byte(0xff, 0x81);
			LT8911EXB_IIC_Write_byte(0x03, 0x7b);
			LT8911EXB_IIC_Write_byte(0x03, 0xff);
			LT8911EXB_IIC_Write_byte(0xff, 0xa8);
			LT8911EXB_IIC_Write_byte(0x2d, 0x88);
			flag_mipi_on = 1;
			printk(KERN_ERR "\r\nPCR reset");
		}
	} else {
		LT8911EXB_IIC_Write_byte(0xff, 0xa8);
		LT8911EXB_IIC_Write_byte(0x2d, 0x8c);
		flag_mipi_on = 0;
	}

	LT8911EXB_IIC_Write_byte(0xff, 0xd0);
	val = LT8911EXB_IIC_Read_byte(0x87);
	printk(KERN_ERR "\r\nReg0xD087 =  ");
	Debug_DispStrNum(" ", val);
	printk(KERN_ERR "\r\n ");
	if (val & 0x10)
		printk(KERN_ERR "\r\nPCR Clock stable");
	else
		printk(KERN_ERR "\r\nPCR Clock unstable");
	printk(KERN_ERR "\r\n ");
}

/* 0xffffff80087a7080 */
void LT8911EXB_LinkTrainResultCheck(void)
{
	u8 i, val;

	LT8911EXB_IIC_Write_byte(0xff, 0xac);
	for (i = 0; i < 10; i++) {
		val = LT8911EXB_IIC_Read_byte(0x82);		/* 0xffffff80087a7158 */
		if (val & 0x20) {
			if ((val & 0x1f) == 0x1e) {
				Debug_DispStrNum("\r\nedp link train successed: ", val);
			} else {
				Debug_DispStrNum("\r\nedp link train failed: ", val);
				LT8911EXB_IIC_Write_byte(0xff, 0xac);
				LT8911EXB_IIC_Write_byte(0x00, 0x00);
				LT8911EXB_IIC_Write_byte(0x01, 0x0a);
				LT8911EXB_IIC_Write_byte(0x14, 0x80);
				LT8911EXB_IIC_Write_byte(0x14, 0x81);
				msleep(50);			/* 0xffffff80087a7258 */
				LT8911EXB_IIC_Write_byte(0x14, 0x84);
				msleep(50);			/* 0xffffff80087a727c */
				LT8911EXB_IIC_Write_byte(0x14, 0xc0);
			}
			Debug_DispStrNum("\r\npanel link rate: ", LT8911EXB_IIC_Read_byte(0x83));
			Debug_DispStrNum("\r\npanel link count: ", LT8911EXB_IIC_Read_byte(0x84));
			break;
		}
		msleep(100);					/* 0xffffff80087a7108 */
	}
}

/* 0xffffff80087a73e0 */
static int lt8911exb_i2c_test(struct i2c_client *client)
{
	int retry;
	int ret = -1;

	for (retry = 1; retry < 3; retry++) {		/* cmp w24,#3 0xffffff80087a75c0 */
		LT8911EXB_IIC_Write_byte(0xff, 0x81);
		LT8911EXB_IIC_Write_byte(0x08, 0x7f);
		printk(KERN_ERR "=============i2c_read 0x00 : 0x%02x=======================\n",
		       (u8)i2c_read(client, 0x00));
		printk(KERN_ERR "=============i2c_read 0x01 : 0x%02x=======================\n",
		       (u8)i2c_read(client, 0x01));
		ret = i2c_read(client, 0x02);
		printk(KERN_ERR "=============i2c_read 0x02 : 0x%02x=======================\n",
		       (u8)ret);
		if (ret > 0)				/* b.gt 0xffffff80087a7598 */
			return 0;
		dev_err(&client->dev, "i2c test failed attempt %d: %d\n", retry, ret);
		msleep(20);				/* 0xffffff80087a75b8 */
	}
	return ret;
}

/* 0xffffff80087a7740 */
static int lt8911exb_pm_suspend(struct device *dev)
{
	lt8911exb_active = 0;
	printk(KERN_ERR "=====lt8911exb_pm_suspend=====\n");
	return 0;
}

/* 0xffffff80087a7768 */
static int lt8911exb_pm_resume(struct device *dev)
{
	lt8911exb_active = 1;
	printk(KERN_ERR "=====lt8911exb_pm_resume=====\n");
	return 0;
}

/* Common tail of init_lt8911exb, test_lcd_1080p and test_lcd.
 * INFERENCE: this helper is not in the binary; each of the three
 * functions has its own copy (0xffffff80087a901c, 0xffffff80087a8e38,
 * 0xffffff80087aa8ec). Only init_lt8911exb calls LT8911EX_TxSwingPreSet. */
static void lt8911exb_train_and_check(bool swing)
{
	Read_DPCD010A = DpcdRead(0x10a) & 0x01;
	printk(KERN_ERR "\r\n");
	printk(KERN_ERR "%s%d\n", "\r\nDPCD010Ah:%x,", Read_DPCD010A);
	ScrambleMode = (Read_DPCD010A != 0);

	LT8911EX_link_train();
	if (swing)
		LT8911EX_TxSwingPreSet();
	LT8911EXB_LinkTrainResultCheck();
	LT8911EX_link_train_result();
	LT8911EXB_video_check();
	PCR_Status();
}

/* 0xffffff80087a7798. sysfs store '1' calls it. Straight-line inline
 * write list (168 writes) with fixed 1920x1080 values; no PLL poll, no
 * TxSwingPreSet call (the swing writes are part of the list). */
void test_lcd_1080p(void)
{
	size_t i;

	for (i = 0; i < ARRAY_SIZE(lt8911exb_test_1080p_seq); i++)
		LT8911EXB_IIC_Write_byte(lt8911exb_test_1080p_seq[i].reg,
					 lt8911exb_test_1080p_seq[i].val);
	lt8911exb_train_and_check(false);
	printk(KERN_ERR "=====lt8911exb_test 1080p finished!=====\n");
}

/* 0xffffff80087a8ee0. dsi_panel_post_enable (0xffffff80087a1388) calls it
 * with ini values: ScreenWidth, ScreenHeight, ScreenBitDepth != 0, FrameRate,
 * EDPDriveStrength. */
void init_lt8911exb(int width, int height, int bitdepth_nonzero, int framerate,
		    int drive_strength)
{
	int panel_type;
	int fps;

	/* This function does not read bitdepth_nonzero (w2). The GetIniKeyInt
	 * call overwrites the register before any use. */
	panel_type = GetIniKeyInt("zxw_Config", "PanelType");	/* 0xffffff80087a8f14 */

	if (!lt8911_probe_success)
		return;

	if ((unsigned int)(drive_strength - 1) < 9)		/* 1..9 */
		Level = drive_strength + 2;

	if (width == 1920 && height == 1200) {
		msleep(500);
		if (panel_type == 12)
			MIPI_Timing = &MIPI_Timing_kw_NV1_1920x1200;
		else if (panel_type == 13)
			MIPI_Timing = &MIPI_Timing_kw_NV2_1920x1200;
		else
			MIPI_Timing = &MIPI_Timing_1920x1200;
	} else {
		msleep(500);
		MIPI_Timing = &MIPI_Timing_1920x1080;
	}

	fps = (framerate < 15) ? 60 : framerate;
	/* This changes the static table in place. A second call scales again. */
	MIPI_Timing->pclk_10khz = MIPI_Timing->pclk_10khz * fps / 60;

	if (chip_reset_gpio >= 0) {	/* inlined Reset_LT8911EXB; never true */
		gpio_set_value(chip_reset_gpio, 0);
		msleep(100);
		gpio_set_value(chip_reset_gpio, 1);
		msleep(100);
	}

	LT8911EXB_eDP_Video_cfg();
	LT8911EXB_init();
	lt8911exb_train_and_check(true);
	printk(KERN_ERR "===============init_lt8911exb==============\n");
}

/* 0xffffff80087a90a0. sysfs store '0' calls it. Straight-line inline
 * write list (182 writes) with fixed values. It contains three groups of
 * page 0xA6 writes 0x2b x5 + 0x2c, each followed by A6:0x25 = 0x01 (a write,
 * not the read that DpcdWrite does). No msleep, no PLL poll, no
 * TxSwingPreSet call. */
void test_lcd(void)
{
	size_t i;

	for (i = 0; i < ARRAY_SIZE(lt8911exb_test_seq); i++)
		LT8911EXB_IIC_Write_byte(lt8911exb_test_seq[i].reg,
					 lt8911exb_test_seq[i].val);
	lt8911exb_train_and_check(false);
	printk(KERN_ERR "=====lt8911exb_test finished!=====\n");
}

/* ------------------------------------------------------------------ */
/* sysfs timing parser                                                 */
/* ------------------------------------------------------------------ */

static int splitstr_index;		/* 0xffffff800a2b0cc8 splitstr.index */
static char splitstr_ret[100];		/* 0xffffff800a2b0ccc splitstr.ret (0x64 bytes) */

/* 0xffffff80087aa990 (also inlined in get_timing) */
char *splitstr(char *str, char delim)
{
	int n = 0;
	char c;

	do {
		c = str[splitstr_index];
		if (c == delim) {
			if (n != 0)
				break;
		} else {
			if (c == '\0') {
				if (n == 0) {
					splitstr_index = 0;
					return NULL;
				}
				break;
			}
			splitstr_ret[n++] = c;
		}
		splitstr_index++;
	} while (n < 99);
	splitstr_ret[n] = '\0';
	return splitstr_ret;
}

/* INFERENCE: name. The binary inlines this conversion twice per token
 * (once for the store, once for the printk). */
static unsigned long lt_str2ul(char *s)
{
	char c;
	size_t len;

	while (isspace(*s))
		s++;
	c = *s;
	if (c == '-' || c == '+')
		return simple_strtoul(s + 1, NULL, 10);
	if (c == '\0')
		return simple_strtoul(s, NULL, 0);
	len = strlen(s);
	return simple_strtoul(s, NULL, (tolower(s[len - 1]) == 'h') ? 16 : 0);
}

/* 0xffffff80087aa9f8. Input: comma list "hfp,hs,hbp,hact,htotal,vfp,vs,
 * vbp,vact,vtotal,pclk_10khz". Writes into the table that MIPI_Timing
 * points to (NULL before the first init_lt8911exb call). */
void get_timing(char *buf)
{
	static const char * const fmt[] = {
		KERN_ERR "hfp is:%d\n", KERN_ERR "hs is:%d\n", KERN_ERR "hbp is:%d\n",
		KERN_ERR "hact is:%d\n", KERN_ERR "htotal is:%d\n", KERN_ERR "vfp is:%d\n",
		KERN_ERR "vs is:%d\n", KERN_ERR "vbp is:%d\n", KERN_ERR "vact is:%d\n",
		KERN_ERR "vtotal is:%d\n", KERN_ERR "pclk_10khz is:%d\n",
	};
	int *field;
	char *tok;
	int idx = 0;

	/* INFERENCE: the binary uses a switch with 11 cases; an index into
	 * the struct gives the same stores (struct is 11 consecutive ints). */
	while ((tok = splitstr(buf, ',')) != NULL) {
		if (idx <= 10) {
			field = (int *)MIPI_Timing + idx;
			*field = lt_str2ul(tok);
			printk(fmt[idx], (int)lt_str2ul(tok));
		}
		idx++;
	}
}

/* ------------------------------------------------------------------ */
/* Driver glue                                                         */
/* ------------------------------------------------------------------ */

/* 0xffffff80087ab2d8 */
static ssize_t lt8911exb_show(struct device *dev, struct device_attribute *attr,
			      char *buf)
{
	/* This function does not fill buf. A NULL dereference occurs if MIPI_Timing is still NULL. */
	printk(KERN_ERR "Vtotal = %d\n", MIPI_Timing->vtotal);
	return 1;
}

/* 0xffffff80087ab308 */
static ssize_t lt8911exb_store(struct device *dev, struct device_attribute *attr,
			       const char *buf, size_t count)
{
	if (buf[0] == 'b') {
		get_timing((char *)buf + 1);
	} else if (buf[0] == '1') {
		if (chip_reset_gpio >= 0) {	/* inlined reset, never true */
			gpio_set_value(chip_reset_gpio, 0);
			msleep(100);
			gpio_set_value(chip_reset_gpio, 1);
			msleep(100);
		}
		test_lcd_1080p();
	} else if (buf[0] == '0') {
		if (chip_reset_gpio >= 0) {
			gpio_set_value(chip_reset_gpio, 0);
			msleep(100);
			gpio_set_value(chip_reset_gpio, 1);
			msleep(100);
		}
		test_lcd();
	}
	printk(KERN_ERR "lt8911exb_store : %s\n", buf);
	return count;
}

/* 0xffffff800a0d6ca8: name "lt8911exb", mode 0x1b4 (0664) */
static DEVICE_ATTR(lt8911exb, 0664, lt8911exb_show, lt8911exb_store);

/* 0xffffff80087ab1a0 */
static int lt8911exb_probe(struct i2c_client *client, const struct i2c_device_id *id)
{
	struct kobject *kobj;
	int ret;

	/* Probe creates it before the panel_chip_type test and does not free it on an error. */
	kobj = kobject_create_and_add("lt8911exb", NULL);	/* /sys/lt8911exb */

	if (panel_chip_type != 0)
		return -1;

	/* UNKNOWN: type of the 0x330-byte object. The code stores the pointer in
	 * g_client (0xffffff80087ab204) and overwrites it at 0xffffff80087ab210. */
	g_client = devm_kzalloc(&client->dev, 0x330, GFP_KERNEL);
	if (!g_client)
		return -ENOMEM;
	g_client = client;

	if (!i2c_check_functionality(to_i2c_adapter(client->dev.parent), I2C_FUNC_I2C)) {
		dev_err(&client->dev, "I2C/SMBus block functionality not supported!\n");
		return -ENODEV;
	}

	printk(KERN_ERR "=======client->addr===========: %d\n", client->addr);

	if (lt8911exb_i2c_test(client))
		return -EINVAL;

	ret = sysfs_create_file(kobj, &dev_attr_lt8911exb.attr);
	if (ret < 0)
		kobject_del(kobj);

	lt8911_probe_success = 1;	/* set also when sysfs_create_file failed */
	printk(KERN_ERR "=====lt8911exb_probe===== %d \n", ret);
	return 0;
}

/* 0xffffff80087ab2b8 */
static int lt8911exb_remove(struct i2c_client *client)
{
	printk(KERN_ERR "=====lt8911exb_remove=====\n");
	return 0;
}

/* 0xffffff80095a97d0: 2 x of_device_id (0xc8 each), compatible at +0x40 */
static const struct of_device_id lt8911exb_match[] = {
	{ .compatible = "lht,lt8911" },
	{ },
};

/* 0xffffff80095a9960: only .suspend (+0x10) and .resume (+0x18) set (RELA) */
static const struct dev_pm_ops lt8911exb_pm_ops = {
	.suspend = lt8911exb_pm_suspend,
	.resume = lt8911exb_pm_resume,
};

/* 0xffffff800a0d6cc8: RELA entries at +0x10 probe, +0x18 remove,
 * +0x40 driver.name, +0x68 of_match_table, +0xa8 pm. id_table = NULL. */
static struct i2c_driver lt8911exb_driver = {
	.probe = lt8911exb_probe,
	.remove = lt8911exb_remove,
	.driver = {
		.name = "lt8911exb",
		.of_match_table = lt8911exb_match,
		.pm = &lt8911exb_pm_ops,
	},
};

/* lt8911exb_driver_init 0xffffff8009c4d268: i2c_register_driver(NULL, &drv)
 * (initcall level 6, __initcall_lt8911exb_driver_init6 0xffffff8009cdfb78)
 * lt8911exb_driver_exit 0xffffff8009c89800: i2c_del_driver(&drv) */
module_i2c_driver(lt8911exb_driver);

MODULE_LICENSE("GPL");	/* UNKNOWN: built-in object; no modinfo string checked */
