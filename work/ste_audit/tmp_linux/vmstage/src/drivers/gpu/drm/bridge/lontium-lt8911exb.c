// SPDX-License-Identifier: GPL-2.0
/*
 * Lontium LT8911EXB MIPI DSI to eDP bridge driver
 *
 * Based on the lontium-lt8911exb driver of the framarchy project
 * (https://github.com/lachieh/framarchy, GPL-2.0), which takes its register
 * sequences from the Lontium reference driver (Topband, shenhaibo, v1.1.0,
 * 2019). The AUX channel FIFO handling follows the SpacemiT LT8911EXB
 * driver (GPL-2.0).
 *
 * The register programming sequence is the same as the sequence of the vendor
 * kernel and boot firmware of the GT6 head unit (SM6125). They write the
 * same values. The chip must receive DSI video before the driver configures
 * it. Thus the driver does all the setup in atomic_enable, after the DSI
 * host starts the video.
 */

#include <linux/debugfs.h>
#include <linux/delay.h>
#include <linux/gpio/consumer.h>
#include <linux/i2c.h>
#include <linux/media-bus-format.h>
#include <linux/module.h>
#include <linux/mutex.h>
#include <linux/of.h>
#include <linux/of_graph.h>
#include <linux/regmap.h>
#include <linux/regulator/consumer.h>
#include <linux/seq_file.h>
#include <linux/slab.h>
#include <linux/string.h>

#include <drm/display/drm_dp_aux_bus.h>
#include <drm/display/drm_dp_helper.h>
#include <drm/drm_atomic_helper.h>
#include <drm/drm_bridge.h>
#include <drm/drm_mipi_dsi.h>
#include <drm/drm_of.h>
#include <drm/drm_print.h>

#define LT8911EXB_PAGE_CONTROL		0xff

/* Register address = page << 8 | offset. The regmap range decodes it. */
#define LT8911EXB_REG(page, off)	(((page) << 8) | (off))

/* Page 0x81: system control / soft resets */
#define REG_CHIP_ID0			LT8911EXB_REG(0x81, 0x00)
#define REG_PCR_RESET			LT8911EXB_REG(0x81, 0x03)
#define REG_AUX_RESET			LT8911EXB_REG(0x81, 0x07)
#define REG_CLK_ENABLE			LT8911EXB_REG(0x81, 0x08)
#define REG_VIDEO_CHECK_RESET		LT8911EXB_REG(0x81, 0x09)
#define REG_TX_RESET			LT8911EXB_REG(0x81, 0x0a)
/* Page 0x85: frequency meter and video check */
#define REG_EDP_LANES			LT8911EXB_REG(0x85, 0x1a)
#define REG_BYTECLK_STATUS		LT8911EXB_REG(0x85, 0x50)
#define REG_BYTECLK0			LT8911EXB_REG(0x85, 0x4d)
#define REG_VTOTAL_MEAS_H		LT8911EXB_REG(0x85, 0x76)
#define REG_VTOTAL_MEAS_L		LT8911EXB_REG(0x85, 0x77)
#define REG_SCRAMBLE			LT8911EXB_REG(0x85, 0xa1)
/* Page 0x87: TX PLL */
#define REG_TXPLL_STATUS		LT8911EXB_REG(0x87, 0x37)
#define  TXPLL_LOCKED			BIT(1)
/* Page 0xa6: AUX channel FIFO */
#define REG_AUX_STATUS			LT8911EXB_REG(0xa6, 0x25)
#define  AUX_STATUS_DONE_MASK		0x0f
#define  AUX_STATUS_DONE		0x0c
#define REG_AUX_MODE			LT8911EXB_REG(0xa6, 0x2a)
#define REG_AUX_FIFO			LT8911EXB_REG(0xa6, 0x2b)
#define REG_AUX_START			LT8911EXB_REG(0xa6, 0x2c)
#define REG_AUX_REPLY_INFO		LT8911EXB_REG(0xa6, 0x39)
/* Page 0xa8: eDP TX main stream attributes */
#define REG_VIDEO_MUTE			LT8911EXB_REG(0xa8, 0x2d)
#define REG_PATTERN_MODE		LT8911EXB_REG(0xa8, 0x24)
#define REG_PATTERN_COLOR		LT8911EXB_REG(0xa8, 0x25)
#define REG_VIDEO_SOURCE		LT8911EXB_REG(0xa8, 0x27)
/* Page 0xac: link training */
#define REG_LT_CTRL			LT8911EXB_REG(0xac, 0x00)
#define REG_LT_RESULT			LT8911EXB_REG(0xac, 0x82)
#define  LT_RESULT_DONE			BIT(5)
#define  LT_RESULT_MASK			0x1f
#define  LT_RESULT_OK			0x1e
#define REG_LT_RATE			LT8911EXB_REG(0xac, 0x83)
#define REG_LT_COUNT			LT8911EXB_REG(0xac, 0x84)
/* Page 0xd0: MIPI RX */
#define REG_MIPI_LANES			LT8911EXB_REG(0xd0, 0x00)
#define REG_PCR_M			LT8911EXB_REG(0xd0, 0x26)
#define REG_PCR_STATUS			LT8911EXB_REG(0xd0, 0x87)
#define  PCR_STABLE			BIT(4)

#define LT8911EXB_AUX_MAX_BYTES		16
#define LT8911EXB_VTOTAL_TOLERANCE	5

/* TX swing tables of the vendor driver, indexed by the swing level. */
static const u8 lt8911exb_swing1[] = {
	0x83, 0x82, 0x82, 0x82, 0x82, 0x82, 0x82, 0x82, 0x81, 0x80, 0x80, 0x80, 0x80,
};

static const u8 lt8911exb_swing2[] = {
	0x00, 0xe0, 0xc0, 0xa0, 0x80, 0x40, 0x20, 0x00, 0x00, 0xe0, 0xc0, 0xa0, 0x80,
};

#define LT8911EXB_SWING_DEFAULT		6

enum lt8911exb_init_mode {
	LT8911EXB_INIT_SOFT_RESET,
	LT8911EXB_INIT_HANDOFF,
	LT8911EXB_INIT_GPIO_RESET,
};

static const char * const lt8911exb_init_modes[] = {
	[LT8911EXB_INIT_SOFT_RESET] = "soft-reset",
	[LT8911EXB_INIT_HANDOFF] = "handoff",
	[LT8911EXB_INIT_GPIO_RESET] = "gpio-reset",
};

static bool test_pattern;
module_param(test_pattern, bool, 0444);
MODULE_PARM_DESC(test_pattern, "Show the built-in test pattern instead of the DSI input");

static char *init_mode;
module_param(init_mode, charp, 0444);
MODULE_PARM_DESC(init_mode,
		 "Override lontium,init-mode: soft-reset, handoff or gpio-reset");

struct lt8911exb_timing {
	u16 hact, hfp, hs, hbp, htotal;
	u16 vact, vfp, vs, vbp, vtotal;
	u32 pclk_10khz;
};

struct lt8911exb {
	struct drm_bridge bridge;
	struct device *dev;
	struct regmap *regmap;
	struct mipi_dsi_device *dsi;
	struct drm_bridge *next_bridge;
	struct gpio_desc *reset_gpio;
	struct gpio_desc *enable_gpio;
	struct drm_dp_aux aux;

	/* Lets only one of chip programming, AUX transfers or debugfs dump run. */
	struct mutex lock;
	int io_err;

	enum lt8911exb_init_mode init_mode;
	u32 swing_level;
	unsigned int dsi_lanes;
	bool test_pattern;
	bool scramble;
};

static const struct regmap_range_cfg lt8911exb_range = {
	.name = "lt8911exb",
	.range_min = 0x0000,
	.range_max = 0xffff,
	.selector_reg = LT8911EXB_PAGE_CONTROL,
	.selector_mask = 0xff,
	.selector_shift = 0,
	.window_start = 0,
	.window_len = 0x100,
};

static const struct regmap_config lt8911exb_regmap_config = {
	.reg_bits = 8,
	.val_bits = 8,
	.ranges = &lt8911exb_range,
	.num_ranges = 1,
	/* Some registers are FIFOs or triggers that clear automatically. */
	.cache_type = REGCACHE_NONE,
	.max_register = 0xffff,
};

static struct lt8911exb *bridge_to_lt8911exb(struct drm_bridge *bridge)
{
	return container_of(bridge, struct lt8911exb, bridge);
}

static struct lt8911exb *aux_to_lt8911exb(struct drm_dp_aux *aux)
{
	return container_of(aux, struct lt8911exb, aux);
}

/*
 * Register helpers for the long programming sequences. ctx->io_err keeps
 * the first I/O error, and the helpers skip all accesses after it. Thus
 * the caller can check a sequence one time at its end. The caller holds
 * ctx->lock.
 */
static void lt_w(struct lt8911exb *ctx, unsigned int reg, unsigned int val)
{
	int ret;

	if (ctx->io_err)
		return;
	ret = regmap_write(ctx->regmap, reg, val);
	if (ret) {
		ctx->io_err = ret;
		dev_err(ctx->dev, "write %04x failed: %d\n", reg, ret);
	}
}

static unsigned int lt_r(struct lt8911exb *ctx, unsigned int reg)
{
	unsigned int val = 0;
	int ret;

	if (ctx->io_err)
		return 0;
	ret = regmap_read(ctx->regmap, reg, &val);
	if (ret) {
		ctx->io_err = ret;
		dev_err(ctx->dev, "read %04x failed: %d\n", reg, ret);
		return 0;
	}
	return val;
}

static void lt_seq(struct lt8911exb *ctx, const struct reg_sequence *seq,
		   int num)
{
	int ret;

	if (ctx->io_err)
		return;
	ret = regmap_multi_reg_write(ctx->regmap, seq, num);
	if (ret) {
		ctx->io_err = ret;
		dev_err(ctx->dev, "register sequence failed: %d\n", ret);
	}
}

static void lt8911exb_mode_to_timing(const struct drm_display_mode *mode,
				     struct lt8911exb_timing *t)
{
	t->hact = mode->hdisplay;
	t->hfp = mode->hsync_start - mode->hdisplay;
	t->hs = mode->hsync_end - mode->hsync_start;
	t->hbp = mode->htotal - mode->hsync_end;
	t->htotal = mode->htotal;
	t->vact = mode->vdisplay;
	t->vfp = mode->vsync_start - mode->vdisplay;
	t->vs = mode->vsync_end - mode->vsync_start;
	t->vbp = mode->vtotal - mode->vsync_end;
	t->vtotal = mode->vtotal;
	/*
	 * The vendor driver keeps the pixel clock in 10 kHz units and changes
	 * the scale of its static table at each call. This driver calculates
	 * the clock from the mode, so each enable gives the same value.
	 */
	t->pclk_10khz = mode->clock / 10;
}

/* ---------------------------------------------------------------------- */
/* AUX channel                                                            */
/* ---------------------------------------------------------------------- */

static void lt8911exb_aux_reset(struct lt8911exb *ctx)
{
	static const struct reg_sequence seq[] = {
		{ REG_AUX_RESET, 0xfe }, { REG_AUX_RESET, 0xff },
		{ REG_TX_RESET, 0xfc }, { REG_TX_RESET, 0xfe },
	};

	regmap_multi_reg_write(ctx->regmap, seq, ARRAY_SIZE(seq));
}

/*
 * One AUX request through the page 0xa6 FIFO. The FIFO receives a request
 * header (command << 4 | address[19:16]), address[15:8], address[7:0],
 * length - 1 and, for writes, the payload. A write to 0xa62c starts the
 * transfer. For reads, the first FIFO byte is the reply header, and the
 * payload comes after it. The caller holds ctx->lock.
 */
static ssize_t lt8911exb_aux_xfer(struct lt8911exb *ctx,
				  struct drm_dp_aux_msg *msg)
{
	u8 request = msg->request & ~DP_AUX_I2C_MOT;
	bool native = msg->request & DP_AUX_NATIVE_WRITE;
	bool is_read = msg->request & DP_AUX_I2C_READ;
	u8 *buf = msg->buffer;
	unsigned int val, info;
	size_t i;
	int ret;

	if (request != DP_AUX_NATIVE_READ && request != DP_AUX_NATIVE_WRITE &&
	    request != DP_AUX_I2C_READ && request != DP_AUX_I2C_WRITE)
		return -EOPNOTSUPP;
	if (msg->size > LT8911EXB_AUX_MAX_BYTES)
		return -EINVAL;

	/*
	 * The FIFO protocol always has a length byte. Thus the FIFO cannot
	 * send an address-only transaction (I2C start/stop). Acknowledge it
	 * and send nothing on the bus. The next data transfer sends the
	 * address and the MOT bit.
	 */
	if (!msg->size) {
		msg->reply = native ? DP_AUX_NATIVE_REPLY_ACK : DP_AUX_I2C_REPLY_ACK;
		return 0;
	}

	ret = regmap_write(ctx->regmap, REG_LT_CTRL, 0x20);
	if (!ret)
		ret = regmap_write(ctx->regmap, REG_AUX_MODE, 0x01);
	if (!ret)
		ret = regmap_write(ctx->regmap, REG_AUX_FIFO,
				   (msg->request << 4) | ((msg->address >> 16) & 0x0f));
	if (!ret)
		ret = regmap_write(ctx->regmap, REG_AUX_FIFO,
				   (msg->address >> 8) & 0xff);
	if (!ret)
		ret = regmap_write(ctx->regmap, REG_AUX_FIFO, msg->address & 0xff);
	if (!ret)
		ret = regmap_write(ctx->regmap, REG_AUX_FIFO, msg->size - 1);
	for (i = 0; !ret && !is_read && i < msg->size; i++)
		ret = regmap_write(ctx->regmap, REG_AUX_FIFO, buf[i]);
	if (!ret)
		ret = regmap_write(ctx->regmap, REG_AUX_START, 0x00);
	if (ret)
		return ret;

	/* Fixed wait times of the vendor DpcdRead()/DpcdWrite(). */
	msleep(is_read ? 50 : 20);

	ret = regmap_read(ctx->regmap, REG_AUX_STATUS, &val);
	if (ret)
		return ret;
	if ((val & AUX_STATUS_DONE_MASK) != AUX_STATUS_DONE) {
		dev_dbg(ctx->dev, "AUX %x@%05x: no reply (status %02x)\n",
			msg->request, msg->address, val);
		lt8911exb_aux_reset(ctx);
		return -ETIMEDOUT;
	}

	if (!is_read) {
		msg->reply = native ? DP_AUX_NATIVE_REPLY_ACK : DP_AUX_I2C_REPLY_ACK;
		return msg->size;
	}

	ret = regmap_read(ctx->regmap, REG_AUX_REPLY_INFO, &info);
	if (ret)
		return ret;
	ret = regmap_read(ctx->regmap, REG_AUX_FIFO, &val);
	if (ret)
		return ret;
	dev_dbg(ctx->dev, "AUX %x@%05x: reply %02x info %02x\n",
		msg->request, msg->address, val, info);

	msg->reply = (val >> 4) & 0x0f;
	if (msg->reply != DP_AUX_NATIVE_REPLY_ACK)
		return 0;

	for (i = 0; i < msg->size; i++) {
		ret = regmap_read(ctx->regmap, REG_AUX_FIFO, &val);
		if (ret)
			return ret;
		buf[i] = val;
	}

	return msg->size;
}

static ssize_t lt8911exb_aux_transfer(struct drm_dp_aux *aux,
				      struct drm_dp_aux_msg *msg)
{
	struct lt8911exb *ctx = aux_to_lt8911exb(aux);
	ssize_t ret;

	mutex_lock(&ctx->lock);
	ret = lt8911exb_aux_xfer(ctx, msg);
	mutex_unlock(&ctx->lock);

	return ret;
}

/* Native DPCD read of one byte. The caller holds ctx->lock. */
static int lt8911exb_dpcd_readb(struct lt8911exb *ctx, unsigned int addr,
				u8 *val)
{
	struct drm_dp_aux_msg msg = {
		.address = addr,
		.request = DP_AUX_NATIVE_READ,
		.buffer = val,
		.size = 1,
	};
	ssize_t ret;

	ret = lt8911exb_aux_xfer(ctx, &msg);
	if (ret < 0)
		return ret;
	if (ret != 1 || msg.reply != DP_AUX_NATIVE_REPLY_ACK)
		return -EIO;
	return 0;
}

/* ---------------------------------------------------------------------- */
/* Programming sequence                                                    */
/* ---------------------------------------------------------------------- */

/* Register level soft resets. Each reset ends in the released state. */
static void lt8911exb_soft_reset(struct lt8911exb *ctx)
{
	static const struct reg_sequence seq[] = {
		{ REG_CLK_ENABLE, 0x7f },
		{ LT8911EXB_REG(0x81, 0x05), 0x06 },
		{ REG_PCR_RESET, 0x7b }, { REG_PCR_RESET, 0xff },
		{ REG_VIDEO_CHECK_RESET, 0xfc }, { REG_VIDEO_CHECK_RESET, 0xfd },
		{ REG_TX_RESET, 0xfc }, { REG_TX_RESET, 0xfe },
	};

	lt_seq(ctx, seq, ARRAY_SIZE(seq));
}

/* eDP TX main stream attributes (vendor LT8911EXB_eDP_Video_cfg). */
static void lt8911exb_edp_video_cfg(struct lt8911exb *ctx,
				    const struct lt8911exb_timing *t)
{
	const struct reg_sequence seq[] = {
		{ REG_VIDEO_MUTE, 0x88 },
		{ LT8911EXB_REG(0xa8, 0x05), t->htotal >> 8 },
		{ LT8911EXB_REG(0xa8, 0x06), t->htotal & 0xff },
		{ LT8911EXB_REG(0xa8, 0x07), (t->hs + t->hbp) >> 8 },
		{ LT8911EXB_REG(0xa8, 0x08), (t->hs + t->hbp) & 0xff },
		{ LT8911EXB_REG(0xa8, 0x09), t->hs >> 8 },
		{ LT8911EXB_REG(0xa8, 0x0a), t->hs & 0xff },
		{ LT8911EXB_REG(0xa8, 0x0b), t->hact >> 8 },
		{ LT8911EXB_REG(0xa8, 0x0c), t->hact & 0xff },
		{ LT8911EXB_REG(0xa8, 0x0d), t->vtotal >> 8 },
		{ LT8911EXB_REG(0xa8, 0x0e), t->vtotal & 0xff },
		{ LT8911EXB_REG(0xa8, 0x11), (t->vs + t->vbp) >> 8 },
		{ LT8911EXB_REG(0xa8, 0x12), (t->vs + t->vbp) & 0xff },
		{ LT8911EXB_REG(0xa8, 0x14), t->vs & 0xff },
		{ LT8911EXB_REG(0xa8, 0x15), t->vact >> 8 },
		{ LT8911EXB_REG(0xa8, 0x16), t->vact & 0xff },
	};

	lt_seq(ctx, seq, ARRAY_SIZE(seq));
}

/* MIPI RX timing (vendor LT8911EXB_MIPI_Video_Timing). */
static void lt8911exb_mipi_video_timing(struct lt8911exb *ctx,
					const struct lt8911exb_timing *t)
{
	const struct reg_sequence seq[] = {
		{ LT8911EXB_REG(0xd0, 0x0d), t->vtotal >> 8 },
		{ LT8911EXB_REG(0xd0, 0x0e), t->vtotal & 0xff },
		{ LT8911EXB_REG(0xd0, 0x0f), t->vact >> 8 },
		{ LT8911EXB_REG(0xd0, 0x10), t->vact & 0xff },
		{ LT8911EXB_REG(0xd0, 0x11), t->htotal >> 8 },
		{ LT8911EXB_REG(0xd0, 0x12), t->htotal & 0xff },
		{ LT8911EXB_REG(0xd0, 0x13), t->hact >> 8 },
		{ LT8911EXB_REG(0xd0, 0x14), t->hact & 0xff },
		{ LT8911EXB_REG(0xd0, 0x15), t->vs & 0xff },
		{ LT8911EXB_REG(0xd0, 0x16), t->hs & 0xff },
		{ LT8911EXB_REG(0xd0, 0x17), t->vfp >> 8 },
		{ LT8911EXB_REG(0xd0, 0x18), t->vfp & 0xff },
		{ LT8911EXB_REG(0xd0, 0x19), t->hfp >> 8 },
		{ LT8911EXB_REG(0xd0, 0x1a), t->hfp & 0xff },
	};

	lt_seq(ctx, seq, ARRAY_SIZE(seq));
}

static const struct reg_sequence lt8911exb_init_seq1[] = {
	{ REG_CLK_ENABLE, 0x7f },
	{ LT8911EXB_REG(0x81, 0x49), 0xff },
	{ LT8911EXB_REG(0x82, 0x5a), 0x0e },
	{ LT8911EXB_REG(0x81, 0x05), 0x06 },
	{ LT8911EXB_REG(0x81, 0x43), 0x00 },
	{ LT8911EXB_REG(0x81, 0x44), 0x1f },
	{ LT8911EXB_REG(0x81, 0x45), 0xf7 },
	{ LT8911EXB_REG(0x81, 0x46), 0xf6 },
	{ LT8911EXB_REG(0x81, 0x49), 0x7f },
	{ LT8911EXB_REG(0x82, 0x12), 0x33 },
	/* MIPI RX analog */
	{ LT8911EXB_REG(0x82, 0x32), 0x51 },
	{ LT8911EXB_REG(0x82, 0x35), 0x22 },
	{ LT8911EXB_REG(0x82, 0x3a), 0x77 },
	{ LT8911EXB_REG(0x82, 0x3b), 0x77 },
	{ LT8911EXB_REG(0x82, 0x4c), 0x0c },
	{ LT8911EXB_REG(0x82, 0x4d), 0x00 },
	/* De-SSC / PCR PLL analog */
	{ LT8911EXB_REG(0x82, 0x6a), 0x40 },
	{ LT8911EXB_REG(0x82, 0x6b), 0x40 },
};

static const struct reg_sequence lt8911exb_dessc_seq[] = {
	{ LT8911EXB_REG(0x85, 0xa9), 0x31 },
	{ LT8911EXB_REG(0x85, 0xaa), 0x17 },
	{ LT8911EXB_REG(0x85, 0xab), 0xba },
	{ LT8911EXB_REG(0x85, 0xac), 0xe1 },
	{ LT8911EXB_REG(0x85, 0xad), 0x47 },
	{ LT8911EXB_REG(0x85, 0xae), 0x01 },
	{ LT8911EXB_REG(0x85, 0xae), 0x11 },
	{ LT8911EXB_REG(0x85, 0xc0), 0x01 },
	{ LT8911EXB_REG(0x85, 0xb0), 0x00 },
};

/* MIPI RX digital. The code sets 0xd000 (lane count) and 0xd026 (PCR M). */
static const struct reg_sequence lt8911exb_mipi_rx_seq[] = {
	{ LT8911EXB_REG(0xd0, 0x02), 0x08 },
	{ LT8911EXB_REG(0xd0, 0x08), 0x00 },
	{ LT8911EXB_REG(0xd0, 0x0c), 0x80 },
	{ LT8911EXB_REG(0xd0, 0x1c), 0x80 },
	{ LT8911EXB_REG(0xd0, 0x24), 0x70 },
	{ LT8911EXB_REG(0xd0, 0x31), 0x0a },
	{ LT8911EXB_REG(0xd0, 0x25), 0x90 },
	{ LT8911EXB_REG(0xd0, 0x2a), 0x3a },
	{ LT8911EXB_REG(0xd0, 0x21), 0x4f },
	{ LT8911EXB_REG(0xd0, 0x22), 0xff },
	{ LT8911EXB_REG(0xd0, 0x0a), 0x02 },
	{ LT8911EXB_REG(0xd0, 0x38), 0x02 },
	{ LT8911EXB_REG(0xd0, 0x39), 0x04 },
	{ LT8911EXB_REG(0xd0, 0x3a), 0x08 },
	{ LT8911EXB_REG(0xd0, 0x3b), 0x10 },
	{ LT8911EXB_REG(0xd0, 0x3f), 0x04 },
	{ LT8911EXB_REG(0xd0, 0x40), 0x08 },
	{ LT8911EXB_REG(0xd0, 0x41), 0x10 },
	{ LT8911EXB_REG(0xd0, 0x42), 0x60 },
	{ LT8911EXB_REG(0xd0, 0x1e), 0x0a },
	{ LT8911EXB_REG(0xd0, 0x23), 0xf0 },
	{ LT8911EXB_REG(0xd0, 0x2b), 0x80 },
};

/* TX PLL setup until the lock poll. */
static const struct reg_sequence lt8911exb_txpll_seq[] = {
	{ REG_PCR_RESET, 0x7b },
	{ REG_PCR_RESET, 0xff },
	{ LT8911EXB_REG(0x87, 0x19), 0x31 },
	{ LT8911EXB_REG(0x87, 0x1a), 0x1b },
	{ LT8911EXB_REG(0x87, 0x1b), 0x00 },
	{ LT8911EXB_REG(0x87, 0x1c), 0x00 },
	{ LT8911EXB_REG(0x82, 0x09), 0x00 },
	{ LT8911EXB_REG(0x82, 0x02), 0x42 },
	{ LT8911EXB_REG(0x82, 0x03), 0x00 },
	{ LT8911EXB_REG(0x82, 0x03), 0x01 },
	{ LT8911EXB_REG(0x82, 0x0a), 0x1b },
	{ LT8911EXB_REG(0x82, 0x04), 0x2a },
	{ LT8911EXB_REG(0x87, 0x0c), 0x10 },
	{ REG_VIDEO_CHECK_RESET, 0xfc },
	{ REG_VIDEO_CHECK_RESET, 0xfd },
	{ LT8911EXB_REG(0x87, 0x0c), 0x11 },
	{ LT8911EXB_REG(0x87, 0x13), 0x83 },
	{ LT8911EXB_REG(0x87, 0x14), 0x41 },
	{ LT8911EXB_REG(0x87, 0x16), 0x0a },
	{ LT8911EXB_REG(0x87, 0x18), 0x0a },
	{ LT8911EXB_REG(0x87, 0x19), 0x33 },
};

static const struct reg_sequence lt8911exb_txpll_locked_seq[] = {
	{ LT8911EXB_REG(0x87, 0x1a), 0x36 },
	{ LT8911EXB_REG(0x82, 0x0a), 0x36 },
	{ LT8911EXB_REG(0x82, 0x04), 0x3a },
};

static const struct reg_sequence lt8911exb_txpll_retry_seq[] = {
	{ REG_VIDEO_CHECK_RESET, 0xfc },
	{ REG_VIDEO_CHECK_RESET, 0xfd },
	{ LT8911EXB_REG(0x87, 0x0c), 0x10 },
	{ LT8911EXB_REG(0x87, 0x0c), 0x11 },
};

static const struct reg_sequence lt8911exb_txphy_seq[] = {
	{ REG_AUX_RESET, 0xfe },
	{ REG_AUX_RESET, 0xff },
	{ REG_TX_RESET, 0xfc },
	{ REG_TX_RESET, 0xfe },
	{ LT8911EXB_REG(0x82, 0x11), 0x00 },
	{ LT8911EXB_REG(0x82, 0x13), 0x10 },
	{ LT8911EXB_REG(0x82, 0x14), 0x0c },
	{ LT8911EXB_REG(0x82, 0x14), 0x08 },
	{ LT8911EXB_REG(0x82, 0x13), 0x20 },
	{ LT8911EXB_REG(0x82, 0x0e), 0x35 },
};

static const struct reg_sequence lt8911exb_pattern_seq[] = {
	{ REG_PATTERN_MODE, 0x50 },
	{ REG_PATTERN_COLOR, 0x70 },
	{ REG_VIDEO_SOURCE, 0x50 },
};

static const struct reg_sequence lt8911exb_edp_tx_seq[] = {
	{ LT8911EXB_REG(0xa8, 0x17), 0x10 },
	{ LT8911EXB_REG(0xa8, 0x18), 0x20 },
	{ LT8911EXB_REG(0xa0, 0x00), 0x00 },
	{ LT8911EXB_REG(0xa0, 0x01), 0x80 },
};

/* Vendor LT8911EXB_init: MIPI RX, PCR, TX PLL and TX PHY setup. */
static void lt8911exb_chip_init(struct lt8911exb *ctx,
				const struct lt8911exb_timing *t)
{
	unsigned int postdiv, pcr_m;
	int i;

	lt_seq(ctx, lt8911exb_init_seq1, ARRAY_SIZE(lt8911exb_init_seq1));

	if (t->pclk_10khz < 8800) {
		lt_w(ctx, LT8911EXB_REG(0x82, 0x6e), 0x82);
		postdiv = 8;
	} else {
		lt_w(ctx, LT8911EXB_REG(0x82, 0x6e), 0x81);
		postdiv = 4;
	}
	pcr_m = ((t->pclk_10khz & 0xffff) * postdiv / 2500) & 0xff;

	lt_seq(ctx, lt8911exb_dessc_seq, ARRAY_SIZE(lt8911exb_dessc_seq));

	/* 0 selects 4 lanes. */
	lt_w(ctx, REG_MIPI_LANES, ctx->dsi_lanes % 4);
	lt_seq(ctx, lt8911exb_mipi_rx_seq, ARRAY_SIZE(lt8911exb_mipi_rx_seq));
	lt_w(ctx, REG_PCR_M, ctx->test_pattern ? (pcr_m | 0x80) : pcr_m);

	lt8911exb_mipi_video_timing(ctx, t);

	lt_seq(ctx, lt8911exb_txpll_seq, ARRAY_SIZE(lt8911exb_txpll_seq));

	for (i = 0; i < 5; i++) {
		usleep_range(5000, 6000);
		if (lt_r(ctx, REG_TXPLL_STATUS) & TXPLL_LOCKED) {
			lt_seq(ctx, lt8911exb_txpll_locked_seq,
			       ARRAY_SIZE(lt8911exb_txpll_locked_seq));
			break;
		}
		lt_seq(ctx, lt8911exb_txpll_retry_seq,
		       ARRAY_SIZE(lt8911exb_txpll_retry_seq));
	}
	if (i == 5)
		dev_warn(ctx->dev, "TX PLL not locked\n");
	else
		dev_dbg(ctx->dev, "TX PLL locked\n");

	lt_seq(ctx, lt8911exb_txphy_seq, ARRAY_SIZE(lt8911exb_txphy_seq));

	if (ctx->test_pattern)
		lt_seq(ctx, lt8911exb_pattern_seq,
		       ARRAY_SIZE(lt8911exb_pattern_seq));
	else
		lt_w(ctx, REG_VIDEO_SOURCE, 0x10);

	lt_seq(ctx, lt8911exb_edp_tx_seq, ARRAY_SIZE(lt8911exb_edp_tx_seq));
}

/* Vendor LT8911EX_link_train: start hardware link training. */
static void lt8911exb_link_train(struct lt8911exb *ctx)
{
	const struct reg_sequence seq[] = {
		{ REG_SCRAMBLE, ctx->scramble ? 0x82 : 0x02 },
		{ REG_LT_CTRL, 0x60 },
		{ REG_AUX_MODE, 0x00 },
		{ REG_AUX_RESET, 0xfe },
		{ REG_AUX_RESET, 0xff },
		{ REG_TX_RESET, 0xfc },
		{ REG_TX_RESET, 0xfe },
		/* Two eDP lanes. The training finds the link rate. */
		{ REG_EDP_LANES, 0x02 },
		{ REG_LT_CTRL, 0x64 },
		{ LT8911EXB_REG(0xac, 0x01), 0x0a },
		{ LT8911EXB_REG(0xac, 0x0c), 0x85 },
		{ LT8911EXB_REG(0xac, 0x0c), 0xc5 },
	};

	lt_seq(ctx, seq, ARRAY_SIZE(seq));
}

/* Vendor LT8911EX_TxSwingPreSet. */
static void lt8911exb_tx_swing(struct lt8911exb *ctx)
{
	const struct reg_sequence seq[] = {
		{ LT8911EXB_REG(0x82, 0x22), lt8911exb_swing1[ctx->swing_level] },
		{ LT8911EXB_REG(0x82, 0x23), lt8911exb_swing2[ctx->swing_level] },
		{ LT8911EXB_REG(0x82, 0x24), 0x80 },
		{ LT8911EXB_REG(0x82, 0x25), 0x00 },
		{ LT8911EXB_REG(0x82, 0x26), lt8911exb_swing1[ctx->swing_level] },
		{ LT8911EXB_REG(0x82, 0x27), lt8911exb_swing2[ctx->swing_level] },
		{ LT8911EXB_REG(0x82, 0x28), 0x80 },
		{ LT8911EXB_REG(0x82, 0x29), 0x00 },
	};

	lt_seq(ctx, seq, ARRAY_SIZE(seq));
}

static bool lt8911exb_link_ok(unsigned int result)
{
	return (result & LT_RESULT_DONE) &&
	       (result & LT_RESULT_MASK) == LT_RESULT_OK;
}

/* Vendor LT8911EXB_LinkTrainResultCheck: poll, train again if it fails. */
static void lt8911exb_link_train_check(struct lt8911exb *ctx)
{
	static const struct reg_sequence retrain1[] = {
		{ REG_LT_CTRL, 0x00 },
		{ LT8911EXB_REG(0xac, 0x01), 0x0a },
		{ LT8911EXB_REG(0xac, 0x14), 0x80 },
		{ LT8911EXB_REG(0xac, 0x14), 0x81 },
	};
	unsigned int val;
	int i;

	for (i = 0; i < 10; i++) {
		val = lt_r(ctx, REG_LT_RESULT);
		if (ctx->io_err)
			return;
		if (val & LT_RESULT_DONE) {
			if (lt8911exb_link_ok(val)) {
				dev_dbg(ctx->dev, "link training done: %02x\n", val);
			} else {
				dev_warn(ctx->dev, "link training failed: %02x\n", val);
				lt_seq(ctx, retrain1, ARRAY_SIZE(retrain1));
				msleep(50);
				lt_w(ctx, LT8911EXB_REG(0xac, 0x14), 0x84);
				msleep(50);
				lt_w(ctx, LT8911EXB_REG(0xac, 0x14), 0xc0);
			}
			return;
		}
		msleep(100);
	}
	dev_warn(ctx->dev, "link training did not finish\n");
}

/* Vendor LT8911EX_link_train_result: wait for the result and show it. */
static bool lt8911exb_link_train_result(struct lt8911exb *ctx)
{
	unsigned int val = 0;
	int i;

	for (i = 0; i < 10; i++) {
		val = lt_r(ctx, REG_LT_RESULT);
		if (ctx->io_err)
			return false;
		if (val & LT_RESULT_DONE)
			break;
		msleep(100);
	}

	dev_info(ctx->dev, "eDP link %s (%02x): rate %02x, lanes %u\n",
		 lt8911exb_link_ok(val) ? "up" : "down", val,
		 lt_r(ctx, REG_LT_RATE), lt_r(ctx, REG_LT_COUNT));

	return lt8911exb_link_ok(val);
}

/*
 * Vendor LT8911EXB_video_check: start the measurement of the DSI input again
 * and return the measured vtotal.
 */
static unsigned int lt8911exb_video_check(struct lt8911exb *ctx)
{
	const struct reg_sequence seq[] = {
		{ LT8911EXB_REG(0x85, 0x1d), 0x00 },
		{ LT8911EXB_REG(0x85, 0x40), 0xf7 },
		{ LT8911EXB_REG(0x85, 0x41), 0x30 },
		{ REG_SCRAMBLE, ctx->scramble ? 0x82 : 0x02 },
		{ REG_VIDEO_CHECK_RESET, 0x7d },
		{ REG_VIDEO_CHECK_RESET, 0xfd },
	};
	unsigned int byteclk = 0, vtotal, hact, vact;

	lt_seq(ctx, seq, ARRAY_SIZE(seq));
	msleep(200);

	if (lt_r(ctx, REG_BYTECLK_STATUS) == 0x03)
		byteclk = (lt_r(ctx, REG_BYTECLK0) << 16) |
			  (lt_r(ctx, REG_BYTECLK0 + 1) << 8) |
			  lt_r(ctx, REG_BYTECLK0 + 2);
	else
		dev_warn(ctx->dev, "DSI byte clock not stable\n");

	vtotal = (lt_r(ctx, REG_VTOTAL_MEAS_H) << 8) | lt_r(ctx, REG_VTOTAL_MEAS_L);
	hact = ((lt_r(ctx, LT8911EXB_REG(0xd0, 0x82)) << 8) |
		lt_r(ctx, LT8911EXB_REG(0xd0, 0x83))) / 3;
	vact = (lt_r(ctx, LT8911EXB_REG(0xd0, 0x85)) << 8) |
	       lt_r(ctx, LT8911EXB_REG(0xd0, 0x86));

	dev_info(ctx->dev, "DSI input: byte clock %u, vtotal %u, hact %u, vact %u\n",
		 byteclk, vtotal, hact, vact);

	return vtotal;
}

/* Vendor PCR_Status. */
static bool lt8911exb_pcr_status(struct lt8911exb *ctx)
{
	unsigned int val = lt_r(ctx, REG_PCR_STATUS);

	dev_info(ctx->dev, "PCR clock %s (%02x)\n",
		 (val & PCR_STABLE) ? "stable" : "unstable", val);
	return val & PCR_STABLE;
}

static bool lt8911exb_vtotal_ok(unsigned int measured,
				const struct lt8911exb_timing *t)
{
	int diff = (int)measured - (int)t->vtotal;

	return diff > -LT8911EXB_VTOTAL_TOLERANCE &&
	       diff < LT8911EXB_VTOTAL_TOLERANCE;
}

/* Full programming from the mode (soft-reset and gpio-reset paths). */
static int lt8911exb_full_init(struct lt8911exb *ctx,
			       const struct lt8911exb_timing *t)
{
	u8 dpcd;
	int ret;

	ctx->io_err = 0;

	lt8911exb_soft_reset(ctx);

	/* The vendor kernel waits 500 ms after the DSI panel post-enable. */
	msleep(500);

	lt8911exb_edp_video_cfg(ctx, t);
	lt8911exb_chip_init(ctx, t);
	if (ctx->io_err)
		return ctx->io_err;

	ret = lt8911exb_dpcd_readb(ctx, DP_EDP_CONFIGURATION_SET, &dpcd);
	if (ret) {
		dev_warn(ctx->dev, "DPCD %04x read failed: %d\n",
			 DP_EDP_CONFIGURATION_SET, ret);
		dpcd = 0;
	}
	ctx->scramble = dpcd & DP_ALTERNATE_SCRAMBLER_RESET_ENABLE;

	lt8911exb_link_train(ctx);
	lt8911exb_tx_swing(ctx);
	lt8911exb_link_train_check(ctx);
	lt8911exb_link_train_result(ctx);
	lt8911exb_video_check(ctx);
	lt8911exb_pcr_status(ctx);

	return ctx->io_err;
}

/* Vendor MainLoop PCR reset: restart PCR and unmute video. */
static void lt8911exb_pcr_reset(struct lt8911exb *ctx)
{
	static const struct reg_sequence seq[] = {
		{ REG_PCR_RESET, 0x7b },
		{ REG_PCR_RESET, 0xff },
		{ REG_VIDEO_MUTE, 0x88 },
	};

	lt_seq(ctx, seq, ARRAY_SIZE(seq));
}

/*
 * Keep the configuration and the trained link of the boot firmware. After
 * the DSI host starts again, only start the PCR again. Return 0 if the
 * chip state is good. Return a negative error if it is not good.
 */
static int lt8911exb_handoff(struct lt8911exb *ctx,
			     const struct lt8911exb_timing *t)
{
	unsigned int pll, result, scramble, vtotal;

	ctx->io_err = 0;

	pll = lt_r(ctx, REG_TXPLL_STATUS);
	result = lt_r(ctx, REG_LT_RESULT);
	scramble = lt_r(ctx, REG_SCRAMBLE);
	if (ctx->io_err)
		return ctx->io_err;

	if (!(pll & TXPLL_LOCKED)) {
		dev_info(ctx->dev, "handoff: TX PLL not locked (%02x)\n", pll);
		return -ENOLINK;
	}
	if (!lt8911exb_link_ok(result)) {
		dev_info(ctx->dev, "handoff: link not trained (%02x)\n", result);
		return -ENOLINK;
	}

	/* Keep the scrambler mode that the boot firmware selected. */
	ctx->scramble = scramble & 0x80;

	vtotal = lt8911exb_video_check(ctx);
	if (ctx->io_err)
		return ctx->io_err;
	if (!lt8911exb_vtotal_ok(vtotal, t)) {
		dev_info(ctx->dev, "handoff: vtotal %u, mode %u\n", vtotal, t->vtotal);
		return -ERANGE;
	}

	lt8911exb_pcr_reset(ctx);
	vtotal = lt8911exb_video_check(ctx);
	lt8911exb_pcr_status(ctx);
	if (ctx->io_err)
		return ctx->io_err;
	if (!lt8911exb_vtotal_ok(vtotal, t))
		return -ERANGE;

	return 0;
}

static void lt8911exb_gpio_reset(struct lt8911exb *ctx)
{
	/* Reset pulse of the boot firmware: 50 ms low, then wait 50 ms. */
	gpiod_set_value_cansleep(ctx->reset_gpio, 1);
	msleep(50);
	gpiod_set_value_cansleep(ctx->reset_gpio, 0);
	msleep(50);
}

/* ---------------------------------------------------------------------- */
/* DRM bridge                                                             */
/* ---------------------------------------------------------------------- */

static int lt8911exb_attach(struct drm_bridge *bridge,
			    struct drm_encoder *encoder,
			    enum drm_bridge_attach_flags flags)
{
	struct lt8911exb *ctx = bridge_to_lt8911exb(bridge);
	int ret;

	ctx->aux.drm_dev = bridge->dev;
	ret = drm_dp_aux_register(&ctx->aux);
	if (ret) {
		dev_err(ctx->dev, "failed to register DP AUX channel: %d\n", ret);
		return ret;
	}

	ret = drm_bridge_attach(encoder, ctx->next_bridge, bridge, flags);
	if (ret)
		drm_dp_aux_unregister(&ctx->aux);

	return ret;
}

static void lt8911exb_detach(struct drm_bridge *bridge)
{
	struct lt8911exb *ctx = bridge_to_lt8911exb(bridge);

	drm_dp_aux_unregister(&ctx->aux);
}

static void lt8911exb_atomic_enable(struct drm_bridge *bridge,
				    struct drm_atomic_state *state)
{
	struct lt8911exb *ctx = bridge_to_lt8911exb(bridge);
	const struct drm_connector_state *conn_state;
	const struct drm_crtc_state *crtc_state;
	struct drm_connector *connector;
	struct lt8911exb_timing t;
	int ret;

	connector = drm_atomic_get_new_connector_for_encoder(state,
							     bridge->encoder);
	if (WARN_ON(!connector))
		return;
	conn_state = drm_atomic_get_new_connector_state(state, connector);
	if (WARN_ON(!conn_state || !conn_state->crtc))
		return;
	crtc_state = drm_atomic_get_new_crtc_state(state, conn_state->crtc);
	if (WARN_ON(!crtc_state))
		return;

	lt8911exb_mode_to_timing(&crtc_state->adjusted_mode, &t);

	mutex_lock(&ctx->lock);

	switch (ctx->init_mode) {
	case LT8911EXB_INIT_HANDOFF:
		ret = lt8911exb_handoff(ctx, &t);
		if (!ret) {
			dev_info(ctx->dev, "handoff: kept boot firmware setup\n");
			break;
		}
		dev_warn(ctx->dev, "handoff failed (%d), fall back to soft reset\n",
			 ret);
		ret = lt8911exb_full_init(ctx, &t);
		break;
	case LT8911EXB_INIT_GPIO_RESET:
		lt8911exb_gpio_reset(ctx);
		ret = lt8911exb_full_init(ctx, &t);
		break;
	case LT8911EXB_INIT_SOFT_RESET:
	default:
		ret = lt8911exb_full_init(ctx, &t);
		break;
	}

	mutex_unlock(&ctx->lock);

	if (ret)
		dev_err(ctx->dev, "configuration failed: %d\n", ret);
}

static enum drm_mode_status
lt8911exb_mode_valid(struct drm_bridge *bridge,
		     const struct drm_display_info *info,
		     const struct drm_display_mode *mode)
{
	/* The PCR PLL dividers of the reference driver cover 44-176 MHz. */
	if (mode->clock < 44000)
		return MODE_CLOCK_LOW;
	if (mode->clock > 176000)
		return MODE_CLOCK_HIGH;
	/* Sync widths are 8-bit registers, totals are 16-bit. */
	if (mode->hsync_end - mode->hsync_start > 0xff)
		return MODE_HSYNC_WIDE;
	if (mode->vsync_end - mode->vsync_start > 0xff)
		return MODE_VSYNC_WIDE;
	if (mode->htotal > 0xffff)
		return MODE_H_ILLEGAL;
	if (mode->vtotal > 0xffff)
		return MODE_V_ILLEGAL;
	if (mode->flags & DRM_MODE_FLAG_INTERLACE)
		return MODE_NO_INTERLACE;
	return MODE_OK;
}

static u32 *
lt8911exb_atomic_get_input_bus_fmts(struct drm_bridge *bridge,
				    struct drm_bridge_state *bridge_state,
				    struct drm_crtc_state *crtc_state,
				    struct drm_connector_state *conn_state,
				    u32 output_fmt, unsigned int *num_input_fmts)
{
	u32 *fmts = kzalloc(sizeof(*fmts), GFP_KERNEL);

	*num_input_fmts = fmts ? 1 : 0;
	if (fmts)
		fmts[0] = MEDIA_BUS_FMT_RGB888_1X24;
	return fmts;
}

static const u8 lt8911exb_dump_pages[] = {
	0x81, 0x82, 0x85, 0x87, 0xa0, 0xa6, 0xa8, 0xac, 0xd0,
};

static int lt8911exb_regs_show(struct seq_file *s, void *data)
{
	struct lt8911exb *ctx = s->private;
	unsigned int i, page, off, reg, val;
	int ret;

	mutex_lock(&ctx->lock);
	for (i = 0; i < ARRAY_SIZE(lt8911exb_dump_pages); i++) {
		page = lt8911exb_dump_pages[i];
		for (off = 0; off < LT8911EXB_PAGE_CONTROL; off++) {
			reg = LT8911EXB_REG(page, off);
			if (!(off % 16))
				seq_printf(s, "%04x:", reg);
			/*
			 * Skip the AUX FIFO: a read removes data from it. Some
			 * registers clear automatically (bit 7 of 0x8713 is an
			 * example). Thus a read value can be different from
			 * the written value.
			 */
			if (reg == REG_AUX_FIFO) {
				seq_puts(s, " --");
			} else {
				ret = regmap_read(ctx->regmap, reg, &val);
				if (ret)
					seq_puts(s, " XX");
				else
					seq_printf(s, " %02x", val);
			}
			if (off % 16 == 15)
				seq_putc(s, '\n');
		}
		seq_puts(s, " --\n");
	}
	mutex_unlock(&ctx->lock);

	return 0;
}
DEFINE_SHOW_ATTRIBUTE(lt8911exb_regs);

static void lt8911exb_debugfs_init(struct drm_bridge *bridge,
				   struct dentry *root)
{
	struct lt8911exb *ctx = bridge_to_lt8911exb(bridge);

	debugfs_create_file("lt8911exb_regs", 0400, root, ctx,
			    &lt8911exb_regs_fops);
}

static const struct drm_bridge_funcs lt8911exb_funcs = {
	.attach			= lt8911exb_attach,
	.detach			= lt8911exb_detach,
	.mode_valid		= lt8911exb_mode_valid,
	.atomic_enable		= lt8911exb_atomic_enable,
	.atomic_duplicate_state	= drm_atomic_helper_bridge_duplicate_state,
	.atomic_destroy_state	= drm_atomic_helper_bridge_destroy_state,
	.atomic_reset		= drm_atomic_helper_bridge_reset,
	.atomic_get_input_bus_fmts = lt8911exb_atomic_get_input_bus_fmts,
	.debugfs_init		= lt8911exb_debugfs_init,
};

/* ---------------------------------------------------------------------- */
/* Probe                                                                  */
/* ---------------------------------------------------------------------- */

static int lt8911exb_read_chipid(struct lt8911exb *ctx)
{
	u8 id[3];
	int ret = 0;
	int i;

	for (i = 0; i < 2; i++) {
		ret = regmap_write(ctx->regmap, REG_CLK_ENABLE, 0x7f);
		if (!ret)
			ret = regmap_bulk_read(ctx->regmap, REG_CHIP_ID0, id,
					       sizeof(id));
		if (!ret)
			break;
		msleep(20);
	}
	if (ret)
		return ret;

	if (id[0] != 0x17 || id[1] != 0x05 || id[2] != 0xe0)
		dev_warn(ctx->dev, "unexpected chip id %02x %02x %02x\n",
			 id[0], id[1], id[2]);
	else
		dev_dbg(ctx->dev, "chip id %02x %02x %02x\n", id[0], id[1], id[2]);

	return 0;
}

static int lt8911exb_parse_dt(struct lt8911exb *ctx)
{
	struct device *dev = ctx->dev;
	const char *mode = NULL;
	int ret;

	ctx->test_pattern = test_pattern;

	ctx->swing_level = LT8911EXB_SWING_DEFAULT;
	of_property_read_u32(dev->of_node, "lontium,tx-swing-level",
			     &ctx->swing_level);
	if (ctx->swing_level >= ARRAY_SIZE(lt8911exb_swing1))
		return dev_err_probe(dev, -EINVAL, "invalid tx-swing-level %u\n",
				     ctx->swing_level);

	if (init_mode && *init_mode)
		mode = init_mode;
	else
		of_property_read_string(dev->of_node, "lontium,init-mode", &mode);

	ctx->init_mode = LT8911EXB_INIT_SOFT_RESET;
	if (mode) {
		ret = match_string(lt8911exb_init_modes,
				   ARRAY_SIZE(lt8911exb_init_modes), mode);
		if (ret < 0)
			return dev_err_probe(dev, -EINVAL,
					     "invalid init mode '%s'\n", mode);
		ctx->init_mode = ret;
	}

	return 0;
}

static int lt8911exb_dsi_register(struct lt8911exb *ctx)
{
	const struct mipi_dsi_device_info info = {
		.type = "lt8911exb",
		.channel = 0,
	};
	struct device *dev = ctx->dev;
	struct device_node *endpoint, *host_node;
	struct mipi_dsi_device *dsi;
	struct mipi_dsi_host *host;
	int lanes;

	endpoint = of_graph_get_endpoint_by_regs(dev->of_node, 0, -1);
	if (!endpoint)
		return dev_err_probe(dev, -ENODEV, "no DSI input on port 0\n");

	lanes = drm_of_get_data_lanes_count(endpoint, 1, 4);
	host_node = of_graph_get_remote_port_parent(endpoint);
	of_node_put(endpoint);
	host = of_find_mipi_dsi_host_by_node(host_node);
	of_node_put(host_node);
	if (!host)
		return dev_err_probe(dev, -EPROBE_DEFER, "DSI host not found\n");

	ctx->dsi_lanes = lanes > 0 ? lanes : 4;

	dsi = devm_mipi_dsi_device_register_full(dev, host, &info);
	if (IS_ERR(dsi))
		return dev_err_probe(dev, PTR_ERR(dsi),
				     "failed to create DSI device\n");

	dsi->lanes = ctx->dsi_lanes;
	dsi->format = MIPI_DSI_FMT_RGB888;
	/*
	 * Same as the vendor panel node: non-burst video with sync events, EoT
	 * packets, continuous clock, LP mode for commands.
	 */
	dsi->mode_flags = MIPI_DSI_MODE_VIDEO | MIPI_DSI_MODE_LPM;
	ctx->dsi = dsi;

	return 0;
}

/* Called directly, or by the DP AUX bus after the eDP panel probe. */
static int lt8911exb_link_next(struct drm_dp_aux *aux)
{
	struct lt8911exb *ctx = aux_to_lt8911exb(aux);
	struct device *dev = ctx->dev;
	int ret;

	ctx->next_bridge = devm_drm_of_get_bridge(dev, dev->of_node, 1, 0);
	if (IS_ERR(ctx->next_bridge))
		return dev_err_probe(dev, PTR_ERR(ctx->next_bridge),
				     "no panel or bridge on port 1\n");

	ret = devm_drm_bridge_add(dev, &ctx->bridge);
	if (ret)
		return ret;

	return devm_mipi_dsi_attach(dev, ctx->dsi);
}

static const char * const lt8911exb_supplies[] = { "vdd", "vcc" };

static int lt8911exb_probe(struct i2c_client *client)
{
	struct device *dev = &client->dev;
	struct lt8911exb *ctx;
	int ret;

	ctx = devm_drm_bridge_alloc(dev, struct lt8911exb, bridge,
				    &lt8911exb_funcs);
	if (IS_ERR(ctx))
		return PTR_ERR(ctx);
	ctx->dev = dev;

	ret = devm_mutex_init(dev, &ctx->lock);
	if (ret)
		return ret;

	ret = lt8911exb_parse_dt(ctx);
	if (ret)
		return ret;

	/*
	 * Request the GPIOs in their inactive state. Thus a chip that the boot
	 * firmware set up continues to operate.
	 */
	ctx->reset_gpio = devm_gpiod_get_optional(dev, "reset", GPIOD_OUT_LOW);
	if (IS_ERR(ctx->reset_gpio))
		return dev_err_probe(dev, PTR_ERR(ctx->reset_gpio),
				     "failed to get reset GPIO\n");
	if (ctx->init_mode == LT8911EXB_INIT_GPIO_RESET && !ctx->reset_gpio)
		return dev_err_probe(dev, -EINVAL,
				     "gpio-reset init mode needs reset-gpios\n");

	ctx->enable_gpio = devm_gpiod_get_optional(dev, "enable", GPIOD_OUT_HIGH);
	if (IS_ERR(ctx->enable_gpio))
		return dev_err_probe(dev, PTR_ERR(ctx->enable_gpio),
				     "failed to get enable GPIO\n");

	ret = devm_regulator_bulk_get_enable(dev, ARRAY_SIZE(lt8911exb_supplies),
					     lt8911exb_supplies);
	if (ret)
		return dev_err_probe(dev, ret, "failed to enable supplies\n");

	ctx->regmap = devm_regmap_init_i2c(client, &lt8911exb_regmap_config);
	if (IS_ERR(ctx->regmap))
		return dev_err_probe(dev, PTR_ERR(ctx->regmap),
				     "failed to init regmap\n");

	ret = lt8911exb_read_chipid(ctx);
	if (ret)
		return dev_err_probe(dev, ret, "chip not responding\n");

	dev_info(dev, "init mode %s, tx swing level %u%s\n",
		 lt8911exb_init_modes[ctx->init_mode], ctx->swing_level,
		 ctx->test_pattern ? ", test pattern" : "");

	ctx->bridge.of_node = dev->of_node;
	ctx->bridge.type = DRM_MODE_CONNECTOR_eDP;

	ctx->aux.name = "lt8911exb-aux";
	ctx->aux.dev = dev;
	ctx->aux.transfer = lt8911exb_aux_transfer;
	drm_dp_aux_init(&ctx->aux);

	ret = lt8911exb_dsi_register(ctx);
	if (ret)
		return ret;

	i2c_set_clientdata(client, ctx);

	ret = devm_of_dp_aux_populate_bus(&ctx->aux, lt8911exb_link_next);
	/* No "aux-bus" child: use the OF graph on port 1 directly. */
	if (ret == -ENODEV)
		return lt8911exb_link_next(&ctx->aux);

	return ret;
}

static const struct i2c_device_id lt8911exb_id[] = {
	{ "lt8911exb" },
	{ }
};
MODULE_DEVICE_TABLE(i2c, lt8911exb_id);

static const struct of_device_id lt8911exb_match[] = {
	{ .compatible = "lontium,lt8911exb" },
	{ }
};
MODULE_DEVICE_TABLE(of, lt8911exb_match);

static struct i2c_driver lt8911exb_driver = {
	.probe = lt8911exb_probe,
	.id_table = lt8911exb_id,
	.driver = {
		.name = "lt8911exb",
		.of_match_table = lt8911exb_match,
	},
};
module_i2c_driver(lt8911exb_driver);

MODULE_DESCRIPTION("Lontium LT8911EXB MIPI DSI to eDP bridge driver");
MODULE_LICENSE("GPL");
