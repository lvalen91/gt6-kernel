// SPDX-License-Identifier: GPL-2.0
/*
 * AuCAR "zxw_io" board helper for the GT6-CAR head unit (QCM6125)
 *
 * This driver replaces the vendor "zxw_io" driver of the 4.14 vendor kernel
 * and keeps its user space interface:
 *
 *  - /dev/zxw_io: read() blocks and returns one 32-bit word for each
 *    touch-key event. write() adds one multitouch contact. The driver does
 *    not support ioctl().
 *  - /sys/touch_type/{uevent_point,ts_debug,touch_type,led_delay,
 *    mic_detect,usb_power,ota_verify}.
 *  - /sys/board_properties/{virtualkeys.TouchScreenZXW,virtual_exchange}.
 *  - A KOBJ_CHANGE uevent on the misc device for each write to
 *    uevent_point.
 *  - Board GPIOs: status LED blink, camera resets, USB hub switch, wakeup
 *    status, USB power and microphone detect.
 *
 * The vendor kernel did the touch coordinate transformation and the
 * touch-key detection in its private Goodix and FocalTech drivers. This
 * driver uses the upstream touchscreen driver without changes. An input
 * handler receives the events of the real touchscreen and sends them again
 * on a virtual input device with the name "TouchScreenZXW". The Android
 * input configuration of the unit expects this device name.
 *
 * The board configuration comes from the "[zxw_Config]" INI text that the
 * boot loader gives in the "zxw.config_addr=" kernel argument. The
 * character '@' separates the records.
 */

#include <linux/bits.h>
#include <linux/ctype.h>
#include <linux/delay.h>
#include <linux/device.h>
#include <linux/err.h>
#include <linux/fs.h>
#include <linux/gpio.h>
#include <linux/gpio/consumer.h>
#include <linux/gpio/driver.h>
#include <linux/input.h>
#include <linux/input/mt.h>
#include <linux/jiffies.h>
#include <linux/kobject.h>
#include <linux/miscdevice.h>
#include <linux/mod_devicetable.h>
#include <linux/module.h>
#include <linux/mutex.h>
#include <linux/of.h>
#include <linux/of_gpio.h>
#include <linux/platform_device.h>
#include <linux/pm.h>
#include <linux/poll.h>
#include <linux/slab.h>
#include <linux/spinlock.h>
#include <linux/string.h>
#include <linux/sysfs.h>
#include <linux/uaccess.h>
#include <linux/wait.h>
#include <linux/workqueue.h>

#if IS_REACHABLE(CONFIG_SCSI)
#include <scsi/scsi_device.h>
#include <scsi/scsi_host.h>
#endif

#define ZXW_IO_NAME		"zxw_io"
#define ZXW_IO_TS_NAME		"TouchScreenZXW"
#define ZXW_IO_INI_SECTION	"zxw_Config"
#define ZXW_IO_BOOTARG		"zxw.config_addr="

/* Sizes of the static buffers of the vendor driver */
#define ZXW_IO_CFG_MAX		4096
#define ZXW_IO_VKEY_MAX		300
#define ZXW_IO_UEVENT_MAX	256
#define ZXW_IO_INI_VAL_MAX	64

/* Virtual device: 16 slots, same as gtp_request_input_dev() */
#define ZXW_IO_VSLOTS		16
/* goodix_ts_work_func() handles track IDs 0..4 and at most 5 contacts */
#define ZXW_IO_GT_IDS		5
/* FocalTech: "focaltech,max-touch-number" of the vendor DT */
#define ZXW_IO_FTS_SLOTS	5
/* Source slots that the driver tracks */
#define ZXW_IO_SRC_SLOTS	16
#define ZXW_IO_FIFO		16

/* /dev/zxw_io read word */
#define ZXW_IO_RELEASE		BIT(31)

/* touch_type sysfs value that starts the calibration */
#define ZXW_IO_CALIBRATE	9
/* PanelType value with the extra range check in gtp_touch_key() */
#define ZXW_IO_PANEL_TYPE_80	80

/* Throttle of the off-screen touch-key words (TmpValue, initial value 5) */
#define ZXW_IO_KEY_DIV		5

enum zxw_io_gpio_id {
	ZXW_GPIO_LED_BLINK,
	ZXW_GPIO_LED_UPDATE,
	ZXW_GPIO_CAM1_RESET,
	ZXW_GPIO_CAM2_RESET,
	ZXW_GPIO_CAM3_RESET,
	ZXW_GPIO_USB_HUB,
	ZXW_GPIO_WAKEUP,
	ZXW_GPIO_USB_POWER,
	ZXW_GPIO_MIC_DETECT,
	ZXW_GPIO_NUM,
};

/* Property names: identical to the names in the vendor device tree */
static const char * const zxw_io_gpio_prop[ZXW_GPIO_NUM] = {
	[ZXW_GPIO_LED_BLINK]	= "led-blink-gpio",
	[ZXW_GPIO_LED_UPDATE]	= "led-update-gpio",
	[ZXW_GPIO_CAM1_RESET]	= "camera1-reset-gpio",
	[ZXW_GPIO_CAM2_RESET]	= "camera2-reset-gpio",
	[ZXW_GPIO_CAM3_RESET]	= "camera3-reset-gpio",
	[ZXW_GPIO_USB_HUB]	= "usb-hub-switch",
	[ZXW_GPIO_WAKEUP]	= "wakeup_status_gpio",
	[ZXW_GPIO_USB_POWER]	= "usb_power_gpio",
	[ZXW_GPIO_MIC_DETECT]	= "mic-detect-gpio",
};

enum zxw_io_gpio_init {
	ZXW_INIT_ASIS,
	ZXW_INIT_LOW,
	ZXW_INIT_HIGH,
	ZXW_INIT_INPUT,
};

struct zxw_io_cfg {
	bool initialized;
	int touch_type;
	int touch_width;
	int touch_height;
	int touch_swap;
	int mirror_width;
	int mirror_height;
	int screen_origin;
	int panel_type;
	char vkeys[ZXW_IO_VKEY_MAX];
};

struct zxw_io_contact {
	bool active;
	int x;
	int y;
	int major;
	int width;
	int pressure;
};

struct zxw_io_frame {
	struct zxw_io_contact c[ZXW_IO_SRC_SLOTS];
	u8 keys;
	bool flush;
};

struct zxw_io {
	struct device *dev;
	struct gpio_desc *gpio[ZXW_GPIO_NUM];
	struct zxw_io_cfg cfg;

	/* Effective values, see zxw_get_touch_type()/_width_height() */
	int touch_type;
	bool fts_mode;
	int abs_x_max;
	int abs_y_max;

	/* State that sysfs controls */
	int touch_debug;
	int touch_config;
	int touch_point;
	int led_delay;
	int key_exchange;
	bool active;

	/* /dev/zxw_io read word, see setTouchKeyData() */
	spinlock_t key_lock;		/* protects key_value, key_ready, key_seq */
	wait_queue_head_t key_wait;
	u32 key_value;
	bool key_ready;
	unsigned int key_seq;

	/* Virtual input device and the frame state of gtp_touch_key() */
	struct input_dev *vdev;
	struct mutex vdev_lock;		/* serializes events on vdev */
	bool down_status;
	int tmp_value;
	u8 pre_key;
	u32 pre_touch;

	/* Source touchscreen */
	struct input_handler handler;
	struct input_handle *src;
	struct device_node **ts_np;
	int num_ts_np;
	struct zxw_io_frame cur;	/* used in the filter only */
	int cur_slot;
	spinlock_t frame_lock;		/* protects the frame ring */
	struct zxw_io_frame ring[ZXW_IO_FIFO];
	unsigned int ring_head;
	unsigned int ring_len;
	struct zxw_io_frame work_frame;
	struct workqueue_struct *wq;
	struct work_struct frame_work;

	/* led_blink_thread() as delayed work */
	struct delayed_work led_work;
	bool led_on_phase;
	int led_val;
	bool led_status;
	int update_status;
	int update_delay;

	struct miscdevice misc;
	struct kobject *touch_kobj;
	struct kobject *bp_kobj;
};

/* The top level kobjects have no driver context, so keep one instance */
static struct zxw_io *zxw_io_inst;
static DEFINE_MUTEX(zxw_io_inst_lock);

/* ------------------------------------------------------------------ */
/* INI parser (GetIniKeyString()/GetIniKeyInt() of the vendor driver)  */
/* ------------------------------------------------------------------ */

static const char *zxw_io_memstr(const char *s, size_t len, const char *key)
{
	size_t klen = strlen(key);
	size_t i;

	if (klen > len)
		return NULL;
	for (i = 0; i + klen <= len; i++)
		if (!memcmp(s + i, key, klen))
			return s + i;
	return NULL;
}

/*
 * The matching rules are the same as in the vendor parser:
 *  - A record ends at '@'. The parser ignores a record without a final '@'.
 *  - The parser never clears the section flag.
 *  - The key can match at any position in the record.
 *  - The parser skips records that start with '#' or "//".
 * The parser copies the value with a length limit.
 */
static bool zxw_io_ini_get(const char *buf, const char *key, char *out,
			   size_t outlen)
{
	const char *hdr = "[" ZXW_IO_INI_SECTION "]";
	size_t hlen = strlen(hdr);
	bool in_section = false;
	const char *line = buf;
	const char *p;

	out[0] = '\0';
	for (p = buf; *p; p++) {
		size_t len = p - line;
		const char *eq;

		if (len >= ZXW_IO_CFG_MAX)
			return false;
		if (*p != '@')
			continue;

		eq = memchr(line, '=', len);
		if (in_section && eq) {
			if (zxw_io_memstr(line, len, key) && line[0] != '#' &&
			    !(len >= 2 && line[0] == '/' && line[1] == '/')) {
				strscpy(out, eq + 1,
					min_t(size_t, outlen, p - eq));
				return true;
			}
		} else if (len >= hlen && !memcmp(line, hdr, hlen)) {
			in_section = true;
		}
		line = p + 1;
	}
	return false;
}

static unsigned int zxw_io_digit(char c)
{
	if (isdigit(c))
		return c - '0';
	if (isxdigit(c))
		return tolower(c) - 'a' + 10;
	return 16;
}

/*
 * The vendor driver has this code inline at each GetIniKeyInt() call site.
 * It skips spaces. A "+" or "-" selects base 10 and a final 'h' selects
 * base 16. In other cases, the prefix gives the base. Then the rules of
 * simple_strtol() apply: only '-' is a sign, thus "+5" gives 0.
 */
static int zxw_io_ini_atoi(const char *s)
{
	unsigned long val = 0;
	unsigned int base, d;
	bool neg = false;
	size_t len;

	while (isspace(*s))
		s++;
	len = strlen(s);
	if (!len)
		return 0;
	if (*s == '+' || *s == '-')
		base = 10;
	else
		base = tolower(s[len - 1]) == 'h' ? 16 : 0;

	if (*s == '-') {
		neg = true;
		s++;
	}
	if (base == 0) {
		if (s[0] == '0') {
			if (tolower(s[1]) == 'x' && isxdigit(s[2]))
				base = 16;
			else
				base = 8;
		} else {
			base = 10;
		}
	}
	if (base == 16 && s[0] == '0' && tolower(s[1]) == 'x')
		s += 2;

	for (; (d = zxw_io_digit(*s)) < base; s++)
		val = val * base + d;

	return neg ? -(int)val : (int)val;
}

static int zxw_io_ini_int(const char *buf, const char *key)
{
	char val[ZXW_IO_INI_VAL_MAX];

	if (!buf)
		return 0;
	zxw_io_ini_get(buf, key, val, sizeof(val));
	return zxw_io_ini_atoi(val);
}

/*
 * The vendor kernel used early_param("zxw.config_addr"). A module cannot
 * read the command line, thus the driver reads the argument from
 * /chosen/bootargs. The last instance of the argument applies, same as with
 * early_param().
 */
static char *zxw_io_get_bootarg(struct device *dev)
{
	const char *args, *p, *val = NULL, *end;
	size_t plen = strlen(ZXW_IO_BOOTARG);
	size_t vlen = 0;
	int len;

	if (!of_chosen)
		return NULL;
	args = of_get_property(of_chosen, "bootargs", &len);
	if (!args || len <= 0)
		return NULL;
	len = strnlen(args, len);
	end = args + len;

	for (p = args; p + plen <= end; p++) {
		const char *v, *e;

		if (memcmp(p, ZXW_IO_BOOTARG, plen) ||
		    (p != args && !isspace(p[-1])))
			continue;
		v = p + plen;
		if (v < end && *v == '"') {
			v++;
			e = memchr(v, '"', end - v);
			if (!e)
				e = end;
		} else {
			for (e = v; e < end && !isspace(*e); e++)
				;
		}
		val = v;
		vlen = e - v;
	}
	if (!val)
		return NULL;
	if (vlen >= ZXW_IO_CFG_MAX) {
		dev_warn(dev, "config argument truncated to %d bytes\n",
			 ZXW_IO_CFG_MAX - 1);
		vlen = ZXW_IO_CFG_MAX - 1;
	}
	return kmemdup_nul(val, vlen, GFP_KERNEL);
}

static void zxw_io_parse_config(struct zxw_io *zxw)
{
	struct zxw_io_cfg *cfg = &zxw->cfg;
	int sw, sh, w, h;
	char *ini;

	ini = zxw_io_get_bootarg(zxw->dev);
	if (!ini)
		dev_info(zxw->dev, "no %s argument, using defaults\n",
			 ZXW_IO_BOOTARG);

	cfg->touch_type = zxw_io_ini_int(ini, "TouchType");
	cfg->touch_width = zxw_io_ini_int(ini, "TouchWidth");
	cfg->touch_height = zxw_io_ini_int(ini, "TouchHeight");
	cfg->touch_swap = zxw_io_ini_int(ini, "TouchSwap");
	cfg->mirror_width = zxw_io_ini_int(ini, "TouchMirrorWidth");
	cfg->mirror_height = zxw_io_ini_int(ini, "TouchMirrorHeight");
	cfg->screen_origin = zxw_io_ini_int(ini, "ScreenOrigin");
	cfg->panel_type = zxw_io_ini_int(ini, "PanelType");
	sw = zxw_io_ini_int(ini, "ScreenWidth");
	sh = zxw_io_ini_int(ini, "ScreenHeight");
	if (ini)
		zxw_io_ini_get(ini, "VirtualKey", cfg->vkeys,
			       sizeof(cfg->vkeys));
	kfree(ini);

	/* zxw_get_touch_initialized() */
	cfg->initialized = cfg->touch_type || cfg->touch_width ||
			   cfg->touch_height;

	/* zxw_get_touch_type(): 1 when not initialized */
	zxw->touch_type = cfg->initialized ? cfg->touch_type : 1;
	/*
	 * fts_ts_probe() accepts touch type 0 and 2, goodix_ts_probe()
	 * accepts 1, 4 and 101.
	 */
	zxw->fts_mode = zxw->touch_type == 0 || zxw->touch_type == 2;

	/* zxw_get_touch_width_height() */
	if (!cfg->initialized) {
		w = 1080;
		h = 1920;
	} else {
		if (sw < 1)
			sw = 1280;
		if (sh < 1)
			sh = 720;
		w = cfg->touch_width ? cfg->touch_width : min(sw, sh);
		h = cfg->touch_height ? cfg->touch_height : max(sw, sh);
	}

	if (zxw->fts_mode) {
		/* fts_ts_probe(): x_max = width, y_max = height */
		zxw->abs_x_max = w;
		zxw->abs_y_max = h;
	} else {
		/* goodix_ts_probe(): u16 values, abs_x_max <= abs_y_max */
		w = (u16)w;
		h = (u16)h;
		zxw->abs_x_max = min(w, h);
		zxw->abs_y_max = max(w, h);
	}

	dev_info(zxw->dev,
		 "touch type %d (%s), range %dx%d, swap %d, mirror %d/%d, origin %d\n",
		 zxw->touch_type, zxw->fts_mode ? "fts" : "gt9xx",
		 zxw->abs_x_max, zxw->abs_y_max, cfg->touch_swap,
		 cfg->mirror_width, cfg->mirror_height, cfg->screen_origin);
}

/* zxw_get_touch_swap() */
static int zxw_io_touch_swap(struct zxw_io *zxw)
{
	int cfg = READ_ONCE(zxw->touch_config);

	if (!zxw->cfg.initialized)
		return 1;
	if (cfg == ZXW_IO_CALIBRATE)
		return 0;
	return zxw->cfg.touch_swap ? zxw->cfg.touch_swap : cfg > 3;
}

/* zxw_get_touch_mirror(): bit 16 = mirror X, bit 0 = mirror Y */
static u32 zxw_io_touch_mirror(struct zxw_io *zxw)
{
	int cfg = READ_ONCE(zxw->touch_config);
	bool origin1, mx, my;

	if (cfg == ZXW_IO_CALIBRATE)
		return 0;

	origin1 = zxw->cfg.screen_origin == 1;
	mx = !zxw->cfg.mirror_width && (cfg | 6) == 7;
	my = !zxw->cfg.mirror_height && (cfg | 5) == 7;
	return (origin1 != mx ? BIT(16) : 0) | (origin1 != my ? BIT(0) : 0);
}

/* ------------------------------------------------------------------ */
/* /dev/zxw_io                                                         */
/* ------------------------------------------------------------------ */

/* setTouchKeyData() */
static void zxw_io_set_key_data(struct zxw_io *zxw, int state, int x, int y)
{
	unsigned long flags;
	u32 val;

	spin_lock_irqsave(&zxw->key_lock, flags);
	if (!state && (zxw->key_value & ZXW_IO_RELEASE)) {
		spin_unlock_irqrestore(&zxw->key_lock, flags);
		return;
	}
	if (state)
		zxw->key_value = (u32)y | ((u32)x << 16);
	else
		zxw->key_value |= ZXW_IO_RELEASE;
	val = zxw->key_value;
	zxw->key_ready = true;
	zxw->key_seq++;
	spin_unlock_irqrestore(&zxw->key_lock, flags);

	if (READ_ONCE(zxw->touch_debug) == 8)
		dev_info(zxw->dev, "state=%d x=%d y=%d 0x%x\n",
			 state, x, y, val);

	wake_up_interruptible_sync(&zxw->key_wait);
}

static ssize_t zxw_io_read(struct file *file, char __user *buf, size_t count,
			   loff_t *ppos)
{
	struct zxw_io *zxw = container_of(file->private_data, struct zxw_io,
					  misc);
	unsigned int seq;
	__le32 word;
	int ret;

	if (count < sizeof(word))
		return -EINVAL;

	if (file->f_flags & O_NONBLOCK) {
		if (!READ_ONCE(zxw->key_ready))
			return -EAGAIN;
	} else {
		ret = wait_event_interruptible(zxw->key_wait,
					       READ_ONCE(zxw->key_ready));
		if (ret)
			return ret;
	}

	spin_lock_irq(&zxw->key_lock);
	word = cpu_to_le32(zxw->key_value);
	seq = zxw->key_seq;
	spin_unlock_irq(&zxw->key_lock);

	if (copy_to_user(buf, &word, sizeof(word)))
		return -EFAULT;

	/* Do not drop a word that arrived during the copy */
	spin_lock_irq(&zxw->key_lock);
	if (zxw->key_seq == seq)
		zxw->key_ready = false;
	spin_unlock_irq(&zxw->key_lock);

	return sizeof(word);
}

/* serial_report_value() of the vendor gt9xx driver */
static void zxw_io_inject(struct zxw_io *zxw, int slot, int x, int y)
{
	struct input_dev *in = zxw->vdev;

	mutex_lock(&zxw->vdev_lock);
	input_event(in, EV_ABS, ABS_MT_SLOT, slot);
	if ((x & y) == -1) {
		input_event(in, EV_ABS, ABS_MT_TRACKING_ID, -1);
	} else {
		input_event(in, EV_ABS, ABS_MT_TRACKING_ID, slot);
		input_event(in, EV_ABS, ABS_MT_POSITION_X, x < 0 ? 1 : x);
		input_event(in, EV_ABS, ABS_MT_POSITION_Y, y);
		input_event(in, EV_ABS, ABS_MT_TOUCH_MAJOR, 1);
		input_event(in, EV_ABS, ABS_MT_WIDTH_MAJOR, 1);
	}
	input_event(in, EV_SYN, SYN_REPORT, 0);
	mutex_unlock(&zxw->vdev_lock);
}

static ssize_t zxw_io_write(struct file *file, const char __user *buf,
			    size_t count, loff_t *ppos)
{
	struct zxw_io *zxw = container_of(file->private_data, struct zxw_io,
					  misc);
	int slot, x, y;
	__le32 word;
	u32 v;

	if (count < sizeof(word))
		return -EINVAL;
	if (copy_from_user(&word, buf, sizeof(word)))
		return -EFAULT;
	v = le32_to_cpu(word);

	if (v & ZXW_IO_RELEASE) {
		slot = (v >> 29) & 0x3;
		x = -1;
		y = -1;
	} else {
		slot = v >> 29;
		x = (v >> 16) & 0x1fff;
		y = v & 0xffff;
	}
	zxw_io_inject(zxw, slot, x, y);

	return count;
}

static __poll_t zxw_io_poll(struct file *file, poll_table *wait)
{
	struct zxw_io *zxw = container_of(file->private_data, struct zxw_io,
					  misc);
	__poll_t mask = EPOLLOUT | EPOLLWRNORM;

	poll_wait(file, &zxw->key_wait, wait);
	if (READ_ONCE(zxw->key_ready))
		mask |= EPOLLIN | EPOLLRDNORM;
	return mask;
}

/* zxw_ioctl(): the vendor driver defines no command */
static long zxw_io_ioctl(struct file *file, unsigned int cmd,
			 unsigned long arg)
{
	return -ENOTTY;
}

static const struct file_operations zxw_io_fops = {
	.owner		= THIS_MODULE,
	.read		= zxw_io_read,
	.write		= zxw_io_write,
	.poll		= zxw_io_poll,
	.unlocked_ioctl	= zxw_io_ioctl,
	.compat_ioctl	= zxw_io_ioctl,
	.llseek		= noop_llseek,
};

/* ------------------------------------------------------------------ */
/* Touch path                                                          */
/* ------------------------------------------------------------------ */

/* gtp_touch_key() of the vendor gt9xx driver */
static void zxw_io_gt_touch(struct zxw_io *zxw, int x, int y, int w, int id)
{
	struct input_dev *in = zxw->vdev;
	int xmax = zxw->abs_x_max;
	int ymax = zxw->abs_y_max;
	int swap = zxw_io_touch_swap(zxw);
	u32 mirror = zxw_io_touch_mirror(zxw);
	int nx, ny, t;
	bool inside;

	if (zxw->cfg.panel_type == ZXW_IO_PANEL_TYPE_80 &&
	    ((x | y) < 0 || x > ymax || y > xmax))
		inside = false;
	else
		inside = (x | y) >= 0 &&
			 (x <= ymax || x <= xmax) &&
			 (y <= ymax || y <= xmax);

	if (!inside) {
		/* Off-screen area: touch-key words, slot 0 only */
		if (id == 0 && zxw->down_status) {
			zxw->down_status = false;
			input_event(in, EV_ABS, ABS_MT_SLOT, 0);
			input_event(in, EV_ABS, ABS_MT_TRACKING_ID, -1);
		} else {
			input_event(in, EV_ABS, ABS_MT_SLOT, id);
			input_event(in, EV_ABS, ABS_MT_TRACKING_ID, -1);
			if (id)
				return;
		}
		if (x == -1) {
			zxw_io_set_key_data(zxw, 0, -1, -1);
			zxw->tmp_value = ZXW_IO_KEY_DIV;
		} else if (++zxw->tmp_value >= ZXW_IO_KEY_DIV) {
			zxw->tmp_value = 0;
			zxw_io_set_key_data(zxw, 1, x, y);
		}
		return;
	}

	if (x == -1 || y == -1 || w == -1) {
		if (id == 0 && zxw->down_status)
			zxw->down_status = false;
		input_event(in, EV_ABS, ABS_MT_SLOT, id);
		input_event(in, EV_ABS, ABS_MT_TRACKING_ID, -1);
		return;
	}

	/* First on-screen contact of ID 0: word 0xffffffff (beep) */
	if (id == 0 && !zxw->down_status) {
		zxw->down_status = true;
		zxw_io_set_key_data(zxw, 1, 0xffff, 0xffff);
	}

	if (READ_ONCE(zxw->touch_config) == ZXW_IO_CALIBRATE)
		WRITE_ONCE(zxw->touch_point, y | (x << 16));

	if (swap) {
		if (mirror & BIT(16)) {
			t = ymax - x;
			if (t >= 0)
				x = t;
		}
		if (mirror & 0xff) {
			t = xmax - y;
			nx = t >= 0 ? t : y;
		} else {
			nx = y;
		}
		ny = x;
	} else {
		if (mirror & BIT(16)) {
			t = xmax - x;
			nx = t >= 0 ? t : x;
		} else {
			nx = x;
		}
		if (mirror & 0xff) {
			t = ymax - y;
			ny = t >= 0 ? t : y;
		} else {
			ny = y;
		}
	}

	if (nx > xmax || ny > ymax) {
		if (++zxw->tmp_value >= ZXW_IO_KEY_DIV) {
			zxw->tmp_value = 0;
			zxw_io_set_key_data(zxw, 1, nx, ny);
		}
		input_event(in, EV_ABS, ABS_MT_ORIENTATION,
			    (unsigned int)xmax >= (unsigned int)ymax);
		nx = 0;
		ny = 0;
	}

	input_event(in, EV_ABS, ABS_MT_SLOT, id);
	input_event(in, EV_ABS, ABS_MT_TRACKING_ID, id);
	input_event(in, EV_ABS, ABS_MT_POSITION_X, nx);
	input_event(in, EV_ABS, ABS_MT_POSITION_Y, ny);
	input_event(in, EV_ABS, ABS_MT_TOUCH_MAJOR, w);
	input_event(in, EV_ABS, ABS_MT_WIDTH_MAJOR, w);

	if (READ_ONCE(zxw->touch_debug) == 8)
		dev_info(zxw->dev, "after id:%d x:%d y:%d w:%d\n",
			 id, nx, ny, w);
}

/* goodix_ts_work_func() of the vendor gt9xx driver */
static void zxw_io_gt_frame(struct zxw_io *zxw, const struct zxw_io_frame *f)
{
	int touch_num = 0;
	bool have_prev;
	int i;

	for (i = 0; i < ZXW_IO_SRC_SLOTS; i++)
		touch_num += f->c[i].active;
	/* The vendor driver drops a report with more than 5 contacts */
	if (touch_num > ZXW_IO_GT_IDS)
		return;

	if (f->keys || zxw->pre_key) {
		if (f->keys)
			zxw_io_set_key_data(zxw, 1, f->keys * 3000,
					    f->keys * 3000);
		else
			zxw_io_set_key_data(zxw, 0, -1, -1);
		touch_num = 0;
		zxw->pre_touch = 0;
		have_prev = false;
	} else {
		have_prev = zxw->pre_touch != 0;
	}
	zxw->pre_key = f->keys;

	if (touch_num || have_prev) {
		for (i = 0; i < ZXW_IO_GT_IDS; i++) {
			const struct zxw_io_contact *c = &f->c[i];

			if (c->active) {
				zxw_io_gt_touch(zxw, c->x, c->y,
						c->major ? c->major : c->width,
						i);
				zxw->pre_touch |= BIT(i);
			} else {
				zxw_io_gt_touch(zxw, -1, -1, -1, i);
				zxw->pre_touch &= ~BIT(i);
			}
		}
	}
	input_event(zxw->vdev, EV_SYN, SYN_REPORT, 0);
}

/* fts_input_report_b() of the vendor FocalTech driver */
static void zxw_io_fts_frame(struct zxw_io *zxw, const struct zxw_io_frame *f)
{
	struct input_dev *in = zxw->vdev;
	int xmax = zxw->abs_x_max;
	int ymax = zxw->abs_y_max;
	int swap = zxw_io_touch_swap(zxw);
	u32 mirror = zxw_io_touch_mirror(zxw);
	bool touch = false;
	int i, x, y, nx, ny;

	for (i = 0; i < ZXW_IO_FTS_SLOTS; i++) {
		const struct zxw_io_contact *c = &f->c[i];

		input_event(in, EV_ABS, ABS_MT_SLOT, i);
		if (!c->active) {
			input_mt_report_slot_state(in, MT_TOOL_FINGER, false);
			continue;
		}
		touch = true;
		input_mt_report_slot_state(in, MT_TOOL_FINGER, true);
		input_event(in, EV_ABS, ABS_MT_PRESSURE, c->pressure);
		input_event(in, EV_ABS, ABS_MT_TOUCH_MAJOR,
			    c->major ? c->major : c->width);

		x = c->x;
		y = c->y;
		if (swap) {
			if ((mirror & BIT(16)) && ymax >= x)
				x = ymax - x;
			nx = (mirror & 0xff) && xmax >= y ? xmax - y : y;
			ny = x;
		} else {
			nx = (mirror & BIT(16)) && xmax >= x ? xmax - x : x;
			ny = (mirror & 0xff) && ymax >= y ? ymax - y : y;
		}
		input_event(in, EV_ABS, ABS_MT_POSITION_X, nx);
		input_event(in, EV_ABS, ABS_MT_POSITION_Y, ny);
	}
	input_report_key(in, BTN_TOUCH, touch);
	input_sync(in);
}

static bool zxw_io_ring_pop(struct zxw_io *zxw, struct zxw_io_frame *f)
{
	unsigned long flags;
	bool ret = false;

	spin_lock_irqsave(&zxw->frame_lock, flags);
	if (zxw->ring_len) {
		*f = zxw->ring[zxw->ring_head];
		zxw->ring_head = (zxw->ring_head + 1) % ZXW_IO_FIFO;
		zxw->ring_len--;
		ret = true;
	}
	spin_unlock_irqrestore(&zxw->frame_lock, flags);
	return ret;
}

/*
 * A work item processes the frames. The filter cannot call input_event()
 * on the virtual device, because the input core holds the event lock of
 * the source device while the filter runs.
 */
static void zxw_io_frame_work(struct work_struct *work)
{
	struct zxw_io *zxw = container_of(work, struct zxw_io, frame_work);
	struct zxw_io_frame *f = &zxw->work_frame;

	while (zxw_io_ring_pop(zxw, f)) {
		mutex_lock(&zxw->vdev_lock);
		if (zxw->fts_mode)
			zxw_io_fts_frame(zxw, f);
		else
			zxw_io_gt_frame(zxw, f);
		mutex_unlock(&zxw->vdev_lock);
	}
}

static void zxw_io_ring_push(struct zxw_io *zxw, const struct zxw_io_frame *f)
{
	unsigned long flags;

	spin_lock_irqsave(&zxw->frame_lock, flags);
	if (zxw->ring_len == ZXW_IO_FIFO) {
		/* Drop the oldest frame */
		zxw->ring_head = (zxw->ring_head + 1) % ZXW_IO_FIFO;
		zxw->ring_len--;
	}
	zxw->ring[(zxw->ring_head + zxw->ring_len) % ZXW_IO_FIFO] = *f;
	zxw->ring_len++;
	spin_unlock_irqrestore(&zxw->frame_lock, flags);

	queue_work(zxw->wq, &zxw->frame_work);
}

static int zxw_io_key_bit(unsigned int code)
{
	/* Default keymap of the upstream goodix driver */
	if (code == KEY_LEFTMETA)
		return 0;
	if (code >= KEY_F1 && code <= KEY_F6)
		return code - KEY_F1 + 1;
	return -1;
}

static bool zxw_io_filter(struct input_handle *handle, unsigned int type,
			  unsigned int code, int value)
{
	struct zxw_io *zxw = handle->private;
	struct zxw_io_contact *c = NULL;
	int bit;

	if (zxw->cur_slot >= 0 && zxw->cur_slot < ZXW_IO_SRC_SLOTS)
		c = &zxw->cur.c[zxw->cur_slot];

	switch (type) {
	case EV_ABS:
		switch (code) {
		case ABS_MT_SLOT:
			zxw->cur_slot = value;
			break;
		case ABS_MT_TRACKING_ID:
			if (c)
				c->active = value >= 0;
			break;
		case ABS_MT_POSITION_X:
			if (c)
				c->x = value;
			break;
		case ABS_MT_POSITION_Y:
			if (c)
				c->y = value;
			break;
		case ABS_MT_TOUCH_MAJOR:
			if (c)
				c->major = value;
			break;
		case ABS_MT_WIDTH_MAJOR:
			if (c)
				c->width = value;
			break;
		case ABS_MT_PRESSURE:
			if (c)
				c->pressure = value;
			break;
		}
		break;
	case EV_KEY:
		bit = zxw_io_key_bit(code);
		if (bit >= 0) {
			if (value)
				zxw->cur.keys |= BIT(bit);
			else
				zxw->cur.keys &= ~BIT(bit);
		}
		break;
	case EV_SYN:
		if (code == SYN_REPORT)
			zxw_io_ring_push(zxw, &zxw->cur);
		break;
	}

	/* The events of the real touchscreen go to the virtual device only */
	return true;
}

static bool zxw_io_match(struct input_handler *handler, struct input_dev *dev)
{
	struct zxw_io *zxw = handler->private;
	struct device_node *np;
	int i;

	if (dev == zxw->vdev ||
	    !test_bit(ABS_MT_POSITION_X, dev->absbit) ||
	    !test_bit(ABS_MT_POSITION_Y, dev->absbit))
		return false;

	if (!zxw->num_ts_np)
		return test_bit(INPUT_PROP_DIRECT, dev->propbit);

	np = dev->dev.parent ? dev_of_node(dev->dev.parent) : NULL;
	if (!np)
		return false;
	for (i = 0; i < zxw->num_ts_np; i++)
		if (np == zxw->ts_np[i])
			return true;
	return false;
}

static int zxw_io_connect(struct input_handler *handler, struct input_dev *dev,
			  const struct input_device_id *id)
{
	struct zxw_io *zxw = handler->private;
	struct input_handle *handle;
	int i, ret;

	if (zxw->src)
		return -EBUSY;

	handle = kzalloc(sizeof(*handle), GFP_KERNEL);
	if (!handle)
		return -ENOMEM;

	handle->dev = dev;
	handle->handler = handler;
	handle->name = ZXW_IO_NAME;
	handle->private = zxw;

	/* Start from the current state of the source */
	spin_lock_irq(&dev->event_lock);
	memset(&zxw->cur, 0, sizeof(zxw->cur));
	zxw->cur_slot = dev->absinfo ? dev->absinfo[ABS_MT_SLOT].value : 0;
	for (i = 0; dev->mt && i < min(dev->mt->num_slots, ZXW_IO_SRC_SLOTS);
	     i++) {
		const struct input_mt_slot *s = &dev->mt->slots[i];

		zxw->cur.c[i].active =
			input_mt_get_value(s, ABS_MT_TRACKING_ID) >= 0;
		zxw->cur.c[i].x = input_mt_get_value(s, ABS_MT_POSITION_X);
		zxw->cur.c[i].y = input_mt_get_value(s, ABS_MT_POSITION_Y);
	}
	spin_unlock_irq(&dev->event_lock);

	ret = input_register_handle(handle);
	if (ret)
		goto err_free;

	ret = input_open_device(handle);
	if (ret)
		goto err_unregister;

	zxw->src = handle;
	dev_info(zxw->dev, "using \"%s\" as touch source\n", dev->name);
	return 0;

err_unregister:
	input_unregister_handle(handle);
err_free:
	kfree(handle);
	return ret;
}

static void zxw_io_disconnect(struct input_handle *handle)
{
	struct zxw_io *zxw = handle->private;
	struct zxw_io_frame *f;

	input_close_device(handle);
	input_unregister_handle(handle);
	kfree(handle);
	zxw->src = NULL;

	/* Release the contacts of the virtual device */
	f = kzalloc(sizeof(*f), GFP_KERNEL);
	if (f) {
		zxw_io_ring_push(zxw, f);
		kfree(f);
	}
}

static const struct input_device_id zxw_io_ids[] = {
	{
		.flags = INPUT_DEVICE_ID_MATCH_EVBIT |
			 INPUT_DEVICE_ID_MATCH_ABSBIT,
		.evbit = { BIT_MASK(EV_ABS) },
		.absbit = { [BIT_WORD(ABS_MT_POSITION_X)] =
				BIT_MASK(ABS_MT_POSITION_X) },
	},
	{ }
};

static int zxw_io_register_vdev(struct zxw_io *zxw)
{
	struct input_dev *in;
	int ret;

	in = devm_input_allocate_device(zxw->dev);
	if (!in)
		return -ENOMEM;

	/* gtp_request_input_dev() */
	in->name = ZXW_IO_TS_NAME;
	in->phys = "input/ts";
	in->id.bustype = BUS_I2C;
	in->id.vendor = 0xdead;
	in->id.product = 0xbeef;
	in->id.version = 0x28bb;

	__set_bit(EV_SYN, in->evbit);
	__set_bit(EV_KEY, in->evbit);
	__set_bit(EV_ABS, in->evbit);
	__set_bit(INPUT_PROP_DIRECT, in->propbit);

	if (zxw->fts_mode) {
		ret = input_mt_init_slots(in, ZXW_IO_FTS_SLOTS,
					  INPUT_MT_DIRECT);
		if (ret)
			return ret;
		input_set_capability(in, EV_KEY, BTN_TOUCH);
		input_set_abs_params(in, ABS_MT_POSITION_X, 0,
				     zxw->abs_x_max, 0, 0);
		input_set_abs_params(in, ABS_MT_POSITION_Y, 0,
				     zxw->abs_y_max, 0, 0);
		input_set_abs_params(in, ABS_MT_TOUCH_MAJOR, 0, 255, 0, 0);
		input_set_abs_params(in, ABS_MT_PRESSURE, 0, 255, 0, 0);
	} else {
		ret = input_mt_init_slots(in, ZXW_IO_VSLOTS, 0);
		if (ret)
			return ret;
		input_set_abs_params(in, ABS_MT_POSITION_X, 0,
				     zxw->abs_x_max, 0, 0);
		input_set_abs_params(in, ABS_MT_POSITION_Y, 0,
				     zxw->abs_y_max, 0, 0);
		input_set_abs_params(in, ABS_MT_WIDTH_MAJOR, 0, 255, 0, 0);
		input_set_abs_params(in, ABS_MT_TOUCH_MAJOR, 0, 255, 0, 0);
		input_set_abs_params(in, ABS_MT_TRACKING_ID, 0, 255, 0, 0);
		input_set_abs_params(in, ABS_MT_ORIENTATION, 0, 1, 0, 0);
	}

	ret = input_register_device(in);
	if (ret)
		return ret;

	zxw->vdev = in;
	return 0;
}

static int zxw_io_get_ts_nodes(struct zxw_io *zxw)
{
	struct device_node *np = zxw->dev->of_node;
	int i, n;

	n = of_count_phandle_with_args(np, "zxw,touchscreen", NULL);
	if (n <= 0)
		return 0;

	zxw->ts_np = devm_kcalloc(zxw->dev, n, sizeof(*zxw->ts_np),
				  GFP_KERNEL);
	if (!zxw->ts_np)
		return -ENOMEM;

	for (i = 0; i < n; i++) {
		struct device_node *ts = of_parse_phandle(np, "zxw,touchscreen",
							  i);

		if (!ts)
			continue;
		/* The driver compares only the pointer and does not keep the reference */
		zxw->ts_np[zxw->num_ts_np++] = ts;
		of_node_put(ts);
	}
	return 0;
}

/* ------------------------------------------------------------------ */
/* LED blink (led_blink_thread() of the vendor driver)                  */
/* ------------------------------------------------------------------ */

static void zxw_io_set(struct zxw_io *zxw, enum zxw_io_gpio_id id, int val)
{
	/* The vendor driver ignored the DT flags: use raw values */
	if (zxw->gpio[id])
		gpiod_set_raw_value_cansleep(zxw->gpio[id], val);
}

static void zxw_io_led_work(struct work_struct *work)
{
	struct zxw_io *zxw = container_of(to_delayed_work(work), struct zxw_io,
					  led_work);
	unsigned long delay;

	if (zxw->touch_type != 4) {
		if (!zxw->led_on_phase) {
			zxw_io_set(zxw, ZXW_GPIO_LED_BLINK, 0);
			zxw_io_set(zxw, ZXW_GPIO_WAKEUP, 0);
		} else if (READ_ONCE(zxw->active)) {
			zxw_io_set(zxw, ZXW_GPIO_LED_BLINK, 1);
			zxw_io_set(zxw, ZXW_GPIO_WAKEUP, 1);
		}
		zxw->led_on_phase = !zxw->led_on_phase;
		/* msleep(led_delay) sleeps one jiffy more than the delay */
		delay = msecs_to_jiffies(READ_ONCE(zxw->led_delay)) + 1;
		schedule_delayed_work(&zxw->led_work, delay);
		return;
	}

	/* Touch type 4: 100 ms tick, the LED toggles every 20 ticks */
	WRITE_ONCE(zxw->led_delay, 20);
	if ((zxw->led_val % 20) == 0) {
		bool old = zxw->led_status;

		zxw->led_status = !old;
		zxw_io_set(zxw, ZXW_GPIO_LED_BLINK, old);
	}
	if (zxw->gpio[ZXW_GPIO_LED_UPDATE]) {
		int ud = zxw->update_delay;

		if (ud && ud == READ_ONCE(zxw->led_delay))
			zxw->update_status = !zxw->led_status;
		if (ud >= 1 && ud <= 98) {
			if (zxw->led_val % ud)
				goto next;
			zxw_io_set(zxw, ZXW_GPIO_LED_UPDATE,
				   zxw->update_status != 0);
			zxw->update_status = !zxw->update_status;
		}
		if (ud == 0)
			zxw_io_set(zxw, ZXW_GPIO_LED_UPDATE, 0);
		else if (ud == 99)
			zxw_io_set(zxw, ZXW_GPIO_LED_UPDATE, 1);
	}
next:
	zxw->led_val++;
	schedule_delayed_work(&zxw->led_work, msecs_to_jiffies(100) + 1);
}

/* ------------------------------------------------------------------ */
/* sysfs                                                               */
/* ------------------------------------------------------------------ */

static struct zxw_io *zxw_io_get(void)
{
	return READ_ONCE(zxw_io_inst);
}

/* "KEY=VALUE[,KEY=VALUE...]" with printable characters only */
static bool zxw_io_env_valid(const char *s)
{
	bool key = true, have_key = false, have_eq = false;

	if (!*s)
		return false;
	for (; *s; s++) {
		if (!isgraph(*s))
			return false;
		if (*s == ',') {
			if (!have_eq)
				return false;
			key = true;
			have_key = false;
			have_eq = false;
		} else if (key && *s == '=') {
			if (!have_key)
				return false;
			key = false;
			have_eq = true;
		} else if (key) {
			if (!isalnum(*s) && *s != '_')
				return false;
			have_key = true;
		}
	}
	return have_eq;
}

/*
 * Several vendor files return a value without a newline at the end. The
 * user space readers of the unit expect this format.
 */
static ssize_t zxw_io_emit_raw(char *buf, const char *val)
{
	ssize_t len = sysfs_emit(buf, "%s", val);

	return len;
}

static ssize_t uevent_point_show(struct kobject *kobj,
				 struct kobj_attribute *attr, char *buf)
{
	return zxw_io_emit_raw(buf, "0");
}

static ssize_t uevent_point_store(struct kobject *kobj,
				  struct kobj_attribute *attr,
				  const char *buf, size_t count)
{
	struct zxw_io *zxw = zxw_io_get();
	char event[ZXW_IO_UEVENT_MAX];
	char *envp[2];
	size_t len;
	int ret;

	if (!zxw)
		return -ENODEV;
	len = strnlen(buf, count);
	if (len && buf[len - 1] == '\n')
		len--;
	if (len >= sizeof(event))
		return -EINVAL;
	memcpy(event, buf, len);
	event[len] = '\0';
	if (!zxw_io_env_valid(event))
		return -EINVAL;

	envp[0] = event;
	envp[1] = NULL;
	ret = kobject_uevent_env(&zxw->misc.this_device->kobj, KOBJ_CHANGE,
				 envp);
	if (ret)
		return ret;
	return count;
}

static ssize_t ts_debug_show(struct kobject *kobj, struct kobj_attribute *attr,
			     char *buf)
{
	/* The vendor driver returns no data */
	return 0;
}

static ssize_t ts_debug_store(struct kobject *kobj, struct kobj_attribute *attr,
			      const char *buf, size_t count)
{
	struct zxw_io *zxw = zxw_io_get();
	unsigned int v;

	if (!zxw)
		return -ENODEV;
	v = (unsigned char)buf[0] - '0';
	if (v >= 10)
		v = 0;
	if (v != 9)
		WRITE_ONCE(zxw->touch_debug, v);
	return count;
}

static ssize_t touch_type_show(struct kobject *kobj,
			       struct kobj_attribute *attr, char *buf)
{
	struct zxw_io *zxw = zxw_io_get();

	if (!zxw)
		return -ENODEV;
	return sysfs_emit(buf, "%d\n", READ_ONCE(zxw->touch_point));
}

static ssize_t touch_type_store(struct kobject *kobj,
				struct kobj_attribute *attr,
				const char *buf, size_t count)
{
	struct zxw_io *zxw = zxw_io_get();

	if (!zxw)
		return -ENODEV;
	WRITE_ONCE(zxw->touch_config, buf[0] - '0');
	return count;
}

static ssize_t led_delay_show(struct kobject *kobj,
			      struct kobj_attribute *attr, char *buf)
{
	/* The vendor driver returns no data */
	return 0;
}

static ssize_t led_delay_store(struct kobject *kobj,
			       struct kobj_attribute *attr,
			       const char *buf, size_t count)
{
	struct zxw_io *zxw = zxw_io_get();

	if (!zxw)
		return -ENODEV;
	if (isdigit(buf[0]))
		WRITE_ONCE(zxw->led_delay, (buf[0] - '0') * 100);
	else
		WRITE_ONCE(zxw->led_delay, 1000);
	return count;
}

static ssize_t mic_detect_show(struct kobject *kobj,
			       struct kobj_attribute *attr, char *buf)
{
	struct zxw_io *zxw = zxw_io_get();
	const char *val = "0";

	if (!zxw)
		return -ENODEV;
	if (zxw->gpio[ZXW_GPIO_MIC_DETECT] &&
	    !gpiod_get_raw_value_cansleep(zxw->gpio[ZXW_GPIO_MIC_DETECT]))
		val = "1";
	return zxw_io_emit_raw(buf, val);
}

static ssize_t mic_detect_store(struct kobject *kobj,
				struct kobj_attribute *attr,
				const char *buf, size_t count)
{
	return count;
}

static ssize_t usb_power_show(struct kobject *kobj,
			      struct kobj_attribute *attr, char *buf)
{
	struct zxw_io *zxw = zxw_io_get();
	int val = 0;

	if (!zxw)
		return -ENODEV;
	if (zxw->gpio[ZXW_GPIO_USB_POWER])
		val = gpiod_get_raw_value_cansleep(zxw->gpio[ZXW_GPIO_USB_POWER]);
	return zxw_io_emit_raw(buf, val > 0 ? "1" : "0");
}

static ssize_t usb_power_store(struct kobject *kobj,
			       struct kobj_attribute *attr,
			       const char *buf, size_t count)
{
	struct zxw_io *zxw = zxw_io_get();
	struct gpio_desc *gpio;

	if (!zxw)
		return -ENODEV;
	gpio = zxw->gpio[ZXW_GPIO_USB_POWER];
	if (!gpio)
		return count;
	if (buf[0] == '1')
		gpiod_direction_output_raw(gpio, 1);
	else if (buf[0] == '0')
		gpiod_direction_output_raw(gpio, 0);
	return count;
}

#if IS_REACHABLE(CONFIG_SCSI)
/* scsi_probe_and_add_lun(): vendor "MICRON" and model "MT128G" */
static bool zxw_io_micron_ufs(void)
{
	struct scsi_device *sdev;
	struct Scsi_Host *shost;
	bool found = false;
	unsigned int i;

	for (i = 0; i < 16 && !found; i++) {
		shost = scsi_host_lookup(i);
		if (!shost)
			continue;
		shost_for_each_device(sdev, shost) {
			if (sdev->vendor && sdev->model &&
			    strstr(sdev->vendor, "MICRON") &&
			    strstr(sdev->model, "MT128G")) {
				found = true;
				scsi_device_put(sdev);
				break;
			}
		}
		scsi_host_put(shost);
	}
	return found;
}
#else
static bool zxw_io_micron_ufs(void)
{
	return false;
}
#endif

static ssize_t ota_verify_show(struct kobject *kobj,
			       struct kobj_attribute *attr, char *buf)
{
	return zxw_io_emit_raw(buf, zxw_io_micron_ufs() ? "1" : "0");
}

static ssize_t ota_verify_store(struct kobject *kobj,
				struct kobj_attribute *attr,
				const char *buf, size_t count)
{
	return count;
}

/* The vendor driver uses mode 0664 for all of these */
static struct kobj_attribute zxw_io_attr_uevent_point =
	__ATTR(uevent_point, 0664, uevent_point_show, uevent_point_store);
static struct kobj_attribute zxw_io_attr_ts_debug =
	__ATTR(ts_debug, 0664, ts_debug_show, ts_debug_store);
static struct kobj_attribute zxw_io_attr_touch_type =
	__ATTR(touch_type, 0664, touch_type_show, touch_type_store);
static struct kobj_attribute zxw_io_attr_led_delay =
	__ATTR(led_delay, 0664, led_delay_show, led_delay_store);
static struct kobj_attribute zxw_io_attr_mic_detect =
	__ATTR(mic_detect, 0664, mic_detect_show, mic_detect_store);
static struct kobj_attribute zxw_io_attr_usb_power =
	__ATTR(usb_power, 0664, usb_power_show, usb_power_store);
static struct kobj_attribute zxw_io_attr_ota_verify =
	__ATTR(ota_verify, 0664, ota_verify_show, ota_verify_store);

static struct attribute *zxw_io_touch_attrs[] = {
	&zxw_io_attr_uevent_point.attr,
	&zxw_io_attr_ts_debug.attr,
	&zxw_io_attr_touch_type.attr,
	&zxw_io_attr_led_delay.attr,
	&zxw_io_attr_mic_detect.attr,
	&zxw_io_attr_usb_power.attr,
	&zxw_io_attr_ota_verify.attr,
	NULL
};

static const struct attribute_group zxw_io_touch_group = {
	.attrs = zxw_io_touch_attrs,
};

static ssize_t virtualkeys_show(struct kobject *kobj,
				struct kobj_attribute *attr, char *buf)
{
	struct zxw_io *zxw = zxw_io_get();

	if (!zxw)
		return -ENODEV;
	return zxw_io_emit_raw(buf, zxw->cfg.vkeys);
}

static ssize_t virtual_exchange_show(struct kobject *kobj,
				     struct kobj_attribute *attr, char *buf)
{
	struct zxw_io *zxw = zxw_io_get();

	if (!zxw)
		return -ENODEV;
	return sysfs_emit(buf, "%d\n", READ_ONCE(zxw->key_exchange));
}

static ssize_t virtual_exchange_store(struct kobject *kobj,
				      struct kobj_attribute *attr,
				      const char *buf, size_t count)
{
	struct zxw_io *zxw = zxw_io_get();
	int v, ret;

	if (!zxw)
		return -ENODEV;
	ret = kstrtoint(buf, 10, &v);
	if (ret)
		return ret;
	WRITE_ONCE(zxw->key_exchange, v != 0);
	return count;
}

/* Both are mode 0444 in the vendor driver */
static struct kobj_attribute zxw_io_attr_virtualkeys = {
	.attr = { .name = "virtualkeys." ZXW_IO_TS_NAME, .mode = 0444 },
	.show = virtualkeys_show,
};

static struct kobj_attribute zxw_io_attr_virtual_exchange =
	__ATTR(virtual_exchange, 0444, virtual_exchange_show,
	       virtual_exchange_store);

static struct attribute *zxw_io_bp_attrs[] = {
	&zxw_io_attr_virtualkeys.attr,
	&zxw_io_attr_virtual_exchange.attr,
	NULL
};

static const struct attribute_group zxw_io_bp_group = {
	.attrs = zxw_io_bp_attrs,
};

/* ------------------------------------------------------------------ */
/* Probe                                                               */
/* ------------------------------------------------------------------ */

static void zxw_io_gpio_free(void *data)
{
	gpio_free((unsigned long)data);
}

/*
 * The vendor DT uses property names that gpiod_get() cannot find
 * ("usb-hub-switch", "wakeup_status_gpio", "usb_power_gpio"), thus the
 * driver uses of_get_named_gpio(). Same as the vendor driver, the driver
 * does not use the flags cell of the specifier, and all accesses use raw
 * values. If a property is missing or bad, the driver disables only the
 * related function.
 */

/*
 * Tell if the GPIO controller of the specifier is registered. The controller
 * node is the node after a gpio-map translation, as in gpiolib.
 */
static bool zxw_io_gpio_provider_ready(struct device_node *np, const char *prop)
{
	struct of_phandle_args spec;
	struct gpio_device *gdev;

	if (of_parse_phandle_with_args_map(np, prop, "gpio", 0, &spec))
		return true;

	gdev = gpio_device_find_by_fwnode(of_fwnode_handle(spec.np));
	of_node_put(spec.np);
	if (!gdev)
		return false;

	gpio_device_put(gdev);
	return true;
}

/*
 * of_get_named_gpio() returns -EPROBE_DEFER when no GPIO controller accepts
 * the specifier. The cause is a controller that is not registered, or a
 * specifier that a registered controller refuses (for example, a line number
 * out of range). Keep -EPROBE_DEFER only for the first cause.
 */
static int zxw_io_of_get_gpio(struct device *dev, const char *prop)
{
	int gpio;

	gpio = of_get_named_gpio(dev->of_node, prop, 0);
	if (gpio != -EPROBE_DEFER)
		return gpio;

	if (!zxw_io_gpio_provider_ready(dev->of_node, prop))
		return -EPROBE_DEFER;

	/* The controller is registered. A second failure is a bad specifier. */
	gpio = of_get_named_gpio(dev->of_node, prop, 0);
	if (gpio == -EPROBE_DEFER) {
		dev_warn(dev, "%s: the GPIO controller refuses the specifier\n",
			 prop);
		return -EINVAL;
	}

	return gpio;
}

static int zxw_io_get_gpio(struct zxw_io *zxw, enum zxw_io_gpio_id id,
			   enum zxw_io_gpio_init init)
{
	const char *prop = zxw_io_gpio_prop[id];
	struct device *dev = zxw->dev;
	unsigned long flags;
	int gpio, ret;

	gpio = zxw_io_of_get_gpio(dev, prop);
	if (gpio == -EPROBE_DEFER)
		return gpio;
	if (gpio < 0) {
		dev_dbg(dev, "%s not specified (%d)\n", prop, gpio);
		return 0;
	}

	if (init == ZXW_INIT_ASIS) {
		ret = gpio_request(gpio, prop);
		if (!ret)
			ret = devm_add_action_or_reset(dev, zxw_io_gpio_free,
						       (void *)(unsigned long)gpio);
	} else {
		if (init == ZXW_INIT_INPUT)
			flags = GPIOF_IN;
		else if (init == ZXW_INIT_HIGH)
			flags = GPIOF_OUT_INIT_HIGH;
		else
			flags = GPIOF_OUT_INIT_LOW;
		ret = devm_gpio_request_one(dev, gpio, flags, prop);
	}
	if (ret) {
		dev_warn(dev, "cannot set up %s: %d\n", prop, ret);
		return 0;
	}

	zxw->gpio[id] = gpio_to_desc(gpio);
	return 0;
}

static int zxw_io_init_gpios(struct zxw_io *zxw)
{
	static const enum zxw_io_gpio_id cams[] = {
		ZXW_GPIO_CAM1_RESET, ZXW_GPIO_CAM2_RESET, ZXW_GPIO_CAM3_RESET,
	};
	int i, ret;

	ret = zxw_io_get_gpio(zxw, ZXW_GPIO_LED_BLINK, ZXW_INIT_LOW);
	if (ret)
		return ret;
	ret = zxw_io_get_gpio(zxw, ZXW_GPIO_LED_UPDATE, ZXW_INIT_LOW);
	if (ret)
		return ret;

	for (i = 0; i < ARRAY_SIZE(cams); i++) {
		ret = zxw_io_get_gpio(zxw, cams[i], ZXW_INIT_HIGH);
		if (ret)
			return ret;
	}
	for (i = 0; i < ARRAY_SIZE(cams); i++) {
		if (!zxw->gpio[cams[i]])
			continue;
		zxw_io_set(zxw, cams[i], 0);
		msleep(200);
		zxw_io_set(zxw, cams[i], 1);
		msleep(100);
	}

	ret = zxw_io_get_gpio(zxw, ZXW_GPIO_USB_HUB, ZXW_INIT_LOW);
	if (ret)
		return ret;

	ret = zxw_io_get_gpio(zxw, ZXW_GPIO_WAKEUP, ZXW_INIT_LOW);
	if (ret)
		return ret;
	zxw_io_set(zxw, ZXW_GPIO_WAKEUP, 1);

	/* Probe does not configure it. Only a write to usb_power configures it. */
	ret = zxw_io_get_gpio(zxw, ZXW_GPIO_USB_POWER, ZXW_INIT_ASIS);
	if (ret)
		return ret;

	return zxw_io_get_gpio(zxw, ZXW_GPIO_MIC_DETECT, ZXW_INIT_INPUT);
}

static void zxw_io_destroy_wq(void *data)
{
	destroy_workqueue(data);
}

static void zxw_io_misc_deregister(void *data)
{
	misc_deregister(data);
}

static void zxw_io_kobj_put(void *data)
{
	kobject_put(data);
}

static void zxw_io_clear_inst(void *data)
{
	mutex_lock(&zxw_io_inst_lock);
	WRITE_ONCE(zxw_io_inst, NULL);
	mutex_unlock(&zxw_io_inst_lock);
}

static void zxw_io_unregister_handler(void *data)
{
	input_unregister_handler(data);
}

static void zxw_io_cancel_led(void *data)
{
	cancel_delayed_work_sync(data);
}

static int zxw_io_init_sysfs(struct zxw_io *zxw)
{
	struct device *dev = zxw->dev;
	int ret;

	zxw->touch_kobj = kobject_create_and_add("touch_type", NULL);
	if (!zxw->touch_kobj)
		return -ENOMEM;
	ret = devm_add_action_or_reset(dev, zxw_io_kobj_put, zxw->touch_kobj);
	if (ret)
		return ret;
	ret = sysfs_create_group(zxw->touch_kobj, &zxw_io_touch_group);
	if (ret)
		return ret;

	/* Optional, same as in the vendor driver */
	zxw->bp_kobj = kobject_create_and_add("board_properties", NULL);
	if (!zxw->bp_kobj) {
		dev_warn(dev, "cannot create /sys/board_properties\n");
		return 0;
	}
	ret = devm_add_action_or_reset(dev, zxw_io_kobj_put, zxw->bp_kobj);
	if (ret)
		return ret;
	ret = sysfs_create_group(zxw->bp_kobj, &zxw_io_bp_group);
	if (ret)
		dev_warn(dev, "cannot create virtual key files: %d\n", ret);
	return 0;
}

static int zxw_io_probe(struct platform_device *pdev)
{
	struct device *dev = &pdev->dev;
	struct zxw_io *zxw;
	int ret;

	zxw = devm_kzalloc(dev, sizeof(*zxw), GFP_KERNEL);
	if (!zxw)
		return -ENOMEM;

	zxw->dev = dev;
	zxw->active = true;
	zxw->led_delay = 1000;
	zxw->key_exchange = 1;
	zxw->tmp_value = ZXW_IO_KEY_DIV;
	spin_lock_init(&zxw->key_lock);
	spin_lock_init(&zxw->frame_lock);
	init_waitqueue_head(&zxw->key_wait);
	ret = devm_mutex_init(dev, &zxw->vdev_lock);
	if (ret)
		return ret;
	INIT_WORK(&zxw->frame_work, zxw_io_frame_work);
	INIT_DELAYED_WORK(&zxw->led_work, zxw_io_led_work);
	platform_set_drvdata(pdev, zxw);

	zxw_io_parse_config(zxw);

	ret = zxw_io_get_ts_nodes(zxw);
	if (ret)
		return ret;

	ret = zxw_io_init_gpios(zxw);
	if (ret)
		return dev_err_probe(dev, ret, "cannot get GPIOs\n");

	ret = zxw_io_register_vdev(zxw);
	if (ret)
		return dev_err_probe(dev, ret, "cannot register input device\n");

	/* The driver destroys it before it removes the virtual device */
	zxw->wq = alloc_ordered_workqueue("zxw_io", WQ_HIGHPRI);
	if (!zxw->wq)
		return -ENOMEM;
	ret = devm_add_action_or_reset(dev, zxw_io_destroy_wq, zxw->wq);
	if (ret)
		return ret;

	mutex_lock(&zxw_io_inst_lock);
	if (zxw_io_inst) {
		mutex_unlock(&zxw_io_inst_lock);
		return dev_err_probe(dev, -EBUSY, "only one instance\n");
	}
	WRITE_ONCE(zxw_io_inst, zxw);
	mutex_unlock(&zxw_io_inst_lock);
	ret = devm_add_action_or_reset(dev, zxw_io_clear_inst, NULL);
	if (ret)
		return ret;

	zxw->misc.minor = MISC_DYNAMIC_MINOR;
	zxw->misc.name = ZXW_IO_NAME;
	zxw->misc.fops = &zxw_io_fops;
	/*
	 * No parent: user space watches uevents of
	 * DEVPATH=/devices/virtual/misc/zxw_io.
	 */
	ret = misc_register(&zxw->misc);
	if (ret)
		return dev_err_probe(dev, ret, "cannot register misc device\n");
	ret = devm_add_action_or_reset(dev, zxw_io_misc_deregister, &zxw->misc);
	if (ret)
		return ret;

	ret = zxw_io_init_sysfs(zxw);
	if (ret)
		return dev_err_probe(dev, ret, "cannot create sysfs files\n");

	zxw->handler.name = ZXW_IO_NAME;
	zxw->handler.private = zxw;
	zxw->handler.filter = zxw_io_filter;
	zxw->handler.match = zxw_io_match;
	zxw->handler.connect = zxw_io_connect;
	zxw->handler.disconnect = zxw_io_disconnect;
	zxw->handler.id_table = zxw_io_ids;
	ret = input_register_handler(&zxw->handler);
	if (ret)
		return dev_err_probe(dev, ret, "cannot register input handler\n");
	ret = devm_add_action_or_reset(dev, zxw_io_unregister_handler,
				       &zxw->handler);
	if (ret)
		return ret;

	if (zxw->gpio[ZXW_GPIO_LED_BLINK]) {
		ret = devm_add_action_or_reset(dev, zxw_io_cancel_led,
					       &zxw->led_work);
		if (ret)
			return ret;
		schedule_delayed_work(&zxw->led_work, 0);
	}

	return 0;
}

/* zxw_io_suspend(), also used for freeze and poweroff */
static int zxw_io_suspend(struct device *dev)
{
	struct zxw_io *zxw = dev_get_drvdata(dev);

	WRITE_ONCE(zxw->active, false);
	zxw_io_set(zxw, ZXW_GPIO_LED_BLINK, 0);
	zxw_io_set(zxw, ZXW_GPIO_CAM1_RESET, 0);
	zxw_io_set(zxw, ZXW_GPIO_CAM2_RESET, 0);
	zxw_io_set(zxw, ZXW_GPIO_CAM3_RESET, 0);
	zxw_io_set(zxw, ZXW_GPIO_USB_HUB, 0);
	zxw_io_set(zxw, ZXW_GPIO_WAKEUP, 0);
	return 0;
}

/*
 * zxw_io_resume(): the LED and the wakeup GPIO follow the blink work.
 *
 * The camera 2 reset line is the reset line of the LT8918 on the GT6 board.
 * The vendor zxw_io_resume() does not wait after it releases this line. The
 * vendor reset_camera2() (0xffffff80088b57e0) waits 100 ms after the release.
 * This function uses the same wait, because the lt8918 driver writes to the
 * chip after the system resume.
 */
static int zxw_io_resume(struct device *dev)
{
	struct zxw_io *zxw = dev_get_drvdata(dev);

	WRITE_ONCE(zxw->active, true);
	zxw_io_set(zxw, ZXW_GPIO_CAM1_RESET, 1);
	zxw_io_set(zxw, ZXW_GPIO_CAM2_RESET, 1);
	zxw_io_set(zxw, ZXW_GPIO_CAM3_RESET, 1);
	zxw_io_set(zxw, ZXW_GPIO_USB_HUB, 1);
	if (zxw->gpio[ZXW_GPIO_CAM2_RESET])
		msleep(100);
	return 0;
}

static DEFINE_SIMPLE_DEV_PM_OPS(zxw_io_pm_ops, zxw_io_suspend, zxw_io_resume);

static const struct of_device_id zxw_io_of_match[] = {
	{ .compatible = "zxw,zxw_io" },
	{ }
};
MODULE_DEVICE_TABLE(of, zxw_io_of_match);

static struct platform_driver zxw_io_driver = {
	.probe = zxw_io_probe,
	.driver = {
		.name = ZXW_IO_NAME,
		.of_match_table = zxw_io_of_match,
		.pm = pm_sleep_ptr(&zxw_io_pm_ops),
		/* Open files of /dev/zxw_io keep pointers to the driver data */
		.suppress_bind_attrs = true,
	},
};
module_platform_driver(zxw_io_driver);

MODULE_DESCRIPTION("AuCAR zxw_io board helper for the GT6-CAR head unit");
MODULE_LICENSE("GPL");
