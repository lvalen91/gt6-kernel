/* Lt9211c_Drv_MipiRx_Phy_PowerOn @ 0xffffff8008bbfed0/*Lt9211c_Drv_MipiRx_Phy_PowerOn*/ body ffffff8008bbfed0-ffffff8008bc001b */

void Lt9211c_Drv_MipiRx_Phy_PowerOn(void)

{
  undefined4 uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0xd0);
  uVar1 = HDMI_ReadI2C_Byte(0);
  HDMI_WriteI2C_Byte(0,uVar1);
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(1,0x11);
  HDMI_WriteI2C_Byte(0x18,0x48);
  HDMI_WriteI2C_Byte(1,0x91);
  HDMI_WriteI2C_Byte(2,0);
  HDMI_WriteI2C_Byte(3,0xee);
  HDMI_WriteI2C_Byte(9,0x21);
  HDMI_WriteI2C_Byte(4,0x44);
  HDMI_WriteI2C_Byte(5,0xc4);
  HDMI_WriteI2C_Byte(6,0x44);
  HDMI_WriteI2C_Byte(0x13,0xc);
  printk((char *)0xffffff80099a009a/*<KERN_3>"MIPI Input PortA\n"*/);
  HDMI_WriteI2C_Byte(0xff,0xd0);
  HDMI_WriteI2C_Byte(1,0);
  HDMI_WriteI2C_Byte(2,0xe);
  HDMI_WriteI2C_Byte(5,0);
  HDMI_WriteI2C_Byte(10,0x59);
  HDMI_WriteI2C_Byte(0xb,0x20);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(9,0xde);
  HDMI_WriteI2C_Byte(9,0xdf);
  return;
}


