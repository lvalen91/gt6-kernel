#pragma once
#include <stddef.h>
#include <stdbool.h>
typedef unsigned char u8; typedef unsigned short u16; typedef unsigned int u32; typedef long ssize_t;
#define KERN_ERR "\0013"
int printk(const char *fmt, ...);
#define ARRAY_SIZE(a) (sizeof(a)/sizeof((a)[0]))
#define ENOMEM 12
#define ENODEV 19
#define EINVAL 22
unsigned long simple_strtoul(const char *, char **, unsigned int);
#define GFP_KERNEL 0x14000c0u
