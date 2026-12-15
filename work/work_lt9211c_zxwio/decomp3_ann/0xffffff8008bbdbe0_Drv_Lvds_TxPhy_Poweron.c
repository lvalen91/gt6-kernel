/* Drv_Lvds_TxPhy_Poweron @ 0xffffff8008bbdbe0/*Drv_Lvds_TxPhy_Poweron*/ body ffffff8008bbdbe0-ffffff8008bbdd27 */

void Drv_Lvds_TxPhy_Poweron(void)

{
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x36,1);
  HDMI_WriteI2C_Byte(0x37,0x40);
  printk((char *)0xffffff8009a32a96/*<KERN_3>"LVDS Output PortA\n"*/);
  HDMI_WriteI2C_Byte(0x36,3);
  HDMI_WriteI2C_Byte(0x38,0x14);
  HDMI_WriteI2C_Byte(0x39,0x31);
  HDMI_WriteI2C_Byte(0x3a,200);
  HDMI_WriteI2C_Byte(0x3b,0);
  HDMI_WriteI2C_Byte(0x3c,0xf);
  HDMI_WriteI2C_Byte(0x46,0x40);
  HDMI_WriteI2C_Byte(0x47,0x40);
  HDMI_WriteI2C_Byte(0x48,0x40);
  HDMI_WriteI2C_Byte(0x49,0x40);
  HDMI_WriteI2C_Byte(0x4a,0x40);
  HDMI_WriteI2C_Byte(0x4b,0x40);
  HDMI_WriteI2C_Byte(0x4c,0x40);
  HDMI_WriteI2C_Byte(0x4d,0x40);
  HDMI_WriteI2C_Byte(0x4e,0x40);
  HDMI_WriteI2C_Byte(0x4f,0x40);
  HDMI_WriteI2C_Byte(0x50,0x40);
  HDMI_WriteI2C_Byte(0x51,0x40);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(3,0xbf);
  HDMI_WriteI2C_Byte(3,0xff);
  return;
}


