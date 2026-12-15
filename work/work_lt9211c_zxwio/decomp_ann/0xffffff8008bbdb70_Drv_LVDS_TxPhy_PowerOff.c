/* Drv_LVDS_TxPhy_PowerOff @ 0xffffff8008bbdb70/*Drv_LVDS_TxPhy_PowerOff*/ body ffffff8008bbdb70-ffffff8008bbdbdf */

void Drv_LVDS_TxPhy_PowerOff(void)

{
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x36,0);
  HDMI_WriteI2C_Byte(0x37,0);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(8,0x6f);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(3,0xbf);
  return;
}


