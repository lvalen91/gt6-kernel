/* Drv_MipiRptTx_PllSet @ 0xffffff8008bbee58/*Drv_MipiRptTx_PllSet*/ body ffffff8008bbee58-ffffff8008bbeebf */

undefined8 Drv_MipiRptTx_PllSet(void)

{
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x21,0x4a);
  HDMI_WriteI2C_Byte(0x30,0);
  HDMI_WriteI2C_Byte(0x31,0x69);
  HDMI_WriteI2C_Byte(0x32,0x12);
  HDMI_WriteI2C_Byte(0x34,1);
  HDMI_WriteI2C_Byte(0x35,0x20);
  return 1;
}


