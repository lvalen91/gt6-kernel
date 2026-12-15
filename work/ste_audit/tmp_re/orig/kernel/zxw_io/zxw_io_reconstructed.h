/* SPDX-License-Identifier: GPL-2.0 */
/*
 * zxw_io_reconstructed.h - reconstructed interface of the AuCAR "zxw_io" driver
 * Source binary : vmlinux54.elf (4.14.190-perf #54), sha256
 *                 677aef0735e5272ab76c820cbbc4f12a3744001dd70b85644544c8e8b9901c04
 * Load base     : 0xffffff8008080000 (symbolized by vmlinux-to-elf)
 * Every symbol below has its address from kallsyms_54.map
 * (sha256 b7940a4f30b565f107f9ef64701077925fbb9eb71fc0e4ea68ec598dbad1b7dd).
 */
#ifndef _ZXW_IO_RECONSTRUCTED_H
#define _ZXW_IO_RECONSTRUCTED_H

#include <linux/types.h>

/* ---- exported to other built-in drivers (callers: see spec_interfaces.tsv) ---- */
void  reset_camera2(void);                         /* 0xffffff80088b57e0 */
void  set_usb_hub_switch(int state);               /* 0xffffff80088b5838 */
void  set_wakeup_state(int state);                 /* 0xffffff80088b5888 */
void  setTouchKeyData(int state, int x, int y);    /* 0xffffff80088b58c8 */
void  zxw_io_report_event(const char *mode, const char *state); /* 0xffffff80088b5950 */
char *GetIniKeyString(const char *title, const char *key, const char *buf); /* 0xffffff80088b5a08 */
int   GetIniKeyInt(const char *title, const char *key);   /* 0xffffff80088b5b90 */
char *GetIniStringbyKey(const char *title, const char *key); /* 0xffffff80088b5c38 */
const char *zxw_get_touch_dev_name(void);          /* 0xffffff80088b5c58 */
int   zxw_get_touch_initialized(void);             /* 0xffffff80088b5c68 */
int   zxw_get_touch_swap(void);                    /* 0xffffff80088b5e60 */
u32   zxw_get_touch_mirror(void);                  /* 0xffffff80088b5f70: bit16 = mirror X, bit0 = mirror Y */
u32   zxw_get_touch_width_height(void);            /* 0xffffff80088b6208: (width << 16) | height */
void  zxw_set_touch_type(int type);                /* 0xffffff80088b6550 */
void  zxw_set_touch_point(int point);              /* 0xffffff80088b6568 */
int   zxw_get_touch_type(void);                    /* 0xffffff80088b6578 */
int   zxw_get_touch_debug(void);                   /* 0xffffff80088b6650 */
int   zxw_get_touch_config(void);                  /* 0xffffff80088b6660 */
int   zxw_get_touch_rotation(void);                /* 0xffffff80088b6670 */
int   led_blink_thread(void *data);                /* 0xffffff80088b68b0 */
int   zxw_io_suspend(struct device *dev);          /* 0xffffff80088b6ad0 */
int   zxw_io_resume(struct device *dev);           /* 0xffffff80088b6bc0 */

/* defined outside the zxw_io compilation unit, listed for completeness */
void  zxw_debug_init(char *cmdline);               /* 0xffffff8008084538, no caller found */
extern int zxw_width;                              /* 0xffffff800a0d6948 .data, written by dsi_panel_get_mode */
extern int zxw_height;                             /* 0xffffff800a0d694c .data, written by dsi_panel_get_mode */
extern int zxw_no_debug;                           /* 0xffffff800a1ff004 .bss */

/* serial_report_value() lives in the Goodix gt9xx driver (0xffffff8008a88fe0) */
void serial_report_value(int slot, int x, int y);

/*
 * /dev/zxw_io read/write word (4 bytes, CPU byte order = little endian).
 * read  (zxw_read 0xffffff80088b6c78):  bit31 = 1 -> key/touch released
 *                                        bits30..16 = x, bits15..0 = y
 * write (zxw_write 0xffffff80088b6da8): bit31 = 1 -> release (x = y = -1)
 *                                        bits30..29 = slot, bits28..16 = x (13 bit),
 *                                        bits15..0 = y
 */
#define ZXW_IO_WORD_RELEASE   0x80000000u
#define ZXW_IO_RD_X(w)        (((w) >> 16) & 0x7fff)
#define ZXW_IO_RD_Y(w)        ((w) & 0xffff)
#define ZXW_IO_WR_SLOT(w)     (((w) >> 29) & 0x3)
#define ZXW_IO_WR_X(w)        (((w) >> 16) & 0x1fff)
#define ZXW_IO_WR_Y(w)        ((w) & 0xffff)

#endif /* _ZXW_IO_RECONSTRUCTED_H */
