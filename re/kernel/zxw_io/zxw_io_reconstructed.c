// SPDX-License-Identifier: GPL-2.0
/*
 * zxw_io_reconstructed.c - reconstruction of the AuCAR "zxw_io" misc driver
 *
 * Source binary : vmlinux54.elf (Linux 4.14.190-perf #54, arm64), sha256
 *                 677aef0735e5272ab76c820cbbc4f12a3744001dd70b85644544c8e8b9901c04
 * Method        : Ghidra 12.2 headless decompile (-noanalysis, per-function) and
 *                 llvm-objdump disassembly; .data pointers resolved through
 *                 R_AARCH64_RELATIVE entries of .rela.dyn. See method.tsv.
 * Compilation unit range (kallsyms order): 0xffffff80088b57e0 .. 0xffffff80088b7a50
 * plus __init parse_boot_cmd_lines 0xffffff8009c52e10, zxw_init 0xffffff8009c52e38,
 * __exit zxw_exit 0xffffff8009c8a048.
 *
 * The comment before each function gives its start address. Names of static
 * data come from kallsyms_54.map. This file shows code that the compiler adds
 * (stack protector, uaccess checks, inlined helpers) as the source-level call.
 */
#include <linux/module.h>
#include <linux/kernel.h>
#include <linux/init.h>
#include <linux/platform_device.h>
#include <linux/miscdevice.h>
#include <linux/fs.h>
#include <linux/uaccess.h>
#include <linux/wait.h>
#include <linux/sched.h>
#include <linux/kthread.h>
#include <linux/delay.h>
#include <linux/gpio.h>
#include <linux/of_gpio.h>
#include <linux/kobject.h>
#include <linux/sysfs.h>
#include <linux/string.h>
#include <linux/ctype.h>
#include <linux/slab.h>
#include "zxw_io_reconstructed.h"

/* ------------------------------------------------------------------------ */
/* .data (initial values read from vmlinux54.elf file offsets)                */
/* ------------------------------------------------------------------------ */
int mic_detect_gpio    = -1;   /* 0xffffff800a0f70c8 */
int led_update_gpio    = -1;   /* 0xffffff800a0f70cc */
int led_blink_gpio     = -1;   /* 0xffffff800a0f70d0 */
int camera1_reset_gpio = -1;   /* 0xffffff800a0f70d4 */
int camera2_reset_gpio = -1;   /* 0xffffff800a0f70d8 */
int camera3_reset_gpio = -1;   /* 0xffffff800a0f70dc */
int active_state       = 1;    /* 0xffffff800a0f70e0 */
int led_delay          = 1000; /* 0xffffff800a0f70e4 (0x3e8) */
int usb_hub_switch     = -1;   /* 0xffffff800a0f70e8 */
int wakeup_status_gpio = -1;   /* 0xffffff800a0f70ec */
int usb_power_gpio     = -1;   /* 0xffffff800a0f70f0 */
int gt9xx_key_exchange_enable = 1; /* 0xffffff800a0f70f4 */
static DECLARE_WAIT_QUEUE_HEAD(get_key_value); /* 0xffffff800a0f70f8 */

/* config values that load on first use; sentinel -8 (0xfffffff8) = "not read yet" */
static int sPrivdata2         = -8; /* 0xffffff800a0f7160 */
static int sTouchSwap         = -8; /* 0xffffff800a0f7164 */
static int sTouchMirrorWidth  = -8; /* 0xffffff800a0f7168 */
static int sTouchMirrorHeight = -8; /* 0xffffff800a0f716c */
static int sScreenOrigin      = -8; /* 0xffffff800a0f7170 */
static int sTouchWidth        = -8; /* 0xffffff800a0f7174 */
static int sTouchHeight       = -8; /* 0xffffff800a0f7178 */
static int sScreenWidth       = -8; /* 0xffffff800a0f717c */
static int sScreenHeight      = -8; /* 0xffffff800a0f7180 */
static int sRotation          = -8; /* 0xffffff800a0f7184 */
static int sRotEnable         = -8; /* 0xffffff800a0f7188 */

/* .bss */
int update_delay;              /* 0xffffff800a2b5c78, only reader led_blink_thread+0x11c; no writer found (ADRP page scan) */
int touch_type;                /* 0xffffff800a2b5c7c */
int touch_point;               /* 0xffffff800a2b5c80 */
int touch_config;              /* 0xffffff800a2b5c84 */
int touch_debug;               /* 0xffffff800a2b5c88 */
int touch_convert;             /* 0xffffff800a2b5c8c, no reference found */
int micron_ufs;                /* 0xffffff800a2b5c90, set to 1 by scsi_probe_and_add_lun+0x97c (str @0xffffff80088f8c3c) */
int touchkey_state;            /* 0xffffff800a2b5c94 */
u32 touchkey_value;            /* 0xffffff800a2b5c98 */
struct kobject *gt9xx_virtual_key_properties_kobj; /* 0xffffff800a2b5ca0 */
static char szLine[0x1000];    /* 0xffffff800a2b5ca8 */
static char tmpstr[0x1000];    /* 0xffffff800a2b6ca8 */
static char p_zxw_config_buffer[0x1000]; /* 0xffffff800a2b7ca8 (size = distance to next symbol) */
static char virtual_key_maps[300];       /* 0xffffff800a2b8cb4 (memset size 300 in probe) */

#define ZXW_CONFIG_SECTION "zxw_Config"  /* string @0xffffff80099971bf */

static struct miscdevice zxw_io_device; /* defined below, 0xffffff800a0f7110 */

/* ------------------------------------------------------------------------ */
/* 0xffffff80088b57e0 */
void reset_camera2(void)
{
	if (camera2_reset_gpio > 0) {
		gpio_set_value_cansleep(camera2_reset_gpio, 0);
		msleep(100);
		gpio_set_value_cansleep(camera2_reset_gpio, 1);
		msleep(100);
	}
}
/* no __ksymtab_* entry for any zxw_io symbol: callers are built-in only */

/* 0xffffff80088b5838 */
void set_usb_hub_switch(int state)
{
	printk(KERN_ERR "set_usb_hub_switch usb_hub_switch : %d state : %d\r\n",
	       usb_hub_switch, state);
	if (usb_hub_switch > 0)
		gpio_set_value_cansleep(usb_hub_switch, state);
}

/* 0xffffff80088b5888 */
void set_wakeup_state(int state)
{
	if (wakeup_status_gpio > 0)
		gpio_set_value_cansleep(wakeup_status_gpio, state);
}

/*
 * 0xffffff80088b58c8
 * Goodix gt9xx calls this function (goodix_ts_work_func+0x1cc, gtp_touch_key+0x18c/+0x1a0/
 * +0x1f4/+0x2f8). Stores one key/touch word and wakes a blocked zxw_read().
 */
void setTouchKeyData(int state, int x, int y)
{
	if (state == 0 && (int)touchkey_value < 0)
		return;                       /* release already reported */

	if (state)
		touchkey_value = (u32)y | ((u32)x << 16);
	else
		touchkey_value |= 0x80000000;

	if (touch_debug == 8)
		printk(KERN_ERR "state=%d tmp_X=%d tmp_Y=%d 0x%x\n",
		       state, x, y, touchkey_value);
	touchkey_state = 1;
	wake_up_interruptible_sync(&get_key_value); /* __wake_up_sync(q, 1, 1) */
}

/* 0xffffff80088b5950 : KOBJ_CHANGE uevent on /dev/zxw_io misc device */
void zxw_io_report_event(const char *mode, const char *state)
{
	char *envp[2];
	char *buf;
	struct miscdevice *misc = &zxw_io_device;

	buf = kasprintf(GFP_KERNEL, "MODE=%s,STATE=%s", mode, state);
	envp[0] = buf;
	envp[1] = NULL;
	printk(KERN_ERR "%s\n path=%s\n", buf,
	       kobject_get_path(&misc->this_device->kobj, GFP_KERNEL));
	kobject_uevent_env(&misc->this_device->kobj, KOBJ_CHANGE, envp);
	/* UNKNOWN: buf and the path string are not freed in the binary (no kfree call) */
}

/*
 * 0xffffff80088b5a08
 * INI parser. The character '@' separates lines (not '\n'). Section header "[title]".
 * Comment lines start with '#' or "//". Returns a static buffer or "".
 * After the section matches, the flag stays set for the rest of the buffer.
 */
char *GetIniKeyString(const char *title, const char *key, const char *buf)
{
	int len = strlen(buf);
	int i = 0, n;
	bool in_section = false;
	char *eq;

	for (n = 0; n < len; n++, buf++) {
		char c = *buf;

		if (c == '\0' || i >= 0x1000)
			return "";
		szLine[i] = c;
		if (c != '@') {
			i++;
			continue;
		}
		szLine[i] = '\0';
		eq = strchr(szLine, '=');
		if (in_section && eq) {
			if (strstr(szLine, key) && szLine[0] != '#' &&
			    !(szLine[0] == '/' && szLine[1] == '/')) {
				strcpy(tmpstr, eq + 1);
				return tmpstr;
			}
			i = 0;
			in_section = true;
		} else {
			strcpy(tmpstr, "[");
			strcat(tmpstr, title);
			strcat(tmpstr, "]");
			i = 0;
			if (strncmp(tmpstr, szLine, strlen(tmpstr)) == 0)
				in_section = true;
		}
	}
	return "";
}

/*
 * Inlined at every GetIniKeyInt call site: skip spaces; "+"/"-" prefix -> base 10;
 * last char 'h'/'H' -> base 16; else base 0 (auto). Empty -> base 0.
 */
static inline int zxw_ini_atoi(const char *s)
{
	unsigned int base;

	while (isspace(*s))
		s++;
	if (*s == '\0')
		base = 0;
	else if (*s == '+' || *s == '-')
		base = 10;
	else
		base = (tolower(s[strlen(s) - 1]) == 'h') ? 16 : 0;
	return simple_strtol(s, NULL, base);
}

/* 0xffffff80088b5b90 */
int GetIniKeyInt(const char *title, const char *key)
{
	return zxw_ini_atoi(GetIniKeyString(title, key, p_zxw_config_buffer));
}

/* 0xffffff80088b5c38 */
char *GetIniStringbyKey(const char *title, const char *key)
{
	return GetIniKeyString(title, key, p_zxw_config_buffer);
}

/* 0xffffff80088b5c58 */
const char *zxw_get_touch_dev_name(void)
{
	return "TouchScreenZXW";           /* @0xffffff80099bd50d */
}

/* 0xffffff80088b5c68 : 1 when TouchType, TouchWidth or TouchHeight is non-zero */
int zxw_get_touch_initialized(void)
{
	if (sPrivdata2 != -8)
		return sPrivdata2;
	if (GetIniKeyInt(ZXW_CONFIG_SECTION, "TouchType") ||
	    GetIniKeyInt(ZXW_CONFIG_SECTION, "TouchWidth"))
		sPrivdata2 = 1;
	else
		sPrivdata2 = GetIniKeyInt(ZXW_CONFIG_SECTION, "TouchHeight") != 0;
	return sPrivdata2;
}

/* 0xffffff80088b5e60 */
int zxw_get_touch_swap(void)
{
	int cfg = touch_config;

	if (!zxw_get_touch_initialized())
		return 1;
	if (sTouchSwap == -8)
		sTouchSwap = GetIniKeyInt(ZXW_CONFIG_SECTION, "TouchSwap");
	if (touch_config == 9)
		return 0;
	return sTouchSwap ? sTouchSwap : (cfg > 3);
}

/* 0xffffff80088b5f70 : return (mirror_x << 16) | mirror_y */
u32 zxw_get_touch_mirror(void)
{
	bool origin1, mx, my;

	if (touch_config == 9)
		return 0;
	if (sTouchMirrorWidth == -8)
		sTouchMirrorWidth = GetIniKeyInt(ZXW_CONFIG_SECTION, "TouchMirrorWidth");
	if (sTouchMirrorHeight == -8)
		sTouchMirrorHeight = GetIniKeyInt(ZXW_CONFIG_SECTION, "TouchMirrorHeight");
	if (sScreenOrigin == -8)
		sScreenOrigin = GetIniKeyInt(ZXW_CONFIG_SECTION, "ScreenOrigin");

	origin1 = (sScreenOrigin == 1);
	mx = (sTouchMirrorWidth == 0) && ((touch_config | 6) == 7);
	my = (sTouchMirrorHeight == 0) && ((touch_config | 5) == 7);
	return ((origin1 != mx) ? 0x10000 : 0) | (origin1 != my);
}

/* 0xffffff80088b6208 : return (width << 16) | height */
u32 zxw_get_touch_width_height(void)
{
	if (!zxw_get_touch_initialized())
		return 0x04380780;            /* 1080 << 16 | 1920 */
	if (sTouchWidth == -8)
		sTouchWidth = GetIniKeyInt(ZXW_CONFIG_SECTION, "TouchWidth");
	if (sTouchHeight == -8)
		sTouchHeight = GetIniKeyInt(ZXW_CONFIG_SECTION, "TouchHeight");
	if (sScreenWidth == -8)
		sScreenWidth = GetIniKeyInt(ZXW_CONFIG_SECTION, "ScreenWidth");
	if (sScreenHeight == -8)
		sScreenHeight = GetIniKeyInt(ZXW_CONFIG_SECTION, "ScreenHeight");
	if (sScreenWidth < 1)
		sScreenWidth = 1280;
	if (sScreenHeight < 1)
		sScreenHeight = 720;
	if (sTouchWidth == 0)
		sTouchWidth = (sScreenHeight <= sScreenWidth) ? sScreenHeight : sScreenWidth;
	if (sTouchHeight == 0)
		sTouchHeight = (sScreenHeight <= sScreenWidth) ? sScreenWidth : sScreenHeight;
	return ((u32)sTouchWidth << 16) | (u32)sTouchHeight;
}

/* 0xffffff80088b6550 : only the first caller sets the value */
void zxw_set_touch_type(int type)
{
	if (touch_type == 0)
		touch_type = type;
}

/* 0xffffff80088b6568 */
void zxw_set_touch_point(int point)
{
	touch_point = point;
}

/* 0xffffff80088b6578 */
int zxw_get_touch_type(void)
{
	if (!zxw_get_touch_initialized()) {
		touch_type = 1;
		return 1;
	}
	if (touch_type == 0)
		touch_type = GetIniKeyInt(ZXW_CONFIG_SECTION, "TouchType");
	return touch_type;
}

/* 0xffffff80088b6650 */
int zxw_get_touch_debug(void)
{
	return touch_debug;
}

/* 0xffffff80088b6660 */
int zxw_get_touch_config(void)
{
	return touch_config;
}

/* 0xffffff80088b6670 */
int zxw_get_touch_rotation(void)
{
	int land = GetIniKeyInt(ZXW_CONFIG_SECTION, "isLandScreen");

	if (sRotation == -8)
		sRotation = (GetIniKeyInt(ZXW_CONFIG_SECTION, "ScreenRotation") / 90) % 4;
	if (sRotEnable == -8)
		sRotEnable = GetIniKeyInt(ZXW_CONFIG_SECTION, "rotation_support");
	if (sRotEnable != 1 || land == 0)
		return 0;
	return sRotation;
}

/* 0xffffff80088b68b0 */
int led_blink_thread(void *data)
{
	static int val;                    /* 0xffffff800a2b8ca8 led_blink_thread.val */
	static bool led_status;            /* 0xffffff800a2b8cac led_blink_thread.led_status */
	static int update_status;          /* 0xffffff800a2b8cb0 led_blink_thread.update_status */
	int type = zxw_get_touch_type();

	printk(KERN_ERR "led_blink_thread  type = %d led_blink_gpio : %d led_update_gpio : %d",
	       type, led_blink_gpio, led_update_gpio);

	if (type != 4) {
		for (;;) {
			gpio_set_value_cansleep(led_blink_gpio, 0);
			if (wakeup_status_gpio > 0)
				gpio_set_value_cansleep(wakeup_status_gpio, 0);
			msleep(led_delay);
			if (active_state) {
				gpio_set_value_cansleep(led_blink_gpio, 1);
				if (wakeup_status_gpio > 0)
					gpio_set_value_cansleep(wakeup_status_gpio, 1);
			}
			msleep(led_delay);
		}
	}

	for (;;) {
		led_delay = 20;
		if (led_blink_gpio > 0 && (val % 20) == 0) {
			bool old = led_status;

			led_status = !led_status;
			gpio_set_value_cansleep(led_blink_gpio, old);
			if (led_delay == 0)
				gpio_set_value_cansleep(led_blink_gpio, 0);
			else if (led_delay == 99)
				gpio_set_value_cansleep(led_blink_gpio, 1);
		}
		if (led_update_gpio > 0) {
			if (update_delay && update_delay == led_delay)
				update_status = !led_status;
			if (update_delay >= 1 && update_delay <= 98) {
				if (val % update_delay)
					goto next;
				gpio_set_value_cansleep(led_update_gpio, update_status != 0);
				update_status = (update_status == 0);
			}
			if (update_delay == 0)
				gpio_set_value_cansleep(led_update_gpio, 0);
			else if (update_delay == 99)
				gpio_set_value_cansleep(led_update_gpio, 1);
		}
next:
		val++;
		msleep(100);
	}
	return 0;
}

/* 0xffffff80088b6ad0 */
int zxw_io_suspend(struct device *dev)
{
	active_state = 0;
	if (led_blink_gpio > 0)
		gpio_set_value_cansleep(led_blink_gpio, 0);
	if (camera1_reset_gpio > 0)
		gpio_set_value_cansleep(camera1_reset_gpio, 0);
	if (camera2_reset_gpio > 0)
		gpio_set_value_cansleep(camera2_reset_gpio, 0);
	if (camera3_reset_gpio > 0)
		gpio_set_value_cansleep(camera3_reset_gpio, 0);
	set_usb_hub_switch(0);             /* inlined */
	printk(KERN_ERR "==========zxw_io_suspend================\n");
	if (wakeup_status_gpio > 0)
		gpio_set_value_cansleep(wakeup_status_gpio, 0);
	return 0;
}

/* 0xffffff80088b6bc0 */
int zxw_io_resume(struct device *dev)
{
	active_state = 1;
	if (camera1_reset_gpio > 0)
		gpio_set_value_cansleep(camera1_reset_gpio, 1);
	if (camera2_reset_gpio > 0)
		gpio_set_value_cansleep(camera2_reset_gpio, 1);
	if (camera3_reset_gpio > 0)
		gpio_set_value_cansleep(camera3_reset_gpio, 1);
	set_usb_hub_switch(1);             /* inlined */
	printk(KERN_ERR "==========zxw_io_resume================\n");
	return 0;
}

/*
 * 0xffffff80088b6c78 : block until setTouchKeyData() posts a word; copy 4 bytes.
 * The code does not check the wait result: a signal also continues to the copy.
 */
static ssize_t zxw_read(struct file *filp, char __user *buf, size_t count, loff_t *ppos)
{
	wait_event_interruptible(get_key_value, touchkey_state != 0);
	if (copy_to_user(buf, &touchkey_value, 4))
		return 0;
	touchkey_state = 0;
	return 4;
}

/*
 * 0xffffff80088b6da8 : inject one multitouch contact into the Goodix input device
 * (serial_report_value() in gt9xx, uses g_ts->input_dev).
 */
static ssize_t zxw_write(struct file *filp, const char __user *buf, size_t count, loff_t *ppos)
{
	u32 v = 0xffffffff;
	int slot, x, y;

	if (copy_from_user(&v, buf, 4))
		;                              /* result ignored in the binary */
	if ((int)v < 0) {
		slot = (v >> 29) & 3;
		x = -1;
		y = -1;
	} else {
		y = v & 0xffff;
		x = (v >> 16) & 0x1fff;
		slot = v >> 29;
	}
	serial_report_value(slot, x, y);
	return count;
}

/* 0xffffff80088b6eb0 : no command is decoded; every cmd returns -ENOTTY (-25) */
static long zxw_ioctl(struct file *filp, unsigned int cmd, unsigned long arg)
{
	printk(KERN_ERR "zxw_ioctl\n");
	return -ENOTTY;
}

/* 0xffffff80088b6ed0 */
static int zxw_open(struct inode *inode, struct file *filp)
{
	return 0;
}

/* 0xffffff80088b6ed8 */
static int zxw_release(struct inode *inode, struct file *filp)
{
	return 0;
}

/* 0xffffff800a0f7190 : no .owner, no .compat_ioctl, no .llseek */
static const struct file_operations zxw_fops = {
	.read           = zxw_read,
	.write          = zxw_write,
	.unlocked_ioctl = zxw_ioctl,
	.open           = zxw_open,
	.release        = zxw_release,
};

/* 0xffffff800a0f7110 : minor 255 = MISC_DYNAMIC_MINOR, node /dev/zxw_io */
static struct miscdevice zxw_io_device = {
	.minor = MISC_DYNAMIC_MINOR,
	.name  = "zxw_io",
	.fops  = &zxw_fops,
};

/* ---- sysfs: /sys/touch_type/<attr> (kobject "touch_type" under /sys) ---- */

/* 0xffffff80088b7528 */
static ssize_t uevent_show(struct device *dev, struct device_attribute *attr, char *buf)
{
	buf[0] = '0';
	return 1;
}

/* 0xffffff80088b7538 : send the written text as one uevent env string */
static ssize_t uevent_store(struct device *dev, struct device_attribute *attr,
			    const char *buf, size_t count)
{
	char event[256];
	char *envp[2];

	strcpy(event, buf);              /* no length check in the binary */
	envp[0] = event;
	envp[1] = NULL;
	kobject_uevent_env(&zxw_io_device.this_device->kobj, KOBJ_CHANGE, envp);
	printk(KERN_ERR "touch uevent_store event : %s", event);
	return count;
}

/* 0xffffff80088b75d0 : writes nothing into buf */
static ssize_t touch_debug_show(struct device *dev, struct device_attribute *attr, char *buf)
{
	printk(KERN_ERR "echo touch_debug = %d\n", touch_debug);
	return 0;
}

/* 0xffffff80088b75f8 : first char '0'..'9'; '9' is ignored; non-digit -> 0 */
static ssize_t touch_debug_store(struct device *dev, struct device_attribute *attr,
				 const char *buf, size_t count)
{
	unsigned int v = (unsigned char)buf[0] - '0';

	if (v >= 10)
		v = 0;
	if (v != 9) {
		touch_debug = v;
		printk(KERN_ERR "echo touch_debug = %d,count = %ld\n", buf[0], count);
	}
	return count;
}

/* 0xffffff80088b7650 : returns touch_point as the byte count, buf untouched */
static ssize_t touch_config_show(struct device *dev, struct device_attribute *attr, char *buf)
{
	printk(KERN_ERR "echo touch_config = %d touch_point =  %d\n", touch_config, touch_point);
	return touch_point;
}

/* 0xffffff80088b7688 */
static ssize_t touch_config_store(struct device *dev, struct device_attribute *attr,
				  const char *buf, size_t count)
{
	touch_config = buf[0] - '0';
	printk(KERN_ERR "echo touch_config = %d,count = %ld\n", buf[0], count);
	return count;
}

/* 0xffffff80088b76d0 */
static ssize_t led_delay_show(struct device *dev, struct device_attribute *attr, char *buf)
{
	printk("echo led_delay = %d\n", led_delay);
	return 0;
}

/* 0xffffff80088b76f8 : '0'..'9' -> (c - '0') * 100 ms, other -> 1000 ms */
static ssize_t led_delay_store(struct device *dev, struct device_attribute *attr,
			       const char *buf, size_t count)
{
	led_delay = 1000;
	if ((unsigned char)(buf[0] - '0') < 10)
		led_delay = buf[0] * 100 - 4800;
	printk("echo touch_type = %d,count = %ld\n", buf[0], count);
	return count;
}

/* 0xffffff80088b7758 : '1' when the GPIO reads 0, else '0' */
static ssize_t mic_detect_show(struct device *dev, struct device_attribute *attr, char *buf)
{
	char c = '0';

	if (gpio_is_valid(mic_detect_gpio))
		c = gpio_get_value_cansleep(mic_detect_gpio) ? '0' : '1';
	buf[0] = c;
	printk("echo mic_detect_show = %c\n", c);
	return 1;
}

/* 0xffffff80088b77b0 */
static ssize_t mic_detect_store(struct device *dev, struct device_attribute *attr,
				const char *buf, size_t count)
{
	printk("echo mic_detect_store = %d,count = %ld\n", buf[0], count);
	return count;
}

/* 0xffffff80088b77e8 : prints the GPIO level, writes nothing into buf, returns 1 */
static ssize_t usb_power_show(struct device *dev, struct device_attribute *attr, char *buf)
{
	if (gpio_is_valid(usb_power_gpio))
		printk(KERN_ERR "echo usb_power_gpio : %d usb_power_show = %d\n",
		       usb_power_gpio, gpio_get_value_cansleep(usb_power_gpio));
	return 1;
}

/* 0xffffff80088b7838 */
static ssize_t usb_power_store(struct device *dev, struct device_attribute *attr,
			       const char *buf, size_t count)
{
	printk(KERN_ERR "usb_power_store usb_power_gpio : %d buf : %d", usb_power_gpio, buf[0]);
	if (buf[0] == '1') {
		if (usb_power_gpio < 1)
			return count;
		gpio_direction_output(usb_power_gpio, 1);
		printk(KERN_ERR "set_usb_power_store 1");
	} else if (buf[0] == '0') {
		if (usb_power_gpio < 1)
			return count;
		gpio_direction_output(usb_power_gpio, 0);
		printk(KERN_ERR "set_usb_power_store 0");
	} else {
		printk(KERN_ERR "set_usb_power_store value can ONLY be 0 or 1");
	}
	return count;
}

/* 0xffffff80088b78e8 */
static ssize_t ota_verify_show(struct device *dev, struct device_attribute *attr, char *buf)
{
	char c = micron_ufs ? '1' : '0';

	buf[0] = c;
	printk(KERN_ERR "micron_ufs = %c\n", c);
	return 1;
}

/* 0xffffff80088b7920 */
static ssize_t ota_verify_store(struct device *dev, struct device_attribute *attr,
				const char *buf, size_t count)
{
	return 0;
}

/* dev_attr_* 0xffffff800a0f7330..0xffffff800a0f7410, all mode 0664 */
static DEVICE_ATTR(uevent_point, 0664, uevent_show, uevent_store);
static DEVICE_ATTR(ts_debug, 0664, touch_debug_show, touch_debug_store);
static DEVICE_ATTR(touch_type, 0664, touch_config_show, touch_config_store);
static DEVICE_ATTR(led_delay, 0664, led_delay_show, led_delay_store);
static DEVICE_ATTR(mic_detect, 0664, mic_detect_show, mic_detect_store);
static DEVICE_ATTR(usb_power, 0664, usb_power_show, usb_power_store);
static DEVICE_ATTR(ota_verify, 0664, ota_verify_show, ota_verify_store);

/* ---- /sys/board_properties (Android virtual keys) ---- */

/* 0xffffff80088b7928 */
static ssize_t gt9xx_virtual_keys_register(struct kobject *kobj, struct kobj_attribute *attr,
					   char *buf)
{
	memcpy(buf, virtual_key_maps, strlen(virtual_key_maps));
	return strlen(virtual_key_maps);
}

/* 0xffffff80088b7970 */
static ssize_t gt9xx_virtual_exchange_show(struct kobject *kobj, struct kobj_attribute *attr,
					   char *buf)
{
	return sprintf(buf, "%d\n", gt9xx_key_exchange_enable);
}

/* 0xffffff80088b79a0 */
static ssize_t gt9xx_virtual_exchange_store(struct kobject *kobj, struct kobj_attribute *attr,
					    const char *buf, size_t count)
{
	int v;

	if (sscanf(buf, "%d", &v) != 1)
		return -EINVAL;
	/* format strings have two KERN_ERR prefixes in the binary (\x013\x013) */
	printk(KERN_ERR KERN_ERR "%s: set virtual_exchange= %d \n", __func__, v);
	gt9xx_key_exchange_enable = (v != 0);
	printk(KERN_ERR KERN_ERR "%s: set synaptics_key_exchange_enable= %d \n", __func__);
	return count;
}

/* 0xffffff800a0f7450 / 0xffffff800a0f7470, both mode 0444 */
static struct kobj_attribute gt9xx_virtual_keys_attr = {
	.attr = { .name = "virtualkeys.TouchScreenZXW", .mode = 0444 },
	.show = gt9xx_virtual_keys_register,
};
static struct kobj_attribute gt9xx_key_virtual_exchange_attr = {
	.attr = { .name = "virtual_exchange", .mode = 0444 },
	.show = gt9xx_virtual_exchange_show,
	.store = gt9xx_virtual_exchange_store,
};
static struct attribute *gt9xx_virtual_key_properties_attrs[] = { /* 0xffffff800a0f7438 */
	&gt9xx_virtual_keys_attr.attr,
	&gt9xx_key_virtual_exchange_attr.attr,
	NULL,
};
static struct attribute_group gt9xx_virtual_key_properties_attr_group = { /* 0xffffff800a0f7410 */
	.attrs = gt9xx_virtual_key_properties_attrs,
};

/*
 * Reconstruction helper only: the binary repeats this sequence inline in
 * zxw_io_probe for led-blink-gpio, led-update-gpio and usb-hub-switch.
 */
static int zxw_get_out_gpio(struct device_node *np, const char *prop, int level,
			    const char *nospec_fmt, const char *dirfail_msg)
{
	int gpio = of_get_named_gpio(np, prop, 0);

	if (!gpio_is_valid(gpio)) {
		printk(nospec_fmt, gpio);
		return gpio;
	}
	if (gpio_direction_output(gpio, level)) {
		printk(dirfail_msg);
		gpio_free(gpio);
		return -1;
	}
	return gpio;
}

/* 0xffffff80088b6ee0 */
static int zxw_io_probe(struct platform_device *pdev)
{
	struct device_node *np = pdev->dev.of_node;
	struct kobject *kobj;
	struct task_struct *t;
	char *vk;

	kobj = kobject_create_and_add("touch_type", NULL);
	misc_register(&zxw_io_device);          /* return value ignored */

	if (sysfs_create_file(kobj, &dev_attr_uevent_point.attr) < 0 ||
	    sysfs_create_file(kobj, &dev_attr_ts_debug.attr) < 0 ||
	    sysfs_create_file(kobj, &dev_attr_touch_type.attr) < 0 ||
	    sysfs_create_file(kobj, &dev_attr_led_delay.attr) < 0 ||
	    sysfs_create_file(kobj, &dev_attr_mic_detect.attr) < 0 ||
	    sysfs_create_file(kobj, &dev_attr_usb_power.attr) < 0 ||
	    sysfs_create_file(kobj, &dev_attr_ota_verify.attr) < 0)
		goto err;

	led_blink_gpio = zxw_get_out_gpio(np, "led-blink-gpio", 0,
		KERN_ERR "led_blink_gpio gpio %d not specified\n",
		KERN_ERR "set_direction for led-blink-gpio failed\n");
	led_update_gpio = zxw_get_out_gpio(np, "led-update-gpio", 0,
		KERN_ERR "led_update_gpio gpio %d not specified\n",
		KERN_ERR "set_direction for led-update-gpio failed\n");

	if (led_blink_gpio > 0) {
		t = kthread_create(led_blink_thread, NULL, "led_blink_thread");
		if (!IS_ERR(t))
			wake_up_process(t);
	}

	camera1_reset_gpio = of_get_named_gpio(np, "camera1-reset-gpio", 0);
	camera2_reset_gpio = of_get_named_gpio(np, "camera2-reset-gpio", 0);
	camera3_reset_gpio = of_get_named_gpio(np, "camera3-reset-gpio", 0);
	if (!gpio_is_valid(camera1_reset_gpio))
		printk(KERN_ERR "gpio %d not specified\n", camera1_reset_gpio);
	if (!gpio_is_valid(camera2_reset_gpio))
		printk(KERN_ERR "camera2_reset_gpio gpio %d not specified\n", camera2_reset_gpio);
	if (!gpio_is_valid(camera3_reset_gpio))
		printk(KERN_ERR "camera3_reset_gpio gpio %d not specified\n", camera3_reset_gpio);

	if (camera1_reset_gpio > 0 && gpio_direction_output(camera1_reset_gpio, 1)) {
		printk(KERN_ERR "set_direction for camera1-reset-gpio failed\n");
		gpio_free(camera1_reset_gpio);
		camera1_reset_gpio = -1;
	}
	if (camera2_reset_gpio > 0 && gpio_direction_output(camera2_reset_gpio, 1)) {
		printk(KERN_ERR "set_direction for camera2-reset-gpio failed\n");
		gpio_free(camera2_reset_gpio);
		camera2_reset_gpio = -1;
	}
	if (camera3_reset_gpio > 0 && gpio_direction_output(camera3_reset_gpio, 1)) {
		/* the binary reuses the camera2 message string 0xffffff80099bd0e3 */
		printk(KERN_ERR "set_direction for camera2-reset-gpio failed\n");
		gpio_free(camera3_reset_gpio);
		camera3_reset_gpio = -1;
	}
	if (camera1_reset_gpio > 0) {
		gpio_set_value_cansleep(camera1_reset_gpio, 0);
		msleep(200);
		gpio_set_value_cansleep(camera1_reset_gpio, 1);
		msleep(100);
	}
	if (camera2_reset_gpio > 0) {
		gpio_set_value_cansleep(camera2_reset_gpio, 0);
		msleep(200);
		gpio_set_value_cansleep(camera2_reset_gpio, 1);
		msleep(100);
	}
	if (camera3_reset_gpio > 0) {
		gpio_set_value_cansleep(camera3_reset_gpio, 0);
		msleep(200);
		gpio_set_value_cansleep(camera3_reset_gpio, 1);
		msleep(100);
	}

	usb_hub_switch = zxw_get_out_gpio(np, "usb-hub-switch", 0,
		KERN_ERR "usb_hub_switch gpio %d not specified\n",
		KERN_ERR "set_direction for usb_hub_switch failed\n");

	wakeup_status_gpio = of_get_named_gpio(np, "wakeup_status_gpio", 0);
	if (gpio_is_valid(wakeup_status_gpio)) {
		if (gpio_direction_output(wakeup_status_gpio, 0)) {
			printk(KERN_ERR "set_direction for wakeup_status_gpio failed\n");
			gpio_free(wakeup_status_gpio);
			wakeup_status_gpio = -1;
			goto usb_power;
		}
	} else {
		printk(KERN_ERR "wakeup_status_gpio gpio %d not specified\n", wakeup_status_gpio);
	}
	if (gpio_is_valid(wakeup_status_gpio) && wakeup_status_gpio > 0)
		gpio_set_value_cansleep(wakeup_status_gpio, 1);
usb_power:
	usb_power_gpio = of_get_named_gpio(np, "usb_power_gpio", 0);
	if (!gpio_is_valid(usb_power_gpio))   /* reuses the wakeup_status message string */
		printk(KERN_ERR "wakeup_status_gpio gpio %d not specified\n", usb_power_gpio);

	gt9xx_virtual_key_properties_kobj = kobject_create_and_add("board_properties", NULL);
	if (gt9xx_virtual_key_properties_kobj) {
		if (sysfs_create_group(gt9xx_virtual_key_properties_kobj,
				       &gt9xx_virtual_key_properties_attr_group)) {
			printk(KERN_ERR "Create Virtual Key SYSFS Failed!!!");
			goto err;
		}
		vk = GetIniKeyString(ZXW_CONFIG_SECTION, "VirtualKey", p_zxw_config_buffer);
		memset(virtual_key_maps, 0, 300);
		memcpy(virtual_key_maps, vk, strlen(vk));   /* no bound check in the binary */
	}

	mic_detect_gpio = of_get_named_gpio(np, "mic-detect-gpio", 0);
	if (gpio_is_valid(mic_detect_gpio)) {
		if (gpio_direction_input(mic_detect_gpio)) {
			printk(KERN_ERR "set_direction for mic-detect-gpio failed\n");
			gpio_free(mic_detect_gpio);
			mic_detect_gpio = -1;
		}
	} else {
		printk(KERN_ERR "mic_detect_gpio gpio %d not specified\n", mic_detect_gpio);
	}
	printk(KERN_ERR "==============zxw_io_probe=================\n");
	return 0;

err:
	if (gt9xx_virtual_key_properties_kobj)
		kobject_del(gt9xx_virtual_key_properties_kobj);
	kobject_del(kobj);
	return 0;                               /* the binary returns 0 on every path */
}

/* 0xffffff80095bb170 */
static const struct of_device_id zxw_io_of_match[] = {
	{ .compatible = "zxw,zxw_io" },
	{ }
};

/* 0xffffff80095bb300 : suspend/resume also used for freeze/thaw/poweroff/restore */
static SIMPLE_DEV_PM_OPS(zxw_io_dev_pm_ops, zxw_io_suspend, zxw_io_resume);

/* 0xffffff800a0f7280 : no .remove, no .owner */
static struct platform_driver zxw_driver = {
	.probe  = zxw_io_probe,
	.driver = {
		.name           = "zxw_io",
		.of_match_table = zxw_io_of_match,
		.pm             = &zxw_io_dev_pm_ops,
	},
};

/*
 * 0xffffff8009c52e10 : early_param("zxw.config_addr", parse_boot_cmd_lines)
 * obs_kernel_param __setup_parse_boot_cmd_lines @0xffffff8009cdea18:
 * str -> "zxw.config_addr", setup_func -> parse_boot_cmd_lines, early = 1.
 * Copies the whole kernel command line value into the 4 KiB INI buffer without
 * a length check.
 */
static int __init parse_boot_cmd_lines(char *str)
{
	strcpy(p_zxw_config_buffer, str);
	return 0;
}
early_param("zxw.config_addr", parse_boot_cmd_lines);

/* 0xffffff8009c52e38 : device_initcall (__initcall_zxw_init6 @0xffffff8009cdfc18) */
static int __init zxw_init(void)
{
	return platform_driver_register(&zxw_driver);
}

/* 0xffffff8009c8a048 : does not unregister the platform driver */
static void __exit zxw_exit(void)
{
	misc_deregister(&zxw_io_device);
}

module_init(zxw_init);
module_exit(zxw_exit);

/*
 * 0xffffff8008084538 zxw_debug_init: in .text directly after __entry_text_end,
 * outside this unit. vmlinux54.elf has no BL/B/ADRP/RELA reference to it.
 */
void zxw_debug_init(char *cmdline)
{
	char *p = strstr(cmdline, "ZXWNoDebug");
	char c;

	if (!p) {
		printk("==========zxw_debug_init CAN'T find ZXWNoDebug option in : %s", cmdline);
		return;
	}
	c = p[strlen("ZXWNoDebug=")];
	printk("==========zxw_debug_init:%c===============\n", c);
	if (c == '1')
		zxw_no_debug = 1;
	else if (c == '0')
		zxw_no_debug = 0;
}

MODULE_LICENSE("GPL"); /* UNKNOWN: built-in, no .modinfo license string verified */
