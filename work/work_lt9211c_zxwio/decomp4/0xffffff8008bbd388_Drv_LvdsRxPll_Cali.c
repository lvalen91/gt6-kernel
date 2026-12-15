/* Drv_LvdsRxPll_Cali @ 0xffffff8008bbd388 body ffffff8008bbd388-ffffff8008bbd71b */

undefined8 Drv_LvdsRxPll_Cali(void)

{
  int iVar1;
  byte bVar2;
  uint uVar3;
  uint uVar4;
  uint uVar5;
  undefined8 uVar6;
  undefined8 uVar7;
  
  bVar2 = g_mstLt9211cVideoTiming[0x2f];
  HDMI_WriteI2C_Byte(0xff,0x82);
  if (bVar2 == 0) {
    HDMI_WriteI2C_Byte(0x1e,0x47);
    HDMI_WriteI2C_Byte(0x20,0x32);
    uVar6 = 0x21;
    uVar7 = 100;
  }
  else {
    HDMI_WriteI2C_Byte(0x1e,0x46);
    HDMI_WriteI2C_Byte(0x20,3);
    HDMI_WriteI2C_Byte(0x21,100);
    uVar6 = 0x22;
    uVar7 = 0x70;
  }
  HDMI_WriteI2C_Byte(uVar6,uVar7);
  HDMI_WriteI2C_Byte(0x1d,0x2c);
  HDMI_WriteI2C_Byte(0xff,0x87);
  uVar3 = HDMI_ReadI2C_Byte(0x40);
  if ((~uVar3 & 6) == 0) {
LAB_ffffff8008bbd474:
    printk((char *)0xffffff8009a32a4f);
  }
  else {
    HDMI_WriteI2C_Byte(0xff,0x87);
    uVar3 = HDMI_ReadI2C_Byte(0x40);
    if ((~uVar3 & 6) == 0) goto LAB_ffffff8008bbd474;
    HDMI_WriteI2C_Byte(0xff,0x87);
    uVar3 = HDMI_ReadI2C_Byte(0x40);
    if ((~uVar3 & 6) == 0) goto LAB_ffffff8008bbd474;
  }
  HDMI_WriteI2C_Byte(0xff,0x87);
  HDMI_WriteI2C_Byte(0x22,0xf1);
  Ocm_Timer0_Delay1ms(5);
  uVar3 = HDMI_ReadI2C_Byte(0x3d);
  uVar4 = HDMI_ReadI2C_Byte(0x3e);
  uVar5 = HDMI_ReadI2C_Byte(0x3f);
  uVar3 = (uVar4 & 0xff) << 8 | (uVar3 & 0xf) << 0x10 | uVar5 & 0xff;
  uVar4 = HDMI_ReadI2C_Byte(0x22);
  HDMI_WriteI2C_Byte(0x22,uVar4 & 0x7f);
  printk((char *)0xffffff8009a32a6a,(ulong)uVar3);
  HDMI_WriteI2C_Byte(0xff,0x82);
  uVar6 = 0x44;
  if ((g_mstLt9211cVideoTiming[0x2b] != 0 || g_mstLt9211cVideoTiming[0x26] == 2) &&
     (g_mstLt9211cVideoTiming[0x2b] != 1 || g_mstLt9211cVideoTiming[0x26] != 0)) {
    iVar1 = uVar3 * 7;
    if (iVar1 - 0x7a13U < 0x16e36) {
      uVar6 = 0x67;
      uVar7 = 0x27;
    }
    else if (iVar1 - 0x1e849U < 0x1e848) {
      uVar6 = 0x66;
      uVar7 = 0x17;
    }
    else if (iVar1 - 0x3d091U < 250000) {
      uVar6 = 0x65;
      uVar7 = 7;
    }
    else {
      if (999999 < iVar1 - 0x7a121U) goto LAB_ffffff8008bbd5f0;
      uVar6 = 100;
      uVar7 = 0x47;
    }
    HDMI_WriteI2C_Byte(0x1e,uVar7);
  }
  HDMI_WriteI2C_Byte(0x21,uVar6);
LAB_ffffff8008bbd5f0:
  if (g_mstLt9211cVideoTiming[0x2f] == 1) {
    uVar3 = HDMI_ReadI2C_Byte(0x1e);
    HDMI_WriteI2C_Byte(0x1e,uVar3 & 0xfffffffe);
  }
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(3,0x7f);
  Ocm_Timer0_Delay1ms(1);
  HDMI_WriteI2C_Byte(3,0xff);
  Ocm_Timer0_Delay1ms(10);
  HDMI_WriteI2C_Byte(0xff,0x87);
  uVar3 = HDMI_ReadI2C_Byte(0x31);
  if ((uVar3 >> 2 & 1) == 0) {
    HDMI_WriteI2C_Byte(0xff,0x81);
    HDMI_WriteI2C_Byte(3,0x7f);
    Ocm_Timer0_Delay1ms(1);
    HDMI_WriteI2C_Byte(3,0xff);
    Ocm_Timer0_Delay1ms(10);
    HDMI_WriteI2C_Byte(0xff,0x87);
    uVar3 = HDMI_ReadI2C_Byte(0x31);
    if ((uVar3 >> 2 & 1) == 0) {
      HDMI_WriteI2C_Byte(0xff,0x81);
      HDMI_WriteI2C_Byte(3,0x7f);
      Ocm_Timer0_Delay1ms(1);
      HDMI_WriteI2C_Byte(3,0xff);
      Ocm_Timer0_Delay1ms(10);
      HDMI_WriteI2C_Byte(0xff,0x87);
      uVar3 = HDMI_ReadI2C_Byte(0x31);
      if ((uVar3 >> 2 & 1) == 0) {
        return 0;
      }
    }
  }
  printk((char *)0xffffff8009a32a87);
  return 1;
}


