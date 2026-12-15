// SPDX-License-Identifier: GPL-2.0
/*
 * lt9211c_i2c_dsi_reconstructed.c - reconstruction of the "lt9211c" I2C driver
 * and lt9211d_mipi2lvds_init (LT9211 as MIPI DSI -> LVDS panel bridge).
 *
 * Source binary : vmlinux54.elf (Linux 4.14.190-perf #54, arm64), sha256
 *                 677aef0735e5272ab76c820cbbc4f12a3744001dd70b85644544c8e8b9901c04
 * Code range    : 0xffffff80087ac1c8 (Mod_ChipID_Read) .. 0xffffff80087aedc8
 *                 (end of lt9211c_remove). HDMI_WriteI2C_Byte @0xffffff80087aee38
 *                 belongs to the next (LT8912B) unit: its callers are DigitalClockEn,
 *                 TxAnalog, ... (BL scan).
 * Init/exit     : lt9211c_driver_init 0xffffff8009c4d2e8 (__initcall_lt9211c_driver_init6
 *                 0xffffff8009cdfb98), lt9211c_driver_exit 0xffffff8009c898c8
 *
 * Bus access: WriteI2C_Byte/ReadI2C_Byte (lt8911exb unit) with 7-bit address
 * 0x2d on the i2c_client that lt9211c_probe stores through set_i2c_client().
 * DT: /soc/i2c@4a84000/lt9211c@2d, compatible "zxw,lt9211c", reg = <0x2d>.
 *
 * Part 1 hand reconstructed; Part 2 Ghidra 12.2 output cleaned by toc.py.
 */
#include <linux/module.h>
#include <linux/kernel.h>
#include <linux/init.h>
#include <linux/i2c.h>
#include <linux/slab.h>
#include <linux/delay.h>
#include "lt9211c_reconstructed.h"

#define LT9211_I2C_ADDR 0x2d   /* first argument of every WriteI2C_Byte/ReadI2C_Byte call */
#define PANEL_CHIP_LT9211 0x17 /* panel_chip_type value tested at 0xffffff80087aeccc / 0xffffff80087aed60 */

/* .data/.bss of this unit */
/* 0xffffff800a0d7088 resolution (24 B): 40,40,64,1440,1584,10,10,20,1920,1960,60 (Lontium order) */
u8 resolution[24] = {
	0x28,0x00,0x28,0x00,0x40,0x00,0xa0,0x05,0x30,0x06,0x0a,0x00,0x0a,0x00,0x14,0x00,
	0x80,0x07,0xa8,0x07,0x3c,0x00,0x00,0x00 };
/* 0xffffff800a0d70a0 g_szStrRxFormat (same strings as g_szLt9211cStrRxFormat) */
const char *g_szStrRxFormat[15] = {
	"", "DSI YUV422 10bit", "DSI YUV422 12bit", "YUV422 8bit", "RGB 10bit",
	"RGB 12Bit", "YUV420 8bit", "RGB 565", "RGB 666", "DSI RGB 6L",
	"RGB 8Bit", "RAW8", "RAW10", "RAW12", "CSI YUV422 10" };
u8 g_stPcrPara[12];              /* 0xffffff800a2b0d44 */
u8 g_stRxVidTiming[28];          /* 0xffffff800a2b0d50 */
u8 g_stMipiRxVidTiming_Get[18];  /* 0xffffff800a2b0d6c */
u8 g_stChipRx[6];                /* 0xffffff800a2b0d7e */
u8 g_stVidChk[28];               /* 0xffffff800a2b0d84 */

/* ---- helpers from the lt8911exb unit (outside this range, listed for reference) ---- */
static struct i2c_client *g_client;   /* 0xffffff800a2b0d38 */

/* 0xffffff80087abd60 : allocates 0x330 zeroed bytes (pointer dropped) as a probe test */
void set_i2c_client(struct i2c_client *client)
{
	void *p = devm_kzalloc(&client->dev, 0x330, GFP_KERNEL);

	g_client = NULL;
	if (p)
		g_client = client;
}

/* 0xffffff80087abda0 : two-message transfer, overwrites client->addr with addr7 */
u8 ReadI2C_Byte(u8 addr7, u8 reg)
{
	u8 val;
	struct i2c_msg msg[2];

	if (!g_client)
		return 0;
	g_client->addr = addr7;
	msg[0].addr = g_client->addr; msg[0].flags = 0;        msg[0].len = 1; msg[0].buf = &reg;
	msg[1].addr = g_client->addr; msg[1].flags = I2C_M_RD; msg[1].len = 1; msg[1].buf = &val;
	if (i2c_transfer(g_client->adapter, msg, 2) < 0)
		return 0;
	return val;
}

/* 0xffffff80087abe48 : returns 4 on success, i2c_transfer result on error, 0 without client */
int WriteI2C_Byte(u8 addr7, u8 reg, u8 val)
{
	struct i2c_msg msg;
	u8 *b = kmalloc(2, GFP_KERNEL);
	int ret;

	if (!b || !g_client)
		return 0;                 /* UNKNOWN: b is not freed on this path in the binary */
	g_client->addr = addr7;
	b[0] = reg;
	b[1] = val;
	msg.addr = g_client->addr; msg.flags = 0; msg.len = 2; msg.buf = b;
	ret = i2c_transfer(g_client->adapter, &msg, 1);
	kfree(b);
	return (ret == 1) ? 4 : ret;
}

/* ---- Part 1: this unit, hand reconstructed ---- */

/* 0xffffff80087ac1c8 : no caller found (inlined copy in lt9211d_mipi2lvds_init) */
void Mod_ChipID_Read(void)
{
	u8 a, b, c;

	WriteI2C_Byte(LT9211_I2C_ADDR, 0xff, 0x81);
	a = ReadI2C_Byte(LT9211_I2C_ADDR, 0x00);
	b = ReadI2C_Byte(LT9211_I2C_ADDR, 0x01);
	c = ReadI2C_Byte(LT9211_I2C_ADDR, 0x02);
	printk(KERN_ERR "LT9211 Chip ID: 0x%x 0x%x 0x%x\n\n", a, b, c);
}

/*
 * 0xffffff80087aecb0 : called from dsi_panel_post_enable+0x11c after
 * init_lt8911exb(), on every post-enable except the first (first_init flag).
 */
void lt9211d_mipi2lvds_init(void)
{
	if (panel_chip_type != PANEL_CHIP_LT9211)
		return;
	printk(KERN_ERR "==============lt9211d_mipi2lvds_init============\n");
	Mod_ChipID_Read();          /* inlined */
	Mod_MipiRx_Init();
	Mod_LvdsTx_Init();
}

/* 0xffffff80087aed50 */
static int lt9211c_probe(struct i2c_client *client, const struct i2c_device_id *id)
{
	if (panel_chip_type != PANEL_CHIP_LT9211)
		return -1;
	set_i2c_client(client);
	if (!i2c_check_functionality(client->adapter, I2C_FUNC_I2C)) {
		dev_err(&client->dev, "I2C/SMBus block functionality not supported!\n");
		return -ENODEV;     /* 0xffffffed */
	}
	return 0;
}

/* 0xffffff80087aedc0 */
static int lt9211c_remove(struct i2c_client *client)
{
	return 0;
}

/* 0xffffff80095aa108 */
static const struct of_device_id lt9211c_match[] = {
	{ .compatible = "zxw,lt9211c" },
	{ }
};

/* 0xffffff800a0d7118 : probe at +0x10, remove at +0x18, driver.name at +0x40, of_match at +0x68 */
static struct i2c_driver lt9211c_driver = {
	.probe  = lt9211c_probe,
	.remove = lt9211c_remove,
	.driver = {
		.name           = "lt9211c",
		.of_match_table = lt9211c_match,
	},
};

/* 0xffffff8009c4d2e8 : i2c_register_driver(NULL, &lt9211c_driver) */
static int __init lt9211c_driver_init(void)
{
	return i2c_add_driver(&lt9211c_driver);
}

/* 0xffffff8009c898c8 */
static void __exit lt9211c_driver_exit(void)
{
	i2c_del_driver(&lt9211c_driver);
}

module_init(lt9211c_driver_init);
module_exit(lt9211c_driver_exit);

/* ========================================================================= */
/* Part 2 : decompiler-derived (Ghidra 12.2), all calls use addr 0x2d          */
/* ========================================================================= */
