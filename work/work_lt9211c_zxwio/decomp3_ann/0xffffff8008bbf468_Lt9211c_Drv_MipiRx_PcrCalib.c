/* Lt9211c_Drv_MipiRx_PcrCalib @ 0xffffff8008bbf468/*Lt9211c_Drv_MipiRx_PcrCalib*/ body ffffff8008bbf468-ffffff8008bbf66f */

bool Lt9211c_Drv_MipiRx_PcrCalib(void)

{
  bool bVar1;
  uint uVar2;
  int iVar3;
  
  HDMI_WriteI2C_Byte(0xff,0xd0);
  uVar2 = HDMI_ReadI2C_Byte(10);
  HDMI_WriteI2C_Byte(10,uVar2 & 0xf);
  HDMI_WriteI2C_Byte(0x1e,0x51);
  HDMI_WriteI2C_Byte(0x23,0x80);
  HDMI_WriteI2C_Byte(0x24,0x70);
  HDMI_WriteI2C_Byte(0x25,0x80);
  HDMI_WriteI2C_Byte(0x2a,0x10);
  HDMI_WriteI2C_Byte(0x21,0x4f);
  HDMI_WriteI2C_Byte(0x22,0xf0);
  HDMI_WriteI2C_Byte(0x38,4);
  HDMI_WriteI2C_Byte(0x39,8);
  HDMI_WriteI2C_Byte(0x3a,0x10);
  HDMI_WriteI2C_Byte(0x3b,0x20);
  HDMI_WriteI2C_Byte(0x3f,4);
  HDMI_WriteI2C_Byte(0x40,8);
  HDMI_WriteI2C_Byte(0x41,0x10);
  HDMI_WriteI2C_Byte(0x42,0x20);
  HDMI_WriteI2C_Byte(0x2b,0xa0);
  HDMI_WriteI2C_Byte(0xc,0x60);
  HDMI_WriteI2C_Byte(0x1b,0);
  HDMI_WriteI2C_Byte(0x1c,0x60);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(9,0xdb);
  HDMI_WriteI2C_Byte(9,0xdf);
  HDMI_WriteI2C_Byte(0xff,0xd0);
  HDMI_WriteI2C_Byte(8,0x80);
  HDMI_WriteI2C_Byte(8,0);
  Ocm_Timer0_Delay1ms(10);
  iVar3 = 0;
  do {
    Ocm_Timer0_Delay1ms(100);
    uVar2 = HDMI_ReadI2C_Byte(0x94);
    printk((char *)0xffffff800999ff28/*<KERN_3>"PCR unstable M = 0x%02x\n"*/,(ulong)(uVar2 & 0x7f));
    if (iVar3 == 9) break;
    iVar3 = iVar3 + 1;
    uVar2 = HDMI_ReadI2C_Byte(0x87);
  } while ((~uVar2 & 0x18) != 0);
  uVar2 = HDMI_ReadI2C_Byte(0x87);
  bVar1 = (~uVar2 & 0x18) != 0;
  if (bVar1) {
    printk((char *)0xffffff8009a32c83/*<KERN_3>"LT9211C pcr unstable\n"*/);
  }
  return !bVar1;
}


