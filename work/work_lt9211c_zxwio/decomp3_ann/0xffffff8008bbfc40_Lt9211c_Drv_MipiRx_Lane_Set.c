/* Lt9211c_Drv_MipiRx_Lane_Set @ 0xffffff8008bbfc40/*Lt9211c_Drv_MipiRx_Lane_Set*/ body ffffff8008bbfc40-ffffff8008bbfcdf */

void Lt9211c_Drv_MipiRx_Lane_Set(void)

{
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0x3f,8);
  HDMI_WriteI2C_Byte(0x40,4);
  HDMI_WriteI2C_Byte(0x41,3);
  HDMI_WriteI2C_Byte(0x42,2);
  HDMI_WriteI2C_Byte(0x43,1);
  HDMI_WriteI2C_Byte(0x45,4);
  HDMI_WriteI2C_Byte(0x46,3);
  HDMI_WriteI2C_Byte(0x47,2);
  HDMI_WriteI2C_Byte(0x48,1);
  HDMI_WriteI2C_Byte(0x44,0);
  HDMI_WriteI2C_Byte(0x49,0);
  return;
}


