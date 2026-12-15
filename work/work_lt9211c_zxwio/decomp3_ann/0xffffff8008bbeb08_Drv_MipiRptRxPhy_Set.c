/* Drv_MipiRptRxPhy_Set @ 0xffffff8008bbeb08/*Drv_MipiRptRxPhy_Set*/ body ffffff8008bbeb08-ffffff8008bbec0f */

void Drv_MipiRptRxPhy_Set(void)

{
  printk((char *)0xffffff8009a32c53/*<KERN_3>"MIPI Repeater Config\n"*/);
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(1,0x11);
  HDMI_WriteI2C_Byte(1,0x91);
  HDMI_WriteI2C_Byte(2,0x11);
  HDMI_WriteI2C_Byte(3,0xcc);
  HDMI_WriteI2C_Byte(5,0x62);
  HDMI_WriteI2C_Byte(9,0x23);
  HDMI_WriteI2C_Byte(0x13,0xc);
  HDMI_WriteI2C_Byte(0x13,0);
  HDMI_WriteI2C_Byte(0xd,0x12);
  HDMI_WriteI2C_Byte(0xc,0x44);
  HDMI_WriteI2C_Byte(0xf,0x28);
  HDMI_WriteI2C_Byte(0xff,0x86);
  HDMI_WriteI2C_Byte(199,5);
  HDMI_WriteI2C_Byte(200,2);
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x53,0xee);
  return;
}


