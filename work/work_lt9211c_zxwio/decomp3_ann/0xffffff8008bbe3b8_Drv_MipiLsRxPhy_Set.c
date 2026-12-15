/* Drv_MipiLsRxPhy_Set @ 0xffffff8008bbe3b8/*Drv_MipiLsRxPhy_Set*/ body ffffff8008bbe3b8-ffffff8008bbe46f */

void Drv_MipiLsRxPhy_Set(void)

{
  printk((char *)0xffffff8009a32b60/*<KERN_3>"MIPI Repeater level shift Config\n"*/);
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(1,0x11);
  HDMI_WriteI2C_Byte(1,0x99);
  HDMI_WriteI2C_Byte(2,0x51);
  HDMI_WriteI2C_Byte(3,0xcc);
  HDMI_WriteI2C_Byte(5,0x62);
  HDMI_WriteI2C_Byte(7,0x26);
  HDMI_WriteI2C_Byte(9,0x2b);
  HDMI_WriteI2C_Byte(0x13,0xc);
  HDMI_WriteI2C_Byte(0x14,3);
  HDMI_WriteI2C_Byte(0xd,0x12);
  HDMI_WriteI2C_Byte(0xc,0x44);
  HDMI_WriteI2C_Byte(0xf,0x28);
  return;
}


