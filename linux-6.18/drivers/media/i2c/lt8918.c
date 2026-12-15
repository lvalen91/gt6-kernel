// SPDX-License-Identifier: GPL-2.0-only
/*
 * Lontium LT8918(L) BT601 parallel to MIPI CSI-2 bridge.
 *
 * The register values are a copy of the vendor software of the GT6-CAR
 * head unit (QCM6125). The sources are the "zxw_lt8918" kernel glue (kernel
 * 4.14, vmlinux54.elf, vdInit_LT8918L_State() and its helpers) and the
 * libais_lt8918.so camera backend. The function of most registers is not
 * known. A script makes the sequences from the reverse-engineering data
 * (refer to design_trace.tsv). Addresses in comments are vmlinux54.elf
 * addresses. "AIS" is lib64/libais_lt8918.so. "step N" is a row of
 * kernel/lt8918/spec_registers.tsv.
 *
 * The driver supports only the default input timing of the vendor kernel
 * (800x480). The driver does not model the parallel source. The subdev has
 * one CSI-2 source pad.
 */

#include <linux/delay.h>
#include <linux/gpio/consumer.h>
#include <linux/i2c.h>
#include <linux/mod_devicetable.h>
#include <linux/module.h>
#include <linux/mutex.h>
#include <linux/pm_runtime.h>
#include <linux/regmap.h>
#include <linux/regulator/consumer.h>

#include <media/v4l2-cci.h>
#include <media/v4l2-ctrls.h>
#include <media/v4l2-device.h>
#include <media/v4l2-fwnode.h>
#include <media/v4l2-subdev.h>

#define LT8918_REG_BANK			CCI_REG8(0xff)
#define LT8918_REG_CHIP_ID		CCI_REG16(0x00)	/* bank 0x60 */
#define LT8918_CHIP_ID			0x1603

/* Clock meter result registers, bank 0x80 */
#define LT8918_CLK_METER_0		0x30
#define LT8918_CLK_METER_1		0x31
#define LT8918_CLK_METER_2		0x32

/* lt8918_probe_setting.delay (D 0xffffff800a14ce14) */
#define LT8918_PROBE_DELAY_MS		60

/* AIS lt8918_sensor_config_resolution: 800x480, 26188800 Hz, 2 lanes */
#define LT8918_WIDTH			800
#define LT8918_HEIGHT			480
#define LT8918_PIXEL_RATE		26188800ULL
#define LT8918_NUM_LANES		2
/* pixel_rate * 16 / (2 * lanes) */
#define LT8918_LINK_FREQ		104755200ULL

enum lt8918_op_type {
	LT8918_OP_WRITE,
	LT8918_OP_DELAY,
	LT8918_OP_READ,
	LT8918_OP_CALC,
};

struct lt8918_op {
	u8 type;
	u8 reg;
	u8 val;		/* value, delay in ms or spec step of a computed value */
};

#define LT8918_W(_reg, _val)	{ LT8918_OP_WRITE, _reg, _val }
#define LT8918_D(_ms)		{ LT8918_OP_DELAY, 0, _ms }
#define LT8918_R(_reg)		{ LT8918_OP_READ, _reg, 0 }
#define LT8918_C(_reg, _step)	{ LT8918_OP_CALC, _reg, _step }

struct lt8918_reg {
	u8 reg;
	u8 val;
};

/*
 * lt8918_probe_setting (msm_sensor_match_id)
 * kernel/lt8918/spec_registers.tsv steps 1-2
 */
static const struct lt8918_op lt8918_seq_probe[] = {
	LT8918_W(0xff, 0x60),	/* step 1 bank */
	LT8918_W(0xee, 0x01),	/* step 2 */
};

/*
 * vdInit_LT8918L_State: inlined vdLT8918L_I2c_Enable
 * kernel/lt8918/spec_registers.tsv steps 6-8
 */
static const struct lt8918_op lt8918_seq_i2c_enable[] = {
	LT8918_D(10),		/* step 6 */
	LT8918_W(0xff, 0x60),	/* step 7 bank */
	LT8918_W(0xee, 0x01),	/* step 8 */
};

/*
 * vdLT8918L_CheckID
 * kernel/lt8918/spec_registers.tsv steps 10-13
 */
static const struct lt8918_op lt8918_seq_check_id[] = {
	LT8918_D(10),		/* step 10 */
	LT8918_W(0xff, 0x60),	/* step 11 bank */
	LT8918_R(0x00),		/* step 12 */
	LT8918_R(0x01),		/* step 13 */
};

/*
 * vdInit_LT8918L_State: delay after a good chip ID
 * kernel/lt8918/spec_registers.tsv steps 9
 */
static const struct lt8918_op lt8918_seq_post_id[] = {
	LT8918_D(5),		/* step 9 */
};

/*
 * vdLT8918L_MLRX_Init
 * kernel/lt8918/spec_registers.tsv steps 14-23
 */
static const struct lt8918_op lt8918_seq_mlrx[] = {
	LT8918_D(10),		/* step 14 */
	LT8918_W(0xff, 0x70),	/* step 15 bank */
	LT8918_W(0x01, 0x80),	/* step 16 */
	LT8918_W(0x03, 0x48),	/* step 17 */
	LT8918_W(0x04, 0xa2),	/* step 18 */
	LT8918_W(0x0c, 0x80),	/* step 19 */
	LT8918_W(0x13, 0x80),	/* step 20 */
	LT8918_W(0x18, 0x50),	/* step 21 */
	LT8918_W(0x38, 0xb0),	/* step 22 */
	LT8918_W(0x1c, 0x41),	/* step 23 */
};

/*
 * vdLT8918L_Input_Config (BT601)
 * kernel/lt8918/spec_registers.tsv steps 24-42
 */
static const struct lt8918_op lt8918_seq_input[] = {
	LT8918_D(5),		/* step 24 */
	LT8918_D(10),		/* step 25 */
	LT8918_W(0xff, 0x80),	/* step 26 bank */
	LT8918_W(0x02, 0x00),	/* step 27 */
	LT8918_D(100),		/* step 28 */
	LT8918_D(10),		/* step 29 */
	LT8918_W(0xff, 0x80),	/* step 30 bank */
	LT8918_W(0x33, 0x2d),	/* step 31 */
	LT8918_D(10),		/* step 32 */
	LT8918_W(0xff, 0x80),	/* step 33 bank */
	LT8918_W(0x03, 0x30),	/* step 34 */
	LT8918_C(0x16, 35),	/* step 35: (hs+hbp)/256 (default 0x00) */
	LT8918_C(0x17, 36),	/* step 36: (hs+hbp)&0xff (default 0x07) */
	LT8918_C(0x18, 37),	/* step 37: (vs+vbp)/256 (default 0x00) */
	LT8918_C(0x19, 38),	/* step 38: (vs+vbp)&0xff (default 0x10) */
	LT8918_C(0x1a, 39),	/* step 39: hact/256 (default 0x03) */
	LT8918_C(0x1b, 40),	/* step 40: hact&0xff (default 0x20) */
	LT8918_C(0x1c, 41),	/* step 41: vact/256 (default 0x01) */
	LT8918_C(0x1d, 42),	/* step 42: vact&0xff (default 0xe0) */
};

/*
 * vdLT8918L_Normal_Mode: inlined RX reset and TX DPHY logic reset
 * kernel/lt8918/spec_registers.tsv steps 43-52
 */
static const struct lt8918_op lt8918_seq_normal_resets[] = {
	LT8918_D(10),		/* step 43 */
	LT8918_W(0xff, 0x60),	/* step 44 bank */
	LT8918_W(0x10, 0x00),	/* step 45 */
	LT8918_D(5),		/* step 46 */
	LT8918_W(0x10, 0xff),	/* step 47 */
	LT8918_D(10),		/* step 48 */
	LT8918_W(0xff, 0x60),	/* step 49 bank */
	LT8918_W(0x0d, 0x00),	/* step 50 */
	LT8918_D(5),		/* step 51 */
	LT8918_W(0x0d, 0xff),	/* step 52 */
};

/*
 * vdLT8918L_Video_check
 * kernel/lt8918/spec_registers.tsv steps 53-91
 */
static const struct lt8918_op lt8918_seq_video_check[] = {
	LT8918_D(10),		/* step 53 */
	LT8918_W(0xff, 0x80),	/* step 54 bank */
	LT8918_W(0x38, 0x12),	/* step 55 */
	LT8918_W(0x33, 0x0c),	/* step 56 */
	LT8918_D(100),		/* step 57 */
	LT8918_R(0x30),		/* step 58 */
	LT8918_R(0x31),		/* step 59 */
	LT8918_R(0x32),		/* step 60 */
	LT8918_W(0x33, 0x2d),	/* step 61 */
	LT8918_D(100),		/* step 62 */
	LT8918_R(0x30),		/* step 63 */
	LT8918_R(0x31),		/* step 64 */
	LT8918_R(0x32),		/* step 65 */
	LT8918_D(10),		/* step 66 */
	LT8918_W(0xff, 0x80),	/* step 67 bank */
	LT8918_R(0x42),		/* step 68 */
	LT8918_R(0x4e),		/* step 69 */
	LT8918_R(0x4f),		/* step 70 */
	LT8918_R(0x4c),		/* step 71 */
	LT8918_R(0x4d),		/* step 72 */
	LT8918_D(10),		/* step 73 */
	LT8918_W(0xff, 0x80),	/* step 74 bank */
	LT8918_R(0x52),		/* step 75 */
	LT8918_R(0x53),		/* step 76 */
	LT8918_R(0x50),		/* step 77 */
	LT8918_R(0x51),		/* step 78 */
	LT8918_D(10),		/* step 79 */
	LT8918_W(0xff, 0x80),	/* step 80 bank */
	LT8918_R(0x44),		/* step 81 */
	LT8918_R(0x45),		/* step 82 */
	LT8918_R(0x48),		/* step 83 */
	LT8918_R(0x49),		/* step 84 */
	LT8918_D(10),		/* step 85 */
	LT8918_W(0xff, 0x80),	/* step 86 bank */
	LT8918_R(0x4a),		/* step 87 */
	LT8918_R(0x4b),		/* step 88 */
	LT8918_R(0x43),		/* step 89 */
	LT8918_R(0x46),		/* step 90 */
	LT8918_R(0x47),		/* step 91 */
};

/*
 * vdLT8918L_TxPll_Output_Config
 * kernel/lt8918/spec_registers.tsv steps 92-111
 */
static const struct lt8918_op lt8918_seq_txpll[] = {
	LT8918_D(10),		/* step 92 */
	LT8918_W(0xff, 0x80),	/* step 93 bank */
	LT8918_W(0x38, 0x16),	/* step 94 */
	LT8918_C(0x33, 95),	/* step 95: 0x10 pattern mode, 0x0c normal */
	LT8918_D(30),		/* step 96 */
	LT8918_D(10),		/* step 97 */
	LT8918_W(0xff, 0x80),	/* step 98 bank */
	LT8918_R(0x30),		/* step 99 */
	LT8918_R(0x31),		/* step 100 */
	LT8918_R(0x32),		/* step 101 */
	LT8918_D(10),		/* step 102 */
	LT8918_W(0xff, 0x70),	/* step 103 bank */
	LT8918_W(0x30, 0x00),	/* step 104 */
	LT8918_W(0x31, 0x2c),	/* step 105 */
	LT8918_C(0x33, 106),	/* step 106: ((ByteClk<<4)/25)-2 */
	LT8918_W(0x34, 0x02),	/* step 107 */
	LT8918_W(0x24, 0x44),	/* step 108 */
	LT8918_W(0x23, 0x2f),	/* step 109 */
	LT8918_W(0x23, 0xaf),	/* step 110 */
	LT8918_W(0x23, 0x9f),	/* step 111 */
};

/*
 * vdLT8918L_TxDPhy_Config
 * kernel/lt8918/spec_registers.tsv steps 112-131
 */
static const struct lt8918_op lt8918_seq_txdphy[] = {
	LT8918_D(10),		/* step 112 */
	LT8918_W(0xff, 0x80),	/* step 113 bank */
	LT8918_W(0x33, 0x09),	/* step 114 */
	LT8918_D(30),		/* step 115 */
	LT8918_D(10),		/* step 116 */
	LT8918_W(0xff, 0x80),	/* step 117 bank */
	LT8918_R(0x30),		/* step 118 */
	LT8918_R(0x31),		/* step 119 */
	LT8918_R(0x32),		/* step 120 */
	LT8918_D(10),		/* step 121 */
	LT8918_W(0xff, 0x83),	/* step 122 bank */
	LT8918_W(0x40, 0x00),	/* step 123 */
	LT8918_C(0x41, 124),	/* step 124: B/12+8 */
	LT8918_C(0x42, 125),	/* step 125: B/12+1 */
	LT8918_C(0x43, 126),	/* step 126: B/25 */
	LT8918_C(0x44, 127),	/* step 127: B/5 */
	LT8918_C(0x46, 128),	/* step 128: B/20+1 */
	LT8918_C(0x47, 129),	/* step 129: B/18+2 */
	LT8918_C(0x48, 130),	/* step 130: B/10+8 */
	LT8918_C(0x4a, 131),	/* step 131: B/6+(B/18+2)+(B/20+1)+1 */
};

/*
 * vdLT8918L_TxPrtcl_Config
 * kernel/lt8918/spec_registers.tsv steps 132-148
 */
static const struct lt8918_op lt8918_seq_txprtcl[] = {
	LT8918_D(10),		/* step 132 */
	LT8918_W(0xff, 0x83),	/* step 133 bank */
	LT8918_C(0x12, 134),	/* step 134: rd_dly>>8 (byte 1 of u16 */
	LT8918_C(0x13, 135),	/* step 135: rd_dly&0xff (default 0x28) */
	LT8918_C(0x16, 136),	/* step 136: vact/256 (default 0x01) */
	LT8918_C(0x17, 137),	/* step 137: vact&0xff (default 0xe0) */
	LT8918_W(0x19, 0x01),	/* step 138 */
	LT8918_W(0x1a, 0x01),	/* step 139 */
	LT8918_W(0x1b, 0x01),	/* step 140 */
	LT8918_C(0x1c, 141),	/* step 141: hact/256 (default 0x03) */
	LT8918_C(0x1d, 142),	/* step 142: hact&0xff (default 0x20) */
	LT8918_W(0x10, 0x58),	/* step 143 */
	LT8918_W(0x1f, 0x04),	/* step 144 */
	LT8918_W(0x11, 0x2c),	/* step 145 */
	LT8918_C(0x14, 146),	/* step 146: vs+vbp-1 (default 15) */
	LT8918_W(0x15, 0x01),	/* step 147 */
	LT8918_W(0x18, 0x00),	/* step 148 */
};

/*
 * vdLT8918L_DesscPll_Init
 * kernel/lt8918/spec_registers.tsv steps 149-161
 */
static const struct lt8918_op lt8918_seq_dessc[] = {
	LT8918_D(10),		/* step 149 */
	LT8918_W(0xff, 0x70),	/* step 150 bank */
	LT8918_W(0x38, 0x00),	/* step 151 */
	LT8918_D(10),		/* step 152 */
	LT8918_W(0xff, 0x80),	/* step 153 bank */
	LT8918_W(0xa1, 0x00),	/* step 154 */
	LT8918_W(0xa5, 0xea),	/* step 155 */
	LT8918_W(0xa9, 0x91),	/* step 156 */
	LT8918_W(0xaa, 0x47),	/* step 157 */
	LT8918_W(0xab, 0xae),	/* step 158 */
	LT8918_W(0xac, 0x14),	/* step 159 */
	LT8918_W(0xad, 0x00),	/* step 160 */
	LT8918_W(0xad, 0x02),	/* step 161 */
};

/*
 * vdLT8918L_PtnData_Config
 * kernel/lt8918/spec_registers.tsv steps 162-180
 */
static const struct lt8918_op lt8918_seq_ptn[] = {
	LT8918_D(10),		/* step 162 */
	LT8918_W(0xff, 0x80),	/* step 163 bank */
	LT8918_W(0xbe, 0xc0),	/* step 164 */
	LT8918_W(0xbf, 0x02),	/* step 165 */
	LT8918_W(0xc0, 0xff),	/* step 166 */
	LT8918_W(0xc1, 0x00),	/* step 167 */
	LT8918_C(0xc2, 168),	/* step 168: hs+hbp (default 7) */
	LT8918_C(0xc3, 169),	/* step 169: vs+vbp (default 16) */
	LT8918_C(0xc4, 170),	/* step 170: hact/256 (default 0x03) */
	LT8918_C(0xc5, 171),	/* step 171: hact&0xff (default 0x20) */
	LT8918_C(0xc6, 172),	/* step 172: vact/256 (default 0x01) */
	LT8918_C(0xc7, 173),	/* step 173: vact&0xff (default 0xe0) */
	LT8918_C(0xc8, 174),	/* step 174: htotal/256 (default 0x03) */
	LT8918_C(0xc9, 175),	/* step 175: htotal&0xff (default 0x3b) */
	LT8918_C(0xca, 176),	/* step 176: vtotal/256 (default 0x01) */
	LT8918_C(0xcb, 177),	/* step 177: vtotal&0xff (default 0xf6) */
	LT8918_W(0xcc, 0x00),	/* step 178 */
	LT8918_C(0xcd, 179),	/* step 179: hs (default 4) */
	LT8918_C(0xce, 180),	/* step 180: vs (default 8) */
};

/*
 * vdLT8918L_Pattern_Mode: inlined TX DPHY logic reset
 * kernel/lt8918/spec_registers.tsv steps 181-185
 */
static const struct lt8918_op lt8918_seq_pattern_reset[] = {
	LT8918_D(10),		/* step 181 */
	LT8918_W(0xff, 0x60),	/* step 182 bank */
	LT8918_W(0x0d, 0x00),	/* step 183 */
	LT8918_D(5),		/* step 184 */
	LT8918_W(0x0d, 0xff),	/* step 185 */
};

/*
 * AIS lt8918 detect_probe_write: vendor/ais_camera/register_tables.tsv lines 1819-1820,
 * lib64/libais_lt8918.so VA 0x1b9a8..0x1b9b0.
 */
static const struct lt8918_reg lt8918_ais_detect_regs[] = {
	{ 0xff, 0x60 }, { 0xee, 0x01 },
};

/*
 * AIS lt8918 init_setting_part1: vendor/ais_camera/register_tables.tsv lines 1821-1821,
 * lib64/libais_lt8918.so VA 0x1b9b8..0x1b9b8.
 */
static const struct lt8918_reg lt8918_ais_init1_regs[] = {
	{ 0xff, 0x60 },
};

/*
 * AIS lt8918 init_setting_part2: vendor/ais_camera/register_tables.tsv lines 1822-1822,
 * lib64/libais_lt8918.so VA 0x1b9c0..0x1b9c0.
 */
static const struct lt8918_reg lt8918_ais_init2_regs[] = {
	{ 0xff, 0x60 },
};

/*
 * AIS lt8918 start_stream: vendor/ais_camera/register_tables.tsv lines 1823-1823,
 * lib64/libais_lt8918.so VA 0x1b9c8..0x1b9c8.
 */
static const struct lt8918_reg lt8918_ais_start_regs[] = {
	{ 0xff, 0x60 },
};

/*
 * AIS lt8918 stop_stream: vendor/ais_camera/register_tables.tsv lines 1824-1824,
 * lib64/libais_lt8918.so VA 0x1b9d0..0x1b9d0.
 */
static const struct lt8918_reg lt8918_ais_stop_regs[] = {
	{ 0xff, 0x60 },
};

/* Default video timing of the vendor kernel: "timing" (D 0xffffff800a14d0f8) */
struct lt8918_timing {
	u16 hfp, hs, hbp, hact, htotal;
	u16 vfp, vs, vbp, vact, vtotal;
};

static const struct lt8918_timing lt8918_timing_800x480 = {
	.hfp = 20, .hs = 4, .hbp = 3, .hact = 800, .htotal = 827,
	.vfp = 6, .vs = 8, .vbp = 8, .vact = 480, .vtotal = 502,
};

/* rd_dly (D 0xffffff800a14d120) */
#define LT8918_RD_DLY			0x0228

static const s64 lt8918_link_freqs[] = {
	LT8918_LINK_FREQ,
};

static const char * const lt8918_test_pattern_menu[] = {
	"Disabled",
	"Internal Pattern",
};

/* Supply names of the vendor qcom,camera@2 node (cam_vio, cam_vana, cam_vdig) */
static const char * const lt8918_supply_names[] = {
	"vio",
	"vana",
	"vdig",
};

struct lt8918 {
	struct device *dev;
	struct regmap *regmap;
	struct v4l2_subdev sd;
	struct media_pad pad;
	struct v4l2_ctrl_handler ctrls;
	struct v4l2_ctrl *test_pattern;
	struct gpio_desc *reset;
	struct regulator_bulk_data supplies[ARRAY_SIZE(lt8918_supply_names)];

	/* Protects the fields below, the controls and the subdev state */
	struct mutex lock;
	bool streaming;
	u8 rd[256];		/* last value read per register */
	u32 clk;		/* last clock meter result */
	u32 clk_prev;		/* clock meter result before clk */
	bool input_valid;	/* result of the last video check */
};

static inline struct lt8918 *to_lt8918(struct v4l2_subdev *sd)
{
	return container_of(sd, struct lt8918, sd);
}

/* Computed register values, one case per spec step */
static int lt8918_calc(struct lt8918 *lt, u8 step)
{
	const struct lt8918_timing *t = &lt8918_timing_800x480;
	bool pattern = lt->test_pattern->val;
	u8 b, byte_clk;

	/* (clock meter / 1000) as u8: TxPll and TxDPhy */
	b = lt->clk / 1000;
	byte_clk = b + 5;

	switch (step) {
	/* vdLT8918L_Input_Config */
	case 35:
		return (t->hs + t->hbp) >> 8;
	case 36:
		return (t->hs + t->hbp) & 0xff;
	case 37:
		return (t->vs + t->vbp) >> 8;
	case 38:
		return (t->vs + t->vbp) & 0xff;
	case 39:
		return t->hact >> 8;
	case 40:
		return t->hact & 0xff;
	case 41:
		return t->vact >> 8;
	case 42:
		return t->vact & 0xff;
	/* vdLT8918L_TxPll_Output_Config */
	case 95:
		return pattern ? 0x10 : 0x0c;
	case 106:
		return (u8)(byte_clk * 16 / 25 - 2);
	/* vdLT8918L_TxDPhy_Config */
	case 124:
		return (u8)(b / 12 + 8);
	case 125:
		return (u8)(b / 12 + 1);
	case 126:
		return b / 25;
	case 127:
		return b / 5;
	case 128:
		return (u8)(b / 20 + 1);
	case 129:
		return (u8)(b / 18 + 2);
	case 130:
		return (u8)(b / 10 + 8);
	case 131:
		return (u8)(b / 6 + (b / 18 + 2) + (b / 20 + 1) + 1);
	/* vdLT8918L_TxPrtcl_Config */
	case 134:
		return LT8918_RD_DLY >> 8;
	case 135:
		return LT8918_RD_DLY & 0xff;
	case 136:
		return t->vact >> 8;
	case 137:
		return t->vact & 0xff;
	case 141:
		return t->hact >> 8;
	case 142:
		return t->hact & 0xff;
	case 146:
		return (u8)(t->vs + t->vbp - 1);
	/* vdLT8918L_PtnData_Config */
	case 168:
		return (u8)(t->hs + t->hbp);
	case 169:
		return (u8)(t->vs + t->vbp);
	case 170:
		return t->hact >> 8;
	case 171:
		return t->hact & 0xff;
	case 172:
		return t->vact >> 8;
	case 173:
		return t->vact & 0xff;
	case 174:
		return t->htotal >> 8;
	case 175:
		return t->htotal & 0xff;
	case 176:
		return t->vtotal >> 8;
	case 177:
		return t->vtotal & 0xff;
	case 179:
		return (u8)t->hs;
	case 180:
		return (u8)t->vs;
	default:
		dev_err(lt->dev, "no value for step %u\n", step);
		return -EINVAL;
	}
}

static int lt8918_run(struct lt8918 *lt, const struct lt8918_op *ops,
		      unsigned int num)
{
	unsigned int i;
	u64 val;
	int ret;

	for (i = 0; i < num; i++) {
		const struct lt8918_op *op = &ops[i];

		switch (op->type) {
		case LT8918_OP_WRITE:
			ret = cci_write(lt->regmap, CCI_REG8(op->reg), op->val,
					NULL);
			break;
		case LT8918_OP_DELAY:
			msleep(op->val);
			ret = 0;
			break;
		case LT8918_OP_READ:
			ret = cci_read(lt->regmap, CCI_REG8(op->reg), &val,
				       NULL);
			if (ret)
				break;
			lt->rd[op->reg] = val;
			/* The third byte completes a clock meter result */
			if (op->reg == LT8918_CLK_METER_2) {
				lt->clk_prev = lt->clk;
				lt->clk = (lt->rd[LT8918_CLK_METER_0] & 0x0f) << 16 |
					  lt->rd[LT8918_CLK_METER_1] << 8 |
					  lt->rd[LT8918_CLK_METER_2];
			}
			break;
		case LT8918_OP_CALC:
			ret = lt8918_calc(lt, op->val);
			if (ret < 0)
				break;
			ret = cci_write(lt->regmap, CCI_REG8(op->reg), ret,
					NULL);
			break;
		default:
			ret = -EINVAL;
			break;
		}
		if (ret)
			return ret;
	}

	return 0;
}

static int lt8918_write_table(struct lt8918 *lt, const struct lt8918_reg *regs,
			      unsigned int num)
{
	unsigned int i;
	int ret = 0;

	for (i = 0; i < num; i++)
		cci_write(lt->regmap, CCI_REG8(regs[i].reg), regs[i].val, &ret);

	return ret;
}

static u16 lt8918_rd12(struct lt8918 *lt, u8 hi, u8 lo)
{
	return (lt->rd[hi] & 0x0f) << 8 | lt->rd[lo];
}

/* Evaluate the values that vdLT8918L_Video_check() reads */
static void lt8918_eval_video_check(struct lt8918 *lt)
{
	const struct lt8918_timing *t = &lt8918_timing_800x480;
	u16 hact = lt8918_rd12(lt, 0x52, 0x53);
	u16 vact = lt8918_rd12(lt, 0x50, 0x51);

	dev_dbg(lt->dev,
		"pclk %u dclk %u sync 0x%02x htotal %u vtotal %u hact %u vact %u hs %u hbp %u hfp %u vs %u vbp %u vfp %u\n",
		lt->clk_prev, lt->clk, lt->rd[0x42],
		lt8918_rd12(lt, 0x4e, 0x4f), lt8918_rd12(lt, 0x4c, 0x4d),
		hact, vact, lt8918_rd12(lt, 0x44, 0x45),
		lt8918_rd12(lt, 0x48, 0x49), lt8918_rd12(lt, 0x4a, 0x4b),
		lt->rd[0x43], lt->rd[0x46], lt->rd[0x47]);

	lt->input_valid = lt->clk_prev && hact && vact;
	if (!lt->input_valid)
		dev_warn(lt->dev, "no BT601 input detected\n");
	else if (hact != t->hact || vact != t->vact)
		dev_warn(lt->dev, "input is %ux%u, expected %ux%u\n",
			 hact, vact, t->hact, t->vact);
}

/* vdInit_LT8918L_State() up to the chip ID check */
static int lt8918_enable_i2c(struct lt8918 *lt)
{
	int ret;

	ret = lt8918_run(lt, lt8918_seq_i2c_enable, ARRAY_SIZE(lt8918_seq_i2c_enable));
	if (ret)
		return ret;

	ret = lt8918_run(lt, lt8918_seq_check_id, ARRAY_SIZE(lt8918_seq_check_id));
	if (ret)
		return ret;

	if (lt->rd[0x00] != 0x16 || lt->rd[0x01] != 0x03) {
		dev_err(lt->dev, "unexpected chip ID 0x%02x%02x\n",
			lt->rd[0x00], lt->rd[0x01]);
		return -ENODEV;
	}

	return lt8918_run(lt, lt8918_seq_post_id, ARRAY_SIZE(lt8918_seq_post_id));
}

/* vdLT8918L_Normal_Mode() up to and with vdLT8918L_Video_check() */
static int lt8918_normal_input(struct lt8918 *lt)
{
	int ret;

	ret = lt8918_run(lt, lt8918_seq_mlrx, ARRAY_SIZE(lt8918_seq_mlrx));
	if (ret)
		return ret;
	ret = lt8918_run(lt, lt8918_seq_input, ARRAY_SIZE(lt8918_seq_input));
	if (ret)
		return ret;
	ret = lt8918_run(lt, lt8918_seq_normal_resets, ARRAY_SIZE(lt8918_seq_normal_resets));
	if (ret)
		return ret;
	ret = lt8918_run(lt, lt8918_seq_video_check, ARRAY_SIZE(lt8918_seq_video_check));
	if (ret)
		return ret;

	lt8918_eval_video_check(lt);
	return 0;
}

static int lt8918_start(struct lt8918 *lt)
{
	int ret;

	ret = lt8918_enable_i2c(lt);
	if (ret)
		return ret;

	if (!lt->test_pattern->val) {
		/* vdLT8918L_Normal_Mode() */
		ret = lt8918_normal_input(lt);
		if (ret)
			return ret;
		ret = lt8918_run(lt, lt8918_seq_txpll, ARRAY_SIZE(lt8918_seq_txpll));
		if (ret)
			return ret;
	} else {
		/* vdLT8918L_Pattern_Mode() */
		lt->input_valid = true;
		ret = lt8918_run(lt, lt8918_seq_dessc, ARRAY_SIZE(lt8918_seq_dessc));
		if (ret)
			return ret;
		ret = lt8918_run(lt, lt8918_seq_txpll, ARRAY_SIZE(lt8918_seq_txpll));
		if (ret)
			return ret;
		ret = lt8918_run(lt, lt8918_seq_ptn, ARRAY_SIZE(lt8918_seq_ptn));
		if (ret)
			return ret;
		ret = lt8918_run(lt, lt8918_seq_pattern_reset,
				 ARRAY_SIZE(lt8918_seq_pattern_reset));
		if (ret)
			return ret;
	}

	ret = lt8918_run(lt, lt8918_seq_txdphy, ARRAY_SIZE(lt8918_seq_txdphy));
	if (ret)
		return ret;
	ret = lt8918_run(lt, lt8918_seq_txprtcl, ARRAY_SIZE(lt8918_seq_txprtcl));
	if (ret)
		return ret;

	/* AIS lt8918_sensor_init_setting, then lt8918_sensor_start_stream */
	ret = lt8918_write_table(lt, lt8918_ais_init1_regs, ARRAY_SIZE(lt8918_ais_init1_regs));
	if (ret)
		return ret;
	ret = lt8918_write_table(lt, lt8918_ais_init2_regs, ARRAY_SIZE(lt8918_ais_init2_regs));
	if (ret)
		return ret;
	return lt8918_write_table(lt, lt8918_ais_start_regs, ARRAY_SIZE(lt8918_ais_start_regs));
}

static int lt8918_enable_streams(struct v4l2_subdev *sd,
				 struct v4l2_subdev_state *state, u32 pad,
				 u64 streams_mask)
{
	struct lt8918 *lt = to_lt8918(sd);
	int ret;

	ret = pm_runtime_resume_and_get(lt->dev);
	if (ret)
		return ret;

	ret = lt8918_start(lt);
	if (ret) {
		dev_err(lt->dev, "failed to start streaming: %d\n", ret);
		pm_runtime_put_autosuspend(lt->dev);
		return ret;
	}

	lt->streaming = true;
	return 0;
}

static int lt8918_disable_streams(struct v4l2_subdev *sd,
				  struct v4l2_subdev_state *state, u32 pad,
				  u64 streams_mask)
{
	struct lt8918 *lt = to_lt8918(sd);
	int ret;

	/* AIS lt8918_sensor_stop_stream: the only write is a bank select */
	ret = lt8918_write_table(lt, lt8918_ais_stop_regs, ARRAY_SIZE(lt8918_ais_stop_regs));
	if (ret)
		dev_err(lt->dev, "failed to stop streaming: %d\n", ret);

	lt->streaming = false;
	pm_runtime_put_autosuspend(lt->dev);

	return ret;
}

/*
 * The vendor software has no lock detect register. The status comes from
 * the video check. If there is no pixel clock or no active size, there is
 * no signal. During streaming, the driver uses the result of the stream
 * start.
 */
static int lt8918_g_input_status(struct v4l2_subdev *sd, u32 *status)
{
	struct lt8918 *lt = to_lt8918(sd);
	int ret = 0;

	mutex_lock(&lt->lock);
	if (!lt->streaming) {
		ret = pm_runtime_resume_and_get(lt->dev);
		if (ret)
			goto out;
		ret = lt8918_enable_i2c(lt);
		if (!ret)
			ret = lt8918_normal_input(lt);
		pm_runtime_put_autosuspend(lt->dev);
	}
	if (!ret)
		*status = lt->input_valid ? 0 : V4L2_IN_ST_NO_SIGNAL;
out:
	mutex_unlock(&lt->lock);
	return ret;
}

static void lt8918_fill_fmt(struct v4l2_mbus_framefmt *fmt)
{
	fmt->width = LT8918_WIDTH;
	fmt->height = LT8918_HEIGHT;
	fmt->code = MEDIA_BUS_FMT_UYVY8_1X16;
	fmt->field = V4L2_FIELD_NONE;
	fmt->colorspace = V4L2_COLORSPACE_SMPTE170M;
	fmt->ycbcr_enc = V4L2_YCBCR_ENC_601;
	fmt->quantization = V4L2_QUANTIZATION_LIM_RANGE;
	fmt->xfer_func = V4L2_XFER_FUNC_709;
}

static int lt8918_enum_mbus_code(struct v4l2_subdev *sd,
				 struct v4l2_subdev_state *state,
				 struct v4l2_subdev_mbus_code_enum *code)
{
	if (code->index)
		return -EINVAL;

	code->code = MEDIA_BUS_FMT_UYVY8_1X16;
	return 0;
}

static int lt8918_enum_frame_size(struct v4l2_subdev *sd,
				  struct v4l2_subdev_state *state,
				  struct v4l2_subdev_frame_size_enum *fse)
{
	if (fse->index || fse->code != MEDIA_BUS_FMT_UYVY8_1X16)
		return -EINVAL;

	fse->min_width = LT8918_WIDTH;
	fse->max_width = LT8918_WIDTH;
	fse->min_height = LT8918_HEIGHT;
	fse->max_height = LT8918_HEIGHT;
	return 0;
}

static int lt8918_set_fmt(struct v4l2_subdev *sd,
			  struct v4l2_subdev_state *state,
			  struct v4l2_subdev_format *format)
{
	lt8918_fill_fmt(&format->format);
	*v4l2_subdev_state_get_format(state, 0) = format->format;
	return 0;
}

static int lt8918_init_state(struct v4l2_subdev *sd,
			     struct v4l2_subdev_state *state)
{
	lt8918_fill_fmt(v4l2_subdev_state_get_format(state, 0));
	return 0;
}

static const struct v4l2_subdev_video_ops lt8918_video_ops = {
	.s_stream = v4l2_subdev_s_stream_helper,
	.g_input_status = lt8918_g_input_status,
};

static const struct v4l2_subdev_pad_ops lt8918_pad_ops = {
	.enum_mbus_code = lt8918_enum_mbus_code,
	.enum_frame_size = lt8918_enum_frame_size,
	.get_fmt = v4l2_subdev_get_fmt,
	.set_fmt = lt8918_set_fmt,
	.enable_streams = lt8918_enable_streams,
	.disable_streams = lt8918_disable_streams,
};

static const struct v4l2_subdev_ops lt8918_subdev_ops = {
	.video = &lt8918_video_ops,
	.pad = &lt8918_pad_ops,
};

static const struct v4l2_subdev_internal_ops lt8918_internal_ops = {
	.init_state = lt8918_init_state,
};

static int lt8918_s_ctrl(struct v4l2_ctrl *ctrl)
{
	struct lt8918 *lt = container_of(ctrl->handler, struct lt8918, ctrls);

	switch (ctrl->id) {
	case V4L2_CID_TEST_PATTERN:
		/* The driver applies the value at the next stream start, as FlagNormalMode */
		return lt->streaming ? -EBUSY : 0;
	default:
		return -EINVAL;
	}
}

static const struct v4l2_ctrl_ops lt8918_ctrl_ops = {
	.s_ctrl = lt8918_s_ctrl,
};

static int lt8918_power_on(struct device *dev)
{
	struct v4l2_subdev *sd = dev_get_drvdata(dev);
	struct lt8918 *lt = to_lt8918(sd);
	int ret;

	ret = regulator_bulk_enable(ARRAY_SIZE(lt->supplies), lt->supplies);
	if (ret)
		return ret;

	if (lt->reset) {
		/* reset_camera2() (0xffffff80088b57e0): assert, 100 ms, release, 100 ms */
		gpiod_set_value_cansleep(lt->reset, 1);
		msleep(100);
		gpiod_set_value_cansleep(lt->reset, 0);
		msleep(100);
	}

	return 0;
}

static int lt8918_power_off(struct device *dev)
{
	struct v4l2_subdev *sd = dev_get_drvdata(dev);
	struct lt8918 *lt = to_lt8918(sd);

	gpiod_set_value_cansleep(lt->reset, 1);
	regulator_bulk_disable(ARRAY_SIZE(lt->supplies), lt->supplies);
	return 0;
}

static int lt8918_parse_fwnode(struct lt8918 *lt)
{
	struct v4l2_fwnode_endpoint bus_cfg = {
		.bus_type = V4L2_MBUS_CSI2_DPHY,
	};
	struct fwnode_handle *ep;
	unsigned long freq_bitmap;
	int ret;

	ep = fwnode_graph_get_endpoint_by_id(dev_fwnode(lt->dev), 0, 0, 0);
	if (!ep)
		return dev_err_probe(lt->dev, -ENXIO, "endpoint node not found\n");

	ret = v4l2_fwnode_endpoint_alloc_parse(ep, &bus_cfg);
	fwnode_handle_put(ep);
	if (ret)
		return dev_err_probe(lt->dev, ret, "failed to parse endpoint\n");

	if (bus_cfg.bus.mipi_csi2.num_data_lanes != LT8918_NUM_LANES) {
		ret = dev_err_probe(lt->dev, -EINVAL,
				    "%u data lanes not supported\n",
				    bus_cfg.bus.mipi_csi2.num_data_lanes);
		goto out;
	}

	ret = v4l2_link_freq_to_bitmap(lt->dev, bus_cfg.link_frequencies,
				       bus_cfg.nr_of_link_frequencies,
				       lt8918_link_freqs,
				       ARRAY_SIZE(lt8918_link_freqs),
				       &freq_bitmap);
out:
	v4l2_fwnode_endpoint_free(&bus_cfg);
	return ret;
}

static int lt8918_init_controls(struct lt8918 *lt)
{
	struct v4l2_ctrl_handler *hdl = &lt->ctrls;
	struct v4l2_ctrl *ctrl;
	int ret;

	ret = v4l2_ctrl_handler_init(hdl, 3);
	if (ret)
		return ret;

	hdl->lock = &lt->lock;

	ctrl = v4l2_ctrl_new_int_menu(hdl, NULL, V4L2_CID_LINK_FREQ,
				      ARRAY_SIZE(lt8918_link_freqs) - 1, 0,
				      lt8918_link_freqs);
	if (ctrl)
		ctrl->flags |= V4L2_CTRL_FLAG_READ_ONLY;

	ctrl = v4l2_ctrl_new_std(hdl, NULL, V4L2_CID_PIXEL_RATE,
				 LT8918_PIXEL_RATE, LT8918_PIXEL_RATE, 1,
				 LT8918_PIXEL_RATE);
	if (ctrl)
		ctrl->flags |= V4L2_CTRL_FLAG_READ_ONLY;

	lt->test_pattern =
		v4l2_ctrl_new_std_menu_items(hdl, &lt8918_ctrl_ops,
					     V4L2_CID_TEST_PATTERN,
					     ARRAY_SIZE(lt8918_test_pattern_menu) - 1,
					     0, 0, lt8918_test_pattern_menu);

	if (hdl->error) {
		ret = hdl->error;
		v4l2_ctrl_handler_free(hdl);
		return ret;
	}

	lt->sd.ctrl_handler = hdl;
	return 0;
}

/* msm_sensor_match_id() with lt8918_probe_setting, then the ID read */
static int lt8918_identify(struct lt8918 *lt)
{
	u64 id;
	int ret;

	ret = lt8918_run(lt, lt8918_seq_probe, ARRAY_SIZE(lt8918_seq_probe));
	if (ret)
		return dev_err_probe(lt->dev, ret, "failed to enable I2C\n");

	msleep(LT8918_PROBE_DELAY_MS);

	/*
	 * AIS lt8918_sensor_detect_device writes the same two registers, then
	 * reads 0x0000..0x0001 and expects 0x1603.
	 */
	ret = lt8918_write_table(lt, lt8918_ais_detect_regs, ARRAY_SIZE(lt8918_ais_detect_regs));
	if (ret)
		return dev_err_probe(lt->dev, ret, "failed to enable I2C\n");

	ret = cci_read(lt->regmap, LT8918_REG_CHIP_ID, &id, NULL);
	if (ret)
		return dev_err_probe(lt->dev, ret, "failed to read chip ID\n");

	if (id != LT8918_CHIP_ID)
		return dev_err_probe(lt->dev, -ENODEV,
				     "unexpected chip ID 0x%04llx\n", id);

	return 0;
}

static int lt8918_probe(struct i2c_client *client)
{
	struct device *dev = &client->dev;
	struct lt8918 *lt;
	unsigned int i;
	int ret;

	lt = devm_kzalloc(dev, sizeof(*lt), GFP_KERNEL);
	if (!lt)
		return -ENOMEM;

	lt->dev = dev;

	ret = devm_mutex_init(dev, &lt->lock);
	if (ret)
		return ret;

	lt->regmap = devm_cci_regmap_init_i2c(client, 8);
	if (IS_ERR(lt->regmap))
		return dev_err_probe(dev, PTR_ERR(lt->regmap),
				     "failed to init regmap\n");

	ret = lt8918_parse_fwnode(lt);
	if (ret)
		return ret;

	lt->reset = devm_gpiod_get_optional(dev, "reset", GPIOD_OUT_HIGH);
	if (IS_ERR(lt->reset))
		return dev_err_probe(dev, PTR_ERR(lt->reset),
				     "failed to get reset GPIO\n");

	for (i = 0; i < ARRAY_SIZE(lt8918_supply_names); i++)
		lt->supplies[i].supply = lt8918_supply_names[i];
	ret = devm_regulator_bulk_get(dev, ARRAY_SIZE(lt->supplies),
				      lt->supplies);
	if (ret)
		return dev_err_probe(dev, ret, "failed to get supplies\n");

	v4l2_i2c_subdev_init(&lt->sd, client, &lt8918_subdev_ops);
	lt->sd.internal_ops = &lt8918_internal_ops;

	ret = lt8918_power_on(dev);
	if (ret)
		return dev_err_probe(dev, ret, "failed to power on\n");

	ret = lt8918_identify(lt);
	if (ret)
		goto err_power_off;

	ret = lt8918_init_controls(lt);
	if (ret)
		goto err_power_off;

	lt->sd.flags |= V4L2_SUBDEV_FL_HAS_DEVNODE;
	/* camss gets the link frequency from a MEDIA_ENT_F_CAM_SENSOR entity */
	lt->sd.entity.function = MEDIA_ENT_F_CAM_SENSOR;
	lt->pad.flags = MEDIA_PAD_FL_SOURCE;
	ret = media_entity_pads_init(&lt->sd.entity, 1, &lt->pad);
	if (ret)
		goto err_free_ctrls;

	lt->sd.state_lock = &lt->lock;
	ret = v4l2_subdev_init_finalize(&lt->sd);
	if (ret)
		goto err_entity;

	pm_runtime_set_active(dev);
	pm_runtime_get_noresume(dev);
	pm_runtime_enable(dev);
	pm_runtime_set_autosuspend_delay(dev, 1000);
	pm_runtime_use_autosuspend(dev);

	ret = v4l2_async_register_subdev_sensor(&lt->sd);
	if (ret) {
		dev_err_probe(dev, ret, "failed to register subdev\n");
		goto err_pm;
	}

	pm_runtime_put_autosuspend(dev);
	return 0;

err_pm:
	pm_runtime_disable(dev);
	pm_runtime_set_suspended(dev);
	pm_runtime_put_noidle(dev);
	v4l2_subdev_cleanup(&lt->sd);
err_entity:
	media_entity_cleanup(&lt->sd.entity);
err_free_ctrls:
	v4l2_ctrl_handler_free(&lt->ctrls);
err_power_off:
	lt8918_power_off(dev);
	return ret;
}

static void lt8918_remove(struct i2c_client *client)
{
	struct v4l2_subdev *sd = i2c_get_clientdata(client);
	struct lt8918 *lt = to_lt8918(sd);

	v4l2_async_unregister_subdev(sd);
	v4l2_subdev_cleanup(sd);
	media_entity_cleanup(&sd->entity);
	v4l2_ctrl_handler_free(&lt->ctrls);

	pm_runtime_disable(&client->dev);
	if (!pm_runtime_status_suspended(&client->dev))
		lt8918_power_off(&client->dev);
	pm_runtime_set_suspended(&client->dev);
}

/*
 * System resume, second part. The PM core calls this function after the
 * resume callbacks of all devices. If a stream is active, run the stream
 * start sequence again.
 *
 * A reset removes the register values of the chip. If the node has a
 * reset-gpios property, lt8918_power_on() pulses the reset line at system
 * resume. The GT6 board node has no reset-gpios property. On that board, the
 * zxw-io driver holds the reset line of the chip (camera2-reset-gpio) low
 * during system suspend. The resume callback of zxw-io releases the line.
 *
 * No device link sets the resume order of this device and zxw-io. Thus the
 * stream start sequence does not run in the resume callback of this driver.
 *
 * The PM core also calls this function when a system suspend stops before
 * the suspend callback of this device. Two conditions are possible. If zxw-io
 * did not suspend, the chip has its register values. Then the sequence runs
 * as at a second stream start. If zxw-io suspended, the reset line was low
 * and the chip has no register values. Then the sequence is necessary.
 */
static void lt8918_complete(struct device *dev)
{
	struct v4l2_subdev *sd = dev_get_drvdata(dev);
	struct lt8918 *lt = to_lt8918(sd);
	int ret;

	mutex_lock(&lt->lock);
	if (lt->streaming) {
		ret = lt8918_start(lt);
		if (ret)
			dev_err(dev, "failed to restart streaming: %d\n", ret);
	}
	mutex_unlock(&lt->lock);
}

static const struct dev_pm_ops lt8918_pm_ops = {
	.complete = pm_sleep_ptr(lt8918_complete),
	SYSTEM_SLEEP_PM_OPS(pm_runtime_force_suspend, pm_runtime_force_resume)
	RUNTIME_PM_OPS(lt8918_power_off, lt8918_power_on, NULL)
};

static const struct of_device_id lt8918_of_match[] = {
	{ .compatible = "lontium,lt8918" },
	{ }
};
MODULE_DEVICE_TABLE(of, lt8918_of_match);

static struct i2c_driver lt8918_i2c_driver = {
	.driver = {
		.name = "lt8918",
		.of_match_table = lt8918_of_match,
		.pm = pm_ptr(&lt8918_pm_ops),
	},
	.probe = lt8918_probe,
	.remove = lt8918_remove,
};
module_i2c_driver(lt8918_i2c_driver);

MODULE_DESCRIPTION("Lontium LT8918 BT601 to MIPI CSI-2 bridge driver");
MODULE_LICENSE("GPL");
