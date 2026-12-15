/* Drv_TTlTxPhy_Poweron @ 0xffffff8008bc30f8/*Drv_TTlTxPhy_Poweron*/ body ffffff8008bc30f8-ffffff8008bc317f */

int Drv_TTlTxPhy_Poweron(void)

{
  int iVar1;
  
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0xd,0x7f);
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x6d,0xff);
  HDMI_WriteI2C_Byte(0x65,0x80);
  HDMI_WriteI2C_Byte(99,0x1b);
  HDMI_WriteI2C_Byte(99,0x3b);
  HDMI_WriteI2C_Byte(99,0x3f);
  iVar1 = printk((char *)0xffffff8009a333c3/*<KERN_3>"DDR Half Clock Mode:    Enable\n"*/);
  return iVar1;
}


