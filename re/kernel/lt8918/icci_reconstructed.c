// SPDX-License-Identifier: GPL-2.0
/*
 * icci_reconstructed.c - shared CCI/QUP byte-access helpers used by the
 * pr2000, lt8918 and lt9211 glue drivers in kernel 4.14.190-perf #54.
 *
 * Source binary: vmlinux54.elf, sha256
 *   677aef0735e5272ab76c820cbbc4f12a3744001dd70b85644544c8e8b9901c04
 * Address range: 0xffffff8008bb8a98 .. 0xffffff8008bb8f78 (between the
 * lt8918 functions and the xs9922b functions).
 * UNKNOWN: original source file name. This file is in lt8918/ only because
 * of its address position.
 *
 * Offsets that the binary uses (and the member that matches in the Qualcomm
 * 4.14 camera_v2 headers):
 *   s_ctrl + 0x10  sensor_device_type  (msm_sensor_driver_platform_probe
 *                                        stores 1 at 0xffffff8008bae4a0)
 *   s_ctrl + 0xb60 sensor_i2c_client   (same use in msm_sensor_match_id
 *                                        0xffffff8008baf170)
 *   client + 0x00  i2c_func_tbl; +0x38 = i2c_util, +0x20 = i2c_write_table
 *   client + 0x10  cci_client; cci_client + 0 = cci_subdev
 *   subdev + 0xe8  dev_priv (v4l2_get_subdevdata), same load in
 *                  msm_cci_config 0xffffff8008b909c0
 *   cci_dev + 0x2a8 cci_state: msm_cci_config prints
 *                  "%s invalid cci state %d" (0xffffff8009a2a660) with this
 *                  field when it is not 0 (0xffffff8008b90b80..0xb88).
 */
#include <linux/kernel.h>
#include "msm_sensor.h"
#include "msm_cci.h"
#include "msm_camera_i2c.h"
#include "lt8918_reconstructed.h"

/* 0xffffff8008bb8a98 */
void init_cci_i2c_dev(struct msm_sensor_ctrl_t *s_ctrl)
{
	struct msm_camera_i2c_client *client;
	struct cci_device *cci_dev;
	int rc;

	if (!s_ctrl)
		return;
	client = s_ctrl->sensor_i2c_client;
	cci_dev = v4l2_get_subdevdata(client->cci_client->cci_subdev);
	if (!cci_dev) {
		printk(KERN_ERR "%s get cci_dev failed\n", __func__);
		return;
	}
	if (cci_dev->cci_state != CCI_STATE_ENABLED) {
		rc = client->i2c_func_tbl->i2c_util(client, MSM_CCI_INIT);
		printk(KERN_ERR "%s cci_init rc = %d\n", __func__, rc);
	}
}

/* 0xffffff8008bb8b10 */
void release_cci_i2c_dev(struct msm_sensor_ctrl_t *s_ctrl)
{
	struct msm_camera_i2c_client *client;
	struct cci_device *cci_dev;
	int rc;

	if (!s_ctrl)
		return;
	client = s_ctrl->sensor_i2c_client;
	cci_dev = v4l2_get_subdevdata(client->cci_client->cci_subdev);
	if (!cci_dev) {
		printk(KERN_ERR "%s get cci_dev failed\n", __func__);
		return;
	}
	if (cci_dev->cci_state == CCI_STATE_ENABLED) {
		rc = client->i2c_func_tbl->i2c_util(client, MSM_CCI_RELEASE);
		printk(KERN_ERR "%s cci release rc = %d\n", __func__, rc);
	}
}

/* 0xffffff8008bb8b90 */
int icci_smbus_read_byte_data(struct msm_sensor_ctrl_t *s_ctrl, u8 reg, u8 *val)
{
	uint16_t data;
	int rc;

	if (!s_ctrl)
		return -ENOENT;	/* -2 */

	if (s_ctrl->sensor_device_type == MSM_CAMERA_PLATFORM_DEVICE) {
		init_cci_i2c_dev(s_ctrl);			/* inlined */
		rc = msm_camera_cci_i2c_read(s_ctrl->sensor_i2c_client, reg,
					     &data, MSM_CAMERA_I2C_BYTE_DATA);
		if (rc < 0)
			release_cci_i2c_dev(s_ctrl);		/* inlined */
	} else {
		rc = msm_camera_qup_i2c_read(s_ctrl->sensor_i2c_client, reg,
					     &data, MSM_CAMERA_I2C_BYTE_DATA);
	}
	*val = (u8)data;	/* byte load from the stack slot */
	return rc;
}

/* 0xffffff8008bb8d00 */
int icci_smbus_read_bytes_data(struct msm_sensor_ctrl_t *s_ctrl, u8 reg, u8 *buf, u32 num)
{
	int rc;

	if (!s_ctrl)
		return -ENOENT;

	if (s_ctrl->sensor_device_type == MSM_CAMERA_PLATFORM_DEVICE) {
		init_cci_i2c_dev(s_ctrl);
		rc = msm_camera_cci_i2c_read_seq(s_ctrl->sensor_i2c_client, reg, buf, num);
		if (rc < 0)
			release_cci_i2c_dev(s_ctrl);
	} else {
		rc = msm_camera_qup_i2c_read_seq(s_ctrl->sensor_i2c_client, reg, buf, num);
	}
	return rc;
}

/* 0xffffff8008bb8e40 */
int icci_smbus_write_byte_data(struct msm_sensor_ctrl_t *s_ctrl, u8 reg, u8 val)
{
	int rc;

	if (!s_ctrl)
		return -ENOENT;

	if (s_ctrl->sensor_device_type == MSM_CAMERA_PLATFORM_DEVICE) {
		init_cci_i2c_dev(s_ctrl);
		rc = msm_camera_cci_i2c_write(s_ctrl->sensor_i2c_client, reg, val,
					      MSM_CAMERA_I2C_BYTE_DATA);
		if (rc < 0)
			release_cci_i2c_dev(s_ctrl);
	} else {
		rc = msm_camera_qup_i2c_write(s_ctrl->sensor_i2c_client, reg, val,
					      MSM_CAMERA_I2C_BYTE_DATA);
	}
	return rc;
}
