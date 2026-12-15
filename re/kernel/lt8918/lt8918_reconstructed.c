// SPDX-License-Identifier: GPL-2.0
/*
 * lt8918_reconstructed.c - C reconstruction of the "zxw_lt8918"
 * platform driver and the LT8918L bring-up code built into kernel
 * 4.14.190-perf #54.
 *
 * Source binary: vmlinux54.elf, sha256
 *   677aef0735e5272ab76c820cbbc4f12a3744001dd70b85644544c8e8b9901c04
 * Object range in .text: 0xffffff8008bb7080 .. 0xffffff8008bb8a98
 * Method: llvm-objdump + Ghidra 12.2 headless decompile (see method.tsv).
 *
 * Bus access path:
 *   msm_sensor_driver_probe (0xffffff8008bacb98) calls init_sensor_lt8918()
 *   for userspace slave_info sensor_id == 0x1603 (cmp at
 *   0xffffff8008bad094). All register access uses
 *   icci_smbus_*_byte_data(g_lt8918_ctrl, ...) -> CCI (platform sensor) or
 *   QUP. There is no mutex around the I/O in this object.
 *   Before that, msm_sensor_match_id (0xffffff8008baf170) writes
 *   lt8918_probe_setting {0xff=0x60, 0xee=0x01} with i2c_write_table when
 *   sensor_name == "lt8918", then reads the 16-bit chip ID.
 *
 * Inline functions: in the binary, the compiler inlines vdSet_Reg_Bank,
 * Write_I2C_Byte, Read_I2C_Byte, vdLT8918L_I2c_Enable, vdLT8918L_RX_Reset and
 * vdLT8918L_TX_DPHY_Logic_Reset at their call sites. This file calls them by
 * name.
 */
#include <linux/module.h>
#include <linux/kernel.h>
#include <linux/platform_device.h>
#include <linux/of.h>
#include <linux/delay.h>
#include <linux/mutex.h>
#include <linux/string.h>
#include <linux/kobject.h>
#include <linux/sysfs.h>
#include <linux/device.h>
#include "msm_sensor.h"
#include "lt8918_reconstructed.h"

/* D 0xffffff800a14d0f8 (initial data read from vmlinux) */
struct lt8918_video_timing timing = {
	.hfp = 20, .hs = 4, .hbp = 3, .hact = 800, .htotal = 827,
	.vfp = 6, .vs = 8, .vbp = 8, .vact = 480, .vtotal = 502,
};
/* D 0xffffff800a14d120 = 0x0228 (u16: ldrh/strh) */
u16 rd_dly = 0x228;

/* B 0xffffff800a2df6f8 */
struct msm_sensor_ctrl_t *g_lt8918_ctrl;
/* b 0xffffff800a2df700 (byte; vdInit_LT8918L_State tests it with "& 1") */
static bool FlagNormalMode;
/*
 * b 0xffffff800a2df708. UNKNOWN: this object has no mutex_init() for this
 * mutex (lt8918_probe has none). The code uses the mutex with its zero
 * initial value.
 */
static struct mutex file_operation;

/*
 * Data that msm_sensor_match_id uses for this chip. Kallsyms places
 * lt8918_probe_reg (D 0xffffff800a14cdf0) and lt8918_probe_setting
 * (D 0xffffff800a14ce00) between msm_sensor_driver_subdev_info and
 * msm_sensor_cci_func_tbl. Because of this, msm_sensor.c probably defines
 * them, not this object. Contents (relocated pointer from .rela.dyn):
 *
 * struct msm_camera_i2c_reg_array lt8918_probe_reg[] = {
 *	{ .reg_addr = 0x00ff, .reg_data = 0x0060, .delay = 0 },
 *	{ .reg_addr = 0x00ee, .reg_data = 0x0001, .delay = 0 },
 * };
 * struct msm_camera_i2c_reg_setting lt8918_probe_setting = {
 *	.reg_setting = lt8918_probe_reg, .size = 2,
 *	.addr_type = MSM_CAMERA_I2C_BYTE_ADDR, .data_type = MSM_CAMERA_I2C_BYTE_DATA,
 *	.delay = 60,
 * };
 */

/* 0xffffff8008bb7080 */
void init_sensor_lt8918(struct msm_sensor_ctrl_t *s_ctrl)
{
	printk(KERN_ERR "======init_sensor_lt8918=====\n");
	g_lt8918_ctrl = s_ctrl;
}

/* 0xffffff8008bb70b0 */
void Write_I2C_Byte(u8 reg, u8 val)
{
	icci_smbus_write_byte_data(g_lt8918_ctrl, reg, val);
}

/* 0xffffff8008bb70d8 */
u8 Read_I2C_Byte(u8 reg)
{
	u8 val;

	if (icci_smbus_read_byte_data(g_lt8918_ctrl, reg, &val) < 0)
		return 0;
	return val;
}

/* 0xffffff8008bb7138 */
void vdSet_Reg_Bank(u8 bank)
{
	msleep(10);
	Write_I2C_Byte(0xff, bank);
}

/* 0xffffff8008bb7170 (no BL caller; inlined copy in vdInit_LT8918L_State) */
void vdLT8918L_I2c_Enable(void)
{
	vdSet_Reg_Bank(0x60);
	Write_I2C_Byte(0xee, 0x01);
}

/* 0xffffff8008bb71b8 */
bool vdLT8918L_CheckID(void)
{
	u8 id0, id1;

	vdSet_Reg_Bank(0x60);
	id0 = Read_I2C_Byte(0x00);
	id1 = Read_I2C_Byte(0x01);
	printk(KERN_ERR "\r\nlt8918 Chip ID : ");
	printk(KERN_ERR "%d", id0);
	printk(KERN_ERR "%d", id1);
	return id0 == 0x16 && id1 == 0x03;
}

/* 0xffffff8008bb72a0 */
void vdLT8918L_DesscPll_Init(void)
{
	vdSet_Reg_Bank(0x70);
	Write_I2C_Byte(0x38, 0x00);
	vdSet_Reg_Bank(0x80);
	Write_I2C_Byte(0xa1, 0x00);
	Write_I2C_Byte(0xa5, 0xea);
	Write_I2C_Byte(0xa9, 0x91);
	Write_I2C_Byte(0xaa, 0x47);
	Write_I2C_Byte(0xab, 0xae);
	Write_I2C_Byte(0xac, 0x14);
	Write_I2C_Byte(0xad, 0x00);
	Write_I2C_Byte(0xad, 0x02);
}

/* clock-meter result: ((r30 & 0xf) << 16) | (r31 << 8) | r32 on bank 0x80.
 * UNKNOWN: if the source had a helper for this. The binary repeats it
 * inline in each user. */
static u32 lt8918_read_clk(void)
{
	u32 clk;

	clk = (Read_I2C_Byte(0x30) & 0x0f) << 16;
	clk |= Read_I2C_Byte(0x31) << 8;
	clk |= Read_I2C_Byte(0x32);
	return clk;
}

/* 0xffffff8008bb7388 */
void vdLT8918L_TxPll_Output_Config(void)
{
	u8 ucByteClk;

	vdSet_Reg_Bank(0x80);
	Write_I2C_Byte(0x38, 0x16);
	Write_I2C_Byte(0x33, FlagNormalMode ? 0x10 : 0x0c);
	msleep(30);
	vdSet_Reg_Bank(0x80);
	ucByteClk = lt8918_read_clk() / 1000 + 5;	/* (x/1000+5)&0xff */
	printk(KERN_ERR "\r\nByte clock: ");
	printk(KERN_ERR "%d", ucByteClk);
	vdSet_Reg_Bank(0x70);
	Write_I2C_Byte(0x30, 0x00);
	Write_I2C_Byte(0x31, 0x2c);
	Write_I2C_Byte(0x33, (ucByteClk * 16) / 25 - 2);
	Write_I2C_Byte(0x34, 0x02);
	Write_I2C_Byte(0x24, 0x44);
	Write_I2C_Byte(0x23, 0x2f);
	Write_I2C_Byte(0x23, 0xaf);
	Write_I2C_Byte(0x23, 0x9f);
}

/* 0xffffff8008bb75b0 */
void vdLT8918L_PtnData_Config(void)
{
	vdSet_Reg_Bank(0x80);
	Write_I2C_Byte(0xbe, 0xc0);
	Write_I2C_Byte(0xbf, 0x02);
	Write_I2C_Byte(0xc0, 0xff);
	Write_I2C_Byte(0xc1, 0x00);
	Write_I2C_Byte(0xc2, timing.hs + timing.hbp);
	Write_I2C_Byte(0xc3, timing.vs + timing.vbp);
	Write_I2C_Byte(0xc4, timing.hact / 256);
	Write_I2C_Byte(0xc5, timing.hact);
	Write_I2C_Byte(0xc6, timing.vact / 256);
	Write_I2C_Byte(0xc7, timing.vact);
	Write_I2C_Byte(0xc8, timing.htotal / 256);
	Write_I2C_Byte(0xc9, timing.htotal);
	Write_I2C_Byte(0xca, timing.vtotal / 256);
	Write_I2C_Byte(0xcb, timing.vtotal);
	Write_I2C_Byte(0xcc, 0x00);
	Write_I2C_Byte(0xcd, timing.hs);
	Write_I2C_Byte(0xce, timing.vs);
}

/* 0xffffff8008bb7748 */
void vdLT8918L_TxDPhy_Config(void)
{
	u32 clk;
	u8 b;

	vdSet_Reg_Bank(0x80);
	Write_I2C_Byte(0x33, 0x09);
	msleep(30);
	vdSet_Reg_Bank(0x80);
	clk = lt8918_read_clk();
	printk(KERN_ERR "\r\nMIPI Byte clock: ");
	printk(KERN_ERR "%d", clk);
	b = clk / 1000;
	vdSet_Reg_Bank(0x83);
	Write_I2C_Byte(0x40, 0x00);
	Write_I2C_Byte(0x41, b / 12 + 8);
	Write_I2C_Byte(0x42, b / 12 + 1);
	Write_I2C_Byte(0x43, b / 25);
	Write_I2C_Byte(0x44, b / 5);
	Write_I2C_Byte(0x46, b / 20 + 1);
	Write_I2C_Byte(0x47, b / 18 + 2);
	Write_I2C_Byte(0x48, b / 10 + 8);
	Write_I2C_Byte(0x4a, b / 6 + (b / 18 + 2) + (b / 20 + 1) + 1);
}

/* 0xffffff8008bb79a8 */
void vdLT8918L_MLRX_Init(void)
{
	vdSet_Reg_Bank(0x70);
	Write_I2C_Byte(0x01, 0x80);
	Write_I2C_Byte(0x03, 0x48);
	Write_I2C_Byte(0x04, 0xa2);
	Write_I2C_Byte(0x0c, 0x80);
	Write_I2C_Byte(0x13, 0x80);
	Write_I2C_Byte(0x18, 0x50);
	Write_I2C_Byte(0x38, 0xb0);
	Write_I2C_Byte(0x1c, 0x41);
}

/* 0xffffff8008bb7a60 */
void vdLT8918L_Input_Config(void)
{
	msleep(5);
	vdSet_Reg_Bank(0x80);
	Write_I2C_Byte(0x02, 0x00);
	msleep(100);
	vdSet_Reg_Bank(0x80);
	Write_I2C_Byte(0x33, 0x2d);
	printk(KERN_ERR "\r\nSelect inputmode=bt601");
	vdSet_Reg_Bank(0x80);
	Write_I2C_Byte(0x03, 0x30);
	Write_I2C_Byte(0x16, (timing.hs + timing.hbp) / 256);
	Write_I2C_Byte(0x17, timing.hs + timing.hbp);
	Write_I2C_Byte(0x18, (timing.vs + timing.vbp) / 256);
	Write_I2C_Byte(0x19, timing.vs + timing.vbp);
	Write_I2C_Byte(0x1a, timing.hact / 256);
	Write_I2C_Byte(0x1b, timing.hact);
	Write_I2C_Byte(0x1c, timing.vact / 256);
	Write_I2C_Byte(0x1d, timing.vact);
}

/* 0xffffff8008bb7bf0 */
void vdLT8918L_TxPrtcl_Config(void)
{
	vdSet_Reg_Bank(0x83);
	Write_I2C_Byte(0x12, rd_dly >> 8);	/* ldrb [rd_dly+1] */
	Write_I2C_Byte(0x13, rd_dly);		/* ldrb [rd_dly]   */
	printk(KERN_ERR "========rd_dly============= %d \n", rd_dly);
	Write_I2C_Byte(0x16, timing.vact / 256);
	Write_I2C_Byte(0x17, timing.vact);
	Write_I2C_Byte(0x19, 0x01);
	Write_I2C_Byte(0x1a, 0x01);
	Write_I2C_Byte(0x1b, 0x01);
	Write_I2C_Byte(0x1c, timing.hact / 256);
	Write_I2C_Byte(0x1d, timing.hact);
	Write_I2C_Byte(0x10, 0x58);
	Write_I2C_Byte(0x1f, 0x04);
	Write_I2C_Byte(0x11, 0x2c);
	Write_I2C_Byte(0x14, timing.vs + timing.vbp - 1);
	Write_I2C_Byte(0x15, 0x01);
	Write_I2C_Byte(0x18, 0x00);
	printk(KERN_ERR "\r\nmipi video setting:");
	printk(KERN_ERR "\r\nhfp, hs, hbp, hact, htotal = ");
	printk(KERN_ERR "%d", timing.hfp);
	printk(KERN_ERR "%d", timing.hs);
	printk(KERN_ERR "%d", timing.hbp);
	printk(KERN_ERR "%d", timing.hact);
	printk(KERN_ERR "%d", timing.htotal);
	printk(KERN_ERR "\r\nvfp, vs, vbp, vact, vtotal = ");
	printk(KERN_ERR "%d", timing.vfp);
	printk(KERN_ERR "%d", timing.vs);
	printk(KERN_ERR "%d", timing.vbp);
	printk(KERN_ERR "%d", timing.vact);
	printk(KERN_ERR "%d", timing.vtotal);
}

/* 0xffffff8008bb7e00 (no BL caller found) */
void vdLT8918L_Loop(void)
{
	vdLT8918L_TxPrtcl_Config();
	msleep(100);
}

/* 0xffffff8008bb7e20 */
void vdLT8918L_Video_check(void)
{
	u8 sync_pol, vs, vbp, vfp;
	u32 htotal, vtotal, hact, vact, hs, hbp, hfp;
	u32 pclk, dclk;

	printk(KERN_ERR "\r\n lt8918 Check RGB Video *************************");
	vdSet_Reg_Bank(0x80);
	Write_I2C_Byte(0x38, 0x12);
	Write_I2C_Byte(0x33, 0x0c);
	msleep(100);
	pclk = lt8918_read_clk();
	printk(KERN_ERR "\r\nTTL pixel clock: ");
	printk(KERN_ERR "%d", pclk);
	Write_I2C_Byte(0x33, 0x2d);
	msleep(100);
	dclk = lt8918_read_clk();
	printk(KERN_ERR "\r\nTTL D_clock: ");
	printk(KERN_ERR "%d", dclk);

	/* reads in binary order; the code masks "hi" bytes with 0x0f and shifts them by 8 */
	vdSet_Reg_Bank(0x80);
	sync_pol = Read_I2C_Byte(0x42);
	htotal = (Read_I2C_Byte(0x4e) & 0x0f) << 8;
	htotal |= Read_I2C_Byte(0x4f);
	vtotal = (Read_I2C_Byte(0x4c) & 0x0f) << 8;
	vtotal |= Read_I2C_Byte(0x4d);
	vdSet_Reg_Bank(0x80);
	hact = (Read_I2C_Byte(0x52) & 0x0f) << 8;
	hact |= Read_I2C_Byte(0x53);
	vact = (Read_I2C_Byte(0x50) & 0x0f) << 8;
	vact |= Read_I2C_Byte(0x51);
	vdSet_Reg_Bank(0x80);
	hs = (Read_I2C_Byte(0x44) & 0x0f) << 8;
	hs |= Read_I2C_Byte(0x45);
	hbp = (Read_I2C_Byte(0x48) & 0x0f) << 8;
	hbp |= Read_I2C_Byte(0x49);
	vdSet_Reg_Bank(0x80);
	hfp = (Read_I2C_Byte(0x4a) & 0x0f) << 8;
	hfp |= Read_I2C_Byte(0x4b);
	vs = Read_I2C_Byte(0x43);
	vbp = Read_I2C_Byte(0x46);
	vfp = Read_I2C_Byte(0x47);

	printk(KERN_ERR "\r\nsync_polarity = %x", sync_pol);
	printk(KERN_ERR "\r\nhfp, hs, hbp, hact, htotal = ");
	printk(KERN_ERR "%d", hfp);
	printk(KERN_ERR "%d", hs);
	printk(KERN_ERR "%d", hbp);
	printk(KERN_ERR "%d", hact);
	printk(KERN_ERR "%d", htotal);
	printk(KERN_ERR "\r\nvfp, vs, vbp, vact, vtotal = ");
	printk(KERN_ERR "%d", vfp);
	printk(KERN_ERR "%d", vs);
	printk(KERN_ERR "%d", vbp);
	printk(KERN_ERR "%d", vact);
	printk(KERN_ERR "%d", vtotal);
	/* UNKNOWN: the function only prints the measured values; it stores nothing */
}

/* 0xffffff8008bb8448 (no BL caller; inlined in Normal_Mode) */
void vdLT8918L_RX_Reset(void)
{
	vdSet_Reg_Bank(0x60);
	Write_I2C_Byte(0x10, 0x00);
	msleep(5);
	Write_I2C_Byte(0x10, 0xff);
}

/* 0xffffff8008bb84a8 (no BL caller; inlined in Normal_Mode/Pattern_Mode) */
void vdLT8918L_TX_DPHY_Logic_Reset(void)
{
	vdSet_Reg_Bank(0x60);
	Write_I2C_Byte(0x0d, 0x00);
	msleep(5);
	Write_I2C_Byte(0x0d, 0xff);
}

/* 0xffffff8008bb8380 */
void vdLT8918L_Normal_Mode(void)
{
	vdLT8918L_MLRX_Init();
	vdLT8918L_Input_Config();
	vdLT8918L_RX_Reset();
	vdLT8918L_TX_DPHY_Logic_Reset();
	vdLT8918L_Video_check();
	vdLT8918L_TxPll_Output_Config();
	vdLT8918L_TxDPhy_Config();
	vdLT8918L_TxPrtcl_Config();
}

/* 0xffffff8008bb8508 */
void vdLT8918L_Pattern_Mode(void)
{
	vdLT8918L_DesscPll_Init();
	vdLT8918L_TxPll_Output_Config();
	vdLT8918L_PtnData_Config();
	vdLT8918L_TX_DPHY_Logic_Reset();
	vdLT8918L_TxDPhy_Config();
	vdLT8918L_TxPrtcl_Config();
}

/* 0xffffff8008bb8580 */
void vdInit_LT8918L_State(void)
{
	vdLT8918L_I2c_Enable();
	if (vdLT8918L_CheckID()) {
		msleep(5);
		if (!FlagNormalMode) {
			printk(KERN_ERR "\r\nNormal Mode");
			vdLT8918L_Normal_Mode();
		} else {
			printk(KERN_ERR "\r\nPattern Mode");
			vdLT8918L_Pattern_Mode();
		}
	}
}

/* 0xffffff8008bb8608 */
int lt8918_suspend(struct device *dev)
{
	return 0;
}

/* 0xffffff8008bb8610 */
int lt8918_resume(struct device *dev)
{
	return 0;
}

/* 0xffffff8008bb8690 */
static ssize_t lt8918_status_show(struct device *dev, struct device_attribute *attr, char *buf)
{
	sprintf(buf, "%d\n", lt8918_match);
	return strlen(buf);
}

static int lt8918_hex(char c)	/* char2hex pattern, inlined in the binary */
{
	if ((u8)(c - '0') < 10)
		return c - '0';
	if ((u8)(c - 'a') < 6)
		return c - 'a' + 10;
	if ((u8)(c - 'A') < 26)
		return c - 'A' + 10;
	return 0;
}

/*
 * 0xffffff8008bb86d0
 * Commands (buf[0], jump table '0'..'s' at 0xffffff80095fee78):
 *   '0' vdInit_LT8918L_State()
 *   '2' vdLT8918L_Video_check()
 *   '3' FlagNormalMode = 1 (prints "FlagNormalMode = 0"; binary behaviour)
 *   '4' FlagNormalMode = 0 (prints "FlagNormalMode = 1"; binary behaviour)
 *   'h' "h<hfp>,<hs>,<hbp>,<hact>,<vfp>,<vs>,<vbp>,<vact>,<rd_dly>" set
 *       timing, then vdInit_LT8918L_State()
 *   'r' "r<hhhh>" rd_dly = 16-bit hex
 *   's' reset_camera2()
 */
static ssize_t lt8918_status_store(struct device *dev, struct device_attribute *attr,
				   const char *buf, size_t count)
{
	int acc, idx, i;
	char c;

	if (!g_lt8918_ctrl)
		return count;

	printk(KERN_ERR "lt8918_status_store : %s \n", buf);
	switch (buf[0]) {
	case '0':
		vdInit_LT8918L_State();
		break;
	case '2':
		vdLT8918L_Video_check();
		break;
	case '3':
		FlagNormalMode = 1;
		printk(KERN_ERR "============FlagNormalMode = 0 ============\n");
		break;
	case '4':
		FlagNormalMode = 0;
		printk(KERN_ERR "============FlagNormalMode = 1 ============\n");
		break;
	case 'h':
		acc = 0;
		idx = 0;
		i = 1;
		c = buf[0];
		do {
			if ((u8)(c - '0') < 10) {
				acc = (acc + c - '0') * 10;	/* value kept x10 */
			} else if (c == ',') {
				if (idx <= 8) {
					switch (idx) {
					case 0: timing.hfp = acc / 10; break;
					case 1: timing.hs = acc / 10; break;
					case 2: timing.hbp = acc / 10; break;
					case 3: timing.hact = acc / 10; break;
					case 4: timing.vfp = acc / 10; break;
					case 5: timing.vs = acc / 10; break;
					case 6: timing.vbp = acc / 10; break;
					case 7: timing.vact = acc / 10; break;
					case 8: rd_dly = acc / 10; break;
					}
				}
				acc = 0;
				idx++;
			}
			c = buf[i++];
		} while (c);
		timing.htotal = timing.hfp + timing.hs + timing.hbp + timing.hact;
		rd_dly = acc / 10;	/* last field (after the last ',') */
		timing.vtotal = timing.vfp + timing.vs + timing.vbp + timing.vact;
		printk(KERN_ERR "timing:hfp %d, hs %d, hbp %d, hact %d, htotal %d,\nvfp %d, vs %d, vbp %d, vact %d, vtotal %d, rd_dly %d\n",
		       timing.hfp, timing.hs, timing.hbp, timing.hact, timing.htotal,
		       timing.vfp, timing.vs, timing.vbp, timing.vact, timing.vtotal, rd_dly);
		vdInit_LT8918L_State();
		break;
	case 'r':
		rd_dly = lt8918_hex(buf[1]) * 0x1000 + lt8918_hex(buf[2]) * 0x100 +
			 lt8918_hex(buf[3]) * 0x10 + lt8918_hex(buf[4]);
		break;
	case 's':
		reset_camera2();
		break;
	default:
		break;
	}
	return count;
}

/* 0xffffff8008bb89c8 */
static ssize_t lt8918_signal_show(struct device *dev, struct device_attribute *attr, char *buf)
{
	if (!g_lt8918_ctrl)
		return 0;
	mutex_lock(&file_operation);
	if (sof_freeze_lt8918) {
		sprintf(buf, "%d\n", 0);
		sof_freeze_lt8918 = 0;
	} else if (signal_overflow_value_lt8918) {
		sprintf(buf, "%d\n", 0);
		signal_overflow_value_lt8918 = 0;
	} else {
		sprintf(buf, "%d\n", 1);
	}
	mutex_unlock(&file_operation);
	return strlen(buf);
}

/* 0xffffff8008bb8a80 */
static ssize_t lt8918_signal_store(struct device *dev, struct device_attribute *attr,
				   const char *buf, size_t count)
{
	return strlen(buf);
}

/* d 0xffffff800a14d1d8: "lt8918", 0664 */
static DEVICE_ATTR(lt8918, 0664, lt8918_status_show, lt8918_status_store);
/* d 0xffffff800a14d1f8: "lt8918_signal", 0664 */
static DEVICE_ATTR(lt8918_signal, 0664, lt8918_signal_show, lt8918_signal_store);

/* 0xffffff8008bb8618 */
static int lt8918_probe(struct platform_device *pdev)
{
	struct kobject *kobj = kobject_create_and_add("lt8918", NULL);

	if (sysfs_create_file(kobj, &dev_attr_lt8918.attr) < 0)
		kobject_del(kobj);
	if (sysfs_create_file(kobj, &dev_attr_lt8918_signal.attr) < 0)
		kobject_del(kobj);
	printk(KERN_ERR "==========lt8918_probe================\n");
	return 0;
}

/* r 0xffffff80095ff058 */
static SIMPLE_DEV_PM_OPS(lt8918_dev_pm_ops, lt8918_suspend, lt8918_resume);

/* r 0xffffff80095feec8 */
static const struct of_device_id lt8918_of_match[] = {
	{ .compatible = "zxw,lt8918", },
	{ },
};

/* d 0xffffff800a14d128 */
static struct platform_driver lt8918_driver = {
	.probe = lt8918_probe,
	.driver = {
		.name = "zxw_lt8918",
		.of_match_table = lt8918_of_match,
		.pm = &lt8918_dev_pm_ops,
	},
};

/* 0xffffff8009c5ddc8, initcall level 6 */
static int __init lt8918_init(void)
{
	return platform_driver_register(&lt8918_driver);
}

/* 0xffffff8009c8cab8: empty body */
static void __exit lt8918_exit(void)
{
}

module_init(lt8918_init);
module_exit(lt8918_exit);
