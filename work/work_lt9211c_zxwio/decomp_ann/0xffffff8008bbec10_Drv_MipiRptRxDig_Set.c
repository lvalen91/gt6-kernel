/* Drv_MipiRptRxDig_Set @ 0xffffff8008bbec10/*Drv_MipiRptRxDig_Set*/ body ffffff8008bbec10-ffffff8008bbed77 */

void Drv_MipiRptRxDig_Set(void)

{
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0xc5,0);
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x56,0xaf);
  HDMI_WriteI2C_Byte(0x57,0xaf);
  HDMI_WriteI2C_Byte(0x59,0xaf);
  HDMI_WriteI2C_Byte(0x5a,0xaf);
  HDMI_WriteI2C_Byte(0x5b,0xaf);
  HDMI_WriteI2C_Byte(0x5c,0xaf);
  HDMI_WriteI2C_Byte(0x5e,0xaf);
  HDMI_WriteI2C_Byte(0x5f,0xaf);
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0x3f,9);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0xd,0x6f);
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0x56,0x40);
  HDMI_WriteI2C_Byte(0x40,4);
  HDMI_WriteI2C_Byte(0x41,3);
  HDMI_WriteI2C_Byte(0x42,2);
  HDMI_WriteI2C_Byte(0x43,1);
  HDMI_WriteI2C_Byte(0x44,0);
  HDMI_WriteI2C_Byte(0x45,4);
  HDMI_WriteI2C_Byte(0x46,3);
  HDMI_WriteI2C_Byte(0x47,2);
  HDMI_WriteI2C_Byte(0x48,1);
  HDMI_WriteI2C_Byte(0x49,0x40);
  return;
}


