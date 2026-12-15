/* Lt9211c_Drv_MipiRx_VideTiming_Set @ 0xffffff8008bbfa90 body ffffff8008bbfa90-ffffff8008bbfb6f */

void Lt9211c_Drv_MipiRx_VideTiming_Set(void)

{
  HDMI_WriteI2C_Byte(0xff,0xd0);
  HDMI_WriteI2C_Byte(0xd,g_stmRxVidTiming[0x13]);
  HDMI_WriteI2C_Byte(0xe,g_stmRxVidTiming[0x12]);
  HDMI_WriteI2C_Byte(0xf,g_stmRxVidTiming[0x11]);
  HDMI_WriteI2C_Byte(0x10,g_stmRxVidTiming[0x10]);
  HDMI_WriteI2C_Byte(0x15,g_stmRxVidTiming[0xc]);
  HDMI_WriteI2C_Byte(0x17,g_stmRxVidTiming[0xb]);
  HDMI_WriteI2C_Byte(0x18,g_stmRxVidTiming[10]);
  HDMI_WriteI2C_Byte(0x11,g_stmRxVidTiming[9]);
  HDMI_WriteI2C_Byte(0x12,g_stmRxVidTiming[8]);
  HDMI_WriteI2C_Byte(0x13,g_stmRxVidTiming[7]);
  HDMI_WriteI2C_Byte(0x14,g_stmRxVidTiming[6]);
  HDMI_WriteI2C_Byte(0x4c,g_stmRxVidTiming[3]);
  HDMI_WriteI2C_Byte(0x16,g_stmRxVidTiming[2]);
  HDMI_WriteI2C_Byte(0x19,g_stmRxVidTiming[1]);
  HDMI_WriteI2C_Byte(0x1a,g_stmRxVidTiming[0]);
  return;
}


