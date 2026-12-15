/* Lt9211c_Drv_MipiRx_VideTiming_Set @ 0xffffff8008bbfa90/*Lt9211c_Drv_MipiRx_VideTiming_Set*/ body ffffff8008bbfa90-ffffff8008bbfb6f */

void Lt9211c_Drv_MipiRx_VideTiming_Set(void)

{
  HDMI_WriteI2C_Byte(0xff,0xd0);
  HDMI_WriteI2C_Byte(0xd,uRamffffff800a2df7df);
  HDMI_WriteI2C_Byte(0xe,uRamffffff800a2df7de);
  HDMI_WriteI2C_Byte(0xf,uRamffffff800a2df7dd);
  HDMI_WriteI2C_Byte(0x10,uRamffffff800a2df7dc);
  HDMI_WriteI2C_Byte(0x15,uRamffffff800a2df7d8);
  HDMI_WriteI2C_Byte(0x17,uRamffffff800a2df7d7);
  HDMI_WriteI2C_Byte(0x18,uRamffffff800a2df7d6);
  HDMI_WriteI2C_Byte(0x11,uRamffffff800a2df7d5);
  HDMI_WriteI2C_Byte(0x12,uRamffffff800a2df7d4);
  HDMI_WriteI2C_Byte(0x13,uRamffffff800a2df7d3);
  HDMI_WriteI2C_Byte(0x14,uRamffffff800a2df7d2);
  HDMI_WriteI2C_Byte(0x4c,uRamffffff800a2df7cf);
  HDMI_WriteI2C_Byte(0x16,uRamffffff800a2df7ce);
  HDMI_WriteI2C_Byte(0x19,uRamffffff800a2df7cd);
  HDMI_WriteI2C_Byte(0x1a,g_stmRxVidTiming);
  return;
}


