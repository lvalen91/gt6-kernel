#pragma once
#include <linux/kernel.h>
struct device { struct device *parent; };
struct device_attribute;
struct attribute { const char *name; unsigned short mode; };
struct device_attribute { struct attribute attr; ssize_t (*show)(struct device *, struct device_attribute *, char *); ssize_t (*store)(struct device *, struct device_attribute *, const char *, size_t); };
#define DEVICE_ATTR(_n,_m,_s,_st) struct device_attribute dev_attr_##_n = { { #_n, _m }, _s, _st }
struct i2c_adapter { struct device dev; };
struct i2c_client { unsigned short flags, addr; struct i2c_adapter *adapter; struct device dev; };
struct i2c_msg { unsigned short addr, flags, len; u8 *buf; };
struct i2c_device_id;
#define I2C_M_RD 1
#define I2C_FUNC_I2C 1
int i2c_transfer(struct i2c_adapter *, struct i2c_msg *, int);
int i2c_check_functionality(struct i2c_adapter *, unsigned int);
struct i2c_adapter *to_i2c_adapter(struct device *);
void *kmalloc(size_t, unsigned int); void kfree(void *); void *devm_kzalloc(struct device *, size_t, unsigned int);
void *memcpy(void *, const void *, size_t); size_t strlen(const char *);
void msleep(unsigned int); void gpio_set_value(unsigned int, int);
int isspace(int); int tolower(int);
void dev_err(struct device *, const char *, ...);
struct kobject; struct kobject *kobject_create_and_add(const char *, struct kobject *); void kobject_del(struct kobject *);
int sysfs_create_file(struct kobject *, const struct attribute *);
struct of_device_id { char name[32]; char type[32]; char compatible[128]; const void *data; };
struct dev_pm_ops { int (*prepare)(struct device *); void (*complete)(struct device *); int (*suspend)(struct device *); int (*resume)(struct device *); };
struct device_driver { const char *name; const struct of_device_id *of_match_table; const struct dev_pm_ops *pm; };
struct i2c_driver { int (*probe)(struct i2c_client *, const struct i2c_device_id *); int (*remove)(struct i2c_client *); struct device_driver driver; };
#define module_i2c_driver(d) int dummy_##d
#define MODULE_LICENSE(x)
