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
 * /lt9211c_csi has "lt9211c-reset-gpio" instead. Because of this, the lookup
 * fails and the reset GPIO stays -1 on the analysed DTB (see dt_nodes.tsv).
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
 * 0xffffff8008bc3668 : msm_sensor_driver_probe (+0x580) calls this one time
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
 * No timeout: if the input is not stable, this loop does not end (modes 0..8, 12).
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
 * reset_lt9211c() clears is_first_init before the test. Because of this, the
 * function returns true on every call in this build.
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
 * dummy == 0 : CSV text; strsep(",") splits the tokens.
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
/* Mod_LvdsRxDig_Set @ 0xffffff8008bb9c58  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_LvdsRxDig_Set(void)

{
  int iVar1;
  
  iVar1 = printk(KERN_ERR "LVDS RX Config\n");
  Drv_LvdsRxPort_Set(iVar1);
  g_stmChipRx[3] = Drv_LvdsRxVidFmt_Set();
  Drv_LvdsRxLaneNum_Set();
  Drv_LvdsRxPort_Swap();
  if ((g_mstLt9211cVideoTiming[0x29] == 1) || (g_mstLt9211cVideoTiming[0x27] == 0)) {
    Drv_LvdsRx_SelfTimingSet();
    return;
  }
  return;
}

/* Mod_LvdsRx_StateHandler @ 0xffffff8008bb9cb8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
unsigned long Mod_LvdsRx_StateHandler(unsigned long param_1)

{
  u32 uVar1;
  int iVar2;
  unsigned long uVar3;
  u64 uVar4;
  
  switch(g_stmChipRx[4]) {
  case 1:
    uVar4 = 2;
    break;
  case 2:
    Drv_LvdsRx_PhySet();
    Drv_LvdsRx_ClkSel();
    Drv_System_ActRx_Sel(0);
    Drv_LvdsRx_DataPathSel();
    uVar4 = 3;
    break;
  case 3:
    iVar2 = printk(KERN_ERR "LVDS RX Config\n");
    Drv_LvdsRxPort_Set(iVar2);
    g_stmChipRx[3] = Drv_LvdsRxVidFmt_Set();
    Drv_LvdsRxLaneNum_Set();
    Drv_LvdsRxPort_Swap();
    if ((g_mstLt9211cVideoTiming[0x29] == 1) || (g_mstLt9211cVideoTiming[0x27] == 0)) {
      Drv_LvdsRx_SelfTimingSet();
    }
    uVar4 = 4;
    break;
  case 4:
    Mod_SystemRx_SetState(5);
    uVar3 = Drv_LvdsRxPll_Cali();
    if ((uVar3 & 0xff) == 0) {
      uVar1 = printk(KERN_ERR "Drv_LvdsRxPll_Cali() == FAIL\n");
      uVar3 = (unsigned long)uVar1;
    }
    if (g_mstLt9211cVideoTiming[0x2d] == 1) {
      iVar2 = printk(KERN_ERR "dessc mode\n");
      Drv_LvdsRx_DesscPll_Set(iVar2);
      uVar3 = Drv_LvdsRx_DesscDig_Set();
      return uVar3;
    }
    return uVar3;
  case 5:
    Drv_System_VidChkClk_Src_Sel(g_mstLt9211cVideoTiming[0x2d] == 1);
    Drv_System_VidChk_Src_Sel(0);
    Drv_LvdsRx_VidChkDebug();
    Drv_Csc_Set();
    (*(code *)GV64(g_stmChipRx, 8))(1);
    uVar4 = 6;
    break;
  default:
    goto LAB_ffffff8008bb9de8;
  }
  param_1 = Mod_SystemRx_SetState(uVar4);
LAB_ffffff8008bb9de8:
  return param_1;
}

/* Mod_LvdsRx_Handler @ 0xffffff8008bb9df8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_LvdsRx_Handler(void)

{
  Mod_LvdsRx_StateHandler();
  return;
}

/* Mod_Lvds_TxPll_RefPixClk_Get @ 0xffffff8008bb9e10  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_Lvds_TxPll_RefPixClk_Get(void)

{
  if (g_mstLt9211cVideoTiming[0x1c] == 0) {
    GV32(g_stmRxVidTiming, 20) = Drv_System_FmClk_Get(0x1a);
  }
  if (g_mstLt9211cVideoTiming[0x1c] == 3) {
    GV32(g_stmRxVidTiming, 20) = Drv_System_FmClk_Get(0x10);
  }
  if (g_mstLt9211cVideoTiming[0x1c] == 6) {
    GV32(g_stmRxVidTiming, 20) = Drv_System_FmClk_Get(0x1a);
  }
  return;
}

/* Mod_Lvds_TxDig_Set @ 0xffffff8008bb9ea0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_Lvds_TxDig_Set(void)

{
  Drv_Lvds_TxPort_Set();
  Drv_Lvds_TxVidFmt_Set();
  Drv_Lvds_TxLaneNum_Set();
  Drv_Lvds_TxPort_Swap();
  Drv_Lvds_TxPort_Copy();
  Drv_Lvds_TxSw_Rst();
  return;
}

/* Mod_LvdsTx_StateJudge @ 0xffffff8008bb9ec8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_LvdsTx_StateJudge(void)

{
  if (2 < GV8(g_stChipTx, 0x2) && GV8(g_stChipTx, 0x1) == 0x0) {
    Mod_SystemTx_SetState(2);
  }
  return;
}

/* Mod_LvdsTx_StateHandler @ 0xffffff8008bb9f00  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_LvdsTx_StateHandler(void)

{
  char cVar1;
  u64 uVar2;
  
  switch(GV(g_stChipTx, 0x2)) {
  case 1:
    uVar2 = 2;
    break;
  case 2:
    if (g_stChipTx == 0x1) {
      Drv_LVDS_TxPhy_PowerOff();
      g_stChipTx = 0x0;
    }
    if (GV8(g_stChipTx, 0x1) != 0x1) {
      return;
    }
    Drv_System_TxSram_Sel(0);
code_r0xffffff8008bb9ff8:
    uVar2 = 3;
    break;
  case 3:
    if (g_mstLt9211cVideoTiming[0x1c] == 0) {
      GV32(g_stmRxVidTiming, 20) = Drv_System_FmClk_Get(0x1a);
    }
    if (g_mstLt9211cVideoTiming[0x1c] == 3) {
      GV32(g_stmRxVidTiming, 20) = Drv_System_FmClk_Get(0x10);
    }
    if (g_mstLt9211cVideoTiming[0x1c] == 6) {
      GV32(g_stmRxVidTiming, 20) = Drv_System_FmClk_Get(0x1a);
    }
    Drv_Lvds_TxPll_RefPixClk_Set();
    Drv_Lvds_TxPll_Config();
    cVar1 = Drv_Lvds_TxPll_Cali();
    if (cVar1 != 0x1) goto code_r0xffffff8008bb9ff8;
    uVar2 = 4;
    break;
  case 4:
    Drv_VideChkAll_Get(g_stmVidChk);
    Drv_Lvds_TxPhy_Poweron();
    Drv_Lvds_TxPort_Set();
    Drv_Lvds_TxVidFmt_Set();
    Drv_Lvds_TxLaneNum_Set();
    Drv_Lvds_TxPort_Swap();
    Drv_Lvds_TxPort_Copy();
    Drv_Lvds_TxSw_Rst();
    uVar2 = 5;
    break;
  default:
    goto LAB_ffffff8008bba000;
  }
  Mod_SystemTx_SetState(uVar2);
LAB_ffffff8008bba000:
  return;
}

/* Mod_LvdsTx_Handler @ 0xffffff8008bba050  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_LvdsTx_Handler(void)

{
  if (2 < GV8(g_stChipTx, 0x2) && GV8(g_stChipTx, 0x1) == 0x0) {
    Mod_SystemTx_SetState(2);
  }
  Mod_LvdsTx_StateHandler();
  return;
}

/* Mod_MipiLsClkStb_Judge @ 0xffffff8008bba088  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_MipiLsClkStb_Judge(void)

{
  char cVar1;
  
  if (5 < g_stmChipRx[4]) {
    cVar1 = Drv_MipiLsClk_Change();
    if (cVar1 == 0x1) {
      printk(KERN_ERR "MIPI Repeater Level Shift Rx Clk Change\n");
      Mod_SystemRx_SetState(2);
    }
  }
  return;
}

/* Mod_MipiLs_StateHandler @ 0xffffff8008bba0d0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_MipiLs_StateHandler(void)

{
  char cVar1;
  u64 uVar2;
  
  switch(g_stmChipRx[4]) {
  case 2:
    Drv_MipiLs_ClkSel();
    Drv_MipiLsRxPhy_Set();
    Drv_MipiLsRxDig_Set();
    uVar2 = 4;
    break;
  default:
    return;
  case 4:
    Drv_MipiLsTx_PllSet();
    cVar1 = Drv_MipiLsTx_PllCali();
    if (cVar1 == 0x1) {
      uVar2 = 5;
      break;
    }
  case 1:
    uVar2 = 2;
    break;
  case 5:
    Drv_MipiLsTxPhy_Set();
    Drv_MipiLsBta_Set();
    uVar2 = 6;
    break;
  case 6:
    Drv_MipiLsClk_Check();
    return;
  }
  Mod_SystemRx_SetState(uVar2);
  return;
}

/* Mod_MipiLs_Handler @ 0xffffff8008bba168  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_MipiLs_Handler(void)

{
  char cVar1;
  
  if (5 < g_stmChipRx[4]) {
    cVar1 = Drv_MipiLsClk_Change();
    if (cVar1 == 0x1) {
      printk(KERN_ERR "MIPI Repeater Level Shift Rx Clk Change\n");
      Mod_SystemRx_SetState(2);
    }
  }
  Mod_MipiLs_StateHandler();
  return;
}

/* Mod_MipiRptClkStb_Judge @ 0xffffff8008bba1b8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_MipiRptClkStb_Judge(void)

{
  char cVar1;
  
  if (5 < g_stmChipRx[4]) {
    cVar1 = Drv_MipiRptClk_Change();
    if (cVar1 == 0x1) {
      printk(KERN_ERR "MIPI Repeater Rx Clk Change\n");
      Mod_SystemRx_SetState(2);
    }
  }
  return;
}

/* Mod_MipiRpt_StateHandler @ 0xffffff8008bba200  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_MipiRpt_StateHandler(void)

{
  char cVar1;
  u64 uVar2;
  
  switch(g_stmChipRx[4]) {
  case 1:
    uVar2 = 2;
    break;
  case 2:
    Drv_MipiRpt_ClkSel();
    Drv_MipiRptTx_SkewCali();
    Drv_MipiRptRxPhy_Set();
    Drv_MipiRptRxDig_Set();
    uVar2 = 4;
    break;
  default:
    goto LAB_ffffff8008bba284;
  case 4:
    cVar1 = Drv_MipiRptTx_PllSet();
    if (cVar1 != 0x1) {
      return;
    }
    Drv_MipiRptTx_PllCali();
    uVar2 = 5;
    break;
  case 5:
    Drv_MipiRptTxPhy_Set();
    Drv_MipiRptBta_Set();
    uVar2 = 6;
  }
  Mod_SystemRx_SetState(uVar2);
LAB_ffffff8008bba284:
  return;
}

/* Mod_MipiRpt_Handler @ 0xffffff8008bba290  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_MipiRpt_Handler(void)

{
  Mod_MipiRpt_StateHandler();
  return;
}

/* Mod_MipiRx_StateHandler @ 0xffffff8008bba2a8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_MipiRx_StateHandler(void)

{
  char cVar1;
  int iVar2;
  unsigned long uVar3;
  u64 uVar4;
  
  switch(g_stmChipRx[4]) {
  case 1:
    memset(g_stMipiRxPcrPara,0,0xc);
    memset(g_stLt9211cMipiRxVidTiming_Get,0,0x12);
    uVar4 = 2;
    break;
  case 2:
    Lt9211c_Drv_MipiRx_Phy_PowerOn();
    Lt9211c_Drv_MipiRx_Clk_Sel();
    Drv_System_VidChkClk_Src_Sel(3);
    Drv_System_VidChk_Src_Sel(5);
    Drv_System_ActRx_Sel(1);
    Lt9211c_Drv_MipiRx_Input_Sel();
    Lt9211c_Drv_MipiRx_Lane_Set();
code_r0xffffff8008bba3f4:
    uVar4 = 3;
    break;
  case 3:
    cVar1 = Lt9211c_Drv_MipiRx_VideTiming_Get();
    if (cVar1 != 0x1) {
      return;
    }
    g_stmChipRx[3] = Lt9211c_Drv_MipiRx_VideFmt_Get(g_stLt9211cMipiRxVidTiming_Get[6]);
    cVar1 = Lt9211c_Drv_MipiRx_VideTiming_Sel();
    if (cVar1 == 0x1) {
      uVar4 = 4;
    }
    else {
      printk(KERN_ERR "No Video Timing Matched\n");
      uVar4 = 2;
    }
    break;
  case 4:
    Lt9211c_Drv_MipiRx_DesscPll_Setup();
    cVar1 = Lt9211c_Drv_MipiRx_PcrCalib();
    if (cVar1 != 0x1) goto code_r0xffffff8008bba3f4;
    printk(KERN_ERR "LT9211C pcr stable\n");
    Drv_System_VidChkClk_Src_Sel(1);
    Drv_System_VidChk_Src_Sel(1);
    uVar4 = 5;
    break;
  case 5:
    HDMI_WriteI2C_Byte(0xff,0x86);
    uVar3 = HDMI_ReadI2C_Byte(0x40);
    if ((uVar3 & 1) == 0) {
      return;
    }
    iVar2 = printk(KERN_ERR "Video Check Stable\n");
    Drv_Csc_Set(iVar2);
    Lt9211c_Drv_MipiRx_VidChkDebug();
    (*(code *)GV64(g_stmChipRx, 8))(1);
    uVar4 = 6;
    break;
  default:
    goto LAB_ffffff8008bba3fc;
  }
  Mod_SystemRx_SetState(uVar4);
LAB_ffffff8008bba3fc:
  return;
}

/* Mod_MipiRx_Handler @ 0xffffff8008bba420  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_MipiRx_Handler(void)

{
  Mod_MipiRx_StateHandler();
  return;
}

/* Mod_MipiTx_PortLane_Adj @ 0xffffff8008bba438  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_MipiTx_PortLane_Adj(void)

{
  if (g_mstLt9211cVideoTiming[0x30] == 1 && 600000 < (u32)GV32(g_stMipiTx, 12)) {
    g_stMipiTx[1] = 1;
    g_stMipiTx[4] = 1;
    g_stMipiTx[5] = 8;
  }
  return;
}

/* Mod_MipiTx_DataRateAdj @ 0xffffff8008bba478  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_MipiTx_DataRateAdj(void)

{
  u32 uVar1;
  u32 uVar2;
  u32 uVar3;
  
  uVar3 = 0;
  if ((u32)g_stMipiTx[5] * (u32)g_stMipiTx[4] != 0) {
    uVar3 = (GV32(g_stMipiTx, 12) * (u32)g_stMipiTx[3] * 2) /
            ((u32)g_stMipiTx[5] * (u32)g_stMipiTx[4]);
  }
  uVar1 = 80000;
  if (g_stMipiTx[0] != 0) {
    uVar1 = 120000;
  }
  uVar2 = uVar1 + uVar3;
  if (uVar1 + uVar3 < 0x13881) {
    uVar2 = 80000;
  }
  if (2699999 < uVar2) {
    uVar2 = 2700000;
  }
  g_stMipiTx[8] = (char)uVar2;
  g_stMipiTx[9] = (char)(uVar2 >> 8);
  g_stMipiTx[10] = (char)(uVar2 >> 0x10);
  g_stMipiTx[0xb] = (char)(uVar2 >> 0x18);
  return;
}

/* Mod_MipiTxVidFmt_Get @ 0xffffff8008bba4e0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_MipiTxVidFmt_Get(void)

{
  g_stMipiTx[2] = g_mstLt9211cVideoTiming[0x35];
  return;
}

/* Mod_MipiTx_ParaSet @ 0xffffff8008bba500  [decompiler-derived, cleaned; see method.tsv M-REC2] */
unsigned long Mod_MipiTx_ParaSet(void)

{
  u64 uVar1;
  u32 uVar2;
  unsigned long uVar3;
  
  g_stMipiTx[4] = 1;
  uVar1 = "ENABLED";
  if (g_mstLt9211cVideoTiming[0x32] != 1) {
    uVar1 = "DISABLED";
  }
  g_stMipiTx[2] = g_mstLt9211cVideoTiming[0x35];
  g_stMipiTx[5] = g_mstLt9211cVideoTiming[0x1a];
  g_stMipiTx[0] = g_mstLt9211cVideoTiming[0x32];
  printk(KERN_ERR "burst:%s, TxFormat:%d\n",uVar1);
  g_stMipiTx[3] = 0x12;
  switch(g_stMipiTx[2]) {
  case 0:
    break;
  default:
    g_stMipiTx[3] = 0x18;
    break;
  case 2:
  case 6:
    g_stMipiTx[3] = 0x10;
    break;
  case 4:
  case 0xb:
    g_stMipiTx[3] = 0x1e;
    break;
  case 5:
    g_stMipiTx[3] = 0x24;
    break;
  case 8:
    g_stMipiTx[3] = 0x14;
  }
  uVar3 = Drv_MipiTx_GetMipiInClk(g_stMipiTx);
  uVar2 = 0;
  if (g_stMipiTx[5] != 0) {
    uVar2 = (GV32(g_stMipiTx, 12) * (u32)g_stMipiTx[3] * 2) / (u32)g_stMipiTx[5];
  }
  if (2700000 < uVar2) {
    uVar2 = printk(KERN_ERR "Over Maximum MIPITX Datarate\n");
    uVar3 = (unsigned long)uVar2;
  }
  return uVar3;
}

/* Mod_MipiTx_Resolution_Config @ 0xffffff8008bba5f8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_MipiTx_Resolution_Config(void)

{
  Drv_VideChkAll_Get(g_stmVidChk);
  Drv_MipiTx_TimingSet(g_stmVidChk);
  Drv_MipiTx_InHSyncPol_Sel(g_stmVidChk[0x19]);
  Drv_MipiTx_InVSyncPol_Sel(g_stmVidChk[0x1a]);
  return;
}

/* Mod_MipiTx_HssSet @ 0xffffff8008bba638  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_MipiTx_HssSet(void)

{
  int iVar1;
  
  if (g_mstLt9211cVideoTiming[0x30] == 0) {
    iVar1 = 10;
  }
  else {
    iVar1 = ((u32)g_stMipiTxDPhy[5] + (u32)g_stMipiTxDPhy[6] * 3 + 9 >> 1) + 0x16;
    if (g_stMipiTx[0] != 1) {
      iVar1 = (u32)g_stMipiTxDPhy[6] + (g_stMipiTxDPhy[5] + 0xd >> 1) + 0x14;
    }
  }
  Drv_MipiTx_Hss_Set(iVar1);
  return;
}

/* Mod_MipiTx_FifoRddly_Config @ 0xffffff8008bba6a8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Mod_MipiTx_FifoRddly_Config(void)

{
  u32 uVar1;
  u32 uVar2;
  u32 uVar3;
  u32 uVar4;
  bool bVar5;
  u32 uVar6;
  u32 uVar7;
  int iVar8;
  u32 uVar9;
  u32 uVar10;
  
  uVar4 = GV32(g_stMipiTx, 12);
  uVar9 = (u32)g_stMipiTx[4];
  bVar5 = g_stMipiTx[5] == 8;
  uVar3 = (u32)GV32(g_stMipiTx, 8) / 16000;
  uVar6 = Drv_MipiTx_Hss_Get();
  uVar7 = Drv_MipiTx_FSMHact_Get();
  uVar3 = (uVar3 & 0x1fff) * uVar9 << (unsigned long)(uVar9 == 1 && bVar5) & 0xffff;
  uVar10 = (u32)uVar4 / 1000 & 0xffff;
  uVar6 = uVar6 & 0xffff;
  iVar8 = (u32)((u16)GV16(g_stmVidChk, 4) >> 1) + (u32)((u16)GV16(g_stmVidChk, 2) >> 1);
  uVar9 = 0;
  if (uVar10 != 0) {
    uVar9 = (int)(uVar3 * iVar8) / (int)uVar10;
  }
  uVar1 = 0;
  if (uVar6 <= uVar9) {
    uVar1 = uVar9 - uVar6;
  }
  uVar9 = uVar1;
  if (g_stMipiTx[4] == 1) {
    uVar7 = uVar6 + (uVar7 & 0xffff);
    uVar2 = 0;
    if (uVar10 != 0) {
      uVar2 = ((iVar8 + (u32)((u16)GV16(g_stmVidChk, 6) >> 1)) * uVar3) / uVar10;
    }
    uVar9 = 0;
    if (uVar7 <= uVar2) {
      uVar9 = uVar2 - uVar7;
    }
  }
  uVar7 = 0;
  if (g_stMipiTx[3] != 0) {
    uVar7 = 0x8000 / ((u32)g_stMipiTx[3] << 1);
  }
  uVar2 = 0;
  if (uVar10 != 0) {
    uVar2 = (((u32)((u16)GV16(g_stmVidChk, 4) >> 1) +
             (uVar7 + ((u16)GV16(g_stmVidChk, 2) >> 1) & 0xffff)) * uVar3) / uVar10;
  }
  if (uVar1 <= uVar9) {
    uVar1 = uVar9;
  }
  uVar1 = uVar1 + (uVar2 - uVar6) / 7;
  Drv_MipiTx_FifoDelay_Set(uVar1);
  iVar8 = printk(KERN_ERR "rddly is 0x%04lx;\n",(unsigned long)uVar1);
  return iVar8;
}

/* Mod_MipiTx_Digital_Config @ 0xffffff8008bba7d8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Mod_MipiTx_Digital_Config(void)

{
  int iVar1;
  
  Drv_MipiTx_LaneSet(g_stMipiTx[5]);
  Drv_MipiTx_PortCopy();
  Drv_MipiTx_PortDataEnable();
  Drv_MipiTx_DPHYClkData_Set();
  Drv_MipiTx_DPHYClkMode_Sel(g_stMipiTx[0]);
  if (g_stMipiTx[1] == 1) {
    Drv_MipiTx_HalfWrClkSrc_Sel(1);
    Drv_MipiTx_DPHYCSI8Lane_En(1);
  }
  Drv_MipiTx_PortSet(g_stMipiTx[4]);
  if (g_mstLt9211cVideoTiming[0x30] == 0) {
    Drv_MipiTx_DsiDataTypeSet(g_stMipiTx[2]);
    Drv_MipiTx_DcsAutoMode();
  }
  else {
    Drv_MipiTx_CsiDataTypeSet();
    Drv_MipiTx_CsiFrameCntSet();
  }
  iVar1 = printk(KERN_ERR "MipiTx Output Format: %s\n",
                 *(u64 *)(&g_szStrTxFormat + (unsigned long)g_stMipiTx[2] * 8));
  return iVar1;
}

/* Mod_MipiTx_StateHandler @ 0xffffff8008bba880  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_MipiTx_StateHandler(void)

{
  u32 uVar1;
  u32 uVar2;
  int iVar3;
  u64 uVar4;
  
  switch(GV(g_stChipTx, 0x2)) {
  case 1:
    memset(g_stMipiTx,0,0x14);
    uVar4 = 2;
    break;
  case 2:
    if (g_stChipTx == 0x1) {
      Drv_MipiTx_VideoSet(0);
      g_stChipTx = 0x0;
    }
    if (GV8(g_stChipTx, 0x1) != 0x1) {
      return;
    }
    uVar4 = 3;
    break;
  case 3:
    Drv_System_TxSram_Sel(1);
    Mod_MipiTx_ParaSet();
    uVar2 = 0;
    if ((u32)g_stMipiTx[5] * (u32)g_stMipiTx[4] != 0) {
      uVar2 = (GV32(g_stMipiTx, 12) * (u32)g_stMipiTx[3] * 2) /
              ((u32)g_stMipiTx[5] * (u32)g_stMipiTx[4]);
    }
    uVar1 = 80000;
    if (g_stMipiTx[0] != 0) {
      uVar1 = 120000;
    }
    GV32(g_stMipiTx, 8) = uVar1 + uVar2;
    if (uVar1 + uVar2 < 0x13881) {
      GV32(g_stMipiTx, 8) = 80000;
    }
    if (2699999 < (u32)GV32(g_stMipiTx, 8)) {
      GV32(g_stMipiTx, 8) = 2700000;
    }
    Drv_MipiTx_PllSet(g_stMipiTx);
    Drv_MipiTx_PllCali();
    Drv_MipiTx_HalfWrClkSrc_Sel(0);
    Drv_VideChkAll_Get(g_stmVidChk);
    Drv_MipiTx_TimingSet(g_stmVidChk);
    Drv_MipiTx_InHSyncPol_Sel(g_stmVidChk[0x19]);
    Drv_MipiTx_InVSyncPol_Sel(g_stmVidChk[0x1a]);
    Drv_MipiTx_DPhySet();
    Drv_MipiTx_PhyTimingParaSet(g_stMipiTx,g_stMipiTxDPhy);
    Mod_MipiTx_Digital_Config();
    if (g_mstLt9211cVideoTiming[0x30] == 0) {
      iVar3 = 10;
    }
    else {
      iVar3 = ((u32)g_stMipiTxDPhy[5] + (u32)g_stMipiTxDPhy[6] * 3 + 9 >> 1) + 0x16;
      if (g_stMipiTx[0] != 1) {
        iVar3 = (u32)g_stMipiTxDPhy[6] + (g_stMipiTxDPhy[5] + 0xd >> 1) + 0x14;
      }
    }
    Drv_MipiTx_Hss_Set(iVar3);
    Mod_MipiTx_FifoRddly_Config();
    Drv_MipiTx_DPhyClkHsTrig();
    Drv_MipiTx_DPhySkewCali();
    uVar4 = 4;
    break;
  case 4:
    Drv_MipiTx_PanelInit();
    Drv_MipiTx_VideoSet(1);
    uVar4 = 5;
    break;
  default:
    goto LAB_ffffff8008bbaa4c;
  }
  Mod_SystemTx_SetState(uVar4);
LAB_ffffff8008bbaa4c:
  return;
}

/* Mod_MipiTx_StateJudge @ 0xffffff8008bbaa58  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_MipiTx_StateJudge(void)

{
  if (2 < GV8(g_stChipTx, 0x2) && GV8(g_stChipTx, 0x1) == 0x0) {
    Drv_MipiTx_VideoSet(0);
    Mod_SystemTx_SetState(2);
  }
  return;
}

/* Mod_MipiTx_Handler @ 0xffffff8008bbaa98  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_MipiTx_Handler(void)

{
  if (2 < GV8(g_stChipTx, 0x2) && GV8(g_stChipTx, 0x1) == 0x0) {
    Drv_MipiTx_VideoSet(0);
    Mod_SystemTx_SetState(2);
  }
  Mod_MipiTx_StateHandler();
  return;
}

/* Mod_SystemInt @ 0xffffff8008bbaad8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_SystemInt(void)

{
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0xe9,0x88);
  return;
}

/* Mod_DesscPll_ForPtn @ 0xffffff8008bbab00  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_DesscPll_ForPtn(long param_1)

{
  u32 uVar1;
  int iVar2;
  u32 uVar3;
  
  uVar3 = *(u32 *)(param_1 + 0x14);
  printk(KERN_ERR "pclk_khz: %ld\n",(unsigned long)uVar3);
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x26,0x20);
  if (uVar3 >> 3 < 0x55f) {
    HDMI_WriteI2C_Byte(0x2f,7);
    HDMI_WriteI2C_Byte(0x2c,2);
    iVar2 = 0x10;
    uVar3 = uVar3 << 2;
  }
  else if (uVar3 >> 4 < 0x55f) {
    HDMI_WriteI2C_Byte(0x2f,7);
    HDMI_WriteI2C_Byte(0x2c,1);
    iVar2 = 0x10;
    uVar3 = uVar3 << 1;
  }
  else if (uVar3 >> 5 < 0x55f) {
    HDMI_WriteI2C_Byte(0x2f,7);
    iVar2 = 0x10;
  }
  else if (uVar3 >> 6 < 0x55f) {
    HDMI_WriteI2C_Byte(0x2f,6);
    iVar2 = 8;
  }
  else if (uVar3 >> 7 < 0x55f) {
    HDMI_WriteI2C_Byte(0x2f,5);
    iVar2 = 4;
  }
  else {
    HDMI_WriteI2C_Byte(0x2f,4);
    iVar2 = 2;
  }
  uVar3 = uVar3 * iVar2;
  uVar1 = uVar3 / 0x19 + (uVar3 / 25000) * -1000;
  HDMI_WriteI2C_Byte(0xff,0xd0);
  HDMI_WriteI2C_Byte(0x2d,0x7f);
  HDMI_WriteI2C_Byte(0x31,0);
  HDMI_WriteI2C_Byte(0x26,uVar3 / 25000 | 0xffffff80);
  HDMI_WriteI2C_Byte(0x27,uVar1 >> 2);
  HDMI_WriteI2C_Byte(0x28,uVar1 * 0x40);
  HDMI_WriteI2C_Byte(0x29,0);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(3,0xfe);
  Ocm_Timer0_Delay1ms(10);
  HDMI_WriteI2C_Byte(3,0xff);
  return;
}

/* Mod_VidChkDebug_ForPtn @ 0xffffff8008bbacd0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Mod_VidChkDebug_ForPtn(void)

{
  u32 uVar1;
  u32 uVar2;
  u32 uVar3;
  u32 uVar4;
  u32 uVar5;
  u32 uVar6;
  u32 uVar7;
  u32 uVar8;
  u32 uVar9;
  u32 uVar10;
  u32 uVar11;
  u32 uVar12;
  u32 uVar13;
  u32 uVar14;
  u32 uVar15;
  u32 uVar16;
  u32 uVar17;
  int iVar18;
  u32 uVar19;
  u32 uVar20;
  u32 uVar21;
  char *fmt;
  
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0x3f,3);
  Ocm_Timer0_Delay1ms(100);
  uVar2 = Drv_VideChk_FrmRt_Get();
  uVar2 = uVar2 & 0xff;
  printk(KERN_ERR "ucframerate: %d\n");
  HDMI_WriteI2C_Byte(0xff,0x86);
  uVar3 = HDMI_ReadI2C_Byte(0x4f);
  uVar4 = HDMI_ReadI2C_Byte(0x52);
  uVar5 = HDMI_ReadI2C_Byte(0x53);
  uVar6 = HDMI_ReadI2C_Byte(0x50);
  uVar7 = HDMI_ReadI2C_Byte(0x51);
  uVar8 = HDMI_ReadI2C_Byte(0x57);
  uVar9 = HDMI_ReadI2C_Byte(0x5b);
  uVar10 = HDMI_ReadI2C_Byte(0x54);
  uVar11 = HDMI_ReadI2C_Byte(0x55);
  uVar12 = HDMI_ReadI2C_Byte(0x58);
  uVar13 = HDMI_ReadI2C_Byte(0x59);
  uVar14 = HDMI_ReadI2C_Byte(0x62);
  uVar15 = HDMI_ReadI2C_Byte(99);
  uVar16 = HDMI_ReadI2C_Byte(0x60);
  uVar17 = HDMI_ReadI2C_Byte(0x61);
  iVar18 = HDMI_ReadI2C_Byte(0x5e);
  uVar19 = HDMI_ReadI2C_Byte(0x5f);
  uVar19 = uVar19 & 0xff;
  uVar1 = iVar18 << 8;
  uVar20 = HDMI_ReadI2C_Byte(0x5c);
  uVar21 = HDMI_ReadI2C_Byte(0x5d);
  uVar20 = uVar21 & 0xff | (uVar20 & 0xff) << 8;
  printk(KERN_ERR "sync_polarity = 0x%02x\n",(unsigned long)(uVar3 & 0xff));
  if ((uVar20 == GV(pattern_440x1920_60Hz, 0x6)) && ((u32)GV(pattern_440x1920_60Hz, 0x10) == (uVar19 | uVar1 & 0xffff)))
  {
    fmt = KERN_ERR "Video Pattern Set pattern_440x1920_60Hz\n";
  }
  else if ((uVar20 == GV(pattern_768x1024_50Hz, 0x6)) &&
          ((u32)GV(pattern_768x1024_50Hz, 0x10) == (uVar19 | uVar1 & 0xffff))) {
    fmt = KERN_ERR "Video Pattern Set pattern_768x1024_50Hz\n";
  }
  else if ((uVar20 == GV(pattern_800x480_60Hz_1, 0x6)) &&
          ((u32)GV(pattern_800x480_60Hz_1, 0x10) == (uVar19 | uVar1 & 0xffff))) {
    fmt = KERN_ERR "Video Pattern Set pattern_800x480_60Hz_1\n";
  }
  else if ((uVar20 == GV(pattern_800x480_60Hz, 0x6)) &&
          ((u32)GV(pattern_800x480_60Hz, 0x10) == (uVar19 | uVar1 & 0xffff))) {
    fmt = KERN_ERR "Video Pattern Set pattern_800x480_60Hz\n";
  }
  else if ((uVar20 == GV(pattern_720x288_50Hz, 0x6)) &&
          ((u32)GV(pattern_720x288_50Hz, 0x10) == (uVar19 | uVar1 & 0xffff))) {
    fmt = KERN_ERR "Video Pattern Set pattern_720x288_50Hz\n";
  }
  else if ((uVar20 == GV(pattern_640x480_60Hz, 0x6)) &&
          ((u32)GV(pattern_640x480_60Hz, 0x10) == (uVar19 | uVar1 & 0xffff))) {
    fmt = KERN_ERR "Video Pattern Set 640x480\n";
  }
  else if ((uVar20 == GV(pattern_720x480_60Hz, 0x6)) &&
          ((u32)GV(pattern_720x480_60Hz, 0x10) == (uVar19 | uVar1 & 0xffff))) {
    fmt = KERN_ERR "Video Pattern Set 720x480_60Hz\n";
  }
  else if ((uVar20 == GV(pattern_1280x720_60Hz, 0x6)) &&
          ((u32)GV(pattern_1280x720_60Hz, 0x10) == (uVar19 | uVar1 & 0xffff))) {
    fmt = KERN_ERR "Video Pattern Set 1280x720_60Hz\n";
  }
  else if ((uVar20 == GV(pattern_1920x720_60Hz, 0x6)) &&
          ((u32)GV(pattern_1920x720_60Hz, 0x10) == (uVar19 | uVar1 & 0xffff))) {
    fmt = KERN_ERR "Video Pattern Set 1920x720_60Hz\n";
  }
  else if ((uVar20 == GV(pattern_1920x1080_60Hz, 0x6)) &&
          ((u32)GV(pattern_1920x1080_60Hz, 0x10) == (uVar19 | uVar1 & 0xffff))) {
    if (((int)(GV8(pattern_1920x1080_90Hz, 0x14) - 3) < (int)uVar2) && (uVar2 < GV8(pattern_1920x1080_90Hz, 0x14) + 3)) {
      fmt = KERN_ERR "Video Pattern Set 1920x1080_90Hz\n";
    }
    else {
      fmt = KERN_ERR "Video Pattern Set 1920x1080_100Hz\n";
      if (GV8(pattern_1920x1080_100Hz, 0x14) + 3 <= uVar2 || (int)uVar2 <= (int)(GV8(pattern_1920x1080_100Hz, 0x14) - 3)) {
        fmt = KERN_ERR "Video Pattern Set 1920x1080_60Hz\n";
      }
    }
  }
  else if ((uVar20 == GV(pattern_2560x1440_60Hz, 0x6)) &&
          ((u32)GV(pattern_2560x1440_60Hz, 0x10) == (uVar19 | uVar1 & 0xffff))) {
    fmt = KERN_ERR "Video Pattern Set 2560x1440_60Hz\n";
  }
  else {
    fmt = KERN_ERR "Video Pattern Set 3840x2160_30Hz\n";
    if ((uVar19 | uVar1 & 0xffff) != (u32)GV(pattern_3840x2160_30Hz, 0x10) || uVar20 != GV(pattern_3840x2160_30Hz, 0x6)) {
      fmt = KERN_ERR "No Video Set\n";
    }
  }
  printk(fmt);
  printk(KERN_ERR "hfp, hs, hbp, hact, htotal = %d %d %d %d %d\n",(unsigned long)(uVar13 & 0xff | (uVar12 & 0xff) << 8),
         (unsigned long)(uVar7 & 0xff | (uVar6 & 0xff) << 8),(unsigned long)(uVar11 & 0xff | (uVar10 & 0xff) << 8),
         (unsigned long)uVar20,(unsigned long)(uVar17 & 0xff | (uVar16 & 0xff) << 8));
  iVar18 = printk(KERN_ERR "vfp, vs, vbp, vact, vtotal = %d %d %d %d %d\n",(unsigned long)(uVar9 & 0xff),
                  (unsigned long)(uVar5 & 0xff | (uVar4 & 0xff) << 8),(unsigned long)(uVar8 & 0xff),
                  (unsigned long)(uVar19 | uVar1 & 0xffff),(unsigned long)(uVar15 & 0xff | (uVar14 & 0xff) << 8));
  return iVar18;
}

/* Mod_MipiTx_PtnTiming_Set @ 0xffffff8008bbb130  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_MipiTx_PtnTiming_Set(long param_1)

{
  u32 uVar1;
  u32 uVar2;
  
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0x80,1);
  HDMI_WriteI2C_Byte(0x81,0x10);
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0x30,3);
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0x25,0x11);
  HDMI_WriteI2C_Byte(0x26,4);
  HDMI_WriteI2C_Byte(0x11,0x77);
  HDMI_WriteI2C_Byte(0x12,0xff);
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0x85,0x10);
  HDMI_WriteI2C_Byte(0x86,0x40);
  uVar1 = (u32)*(u16 *)(param_1 + 4) + (u32)*(u16 *)(param_1 + 2);
  uVar2 = (u32)*(u16 *)(param_1 + 0xe) + (u32)*(u16 *)(param_1 + 0xc);
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0x1d,*(u8 *)(param_1 + 0x13));
  HDMI_WriteI2C_Byte(0x1e,*(u8 *)(param_1 + 0x12));
  HDMI_WriteI2C_Byte(0x19,*(u8 *)(param_1 + 0x11));
  HDMI_WriteI2C_Byte(0x1a,*(u8 *)(param_1 + 0x10));
  HDMI_WriteI2C_Byte(0x15,uVar2 >> 8 & 0xff);
  HDMI_WriteI2C_Byte(0x16,uVar2);
  HDMI_WriteI2C_Byte(0x21,*(u8 *)(param_1 + 0xc));
  HDMI_WriteI2C_Byte(0x1b,*(u8 *)(param_1 + 9));
  HDMI_WriteI2C_Byte(0x1c,*(u8 *)(param_1 + 8));
  HDMI_WriteI2C_Byte(0x17,*(u8 *)(param_1 + 7));
  HDMI_WriteI2C_Byte(0x18,*(u8 *)(param_1 + 6));
  HDMI_WriteI2C_Byte(0x13,uVar1 >> 8 & 0xff);
  HDMI_WriteI2C_Byte(0x14,uVar1);
  HDMI_WriteI2C_Byte(0x1f,*(u8 *)(param_1 + 3));
  HDMI_WriteI2C_Byte(0x20,*(u8 *)(param_1 + 2));
  return;
}

/* Mod_MipiTxpll_ForPtn @ 0xffffff8008bbb2d8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Mod_MipiTxpll_ForPtn(long param_1)

{
  char *fmt;
  u32 uVar1;
  int iVar2;
  unsigned long uVar3;
  u32 uVar4;
  u32 uVar5;
  unsigned long uVar6;
  
  ucTxLaneNum = 2;
  b1MipiClockburst = 0x1;
  printk(KERN_ERR "ucTxLaneNum : %d, b1MipiClockburst : %s\n",2,"enabled");
  ulMipiDataRate = 0;
  if (ucTxLaneNum != 0) {
    ulMipiDataRate = 0x10 / ucTxLaneNum;
  }
  ulMipiDataRate = *(int *)(param_1 + 0x14) * ulMipiDataRate;
  if (b1MipiClockburst != 0x0) {
    ulMipiDataRate = ulMipiDataRate + 120000;
  }
  uVar4 = ulMipiDataRate;
  if (ulMipiDataRate < 0x16e361) {
    HDMI_WriteI2C_Byte(0xff,0x82);
    uVar1 = HDMI_ReadI2C_Byte(0x36);
    HDMI_WriteI2C_Byte(0x36,uVar1 & 0xffffffef);
    HDMI_WriteI2C_Byte(0xff,0x82);
    if (uVar4 >> 10 < 0x271) {
      if (uVar4 >> 9 < 0x271) {
        if (uVar4 >> 8 < 0x271) {
          uVar1 = HDMI_ReadI2C_Byte(0x32);
          if (uVar4 >> 7 < 0x271) {
            uVar1 = uVar1 & 0xffffff8f | 0x30;
            uVar5 = 0x10;
          }
          else {
            uVar1 = uVar1 & 0xffffff8f | 0x20;
            uVar5 = 8;
          }
        }
        else {
          uVar1 = HDMI_ReadI2C_Byte(0x32);
          uVar5 = 4;
          uVar1 = uVar1 & 0xffffff8f | 0x10;
        }
      }
      else {
        uVar1 = HDMI_ReadI2C_Byte(0x32);
        uVar5 = 2;
        uVar1 = uVar1 & 0xffffff8f;
      }
      goto LAB_ffffff8008bbb3e8;
    }
  }
  else {
    uVar4 = ulMipiDataRate >> 1;
    HDMI_WriteI2C_Byte(0xff,0x82);
  }
  uVar1 = HDMI_ReadI2C_Byte(0x32);
  uVar5 = 1;
  uVar1 = uVar1 & 0xffffff8f | 0x40;
LAB_ffffff8008bbb3e8:
  HDMI_WriteI2C_Byte(0x32,uVar1);
  uVar3 = (unsigned long)(uVar5 * uVar4 >> 3);
  uVar6 = uVar3 / 0xc35;
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x30,2);
  HDMI_WriteI2C_Byte(0x31,0x28);
  uVar1 = HDMI_ReadI2C_Byte(0x32);
  HDMI_WriteI2C_Byte(0x32,uVar1 & 0xfffffff3);
  HDMI_WriteI2C_Byte(0x34,1);
  HDMI_WriteI2C_Byte(0x35,uVar6);
  printk(KERN_ERR "ulMipiDataRate: %ld, ulMpiTXPhyClk: %ld, ucSericlkDiv: %d, ucPreDiv: %d, ucDivSet: %d\n",(unsigned long)ulMipiDataRate,(unsigned long)uVar4,(unsigned long)uVar5,1,
         uVar3 / 0xc35 & 0xff);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0xc,0xfe);
  Ocm_Timer0_Delay1ms(5);
  HDMI_WriteI2C_Byte(0xc,0xff);
  do {
    HDMI_WriteI2C_Byte(0xff,0x87);
    HDMI_WriteI2C_Byte(0xf,0);
    HDMI_WriteI2C_Byte(0xf,1);
    Ocm_Timer0_Delay1ms(0x14);
    uVar4 = (int)uVar6 + 1;
    uVar6 = (unsigned long)uVar4;
    if (2 < (uVar4 & 0xff)) break;
    uVar3 = HDMI_ReadI2C_Byte(0x39);
  } while ((uVar3 & 1) == 0);
  uVar3 = HDMI_ReadI2C_Byte(0x39);
  fmt = KERN_ERR "LT9211C tx pll unlocked\n";
  if ((uVar3 & 4) != 0) {
    fmt = KERN_ERR "LT9211C tx pll lock\n";
  }
  iVar2 = printk(fmt);
  return iVar2;
}

/* Mod_MipiTxPhy_ForPtn @ 0xffffff8008bbb588  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_MipiTxPhy_ForPtn(void)

{
  u32 uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x82);
  uVar1 = HDMI_ReadI2C_Byte(0x36);
  HDMI_WriteI2C_Byte(0x36,uVar1 | 3);
  uVar1 = HDMI_ReadI2C_Byte(0x36);
  HDMI_WriteI2C_Byte(0x36,uVar1 | 0xffffff80);
  HDMI_WriteI2C_Byte(0xff,0x85);
  uVar1 = HDMI_ReadI2C_Byte(0x4a);
  HDMI_WriteI2C_Byte(0x4a,uVar1 | 0x40);
  uVar1 = HDMI_ReadI2C_Byte(0x50);
  HDMI_WriteI2C_Byte(0x50,uVar1 | 0x40);
  if (449999 < ulMipiDataRate - 0x100591U) {
    HDMI_WriteI2C_Byte(0xff,0x82);
    HDMI_WriteI2C_Byte(0x37,0x11);
    HDMI_WriteI2C_Byte(0x39,0x32);
    HDMI_WriteI2C_Byte(0x3a,0xca);
    HDMI_WriteI2C_Byte(0x3b,0x21);
    HDMI_WriteI2C_Byte(0x46,0x4c);
    HDMI_WriteI2C_Byte(0x47,0x4c);
    HDMI_WriteI2C_Byte(0x48,0x48);
    HDMI_WriteI2C_Byte(0x49,0x4c);
    HDMI_WriteI2C_Byte(0x4a,0x4c);
    HDMI_WriteI2C_Byte(0x4b,0x4c);
    HDMI_WriteI2C_Byte(0x4c,0x4c);
    HDMI_WriteI2C_Byte(0x4d,0x48);
    HDMI_WriteI2C_Byte(0x4e,0x4c);
    HDMI_WriteI2C_Byte(0x4f,0x4c);
  }
  HDMI_WriteI2C_Byte(0xff,0x85);
  uVar1 = HDMI_ReadI2C_Byte(0x4b);
  HDMI_WriteI2C_Byte(0x4b,uVar1 | 2);
  uVar1 = HDMI_ReadI2C_Byte(0x4c);
  HDMI_WriteI2C_Byte(0x4c,uVar1 | 1);
  uVar1 = HDMI_ReadI2C_Byte(0x4d);
  HDMI_WriteI2C_Byte(0x4d,uVar1 | 1);
  uVar1 = HDMI_ReadI2C_Byte(0x4e);
  HDMI_WriteI2C_Byte(0x4e,uVar1 | 1);
  uVar1 = HDMI_ReadI2C_Byte(0x4f);
  HDMI_WriteI2C_Byte(0x4f,uVar1 | 1);
  uVar1 = HDMI_ReadI2C_Byte(0x51);
  HDMI_WriteI2C_Byte(0x51,uVar1 | 2);
  uVar1 = HDMI_ReadI2C_Byte(0x52);
  HDMI_WriteI2C_Byte(0x52,uVar1 | 1);
  uVar1 = HDMI_ReadI2C_Byte(0x53);
  HDMI_WriteI2C_Byte(0x53,uVar1 | 1);
  uVar1 = HDMI_ReadI2C_Byte(0x54);
  HDMI_WriteI2C_Byte(0x54,uVar1 | 1);
  uVar1 = HDMI_ReadI2C_Byte(0x55);
  HDMI_WriteI2C_Byte(0x55,uVar1 | 1);
  return;
}

/* Mod_MipiTx_TimingSet_ForPtn @ 0xffffff8008bbb7f0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_MipiTx_TimingSet_ForPtn(long param_1)

{
  u32 uVar1;
  u16 uVar2;
  u32 uVar3;
  u32 uVar4;
  
  uVar4 = (u32)*(u16 *)(param_1 + 4) + (u32)*(u16 *)(param_1 + 2);
  uVar1 = (u32)*(u16 *)(param_1 + 0xe) + (u32)*(u16 *)(param_1 + 0xc);
  HDMI_WriteI2C_Byte(0xff,0xd4);
  HDMI_WriteI2C_Byte(0x7e,*(u8 *)(param_1 + 7));
  HDMI_WriteI2C_Byte(0x7f,*(u8 *)(param_1 + 6));
  HDMI_WriteI2C_Byte(0x7c,*(u8 *)(param_1 + 0x11));
  HDMI_WriteI2C_Byte(0x7d,*(u8 *)(param_1 + 0x10));
  uVar3 = HDMI_ReadI2C_Byte(0x84);
  HDMI_WriteI2C_Byte(0x84,uVar3 | uVar4 >> 8 & 0xfc);
  HDMI_WriteI2C_Byte(0x85,uVar4);
  HDMI_WriteI2C_Byte(0x80,uVar1 >> 8 & 0xff);
  HDMI_WriteI2C_Byte(0x81,uVar1);
  uVar2 = *(u16 *)(param_1 + 6);
  HDMI_WriteI2C_Byte(0x7a,uVar2 >> 10);
  HDMI_WriteI2C_Byte(0x7b,uVar2 >> 2);
  uVar4 = HDMI_ReadI2C_Byte(0x70);
  HDMI_WriteI2C_Byte(0x70,uVar4 & 0xfffffffc);
  return;
}

/* Mod_MipiTx_PhyTimingParaSet_ForPtn @ 0xffffff8008bbb8e0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_MipiTx_PhyTimingParaSet_ForPtn(void)

{
  u32 uVar1;
  char cVar2;
  u32 uVar3;
  u32 uVar4;
  unsigned long uVar5;
  u32 uVar6;
  u32 uVar7;
  int iVar8;
  int iVar9;
  unsigned long uVar10;
  unsigned long uVar11;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  cVar2 = b1MipiClockburst;
  uVar3 = HDMI_ReadI2C_Byte(0x89);
  uVar4 = uVar3 & 0x7f;
  if (cVar2 != 0x0) {
    uVar4 = uVar3 | 0xffffff80;
  }
  HDMI_WriteI2C_Byte(0x89,uVar4);
  uVar5 = Drv_System_FmClk_Get(9);
  uVar10 = uVar5 & 0xffffffff;
  printk(KERN_ERR "ulMipiDataRate: %ld, ulrdbyteclk: %ld\n",(unsigned long)ulMipiDataRate,uVar10 / 1000);
  iVar8 = (int)(uVar10 / 1000);
  iVar9 = (int)(uVar10 / 1000);
  uVar1 = (iVar9 + iVar8 * 2) * 2;
  uVar4 = uVar1 / 100 + 1;
  uVar7 = (u32)(iVar8 * 8 - iVar9) / 100;
  uVar3 = uVar7 + 4;
  uVar7 = uVar7 + 7;
  if (b1MipiClockburst == 0x0) {
    uVar11 = (unsigned long)uVar1 / 0x19;
    uVar10 = (uVar5 & 0xffffffff) / 10000;
  }
  else {
    uVar6 = 5;
    if (ulMipiDataRate < 0x1cfde1) {
      uVar6 = uVar1 / 0x19;
    }
    uVar11 = (unsigned long)uVar6;
    uVar10 = (unsigned long)((uVar1 / 100 & 0xff) + (uVar4 & 0xff) + (uVar6 & 0xff) + 2);
  }
  HDMI_WriteI2C_Byte(0xff,0xd4);
  HDMI_WriteI2C_Byte(0x8a,uVar10);
  HDMI_WriteI2C_Byte(0xa4,uVar4);
  HDMI_WriteI2C_Byte(0xa5,(unsigned long)uVar1 / 100);
  HDMI_WriteI2C_Byte(0xa6,uVar3);
  HDMI_WriteI2C_Byte(0xa7,uVar11);
  HDMI_WriteI2C_Byte(0xa9,uVar7);
  printk(KERN_ERR "ck_post (0xD4A9) = 0x%02x\n",(unsigned long)(uVar7 & 0xff));
  printk(KERN_ERR "ck_zero (0xD4A7) = 0x%02x\n",(unsigned long)((u32)uVar11 & 0xff));
  printk(KERN_ERR "hs_lpx  (0xD4A4) = 0x%02x\n",(unsigned long)(uVar4 & 0xff));
  printk(KERN_ERR "hs_prep (0xD4A5) = 0x%02x\n",(unsigned long)(uVar1 / 100 & 0xff));
  uVar3 = uVar3 & 0xff;
  printk(KERN_ERR "hs_trail(0xD4A6) = 0x%02x\n",(unsigned long)uVar3);
  uVar4 = (u32)uVar10 & 0xff;
  printk(KERN_ERR "hs_rqst (0xD48A) = 0x%02x\n",(unsigned long)uVar4);
  uVar7 = uVar3 + uVar4 + ((u32)uVar10 & 0xff) * 2 + 9 >> 1;
  if (b1MipiClockburst != 0x1) {
    uVar7 = uVar4 + (uVar3 + 0xd >> 1);
  }
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar4 = HDMI_ReadI2C_Byte(0x84);
  HDMI_WriteI2C_Byte(0x84,uVar4 & 0xfffffffc);
  uVar4 = HDMI_ReadI2C_Byte(0x84);
  HDMI_WriteI2C_Byte(0x84,uVar4 | uVar7 + 0x14 >> 8);
  HDMI_WriteI2C_Byte(0x85,uVar7 + 0x14);
  return;
}

/* Mod_MipiTx_DPhyClkHsTrig_ForPtn @ 0xffffff8008bbbb30  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_MipiTx_DPhyClkHsTrig_ForPtn(void)

{
  u32 uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 & 0xffffffdf);
  Ocm_Timer0_Delay1ms(5);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 | 0x20);
  Ocm_Timer0_Delay1ms(1);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 & 0xffffffdf);
  return;
}

/* Mod_MipiTx_DPhySkewCali_ForPtn @ 0xffffff8008bbbba8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_MipiTx_DPhySkewCali_ForPtn(void)

{
  u32 uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 | 0xf);
  HDMI_WriteI2C_Byte(0xac,0xff);
  HDMI_WriteI2C_Byte(0xad,0xf0);
  HDMI_WriteI2C_Byte(0xae,0x20);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 & 0xffffffef);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 | 0x10);
  Ocm_Timer0_Delay1ms(5);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 & 0xffffffef);
  HDMI_WriteI2C_Byte(0xae,0);
  return;
}

/* Mod_MipiTxDig_Set_ForPtn @ 0xffffff8008bbbc60  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Mod_MipiTxDig_Set_ForPtn(void)

{
  u32 uVar1;
  u32 uVar2;
  int iVar3;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  HDMI_WriteI2C_Byte(0xaa,0xaa);
  HDMI_WriteI2C_Byte(0xab,0x60);
  HDMI_WriteI2C_Byte(0xb6,0x10);
  HDMI_WriteI2C_Byte(0x82,0);
  HDMI_WriteI2C_Byte(0x83,0xfc);
  HDMI_WriteI2C_Byte(0x87,9);
  uVar1 = HDMI_ReadI2C_Byte(0x82);
  uVar2 = HDMI_ReadI2C_Byte(0x83);
  printk(KERN_ERR "readdly = 0x%02x%02x\n",(unsigned long)(uVar1 & 0xff),(unsigned long)(uVar2 & 0xff));
  HDMI_WriteI2C_Byte(0x86,0x1e);
  HDMI_WriteI2C_Byte(0x88,1);
  uVar1 = HDMI_ReadI2C_Byte(0x89);
  HDMI_WriteI2C_Byte(0x89,uVar1 | 0x20);
  if (ucTxLaneNum != 4) {
    uVar1 = HDMI_ReadI2C_Byte(0x89);
    HDMI_WriteI2C_Byte(0x89,ucTxLaneNum | uVar1);
  }
  iVar3 = printk(KERN_ERR "Mipi CSI Out\n");
  return iVar3;
}

/* Mod_MipiTxPattern_Out @ 0xffffff8008bbbd68  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Mod_MipiTxPattern_Out(void)

{
  u32 uVar1;
  int iVar2;
  
  printk(KERN_ERR "*************LT9211C MIPITX Pattern Config*************\n");
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0xe9,0x88);
  Mod_MipiTx_PtnTiming_Set(ptn_timing);
  Mod_DesscPll_ForPtn(ptn_timing);
  Mod_MipiTxpll_ForPtn(ptn_timing);
  Mod_MipiTxPhy_ForPtn();
  Mod_MipiTx_TimingSet_ForPtn(ptn_timing);
  Mod_MipiTx_PhyTimingParaSet_ForPtn();
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 & 0xffffffdf);
  Ocm_Timer0_Delay1ms(5);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 | 0x20);
  Ocm_Timer0_Delay1ms(1);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 & 0xffffffdf);
  Mod_MipiTx_DPhySkewCali_ForPtn();
  Mod_MipiTxDig_Set_ForPtn();
  Mod_VidChkDebug_ForPtn();
  iVar2 = printk(KERN_ERR "*************LT9211C MIPITX Vid Pattern Out************\n");
  return iVar2;
}

/* Mod_ChipTx_PtnOut @ 0xffffff8008bbbe48  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_ChipTx_PtnOut(void)

{
  Mod_MipiTxPattern_Out();
  return;
}

/* Mod_SystemTx_SetState @ 0xffffff8008bbc170  [decompiler-derived, cleaned; see method.tsv M-REC2] */
unsigned long Mod_SystemTx_SetState(unsigned long param_1)

{
  u32 uVar1;
  
  if ((u32)GV8(g_stChipTx, 0x2) != ((u32)param_1 & 0xff)) {
    GV8(g_stChipTx, 0x2) = (u8)param_1;
    g_stChipTx = 1;
    uVar1 = printk(KERN_ERR "TxState = 0x%02x\n",(unsigned long)((u32)param_1 & 0xff));
    param_1 = (unsigned long)uVar1;
  }
  return param_1;
}

/* Mod_SystemRx_SetState @ 0xffffff8008bbc1b0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
unsigned long Mod_SystemRx_SetState(unsigned long param_1)

{
  u32 uVar1;
  u32 uVar2;
  
  uVar2 = (u32)g_stmChipRx[4];
  if (uVar2 != ((u32)param_1 & 0xff)) {
    g_stmChipRx[4] = (u8)param_1;
    g_stmChipRx[0] = 1;
    uVar1 = printk(KERN_ERR "RxState = 0x%02x\n",(unsigned long)((u32)param_1 & 0xff));
    param_1 = (unsigned long)uVar1;
    if (g_stmChipRx[4] == 6) {
      param_1 = (*(code *)GV64(g_stmChipRx, 8))(1);
    }
    if (uVar2 == 6) {
      param_1 = (*(code *)GV64(g_stmChipRx, 8))(2);
    }
  }
  return param_1;
}

/* Mod_SystemRx_NotifyRegister @ 0xffffff8008bbc228  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_SystemRx_NotifyRegister(u64 param_1)

{
  GV64(g_stmChipRx, 8) = param_1;
  return;
}

/* Mod_SystemTx_PowerOnInit @ 0xffffff8008bbc238  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_SystemTx_PowerOnInit(void)

{
  memset(&g_stChipTx,0,3);
  GV(g_stChipTx, 0x2) = 1;
  return;
}

/* Mod_SystemRx_PowerOnInit @ 0xffffff8008bbc270  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_SystemRx_PowerOnInit(void)

{
  memset(g_stmChipRx,0,0x10);
  memset(g_stmVidChk,0,0x1c);
  memset(g_stmRxVidTiming,0,0x1c);
  g_stmChipRx[4] = 1;
  GV64(g_stmChipRx, 8) = Mod_System_RxNotifyHandle;
  return;
}

/* Mod_System_RxNotifyHandle @ 0xffffff8008bbc2e0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_System_RxNotifyHandle(int param_1)

{
  if (param_1 == 3) {
    g_b1CscTodo = 1;
  }
  else {
    if (param_1 == 2) {
      GV(g_stChipTx, 0x1) = 0;
      return;
    }
    if (param_1 == 1) {
      GV(g_stChipTx, 0x1) = 1;
      return;
    }
  }
  return;
}

/* Mod_TtlRx_DigSet @ 0xffffff8008bbc330  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_TtlRx_DigSet(void)

{
  Drv_TtlRxDdrMode_Set();
  Drv_TtlRxHalfBit_Set();
  Drv_TtlRxDig_Set();
  Drv_TtlRxMapping_Set();
  return;
}

/* Mod_TtlRx_StateHandler @ 0xffffff8008bbc350  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_TtlRx_StateHandler(void)

{
  u64 uVar1;
  
  uVar1 = 2;
  switch(g_stmChipRx[4]) {
  case 1:
    break;
  case 2:
    Ocm_Timer0_Delay1ms(100);
    Drv_TtlRx_PhyPowerOn();
    Drv_TtlRxClk_Sel();
    Drv_System_ActRx_Sel(2);
    uVar1 = 3;
    break;
  case 3:
    Drv_TtlRxDdrMode_Set();
    Drv_TtlRxHalfBit_Set();
    Drv_TtlRxDig_Set();
    Drv_TtlRxMapping_Set();
    uVar1 = 4;
    break;
  case 4:
    Drv_TtlRx_Pll_Set(2);
    if (g_mstLt9211cVideoTiming[0x22] == 1) {
      Drv_System_VidChkClk_Src_Sel(0);
      Drv_System_VidChk_Src_Sel(6);
      Drv_TtlRx_SelfTimingSet();
    }
    if (g_mstLt9211cVideoTiming[0x1f] != 0) {
      Drv_System_VidChk_Src_Sel(2);
      Drv_TtlRx_DeSyncModeSet();
    }
    uVar1 = 5;
    break;
  case 5:
    Drv_System_VidChkClk_Src_Sel(1);
    Drv_System_VidChk_Src_Sel(2);
    Drv_TtlRx_ClkChkDebug();
    Drv_TtlRx_VidChkDebug();
    Drv_Csc_Set();
    (*(code *)GV64(g_stmChipRx, 8))(1);
    uVar1 = 6;
    break;
  default:
    goto LAB_ffffff8008bbc440;
  }
  Mod_SystemRx_SetState(uVar1);
LAB_ffffff8008bbc440:
  return;
}

/* Mod_TtlRx_Handler @ 0xffffff8008bbc450  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_TtlRx_Handler(void)

{
  Mod_TtlRx_StateHandler();
  return;
}

/* Mod_TtlTx_StateJudge @ 0xffffff8008bbc468  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_TtlTx_StateJudge(void)

{
  if (2 < GV8(g_stChipTx, 0x2) && GV8(g_stChipTx, 0x1) == 0x0) {
    Mod_SystemTx_SetState(2);
  }
  return;
}

/* Mod_TtlTx_StateHandler @ 0xffffff8008bbc4a0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_TtlTx_StateHandler(void)

{
  u64 uVar1;
  
  switch(GV(g_stChipTx, 0x2)) {
  case 1:
    uVar1 = 2;
    break;
  case 2:
    Drv_TTlTxPhy_Poweroff();
    if (g_stChipTx == 0x1) {
      g_stChipTx = 0x0;
    }
    if (GV8(g_stChipTx, 0x1) != 0x1) {
      return;
    }
    if ((g_mstLt9211cVideoTiming[0x1c] == 2) && (g_mstLt9211cVideoTiming[0x2d] == 0)) {
      Drv_DesscPll_ForTtlTx();
    }
    if (g_mstLt9211cVideoTiming[0x1c] == 8) {
      Drv_DesscPll_ForTtlTx();
    }
    Drv_TtlTxHalfBit_Set();
    Drv_TtlTxSyncInter_Set();
    Drv_TtlTxDdrMode_Set();
    Drv_TTlTxPhy_Poweron();
    uVar1 = 3;
    break;
  case 3:
    uVar1 = 4;
    break;
  case 4:
    Drv_VideChkAll_Get(g_stmVidChk);
    Drv_TtlTxDig_Set();
    Drv_TtlTxMapping_Set();
    Drv_TtlTxPhase_Set();
    uVar1 = 5;
    break;
  default:
    goto LAB_ffffff8008bbc578;
  }
  Mod_SystemTx_SetState(uVar1);
LAB_ffffff8008bbc578:
  return;
}

/* Mod_TtlTx_Handler @ 0xffffff8008bbc588  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Mod_TtlTx_Handler(void)

{
  if (2 < GV8(g_stChipTx, 0x2) && GV8(g_stChipTx, 0x1) == 0x0) {
    Mod_SystemTx_SetState(2);
  }
  Mod_TtlTx_StateHandler();
  return;
}

/* Drv_Csc_Set @ 0xffffff8008bbc5c0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
unsigned long Drv_Csc_Set(unsigned long param_1)

{
  u32 uVar1;
  u64 uVar2;
  u64 uVar3;
  u64 uVar4;
  char *fmt;
  
  if ((g_mstLt9211cVideoTiming[0x21] == 0) && (g_mstLt9211cVideoTiming[0x34] == 1)) {
    uVar2 = 0;
    uVar4 = 0x40;
    uVar3 = 0x10;
    fmt = KERN_ERR "Csc Set:    RGB to YUV422\n";
  }
  else if ((g_mstLt9211cVideoTiming[0x21] == 1) && (g_mstLt9211cVideoTiming[0x34] == 0)) {
    uVar3 = 0;
    uVar2 = 0x10;
    uVar4 = 4;
    fmt = KERN_ERR "Csc Set:    YUV422 to RGB\n";
  }
  else if ((g_mstLt9211cVideoTiming[0x21] == 1) && (g_mstLt9211cVideoTiming[0x34] == 7)) {
    uVar3 = 0;
    uVar2 = 0x10;
    uVar4 = 4;
    fmt = KERN_ERR "Csc Set:    YUV422 to YUV444\n";
  }
  else if ((g_mstLt9211cVideoTiming[0x21] == 7) && (g_mstLt9211cVideoTiming[0x34] == 0)) {
    uVar3 = 0;
    uVar4 = 0;
    uVar2 = 0x10;
    fmt = KERN_ERR "Csc Set:    YUV444 to RGB\n";
  }
  else {
    if (g_mstLt9211cVideoTiming[0x21] != 7) {
      return param_1;
    }
    if (g_mstLt9211cVideoTiming[0x34] != 1) {
      return param_1;
    }
    uVar3 = 0;
    uVar2 = 0;
    uVar4 = 0x40;
    fmt = KERN_ERR "Csc Set:    YUV444 to YUV422\n";
  }
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0x85,uVar3);
  HDMI_WriteI2C_Byte(0x86,uVar4);
  HDMI_WriteI2C_Byte(0x87,uVar2);
  uVar1 = printk(fmt);
  return (unsigned long)uVar1;
}

/* Drv_MipiTx_DcsPktWrite @ 0xffffff8008bbc6f0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiTx_DcsPktWrite(u32 param_1,u32 param_2,u8 *param_3)

{
  u32 uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  HDMI_WriteI2C_Byte(0xa0,0);
  if ((param_2 & 0xff) == 2) {
    if ((param_1 & 0xff) == 0x29) {
      HDMI_WriteI2C_Byte(0x9a,0xe1);
      HDMI_WriteI2C_Byte(0x99,8);
      HDMI_WriteI2C_Byte(0x98,0x29);
      HDMI_WriteI2C_Byte(0x98,2);
      param_1 = 0;
    }
    else {
      HDMI_WriteI2C_Byte(0x9a,0xc1);
      HDMI_WriteI2C_Byte(0x99,4);
    }
    HDMI_WriteI2C_Byte(0x98,param_1);
    HDMI_WriteI2C_Byte(0x98,*param_3);
    HDMI_WriteI2C_Byte(0x98,param_3[1]);
  }
  else {
    HDMI_WriteI2C_Byte(0x9a,0xe1);
    HDMI_WriteI2C_Byte(0x99,param_2 + 6);
    HDMI_WriteI2C_Byte(0x98,param_1);
    HDMI_WriteI2C_Byte(0x98,param_2);
    HDMI_WriteI2C_Byte(0x98,0);
    if ((param_2 & 0xff) != 0) {
      uVar1 = 0;
      do {
        HDMI_WriteI2C_Byte(0x98,*param_3);
        uVar1 = uVar1 + 1;
        param_3 = param_3 + 1;
      } while ((uVar1 & 0xff) != (param_2 & 0xff));
    }
  }
  Ocm_Timer0_Delay1ms(1);
  HDMI_WriteI2C_Byte(0xab,0);
  return;
}

/* Drv_MipiTx_DcsPktRead @ 0xffffff8008bbc850  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiTx_DcsPktRead(u32 param_1,u32 param_2,u8 *param_3)

{
  u32 uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  HDMI_WriteI2C_Byte(0xa0,0x10);
  if ((param_2 & 0xff) == 2) {
    HDMI_WriteI2C_Byte(0x9a,0xc2);
    HDMI_WriteI2C_Byte(0x99,4);
    HDMI_WriteI2C_Byte(0x98,param_1);
    HDMI_WriteI2C_Byte(0x98,*param_3);
    HDMI_WriteI2C_Byte(0x98,param_3[1]);
  }
  else {
    HDMI_WriteI2C_Byte(0x9a,0xe2);
    HDMI_WriteI2C_Byte(0x99,param_2 + 6);
    HDMI_WriteI2C_Byte(0x98,param_1);
    HDMI_WriteI2C_Byte(0x98,param_2);
    HDMI_WriteI2C_Byte(0x98,0);
    if ((param_2 & 0xff) != 0) {
      uVar1 = 0;
      do {
        HDMI_WriteI2C_Byte(0x98,*param_3);
        uVar1 = uVar1 + 1;
        param_3 = param_3 + 1;
      } while ((uVar1 & 0xff) != (param_2 & 0xff));
    }
  }
  Ocm_Timer0_Delay1ms(1);
  HDMI_WriteI2C_Byte(0xab,0);
  return;
}

/* Drv_MipiTx_PanelInit @ 0xffffff8008bbc968  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_MipiTx_PanelInit(void)

{
  int iVar1;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  HDMI_WriteI2C_Byte(0xa2,1);
  HDMI_WriteI2C_Byte(0xab,0);
  HDMI_WriteI2C_Byte(0xb6,0x10);
  HDMI_WriteI2C_Byte(0xa3,4);
  HDMI_WriteI2C_Byte(0x9a,0xc2);
  HDMI_WriteI2C_Byte(0x9b,0x46);
  HDMI_WriteI2C_Byte(0x9c,2);
  HDMI_WriteI2C_Byte(0x9d,0x50);
  HDMI_WriteI2C_Byte(0x9e,0x10);
  HDMI_WriteI2C_Byte(0x9f,0x50);
  Ocm_Timer0_Delay1ms(5);
  iVar1 = printk(KERN_ERR "Finish initial panel\n");
  return iVar1;
}

/* Drv_LvdsRx_PhySet @ 0xffffff8008bbca20  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_LvdsRx_PhySet(void)

{
  u32 uVar1;
  char *fmt;
  
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(1,0);
  Ocm_Timer0_Delay1ms(10);
  if (g_mstLt9211cVideoTiming[0x26] == 0 && g_mstLt9211cVideoTiming[0x24] == 0) {
    HDMI_WriteI2C_Byte(1,0xc4);
    HDMI_WriteI2C_Byte(2,0x22);
    HDMI_WriteI2C_Byte(3,0xcc);
    HDMI_WriteI2C_Byte(7,0x2a);
    HDMI_WriteI2C_Byte(9,0x23);
    HDMI_WriteI2C_Byte(0xe,0x22);
    fmt = KERN_ERR "LVDS Input PortA\n";
  }
  else if ((g_mstLt9211cVideoTiming[0x24] == 1) && (g_mstLt9211cVideoTiming[0x26] == 0)) {
    HDMI_WriteI2C_Byte(1,0xec);
    HDMI_WriteI2C_Byte(2,0x62);
    HDMI_WriteI2C_Byte(3,0xcc);
    HDMI_WriteI2C_Byte(7,0x2a);
    HDMI_WriteI2C_Byte(9,0x2b);
    HDMI_WriteI2C_Byte(0xe,0x22);
    fmt = KERN_ERR "LVDS Input PortB\n";
  }
  else {
    HDMI_WriteI2C_Byte(1,0xcc);
    HDMI_WriteI2C_Byte(2,0x22);
    HDMI_WriteI2C_Byte(3,0xcc);
    HDMI_WriteI2C_Byte(7,0x2a);
    HDMI_WriteI2C_Byte(9,0x23);
    HDMI_WriteI2C_Byte(0xe,0x22);
    HDMI_WriteI2C_Byte(0x1a,0x15);
    fmt = KERN_ERR "LVDS Input PortA&B\n";
  }
  printk(fmt);
  if (g_mstLt9211cVideoTiming[0x26] == 1) {
    HDMI_WriteI2C_Byte(2,0x24);
    uVar1 = HDMI_ReadI2C_Byte(7);
    HDMI_WriteI2C_Byte(7,uVar1 & 0xfffffff7);
    uVar1 = HDMI_ReadI2C_Byte(9);
    HDMI_WriteI2C_Byte(9,uVar1 | 4);
    HDMI_WriteI2C_Byte(0x14,0x30);
    HDMI_WriteI2C_Byte(0x15,0xc);
    HDMI_WriteI2C_Byte(0x1a,0x45);
  }
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(8,0x7d);
  HDMI_WriteI2C_Byte(8,0x7f);
  return;
}

/* Drv_LvdsRx_ClkSel @ 0xffffff8008bbcc28  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_LvdsRx_ClkSel(void)

{
  u32 uVar1;
  u8 uVar2;
  
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0xe9,0x88);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0x80,0);
  uVar2 = 0;
  if (g_mstLt9211cVideoTiming[0x24] != 0) {
    if (g_mstLt9211cVideoTiming[0x24] != 1) goto LAB_ffffff8008bbcc88;
    uVar2 = 0x20;
  }
  HDMI_WriteI2C_Byte(0x81,uVar2);
LAB_ffffff8008bbcc88:
  if (g_mstLt9211cVideoTiming[0x2d] == 1) {
    uVar1 = HDMI_ReadI2C_Byte(0x81);
    HDMI_WriteI2C_Byte(0x81,uVar1 | 0x10);
  }
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0x32,3);
  return;
}

/* Drv_LvdsRx_DataPathSel @ 0xffffff8008bbccd0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_LvdsRx_DataPathSel(void)

{
  u32 uVar1;
  u8 bVar2;
  u32 uVar3;
  
  HDMI_WriteI2C_Byte(0xff,0xd8);
  bVar2 = g_mstLt9211cVideoTiming[0x2d];
  uVar3 = HDMI_ReadI2C_Byte(0x32);
  uVar1 = uVar3 | 1;
  if (bVar2 != 1) {
    uVar1 = uVar3 & 0xfffffffe;
  }
  HDMI_WriteI2C_Byte(0x32,uVar1);
  return;
}

/* Drv_LvdsRxPort_Set @ 0xffffff8008bbcd28  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_LvdsRxPort_Set(void)

{
  u32 uVar1;
  u8 bVar2;
  u32 uVar3;
  
  HDMI_WriteI2C_Byte(0xff,0xd8);
  bVar2 = g_mstLt9211cVideoTiming[0x24];
  uVar3 = HDMI_ReadI2C_Byte(0x10);
  uVar1 = uVar3 & 0x7f;
  if (bVar2 != 2) {
    uVar1 = uVar3 | 0xffffff80;
  }
  HDMI_WriteI2C_Byte(0x10,uVar1);
  return;
}

/* Drv_LvdsRxLaneNum_Set @ 0xffffff8008bbcd78  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_LvdsRxLaneNum_Set(void)

{
  u32 uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0x40,0);
  HDMI_WriteI2C_Byte(0x41,1);
  HDMI_WriteI2C_Byte(0x42,3);
  HDMI_WriteI2C_Byte(0x43,4);
  HDMI_WriteI2C_Byte(0x44,5);
  if (g_mstLt9211cVideoTiming[0x26] == 1) {
    HDMI_WriteI2C_Byte(0x45,1);
    HDMI_WriteI2C_Byte(0x46,2);
    HDMI_WriteI2C_Byte(0x47,3);
    HDMI_WriteI2C_Byte(0x48,4);
    uVar1 = 0x45;
  }
  else {
    if (g_mstLt9211cVideoTiming[0x26] != 0) {
      return;
    }
    HDMI_WriteI2C_Byte(0x45,0);
    HDMI_WriteI2C_Byte(0x46,1);
    HDMI_WriteI2C_Byte(0x47,3);
    HDMI_WriteI2C_Byte(0x48,4);
    HDMI_WriteI2C_Byte(0x49,0x45);
    if (g_mstLt9211cVideoTiming[0x24] != 1) {
      return;
    }
    uVar1 = HDMI_ReadI2C_Byte(0x44);
    HDMI_WriteI2C_Byte(0x44,uVar1 | 0x40);
    uVar1 = HDMI_ReadI2C_Byte(0x49);
    uVar1 = uVar1 & 0xffffffbf;
  }
  HDMI_WriteI2C_Byte(0x49,uVar1);
  return;
}

/* Drv_LvdsRxPort_Swap @ 0xffffff8008bbceb0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_LvdsRxPort_Swap(void)

{
  u32 uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x85);
  if (g_mstLt9211cVideoTiming[0x25] == 1) {
    uVar1 = HDMI_ReadI2C_Byte(0x44);
    HDMI_WriteI2C_Byte(0x44,uVar1 | 0x40);
    uVar1 = HDMI_ReadI2C_Byte(0x49);
    HDMI_WriteI2C_Byte(0x49,uVar1 & 0xffffffbf);
  }
  return;
}

/* Drv_LvdsRxVidFmt_Set @ 0xffffff8008bbcf18  [decompiler-derived, cleaned; see method.tsv M-REC2] */
unsigned long Drv_LvdsRxVidFmt_Set(void)

{
  u8 bVar1;
  u32 uVar2;
  u32 uVar3;
  char *pcVar4;
  char *unaff_x19;
  
  HDMI_WriteI2C_Byte(0xff,0xd8);
  if (g_mstLt9211cVideoTiming[0x2a] == 1) {
    uVar2 = HDMI_ReadI2C_Byte(0x11);
    uVar2 = uVar2 | 0x40;
    unaff_x19 = KERN_ERR "Data Format: JEIDA\n";
LAB_ffffff8008bbcf78:
    HDMI_WriteI2C_Byte(0x11,uVar2);
    printk(unaff_x19);
  }
  else if (g_mstLt9211cVideoTiming[0x2a] == 0) {
    uVar2 = HDMI_ReadI2C_Byte(0x11);
    uVar2 = uVar2 & 0xffffffbf;
    unaff_x19 = KERN_ERR "Data Format: VESA\n";
    goto LAB_ffffff8008bbcf78;
  }
  if (g_mstLt9211cVideoTiming[0x27] == 0) {
    uVar2 = HDMI_ReadI2C_Byte(0x1f);
    uVar2 = uVar2 | 0x20;
    unaff_x19 = KERN_ERR "Mode: de\n";
  }
  else {
    if (g_mstLt9211cVideoTiming[0x27] != 1) goto LAB_ffffff8008bbcfd4;
    uVar2 = HDMI_ReadI2C_Byte(0x1f);
    uVar2 = uVar2 & 0xffffffdf;
    unaff_x19 = KERN_ERR "Mode: sync\n";
  }
  HDMI_WriteI2C_Byte(0x1f,uVar2);
  printk(unaff_x19);
LAB_ffffff8008bbcfd4:
  if (g_mstLt9211cVideoTiming[0x2b] == 1) {
    HDMI_WriteI2C_Byte(0xff,0xd8);
    uVar2 = HDMI_ReadI2C_Byte(0x11);
    HDMI_WriteI2C_Byte(0x11,uVar2 | 0x40);
    unaff_x19 = (char *)0x5;
    HDMI_WriteI2C_Byte(0x2d,5);
    HDMI_WriteI2C_Byte(0x2e,5);
    printk(KERN_ERR "ColorSpace: YUV422\n");
    if (g_mstLt9211cVideoTiming[0x2c] == 1) {
      uVar2 = HDMI_ReadI2C_Byte(0x16);
      HDMI_WriteI2C_Byte(0x16,uVar2 & 0x1f);
      printk(KERN_ERR "ColorDepth: 8Bit\n");
      bVar1 = g_mstLt9211cVideoTiming[0x26];
      uVar2 = HDMI_ReadI2C_Byte(0x16);
      if (bVar1 == 1) {
        HDMI_WriteI2C_Byte(0x16,uVar2 & 0x1f);
        pcVar4 = KERN_ERR "LaneNum: 5Lane\n";
      }
      else {
        HDMI_WriteI2C_Byte(0x16,uVar2 | 0xffffffa0);
        pcVar4 = KERN_ERR "LaneNum: 4Lane\n";
      }
      printk(pcVar4);
      unaff_x19 = (char *)0x6;
    }
  }
  else if (g_mstLt9211cVideoTiming[0x2b] == 0) {
    HDMI_WriteI2C_Byte(0xff,0xd8);
    printk(KERN_ERR "ColorSpace: RGB\n");
    if (g_mstLt9211cVideoTiming[0x2c] == 2) {
      uVar2 = HDMI_ReadI2C_Byte(0x16);
      HDMI_WriteI2C_Byte(0x16,uVar2 | 0xffffffc0);
      printk(KERN_ERR "ColorDepth: 10Bit\n");
      unaff_x19 = (char *)0x4;
    }
    else if (g_mstLt9211cVideoTiming[0x2c] == 1) {
      uVar2 = HDMI_ReadI2C_Byte(0x16);
      HDMI_WriteI2C_Byte(0x16,uVar2 | 0xffffff80);
      printk(KERN_ERR "ColorDepth: 8Bit\n");
      unaff_x19 = (char *)0x3;
    }
    else if (g_mstLt9211cVideoTiming[0x2c] == 0) {
      uVar2 = HDMI_ReadI2C_Byte(0x11);
      HDMI_WriteI2C_Byte(0x11,uVar2 | 0x40);
      uVar2 = HDMI_ReadI2C_Byte(0x16);
      HDMI_WriteI2C_Byte(0x16,uVar2 | 0xffffff80);
      printk(KERN_ERR "ColorDepth: 6Bit\n");
      unaff_x19 = (char *)0x0;
    }
  }
  if (g_mstLt9211cVideoTiming[0x29] == 1) {
    HDMI_WriteI2C_Byte(0xff,0xd8);
    uVar2 = HDMI_ReadI2C_Byte(0x11);
    HDMI_WriteI2C_Byte(0x11,uVar2 & 0xffffffbf);
    uVar2 = HDMI_ReadI2C_Byte(0x16);
    HDMI_WriteI2C_Byte(0x16,uVar2 | 0xffffffa0);
    uVar2 = HDMI_ReadI2C_Byte(0x34);
    HDMI_WriteI2C_Byte(0x34,uVar2 & 0xfffffffb);
    uVar2 = HDMI_ReadI2C_Byte(0x1f);
    HDMI_WriteI2C_Byte(0x1f,uVar2 | 0x20);
    printk(KERN_ERR "Lvds Sync Code Mode: Internal\n");
    bVar1 = g_mstLt9211cVideoTiming[0x28];
    uVar3 = HDMI_ReadI2C_Byte(0x1f);
    uVar2 = uVar3 | 0x40;
    if (bVar1 != 1) {
      uVar2 = uVar3 & 0xffffffbf;
    }
    pcVar4 = KERN_ERR "Lvds Video Format: Interlaced\n";
    if (bVar1 != 1) {
      pcVar4 = KERN_ERR "Lvds Video Format: Progressive\n";
    }
    HDMI_WriteI2C_Byte(0x1f,uVar2);
    printk(pcVar4);
    bVar1 = g_mstLt9211cVideoTiming[0x2e];
    uVar3 = HDMI_ReadI2C_Byte(0x34);
    uVar2 = uVar3 | 1;
    if (bVar1 != 1) {
      uVar2 = uVar3 & 0xfffffffe;
    }
    pcVar4 = KERN_ERR "Lvds Sync Code Send: respectively.\n";
    if (bVar1 != 1) {
      pcVar4 = KERN_ERR "Lvds Sync Code Send: Non-respectively.\n";
    }
    HDMI_WriteI2C_Byte(0x34,uVar2);
    printk(pcVar4);
  }
  return (unsigned long)unaff_x19 & 0xffffffff;
}

/* Drv_LvdsRx_SelfTimingSet @ 0xffffff8008bbd298  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_LvdsRx_SelfTimingSet(void)

{
  int iVar1;
  
  HDMI_WriteI2C_Byte(0xff,0xd8);
  HDMI_WriteI2C_Byte(0x20,g_stLvdsRxVidTiming[1]);
  HDMI_WriteI2C_Byte(0x21,g_stLvdsRxVidTiming[0]);
  HDMI_WriteI2C_Byte(0x22,g_stLvdsRxVidTiming[3]);
  HDMI_WriteI2C_Byte(0x23,g_stLvdsRxVidTiming[2]);
  HDMI_WriteI2C_Byte(0x24,g_stLvdsRxVidTiming[9]);
  HDMI_WriteI2C_Byte(0x25,g_stLvdsRxVidTiming[8]);
  HDMI_WriteI2C_Byte(0x26,g_stLvdsRxVidTiming[0xb]);
  HDMI_WriteI2C_Byte(0x27,g_stLvdsRxVidTiming[10]);
  HDMI_WriteI2C_Byte(0x28,g_stLvdsRxVidTiming[0xd]);
  HDMI_WriteI2C_Byte(0x29,g_stLvdsRxVidTiming[0xc]);
  printk(KERN_ERR "timing set:\n");
  printk(KERN_ERR "hfp, hs, hbp, hact, htotal = %d %d %d %d %d\n",(unsigned long)(u16)GV16(g_stLvdsRxVidTiming, 0),
         (unsigned long)(u16)GV16(g_stLvdsRxVidTiming, 2),(unsigned long)(u16)GV16(g_stLvdsRxVidTiming, 4),
         (unsigned long)(u16)GV16(g_stLvdsRxVidTiming, 6),(unsigned long)(u16)GV16(g_stLvdsRxVidTiming, 8));
  iVar1 = printk(KERN_ERR "vfp, vs, vbp, vact, vtotal = %d %d %d %d %d\n",(unsigned long)(u16)GV16(g_stLvdsRxVidTiming, 10),
                 (unsigned long)(u16)GV16(g_stLvdsRxVidTiming, 12),(unsigned long)(u16)GV16(g_stLvdsRxVidTiming, 14)
                 ,(unsigned long)(u16)GV16(g_stLvdsRxVidTiming, 16),
                 (unsigned long)(u16)GV16(g_stLvdsRxVidTiming, 18));
  return iVar1;
}

/* Drv_LvdsRxPll_Cali @ 0xffffff8008bbd388  [decompiler-derived, cleaned; see method.tsv M-REC2] */
u64 Drv_LvdsRxPll_Cali(void)

{
  int iVar1;
  u8 bVar2;
  u32 uVar3;
  u32 uVar4;
  u32 uVar5;
  u64 uVar6;
  u64 uVar7;
  
  bVar2 = g_mstLt9211cVideoTiming[0x2f];
  HDMI_WriteI2C_Byte(0xff,0x82);
  if (bVar2 == 0) {
    HDMI_WriteI2C_Byte(0x1e,0x47);
    HDMI_WriteI2C_Byte(0x20,0x32);
    uVar6 = 0x21;
    uVar7 = 100;
  }
  else {
    HDMI_WriteI2C_Byte(0x1e,0x46);
    HDMI_WriteI2C_Byte(0x20,3);
    HDMI_WriteI2C_Byte(0x21,100);
    uVar6 = 0x22;
    uVar7 = 0x70;
  }
  HDMI_WriteI2C_Byte(uVar6,uVar7);
  HDMI_WriteI2C_Byte(0x1d,0x2c);
  HDMI_WriteI2C_Byte(0xff,0x87);
  uVar3 = HDMI_ReadI2C_Byte(0x40);
  if ((~uVar3 & 6) == 0) {
LAB_ffffff8008bbd474:
    printk(KERN_ERR "RXPLL_FM_CLK_DET Stable\n");
  }
  else {
    HDMI_WriteI2C_Byte(0xff,0x87);
    uVar3 = HDMI_ReadI2C_Byte(0x40);
    if ((~uVar3 & 6) == 0) goto LAB_ffffff8008bbd474;
    HDMI_WriteI2C_Byte(0xff,0x87);
    uVar3 = HDMI_ReadI2C_Byte(0x40);
    if ((~uVar3 & 6) == 0) goto LAB_ffffff8008bbd474;
  }
  HDMI_WriteI2C_Byte(0xff,0x87);
  HDMI_WriteI2C_Byte(0x22,0xf1);
  Ocm_Timer0_Delay1ms(5);
  uVar3 = HDMI_ReadI2C_Byte(0x3d);
  uVar4 = HDMI_ReadI2C_Byte(0x3e);
  uVar5 = HDMI_ReadI2C_Byte(0x3f);
  uVar3 = (uVar4 & 0xff) << 8 | (uVar3 & 0xf) << 0x10 | uVar5 & 0xff;
  uVar4 = HDMI_ReadI2C_Byte(0x22);
  HDMI_WriteI2C_Byte(0x22,uVar4 & 0x7f);
  printk(KERN_ERR "RXPLL_FM_FREQ_IN_KHZ: %ld\n",(unsigned long)uVar3);
  HDMI_WriteI2C_Byte(0xff,0x82);
  uVar6 = 0x44;
  if ((g_mstLt9211cVideoTiming[0x2b] != 0 || g_mstLt9211cVideoTiming[0x26] == 2) &&
     (g_mstLt9211cVideoTiming[0x2b] != 1 || g_mstLt9211cVideoTiming[0x26] != 0)) {
    iVar1 = uVar3 * 7;
    if (iVar1 - 0x7a13U < 0x16e36) {
      uVar6 = 0x67;
      uVar7 = 0x27;
    }
    else if (iVar1 - 0x1e849U < 0x1e848) {
      uVar6 = 0x66;
      uVar7 = 0x17;
    }
    else if (iVar1 - 0x3d091U < 250000) {
      uVar6 = 0x65;
      uVar7 = 7;
    }
    else {
      if (999999 < iVar1 - 0x7a121U) goto LAB_ffffff8008bbd5f0;
      uVar6 = 100;
      uVar7 = 0x47;
    }
    HDMI_WriteI2C_Byte(0x1e,uVar7);
  }
  HDMI_WriteI2C_Byte(0x21,uVar6);
LAB_ffffff8008bbd5f0:
  if (g_mstLt9211cVideoTiming[0x2f] == 1) {
    uVar3 = HDMI_ReadI2C_Byte(0x1e);
    HDMI_WriteI2C_Byte(0x1e,uVar3 & 0xfffffffe);
  }
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(3,0x7f);
  Ocm_Timer0_Delay1ms(1);
  HDMI_WriteI2C_Byte(3,0xff);
  Ocm_Timer0_Delay1ms(10);
  HDMI_WriteI2C_Byte(0xff,0x87);
  uVar3 = HDMI_ReadI2C_Byte(0x31);
  if ((uVar3 >> 2 & 1) == 0) {
    HDMI_WriteI2C_Byte(0xff,0x81);
    HDMI_WriteI2C_Byte(3,0x7f);
    Ocm_Timer0_Delay1ms(1);
    HDMI_WriteI2C_Byte(3,0xff);
    Ocm_Timer0_Delay1ms(10);
    HDMI_WriteI2C_Byte(0xff,0x87);
    uVar3 = HDMI_ReadI2C_Byte(0x31);
    if ((uVar3 >> 2 & 1) == 0) {
      HDMI_WriteI2C_Byte(0xff,0x81);
      HDMI_WriteI2C_Byte(3,0x7f);
      Ocm_Timer0_Delay1ms(1);
      HDMI_WriteI2C_Byte(3,0xff);
      Ocm_Timer0_Delay1ms(10);
      HDMI_WriteI2C_Byte(0xff,0x87);
      uVar3 = HDMI_ReadI2C_Byte(0x31);
      if ((uVar3 >> 2 & 1) == 0) {
        return 0;
      }
    }
  }
  printk(KERN_ERR "Rx Pll Lock\n");
  return 1;
}

/* Drv_LvdsRx_VidChkDebug @ 0xffffff8008bbd720  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_LvdsRx_VidChkDebug(void)

{
  u8 bVar1;
  u32 uVar2;
  u32 uVar3;
  u32 uVar4;
  u32 uVar5;
  u32 uVar6;
  u32 uVar7;
  u32 uVar8;
  u32 uVar9;
  u32 uVar10;
  u32 uVar11;
  u32 uVar12;
  u32 uVar13;
  u32 uVar14;
  u32 uVar15;
  u32 uVar16;
  u32 uVar17;
  u32 uVar18;
  u32 uVar19;
  u32 uVar20;
  int iVar21;
  
  HDMI_WriteI2C_Byte(0xff,0xd8);
  bVar1 = g_mstLt9211cVideoTiming[0x24];
  uVar2 = HDMI_ReadI2C_Byte(0x2a);
  uVar3 = uVar2 | 0x40;
  if (bVar1 != 1) {
    uVar3 = uVar2 & 0xffffffbf;
  }
  HDMI_WriteI2C_Byte(0x2a,uVar3);
  Ocm_Timer0_Delay1ms(100);
  HDMI_WriteI2C_Byte(0xff,0x86);
  uVar3 = HDMI_ReadI2C_Byte(0x4f);
  uVar2 = HDMI_ReadI2C_Byte(0x52);
  uVar4 = HDMI_ReadI2C_Byte(0x53);
  uVar5 = HDMI_ReadI2C_Byte(0x50);
  uVar6 = HDMI_ReadI2C_Byte(0x51);
  uVar7 = HDMI_ReadI2C_Byte(0x57);
  uVar8 = HDMI_ReadI2C_Byte(0x5b);
  uVar9 = HDMI_ReadI2C_Byte(0x54);
  uVar10 = HDMI_ReadI2C_Byte(0x55);
  uVar11 = HDMI_ReadI2C_Byte(0x58);
  uVar12 = HDMI_ReadI2C_Byte(0x59);
  uVar13 = HDMI_ReadI2C_Byte(0x62);
  uVar14 = HDMI_ReadI2C_Byte(99);
  uVar15 = HDMI_ReadI2C_Byte(0x60);
  uVar16 = HDMI_ReadI2C_Byte(0x61);
  uVar17 = HDMI_ReadI2C_Byte(0x5e);
  uVar18 = HDMI_ReadI2C_Byte(0x5f);
  uVar19 = HDMI_ReadI2C_Byte(0x5c);
  uVar20 = HDMI_ReadI2C_Byte(0x5d);
  printk(KERN_ERR "sync_polarity = 0x%02x\n",(unsigned long)(uVar3 & 0xff));
  printk(KERN_ERR "hfp, hs, hbp, hact, htotal = %d %d %d %d %d\n",(unsigned long)(uVar12 & 0xff | (uVar11 & 0xff) << 8),
         (unsigned long)(uVar6 & 0xff | (uVar5 & 0xff) << 8),(unsigned long)(uVar10 & 0xff | (uVar9 & 0xff) << 8),
         (unsigned long)(uVar20 & 0xff | (uVar19 & 0xff) << 8),(unsigned long)(uVar16 & 0xff | (uVar15 & 0xff) << 8)
        );
  iVar21 = printk(KERN_ERR "vfp, vs, vbp, vact, vtotal = %d %d %d %d %d\n",(unsigned long)(uVar8 & 0xff),
                  (unsigned long)(uVar4 & 0xff | (uVar2 & 0xff) << 8),(unsigned long)(uVar7 & 0xff),
                  (unsigned long)(uVar18 & 0xff | (uVar17 & 0xff) << 8),
                  (unsigned long)(uVar14 & 0xff | (uVar13 & 0xff) << 8));
  return iVar21;
}

/* Drv_LvdsRx_DesscPll_Set @ 0xffffff8008bbd910  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_LvdsRx_DesscPll_Set(void)

{
  u32 uVar1;
  u32 uVar2;
  unsigned long uVar3;
  u64 uVar4;
  unsigned long uVar5;
  int iVar6;
  
  uVar3 = Drv_System_FmClk_Get(0x1a);
  uVar5 = uVar3 & 0xffffffff;
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x26,0x20);
  if ((u32)(uVar5 >> 5) < 0x55f) {
    iVar6 = 0x10;
    uVar4 = 7;
  }
  else if ((u32)(uVar5 >> 6) < 0x55f) {
    iVar6 = 8;
    uVar4 = 6;
  }
  else if ((u32)(uVar5 >> 7) < 0x55f) {
    iVar6 = 4;
    uVar4 = 5;
  }
  else {
    if (0x55e < (u32)(uVar5 >> 8)) {
      iVar6 = 0;
      goto LAB_ffffff8008bbd9a4;
    }
    iVar6 = 2;
    uVar4 = 4;
  }
  HDMI_WriteI2C_Byte(0x2f,uVar4);
LAB_ffffff8008bbd9a4:
  uVar1 = iVar6 * (int)uVar3;
  uVar2 = uVar1 / 0x19 + (uVar1 / 25000) * -1000;
  HDMI_WriteI2C_Byte(0xff,0xd0);
  HDMI_WriteI2C_Byte(0x2d,0x7f);
  HDMI_WriteI2C_Byte(0x31,0);
  HDMI_WriteI2C_Byte(0x26,uVar1 / 25000 | 0xffffff80);
  HDMI_WriteI2C_Byte(0x27,uVar2 >> 2);
  HDMI_WriteI2C_Byte(0x28,uVar2 * 0x40);
  HDMI_WriteI2C_Byte(0x29,0);
  HDMI_WriteI2C_Byte(0xff,0x81);
  uVar2 = HDMI_ReadI2C_Byte(3);
  HDMI_WriteI2C_Byte(3,uVar2 & 0xfffffffe);
  uVar2 = HDMI_ReadI2C_Byte(3);
  HDMI_WriteI2C_Byte(3,uVar2 | 1);
  Ocm_Timer0_Delay1ms(0x14);
  return;
}

/* Drv_LvdsRx_DesscDig_Set @ 0xffffff8008bbda88  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_LvdsRx_DesscDig_Set(void)

{
  HDMI_WriteI2C_Byte(0xff,0xd0);
  HDMI_WriteI2C_Byte(8,8);
  HDMI_WriteI2C_Byte(0x20,0xb);
  HDMI_WriteI2C_Byte(0xff,0xd9);
  HDMI_WriteI2C_Byte(0xc0,1);
  HDMI_WriteI2C_Byte(0xff,0xd8);
  HDMI_WriteI2C_Byte(0x32,5);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0x81,0x10);
  HDMI_WriteI2C_Byte(8,0x1f);
  HDMI_WriteI2C_Byte(0x80,1);
  return;
}

/* Drv_Lvds_TxSw_Rst @ 0xffffff8008bbdb28  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_Lvds_TxSw_Rst(void)

{
  int iVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(8,0x6f);
  Ocm_Timer0_Delay1ms(2);
  HDMI_WriteI2C_Byte(8,0x7f);
  iVar1 = printk(KERN_ERR "LVDS Tx Video Out\n");
  return iVar1;
}

/* Drv_LVDS_TxPhy_PowerOff @ 0xffffff8008bbdb70  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_LVDS_TxPhy_PowerOff(void)

{
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x36,0);
  HDMI_WriteI2C_Byte(0x37,0);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(8,0x6f);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(3,0xbf);
  return;
}

/* Drv_Lvds_TxPhy_Poweron @ 0xffffff8008bbdbe0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_Lvds_TxPhy_Poweron(void)

{
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x36,1);
  HDMI_WriteI2C_Byte(0x37,0x40);
  printk(KERN_ERR "LVDS Output PortA\n");
  HDMI_WriteI2C_Byte(0x36,3);
  HDMI_WriteI2C_Byte(0x38,0x14);
  HDMI_WriteI2C_Byte(0x39,0x31);
  HDMI_WriteI2C_Byte(0x3a,200);
  HDMI_WriteI2C_Byte(0x3b,0);
  HDMI_WriteI2C_Byte(0x3c,0xf);
  HDMI_WriteI2C_Byte(0x46,0x40);
  HDMI_WriteI2C_Byte(0x47,0x40);
  HDMI_WriteI2C_Byte(0x48,0x40);
  HDMI_WriteI2C_Byte(0x49,0x40);
  HDMI_WriteI2C_Byte(0x4a,0x40);
  HDMI_WriteI2C_Byte(0x4b,0x40);
  HDMI_WriteI2C_Byte(0x4c,0x40);
  HDMI_WriteI2C_Byte(0x4d,0x40);
  HDMI_WriteI2C_Byte(0x4e,0x40);
  HDMI_WriteI2C_Byte(0x4f,0x40);
  HDMI_WriteI2C_Byte(0x50,0x40);
  HDMI_WriteI2C_Byte(0x51,0x40);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(3,0xbf);
  HDMI_WriteI2C_Byte(3,0xff);
  return;
}

/* Drv_Lvds_TxPll_RefPixClk_Set @ 0xffffff8008bbdd28  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_Lvds_TxPll_RefPixClk_Set(void)

{
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x30,0);
  return;
}

/* Drv_Lvds_TxPll_Config @ 0xffffff8008bbdd50  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_Lvds_TxPll_Config(void)

{
  u32 uVar1;
  u32 uVar2;
  int iVar3;
  u32 uVar4;
  u32 uVar5;
  float fVar6;
  
  uVar1 = GV32(g_stmRxVidTiming, 20) * 7;
  HDMI_WriteI2C_Byte(0xff,0x85);
  uVar2 = HDMI_ReadI2C_Byte(0x6f);
  HDMI_WriteI2C_Byte(0x6f,uVar2 | 1);
  HDMI_WriteI2C_Byte(0xff,0x82);
  if ((u32)GV32(g_stmRxVidTiming, 20) >> 6 < 0x271) {
    uVar2 = 1;
    uVar4 = 0x28;
  }
  else if ((u32)GV32(g_stmRxVidTiming, 20) >> 7 < 0x271) {
    uVar2 = 2;
    uVar4 = 0x29;
  }
  else if ((u32)GV32(g_stmRxVidTiming, 20) < 160000) {
    uVar2 = 4;
    uVar4 = 0x2a;
  }
  else {
    uVar4 = 0x2b;
    if (319999 < (u32)GV32(g_stmRxVidTiming, 20)) {
      uVar4 = 0x2f;
    }
    uVar2 = 8;
    if (319999 < (u32)GV32(g_stmRxVidTiming, 20)) {
      uVar2 = 0x10;
    }
  }
  HDMI_WriteI2C_Byte(0x31,uVar4);
  HDMI_WriteI2C_Byte(0xff,0x82);
  if (uVar1 >> 0xb < 0x271) {
    if (uVar1 >> 10 < 0x271) {
      if (uVar1 >> 9 < 0x271) {
        uVar4 = 0x22;
        if (uVar1 >> 8 < 0x271) {
          uVar4 = 0x32;
        }
        uVar5 = 8;
        if (uVar1 >> 8 < 0x271) {
          uVar5 = 0x10;
        }
      }
      else {
        uVar5 = 4;
        uVar4 = 0x12;
      }
    }
    else {
      uVar4 = 2;
      uVar5 = 2;
    }
  }
  else {
    uVar5 = 1;
    uVar4 = 0x42;
  }
  HDMI_WriteI2C_Byte(0x32,uVar4);
  HDMI_WriteI2C_Byte(0xff,0x82);
  if ((u32)GV32(g_stmRxVidTiming, 20) < 0x249f1) {
    uVar1 = uVar5 >> 1;
    fVar6 = (float)uVar1;
    if (uVar1 < 2) {
      uVar4 = 0;
    }
    else if (uVar1 == 2) {
      uVar4 = 1;
    }
    else {
      uVar4 = 2;
      if (1 < (uVar1 - 3 & 0xff)) {
        uVar4 = 3;
      }
    }
  }
  else {
    fVar6 = 3.5;
    uVar4 = 4;
  }
  HDMI_WriteI2C_Byte(0x33,uVar4);
  uVar1 = uVar2 * uVar5 * 7;
  HDMI_WriteI2C_Byte(0x34,1);
  HDMI_WriteI2C_Byte(0x35,uVar1 >> 1);
  printk(KERN_ERR "ulPclk_Khz: %ld, ucPreDiv: %d, ucSericlkDiv: %d, ucPixClkDiv: %.1f, ucDivSet: %d\n",(double)fVar6,(unsigned long)(u32)GV32(g_stmRxVidTiming, 20),(unsigned long)uVar2,
         (unsigned long)uVar5,(unsigned long)(uVar1 >> 1 & 0xff));
  iVar3 = printk(KERN_ERR "temp is: 0x%02x\n",2);
  return iVar3;
}

/* Drv_Lvds_TxPll_Cali @ 0xffffff8008bbdf88  [decompiler-derived, cleaned; see method.tsv M-REC2] */
u32 Drv_Lvds_TxPll_Cali(void)

{
  char *fmt;
  u32 uVar1;
  unsigned long uVar2;
  int iVar3;
  
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0xc,0xfe);
  Ocm_Timer0_Delay1ms(1);
  HDMI_WriteI2C_Byte(0xc,0xff);
  iVar3 = 0;
  do {
    HDMI_WriteI2C_Byte(0xff,0x87);
    HDMI_WriteI2C_Byte(0xf,0);
    HDMI_WriteI2C_Byte(0xf,1);
    Ocm_Timer0_Delay1ms(0x14);
    if (iVar3 == 2) break;
    iVar3 = iVar3 + 1;
    uVar2 = HDMI_ReadI2C_Byte(0x39);
  } while ((uVar2 & 1) == 0);
  uVar1 = HDMI_ReadI2C_Byte(0x39);
  fmt = KERN_ERR "Tx Pll Unlocked\n";
  if ((uVar1 & 4) != 0) {
    fmt = KERN_ERR "Tx Pll Lock\n";
  }
  printk(fmt);
  return uVar1 >> 2 & 1;
}

/* Drv_Lvds_TxPort_Set @ 0xffffff8008bbe058  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_Lvds_TxPort_Set(void)

{
  u32 uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x85);
  uVar1 = HDMI_ReadI2C_Byte(0x6f);
  HDMI_WriteI2C_Byte(0x6f,uVar1 | 0xffffff80);
  return;
}

/* Drv_Lvds_TxVidFmt_Set @ 0xffffff8008bbe098  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_Lvds_TxVidFmt_Set(void)

{
  u32 uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x85);
  uVar1 = HDMI_ReadI2C_Byte(0x6e);
  HDMI_WriteI2C_Byte(0x6e,uVar1 & 0xfffffff7);
  uVar1 = HDMI_ReadI2C_Byte(0x6f);
  HDMI_WriteI2C_Byte(0x6f,uVar1 | 0x40);
  printk(KERN_ERR "Data Format: JEIDA\n");
  printk(KERN_ERR "ColorSpace: YUV422\n");
  HDMI_WriteI2C_Byte(0xff,0x85);
  printk(KERN_ERR "ColorDepth: 8Bit\n");
  uVar1 = HDMI_ReadI2C_Byte(0x6f);
  HDMI_WriteI2C_Byte(0x6f,uVar1 | 4);
  printk(KERN_ERR "LvdsLaneNum: 5Lane\n");
  uVar1 = HDMI_ReadI2C_Byte(0x6f);
  HDMI_WriteI2C_Byte(0x6f,uVar1 | 0x40);
  uVar1 = HDMI_ReadI2C_Byte(0x6f);
  HDMI_WriteI2C_Byte(0x6f,uVar1 | 0x28);
  HDMI_WriteI2C_Byte(0x68,0);
  return;
}

/* Drv_Lvds_TxLaneNum_Set @ 0xffffff8008bbe178  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_Lvds_TxLaneNum_Set(void)

{
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0x4a,1);
  HDMI_WriteI2C_Byte(0x4b,0);
  HDMI_WriteI2C_Byte(0x4c,0x10);
  HDMI_WriteI2C_Byte(0x4d,0x20);
  HDMI_WriteI2C_Byte(0x4e,0x50);
  HDMI_WriteI2C_Byte(0x4f,0x30);
  HDMI_WriteI2C_Byte(0x50,0x44);
  HDMI_WriteI2C_Byte(0x51,0);
  HDMI_WriteI2C_Byte(0x52,0x10);
  HDMI_WriteI2C_Byte(0x53,0x20);
  HDMI_WriteI2C_Byte(0x54,0x50);
  HDMI_WriteI2C_Byte(0x55,0x30);
  HDMI_WriteI2C_Byte(0x56,0x24);
  return;
}

/* Drv_Lvds_TxPort_Swap @ 0xffffff8008bbe240  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_Lvds_TxPort_Swap(void)

{
  u32 uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0x4a,1);
  uVar1 = HDMI_ReadI2C_Byte(0x50);
  HDMI_WriteI2C_Byte(0x50,uVar1 | 0x40);
  return;
}

/* Drv_Lvds_TxPort_Copy @ 0xffffff8008bbe288  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_Lvds_TxPort_Copy(void)

{
  u32 uVar1;
  int iVar2;
  
  HDMI_WriteI2C_Byte(0xff,0x82);
  uVar1 = HDMI_ReadI2C_Byte(0x36);
  HDMI_WriteI2C_Byte(0x36,uVar1 | 3);
  HDMI_WriteI2C_Byte(0xff,0x85);
  uVar1 = HDMI_ReadI2C_Byte(0x4a);
  HDMI_WriteI2C_Byte(0x4a,uVar1 & 0xffffffbf);
  uVar1 = HDMI_ReadI2C_Byte(0x50);
  HDMI_WriteI2C_Byte(0x50,uVar1 & 0xffffffbf);
  iVar2 = printk(KERN_ERR "Port A Copy\n");
  return iVar2;
}

/* Drv_MipiLsClk_Change @ 0xffffff8008bbe310  [decompiler-derived, cleaned; see method.tsv M-REC2] */
bool Drv_MipiLsClk_Change(void)

{
  u32 uVar1;
  
  uVar1 = Drv_System_FmClk_Get(0x1a);
  if (uVar1 == 0) {
    printk(KERN_ERR "MIPI Repeater Level shift Rx Clk Lost\n");
  }
  else if (ulMipiLsPixClk - 0x23U <= uVar1) {
    return ulMipiLsPixClk + 0x23U < uVar1;
  }
  return true;
}

/* Drv_MipiLs_ClkSel @ 0xffffff8008bbe368  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiLs_ClkSel(void)

{
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0xe9,0x88);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0x81,0x20);
  return;
}

/* Drv_MipiLsRxPhy_Set @ 0xffffff8008bbe3b8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiLsRxPhy_Set(void)

{
  printk(KERN_ERR "MIPI Repeater level shift Config\n");
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(1,0x11);
  HDMI_WriteI2C_Byte(1,0x99);
  HDMI_WriteI2C_Byte(2,0x51);
  HDMI_WriteI2C_Byte(3,0xcc);
  HDMI_WriteI2C_Byte(5,0x62);
  HDMI_WriteI2C_Byte(7,0x26);
  HDMI_WriteI2C_Byte(9,0x2b);
  HDMI_WriteI2C_Byte(0x13,0xc);
  HDMI_WriteI2C_Byte(0x14,3);
  HDMI_WriteI2C_Byte(0xd,0x12);
  HDMI_WriteI2C_Byte(0xc,0x44);
  HDMI_WriteI2C_Byte(0xf,0x28);
  return;
}

/* Drv_MipiLsRxDig_Set @ 0xffffff8008bbe470  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiLsRxDig_Set(void)

{
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0xc5,0);
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0x3f,9);
  HDMI_WriteI2C_Byte(0x56,0x40);
  HDMI_WriteI2C_Byte(0x40,4);
  HDMI_WriteI2C_Byte(0x41,3);
  HDMI_WriteI2C_Byte(0x42,2);
  HDMI_WriteI2C_Byte(0x43,1);
  HDMI_WriteI2C_Byte(0x44,0);
  HDMI_WriteI2C_Byte(0x45,4);
  HDMI_WriteI2C_Byte(0x46,3);
  HDMI_WriteI2C_Byte(0x47,2);
  HDMI_WriteI2C_Byte(0x48,1);
  HDMI_WriteI2C_Byte(0x49,0x40);
  HDMI_WriteI2C_Byte(0x44,0x40);
  HDMI_WriteI2C_Byte(0x49,0x40);
  return;
}

/* Drv_MipiLsTxPhy_Set @ 0xffffff8008bbe560  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiLsTxPhy_Set(void)

{
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x36,0xd7);
  HDMI_WriteI2C_Byte(0x37,0x33);
  HDMI_WriteI2C_Byte(0x56,0x83);
  HDMI_WriteI2C_Byte(0x57,0x83);
  HDMI_WriteI2C_Byte(0x58,0x83);
  HDMI_WriteI2C_Byte(0x59,0x83);
  HDMI_WriteI2C_Byte(0x5a,0x83);
  HDMI_WriteI2C_Byte(0x5b,0xc2);
  HDMI_WriteI2C_Byte(0x5c,0xc2);
  HDMI_WriteI2C_Byte(0x5d,0xc2);
  HDMI_WriteI2C_Byte(0x5e,0xc2);
  HDMI_WriteI2C_Byte(0x5f,0xc2);
  HDMI_WriteI2C_Byte(0x37,0x44);
  HDMI_WriteI2C_Byte(0x38,0x54);
  HDMI_WriteI2C_Byte(0x39,0x31);
  HDMI_WriteI2C_Byte(0x46,0x22);
  HDMI_WriteI2C_Byte(0x47,0x22);
  HDMI_WriteI2C_Byte(0x48,0x22);
  HDMI_WriteI2C_Byte(0x49,0x22);
  HDMI_WriteI2C_Byte(0x4a,0x22);
  HDMI_WriteI2C_Byte(0x4b,0x22);
  HDMI_WriteI2C_Byte(0x4c,0x22);
  HDMI_WriteI2C_Byte(0x4d,0x22);
  HDMI_WriteI2C_Byte(0x4e,0x22);
  HDMI_WriteI2C_Byte(0x4f,0x22);
  HDMI_WriteI2C_Byte(0x50,0x22);
  HDMI_WriteI2C_Byte(0x51,0x22);
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0x4d,0x50);
  HDMI_WriteI2C_Byte(0x52,0x50);
  HDMI_WriteI2C_Byte(0x7e,0x55);
  return;
}

/* Drv_MipiLsTx_PllSet @ 0xffffff8008bbe718  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_MipiLsTx_PllSet(void)

{
  u32 uVar1;
  u32 uVar2;
  u32 uVar3;
  int iVar4;
  u32 uVar5;
  u32 uVar6;
  u32 uVar7;
  
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x21,0x4a);
  HDMI_WriteI2C_Byte(0x30,0);
  uVar3 = Drv_System_FmClk_Get(0x1a);
  ulMipiLsPixClk = uVar3;
  printk(KERN_ERR "ulMipiLsPixClk: %ld, ulMipiTXPhyClk: %ld\n",(unsigned long)uVar3,(unsigned long)(uVar3 * 4));
  HDMI_WriteI2C_Byte(0xff,0x82);
  if (ulMipiLsPixClk >> 6 < 0x271) {
    uVar5 = 1;
    uVar6 = 0x28;
  }
  else if (ulMipiLsPixClk < 80000) {
    uVar5 = 2;
    uVar6 = 0x29;
  }
  else if (ulMipiLsPixClk < 160000) {
    uVar5 = 4;
    uVar6 = 0x2a;
  }
  else {
    uVar6 = 0x2b;
    if (319999 < ulMipiLsPixClk) {
      uVar6 = 0x2f;
    }
    uVar5 = 8;
    if (319999 < ulMipiLsPixClk) {
      uVar5 = 0x10;
    }
  }
  HDMI_WriteI2C_Byte(0x31,uVar6);
  HDMI_WriteI2C_Byte(0xff,0x82);
  if ((uVar3 & 0x3fffffff) >> 8 < 0x271) {
    if ((uVar3 & 0x3fffffff) >> 7 < 0x271) {
      if ((uVar3 & 0x3fffffff) >> 6 < 0x271) {
        uVar1 = (uVar3 & 0x3fffffff) >> 5;
        uVar6 = 0x22;
        if (uVar1 < 0x271) {
          uVar6 = 0x32;
        }
        uVar7 = 8;
        if (uVar1 < 0x271) {
          uVar7 = 0x10;
        }
      }
      else {
        uVar7 = 4;
        uVar6 = 0x12;
      }
    }
    else {
      uVar6 = 2;
      uVar7 = 2;
    }
  }
  else {
    uVar7 = 1;
    uVar6 = 0x42;
  }
  HDMI_WriteI2C_Byte(0x32,uVar6);
  uVar1 = 0;
  if (uVar5 != 0) {
    uVar1 = ulMipiLsPixClk / uVar5;
  }
  uVar2 = 0;
  if (uVar1 != 0) {
    uVar2 = (uVar7 * uVar3 * 4) / uVar1;
  }
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x34,1);
  HDMI_WriteI2C_Byte(0x35,uVar2);
  iVar4 = printk(KERN_ERR "ucPreDiv :0x%02x, ucSericlkDiv :0x%02x, ucDivSet :0x%02x\n",(unsigned long)uVar5,(unsigned long)uVar7,(unsigned long)(uVar2 & 0xff));
  return iVar4;
}

/* Drv_MipiLsTx_PllCali @ 0xffffff8008bbe8e8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
bool Drv_MipiLsTx_PllCali(void)

{
  char *fmt;
  bool bVar1;
  u32 uVar2;
  int iVar3;
  
  iVar3 = 0;
  do {
    HDMI_WriteI2C_Byte(0xff,0x81);
    HDMI_WriteI2C_Byte(0xc,0x78);
    HDMI_WriteI2C_Byte(0xff,0x87);
    HDMI_WriteI2C_Byte(0xf,0);
    HDMI_WriteI2C_Byte(0xff,0x81);
    HDMI_WriteI2C_Byte(0xc,0xf9);
    HDMI_WriteI2C_Byte(0xff,0x87);
    HDMI_WriteI2C_Byte(0xf,1);
    Ocm_Timer0_Delay1ms(10);
    if (iVar3 == 2) break;
    iVar3 = iVar3 + 1;
    uVar2 = HDMI_ReadI2C_Byte(0x39);
  } while ((uVar2 & 7) != 5);
  uVar2 = HDMI_ReadI2C_Byte(0x39);
  bVar1 = (uVar2 & 7) == 5;
  fmt = KERN_ERR "Tx Pll Lock\n";
  if (!bVar1) {
    fmt = KERN_ERR "Tx Pll Unlocked\n";
  }
  printk(fmt);
  return bVar1;
}

/* Drv_MipiLsBta_Set @ 0xffffff8008bbe9e0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_MipiLsBta_Set(void)

{
  int iVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0xc6,0xd0);
  HDMI_WriteI2C_Byte(0xca,0x23);
  HDMI_WriteI2C_Byte(0xcd,0x1f);
  iVar1 = printk(KERN_ERR "MIPI Repeater Level Shift Output\n");
  return iVar1;
}

/* Drv_MipiLsClk_Check @ 0xffffff8008bbea30  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiLsClk_Check(void)

{
  unsigned long uVar1;
  
  Drv_System_FmClk_Get(0x18);
  uVar1 = Drv_System_FmClk_Get(8);
  printk(KERN_ERR "RX u8 Clk: %ld, Tx u8 Clk: %ld\n",uVar1 & 0xffffffff,uVar1 & 0xffffffff);
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}

/* Drv_MipiRptClk_Change @ 0xffffff8008bbea60  [decompiler-derived, cleaned; see method.tsv M-REC2] */
bool Drv_MipiRptClk_Change(void)

{
  u32 uVar1;
  
  uVar1 = Drv_System_FmClk_Get(0x1a);
  if (uVar1 == 0) {
    printk(KERN_ERR "MIPI Repeater Rx Clk Lost\n");
  }
  else if (ulMipiRptPixClk - 0x23U <= uVar1) {
    return ulMipiRptPixClk + 0x23U < uVar1;
  }
  return true;
}

/* Drv_MipiRpt_ClkSel @ 0xffffff8008bbeab8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiRpt_ClkSel(void)

{
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0xe9,0x88);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0x81,0);
  return;
}

/* Drv_MipiRptRxPhy_Set @ 0xffffff8008bbeb08  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiRptRxPhy_Set(void)

{
  printk(KERN_ERR "MIPI Repeater Config\n");
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(1,0x11);
  HDMI_WriteI2C_Byte(1,0x91);
  HDMI_WriteI2C_Byte(2,0x11);
  HDMI_WriteI2C_Byte(3,0xcc);
  HDMI_WriteI2C_Byte(5,0x62);
  HDMI_WriteI2C_Byte(9,0x23);
  HDMI_WriteI2C_Byte(0x13,0xc);
  HDMI_WriteI2C_Byte(0x13,0);
  HDMI_WriteI2C_Byte(0xd,0x12);
  HDMI_WriteI2C_Byte(0xc,0x44);
  HDMI_WriteI2C_Byte(0xf,0x28);
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(199,5);
  HDMI_WriteI2C_Byte(200,2);
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x53,0xee);
  return;
}

/* Drv_MipiRptRxDig_Set @ 0xffffff8008bbec10  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiRptRxDig_Set(void)

{
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0xc5,0);
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x56,0xaf);
  HDMI_WriteI2C_Byte(0x57,0xaf);
  HDMI_WriteI2C_Byte(0x59,0xaf);
  HDMI_WriteI2C_Byte(0x5a,0xaf);
  HDMI_WriteI2C_Byte(0x5b,0xaf);
  HDMI_WriteI2C_Byte(0x5c,0xaf);
  HDMI_WriteI2C_Byte(0x5e,0xaf);
  HDMI_WriteI2C_Byte(0x5f,0xaf);
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0x3f,9);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0xd,0x6f);
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0x56,0x40);
  HDMI_WriteI2C_Byte(0x40,4);
  HDMI_WriteI2C_Byte(0x41,3);
  HDMI_WriteI2C_Byte(0x42,2);
  HDMI_WriteI2C_Byte(0x43,1);
  HDMI_WriteI2C_Byte(0x44,0);
  HDMI_WriteI2C_Byte(0x45,4);
  HDMI_WriteI2C_Byte(0x46,3);
  HDMI_WriteI2C_Byte(0x47,2);
  HDMI_WriteI2C_Byte(0x48,1);
  HDMI_WriteI2C_Byte(0x49,0x40);
  return;
}

/* Drv_MipiRptTxPhy_Set @ 0xffffff8008bbed78  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiRptTxPhy_Set(void)

{
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x56,0);
  HDMI_WriteI2C_Byte(0x57,0);
  HDMI_WriteI2C_Byte(0x59,0);
  HDMI_WriteI2C_Byte(0x5a,0);
  HDMI_WriteI2C_Byte(0x5b,0);
  HDMI_WriteI2C_Byte(0x5c,0);
  HDMI_WriteI2C_Byte(0x5e,0);
  HDMI_WriteI2C_Byte(0x5f,0);
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x36,0xd5);
  HDMI_WriteI2C_Byte(0x37,0x33);
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x3a,0xca);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0xd,0x7f);
  return;
}

/* Drv_MipiRptTx_PllSet @ 0xffffff8008bbee58  [decompiler-derived, cleaned; see method.tsv M-REC2] */
u64 Drv_MipiRptTx_PllSet(void)

{
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x21,0x4a);
  HDMI_WriteI2C_Byte(0x30,0);
  HDMI_WriteI2C_Byte(0x31,0x69);
  HDMI_WriteI2C_Byte(0x32,0x12);
  HDMI_WriteI2C_Byte(0x34,1);
  HDMI_WriteI2C_Byte(0x35,0x20);
  return 1;
}

/* Drv_MipiRptTx_PllCali @ 0xffffff8008bbeec0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
bool Drv_MipiRptTx_PllCali(void)

{
  char *fmt;
  bool bVar1;
  u32 uVar2;
  int iVar3;
  
  iVar3 = 0;
  do {
    HDMI_WriteI2C_Byte(0xff,0x81);
    HDMI_WriteI2C_Byte(0xc,0x78);
    HDMI_WriteI2C_Byte(0xff,0x87);
    HDMI_WriteI2C_Byte(0xf,0);
    HDMI_WriteI2C_Byte(0xff,0x81);
    HDMI_WriteI2C_Byte(0xc,0xf9);
    HDMI_WriteI2C_Byte(0xff,0x87);
    HDMI_WriteI2C_Byte(0xf,1);
    Ocm_Timer0_Delay1ms(10);
    if (iVar3 == 2) break;
    iVar3 = iVar3 + 1;
    uVar2 = HDMI_ReadI2C_Byte(0x39);
  } while ((uVar2 & 7) != 5);
  uVar2 = HDMI_ReadI2C_Byte(0x39);
  bVar1 = (uVar2 & 7) == 5;
  fmt = KERN_ERR "Tx Pll Lock\n";
  if (!bVar1) {
    fmt = KERN_ERR "Tx Pll Unlocked\n";
  }
  printk(fmt);
  return bVar1;
}

/* Drv_MipiRptTx_SkewCali @ 0xffffff8008bbefb8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiRptTx_SkewCali(void)

{
  u32 uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x30,2);
  HDMI_WriteI2C_Byte(0x31,0x28);
  HDMI_WriteI2C_Byte(0x32,0x42);
  HDMI_WriteI2C_Byte(0x34,1);
  HDMI_WriteI2C_Byte(0x35,0x32);
  Drv_MipiRptTx_PllCali();
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x36,0xd7);
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0x4d,0x50);
  HDMI_WriteI2C_Byte(0x52,0x50);
  HDMI_WriteI2C_Byte(0x7e,0xaa);
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(200,8);
  HDMI_WriteI2C_Byte(0xff,0xd4);
  HDMI_WriteI2C_Byte(0xa4,0x10);
  HDMI_WriteI2C_Byte(0xa5,10);
  HDMI_WriteI2C_Byte(0xa6,0x14);
  HDMI_WriteI2C_Byte(0xa7,0x2a);
  HDMI_WriteI2C_Byte(0xa9,0x1a);
  HDMI_WriteI2C_Byte(0x8a,0x18);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 & 0xffffffdf);
  Ocm_Timer0_Delay1ms(5);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 | 0x20);
  Ocm_Timer0_Delay1ms(1);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 & 0xffffffdf);
  HDMI_WriteI2C_Byte(0xaa,0xaa);
  Ocm_Timer0_Delay1ms(5);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 | 0xf);
  HDMI_WriteI2C_Byte(0xac,0xff);
  HDMI_WriteI2C_Byte(0xad,0);
  HDMI_WriteI2C_Byte(0xae,0x20);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 & 0xffffffef);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 | 0x10);
  Ocm_Timer0_Delay1ms(5);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 & 0xffffffef);
  HDMI_WriteI2C_Byte(0xae,0);
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0x4d,0x20);
  HDMI_WriteI2C_Byte(0x52,0x20);
  return;
}

/* Drv_MipiRptBta_Set @ 0xffffff8008bbf218  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiRptBta_Set(void)

{
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0xc6,0xd0);
  HDMI_WriteI2C_Byte(0xca,0x21);
  HDMI_WriteI2C_Byte(0xcb,0x30);
  HDMI_WriteI2C_Byte(0xcd,0x1f);
  printk(KERN_ERR "MIPI Repeater Output\n");
  do {
                    /* WARNING: Do nothing block with infinite loop */
  } while( true );
}

/* Lt9211c_Drv_MipiRx_DesscPll_Setup @ 0xffffff8008bbf270  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Lt9211c_Drv_MipiRx_DesscPll_Setup(void)

{
  char cVar1;
  u32 uVar2;
  u32 uVar3;
  int iVar4;
  
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x26,0x20);
  HDMI_WriteI2C_Byte(0x27,0x40);
  printk(KERN_ERR "Mipi Rx PixClk: %ld\n",(unsigned long)(u32)GV32(g_stmRxVidTiming, 20));
  uVar2 = GV32(g_stmRxVidTiming, 20);
  if (((u32)GV32(g_stmRxVidTiming, 20) >> 8 < 0x55f) && ((u32)GV32(g_stmRxVidTiming, 20) >> 7 < 0x55f))
  {
    if ((u32)GV32(g_stmRxVidTiming, 20) >> 6 < 0x55f) {
      if ((u32)GV32(g_stmRxVidTiming, 20) >> 5 < 0x55f) {
        HDMI_WriteI2C_Byte(0x2f,7);
        if ((u32)uVar2 >> 4 < 0x55f) {
          HDMI_WriteI2C_Byte(0x2c,1);
        }
        iVar4 = 0x10;
      }
      else {
        HDMI_WriteI2C_Byte(0x2f,6);
        iVar4 = 8;
      }
    }
    else {
      HDMI_WriteI2C_Byte(0x2f,5);
      iVar4 = 4;
    }
  }
  else {
    HDMI_WriteI2C_Byte(0x2f,4);
    iVar4 = 2;
  }
  uVar3 = GV32(g_stmRxVidTiming, 20) * iVar4;
  cVar1 = (char)((uVar3 >> 3) / 0xc35);
  g_stMipiRxPcrPara[8] = cVar1 + 1;
  g_stMipiRxPcrPara[9] = cVar1 - 1;
  GV32(g_stMipiRxPcrPara, 4) = (uVar3 / 0x19 + (uVar3 / 25000) * -1000) * 0x4000;
  GV32(g_stMipiRxPcrPara, 0) = (uVar3 >> 3) / 0xc35;
  HDMI_WriteI2C_Byte(0xff,0xd0);
  HDMI_WriteI2C_Byte(8,0);
  HDMI_WriteI2C_Byte(0x26,g_stMipiRxPcrPara[0] | 0xffffff80);
  HDMI_WriteI2C_Byte(0x2d,g_stMipiRxPcrPara[8]);
  HDMI_WriteI2C_Byte(0x31,g_stMipiRxPcrPara[9]);
  HDMI_WriteI2C_Byte(0x27,GV16(g_stMipiRxPcrPara, 6));
  HDMI_WriteI2C_Byte(0x28,(u32)GV32(g_stMipiRxPcrPara, 4) >> 8);
  HDMI_WriteI2C_Byte(0x29,GV32(g_stMipiRxPcrPara, 4));
  uVar3 = HDMI_ReadI2C_Byte(0x26);
  HDMI_WriteI2C_Byte(0x26,uVar3 & 0x7f);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(3,0xfe);
  Ocm_Timer0_Delay1ms(1);
  HDMI_WriteI2C_Byte(3,0xff);
  return;
}

/* Lt9211c_Drv_MipiRx_PcrCalib @ 0xffffff8008bbf468  [decompiler-derived, cleaned; see method.tsv M-REC2] */
bool Lt9211c_Drv_MipiRx_PcrCalib(void)

{
  bool bVar1;
  u32 uVar2;
  int iVar3;
  
  HDMI_WriteI2C_Byte(0xff,0xd0);
  uVar2 = HDMI_ReadI2C_Byte(10);
  HDMI_WriteI2C_Byte(10,uVar2 & 0xf);
  HDMI_WriteI2C_Byte(0x1e,0x51);
  HDMI_WriteI2C_Byte(0x23,0x80);
  HDMI_WriteI2C_Byte(0x24,0x70);
  HDMI_WriteI2C_Byte(0x25,0x80);
  HDMI_WriteI2C_Byte(0x2a,0x10);
  HDMI_WriteI2C_Byte(0x21,0x4f);
  HDMI_WriteI2C_Byte(0x22,0xf0);
  HDMI_WriteI2C_Byte(0x38,4);
  HDMI_WriteI2C_Byte(0x39,8);
  HDMI_WriteI2C_Byte(0x3a,0x10);
  HDMI_WriteI2C_Byte(0x3b,0x20);
  HDMI_WriteI2C_Byte(0x3f,4);
  HDMI_WriteI2C_Byte(0x40,8);
  HDMI_WriteI2C_Byte(0x41,0x10);
  HDMI_WriteI2C_Byte(0x42,0x20);
  HDMI_WriteI2C_Byte(0x2b,0xa0);
  HDMI_WriteI2C_Byte(0xc,0x60);
  HDMI_WriteI2C_Byte(0x1b,0);
  HDMI_WriteI2C_Byte(0x1c,0x60);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(9,0xdb);
  HDMI_WriteI2C_Byte(9,0xdf);
  HDMI_WriteI2C_Byte(0xff,0xd0);
  HDMI_WriteI2C_Byte(8,0x80);
  HDMI_WriteI2C_Byte(8,0);
  Ocm_Timer0_Delay1ms(10);
  iVar3 = 0;
  do {
    Ocm_Timer0_Delay1ms(100);
    uVar2 = HDMI_ReadI2C_Byte(0x94);
    printk(KERN_ERR "PCR unstable M = 0x%02x\n",(unsigned long)(uVar2 & 0x7f));
    if (iVar3 == 9) break;
    iVar3 = iVar3 + 1;
    uVar2 = HDMI_ReadI2C_Byte(0x87);
  } while ((~uVar2 & 0x18) != 0);
  uVar2 = HDMI_ReadI2C_Byte(0x87);
  bVar1 = (~uVar2 & 0x18) != 0;
  if (bVar1) {
    printk(KERN_ERR "LT9211C pcr unstable\n");
  }
  return !bVar1;
}

/* Lt9211c_Drv_MipiRx_VideFmtUpdate @ 0xffffff8008bbf670  [decompiler-derived, cleaned; see method.tsv M-REC2] */
bool Lt9211c_Drv_MipiRx_VideFmtUpdate(void)

{
  u8 bVar1;
  u8 bVar2;
  
  bVar1 = g_stLt9211cMipiRxVidTiming_Get[6];
  HDMI_WriteI2C_Byte(0xff,0xd0);
  bVar2 = HDMI_ReadI2C_Byte(0x84);
  g_stLt9211cMipiRxVidTiming_Get[6] = bVar2 & 0xf;
  return bVar1 != (bVar2 & 0xf);
}

/* Lt9211c_Drv_MipiRx_VideTiming_Get @ 0xffffff8008bbf6b8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
u64 Lt9211c_Drv_MipiRx_VideTiming_Get(void)

{
  u32 uVar1;
  u8 bVar2;
  short sVar3;
  u16 uVar4;
  int iVar5;
  u32 uVar6;
  u32 uVar7;
  u64 uVar8;
  double dVar9;
  
  HDMI_WriteI2C_Byte(0xff,0xd0);
  g_stLt9211cMipiRxVidTiming_Get[9] = HDMI_ReadI2C_Byte(0x88);
  g_stLt9211cMipiRxVidTiming_Get[0xd] = HDMI_ReadI2C_Byte(0x89);
  g_stLt9211cMipiRxVidTiming_Get[10] = HDMI_ReadI2C_Byte(0x8a);
  g_stLt9211cMipiRxVidTiming_Get[0xe] = HDMI_ReadI2C_Byte(0x8b);
  g_stLt9211cMipiRxVidTiming_Get[0xb] = HDMI_ReadI2C_Byte(0x8c);
  g_stLt9211cMipiRxVidTiming_Get[0xf] = HDMI_ReadI2C_Byte(0x8d);
  g_stLt9211cMipiRxVidTiming_Get[0xc] = HDMI_ReadI2C_Byte(0x8e);
  g_stLt9211cMipiRxVidTiming_Get[0x10] = HDMI_ReadI2C_Byte(0x8f);
  printk(KERN_ERR "Sot Num = 0x%02x, 0x%02x, 0x%02x, 0x%02x\n",(unsigned long)g_stLt9211cMipiRxVidTiming_Get[9],
         (unsigned long)g_stLt9211cMipiRxVidTiming_Get[10],(unsigned long)g_stLt9211cMipiRxVidTiming_Get[0xb],
         (unsigned long)g_stLt9211cMipiRxVidTiming_Get[0xc]);
  printk(KERN_ERR "Sot Dta = 0x%02x, 0x%02x, 0x%02x, 0x%02x\n",(unsigned long)g_stLt9211cMipiRxVidTiming_Get[0xd],
         (unsigned long)g_stLt9211cMipiRxVidTiming_Get[0xe],(unsigned long)g_stLt9211cMipiRxVidTiming_Get[0xf],
         (unsigned long)g_stLt9211cMipiRxVidTiming_Get[0x10]);
  if (g_stLt9211cMipiRxVidTiming_Get[9] - 0x11 < 0x3f) {
    printk(KERN_ERR "Set Mipi Rx Settle: 0x%02x\n",(unsigned long)(g_stLt9211cMipiRxVidTiming_Get[9] - 5));
    HDMI_WriteI2C_Byte(0xff,0xd0);
    iVar5 = g_stLt9211cMipiRxVidTiming_Get[9] - 5;
  }
  else {
    printk(KERN_ERR "Set Mipi Rx Settle: 0x03\n");
    HDMI_WriteI2C_Byte(0xff,0xd0);
    iVar5 = 3;
  }
  HDMI_WriteI2C_Byte(2,iVar5);
  HDMI_WriteI2C_Byte(0xff,0xd0);
  sVar3 = HDMI_ReadI2C_Byte(0x85);
  uVar4 = HDMI_ReadI2C_Byte(0x86);
  GV16(g_stLt9211cMipiRxVidTiming_Get, 4) = uVar4 & 0xff | sVar3 << 8;
  bVar2 = HDMI_ReadI2C_Byte(0x84);
  g_stLt9211cMipiRxVidTiming_Get[6] = bVar2 & 0xf;
  g_stLt9211cMipiRxVidTiming_Get[7] = HDMI_ReadI2C_Byte(0x9c);
  iVar5 = HDMI_ReadI2C_Byte(0x82);
  uVar6 = HDMI_ReadI2C_Byte(0x83);
  uVar6 = uVar6 & 0xff;
  uVar1 = iVar5 << 8;
  uVar7 = uVar6 | uVar1;
  GV16(g_stLt9211cMipiRxVidTiming_Get, 0) = SUB42(uVar7,0);
  switch(g_stLt9211cMipiRxVidTiming_Get[6]) {
  case 1:
  case 0xe:
    dVar9 = 2.5;
    break;
  default:
    uVar7 = (uVar6 | uVar1 & 0xffff) / 3;
    goto LAB_ffffff8008bbf8c4;
  case 3:
  case 7:
    uVar7 = uVar7 >> 1 & 0x7fff;
    goto LAB_ffffff8008bbf8c4;
  case 4:
    dVar9 = 3.75;
    break;
  case 5:
    dVar9 = 4.5;
    break;
  case 8:
    dVar9 = 2.25;
    break;
  case 0xb:
    goto LAB_ffffff8008bbf8c4;
  case 0xc:
    dVar9 = 1.25;
    break;
  case 0xd:
    dVar9 = 1.5;
  }
  uVar7 = (u32)((double)(uVar6 | uVar1 & 0xffff) / dVar9);
LAB_ffffff8008bbf8c4:
  GV16(g_stLt9211cMipiRxVidTiming_Get, 2) = SUB42(uVar7,0);
  if (((uVar7 & 0xffff) < 400) || ((u16)GV16(g_stLt9211cMipiRxVidTiming_Get, 4) < 400)) {
    printk(KERN_ERR "RX No Video Get\n");
    uVar8 = 0;
  }
  else {
    printk(KERN_ERR "hact = %d\n",(unsigned long)(uVar7 & 0xffff));
    printk(KERN_ERR "vact = %d\n",(unsigned long)(u16)GV16(g_stLt9211cMipiRxVidTiming_Get, 4));
    printk(KERN_ERR "fmt = 0x%02x\n",(unsigned long)g_stLt9211cMipiRxVidTiming_Get[6]);
    printk(KERN_ERR "pa_lpn = 0x%02x\n",(unsigned long)g_stLt9211cMipiRxVidTiming_Get[7]);
    uVar8 = 1;
  }
  return uVar8;
}

/* Lt9211c_Drv_MipiRx_VideTiming_Sel @ 0xffffff8008bbf948  [decompiler-derived, cleaned; see method.tsv M-REC2] */
u64 Lt9211c_Drv_MipiRx_VideTiming_Sel(unsigned long param_1)

{
  u8 bVar1;
  u16 uVar2;
  u16 uVar3;
  u16 uVar4;
  u16 uVar5;
  u32 uVar6;
  u8 *pbVar7;
  long lVar8;
  
  lVar8 = 0;
  pbVar7 = (u8 *)((u8 *)&g_stMipiRxResolution + 0xa);
  do {
    uVar4 = GV16(g_stLt9211cMipiRxVidTiming_Get, 4);
    uVar2 = GV16(g_stLt9211cMipiRxVidTiming_Get, 2);
    if ((GV16(g_stLt9211cMipiRxVidTiming_Get, 2) == *(short *)(pbVar7 + -4)) &&
       (GV16(g_stLt9211cMipiRxVidTiming_Get, 4) == *(short *)(pbVar7 + 6))) {
      g_stLt9211cMipiRxVidTiming_Get[8] = Drv_VideChk_FrmRt_Get(param_1);
      uVar6 = printk(KERN_ERR "FrameRate = %d\n",(unsigned long)g_stLt9211cMipiRxVidTiming_Get[8]);
      uVar5 = GV16(g_stLt9211cMipiRxVidTiming_Get, 4);
      uVar3 = GV16(g_stLt9211cMipiRxVidTiming_Get, 2);
      param_1 = (unsigned long)uVar6;
      bVar1 = pbVar7[10];
      if (((int)(bVar1 - 3) < (int)(u32)g_stLt9211cMipiRxVidTiming_Get[8]) &&
         ((u32)g_stLt9211cMipiRxVidTiming_Get[8] < bVar1 + 3)) {
        GV16(g_stmRxVidTiming, 18) = *(u16 *)(pbVar7 + 8);
        GV16(g_stmRxVidTiming, 12) = *(u16 *)(pbVar7 + 2);
        GV16(g_stmRxVidTiming, 10) = *(u16 *)pbVar7;
        GV16(g_stmRxVidTiming, 8) = *(u16 *)(pbVar7 + -2);
        GV16(g_stmRxVidTiming, 14) = *(u16 *)(pbVar7 + 4);
        GV16(g_stmRxVidTiming, 2) = *(u16 *)(pbVar7 + -8);
        GV16(g_stmRxVidTiming, 0) = *(u16 *)(pbVar7 + -10);
        GV16(g_stmRxVidTiming, 4) = *(u16 *)(pbVar7 + -6);
        g_stLt9211cMipiRxVidTiming_Get[4] = (u8)uVar4;
        g_stLt9211cMipiRxVidTiming_Get[5] = SUB21(uVar4,1);
        g_stmRxVidTiming[0x10] = g_stLt9211cMipiRxVidTiming_Get[4];
        g_stmRxVidTiming[0x11] = g_stLt9211cMipiRxVidTiming_Get[5];
        g_stLt9211cMipiRxVidTiming_Get[2] = (u8)uVar2;
        g_stLt9211cMipiRxVidTiming_Get[3] = SUB21(uVar2,1);
        g_stmRxVidTiming[6] = g_stLt9211cMipiRxVidTiming_Get[2];
        g_stmRxVidTiming[7] = g_stLt9211cMipiRxVidTiming_Get[3];
        GV32(g_stmRxVidTiming, 20) =
             ((u32)(u16)GV16(g_stmRxVidTiming, 18) * (u32)bVar1 *
             (u32)(u16)GV16(g_stmRxVidTiming, 8)) / 1000;
        GV16(g_stLt9211cMipiRxVidTiming_Get, 2) = uVar3;
        GV16(g_stLt9211cMipiRxVidTiming_Get, 4) = uVar5;
        Lt9211c_Drv_MipiRx_VideTiming_Set();
        printk(KERN_ERR "Video Timing Set %dx%d_%d\n",(unsigned long)(u16)GV16(g_stmRxVidTiming, 6),
               (unsigned long)(u16)GV16(g_stmRxVidTiming, 16),(unsigned long)g_stLt9211cMipiRxVidTiming_Get[8]);
        return 1;
      }
    }
    lVar8 = lVar8 + 1;
    pbVar7 = pbVar7 + 0x16;
    if (lVar8 == 0x17) {
      return 0;
    }
  } while( true );
}

/* Lt9211c_Drv_MipiRx_VideTiming_Set @ 0xffffff8008bbfa90  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Lt9211c_Drv_MipiRx_VideTiming_Set(void)

{
  HDMI_WriteI2C_Byte(0xff,0xd0);
  HDMI_WriteI2C_Byte(0xd,g_stmRxVidTiming[0x13]);
  HDMI_WriteI2C_Byte(0xe,g_stmRxVidTiming[0x12]);
  HDMI_WriteI2C_Byte(0xf,g_stmRxVidTiming[0x11]);
  HDMI_WriteI2C_Byte(0x10,g_stmRxVidTiming[0x10]);
  HDMI_WriteI2C_Byte(0x15,g_stmRxVidTiming[0xc]);
  HDMI_WriteI2C_Byte(0x17,g_stmRxVidTiming[0xb]);
  HDMI_WriteI2C_Byte(0x18,g_stmRxVidTiming[10]);
  HDMI_WriteI2C_Byte(0x11,g_stmRxVidTiming[9]);
  HDMI_WriteI2C_Byte(0x12,g_stmRxVidTiming[8]);
  HDMI_WriteI2C_Byte(0x13,g_stmRxVidTiming[7]);
  HDMI_WriteI2C_Byte(0x14,g_stmRxVidTiming[6]);
  HDMI_WriteI2C_Byte(0x4c,g_stmRxVidTiming[3]);
  HDMI_WriteI2C_Byte(0x16,g_stmRxVidTiming[2]);
  HDMI_WriteI2C_Byte(0x19,g_stmRxVidTiming[1]);
  HDMI_WriteI2C_Byte(0x1a,g_stmRxVidTiming[0]);
  return;
}

/* Lt9211c_Drv_MipiRx_VideFmt_Get @ 0xffffff8008bbfb70  [decompiler-derived, cleaned; see method.tsv M-REC2] */
unsigned long Lt9211c_Drv_MipiRx_VideFmt_Get(unsigned long param_1)

{
  unsigned long uVar1;
  
  uVar1 = 8;
  switch((u32)param_1 & 0xff) {
  case 1:
  case 7:
  case 9:
  case 0xb:
  case 0xc:
  case 0xd:
  case 0xe:
    break;
  case 2:
    uVar1 = 9;
    break;
  case 3:
    uVar1 = 6;
    break;
  case 4:
  case 5:
    uVar1 = param_1 & 0xffffffff;
    break;
  case 6:
    uVar1 = 10;
    break;
  case 8:
    uVar1 = 0;
    break;
  default:
    uVar1 = 3;
  }
  printk(KERN_ERR "MipiRx Input Format: %s\n",*(u64 *)(&g_szLt9211cStrRxFormat + (param_1 & 0xff) * 8))
  ;
  return uVar1;
}

/* Lt9211c_Drv_MipiRx_Input_Sel @ 0xffffff8008bbfc00  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Lt9211c_Drv_MipiRx_Input_Sel(void)

{
  int iVar1;
  
  HDMI_WriteI2C_Byte(0xff,0xd0);
  HDMI_WriteI2C_Byte(4,0);
  HDMI_WriteI2C_Byte(0x21,0x46);
  iVar1 = printk(KERN_ERR "Mipi DSI Input\n");
  return iVar1;
}

/* Lt9211c_Drv_MipiRx_Lane_Set @ 0xffffff8008bbfc40  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Lt9211c_Drv_MipiRx_Lane_Set(void)

{
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0x3f,8);
  HDMI_WriteI2C_Byte(0x40,4);
  HDMI_WriteI2C_Byte(0x41,3);
  HDMI_WriteI2C_Byte(0x42,2);
  HDMI_WriteI2C_Byte(0x43,1);
  HDMI_WriteI2C_Byte(0x45,4);
  HDMI_WriteI2C_Byte(0x46,3);
  HDMI_WriteI2C_Byte(0x47,2);
  HDMI_WriteI2C_Byte(0x48,1);
  HDMI_WriteI2C_Byte(0x44,0);
  HDMI_WriteI2C_Byte(0x49,0);
  return;
}

/* Lt9211c_Drv_MipiRx_Clk_Sel @ 0xffffff8008bbfce0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Lt9211c_Drv_MipiRx_Clk_Sel(void)

{
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0xe9,0x88);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0x80,0x51);
  HDMI_WriteI2C_Byte(0x81,0x10);
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0x32,3);
  return;
}

/* Lt9211c_Drv_MipiRx_VidChkDebug @ 0xffffff8008bbfd50  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Lt9211c_Drv_MipiRx_VidChkDebug(void)

{
  u32 uVar1;
  u32 uVar2;
  u32 uVar3;
  u32 uVar4;
  u32 uVar5;
  u32 uVar6;
  u32 uVar7;
  u32 uVar8;
  u32 uVar9;
  u32 uVar10;
  u32 uVar11;
  u32 uVar12;
  u32 uVar13;
  u32 uVar14;
  u32 uVar15;
  u32 uVar16;
  u32 uVar17;
  u32 uVar18;
  int iVar19;
  
  Ocm_Timer0_Delay1ms(100);
  HDMI_WriteI2C_Byte(0xff,0x86);
  uVar1 = HDMI_ReadI2C_Byte(0x52);
  uVar2 = HDMI_ReadI2C_Byte(0x53);
  uVar3 = HDMI_ReadI2C_Byte(0x50);
  uVar4 = HDMI_ReadI2C_Byte(0x51);
  uVar5 = HDMI_ReadI2C_Byte(0x57);
  uVar6 = HDMI_ReadI2C_Byte(0x5b);
  uVar7 = HDMI_ReadI2C_Byte(0x54);
  uVar8 = HDMI_ReadI2C_Byte(0x55);
  uVar9 = HDMI_ReadI2C_Byte(0x58);
  uVar10 = HDMI_ReadI2C_Byte(0x59);
  uVar11 = HDMI_ReadI2C_Byte(0x62);
  uVar12 = HDMI_ReadI2C_Byte(99);
  uVar13 = HDMI_ReadI2C_Byte(0x60);
  uVar14 = HDMI_ReadI2C_Byte(0x61);
  uVar15 = HDMI_ReadI2C_Byte(0x5e);
  uVar16 = HDMI_ReadI2C_Byte(0x5f);
  uVar17 = HDMI_ReadI2C_Byte(0x5c);
  uVar18 = HDMI_ReadI2C_Byte(0x5d);
  printk(KERN_ERR "mipi input hfp, hs, hbp, hact, htotal = %d %d %d %d %d\n",(unsigned long)(uVar10 & 0xff | (uVar9 & 0xff) << 8),
         (unsigned long)(uVar4 & 0xff | (uVar3 & 0xff) << 8),(unsigned long)(uVar8 & 0xff | (uVar7 & 0xff) << 8),
         (unsigned long)(uVar18 & 0xff | (uVar17 & 0xff) << 8),(unsigned long)(uVar14 & 0xff | (uVar13 & 0xff) << 8)
        );
  iVar19 = printk(KERN_ERR "mipi input vfp, vs, vbp, vact, vtotal = %d %d %d %d %d\n",(unsigned long)(uVar6 & 0xff),
                  (unsigned long)(uVar2 & 0xff | (uVar1 & 0xff) << 8),(unsigned long)(uVar5 & 0xff),
                  (unsigned long)(uVar16 & 0xff | (uVar15 & 0xff) << 8),
                  (unsigned long)(uVar12 & 0xff | (uVar11 & 0xff) << 8));
  return iVar19;
}

/* Lt9211c_Drv_MipiRx_Phy_PowerOn @ 0xffffff8008bbfed0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Lt9211c_Drv_MipiRx_Phy_PowerOn(void)

{
  u32 uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0xd0);
  uVar1 = HDMI_ReadI2C_Byte(0);
  HDMI_WriteI2C_Byte(0,uVar1);
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(1,0x11);
  HDMI_WriteI2C_Byte(0x18,0x48);
  HDMI_WriteI2C_Byte(1,0x91);
  HDMI_WriteI2C_Byte(2,0);
  HDMI_WriteI2C_Byte(3,0xee);
  HDMI_WriteI2C_Byte(9,0x21);
  HDMI_WriteI2C_Byte(4,0x44);
  HDMI_WriteI2C_Byte(5,0xc4);
  HDMI_WriteI2C_Byte(6,0x44);
  HDMI_WriteI2C_Byte(0x13,0xc);
  printk(KERN_ERR "MIPI Input PortA\n");
  HDMI_WriteI2C_Byte(0xff,0xd0);
  HDMI_WriteI2C_Byte(1,0);
  HDMI_WriteI2C_Byte(2,0xe);
  HDMI_WriteI2C_Byte(5,0);
  HDMI_WriteI2C_Byte(10,0x59);
  HDMI_WriteI2C_Byte(0xb,0x20);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(9,0xde);
  HDMI_WriteI2C_Byte(9,0xdf);
  return;
}

/* Drv_MipiTx_VideoSet @ 0xffffff8008bc0020  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_MipiTx_VideoSet(char param_1)

{
  u8 bVar1;
  u32 uVar2;
  int iVar3;
  char *fmt;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  bVar1 = g_mstLt9211cVideoTiming[0x30];
  if (param_1 == 0x1) {
    uVar2 = HDMI_ReadI2C_Byte(0x89);
    if (bVar1 == 0) {
      HDMI_WriteI2C_Byte(0x89,uVar2 | 0x10);
      fmt = KERN_ERR "Enable Mipi DSI Out\n";
    }
    else {
      HDMI_WriteI2C_Byte(0x89,uVar2 | 0x20);
      fmt = KERN_ERR "Enable Mipi CSI Out\n";
    }
  }
  else {
    uVar2 = HDMI_ReadI2C_Byte(0x89);
    HDMI_WriteI2C_Byte(0x89,uVar2 & 0xffffffcf);
    HDMI_WriteI2C_Byte(0xff,0x81);
    HDMI_WriteI2C_Byte(3,0xbf);
    fmt = KERN_ERR "Disable Mipi CSI Out\n";
  }
  iVar3 = printk(fmt);
  return iVar3;
}

/* Drv_MipiTx_GetMipiInClk @ 0xffffff8008bc00d8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiTx_GetMipiInClk(long param_1)

{
  u32 uVar1;
  unsigned long uVar2;
  
  if (g_mstLt9211cVideoTiming[0x1c] == 4) {
    uVar1 = Drv_System_FmClk_Get(0x14);
  }
  else {
    uVar1 = 0;
  }
  if ((g_mstLt9211cVideoTiming[0x1c] < 0xd) &&
     ((1 << (unsigned long)(g_mstLt9211cVideoTiming[0x1c] & 0x1f) & 0x1082U) != 0)) {
    uVar2 = Drv_System_FmClk_Get(0x10);
    uVar1 = (u32)(uVar2 >> 1) & 0x7fffffff;
  }
  if ((uVar1 != 0) && (*(u32 *)(param_1 + 0xc) != uVar1)) {
    *(u32 *)(param_1 + 0xc) = uVar1;
  }
  return;
}

/* Drv_MipiTx_DPhySet @ 0xffffff8008bc0160  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiTx_DPhySet(void)

{
  u32 uVar1;
  char *fmt;
  
  HDMI_WriteI2C_Byte(0xff,0x82);
  if (g_mstLt9211cVideoTiming[0x31] == 2) {
    uVar1 = HDMI_ReadI2C_Byte(0x36);
    HDMI_WriteI2C_Byte(0x36,uVar1 | 3);
    fmt = KERN_ERR "MIPI Output PortA & B\n";
  }
  else if (g_mstLt9211cVideoTiming[0x31] == 1) {
    uVar1 = HDMI_ReadI2C_Byte(0x36);
    HDMI_WriteI2C_Byte(0x36,uVar1 | 3);
    HDMI_WriteI2C_Byte(0x3c,0);
    fmt = KERN_ERR "MIPI Output PortB\n";
  }
  else {
    if (g_mstLt9211cVideoTiming[0x31] != 0) goto LAB_ffffff8008bc0210;
    uVar1 = HDMI_ReadI2C_Byte(0x36);
    HDMI_WriteI2C_Byte(0x36,uVar1 | 1);
    fmt = KERN_ERR "MIPI Output PortA\n";
  }
  printk(fmt);
LAB_ffffff8008bc0210:
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x53,0xee);
  if (449999 < GV32(g_stMipiTx, 8) - 0x100591) {
    HDMI_WriteI2C_Byte(0xff,0x82);
    HDMI_WriteI2C_Byte(0x37,0x11);
    HDMI_WriteI2C_Byte(0x39,0x32);
    HDMI_WriteI2C_Byte(0x3a,0xc6);
    HDMI_WriteI2C_Byte(0x3b,0x21);
    HDMI_WriteI2C_Byte(0x46,0x4c);
    HDMI_WriteI2C_Byte(0x47,0x4c);
    HDMI_WriteI2C_Byte(0x48,0x48);
    HDMI_WriteI2C_Byte(0x49,0x4c);
    HDMI_WriteI2C_Byte(0x4a,0x4c);
    HDMI_WriteI2C_Byte(0x4b,0x4c);
    HDMI_WriteI2C_Byte(0x4c,0x4c);
    HDMI_WriteI2C_Byte(0x4d,0x48);
    HDMI_WriteI2C_Byte(0x4e,0x4c);
    HDMI_WriteI2C_Byte(0x4f,0x4c);
  }
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(3,0xbf);
  HDMI_WriteI2C_Byte(3,0xff);
  return;
}

/* Drv_MipiTx_PllSet @ 0xffffff8008bc0340  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_MipiTx_PllSet(long param_1)

{
  u32 uVar1;
  u32 uVar2;
  int iVar3;
  unsigned long uVar4;
  u32 uVar5;
  
  uVar2 = *(u32 *)(param_1 + 8);
  if ((u32)GV32(g_stMipiTx, 8) < 0x16e361) {
    HDMI_WriteI2C_Byte(0xff,0x82);
    uVar1 = HDMI_ReadI2C_Byte(0x36);
    HDMI_WriteI2C_Byte(0x36,uVar1 & 0xffffffef);
  }
  else {
    uVar2 = uVar2 >> 1;
  }
  HDMI_WriteI2C_Byte(0xff,0x82);
  if (uVar2 >> 10 < 0x271) {
    if (uVar2 >> 9 < 0x271) {
      if (uVar2 >> 8 < 0x271) {
        uVar1 = HDMI_ReadI2C_Byte(0x32);
        if (uVar2 >> 7 < 0x271) {
          uVar1 = uVar1 & 0xffffff8f | 0x30;
          uVar5 = 0x10;
        }
        else {
          uVar1 = uVar1 & 0xffffff8f | 0x20;
          uVar5 = 8;
        }
      }
      else {
        uVar1 = HDMI_ReadI2C_Byte(0x32);
        uVar5 = 4;
        uVar1 = uVar1 & 0xffffff8f | 0x10;
      }
    }
    else {
      uVar1 = HDMI_ReadI2C_Byte(0x32);
      uVar5 = 2;
      uVar1 = uVar1 & 0xffffff8f;
    }
  }
  else {
    uVar1 = HDMI_ReadI2C_Byte(0x32);
    uVar5 = 1;
    uVar1 = uVar1 & 0xffffff8f | 0x40;
  }
  HDMI_WriteI2C_Byte(0x32,uVar1);
  printk(KERN_ERR "ulMipiDataRate:%ld, ulHalfPixClk:%ld, ulMpiTXPhyClk:%ld, ucBpp:%d, ucTxPortNum:0x%02x, ucTxLaneNum:0x%02x\n",(unsigned long)*(u32 *)(param_1 + 8),(unsigned long)*(u32 *)(param_1 + 0xc),
         (unsigned long)uVar2,(unsigned long)*(u8 *)(param_1 + 3),(unsigned long)*(u8 *)(param_1 + 4),
         (unsigned long)*(u8 *)(param_1 + 5));
  uVar4 = (unsigned long)(uVar5 * uVar2 >> 3);
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x30,2);
  HDMI_WriteI2C_Byte(0x31,0x28);
  uVar2 = HDMI_ReadI2C_Byte(0x32);
  HDMI_WriteI2C_Byte(0x32,uVar2 & 0xfffffff3);
  HDMI_WriteI2C_Byte(0x34,1);
  HDMI_WriteI2C_Byte(0x35,uVar4 / 0xc35);
  iVar3 = printk(KERN_ERR "ucSericlkDiv N1:0x%02x, ucDivSet M2:0x%02x\n",(unsigned long)uVar5,uVar4 / 0xc35 & 0xff);
  return iVar3;
}

/* Drv_MipiTx_PllCali @ 0xffffff8008bc04f8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
bool Drv_MipiTx_PllCali(void)

{
  char *fmt;
  bool bVar1;
  u32 uVar2;
  int iVar3;
  
  Ocm_Timer0_Delay1ms(10);
  iVar3 = 0;
  do {
    HDMI_WriteI2C_Byte(0xff,0x81);
    HDMI_WriteI2C_Byte(0xc,0x78);
    HDMI_WriteI2C_Byte(0xff,0x87);
    HDMI_WriteI2C_Byte(0xf,0);
    HDMI_WriteI2C_Byte(0xff,0x81);
    HDMI_WriteI2C_Byte(0xc,0xf9);
    HDMI_WriteI2C_Byte(0xff,0x87);
    HDMI_WriteI2C_Byte(0xf,1);
    Ocm_Timer0_Delay1ms(5);
    if (iVar3 == 2) break;
    iVar3 = iVar3 + 1;
    uVar2 = HDMI_ReadI2C_Byte(0x39);
  } while ((uVar2 & 7) != 5);
  uVar2 = HDMI_ReadI2C_Byte(0x39);
  bVar1 = (uVar2 & 7) == 5;
  fmt = KERN_ERR "Tx Pll Lock\n";
  if (!bVar1) {
    fmt = KERN_ERR "Tx Pll Unlocked\n";
  }
  printk(fmt);
  return bVar1;
}

/* Drv_MipiTx_PortDataEnable @ 0xffffff8008bc05f8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiTx_PortDataEnable(void)

{
  u32 uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x85);
  uVar1 = HDMI_ReadI2C_Byte(0x4b);
  HDMI_WriteI2C_Byte(0x4b,uVar1 | 2);
  uVar1 = HDMI_ReadI2C_Byte(0x4c);
  HDMI_WriteI2C_Byte(0x4c,uVar1 | 1);
  uVar1 = HDMI_ReadI2C_Byte(0x4d);
  HDMI_WriteI2C_Byte(0x4d,uVar1 | 1);
  uVar1 = HDMI_ReadI2C_Byte(0x4e);
  HDMI_WriteI2C_Byte(0x4e,uVar1 | 1);
  uVar1 = HDMI_ReadI2C_Byte(0x4f);
  HDMI_WriteI2C_Byte(0x4f,uVar1 | 1);
  uVar1 = HDMI_ReadI2C_Byte(0x51);
  HDMI_WriteI2C_Byte(0x51,uVar1 | 2);
  uVar1 = HDMI_ReadI2C_Byte(0x52);
  HDMI_WriteI2C_Byte(0x52,uVar1 | 1);
  uVar1 = HDMI_ReadI2C_Byte(0x53);
  HDMI_WriteI2C_Byte(0x53,uVar1 | 1);
  uVar1 = HDMI_ReadI2C_Byte(0x54);
  HDMI_WriteI2C_Byte(0x54,uVar1 | 1);
  uVar1 = HDMI_ReadI2C_Byte(0x55);
  HDMI_WriteI2C_Byte(0x55,uVar1 | 1);
  return;
}

/* Drv_MipiTx_PhyTimingParaSet @ 0xffffff8008bc0710  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_MipiTx_PhyTimingParaSet(char *param_1,u8 *param_2)

{
  u32 uVar1;
  unsigned long uVar2;
  char cVar3;
  int iVar4;
  unsigned long uVar5;
  u8 bVar6;
  int iVar7;
  
  uVar5 = Drv_System_FmClk_Get(9);
  uVar2 = uVar5 & 0xffffffff;
  printk(KERN_ERR "byteclk: %ldM\n",uVar2 / 1000);
  iVar4 = (int)(uVar2 / 1000);
  iVar7 = (int)(uVar2 / 1000);
  uVar1 = (iVar7 + iVar4 * 2) * 2;
  bVar6 = (u8)(uVar1 / 100);
  g_stMipiTxDPhy[1] = 2;
  cVar3 = (char)((u32)(iVar4 * 8 - iVar7) / 100);
  param_2[3] = bVar6 + 1;
  param_2[4] = bVar6;
  param_2[5] = cVar3 + 4;
  param_2[2] = cVar3 + 7;
  if (*param_1 == 0x0) {
    *param_2 = (u8)((unsigned long)uVar1 / 0x19);
    param_2[6] = (u8)((uVar5 & 0xffffffff) / 10000);
  }
  else {
    bVar6 = 5;
    if (*(u32 *)(param_1 + 8) < 0x1cfde1) {
      bVar6 = (u8)(uVar1 / 0x19);
    }
    *param_2 = bVar6;
    param_2[6] = g_stMipiTxDPhy[4] + g_stMipiTxDPhy[3] + g_stMipiTxDPhy[0] + g_stMipiTxDPhy[1];
  }
  HDMI_WriteI2C_Byte(0xff,0xd4);
  HDMI_WriteI2C_Byte(0x8a,param_2[6]);
  HDMI_WriteI2C_Byte(0xa4,param_2[3]);
  HDMI_WriteI2C_Byte(0xa5,param_2[4]);
  HDMI_WriteI2C_Byte(0xa6,param_2[5]);
  HDMI_WriteI2C_Byte(0xa7,*param_2);
  HDMI_WriteI2C_Byte(0xa9,param_2[2]);
  printk(KERN_ERR "ck_post (0xD4A9) = 0x%02x\n",(unsigned long)param_2[2]);
  printk(KERN_ERR "ck_zero (0xD4A7) = 0x%02x\n",(unsigned long)*param_2);
  printk(KERN_ERR "hs_lpx  (0xD4A4) = 0x%02x\n",(unsigned long)param_2[3]);
  printk(KERN_ERR "hs_prep (0xD4A5) = 0x%02x\n",(unsigned long)param_2[4]);
  printk(KERN_ERR "hs_trail(0xD4A6) = 0x%02x\n",(unsigned long)param_2[5]);
  iVar4 = printk(KERN_ERR "hs_rqst (0xD48A) = 0x%02x\n",(unsigned long)param_2[6]);
  return iVar4;
}

/* Drv_MipiTx_TimingSet @ 0xffffff8008bc08d8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiTx_TimingSet(long param_1)

{
  u32 uVar1;
  u32 uVar2;
  u16 uVar3;
  u32 uVar4;
  
  uVar1 = (u32)*(u16 *)(param_1 + 4) + (u32)*(u16 *)(param_1 + 2);
  uVar2 = (u32)*(u16 *)(param_1 + 0xe) + (u32)*(u16 *)(param_1 + 0xc);
  HDMI_WriteI2C_Byte(0xff,0xd4);
  HDMI_WriteI2C_Byte(0x7e,*(u8 *)(param_1 + 7));
  HDMI_WriteI2C_Byte(0x7f,*(u8 *)(param_1 + 6));
  HDMI_WriteI2C_Byte(0x7c,*(u8 *)(param_1 + 0x11));
  HDMI_WriteI2C_Byte(0x7d,*(u8 *)(param_1 + 0x10));
  uVar4 = HDMI_ReadI2C_Byte(0x84);
  HDMI_WriteI2C_Byte(0x84,uVar4 | uVar1 >> 8 & 0xfc);
  HDMI_WriteI2C_Byte(0x85,uVar1);
  HDMI_WriteI2C_Byte(0x80,uVar2 >> 8 & 0xff);
  HDMI_WriteI2C_Byte(0x81,uVar2);
  uVar3 = *(u16 *)(param_1 + 6);
  HDMI_WriteI2C_Byte(0x7a,uVar3 >> 10);
  HDMI_WriteI2C_Byte(0x7b,uVar3 >> 2);
  return;
}

/* Drv_MipiTx_InHSyncPol_Sel @ 0xffffff8008bc09b8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiTx_InHSyncPol_Sel(char param_1)

{
  u32 uVar1;
  u32 uVar2;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar2 = HDMI_ReadI2C_Byte(0x70);
  uVar1 = uVar2 | 2;
  if (param_1 != 0x0) {
    uVar1 = uVar2 & 0xfffffffd;
  }
  HDMI_WriteI2C_Byte(0x70,uVar1);
  return;
}

/* Drv_MipiTx_InVSyncPol_Sel @ 0xffffff8008bc0a00  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiTx_InVSyncPol_Sel(char param_1)

{
  u32 uVar1;
  u32 uVar2;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar2 = HDMI_ReadI2C_Byte(0x70);
  uVar1 = uVar2 | 1;
  if (param_1 != 0x0) {
    uVar1 = uVar2 & 0xfffffffe;
  }
  HDMI_WriteI2C_Byte(0x70,uVar1);
  return;
}

/* Drv_MipiTx_Hss_Set @ 0xffffff8008bc0a48  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiTx_Hss_Set(u32 param_1)

{
  u32 uVar1;
  
  if (0x3fe < (param_1 & 0xffff)) {
    param_1 = 0x3ff;
  }
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar1 = HDMI_ReadI2C_Byte(0x84);
  HDMI_WriteI2C_Byte(0x84,uVar1 | (param_1 & 0xff00) >> 8);
  HDMI_WriteI2C_Byte(0x85,param_1);
  return;
}

/* Drv_MipiTx_Hss_Get @ 0xffffff8008bc0ab0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
u32 Drv_MipiTx_Hss_Get(void)

{
  u32 uVar1;
  u32 uVar2;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar1 = HDMI_ReadI2C_Byte(0x84);
  uVar2 = HDMI_ReadI2C_Byte(0x85);
  return uVar2 & 0xff | (uVar1 & 3) << 8;
}

/* Drv_MipiTx_FSMHact_Get @ 0xffffff8008bc0af0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
u32 Drv_MipiTx_FSMHact_Get(void)

{
  u32 uVar1;
  u32 uVar2;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar1 = HDMI_ReadI2C_Byte(0xc1);
  uVar2 = HDMI_ReadI2C_Byte(0xc2);
  return uVar2 & 0xff | (uVar1 & 0x3f) << 8;
}

/* Drv_MipiTx_FifoDelay_Set @ 0xffffff8008bc0b30  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiTx_FifoDelay_Set(u32 param_1)

{
  HDMI_WriteI2C_Byte(0xff,0xd4);
  HDMI_WriteI2C_Byte(0x82,param_1 >> 8 & 0xff);
  HDMI_WriteI2C_Byte(0x83,param_1);
  return;
}

/* Drv_MipiTx_DPHYCSI8Lane_En @ 0xffffff8008bc0b70  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiTx_DPHYCSI8Lane_En(char param_1)

{
  u32 uVar1;
  u32 uVar2;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar2 = HDMI_ReadI2C_Byte(0xa0);
  uVar1 = uVar2 & 0xffffffbf;
  if (param_1 != 0x0) {
    uVar1 = uVar2 | 0x40;
  }
  HDMI_WriteI2C_Byte(0xa0,uVar1);
  return;
}

/* Drv_MipiTx_LaneSet @ 0xffffff8008bc0bc0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiTx_LaneSet(u32 param_1)

{
  u32 uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar1 = HDMI_ReadI2C_Byte(0x89);
  HDMI_WriteI2C_Byte(0x89,uVar1 & 0xfffffffc);
  if ((param_1 & 0xff) != 4) {
    uVar1 = HDMI_ReadI2C_Byte(0x89);
    HDMI_WriteI2C_Byte(0x89,uVar1 | param_1);
  }
  return;
}

/* Drv_MipiTx_PortCopy @ 0xffffff8008bc0c30  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiTx_PortCopy(void)

{
  u32 uVar1;
  
  if ((g_mstLt9211cVideoTiming[0x31] | 2) == 2) {
    HDMI_WriteI2C_Byte(0xff,0x85);
    uVar1 = HDMI_ReadI2C_Byte(0x4a);
    HDMI_WriteI2C_Byte(0x4a,uVar1 | 0x40);
    uVar1 = HDMI_ReadI2C_Byte(0x50);
    HDMI_WriteI2C_Byte(0x50,uVar1 | 0x40);
  }
  return;
}

/* Drv_MipiTx_PortSet @ 0xffffff8008bc0ca0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiTx_PortSet(u32 param_1)

{
  u32 uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar1 = HDMI_ReadI2C_Byte(0x87);
  HDMI_WriteI2C_Byte(0x87,uVar1 | param_1);
  return;
}

/* Drv_MipiTx_DPHYClkMode_Sel @ 0xffffff8008bc0ce0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiTx_DPHYClkMode_Sel(char param_1)

{
  u32 uVar1;
  u32 uVar2;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar2 = HDMI_ReadI2C_Byte(0x89);
  uVar1 = uVar2 & 0x7f;
  if (param_1 != 0x0) {
    uVar1 = uVar2 | 0xffffff80;
  }
  HDMI_WriteI2C_Byte(0x89,uVar1);
  return;
}

/* Drv_MipiTx_DPHYClkData_Set @ 0xffffff8008bc0d30  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiTx_DPHYClkData_Set(void)

{
  HDMI_WriteI2C_Byte(0xff,0xd4);
  HDMI_WriteI2C_Byte(0xaa,0xaa);
  return;
}

/* Drv_MipiTx_HalfWrClkSrc_Sel @ 0xffffff8008bc0d58  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiTx_HalfWrClkSrc_Sel(char param_1)

{
  u32 uVar1;
  u32 uVar2;
  
  HDMI_WriteI2C_Byte(0xff,0x82);
  uVar2 = HDMI_ReadI2C_Byte(0x36);
  uVar1 = uVar2 | 0xffffff80;
  if (param_1 != 0x0) {
    uVar1 = uVar2 & 0x7f;
  }
  HDMI_WriteI2C_Byte(0x36,uVar1);
  return;
}

/* Drv_MipiTx_DsiDataTypeSet @ 0xffffff8008bc0da8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiTx_DsiDataTypeSet(u8 param_1)

{
  u64 uVar1;
  u64 uVar2;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar2 = 0x1e;
  uVar1 = 0x10;
  switch(param_1) {
  case 0:
    break;
  case 1:
    uVar2 = 0x2e;
    uVar1 = 0x22;
    break;
  case 2:
    uVar1 = 0;
    uVar2 = 0xe;
    break;
  default:
    uVar2 = 0x3e;
    uVar1 = 0x21;
    break;
  case 4:
    uVar2 = 0xd;
    uVar1 = 0x41;
    break;
  case 6:
    uVar2 = 0x2c;
    uVar1 = 1;
    break;
  case 8:
    uVar2 = 0xc;
    uVar1 = 0x24;
    break;
  case 9:
    uVar2 = 0x1c;
    uVar1 = 0x23;
    break;
  case 10:
    uVar2 = 0x3d;
    uVar1 = 0x20;
    break;
  case 0xb:
    goto code_r0xffffff8008bc0e64;
  }
  HDMI_WriteI2C_Byte(0x88,uVar1);
  HDMI_WriteI2C_Byte(0x86,uVar2);
code_r0xffffff8008bc0e64:
  return;
}

/* Drv_MipiTx_CsiDataTypeSet @ 0xffffff8008bc0e70  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiTx_CsiDataTypeSet(u8 param_1)

{
  u64 uVar1;
  u64 uVar2;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar2 = 0x23;
  uVar1 = 0x11;
  switch(param_1) {
  case 0:
    break;
  default:
    goto LAB_ffffff8008bc0f14;
  case 2:
    uVar2 = 0x22;
    uVar1 = 2;
    break;
  case 3:
    uVar2 = 0x24;
    uVar1 = 0x25;
    break;
  case 6:
    uVar2 = 0x1e;
    uVar1 = 1;
    break;
  case 8:
    uVar2 = 0x1f;
    uVar1 = 0x31;
    break;
  case 10:
    uVar2 = 0x1a;
    uVar1 = 0x20;
    break;
  case 0xb:
    uVar2 = 0x19;
    uVar1 = 0x41;
  }
  HDMI_WriteI2C_Byte(0x88,uVar1);
  HDMI_WriteI2C_Byte(0x86,uVar2);
LAB_ffffff8008bc0f14:
  return;
}

/* Drv_MipiTx_CsiFrameCntSet @ 0xffffff8008bc0f20  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiTx_CsiFrameCntSet(void)

{
  if (g_mstLt9211cVideoTiming[0x33] == 0) {
    HDMI_WriteI2C_Byte(0xff,0xd4);
    HDMI_WriteI2C_Byte(0xb9,0x10);
    return;
  }
  return;
}

/* Drv_MipiTx_DcsAutoMode @ 0xffffff8008bc0f60  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiTx_DcsAutoMode(void)

{
  u32 uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 | 0x40);
  HDMI_WriteI2C_Byte(0xb6,0x10);
  return;
}

/* Drv_MipiTx_DPhySkewCali @ 0xffffff8008bc0fa8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiTx_DPhySkewCali(void)

{
  u32 uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 | 0xf);
  HDMI_WriteI2C_Byte(0xac,0x18);
  HDMI_WriteI2C_Byte(0xad,0);
  HDMI_WriteI2C_Byte(0xae,0x20);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 | 0x10);
  Ocm_Timer0_Delay1ms(10);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 & 0xffffffef);
  HDMI_WriteI2C_Byte(0xae,0);
  return;
}

/* Drv_MipiTx_DPhyClkHsTrig @ 0xffffff8008bc1048  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_MipiTx_DPhyClkHsTrig(void)

{
  u32 uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 & 0xffffffdf);
  Ocm_Timer0_Delay1ms(5);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 | 0x20);
  Ocm_Timer0_Delay1ms(1);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 & 0xffffffdf);
  return;
}

/* Drv_System_ActRx_Sel @ 0xffffff8008bc10c0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_System_ActRx_Sel(u8 param_1)

{
  u32 uVar1;
  u32 uVar2;
  
  HDMI_WriteI2C_Byte(0xff,0x85);
  uVar1 = HDMI_ReadI2C_Byte(0x30);
  HDMI_WriteI2C_Byte(0x30,uVar1 & 0xfffffff8);
  switch(param_1) {
  case 0:
    uVar2 = HDMI_ReadI2C_Byte(0x30);
    HDMI_WriteI2C_Byte(0x30,uVar2);
    uVar1 = HDMI_ReadI2C_Byte(0x30);
    uVar1 = uVar1 & 0xffffffcf;
    break;
  case 1:
    uVar1 = HDMI_ReadI2C_Byte(0x30);
    HDMI_WriteI2C_Byte(0x30,uVar1 | 1);
    uVar1 = HDMI_ReadI2C_Byte(0x30);
    uVar1 = uVar1 | 0x10;
    break;
  case 2:
    uVar1 = HDMI_ReadI2C_Byte(0x30);
    uVar1 = uVar1 | 2;
    break;
  case 3:
    uVar1 = HDMI_ReadI2C_Byte(0x30);
    uVar1 = uVar1 | 3;
    break;
  default:
    uVar1 = HDMI_ReadI2C_Byte(0x30);
  }
  HDMI_WriteI2C_Byte(0x30,uVar1);
  return;
}

/* Drv_System_TxSram_Sel @ 0xffffff8008bc11a0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_System_TxSram_Sel(char param_1)

{
  u32 uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x85);
  uVar1 = HDMI_ReadI2C_Byte(0x30);
  HDMI_WriteI2C_Byte(0x30,uVar1 & 0x3f);
  if (param_1 == 0x1) {
    uVar1 = HDMI_ReadI2C_Byte(0x30);
    uVar1 = uVar1 & 0xffffffbf;
  }
  else {
    if (param_1 != 0x0) {
      return;
    }
    uVar1 = HDMI_ReadI2C_Byte(0x30);
    uVar1 = uVar1 | 0x40;
  }
  HDMI_WriteI2C_Byte(0x30,uVar1);
  return;
}

/* Drv_System_GetPixelEncoding @ 0xffffff8008bc1210  [decompiler-derived, cleaned; see method.tsv M-REC2] */
u8 Drv_System_GetPixelEncoding(void)

{
  return g_stmChipRx[3];
}

/* Drv_System_VidChkClk_Src_Sel @ 0xffffff8008bc1220  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_System_VidChkClk_Src_Sel(u8 param_1)

{
  u32 uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x81);
  uVar1 = HDMI_ReadI2C_Byte(0x80);
  HDMI_WriteI2C_Byte(0x80,uVar1 & 0xfffffffc);
  switch(param_1) {
  case 0:
    uVar1 = HDMI_ReadI2C_Byte(0x80);
    break;
  case 1:
    uVar1 = HDMI_ReadI2C_Byte(0x80);
    uVar1 = uVar1 | 1;
    break;
  case 2:
    uVar1 = HDMI_ReadI2C_Byte(0x80);
    uVar1 = uVar1 | 2;
    break;
  case 3:
    uVar1 = HDMI_ReadI2C_Byte(0x80);
    uVar1 = uVar1 | 3;
    break;
  default:
    goto LAB_ffffff8008bc12bc;
  }
  HDMI_WriteI2C_Byte(0x80,uVar1);
LAB_ffffff8008bc12bc:
  return;
}

/* Drv_System_VidChk_Src_Sel @ 0xffffff8008bc12c8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_System_VidChk_Src_Sel(u32 param_1)

{
  u32 uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x86);
  uVar1 = HDMI_ReadI2C_Byte(0x80);
  HDMI_WriteI2C_Byte(0x3f,uVar1 & 0xfffffff8);
  switch(param_1 & 0xff) {
  case 4:
    HDMI_WriteI2C_Byte(0x3f,4);
  case 5:
    param_1 = 5;
  case 0:
  case 1:
  case 2:
  case 3:
  case 6:
    HDMI_WriteI2C_Byte(0x3f,param_1);
    return;
  default:
    return;
  }
}

/* Drv_VideChkAll_Get @ 0xffffff8008bc1348  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_VideChkAll_Get(u16 *param_1)

{
  u8 bVar1;
  short sVar2;
  u16 uVar3;
  int iVar4;
  char cVar5;
  
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0xb,0x7f);
  HDMI_WriteI2C_Byte(0xb,0xff);
  Ocm_Timer0_Delay1ms(0x1e);
  HDMI_WriteI2C_Byte(0xff,0x86);
  cVar5 = 0x0;
  do {
    Ocm_Timer0_Delay1ms(0x14);
    sVar2 = HDMI_ReadI2C_Byte(0x60);
    uVar3 = HDMI_ReadI2C_Byte(0x61);
    param_1[4] = uVar3 & 0xff | sVar2 << 8;
    sVar2 = HDMI_ReadI2C_Byte(0x5c);
    uVar3 = HDMI_ReadI2C_Byte(0x5d);
    param_1[3] = uVar3 & 0xff | sVar2 << 8;
    sVar2 = HDMI_ReadI2C_Byte(0x58);
    uVar3 = HDMI_ReadI2C_Byte(0x59);
    *param_1 = uVar3 & 0xff | sVar2 << 8;
    sVar2 = HDMI_ReadI2C_Byte(0x50);
    uVar3 = HDMI_ReadI2C_Byte(0x51);
    param_1[1] = uVar3 & 0xff | sVar2 << 8;
    sVar2 = HDMI_ReadI2C_Byte(0x54);
    uVar3 = HDMI_ReadI2C_Byte(0x55);
    param_1[2] = uVar3 & 0xff | sVar2 << 8;
    sVar2 = HDMI_ReadI2C_Byte(0x62);
    uVar3 = HDMI_ReadI2C_Byte(99);
    param_1[9] = uVar3 & 0xff | sVar2 << 8;
    sVar2 = HDMI_ReadI2C_Byte(0x5e);
    uVar3 = HDMI_ReadI2C_Byte(0x5f);
    param_1[8] = uVar3 & 0xff | sVar2 << 8;
    sVar2 = HDMI_ReadI2C_Byte(0x5a);
    uVar3 = HDMI_ReadI2C_Byte(0x5b);
    param_1[5] = uVar3 & 0xff | sVar2 << 8;
    sVar2 = HDMI_ReadI2C_Byte(0x52);
    uVar3 = HDMI_ReadI2C_Byte(0x53);
    param_1[6] = uVar3 & 0xff | sVar2 << 8;
    sVar2 = HDMI_ReadI2C_Byte(0x56);
    uVar3 = HDMI_ReadI2C_Byte(0x57);
    param_1[7] = uVar3 & 0xff | sVar2 << 8;
    bVar1 = HDMI_ReadI2C_Byte(0x4f);
    *(u8 *)((long)param_1 + 0x19) = bVar1 & 1;
    bVar1 = HDMI_ReadI2C_Byte(0x4f);
    *(u8 *)(param_1 + 0xd) = bVar1 & 2;
    printk(KERN_ERR "usHfp, usHs, usHbp, usHact, usHtotal = %d %d %d %d %d\n",(unsigned long)*param_1,(unsigned long)param_1[1],(unsigned long)param_1[2],
           (unsigned long)param_1[3],(unsigned long)param_1[4]);
    iVar4 = printk(KERN_ERR "usVfp, usVs, usVbp, usVact, usVtotal = %d %d %d %d %d\n",(unsigned long)param_1[5],(unsigned long)param_1[6],(unsigned long)param_1[7],
                   (unsigned long)param_1[8],(unsigned long)param_1[9]);
    if (cVar5 == 0x31) {
      if (param_1[3] != GV16(g_mstLt9211cVideoTiming, 6)) goto LAB_ffffff8008bc1594;
      break;
    }
    cVar5 = cVar5 + 0x1;
  } while ((param_1[3] != GV16(g_mstLt9211cVideoTiming, 6)) ||
          (param_1[8] != GV16(g_mstLt9211cVideoTiming, 16)));
  if (param_1[8] != GV16(g_mstLt9211cVideoTiming, 16)) {
LAB_ffffff8008bc1594:
    iVar4 = printk(KERN_ERR "TtlTx, Video Check Unlocked!!!\n");
  }
  return iVar4;
}

/* Drv_VideChk_FrmRt_Get @ 0xffffff8008bc15c0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_VideChk_FrmRt_Get(void)

{
  u32 uVar1;
  u32 uVar2;
  u32 uVar3;
  
  HDMI_WriteI2C_Byte(0xff,0x86);
  uVar1 = HDMI_ReadI2C_Byte(0x43);
  uVar2 = HDMI_ReadI2C_Byte(0x44);
  uVar3 = HDMI_ReadI2C_Byte(0x45);
  return (int)(2.5e+07 / (float)((uVar1 & 0xff) << 0x10 | (uVar2 & 0xff) << 8 | uVar3 & 0xff) + 0.5)
  ;
}

/* Drv_System_FmClk_Get @ 0xffffff8008bc1630  [decompiler-derived, cleaned; see method.tsv M-REC2] */
u32 Drv_System_FmClk_Get(u32 param_1)

{
  char *fmt;
  u32 uVar1;
  u32 uVar2;
  u32 uVar3;
  u32 uVar4;
  
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0x90,param_1);
  Ocm_Timer0_Delay1ms(5);
  uVar1 = HDMI_ReadI2C_Byte(0x98);
  fmt = KERN_ERR "System, FM CLOCK DET Stable\n";
  if (((uVar1 ^ 0xffffffff) & 0x60) != 0) {
    fmt = KERN_ERR "System, Frequency meter output clock status unStable\n";
  }
  printk(fmt);
  HDMI_WriteI2C_Byte(0x90,param_1 | 0xffffff80);
  uVar1 = HDMI_ReadI2C_Byte(0x98);
  uVar2 = HDMI_ReadI2C_Byte(0x99);
  uVar3 = HDMI_ReadI2C_Byte(0x9a);
  uVar4 = HDMI_ReadI2C_Byte(0x90);
  HDMI_WriteI2C_Byte(0x90,uVar4 & 0x7f);
  return (uVar2 & 0xff) << 8 | (uVar1 & 0xf) << 0x10 | uVar3 & 0xff;
}

/* Drv_TtlRx_PhyPowerOn @ 0xffffff8008bc16f8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_TtlRx_PhyPowerOn(void)

{
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(1,0x22);
  HDMI_WriteI2C_Byte(0x60,10);
  HDMI_WriteI2C_Byte(0x61,0x23);
  HDMI_WriteI2C_Byte(0x61,0x33);
  HDMI_WriteI2C_Byte(0x62,8);
  return;
}

/* Drv_TtlRxHalfBit_Set @ 0xffffff8008bc1760  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_TtlRxHalfBit_Set(void)

{
  TTLRX_HALF_BIT_MODE =
       g_mstLt9211cVideoTiming[0x23] < 0x10 &&
       (1 << (unsigned long)(g_mstLt9211cVideoTiming[0x23] & 0x1f) & 0xfc70U) != 0;
  return;
}

/* Drv_TtlRxDdrMode_Set @ 0xffffff8008bc17a0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_TtlRxDdrMode_Set(void)

{
  u32 uVar1;
  
  if (g_mstLt9211cVideoTiming[0x1d] < 3) {
    uVar1 = (u32)g_mstLt9211cVideoTiming[0x1d] << 3;
    TTLRX_DATARATE_MODE = (u8)(0x10100 >> (unsigned long)(uVar1 & 0x1f));
    TTLRX_HALF_CLOCK_MODE = (u8)(0x100 >> (unsigned long)(uVar1 & 0x1f));
    TTLRX_HALF_WIDTH_MODE = (u8)(0x10000 >> (unsigned long)(uVar1 & 0x1f));
  }
  return;
}

/* Drv_TtlRxDig_Set @ 0xffffff8008bc17f0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_TtlRxDig_Set(void)

{
  u8 bVar1;
  u32 uVar2;
  u32 uVar3;
  char *fmt;
  
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0xc1,0);
  HDMI_WriteI2C_Byte(0xc4,0);
  HDMI_WriteI2C_Byte(0xc5,0);
  HDMI_WriteI2C_Byte(0xc6,0);
  uVar3 = 0x37;
  if (g_mstLt9211cVideoTiming[0x19] != 1 || g_mstLt9211cVideoTiming[0x18] != 1) {
    uVar3 = 7;
  }
  HDMI_WriteI2C_Byte(199,uVar3);
  HDMI_WriteI2C_Byte(200,4);
  HDMI_WriteI2C_Byte(0xe8,0);
  if (g_mstLt9211cVideoTiming[0x22] == 1) {
    uVar2 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar2 | 0x28);
    printk(KERN_ERR "Sync Mode:    Embedded\n");
    bVar1 = g_mstLt9211cVideoTiming[0x20];
    uVar2 = HDMI_ReadI2C_Byte(200);
    if (bVar1 == 1) {
      HDMI_WriteI2C_Byte(200,uVar2 | 0xffffff80);
      uVar2 = HDMI_ReadI2C_Byte(200);
      uVar2 = uVar2 | 0x10;
      fmt = KERN_ERR "Video Format:    I Format\n";
    }
    else {
      uVar2 = uVar2 & 0x7f;
      fmt = KERN_ERR "Video Format:    P Format\n";
    }
    HDMI_WriteI2C_Byte(200,uVar2);
    printk(fmt);
    if (TTLRX_HALF_BIT_MODE == 0x1) {
      uVar2 = HDMI_ReadI2C_Byte(200);
      HDMI_WriteI2C_Byte(200,uVar2 | 0x40);
    }
  }
  if ((TTLRX_DATARATE_MODE == 0x1) && (TTLRX_HALF_WIDTH_MODE == 0x1)) {
    uVar2 = HDMI_ReadI2C_Byte(0xc1);
    HDMI_WriteI2C_Byte(0xc1,uVar2 | 0xffffff80);
    uVar2 = HDMI_ReadI2C_Byte(0xc0);
    HDMI_WriteI2C_Byte(0xc0,uVar2 | 8);
    printk(KERN_ERR "DDR Half Width Mode:    Enable\n");
    uVar2 = HDMI_ReadI2C_Byte(0xc1);
    HDMI_WriteI2C_Byte(0xc1,uVar2 & 0xffffffbf);
    printk(KERN_ERR "DDR Trans Mode:    Low 12Bit First\n");
    uVar2 = HDMI_ReadI2C_Byte(0xc1);
    HDMI_WriteI2C_Byte(0xc1,uVar2 | 0xd);
    printk(KERN_ERR "DDR Input Mode:    12Bit Mode\n");
  }
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0xd,0x7e);
  HDMI_WriteI2C_Byte(0xd,0x7f);
  return;
}

/* Drv_TtlRxMapping_Set @ 0xffffff8008bc1a00  [decompiler-derived, cleaned; see method.tsv M-REC2] */
unsigned long Drv_TtlRxMapping_Set(void)

{
  u32 uVar1;
  u32 uVar2;
  unsigned long uVar3;
  char *pcVar4;
  u8 bVar5;
  
  uVar3 = HDMI_WriteI2C_Byte(0xff,0x85);
  bVar5 = g_mstLt9211cVideoTiming[0x23];
  switch(g_mstLt9211cVideoTiming[0x23]) {
  case 0:
    HDMI_WriteI2C_Byte(0xc5,0x70);
    printk(KERN_ERR "TTLRx Input Mode:    RGB888\n");
    uVar2 = printk(KERN_ERR "TTL Rx FORMAT:    RGB_8Bit\n");
    g_stmChipRx[3] = 3;
    return (unsigned long)uVar2;
  case 1:
    HDMI_WriteI2C_Byte(0xc4,0);
    HDMI_WriteI2C_Byte(0xc5,0x60);
    printk(KERN_ERR "TTLRx Input Mode:    RBG666\n");
    printk(KERN_ERR "TTL Rx FORMAT:    RGB_6Bit\n");
    uVar2 = HDMI_ReadI2C_Byte(0xc4);
    uVar1 = HDMI_ReadI2C_Byte(0xc5);
    uVar2 = printk(KERN_ERR "TTL Rx read 0xc4=0x%02x, 0xc5=0x%02x \n",(unsigned long)(uVar2 & 0xff),(unsigned long)(uVar1 & 0xff));
    g_stmChipRx[3] = 0;
    return (unsigned long)uVar2;
  case 2:
    HDMI_WriteI2C_Byte(0xc4,0);
    HDMI_WriteI2C_Byte(0xc5,0x60);
    uVar2 = printk(KERN_ERR "TTLRx Input Mode:    RGB565\n");
    g_stmChipRx[3] = 0;
    return (unsigned long)uVar2;
  case 3:
    HDMI_WriteI2C_Byte(0xc5,0);
    uVar2 = printk(KERN_ERR "TTLRx Input Mode:    YCBCR444\n");
    g_stmChipRx[3] = 7;
    return (unsigned long)uVar2;
  case 4:
    pcVar4 = KERN_ERR "TTLRx Input Mode:    YCBCR422_8BIT\n";
    break;
  case 5:
    pcVar4 = KERN_ERR "TTLRx Input Mode:    YCBCR422_10BIT\n";
    goto code_r0xffffff8008bc1d94;
  case 6:
    pcVar4 = KERN_ERR "TTLRx Input Mode:    YCBCR422_12BIT\n";
    goto code_r0xffffff8008bc1dcc;
  case 7:
    HDMI_WriteI2C_Byte(0xc5,0);
    pcVar4 = KERN_ERR "TTLRx Input Mode:    YCBCR422_16BIT\n";
    break;
  case 8:
    HDMI_WriteI2C_Byte(0xc4,2);
    HDMI_WriteI2C_Byte(0xc5,0x40);
    pcVar4 = KERN_ERR "TTLRx Input Mode:    YCBCR422_20BIT\n";
    goto code_r0xffffff8008bc1d94;
  case 9:
    HDMI_WriteI2C_Byte(0xc4,1);
    HDMI_WriteI2C_Byte(0xc5,0x40);
    pcVar4 = KERN_ERR "TTLRx Input Mode:    YCBCR422_24BIT\n";
    goto code_r0xffffff8008bc1dcc;
  case 10:
    uVar2 = HDMI_ReadI2C_Byte(0xc9);
    HDMI_WriteI2C_Byte(0xc9,uVar2 | 6);
    HDMI_WriteI2C_Byte(0xc5,0);
    HDMI_WriteI2C_Byte(200,0x44);
    HDMI_WriteI2C_Byte(0xcb,0x20);
    pcVar4 = KERN_ERR "TTLRx Input Mode:    BT656_8BIT\n";
    break;
  case 0xb:
    uVar2 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar2 | 1);
    HDMI_WriteI2C_Byte(0xc6,1);
    pcVar4 = KERN_ERR "TTLRx Input Mode:    BT656_10BIT\n";
    goto code_r0xffffff8008bc1d94;
  case 0xc:
    uVar2 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar2 | 2);
    HDMI_WriteI2C_Byte(0xc6,8);
    pcVar4 = KERN_ERR "TTLRx Input Mode:    BT656_12BIT\n";
    goto code_r0xffffff8008bc1dcc;
  case 0xd:
    HDMI_WriteI2C_Byte(0xc5,0);
    pcVar4 = KERN_ERR "TTLRx Input Mode:    BT1120_8BIT\n";
    break;
  case 0xe:
    uVar2 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar2 | 1);
    HDMI_WriteI2C_Byte(0xc6,1);
    pcVar4 = KERN_ERR "TTLRx Input Mode:    BT1120_10BIT\n";
    goto code_r0xffffff8008bc1d94;
  case 0xf:
    uVar2 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar2 | 2);
    HDMI_WriteI2C_Byte(0xc6,8);
    pcVar4 = KERN_ERR "TTLRx Input Mode:    BT1120_12BIT\n";
    goto code_r0xffffff8008bc1dcc;
  case 0x10:
    uVar2 = HDMI_ReadI2C_Byte(0xc9);
    HDMI_WriteI2C_Byte(0xc9,uVar2 | 7);
    HDMI_WriteI2C_Byte(0xc4,0);
    HDMI_WriteI2C_Byte(0xc5,0);
    pcVar4 = KERN_ERR "TTLRx Input Mode:    BTA_T1004_16BIT\n";
    break;
  case 0x11:
    uVar2 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar2 | 1);
    HDMI_WriteI2C_Byte(0xc6,0);
    pcVar4 = KERN_ERR "TTLRx Input Mode:    BTA_T1004_20BIT\n";
    goto code_r0xffffff8008bc1d94;
  case 0x12:
    uVar2 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar2 | 2);
    HDMI_WriteI2C_Byte(0xc6,0);
    pcVar4 = KERN_ERR "TTLRx Input Mode:    BTA_T1004_24BIT\n";
    goto code_r0xffffff8008bc1dcc;
  case 0x13:
    uVar2 = HDMI_ReadI2C_Byte(0xc9);
    HDMI_WriteI2C_Byte(0xc9,uVar2 | 5);
    HDMI_WriteI2C_Byte(0xc4,0);
    HDMI_WriteI2C_Byte(0xc5,0);
    pcVar4 = KERN_ERR "TTLRx Input Mode:    BT1120_16BIT\n";
    break;
  case 0x14:
    uVar2 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar2 | 1);
    HDMI_WriteI2C_Byte(0xc6,0);
    pcVar4 = KERN_ERR "TTLRx Input Mode:    BT1120_20BIT\n";
code_r0xffffff8008bc1d94:
    uVar2 = printk(pcVar4);
    g_stmChipRx[3] = 8;
    return (unsigned long)uVar2;
  case 0x15:
    uVar2 = HDMI_ReadI2C_Byte(200);
    HDMI_WriteI2C_Byte(200,uVar2 | 2);
    HDMI_WriteI2C_Byte(0xc6,0);
    pcVar4 = KERN_ERR "TTLRx Input Mode:    BT1120_24BIT\n";
code_r0xffffff8008bc1dcc:
    uVar2 = printk(pcVar4);
    uVar3 = (unsigned long)uVar2;
    bVar5 = 9;
  default:
    goto LAB_ffffff8008bc1e1c;
  }
  uVar2 = printk(pcVar4);
  uVar3 = (unsigned long)uVar2;
  bVar5 = 6;
LAB_ffffff8008bc1e1c:
  g_stmChipRx[3] = bVar5;
  return uVar3;
}

/* Drv_TtlRxClk_Sel @ 0xffffff8008bc1e38  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_TtlRxClk_Sel(void)

{
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0xe9,0x88);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0x80,0);
  HDMI_WriteI2C_Byte(8,0x7f);
  return;
}

/* Drv_TtlRx_Pll_Set @ 0xffffff8008bc1e88  [decompiler-derived, cleaned; see method.tsv M-REC2] */
u64 Drv_TtlRx_Pll_Set(void)

{
  u32 uVar1;
  u32 uVar2;
  u64 uVar3;
  char cVar4;
  
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x1e,0x40);
  HDMI_WriteI2C_Byte(0x20,2);
  HDMI_WriteI2C_Byte(0x22,0);
  uVar1 = HDMI_ReadI2C_Byte(0x61);
  HDMI_WriteI2C_Byte(0x61,uVar1 | 2);
  if (TTLRX_DATARATE_MODE == 0x1) {
    uVar1 = HDMI_ReadI2C_Byte(0x61);
    HDMI_WriteI2C_Byte(0x61,uVar1 | 4);
    uVar1 = HDMI_ReadI2C_Byte(0x23);
    HDMI_WriteI2C_Byte(0x23,uVar1 | 0x10);
    if (TTLRX_HALF_CLOCK_MODE == 0x1) {
      printk(KERN_ERR "DDR Half Clock Mode:    Enable\n");
    }
    if (TTLRX_HALF_WIDTH_MODE == 0x1) {
      uVar1 = HDMI_ReadI2C_Byte(0x23);
      HDMI_WriteI2C_Byte(0x23,uVar1 | 4);
      printk(KERN_ERR "DDR Half Width Mode:    Enable\n");
    }
  }
  if (TTLRX_HALF_BIT_MODE == 0x1) {
    uVar1 = HDMI_ReadI2C_Byte(0x21);
    HDMI_WriteI2C_Byte(0x21,uVar1 | 1);
    printk(KERN_ERR "Half Bit Mode:    Enable\n");
  }
  HDMI_WriteI2C_Byte(0xff,0x81);
  uVar1 = HDMI_ReadI2C_Byte(3);
  HDMI_WriteI2C_Byte(3,uVar1 & 0x7f);
  Ocm_Timer0_Delay1ms(1);
  uVar1 = HDMI_ReadI2C_Byte(3);
  HDMI_WriteI2C_Byte(3,uVar1 | 0xffffff80);
  Ocm_Timer0_Delay1ms(10);
  cVar4 = 0x0;
  do {
    HDMI_WriteI2C_Byte(0xff,0x81);
    HDMI_WriteI2C_Byte(3,0x7f);
    Ocm_Timer0_Delay1ms(1);
    HDMI_WriteI2C_Byte(3,0xff);
    Ocm_Timer0_Delay1ms(5);
    HDMI_WriteI2C_Byte(0xff,0x82);
    HDMI_WriteI2C_Byte(0x24,2);
    HDMI_WriteI2C_Byte(0xff,0x87);
    uVar1 = HDMI_ReadI2C_Byte(6);
    HDMI_WriteI2C_Byte(6,uVar1 | 1);
    Ocm_Timer0_Delay1ms(0x1e);
    uVar1 = HDMI_ReadI2C_Byte(0x31);
    if (((uVar1 ^ 0xffffffff) & 5) == 0) {
      printk(KERN_ERR "Rx Pll Cal done and Lock\n");
      uVar1 = HDMI_ReadI2C_Byte(0x30);
      uVar2 = HDMI_ReadI2C_Byte(0x2f);
      printk(KERN_ERR "vmax, vmin = 0x%02x 0x%02x\n",(unsigned long)(uVar1 & 0x3f),(unsigned long)(uVar2 & 0x3f));
      uVar1 = HDMI_ReadI2C_Byte(0x32);
      printk(KERN_ERR "vcoset = 0x%02x\n",(unsigned long)(uVar1 & 0x3f));
      uVar3 = 1;
      goto LAB_ffffff8008bc2108;
    }
    printk(KERN_ERR "Rx Pll Cal not done\n");
    cVar4 = cVar4 + 0x1;
  } while (cVar4 != 0x5);
  uVar3 = 0;
LAB_ffffff8008bc2108:
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0xd,0x7e);
  HDMI_WriteI2C_Byte(0xd,0x7f);
  return uVar3;
}

/* Drv_TtlRx_TimingSet @ 0xffffff8008bc2150  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_TtlRx_TimingSet(u8 *param_1)

{
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0xd0,param_1[7]);
  HDMI_WriteI2C_Byte(0xd1,param_1[6]);
  HDMI_WriteI2C_Byte(0xd2,param_1[5]);
  HDMI_WriteI2C_Byte(0xd3,param_1[4]);
  HDMI_WriteI2C_Byte(0xd4,param_1[1]);
  HDMI_WriteI2C_Byte(0xd5,*param_1);
  HDMI_WriteI2C_Byte(0xd6,param_1[3]);
  HDMI_WriteI2C_Byte(0xd7,param_1[2]);
  HDMI_WriteI2C_Byte(0xd8,param_1[9]);
  HDMI_WriteI2C_Byte(0xd9,param_1[8]);
  HDMI_WriteI2C_Byte(0xda,param_1[0x11]);
  HDMI_WriteI2C_Byte(0xdb,param_1[0x10]);
  HDMI_WriteI2C_Byte(0xdc,param_1[0xf]);
  HDMI_WriteI2C_Byte(0xdd,param_1[0xe]);
  HDMI_WriteI2C_Byte(0xde,param_1[0xb]);
  HDMI_WriteI2C_Byte(0xdf,param_1[10]);
  HDMI_WriteI2C_Byte(0xe0,param_1[0xd]);
  HDMI_WriteI2C_Byte(0xe1,param_1[0xc]);
  if ((g_mstLt9211cVideoTiming[0x20] == 1) && (*(short *)(param_1 + 0x10) == 0x438)) {
    HDMI_WriteI2C_Byte(0xe6,3);
    HDMI_WriteI2C_Byte(0xe7,0x8c);
  }
  return;
}

/* Drv_TtlRx_TimingSel @ 0xffffff8008bc2288  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_TtlRx_TimingSel(unsigned long param_1)

{
  u16 uVar1;
  u16 uVar2;
  u16 uVar3;
  u16 uVar4;
  u16 uVar5;
  u16 uVar6;
  u16 uVar7;
  u16 uVar8;
  u16 uVar9;
  u16 uVar10;
  long lVar11;
  int iVar12;
  u16 uStack_88;
  u16 uStack_86;
  u16 uStack_84;
  u16 uStack_82;
  u16 uStack_80;
  u16 uStack_7e;
  u16 uStack_7c;
  u16 uStack_7a;
  u16 uStack_78;
  u16 uStack_76;
  long lStack_68;
  
  lVar11 = (param_1 & 0xff) * 0x16;
  uVar1 = *(u16 *)(g_stTtlRxResolution + lVar11 + 0x12);
  uVar2 = *(u16 *)(g_stTtlRxResolution + lVar11 + 0x10);
  uVar3 = *(u16 *)(g_stTtlRxResolution + lVar11 + 0xc);
  uVar4 = *(u16 *)(g_stTtlRxResolution + lVar11 + 10);
  uVar5 = *(u16 *)(g_stTtlRxResolution + lVar11 + 0xe);
  uVar6 = *(u16 *)(g_stTtlRxResolution + lVar11 + 8);
  uVar7 = *(u16 *)(g_stTtlRxResolution + lVar11 + 6);
  uVar8 = *(u16 *)(g_stTtlRxResolution + lVar11 + 2);
  uVar9 = *(u16 *)(g_stTtlRxResolution + lVar11);
  uVar10 = *(u16 *)(g_stTtlRxResolution + lVar11 + 4);
  uStack_88 = uVar9;
  uStack_86 = uVar8;
  uStack_84 = uVar10;
  uStack_82 = uVar7;
  uStack_80 = uVar6;
  uStack_7e = uVar4;
  uStack_7c = uVar3;
  uStack_7a = uVar5;
  uStack_78 = uVar2;
  uStack_76 = uVar1;
  Drv_TtlRx_TimingSet(&uStack_88);
  printk(KERN_ERR "self timing set:\n");
  printk(KERN_ERR "hfp, hs, hbp, hact, htotal = %d %d %d %d %d\n",(unsigned long)uVar9,(unsigned long)uVar8,(unsigned long)uVar10,(unsigned long)uVar7,
         (unsigned long)uVar6);
  iVar12 = printk(KERN_ERR "vfp, vs, vbp, vact, vtotal = %d %d %d %d %d\n",(unsigned long)uVar4,(unsigned long)uVar3,(unsigned long)uVar5,(unsigned long)uVar2,
                  (unsigned long)uVar1);
  return;
}

/* Drv_TtlRx_SelfTimingSet @ 0xffffff8008bc23a8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_TtlRx_SelfTimingSet(void)

{
  u16 uVar1;
  u16 uVar2;
  u16 uVar3;
  u16 uVar4;
  u16 uVar5;
  u16 uVar6;
  u16 uVar7;
  u16 uVar8;
  u16 uVar9;
  u16 uVar10;
  u8 bVar11;
  u32 uVar12;
  u32 uVar13;
  u32 uVar14;
  u32 uVar15;
  int iVar16;
  u32 uVar17;
  char *fmt;
  unsigned long uVar18;
  u8 abStack_88 [2];
  u8 abStack_86 [2];
  u8 abStack_84 [2];
  u8 abStack_82 [2];
  u8 abStack_80 [2];
  u8 abStack_7e [2];
  u8 abStack_7c [2];
  u8 abStack_7a [2];
  u8 abStack_78 [2];
  u8 abStack_76 [14];
  long lStack_68;
  
  bVar11 = g_mstLt9211cVideoTiming[0x1e];
  uVar18 = (unsigned long)g_mstLt9211cVideoTiming[0x1e];
  if (g_mstLt9211cVideoTiming[0x1e] == 10) {
    printk(KERN_ERR "self timing phase check:\n");
    uVar18 = 0;
    do {
      HDMI_WriteI2C_Byte(0xff,0x82);
      HDMI_WriteI2C_Byte(0x22,uVar18);
      HDMI_WriteI2C_Byte(0xff,0x86);
      Ocm_Timer0_Delay1ms(100);
      uVar12 = HDMI_ReadI2C_Byte(0x62);
      uVar13 = HDMI_ReadI2C_Byte(99);
      uVar12 = uVar13 & 0xff | (uVar12 & 0xff) << 8;
      uVar13 = HDMI_ReadI2C_Byte(0x60);
      uVar14 = HDMI_ReadI2C_Byte(0x61);
      uVar13 = uVar14 & 0xff | (uVar13 & 0xff) << 8;
      uVar14 = HDMI_ReadI2C_Byte(0x5e);
      uVar15 = HDMI_ReadI2C_Byte(0x5f);
      uVar14 = uVar15 & 0xff | (uVar14 & 0xff) << 8;
      iVar16 = HDMI_ReadI2C_Byte(0x5c);
      uVar17 = HDMI_ReadI2C_Byte(0x5d);
      uVar15 = uVar17 & 0xff | iVar16 << 8;
      printk(KERN_ERR "phase: 0x%02x\n",uVar18);
      printk(KERN_ERR "hact, htotal, vact, vtotal = %d %d %d %d\n",(unsigned long)(uVar17 & 0xff | iVar16 << 8 & 0xffffU),(unsigned long)uVar13
             ,(unsigned long)uVar14,(unsigned long)uVar12);
      uVar17 = (int)uVar18 + 1;
      uVar18 = (unsigned long)uVar17;
    } while (uVar17 != 10);
  }
  else {
    HDMI_WriteI2C_Byte(0xff,0x82);
    HDMI_WriteI2C_Byte(0x22,bVar11);
    HDMI_WriteI2C_Byte(0xff,0x86);
    Ocm_Timer0_Delay1ms(100);
    uVar12 = HDMI_ReadI2C_Byte(0x62);
    uVar13 = HDMI_ReadI2C_Byte(99);
    uVar12 = uVar13 & 0xff | (uVar12 & 0xff) << 8;
    uVar13 = HDMI_ReadI2C_Byte(0x60);
    uVar14 = HDMI_ReadI2C_Byte(0x61);
    uVar13 = uVar14 & 0xff | (uVar13 & 0xff) << 8;
    uVar14 = HDMI_ReadI2C_Byte(0x5e);
    uVar15 = HDMI_ReadI2C_Byte(0x5f);
    uVar14 = uVar15 & 0xff | (uVar14 & 0xff) << 8;
    iVar16 = HDMI_ReadI2C_Byte(0x5c);
    uVar15 = HDMI_ReadI2C_Byte(0x5d);
    uVar15 = uVar15 & 0xff | iVar16 << 8;
    printk(KERN_ERR "************timing set phase: 0x%02x\n",uVar18);
  }
  HDMI_WriteI2C_Byte(0xff,0x85);
  uVar18 = HDMI_ReadI2C_Byte(0xbf);
  if ((uVar18 & 1) == 0) {
    uVar17 = HDMI_ReadI2C_Byte(0xbf);
    if ((uVar17 >> 1 & 1) == 0) {
      uVar17 = HDMI_ReadI2C_Byte(0xbf);
      if ((uVar17 >> 2 & 1) == 0) {
        uVar17 = HDMI_ReadI2C_Byte(0xbf);
        if ((uVar17 >> 3 & 1) == 0) {
          fmt = KERN_ERR "No flag fit!\n";
        }
        else {
          uVar15 = uVar15 - 4;
          fmt = KERN_ERR "flag check:   16bit BT1120\n";
        }
      }
      else {
        uVar15 = uVar15 - 4;
        fmt = KERN_ERR "flag check:   8bit BT1120\n";
      }
    }
    else {
      uVar15 = uVar15 - 2;
      fmt = KERN_ERR "flag check:   BT656\n";
    }
  }
  else {
    uVar15 = uVar15 - 2;
    fmt = KERN_ERR "flag check:   BTA_T1004\n";
  }
  printk(fmt);
  printk(KERN_ERR "hact, htotal, vact, vtotal = %d %d %d %d\n",(unsigned long)(uVar15 & 0xffff),(unsigned long)uVar13,(unsigned long)uVar14,
         (unsigned long)uVar12);
  uVar9 = GV16(g_stTtlRxResolution, 18);
  uVar8 = GV16(g_stTtlRxResolution, 16);
  uVar7 = GV16(g_stTtlRxResolution, 14);
  uVar6 = GV16(g_stTtlRxResolution, 12);
  uVar5 = GV16(g_stTtlRxResolution, 10);
  uVar4 = GV16(g_stTtlRxResolution, 6);
  uVar3 = GV16(g_stTtlRxResolution, 4);
  uVar2 = GV16(g_stTtlRxResolution, 2);
  uVar1 = GV16(g_stTtlRxResolution, 0);
  if (g_mstLt9211cVideoTiming[0x20] == 0) {
    if (((u32)(u16)GV16(g_stTtlRxResolution, 6) == (uVar15 & 0xffff)) &&
       ((u16)GV16(g_stTtlRxResolution, 16) == uVar14)) {
      printk(KERN_ERR "uci fit = 0x%02x\n",0);
      printk(KERN_ERR "ucihact, ucivact = %d %d\n",(unsigned long)(u16)GV16(g_stTtlRxResolution, 6),
             (unsigned long)(u16)GV16(g_stTtlRxResolution, 16));
      uVar10 = GV16(g_stTtlRxResolution, 18);
      uVar9 = GV16(g_stTtlRxResolution, 16);
      uVar8 = GV16(g_stTtlRxResolution, 14);
      uVar7 = GV16(g_stTtlRxResolution, 12);
      uVar6 = GV16(g_stTtlRxResolution, 10);
      uVar5 = GV16(g_stTtlRxResolution, 8);
      uVar4 = GV16(g_stTtlRxResolution, 6);
      uVar3 = GV16(g_stTtlRxResolution, 4);
      uVar2 = GV16(g_stTtlRxResolution, 2);
      uVar1 = GV16(g_stTtlRxResolution, 0);
      abStack_76[0] = g_stTtlRxResolution[0x12];
      abStack_76[1] = g_stTtlRxResolution[0x13];
      abStack_78[0] = g_stTtlRxResolution[0x10];
      abStack_78[1] = g_stTtlRxResolution[0x11];
      abStack_7c[0] = g_stTtlRxResolution[0xc];
      abStack_7c[1] = g_stTtlRxResolution[0xd];
      abStack_7e[0] = g_stTtlRxResolution[10];
      abStack_7e[1] = g_stTtlRxResolution[0xb];
      abStack_7a[0] = g_stTtlRxResolution[0xe];
      abStack_7a[1] = g_stTtlRxResolution[0xf];
      abStack_80[0] = g_stTtlRxResolution[8];
      abStack_80[1] = g_stTtlRxResolution[9];
      abStack_82[0] = g_stTtlRxResolution[6];
      abStack_82[1] = g_stTtlRxResolution[7];
      abStack_86[0] = g_stTtlRxResolution[2];
      abStack_86[1] = g_stTtlRxResolution[3];
      abStack_88[0] = g_stTtlRxResolution[0];
      abStack_88[1] = g_stTtlRxResolution[1];
      abStack_84[0] = g_stTtlRxResolution[4];
      abStack_84[1] = g_stTtlRxResolution[5];
      Drv_TtlRx_TimingSet(abStack_88);
      printk(KERN_ERR "self timing set:\n");
      printk(KERN_ERR "hfp, hs, hbp, hact, htotal = %d %d %d %d %d\n",(unsigned long)(u16)uVar1,(unsigned long)(u16)uVar2,
             (unsigned long)(u16)uVar3,(unsigned long)(u16)uVar4,(unsigned long)(u16)uVar5);
      iVar16 = printk(KERN_ERR "vfp, vs, vbp, vact, vtotal = %d %d %d %d %d\n",(unsigned long)(u16)uVar6,(unsigned long)(u16)uVar7,
                      (unsigned long)(u16)uVar8,(unsigned long)(u16)uVar9,(unsigned long)(u16)uVar10);
      goto LAB_ffffff8008bc2810;
    }
  }
  else if (((g_mstLt9211cVideoTiming[0x20] == 1) && ((u16)GV16(g_stTtlRxResolution, 8) == uVar13))
          && (((u16)GV16(g_stTtlRxResolution, 18) >> 1 == uVar12 ||
              (((u16)GV16(g_stTtlRxResolution, 18) >> 1) + 1 == uVar12)))) {
    abStack_76[0] = g_stTtlRxResolution[0x12];
    abStack_76[1] = g_stTtlRxResolution[0x13];
    abStack_78[0] = g_stTtlRxResolution[0x10];
    abStack_78[1] = g_stTtlRxResolution[0x11];
    abStack_7c[0] = g_stTtlRxResolution[0xc];
    abStack_7c[1] = g_stTtlRxResolution[0xd];
    abStack_7e[0] = g_stTtlRxResolution[10];
    abStack_7e[1] = g_stTtlRxResolution[0xb];
    abStack_7a[0] = g_stTtlRxResolution[0xe];
    abStack_7a[1] = g_stTtlRxResolution[0xf];
    abStack_80 = SUB42(uVar13,0);
    abStack_82[0] = g_stTtlRxResolution[6];
    abStack_82[1] = g_stTtlRxResolution[7];
    abStack_86[0] = g_stTtlRxResolution[2];
    abStack_86[1] = g_stTtlRxResolution[3];
    abStack_88[0] = g_stTtlRxResolution[0];
    abStack_88[1] = g_stTtlRxResolution[1];
    abStack_84[0] = g_stTtlRxResolution[4];
    abStack_84[1] = g_stTtlRxResolution[5];
    Drv_TtlRx_TimingSet(abStack_88);
    printk(KERN_ERR "self timing set:\n");
    printk(KERN_ERR "hfp, hs, hbp, hact, htotal = %d %d %d %d %d\n",(unsigned long)(u16)uVar1,(unsigned long)(u16)uVar2,(unsigned long)(u16)uVar3
           ,(unsigned long)(u16)uVar4,(unsigned long)uVar13);
    iVar16 = printk(KERN_ERR "vfp, vs, vbp, vact, vtotal = %d %d %d %d %d\n",(unsigned long)(u16)uVar5,(unsigned long)(u16)uVar6,
                    (unsigned long)(u16)uVar7,(unsigned long)(u16)uVar8,(unsigned long)(u16)uVar9);
    goto LAB_ffffff8008bc2810;
  }
  iVar16 = printk(KERN_ERR "No timing fit!\n");
LAB_ffffff8008bc2810:
  return;
}

/* Drv_TtlRx_DeSyncModeSet @ 0xffffff8008bc2848  [decompiler-derived, cleaned; see method.tsv M-REC2] */
unsigned long Drv_TtlRx_DeSyncModeSet(void)

{
  u16 uVar1;
  u16 uVar2;
  u16 uVar3;
  u16 uVar4;
  u16 uVar5;
  u16 uVar6;
  u16 uVar7;
  u16 uVar8;
  u16 uVar9;
  u16 uVar10;
  u32 uVar11;
  u32 uVar12;
  unsigned long uVar13;
  long lVar14;
  char *fmt;
  
  if (GV16(g_mstLt9211cVideoTiming, 6) == GV16(g_stTtlRxResolution, 6)) {
    lVar14 = 1;
    if (((GV16(g_mstLt9211cVideoTiming, 16) == GV16(g_stTtlRxResolution, 16)) &&
        (GV16(g_mstLt9211cVideoTiming, 8) == GV16(g_stTtlRxResolution, 8))) &&
       (GV16(g_mstLt9211cVideoTiming, 18) == GV16(g_stTtlRxResolution, 18))) {
      printk(KERN_ERR "uci fit = 0x%02x\n",0);
      printk(KERN_ERR "ucihact, ucivact = %d %d\n",(unsigned long)(u16)GV16(g_stTtlRxResolution, 6),
             (unsigned long)(u16)GV16(g_stTtlRxResolution, 16));
      lVar14 = 0;
    }
  }
  else {
    lVar14 = 1;
  }
  lVar14 = lVar14 * 0x16;
  uVar1 = *(u16 *)(g_stTtlRxResolution + lVar14 + 0x12);
  uVar2 = *(u16 *)(g_stTtlRxResolution + lVar14 + 6);
  uVar3 = *(u16 *)(g_stTtlRxResolution + lVar14 + 4);
  uVar4 = *(u16 *)(g_stTtlRxResolution + lVar14);
  uVar5 = *(u16 *)(g_stTtlRxResolution + lVar14 + 2);
  uVar6 = *(u16 *)(g_stTtlRxResolution + lVar14 + 8);
  uVar7 = *(u16 *)(g_stTtlRxResolution + lVar14 + 0x10);
  uVar8 = *(u16 *)(g_stTtlRxResolution + lVar14 + 0xe);
  uVar9 = *(u16 *)(g_stTtlRxResolution + lVar14 + 10);
  uVar10 = *(u16 *)(g_stTtlRxResolution + lVar14 + 0xc);
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0xd0,uVar2 >> 8);
  HDMI_WriteI2C_Byte(0xd1,(unsigned long)uVar2);
  HDMI_WriteI2C_Byte(0xd2,uVar3 >> 8);
  HDMI_WriteI2C_Byte(0xd3,(unsigned long)uVar3);
  HDMI_WriteI2C_Byte(0xd4,uVar4 >> 8);
  HDMI_WriteI2C_Byte(0xd5,(unsigned long)uVar4);
  HDMI_WriteI2C_Byte(0xd6,uVar5 >> 8);
  HDMI_WriteI2C_Byte(0xd7,(unsigned long)uVar5);
  HDMI_WriteI2C_Byte(0xd8,uVar6 >> 8);
  HDMI_WriteI2C_Byte(0xd9,(unsigned long)uVar6);
  HDMI_WriteI2C_Byte(0xda,uVar7 >> 8);
  HDMI_WriteI2C_Byte(0xdb,(unsigned long)uVar7);
  HDMI_WriteI2C_Byte(0xdc,uVar8 >> 8);
  HDMI_WriteI2C_Byte(0xdd,(unsigned long)uVar8);
  HDMI_WriteI2C_Byte(0xde,uVar9 >> 8);
  HDMI_WriteI2C_Byte(0xdf,(unsigned long)uVar9);
  HDMI_WriteI2C_Byte(0xe0,uVar10 >> 8);
  HDMI_WriteI2C_Byte(0xe1,(unsigned long)uVar10);
  printk(KERN_ERR "self timing set:\n");
  printk(KERN_ERR "hfp, hs, hbp, hact, htotal = %d %d %d %d %d\n",(unsigned long)uVar4,(unsigned long)uVar5,(unsigned long)uVar3,(unsigned long)uVar2,(unsigned long)uVar6
        );
  uVar11 = printk(KERN_ERR "vfp, vs, vbp, vact, vtotal = %d %d %d %d %d\n",(unsigned long)uVar9,(unsigned long)uVar10,(unsigned long)uVar8,(unsigned long)uVar7,
                  (unsigned long)uVar1);
  if (g_mstLt9211cVideoTiming[0x1f] == 2) {
    uVar11 = 0x40;
    fmt = KERN_ERR "de mode enable, generate sync\n";
  }
  else {
    if (g_mstLt9211cVideoTiming[0x1f] != 1) goto LAB_ffffff8008bc2b60;
    Ocm_Timer0_Delay1ms(100);
    HDMI_WriteI2C_Byte(0xff,0x86);
    uVar11 = HDMI_ReadI2C_Byte(0x4f);
    printk(KERN_ERR "TTL input sync_polarity = 0x%02x\n",(unsigned long)(uVar11 & 0xff));
    if ((uVar11 >> 2 & 1) == 0) {
      HDMI_WriteI2C_Byte(0xff,0x85);
      uVar12 = HDMI_ReadI2C_Byte(199);
      HDMI_WriteI2C_Byte(199,uVar12 & 0xfffffffe);
      printk(KERN_ERR "sync mode enable, set hsync pol\n");
    }
    if (((uVar11 & 0xff) >> 3 & 1) == 0) {
      HDMI_WriteI2C_Byte(0xff,0x85);
      uVar11 = HDMI_ReadI2C_Byte(199);
      HDMI_WriteI2C_Byte(199,uVar11 & 0xfffffffd);
      printk(KERN_ERR "sync mode enable, set vsync pol\n");
    }
    HDMI_WriteI2C_Byte(0xff,0x85);
    uVar11 = HDMI_ReadI2C_Byte(199);
    HDMI_WriteI2C_Byte(199,uVar11 & 0xfffffffb);
    uVar11 = 0x80;
    fmt = KERN_ERR "sync mode enable, generate de\n";
  }
  uVar12 = HDMI_ReadI2C_Byte(199);
  HDMI_WriteI2C_Byte(199,uVar12 | uVar11);
  uVar11 = printk(fmt);
LAB_ffffff8008bc2b60:
  if (g_mstLt9211cVideoTiming[0x20] == 1) {
    uVar11 = HDMI_ReadI2C_Byte(200);
    uVar11 = uVar11 | 0xffffff80;
  }
  else {
    if (g_mstLt9211cVideoTiming[0x20] != 0) {
      return (unsigned long)uVar11;
    }
    uVar11 = HDMI_ReadI2C_Byte(200);
    uVar11 = uVar11 & 0x7f;
  }
  uVar13 = HDMI_WriteI2C_Byte(200,uVar11);
  return uVar13;
}

/* Drv_TtlRx_ClkChkDebug @ 0xffffff8008bc2bb0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_TtlRx_ClkChkDebug(void)

{
  u32 uVar1;
  u32 uVar2;
  u32 uVar3;
  u32 uVar4;
  int iVar5;
  
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0x90,0x19);
  Ocm_Timer0_Delay1ms(5);
  uVar1 = HDMI_ReadI2C_Byte(0x98);
  if ((~uVar1 & 0x60) == 0) {
    printk(KERN_ERR "TtlRx, FM CLOCK DET Stable\n");
  }
  else {
    printk(KERN_ERR "TtlRx, Frequency meter output clock status unStable\n");
    TtlRx_VidChk = 1;
  }
  HDMI_WriteI2C_Byte(0x90,0x99);
  uVar1 = HDMI_ReadI2C_Byte(0x98);
  uVar2 = HDMI_ReadI2C_Byte(0x99);
  uVar3 = HDMI_ReadI2C_Byte(0x9a);
  uVar4 = HDMI_ReadI2C_Byte(0x90);
  HDMI_WriteI2C_Byte(0x90,uVar4 & 0x7f);
  iVar5 = printk(KERN_ERR "TTL input dclock: %ld\n",
                 (unsigned long)((uVar2 & 0xff) << 8 | (uVar1 & 0xf) << 0x10 | uVar3 & 0xff));
  return iVar5;
}

/* Drv_TtlRx_VidChkDebug @ 0xffffff8008bc2c90  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_TtlRx_VidChkDebug(void)

{
  u8 bVar1;
  u32 uVar2;
  u32 uVar3;
  u32 uVar4;
  int iVar5;
  u32 uVar6;
  u32 uVar7;
  u32 uVar8;
  int iVar9;
  u32 uVar10;
  int iVar11;
  u32 uVar12;
  u32 uVar13;
  u32 uVar14;
  u32 uVar15;
  u32 uVar16;
  u32 uVar17;
  u32 uVar18;
  u32 uVar19;
  u32 uVar20;
  u32 uVar21;
  u32 uVar22;
  u32 uVar23;
  u32 uVar24;
  unsigned long uVar25;
  
  bVar1 = g_mstLt9211cVideoTiming[0x1e];
  uVar25 = (unsigned long)g_mstLt9211cVideoTiming[0x1e];
  if (g_mstLt9211cVideoTiming[0x1e] == 10) {
    uVar25 = 0;
    do {
      HDMI_WriteI2C_Byte(0xff,0x82);
      HDMI_WriteI2C_Byte(0x22,uVar25);
      Ocm_Timer0_Delay1ms(10);
      HDMI_WriteI2C_Byte(0xff,0x86);
      uVar2 = HDMI_ReadI2C_Byte(0x4f);
      uVar3 = HDMI_ReadI2C_Byte(0x52);
      uVar4 = HDMI_ReadI2C_Byte(0x53);
      iVar5 = HDMI_ReadI2C_Byte(0x50);
      uVar6 = HDMI_ReadI2C_Byte(0x51);
      uVar22 = uVar6 & 0xff | iVar5 << 8;
      uVar7 = HDMI_ReadI2C_Byte(0x57);
      uVar8 = HDMI_ReadI2C_Byte(0x5b);
      iVar9 = HDMI_ReadI2C_Byte(0x54);
      uVar10 = HDMI_ReadI2C_Byte(0x55);
      uVar23 = uVar10 & 0xff | iVar9 << 8;
      iVar11 = HDMI_ReadI2C_Byte(0x58);
      uVar12 = HDMI_ReadI2C_Byte(0x59);
      uVar12 = uVar12 & 0xff;
      uVar21 = iVar11 << 8;
      uVar24 = uVar12 | uVar21;
      uVar13 = HDMI_ReadI2C_Byte(0x62);
      uVar14 = HDMI_ReadI2C_Byte(99);
      uVar15 = HDMI_ReadI2C_Byte(0x60);
      uVar16 = HDMI_ReadI2C_Byte(0x61);
      uVar17 = HDMI_ReadI2C_Byte(0x5e);
      uVar18 = HDMI_ReadI2C_Byte(0x5f);
      uVar19 = HDMI_ReadI2C_Byte(0x5c);
      uVar20 = HDMI_ReadI2C_Byte(0x5d);
      printk(KERN_ERR "phase: 0x%02x\n",uVar25);
      printk(KERN_ERR "sync_polarity = 0x%02x\n",(unsigned long)(uVar2 & 0xff));
      printk(KERN_ERR "hfp, hs, hbp, hact, htotal = %d %d %d %d %d\n",(unsigned long)(uVar12 | uVar21 & 0xffff),
             (unsigned long)(uVar6 & 0xff | iVar5 << 8 & 0xffffU),
             (unsigned long)(uVar10 & 0xff | iVar9 << 8 & 0xffffU),
             (unsigned long)(uVar20 & 0xff | (uVar19 & 0xff) << 8),
             (unsigned long)(uVar16 & 0xff | (uVar15 & 0xff) << 8));
      iVar5 = printk(KERN_ERR "vfp, vs, vbp, vact, vtotal = %d %d %d %d %d\n",(unsigned long)(uVar8 & 0xff),
                     (unsigned long)(uVar4 & 0xff | (uVar3 & 0xff) << 8),(unsigned long)(uVar7 & 0xff),
                     (unsigned long)(uVar18 & 0xff | (uVar17 & 0xff) << 8),
                     (unsigned long)(uVar14 & 0xff | (uVar13 & 0xff) << 8));
      uVar2 = (int)uVar25 + 1;
      uVar25 = (unsigned long)uVar2;
    } while (uVar2 != 10);
    if (uVar12 == 0 && (uVar21 & 0xffff) == 0) goto LAB_ffffff8008bc307c;
  }
  else {
    HDMI_WriteI2C_Byte(0xff,0x82);
    HDMI_WriteI2C_Byte(0x22,bVar1);
    Ocm_Timer0_Delay1ms(10);
    HDMI_WriteI2C_Byte(0xff,0x86);
    uVar21 = HDMI_ReadI2C_Byte(0x4f);
    uVar3 = HDMI_ReadI2C_Byte(0x52);
    uVar4 = HDMI_ReadI2C_Byte(0x53);
    iVar5 = HDMI_ReadI2C_Byte(0x50);
    uVar6 = HDMI_ReadI2C_Byte(0x51);
    uVar22 = uVar6 & 0xff | iVar5 << 8;
    uVar7 = HDMI_ReadI2C_Byte(0x57);
    uVar8 = HDMI_ReadI2C_Byte(0x5b);
    iVar9 = HDMI_ReadI2C_Byte(0x54);
    uVar10 = HDMI_ReadI2C_Byte(0x55);
    uVar23 = uVar10 & 0xff | iVar9 << 8;
    iVar11 = HDMI_ReadI2C_Byte(0x58);
    uVar2 = HDMI_ReadI2C_Byte(0x59);
    uVar2 = uVar2 & 0xff;
    uVar12 = iVar11 << 8;
    uVar24 = uVar2 | uVar12;
    uVar13 = HDMI_ReadI2C_Byte(0x62);
    uVar14 = HDMI_ReadI2C_Byte(99);
    uVar15 = HDMI_ReadI2C_Byte(0x60);
    uVar16 = HDMI_ReadI2C_Byte(0x61);
    uVar17 = HDMI_ReadI2C_Byte(0x5e);
    uVar18 = HDMI_ReadI2C_Byte(0x5f);
    uVar19 = HDMI_ReadI2C_Byte(0x5c);
    uVar20 = HDMI_ReadI2C_Byte(0x5d);
    printk(KERN_ERR "video check phase: 0x%02x\n",uVar25);
    printk(KERN_ERR "auto check: sync_polarity = 0x%02x\n",(unsigned long)(uVar21 & 0xff));
    printk(KERN_ERR "auto check: hfp, hs, hbp, hact, htotal = %d %d %d %d %d\n",(unsigned long)(uVar2 | uVar12 & 0xffff),
           (unsigned long)(uVar6 & 0xff | iVar5 << 8 & 0xffffU),
           (unsigned long)(uVar10 & 0xff | iVar9 << 8 & 0xffffU),
           (unsigned long)(uVar20 & 0xff | (uVar19 & 0xff) << 8),
           (unsigned long)(uVar16 & 0xff | (uVar15 & 0xff) << 8));
    iVar5 = printk(KERN_ERR "auto check: vfp, vs, vbp, vact, vtotal = %d %d %d %d %d\n",(unsigned long)(uVar8 & 0xff),
                   (unsigned long)(uVar4 & 0xff | (uVar3 & 0xff) << 8),(unsigned long)(uVar7 & 0xff),
                   (unsigned long)(uVar18 & 0xff | (uVar17 & 0xff) << 8),
                   (unsigned long)(uVar14 & 0xff | (uVar13 & 0xff) << 8));
    if (uVar2 == 0 && (uVar12 & 0xffff) == 0) goto LAB_ffffff8008bc307c;
  }
  if (((((uVar22 & 0xffff) != 0) &&
       ((uVar24 & 0xffff) < (u32)(u16)GV16(g_mstLt9211cVideoTiming, 0) * 2)) &&
      ((uVar23 & 0xffff) != 0)) &&
     (((uVar22 & 0xffff) < (u32)(u16)GV16(g_mstLt9211cVideoTiming, 4) * 2 &&
      ((uVar23 & 0xffff) < (u32)(u16)GV16(g_mstLt9211cVideoTiming, 2) * 2)))) {
    return iVar5;
  }
LAB_ffffff8008bc307c:
  iVar5 = printk(KERN_ERR "TtlRx, Video Check Unlocked!!!\n");
  TtlRx_Deflection_VidChk = 1;
  return iVar5;
}

/* Drv_TtlTxHalfBit_Set @ 0xffffff8008bc30b8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_TtlTxHalfBit_Set(void)

{
  return;
}

/* Drv_TtlTxSyncInter_Set @ 0xffffff8008bc30c0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_TtlTxSyncInter_Set(void)

{
  return;
}

/* Drv_TtlTxDdrMode_Set @ 0xffffff8008bc30c8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_TtlTxDdrMode_Set(void)

{
  return;
}

/* Drv_TTlTxPhy_Poweroff @ 0xffffff8008bc30d0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_TTlTxPhy_Poweroff(void)

{
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0xd,0x7d);
  return;
}

/* Drv_TTlTxPhy_Poweron @ 0xffffff8008bc30f8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_TTlTxPhy_Poweron(void)

{
  int iVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0xd,0x7f);
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x6d,0xff);
  HDMI_WriteI2C_Byte(0x65,0x80);
  HDMI_WriteI2C_Byte(99,0x1b);
  HDMI_WriteI2C_Byte(99,0x3b);
  HDMI_WriteI2C_Byte(99,0x3f);
  iVar1 = printk(KERN_ERR "DDR Half Clock Mode:    Enable\n");
  return iVar1;
}

/* Drv_TtlTxMapping_Set @ 0xffffff8008bc3180  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_TtlTxMapping_Set(void)

{
  int iVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0xa9,6);
  iVar1 = printk(KERN_ERR "TTLTx Output Mode:    BT1120_16BIT\n");
  return iVar1;
}

/* Drv_TtlTx_BtTiming_Set @ 0xffffff8008bc31b8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
int Drv_TtlTx_BtTiming_Set(void)

{
  u32 uVar1;
  u32 uVar2;
  int iVar3;
  
  uVar1 = (u32)(u16)GV16(g_stmVidChk, 14) + (u32)(u16)GV16(g_stmVidChk, 12);
  uVar2 = (u32)(u16)GV16(g_stmVidChk, 4) + (u32)(u16)GV16(g_stmVidChk, 2);
  HDMI_WriteI2C_Byte(0xb6,g_stmVidChk[9]);
  HDMI_WriteI2C_Byte(0xb7,g_stmVidChk[8]);
  HDMI_WriteI2C_Byte(0xb8,g_stmVidChk[7]);
  HDMI_WriteI2C_Byte(0xb9,g_stmVidChk[6]);
  HDMI_WriteI2C_Byte(0xba,uVar2 >> 8 & 0xff);
  HDMI_WriteI2C_Byte(0xbb,uVar2);
  HDMI_WriteI2C_Byte(0xbc,g_stmVidChk[0x11]);
  HDMI_WriteI2C_Byte(0xbd,g_stmVidChk[0x10]);
  HDMI_WriteI2C_Byte(0xbe,uVar1 >> 8 & 0xff);
  HDMI_WriteI2C_Byte(0xbf,uVar1);
  printk(KERN_ERR "hss, hact, htotal = %d %d %d\n",(unsigned long)(uVar2 & 0xffff),(unsigned long)(u16)GV16(g_stmVidChk, 6),
         (unsigned long)(u16)GV16(g_stmVidChk, 8));
  iVar3 = printk(KERN_ERR "vss, vact, vtotal = %d %d %d\n",(unsigned long)(uVar1 & 0xffff),
                 (unsigned long)(u16)GV16(g_stmVidChk, 16),(unsigned long)(u16)GV16(g_stmVidChk, 18));
  return iVar3;
}

/* Drv_TtlTxDig_Set @ 0xffffff8008bc32a8  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_TtlTxDig_Set(void)

{
  u32 uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0xa5,0);
  HDMI_WriteI2C_Byte(0xa8,0);
  HDMI_WriteI2C_Byte(0xa9,0);
  HDMI_WriteI2C_Byte(0xaf,0x3f);
  Drv_TtlTx_BtTiming_Set();
  uVar1 = HDMI_ReadI2C_Byte(0xa5);
  HDMI_WriteI2C_Byte(0xa5,uVar1 | 2);
  printk(KERN_ERR "Sync Mode:    16Bit Embedded\n");
  uVar1 = HDMI_ReadI2C_Byte(0xa5);
  HDMI_WriteI2C_Byte(0xa5,uVar1 | 1);
  printk(KERN_ERR "Embedded Format:    BT1120\n");
  uVar1 = HDMI_ReadI2C_Byte(0xa5);
  HDMI_WriteI2C_Byte(0xa5,uVar1 | 0x20);
  printk(KERN_ERR "Vsync Polarity:    plus\n");
  uVar1 = HDMI_ReadI2C_Byte(0xa5);
  HDMI_WriteI2C_Byte(0xa5,uVar1 | 0x10);
  printk(KERN_ERR "Hsync Polarity:    plus\n");
  uVar1 = HDMI_ReadI2C_Byte(0xa5);
  HDMI_WriteI2C_Byte(0xa5,uVar1 & 0xfffffff7);
  printk(KERN_ERR "Video Format:    P Format\n");
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0xd,0x7d);
  HDMI_WriteI2C_Byte(0xd,0x7f);
  return;
}

/* Drv_TtlTxPhase_Set @ 0xffffff8008bc33d0  [decompiler-derived, cleaned; see method.tsv M-REC2] */
void Drv_TtlTxPhase_Set(u64 param_1,unsigned long param_2)

{
  u32 uVar1;
  u64 uVar2;
  
  if (g_mstLt9211cVideoTiming[0x1c] == 2) {
    if (g_mstLt9211cVideoTiming[0x2d] == 0) goto LAB_ffffff8008bc341c;
    if (g_mstLt9211cVideoTiming[0x2d] != 1) goto LAB_ffffff8008bc3428;
LAB_ffffff8008bc3414:
    uVar2 = 0x10;
  }
  else {
    if (g_mstLt9211cVideoTiming[0x1c] != 8) {
      if (g_mstLt9211cVideoTiming[0x1c] != 5) goto LAB_ffffff8008bc3428;
      goto LAB_ffffff8008bc3414;
    }
LAB_ffffff8008bc341c:
    uVar2 = 0x1a;
  }
  param_2 = Drv_System_FmClk_Get(uVar2);
  param_2 = param_2 & 0xffffffff;
LAB_ffffff8008bc3428:
  printk(KERN_ERR "pclk_khz: %ld\n",param_2);
  HDMI_WriteI2C_Byte(0xff,0x82);
  uVar1 = HDMI_ReadI2C_Byte(0x65);
  HDMI_WriteI2C_Byte(0x65,uVar1 | 0x30);
  return;
}

/* Drv_DesscPll_ForTtlTx @ 0xffffff8008bc3468  [decompiler-derived, cleaned; see method.tsv M-REC2] */
unsigned long Drv_DesscPll_ForTtlTx(void)

{
  u32 uVar1;
  unsigned long uVar2;
  u64 uVar3;
  
  uVar1 = Drv_System_FmClk_Get(0x1a);
  printk(KERN_ERR "pclk_khz: %ld\n",(unsigned long)uVar1);
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x26,0x60);
  if (uVar1 < 0xabe1) {
    uVar1 = HDMI_ReadI2C_Byte(0x27);
    uVar3 = 7;
    uVar1 = uVar1 & 0xfffffff3;
  }
  else if (uVar1 < 0x157c1) {
    uVar1 = HDMI_ReadI2C_Byte(0x27);
    uVar3 = 6;
    uVar1 = uVar1 & 0xfffffff3 | 4;
  }
  else if (uVar1 < 0x2af81) {
    uVar1 = HDMI_ReadI2C_Byte(0x27);
    uVar3 = 5;
    uVar1 = uVar1 & 0xfffffff3 | 8;
  }
  else {
    if (0x55f00 < uVar1) goto LAB_ffffff8008bc3558;
    uVar1 = HDMI_ReadI2C_Byte(0x27);
    uVar3 = 4;
    uVar1 = uVar1 | 0xc;
  }
  HDMI_WriteI2C_Byte(0x27,uVar1);
  HDMI_WriteI2C_Byte(0x2e,0x8e);
  HDMI_WriteI2C_Byte(0x2f,uVar3);
LAB_ffffff8008bc3558:
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(3,0xfe);
  Ocm_Timer0_Delay1ms(1);
  HDMI_WriteI2C_Byte(3,0xff);
  Ocm_Timer0_Delay1ms(0x14);
  HDMI_WriteI2C_Byte(0xff,0x87);
  uVar2 = HDMI_ReadI2C_Byte(0x2a);
  if ((uVar2 & 1) != 0) {
    uVar1 = printk(KERN_ERR "TtlTx DesscPll: lock\n");
    uVar2 = (unsigned long)uVar1;
  }
  return uVar2;
}
