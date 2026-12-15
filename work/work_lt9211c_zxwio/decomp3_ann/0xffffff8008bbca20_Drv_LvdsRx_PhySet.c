/* Drv_LvdsRx_PhySet @ 0xffffff8008bbca20/*Drv_LvdsRx_PhySet*/ body ffffff8008bbca20-ffffff8008bbcc23 */

void Drv_LvdsRx_PhySet(void)

{
  uint uVar1;
  char *fmt;
  
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(1,0);
  Ocm_Timer0_Delay1ms(10);
  if (cRamffffff800a2df852 == '\0' && cRamffffff800a2df850 == '\0') {
    HDMI_WriteI2C_Byte(1,0xc4);
    HDMI_WriteI2C_Byte(2,0x22);
    HDMI_WriteI2C_Byte(3,0xcc);
    HDMI_WriteI2C_Byte(7,0x2a);
    HDMI_WriteI2C_Byte(9,0x23);
    HDMI_WriteI2C_Byte(0xe,0x22);
    fmt = (char *)0xffffff8009a328bb/*<KERN_3>"LVDS Input PortA\n"*/;
  }
  else if ((cRamffffff800a2df850 == '\x01') && (cRamffffff800a2df852 == '\0')) {
    HDMI_WriteI2C_Byte(1,0xec);
    HDMI_WriteI2C_Byte(2,0x62);
    HDMI_WriteI2C_Byte(3,0xcc);
    HDMI_WriteI2C_Byte(7,0x2a);
    HDMI_WriteI2C_Byte(9,0x2b);
    HDMI_WriteI2C_Byte(0xe,0x22);
    fmt = (char *)0xffffff8009a328cf/*<KERN_3>"LVDS Input PortB\n"*/;
  }
  else {
    HDMI_WriteI2C_Byte(1,0xcc);
    HDMI_WriteI2C_Byte(2,0x22);
    HDMI_WriteI2C_Byte(3,0xcc);
    HDMI_WriteI2C_Byte(7,0x2a);
    HDMI_WriteI2C_Byte(9,0x23);
    HDMI_WriteI2C_Byte(0xe,0x22);
    HDMI_WriteI2C_Byte(0x1a,0x15);
    fmt = (char *)0xffffff8009a328e3/*<KERN_3>"LVDS Input PortA&B\n"*/;
  }
  printk(fmt);
  if (cRamffffff800a2df852 == '\x01') {
    HDMI_WriteI2C_Byte(2,0x24);
    uVar1 = HDMI_ReadI2C_Byte(7);
    HDMI_WriteI2C_Byte(7,uVar1 & 0xfffffff7);
    uVar1 = HDMI_ReadI2C_Byte(9);
    HDMI_WriteI2C_Byte(9,uVar1 | 4);
    HDMI_WriteI2C_Byte(0x14,0x30);
    HDMI_WriteI2C_Byte(0x15,0xc);
    HDMI_WriteI2C_Byte(0x1a,0x45);
  }
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(8,0x7d);
  HDMI_WriteI2C_Byte(8,0x7f);
  return;
}


