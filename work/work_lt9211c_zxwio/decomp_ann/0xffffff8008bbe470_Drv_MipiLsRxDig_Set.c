/* Drv_MipiLsRxDig_Set @ 0xffffff8008bbe470/*Drv_MipiLsRxDig_Set*/ body ffffff8008bbe470-ffffff8008bbe55b */

void Drv_MipiLsRxDig_Set(void)

{
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(0xc5,0);
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0x3f,9);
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
  HDMI_WriteI2C_Byte(0x44,0x40);
  HDMI_WriteI2C_Byte(0x49,0x40);
  return;
}


