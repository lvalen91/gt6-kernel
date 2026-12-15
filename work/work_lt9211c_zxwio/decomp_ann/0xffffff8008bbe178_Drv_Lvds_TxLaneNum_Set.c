/* Drv_Lvds_TxLaneNum_Set @ 0xffffff8008bbe178/*Drv_Lvds_TxLaneNum_Set*/ body ffffff8008bbe178-ffffff8008bbe23b */

void Drv_Lvds_TxLaneNum_Set(void)

{
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0x4a,1);
  HDMI_WriteI2C_Byte(0x4b,0);
  HDMI_WriteI2C_Byte(0x4c,0x10);
  HDMI_WriteI2C_Byte(0x4d,0x20);
  HDMI_WriteI2C_Byte(0x4e,0x50);
  HDMI_WriteI2C_Byte(0x4f,0x30);
  HDMI_WriteI2C_Byte(0x50,0x44);
  HDMI_WriteI2C_Byte(0x51,0);
  HDMI_WriteI2C_Byte(0x52,0x10);
  HDMI_WriteI2C_Byte(0x53,0x20);
  HDMI_WriteI2C_Byte(0x54,0x50);
  HDMI_WriteI2C_Byte(0x55,0x30);
  HDMI_WriteI2C_Byte(0x56,0x24);
  return;
}


