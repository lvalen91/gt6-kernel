/*
 * Reconstructed AIS sensor backend interface, GT6-CAR system_a (Android 13, v4).
 * Source of every offset: decompilation/disassembly of
 *   lib64/libais.so          sha256 ebbb3bccaad14cdf7070a32a29f2a786a95c6b3ae275626043565e4f3d620eda
 *   lib64/libais_xs9922b.so  sha256 f94097d2048d907aea6a3f80467b8abdb39dd6680d088f011e18afcd7c12b906
 *   lib64/libais_pr2000.so   sha256 b53f18321ca5ecd6916b4027437aafe83e3ad1241a4e40aafc7eb90e57678d90
 *   lib64/libais_lt8918.so   sha256 7c930fa51089760485816e414733877675c6745eed9f60a0286cd5f0ee2e0505
 *   lib64/lib_xs9922b.so     sha256 2280728fb36e61699757b9d1265c6a2b682b0c6ff57ae00950caae9d7956a8cb
 * Names with suffix _unk are not known. Offsets are for aarch64 (LP64).
 */
#ifndef AIS_SENSOR_IFACE_H
#define AIS_SENSOR_IFACE_H
#include <stdint.h>

/* 8-byte register entry (table stride verified: 0x1d9a0 + 0x15b*8 == 0x1e478). */
struct camera_i2c_reg_array {
	uint16_t reg_addr;
	uint16_t reg_data;
	uint32_t delay;
};

/* Setting passed to platform slot [3] SlaveWriteRegisters / slot [2] SlaveReadRegister. */
struct camera_i2c_reg_setting {
	struct camera_i2c_reg_array *reg_array; /* +0x00 */
	uint16_t size;                          /* +0x08 */
	uint16_t pad_unk;                       /* +0x0a */
	uint32_t addr_type;                     /* +0x0c  1 = 8-bit reg, 2 = 16-bit reg */
	uint32_t data_type;                     /* +0x10  1 = 8-bit data, 2 = 16-bit read */
	uint16_t delay;                         /* +0x14 */
	uint16_t pad2_unk;                      /* +0x16 */
};

/* Platform function table given by libais.so (SensorDriver_Interface_Initialize@0x11bcc). */
struct sensor_platform_func_table {
	void *slot0_unk;                        /* libais.so .data 0x16008 */
	void *slot1_unk;                        /* libais.so .data 0x16010 */
	int (*slave_read)(void *ctxt, uint16_t slave_addr, struct camera_i2c_reg_setting *s);  /* SensorDriver_SlaveReadRegister */
	int (*slave_write)(void *ctxt, uint16_t slave_addr, struct camera_i2c_reg_setting *s); /* SensorDriver_SlaveWriteRegisters */
	void *execute_power_setting;            /* SensorDriver_ExecutePowerSetting */
	void *setup_gpio_interrupt;             /* SensorDriver_SetupGpioInterrupt */
	void *status_information;               /* SensorDriver_StatusInformation */
};

/* Static sensor_lib image: 0x18700 bytes copied by <name>_sensor_open_lib; allocation 0x18750. */
#define SL_CLOSE_LIB            0x00008 /* void* close_lib */
#define SL_FMT_UNK              0x00010 /* u32 0x07080003 in all backends */
#define SL_WIDTH                0x00014 /* u32, written by config_resolution */
#define SL_HEIGHT               0x00018 /* u32 */
#define SL_FPS_F                0x0001c /* float */
#define SL_DT_UNK               0x00024 /* u32 0x1e in all backends */
#define SL_NUM_CH_UNK           0x030d4 /* u32: xs9922b 4, pr2000 1, lt8918 1 */
#define SL_NAME                 0x030f0 /* char[] "xs9922b"/"pr2000"/"lt8918" */
#define SL_CAMERA_ID            0x03110 /* u32 */
#define SL_SLAVE_ADDR           0x03114 /* u16, 8-bit form: 0x60 / 0xb8 / 0x40 */
#define SL_I2C_FREQ_MODE        0x03118 /* u32: 1 / 0 / 0 */
#define SL_ADDR_TYPE            0x0311c /* u32 */
#define SL_DATA_TYPE            0x03120 /* u32 */
#define SL_ID_REG               0x03124 /* u16: 0x40f0 / 0x00fc / 0x0000 */
#define SL_ID_VAL               0x03126 /* u16: 0x9999 / 0x2000 / 0x1603 */
#define SL_ID_MASK              0x03128 /* u16: 0xffff */
#define SL_PWR_UP_ARRAY         0x03130 /* entries of 0x18 bytes: u32 seq_type, u16 seq_val@4, u64 config_val@8, u16 delay@0x10 */
#define SL_PWR_UP_COUNT         0x03250 /* u16 */
#define SL_PWR_DOWN_ARRAY       0x03258
#define SL_PWR_DOWN_COUNT       0x03378 /* u16 */
#define SL_BYTE_3380_UNK        0x03380 /* u8 1, copied to slave info +0xab0 */
#define SL_LINE_BYTES           0x04130 /* u16 width*2 */
#define SL_OUT_HEIGHT           0x04132 /* u16 */
#define SL_LINE_LEN             0x04134 /* u16 */
#define SL_FRAME_LEN            0x04136 /* u16 */
#define SL_PIXCLK_A             0x04138 /* u32 */
#define SL_PIXCLK_B             0x0413c /* u32 */
#define SL_F4144_UNK            0x04144 /* float (25.0 or 50.0) */
#define SL_F4148_UNK            0x04148 /* float (30.0 or 60.0) */
#define SL_CSI_LANE_CNT         0x043a4 /* u8 */
#define SL_CSI_SETTLE_CNT       0x043a5 /* u8 */
#define SL_CSI_LANE_MASK        0x043a6 /* u16 */
#define SL_FN_SET_PLATFORM_TBL  0x18680
#define SL_FN_POWER_SUSPEND     0x18698
#define SL_FN_POWER_RESUME      0x186a0
#define SL_FN_DETECT            0x186a8
#define SL_FN_DETECT_CHANNELS   0x186b0
#define SL_FN_INIT_SETTING      0x186b8
#define SL_FN_SET_CHANNEL_MODE  0x186c0
#define SL_FN_START_STREAM      0x186c8
#define SL_FN_STOP_STREAM       0x186d0
#define SL_FN_CONFIG_RESOLUTION 0x186d8
#define SL_FN_PARAM_CONFIG      0x186e8
#define SL_CUSTOM_PROBE         0x186f0 /* u8, must be != 0 for set_platform_func_table call */
#define SL_CH_MASK              0x186f4 /* u32, detect_device_channels ORs 0xf or 0x1 */
#define SL_PLATFORM_TBL         0x18700 /* struct sensor_platform_func_table (7 slots) */
#define SL_MUTEX                0x18738
#define SL_CTXT                 0x18740
#define SL_STATE                0x18748 /* 1 open, 2 streaming, 3 stopped */

/* /dev/xs9922b0 (lib_xs9922b.so iic_write_byte@0x141b0, iic_read_byte@0x1421c). */
#define XS9922B_IOC_READ   0x80017800u /* _IOR('x', 0, 1) */
#define XS9922B_IOC_WRITE  0x40017801u /* _IOW('x', 1, 1) */
/* Argument is a 32-bit word in both directions:
 *   bits 0-15 register, bits 16-23 value (write input / read output). */

/* msm camera_v2 sensor ioctls used by libais.so. */
#define VIDIOC_MSM_SENSOR_CFG_AIS       0xc0b856c1u /* arg 0xb8 bytes, int cfgtype @0 */
#define VIDIOC_MSM_SENSOR_INIT_CFG_AIS  0xc0d856cau /* arg 0xd8 bytes, cfgtype 0 then 1 */
#define VIDIOC_MSM_SENSOR_GET_SUBDEV_ID_AIS 0xc00456c3u
#define AIS_SENSOR_CFG_SLAVE_READ_I2C   1
#define AIS_SENSOR_CFG_WRITE_I2C        2
#define AIS_SENSOR_CFG_SLAVE_WRITE_I2C  3
#define AIS_SENSOR_CFG_POWER_UP         5
#define AIS_SENSOR_CFG_POWER_DOWN       6

/* Setting block for cfgtype 3 (sensor_slave_write_i2c_setting@0x14300). */
struct ais_slave_write_cfg {
	struct camera_i2c_reg_array *reg_setting; /* +0x00 */
	uint16_t size;                            /* +0x08 */
	uint16_t pad_unk;
	uint32_t addr_type;                       /* +0x0c */
	uint32_t data_type;                       /* +0x10 */
	uint16_t delay;                           /* +0x14 */
	uint16_t pad2_unk;
	uint16_t slave_addr;                      /* +0x18 */
};

#endif /* AIS_SENSOR_IFACE_H */
