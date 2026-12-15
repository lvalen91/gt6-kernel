/* Drv_MipiRptTxPhy_Set @ 0xffffff8008bbed78/*Drv_MipiRptTxPhy_Set*/ body ffffff8008bbed78-ffffff8008bbee53 */

void Drv_MipiRptTxPhy_Set(void)

{
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x56,0);
  HDMI_WriteI2C_Byte(0x57,0);
  HDMI_WriteI2C_Byte(0x59,0);
  HDMI_WriteI2C_Byte(0x5a,0);
  HDMI_WriteI2C_Byte(0x5b,0);
  HDMI_WriteI2C_Byte(0x5c,0);
  HDMI_WriteI2C_Byte(0x5e,0);
  HDMI_WriteI2C_Byte(0x5f,0);
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x36,0xd5);
  HDMI_WriteI2C_Byte(0x37,0x33);
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x3a,0xca);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0xd,0x7f);
  return;
}


