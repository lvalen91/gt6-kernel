// SPDX-License-Identifier: GPL-2.0
/*
 * lt9211c_reconstructed.c - reconstruction of the "zxw_lt9211c_csi" platform
 * driver and the Lontium LT9211C library linked with it.
 *
 * Source binary : vmlinux54.elf (Linux 4.14.190-perf #54, arm64), sha256
 *                 677aef0735e5272ab76c820cbbc4f12a3744001dd70b85644544c8e8b9901c04
 * Code range    : 0xffffff8008bb9c30 (Ocm_Timer0_Delay1ms) .. 0xffffff8008bc5320
 * Init/exit     : lt9211c_init 0xffffff8009c5dfe8 (__initcall_lt9211c_init6
 *                 0xffffff8009ce03a0), lt9211c_exit 0xffffff8009c8cb18
 *
 * Part 1 (this part) is hand reconstructed from Ghidra 12.2 output and
 * llvm-objdump disassembly. Part 2 (after the marker line) is Ghidra output,
 * cleaned by script toc.py (types, string literals, symbol names); it keeps
 * Ghidra variable names and is not compile-tested. Every function has its start
 * address. Register-level effects of every function are in spec_registers.tsv.
 *
 * Register access path: HDMI_WriteI2C_Byte/HDMI_ReadI2C_Byte ->
 * icci_smbus_*_byte_data(g_lt9211c_ctrl) -> msm_camera_cci_i2c_write/read
 * (CCI master, sensor_device_type == 1) or msm_camera_qup_i2c_* (other type).
 * The 7-bit slave address is the msm sensor slave address that user space
 * passes in msm_camera_sensor_slave_info; the kernel holds no constant for it.
 */
#include <linux/module.h>
#include <linux/kernel.h>
#include <linux/init.h>
#include <linux/platform_device.h>
#include <linux/of_gpio.h>
#include <linux/gpio.h>
#include <linux/delay.h>
#include <linux/mutex.h>
#include <linux/kobject.h>
#include <linux/sysfs.h>
#include <linux/string.h>
#include "lt9211c_reconstructed.h"

/* ------------------------------------------------------------------------ */
/* data                                                                      */
/* ------------------------------------------------------------------------ */
static int lt9211c_reset_gpio = -1;            /* 0xffffff800a14dddc .data, init 0xffffffff */

/* 0xffffff800a14dde0 .data (32 B) : 640x480 record, pclk 25000 */
u8 g_stLvdsRxVidTiming[32] = {
	0x08,0x00,0x60,0x00,0x28,0x00,0x80,0x02,0x20,0x03,0x21,0x00,0x02,0x00,0x0a,0x00,
	0xe0,0x01,0x0d,0x02,0xa8,0x61,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00,0x00 };
/* 0xffffff800a14de78 .data (24 B) : 88,44,148,1920,2200,4,5,36,1080,1125,60 */
u8 g_stTtlRxResolution[24] = {
	0x58,0x00,0x2c,0x00,0x94,0x00,0x80,0x07,0x98,0x08,0x04,0x00,0x05,0x00,0x24,0x00,
	0x38,0x04,0x65,0x04,0x3c,0x00,0x00,0x00 };

/* 0xffffff800a14de00 .data : 15 pointers (RELA) */
const char *g_szLt9211cStrRxFormat[15] = {
	"", "DSI YUV422 10bit", "DSI YUV422 12bit", "YUV422 8bit", "RGB 10bit",
	"RGB 12Bit", "YUV420 8bit", "RGB 565", "RGB 666", "DSI RGB 6L",
	"RGB 8Bit", "RAW8", "RAW10", "RAW12", "CSI YUV422 10" };
/* 0xffffff800a14dbe8 .data : 11 pointers + NULL */
const char *g_szStrTxFormat[12] = {
	"RGB 6bit", "RGB 6bit L", "RGB 565bit", "RGB 8bit", "RGB 10bit", "RGB 12bit",
	"YUV422 8bit", "YUV422 10bit", "YUV422 12bit", "YUV420 8bit", "YUV420 10bit", NULL };

/* pattern_* .data 0xffffff800a14dc64..0xffffff800a14ddc4, 22 bytes each */
const struct lt_video_timing_def pattern_640x480_15Hz    = {  24, 96, 40, 640, 800, 33,2,10, 480, 525, 15 };
const struct lt_video_timing_def pattern_640x480_60Hz    = {  24, 96, 40, 640, 800, 33,2,10, 480, 525, 60 };
const struct lt_video_timing_def pattern_720x480_60Hz    = {  16, 62, 60, 720, 858,  9,6,30, 480, 525, 60 };
const struct lt_video_timing_def pattern_1280x720_60Hz   = { 110, 40,220,1280,1650,  5,5,20, 720, 750, 60 };
const struct lt_video_timing_def pattern_1920x720_60Hz   = {  48, 32, 80,1920,2080,  5,5,20, 720, 750, 60 };
const struct lt_video_timing_def pattern_1920x1080_30Hz  = {  88, 44,148,1920,2200,  4,5,36,1080,1125, 30 };
const struct lt_video_timing_def pattern_1920x1080_60Hz  = {  88, 44,148,1920,2200,  4,5,36,1080,1125, 60 };
const struct lt_video_timing_def pattern_1920x1080_90Hz  = {  88, 44,148,1920,2200,  4,5,36,1080,1125, 90 };
const struct lt_video_timing_def pattern_1920x1080_100Hz = {  88, 44,148,1920,2200,  4,5,36,1080,1125,100 };
const struct lt_video_timing_def pattern_2560x1440_60Hz  = {  48, 32, 80,2560,2720,  3,5,33,1440,1481, 60 };
const struct lt_video_timing_def pattern_3840x2160_30Hz  = { 176, 88,296,3840,4400,  8,10,72,2160,2250,30 };
const struct lt_video_timing_def pattern_720x288_50Hz    = {  12, 64, 68, 720, 864,  2,2,20, 288, 312, 50 };
const struct lt_video_timing_def pattern_1024x600_60Hz   = { 160, 20,140,1024,1344, 12,3,20, 600, 635, 60 };
const struct lt_video_timing_def pattern_440x1920_60Hz   = {  53,  4, 53, 440, 550, 16,4,12,1920,1952, 60 };
const struct lt_video_timing_def pattern_800x480_60Hz    = { 162,128, 88, 800,1178,  8,2,34, 480, 524, 60 };
const struct lt_video_timing_def pattern_800x480_60Hz_1  = {  40,128, 88, 800,1056,  9,2,30, 480, 521, 60 };
const struct lt_video_timing_def pattern_768x1024_50Hz   = { 310, 76,146, 768,1300, 27,2,26,1024,1079, 50 };
/* 0xffffff800a14dc48 ptn_timing (28 B) raw: 36014c009200000314051b0002001a00000437047011010000000000 */
u8 ptn_timing[28] = {
	0x36,0x01,0x4c,0x00,0x92,0x00,0x00,0x03,0x14,0x05,0x1b,0x00,0x02,0x00,0x1a,0x00,
	0x00,0x04,0x37,0x04,0x70,0x11,0x01,0x00,0x00,0x00,0x00,0x00 };
/*
 * 0xffffff80095ff33e .rodata g_stMipiRxResolution: 23 records x 22 bytes
 * (loop bound 0x17 in Lt9211c_Drv_MipiRx_VideTiming_Sel). Raw bytes: see
 * spec_interfaces.tsv row "table g_stMipiRxResolution".
 */
extern const struct lt_video_timing_def g_stMipiRxResolution[23];

/* .bss 0xffffff800a2df76c .. 0xffffff800a2df9f0 */
u8  g_ucLogLevel;                     /* 0xffffff800a2df76c */
u8  g_stMipiTx[20];                   /* 0xffffff800a2df770 */
u8  g_stMipiTxDPhy[8];                /* 0xffffff800a2df784 */
u32 ulMipiDataRate;                   /* 0xffffff800a2df78c */
u32 ucTxLaneNum;                      /* 0xffffff800a2df790 */
u32 b1MipiClockburst;                 /* 0xffffff800a2df794 */
u32 g_b1CscTodo;                      /* 0xffffff800a2df798 */
u8  g_stChipTx[4];                    /* 0xffffff800a2df79c: [1]=?, [2]=TxState */
u8  g_stmChipRx[16];                  /* 0xffffff800a2df7a0: [3]=pixel encoding, [4]=RxState, +8=notify fn ptr */
u8  g_stmVidChk[28];                  /* 0xffffff800a2df7b0 */
u8  g_stmRxVidTiming[28];             /* 0xffffff800a2df7cc */
u32 ulMipiLsPixClk;                   /* 0xffffff800a2df7e8 */
u32 ulMipiRptPixClk;                  /* 0xffffff800a2df7ec */
u8  g_stMipiRxPcrPara[12];            /* 0xffffff800a2df7f0 */
u8  g_stLt9211cMipiRxVidTiming_Get[20]; /* 0xffffff800a2df7fc */
u8  TTLRX_HALF_BIT_MODE;              /* 0xffffff800a2df810 */
u8  TTLRX_DATARATE_MODE;              /* 0xffffff800a2df814 */
u8  TTLRX_HALF_CLOCK_MODE;            /* 0xffffff800a2df818 */
u8  TTLRX_HALF_WIDTH_MODE;            /* 0xffffff800a2df81c */
u8  TtlRx_VidChk;                     /* 0xffffff800a2df820, set in Drv_TtlRx_ClkChkDebug */
u8  TtlRx_Deflection_VidChk;          /* 0xffffff800a2df824, set in Drv_TtlRx_VidChkDebug */
u8  TtlTx_VidChk;                     /* 0xffffff800a2df828, UNKNOWN writer (only lt9211c_show refs found) */
u8  g_mstLt9211cVideoTiming[0x3c];    /* 0xffffff800a2df82c */
#define VT ((struct lt9211c_video_timing *)g_mstLt9211cVideoTiming)
static void *g_lt9211c_ctrl;          /* 0xffffff800a2df868 struct msm_sensor_ctrl_t * */
static u8 is_first_init;              /* 0xffffff800a2df870 */
static DEFINE_MUTEX(lt9211c_i2c_operation);  /* 0xffffff800a2df878, initialised in probe, never locked */
static DEFINE_MUTEX(lt9211c_file_operation); /* 0xffffff800a2df8a0, initialised in probe, never locked */
static char buf_bak[300];             /* 0xffffff800a2df8c0 */
static u8 signal_signal;              /* 0xffffff800a2df9ec */
static u8 g_Lt9211cProbe;             /* 0xffffff800a2df9ed */
extern int signal_overflow_value;     /* 0xffffff800a2dfa78 (B), shared with pr2000_show */

/* ------------------------------------------------------------------------ */
/* Part 1 : hand reconstructed                                                */
/* ------------------------------------------------------------------------ */

/* 0xffffff8008bb9c30 */
void Ocm_Timer0_Delay1ms(unsigned int ms)
{
	msleep(ms);
}

/* 0xffffff8008bb9c48 */
void Ocm_PrintLevel_Set(u8 level)
{
	g_ucLogLevel = level;
}

/*
 * 0xffffff8008bbbe60
 * Reads "lt9211-reset-gpio" (string @0xffffff8009a326e5). The runtime DT node
 * /lt9211c_csi carries "lt9211c-reset-gpio" instead, so this lookup fails and
 * the reset GPIO stays -1 on the analysed DTB (see dt_nodes.tsv).
 */
void Mod_LT9211C_System_Init(struct platform_device *pdev)
{
	lt9211c_reset_gpio = of_get_named_gpio(pdev->dev.of_node, "lt9211-reset-gpio", 0);
	if (!gpio_is_valid(lt9211c_reset_gpio)) {
		printk(KERN_ERR "gpio %d not specified\n", lt9211c_reset_gpio);
		lt9211c_reset_gpio = -1;
	}
}

/* 0xffffff8008bbbeb8 : low 100 ms, high, wait 50 ms */
void Mod_LT9211C_Reset(void)
{
	if (lt9211c_reset_gpio > 0) {
		printk(KERN_ERR "%s +++\n\n", "Mod_LT9211C_Reset");
		gpio_set_value_cansleep(lt9211c_reset_gpio, 0);
		Ocm_Timer0_Delay1ms(100);
		gpio_set_value_cansleep(lt9211c_reset_gpio, 1);
		Ocm_Timer0_Delay1ms(50);
	}
}

/* 0xffffff8008bbbf28 : page 0x82 reg 0x36 bit0 = port A, bit1 = port B */
void Mod_LT9211C_MipiTx_Enable(u8 enable)
{
	HDMI_WriteI2C_Byte(0xff, 0x82);
	if (!enable) {
		/* the binary writes the value back unchanged (no bit is cleared) */
		HDMI_WriteI2C_Byte(0x36, HDMI_ReadI2C_Byte(0x36));
		printk(KERN_ERR "Disable MIPI Output PortA & B\n");
		return;
	}
	switch (VT->mipitx_port) {
	case 2:
		HDMI_WriteI2C_Byte(0x36, HDMI_ReadI2C_Byte(0x36) | 0x03);
		printk(KERN_ERR "Enable MIPI Output PortA & B\n");
		break;
	case 1:
		HDMI_WriteI2C_Byte(0x36, HDMI_ReadI2C_Byte(0x36) | 0x03);
		HDMI_WriteI2C_Byte(0x3c, 0x00);
		printk(KERN_ERR "Enable MIPI Output PortB\n");
		break;
	case 0:
		HDMI_WriteI2C_Byte(0x36, HDMI_ReadI2C_Byte(0x36) | 0x01);
		printk(KERN_ERR "Enable MIPI Output PortA\n");
		break;
	default:
		break;
	}
}

/* 0xffffff8008bbc010 */
void Mod_LT9211C_Suspend(void)
{
	if (lt9211c_reset_gpio > 0)
		gpio_set_value_cansleep(lt9211c_reset_gpio, 0);
}

/* 0xffffff8008bbc040 */
void Mod_LT9211C_Resume(void)
{
	if (lt9211c_reset_gpio > 0)
		gpio_set_value_cansleep(lt9211c_reset_gpio, 1);
}

/* 0xffffff8008bbc070 : page 0x81 regs 0..2; true when 0x21 0x03 0xE0/0xE1 */
bool Mod_LT9211C_ChipID_Read(void)
{
	u8 id0, id1, id2;

	HDMI_WriteI2C_Byte(0xff, 0x81);
	id0 = HDMI_ReadI2C_Byte(0x00);
	id1 = HDMI_ReadI2C_Byte(0x01);
	id2 = HDMI_ReadI2C_Byte(0x02);
	printk(KERN_ERR "LT9211C Code Version: U2, LT9211C Chip ID: 0x%02x 0x%02x 0x%02x\n",
	       id0, id1, id2);
	return id0 == 0x21 && id1 == 0x03 && (id2 | 1) == 0xe1;
}

/* 0xffffff8008bbc108 : page 0x86, reg 0x90 = 0x19, wait 5 ms, reg 0x98 bits 5 and 6 */
u8 Mod_LT9211C_TtlRx_VidChk(void)
{
	HDMI_WriteI2C_Byte(0xff, 0x86);
	HDMI_WriteI2C_Byte(0x90, 0x19);
	Ocm_Timer0_Delay1ms(5);
	if ((~HDMI_ReadI2C_Byte(0x98) & 0x60) == 0)
		return 1;
	printk(KERN_ERR "signal_value: %d\n", 0);
	return 0;
}

/* 0xffffff8008bc35c0 */
u8 HDMI_ReadI2C_Byte(u8 reg)
{
	u8 val;

	if (!g_lt9211c_ctrl)
		return 0;
	icci_smbus_read_byte_data(g_lt9211c_ctrl, reg, &val);
	return val;
}

/* 0xffffff8008bc3628 */
int HDMI_WriteI2C_Byte(u8 reg, u8 val)
{
	if (!g_lt9211c_ctrl)
		return 0;
	icci_smbus_write_byte_data(g_lt9211c_ctrl, reg, val);
	return 1;
}

/*
 * 0xffffff8008bc3668 : msm_sensor_driver_probe (+0x580) calls this once
 * (lt9211_probe_times) when slave_info->sensor_id == 0x3e1.
 */
void init_sensor_lt9211(void *s_ctrl)
{
	printk(KERN_ERR "======init_sensor_lt9211=====\n");
	g_lt9211c_ctrl = s_ctrl;
}

/* 0xffffff8008bc3698 : no caller found in vmlinux54.elf */
u8 get_sensor_lt9211(void)
{
	u8 ok;

	printk(KERN_ERR "======get_sensor_lt9211=====\n");
	ok = Mod_LT9211C_ChipID_Read();
	printk(KERN_ERR "======get_sensor_lt9211 : %s =====\n",
	       (ok == 1) ? "Supported" : "Unsupported");
	return ok;
}

/* inlined everywhere ("%s +++", "reset_lt9211c") */
static inline void reset_lt9211c(void)
{
	printk(KERN_ERR "%s +++", "reset_lt9211c");
	is_first_init = 0;
}

/* 0xffffff8008bc36f0 */
int lt9211c_suspend(struct device *dev)
{
	Mod_LT9211C_Suspend();
	printk(KERN_ERR "==========lt9211c_suspend================\n");
	return 0;
}

/* 0xffffff8008bc3718 */
int lt9211c_resume(struct device *dev)
{
	Mod_LT9211C_Resume();
	reset_lt9211c();
	printk(KERN_ERR "==========lt9211c_resume================\n");
	return 0;
}

static void fresh_camera_param(void);
static bool update_lt9211c(const char *buf, size_t count, int dummy);
static void setup_camera_param(const char *buf, size_t count, int dummy);

/*
 * 0xffffff8008bc3860  /sys/lt9211/lt9211 (read) : "%d\n" of signal_signal
 * 1 = signal present (or non-TTL mode), 0 = no TTL signal, 0x66 = overflow flag.
 */
static ssize_t lt9211c_show(struct device *dev, struct device_attribute *attr, char *buf)
{
	u8 mode;

	if (signal_overflow_value) {
		printk(KERN_ERR "==============signal_overflow_value==========\n");
		signal_overflow_value = 0;
		signal_signal = 0x66;
		goto out;
	}
	mode = VT->chip_mode;
	signal_signal = 1;
	if (mode < 13 && ((1u << mode) & 0x11c0))       /* modes 6, 7, 8, 12 */
		signal_signal = Mod_LT9211C_TtlRx_VidChk();

	if (mode == 12) {
		if (TtlRx_VidChk) {
			TtlRx_VidChk = 0;
			reset_lt9211c();
			printk(KERN_ERR "==========lt9211c reset signal_signal...================\n");
			fresh_camera_param();
		}
		if (TtlTx_VidChk) {
			TtlTx_VidChk = 0;
			reset_lt9211c();
			printk(KERN_ERR "==========lt9211c reset signal_signal...================\n");
			fresh_camera_param();
		}
	} else if (mode == 7 && (TtlRx_Deflection_VidChk || TtlRx_VidChk)) {
		TtlRx_VidChk = 0;
		TtlRx_Deflection_VidChk = 0;
		reset_lt9211c();
		printk(KERN_ERR "==========lt9211c reset signal_signal...================\n");
		fresh_camera_param();
	}
out:
	sprintf(buf, "%d\n", signal_signal);
	return strlen(buf);
}

/*
 * 0xffffff8008bc39b0  /sys/lt9211/lt9211 (write)
 *   'c'            : no action
 *   'r'            : reset_lt9211c() (clears is_first_init only)
 *   's'<h><l>      : page 0x85, reg 0xc4 = 0, reg 0xc5 = (h-'0')*16 + (l-'0'),
 *                    read back 0xc4/0xc5 and print
 *   'v'[d[d]]      : dummy setup (960x640@60, mode 12) + fresh_camera_param
 *   '0'            : Mod_LT9211C_ChipID_Read()
 *   any other char : full CSV setup (setup_camera_param) + fresh_camera_param
 */
static ssize_t lt9211c_store(struct device *dev, struct device_attribute *attr,
			     const char *buf, size_t count)
{
	u8 r4, r5, val;
	int dummy;
	char user_setting_signal;

	printk(KERN_ERR "%s input char count: %d\n", __func__, (int)count);
	switch (buf[0]) {
	case 'c':
		break;
	case 'r':
		reset_lt9211c();
		break;
	case 's':
		printk(KERN_ERR "%s input char count: %d, 0x%02x\n", __func__, (int)count,
		       (buf[1] - '0') * 16 + (buf[2] - '0'));
		val = (buf[1] - '0') * 16 + (buf[2] - '0');
		HDMI_WriteI2C_Byte(0xff, 0x85);
		HDMI_WriteI2C_Byte(0xc4, 0x00);
		HDMI_WriteI2C_Byte(0xc5, val);
		r4 = HDMI_ReadI2C_Byte(0xc4);
		r5 = HDMI_ReadI2C_Byte(0xc5);
		printk(KERN_ERR "TTL Rx read 0xc4=0x%02x, 0xc5=0x%02x ", r4, r5);
		break;
	case 'v':
		if (count < 2)
			break;
		if (count == 3)
			user_setting_signal = (buf[1] - '0') * 10 + (buf[2] - '0');
		else
			user_setting_signal = buf[1] - '0';
		printk(KERN_ERR "%s user_setting_signal : %d, user_setting_signal_bak : %d\n",
		       __func__, user_setting_signal, 0);
		if (!update_lt9211c(buf, count, 1))
			break;
		printk(KERN_ERR "==========lt9211c dummy setup and fresh================\n");
		dummy = 1;
		goto setup;
	case '0':
		Mod_LT9211C_ChipID_Read();
		break;
	default:
		if (!update_lt9211c(buf, count, 0))
			break;
		printk(KERN_ERR "==========lt9211c setup and fresh================\n");
		dummy = 0;
setup:
		setup_camera_param(buf, count, dummy);
		fresh_camera_param();
		break;
	}
	return count;
}

/*
 * 0xffffff8008bc3bf0
 * Runs the Lontium Rx/Tx state machines until RxState == 6 and TxState == 5.
 * No timeout: with no stable input this loop does not end (modes 0..8, 12).
 */
static void fresh_camera_param(void)
{
	u8 *rx_state = &g_stmChipRx[4];   /* 0xffffff800a2df7a4 */
	u8 *tx_state = &g_stChipTx[2];    /* 0xffffff800a2df79e */

	if (!(g_Lt9211cProbe & 1)) {
		printk(KERN_ERR "%s param : g_Lt9211cProbe=%d\n", __func__, 0);
		return;
	}
	Mod_LT9211C_Reset();
	if (VT->chip_mode != LT_PATTERN_OUT) {
		Mod_SystemRx_PowerOnInit();
		Mod_SystemTx_PowerOnInit();
	}
	do {
		switch (VT->chip_mode) {
		case LT_LVDSRX_LVDSTX:  Mod_LvdsRx_Handler(); Mod_LvdsTx_Handler(); break;
		case LT_LVDSRX_MIPITX:  Mod_LvdsRx_Handler(); Mod_MipiTx_Handler(); break;
		case LT_LVDSRX_TTLTX:   Mod_LvdsRx_Handler(); Mod_TtlTx_Handler();  break;
		case LT_MIPIRX_LVDSTX:  Mod_MipiRx_Handler(); Mod_LvdsTx_Handler(); break;
		case LT_MIPIRX_MIPITX:  Mod_MipiRx_Handler(); Mod_MipiTx_Handler(); break;
		case LT_MIPIRX_TTLTX:   Mod_MipiRx_Handler(); Mod_TtlTx_Handler();  break;
		case LT_TTLRX_LVDSTX:   Mod_TtlRx_Handler();  Mod_LvdsTx_Handler(); break;
		case LT_TTLRX_MIPITX:
		case LT_TTLRX_MIPITX_B: Mod_TtlRx_Handler();  Mod_MipiTx_Handler(); break;
		case LT_TTLRX_TTLTX:    Mod_TtlRx_Handler();  Mod_TtlTx_Handler();  break;
		case LT_MIPI_REPEATER:
			Mod_MipiRpt_Handler();
			if (*rx_state == 6)
				goto done;
			break;
		case LT_MIPI_LEVELSHIFT:
			Mod_MipiLs_Handler();
			if (*rx_state == 6)
				goto done;
			break;
		case LT_PATTERN_OUT:
			Mod_ChipTx_PtnOut();
			goto done;
		default:
			goto done;
		}
	} while (*rx_state != 6 || *tx_state != 5);
done:
	printk(KERN_ERR "======fresh_camera_param end.=====\n");
}

/*
 * 0xffffff8008bc3d38 : keeps a copy of the last written text in buf_bak.
 * reset_lt9211c() clears is_first_init before the test, so the function
 * returns true on every call in this build.
 */
static bool update_lt9211c(const char *buf, size_t count, int dummy)
{
	bool first;

	printk(KERN_ERR "%s +++, buf[%d] = %s, buf_bak[%d] = %s.", __func__,
	       (int)count, buf, (int)strlen(buf_bak), buf_bak);
	if (memcmp(buf, buf_bak, count))
		printk(KERN_ERR "%s, buf Not equal buf_bak.", __func__);
	reset_lt9211c();
	memset(buf_bak, 0, sizeof(buf_bak));
	memcpy(buf_bak, buf, count);              /* no bound check (count <= PAGE_SIZE) */
	first = !(is_first_init & 1);
	is_first_init = 1;
	return dummy != 0 || first;
}

/* decimal parser inlined at every token (no sign, no bound) */
static inline u32 lt_atoi(const char *s)
{
	int n = strlen(s);
	u32 v = 0;

	while (n--) {
		if (*s) {
			v = v * 10 + (*s - '0');
			s++;
		}
	}
	return v;
}

/*
 * 0xffffff8008bc3e28
 * dummy != 0 : fixed 960x640@60 TTL->MIPI (chip_mode 12) values.
 * dummy == 0 : CSV text, tokens split by strsep(",").
 *   tokens 0..13 always: hact,vact,hfp,hbp,hs,vfp,vbp,vs,(8 unused),c7_a,c7_b,
 *                        pclk,lanes,chip_mode
 *   chip_mode 7 or 12 and exactly 27 tokens: tokens 14..26 (TTL Rx + MIPI Tx)
 *   chip_mode 1 and exactly 33 tokens: tokens 14..32 (LVDS Rx + MIPI Tx)
 *   g_Lt9211cProbe = 1 only on these two complete forms (or dummy).
 */
static void setup_camera_param(const char *in, size_t count, int dummy)
{
	char line[512];
	char *tok[100];                 /* 800-byte array on the stack */
	char *p;
	int n = 0;

	if (dummy) {
		VT->hfp = 24;  VT->hbp = 10; VT->hs = 60; VT->hact = 960; VT->htotal = 1054;
		VT->vfp = 33;  VT->vbp = 10; VT->vs = 2;  VT->vact = 640; VT->vtotal = 685;
		VT->pclk = 43319400;                       /* 0x02950068 */
		VT->ttlrx_c7_a = 1; VT->ttlrx_c7_b = 1;
		VT->mipi_lanes = 1; VT->frame_rate = 60; VT->chip_mode = 12;
		VT->ttlrx_ddr_mode = 0; VT->ttlrx_self_timing = 5; VT->ttlrx_de_sync_mode = 1;
		VT->ttlrx_interlace = 0; VT->csc_in = 1; VT->ttlrx_embedded_sync = 0;
		VT->ttlrx_mapping = 10;
		VT->mipitx_0x30 = 1; VT->mipitx_port = 2; VT->mipitx_burst = 1;
		VT->csi_frame_cnt = 0; VT->csc_out = 1; VT->mipitx_format = 6;
		g_Lt9211cProbe = 1;
		goto print;
	}

	memset(line, 0, sizeof(line));
	memset(tok, 0, sizeof(tok));
	memset(line, 0, sizeof(line));
	printk(KERN_ERR "param : count=%d, buf[%d]=0x%02x, buf[%d]=0x%02x, %s\n",
	       (int)count, (int)count - 1, in[count - 1], (int)count - 2, in[count - 2], in);
	if (in[count - 1] == '\r' || in[count - 1] == '\n') {
		count--;
		if (in[count - 1] == '\r' || in[count - 1] == '\n')
			count--;
		printk(KERN_ERR "param : count=%d\n", (int)count);
	}
	memcpy(line, in, count);                   /* no bound check against 512 */
	p = line;
	while ((tok[n] = strsep(&p, ",")) != NULL)
		n++;
	if (n == 0) {
		printk(KERN_ERR "%s param : number=%d\n", __func__, 0);
		return;
	}

	VT->hact = lt_atoi(tok[0]);
	VT->vact = lt_atoi(tok[1]);
	VT->hfp  = lt_atoi(tok[2]);
	VT->hbp  = lt_atoi(tok[3]);
	VT->hs   = lt_atoi(tok[4]);
	VT->htotal = VT->hfp + VT->hbp + VT->hs + VT->hact;
	VT->vfp  = lt_atoi(tok[5]);
	VT->vbp  = lt_atoi(tok[6]);
	VT->vs   = lt_atoi(tok[7]);
	VT->vtotal = VT->vfp + VT->vbp + VT->vs + VT->vact;
	/* tok[8] is not read */
	VT->ttlrx_c7_a = lt_atoi(tok[9]);
	VT->ttlrx_c7_b = lt_atoi(tok[10]);
	VT->pclk       = lt_atoi(tok[11]);
	VT->mipi_lanes = lt_atoi(tok[12]);
	VT->frame_rate = VT->htotal ? (VT->vtotal ? (VT->pclk / VT->htotal) / VT->vtotal : 0) : 0;
	VT->chip_mode  = lt_atoi(tok[13]);

	if (VT->chip_mode == 12 || VT->chip_mode == 7) {
		if (n != 27)
			goto print;
		VT->ttlrx_ddr_mode      = lt_atoi(tok[14]);
		VT->ttlrx_self_timing   = lt_atoi(tok[15]);
		VT->ttlrx_de_sync_mode  = lt_atoi(tok[16]);
		VT->ttlrx_interlace     = lt_atoi(tok[17]);
		VT->csc_in              = lt_atoi(tok[18]);
		VT->ttlrx_embedded_sync = lt_atoi(tok[19]);
		VT->ttlrx_mapping       = lt_atoi(tok[20]);
		VT->mipitx_0x30   = lt_atoi(tok[21]);
		VT->mipitx_port   = lt_atoi(tok[22]);
		VT->mipitx_burst  = lt_atoi(tok[23]);
		VT->csi_frame_cnt = lt_atoi(tok[24]);
		VT->csc_out       = lt_atoi(tok[25]);
		VT->mipitx_format = lt_atoi(tok[26]);
		g_Lt9211cProbe = 1;
	} else if (VT->chip_mode == 1) {
		if (n != 33)
			goto print;
		VT->lvdsrx[0] = lt_atoi(tok[14]);  /* +0x24 */
		VT->lvdsrx[1] = lt_atoi(tok[15]);  /* +0x25 */
		VT->lvdsrx[2] = lt_atoi(tok[16]);  /* +0x26 */
		VT->lvdsrx[3] = lt_atoi(tok[17]);  /* +0x27 */
		VT->lvdsrx[4] = lt_atoi(tok[18]);  /* +0x28 */
		VT->csc_in    = lt_atoi(tok[19]);  /* +0x21 */
		VT->lvdsrx[5] = lt_atoi(tok[20]);  /* +0x29 */
		VT->lvdsrx[6] = lt_atoi(tok[21]);  /* +0x2a */
		VT->lvdsrx[7] = lt_atoi(tok[22]);  /* +0x2b */
		VT->lvdsrx[8] = lt_atoi(tok[23]);  /* +0x2c */
		VT->lvdsrx[9] = lt_atoi(tok[24]);  /* +0x2d */
		VT->lvdsrx[10] = lt_atoi(tok[25]); /* +0x2e */
		VT->lvdsrx[11] = lt_atoi(tok[26]); /* +0x2f */
		VT->mipitx_0x30   = lt_atoi(tok[27]);
		VT->mipitx_port   = lt_atoi(tok[28]);
		VT->mipitx_burst  = lt_atoi(tok[29]);
		VT->csi_frame_cnt = lt_atoi(tok[30]);
		VT->csc_out       = lt_atoi(tok[31]);
		VT->mipitx_format = lt_atoi(tok[32]);
		g_Lt9211cProbe = 1;
	}
print:
	printk(KERN_ERR "%s Hact=%d, Vact=%d, FrameRate=%d, Lane=%d.\n", __func__,
	       VT->hact, VT->vact, VT->frame_rate, VT->mipi_lanes);
	if (VT->chip_mode == 12 || VT->chip_mode == 7) {
		/* copy into the Lontium order record (hfp, hs, hbp, ...) */
		u16 *d = (u16 *)g_stTtlRxResolution;
		d[0] = VT->hfp; d[1] = VT->hs; d[2] = VT->hbp; d[3] = VT->hact;
		*(u32 *)&d[4] = *(u32 *)&VT->htotal;      /* htotal + vfp */
		d[6] = VT->vs;  d[7] = VT->vbp; d[8] = VT->vact; d[9] = VT->vtotal;
	} else if (VT->chip_mode == 1) {
		u16 *d = (u16 *)g_stLvdsRxVidTiming;
		d[0] = VT->hfp; d[1] = VT->hs; d[2] = VT->hbp; d[3] = VT->hact;
		*(u32 *)&d[4] = *(u32 *)&VT->htotal;      /* htotal + vfp */
		d[6] = VT->vs;  d[7] = VT->vbp;
		*(u32 *)&d[8] = *(u32 *)&VT->vact;        /* vact + vtotal */
		*(u32 *)&d[10] = VT->pclk;
		((u8 *)d)[0x18] = VT->frame_rate;
	}
}

/* 0xffffff8008bc5110  /sys/lt9211/lt9211_resolution (read): "hact,vact,fps,lanes" */
static ssize_t lt9211c_resolution_show(struct device *dev, struct device_attribute *attr,
				       char *buf)
{
	char tmp[100];
	int len;

	memset(tmp, 0, sizeof(tmp));
	sprintf(tmp, "%d,%d,%d,%d", VT->hact, VT->vact, VT->frame_rate, VT->mipi_lanes);
	len = strlen(tmp);
	strncpy(buf, tmp, len);
	return len;
}

/*
 * 0xffffff8008bc51d0  /sys/lt9211/lt9211_resolution (write): exact "StreamOn" /
 * "StreamOff" (strcmp, a trailing '\n' does not match) in MIPI-Tx modes 1,4,7,12.
 */
static ssize_t lt9211c_resolution_store(struct device *dev, struct device_attribute *attr,
					const char *buf, size_t count)
{
	char tmp[100];
	u8 mode = VT->chip_mode;
	bool mipitx = mode < 13 && ((1u << mode) & 0x1092);

	memset(tmp, 0, sizeof(tmp));
	memcpy(tmp, buf, count);                   /* no bound check against 100 */
	if (!strcmp("StreamOn", buf)) {
		if (mipitx)
			Mod_LT9211C_MipiTx_Enable(1);
	} else if (!strcmp("StreamOff", buf) && mipitx) {
		Mod_LT9211C_MipiTx_Enable(0);
	}
	return count;
}

/* 0xffffff8008bc52d8  /sys/lt9211/lt9211_status (read): "1" chip ID OK, "0" else */
static ssize_t lt9211c_status_show(struct device *dev, struct device_attribute *attr, char *buf)
{
	sprintf(buf, "%d", Mod_LT9211C_ChipID_Read());
	return strlen(buf);
}

/* 0xffffff8008bc5318 */
static ssize_t lt9211c_status_store(struct device *dev, struct device_attribute *attr,
				    const char *buf, size_t count)
{
	return count;
}

/* 0xffffff800a14df40 / ..df60 / ..df80, mode 0664 */
static DEVICE_ATTR(lt9211, 0664, lt9211c_show, lt9211c_store);
static DEVICE_ATTR(lt9211_resolution, 0664, lt9211c_resolution_show, lt9211c_resolution_store);
static DEVICE_ATTR(lt9211_status, 0664, lt9211c_status_show, lt9211c_status_store);

/* 0xffffff8008bc3758 : creates /sys/lt9211/{lt9211,lt9211_resolution,lt9211_status} */
static int lt9211c_probe(struct platform_device *pdev)
{
	struct kobject *kobj = kobject_create_and_add("lt9211", NULL);

	if (sysfs_create_file(kobj, &dev_attr_lt9211.attr) < 0)
		kobject_del(kobj);
	if (sysfs_create_file(kobj, &dev_attr_lt9211_resolution.attr) < 0)
		kobject_del(kobj);
	if (sysfs_create_file(kobj, &dev_attr_lt9211_status.attr) < 0)
		kobject_del(kobj);
	memset(g_mstLt9211cVideoTiming, 0, 0x38);
	Mod_LT9211C_System_Init(pdev);
	Mod_LT9211C_Reset();
	mutex_init(&lt9211c_i2c_operation);
	mutex_init(&lt9211c_file_operation);
	memset(buf_bak, 0, sizeof(buf_bak));
	printk(KERN_ERR "==========lt9211c_probe================\n");
	return 0;
}

/* 0xffffff80095ff5a0 */
static const struct of_device_id lt9211c_of_match[] = {
	{ .compatible = "zxw,lt9211c_csi" },
	{ }
};

/* 0xffffff80095ff730 */
static SIMPLE_DEV_PM_OPS(lt9211c_dev_pm_ops, lt9211c_suspend, lt9211c_resume);

/* 0xffffff800a14de90 : probe only, no remove */
static struct platform_driver lt9211c_driver = {
	.probe  = lt9211c_probe,
	.driver = {
		.name           = "zxw_lt9211c_csi",
		.of_match_table = lt9211c_of_match,
		.pm             = &lt9211c_dev_pm_ops,
	},
};

/* 0xffffff8009c5dfe8 */
static int __init lt9211c_init(void)
{
	return platform_driver_register(&lt9211c_driver);
}

/* 0xffffff8009c8cb18 : empty */
static void __exit lt9211c_exit(void)
{
}

module_init(lt9211c_init);
module_exit(lt9211c_exit);

/* ========================================================================= */
/* Part 2 : Lontium LT9211C library, decompiler-derived (Ghidra 12.2)          */
/* ========================================================================= */
