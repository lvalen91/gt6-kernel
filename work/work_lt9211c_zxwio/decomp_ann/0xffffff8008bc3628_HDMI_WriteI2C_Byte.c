/* HDMI_WriteI2C_Byte @ 0xffffff8008bc3628/*HDMI_WriteI2C_Byte*/ body ffffff8008bc3628-ffffff8008bc3663 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 HDMI_WriteI2C_Byte(undefined4 param_1,undefined4 param_2)

{
  if (_g_lt9211c_ctrl == 0) {
    return 0;
  }
  icci_smbus_write_byte_data(_g_lt9211c_ctrl,param_1,param_2);
  return 1;
}


