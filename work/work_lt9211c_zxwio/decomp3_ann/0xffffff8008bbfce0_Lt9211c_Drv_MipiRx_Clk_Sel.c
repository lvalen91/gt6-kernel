/* Lt9211c_Drv_MipiRx_Clk_Sel @ 0xffffff8008bbfce0/*Lt9211c_Drv_MipiRx_Clk_Sel*/ body ffffff8008bbfce0-ffffff8008bbfd4f */

void Lt9211c_Drv_MipiRx_Clk_Sel(void)

{
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0xe9,0x88);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0x80,0x51);
  HDMI_WriteI2C_Byte(0x81,0x10);
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0x32,3);
  return;
}


