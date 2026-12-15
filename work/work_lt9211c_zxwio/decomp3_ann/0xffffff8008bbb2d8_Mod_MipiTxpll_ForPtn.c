/* Mod_MipiTxpll_ForPtn @ 0xffffff8008bbb2d8/*Mod_MipiTxpll_ForPtn*/ body ffffff8008bbb2d8-ffffff8008bbb583 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

int Mod_MipiTxpll_ForPtn(long param_1)

{
  char *fmt;
  uint uVar1;
  int iVar2;
  ulong uVar3;
  uint uVar4;
  uint uVar5;
  ulong uVar6;
  
  ucTxLaneNum = 2;
  b1MipiClockburst = '\x01';
  printk((char *)0xffffff8009a324ba/*<KERN_3>"ucTxLaneNum : %d, b1MipiClockburst : %s\n"*/,2,0xffffff800991d12e/*"enabled"*/);
  _ulMipiDataRate = 0;
  if (ucTxLaneNum != 0) {
    _ulMipiDataRate = 0x10 / ucTxLaneNum;
  }
  _ulMipiDataRate = *(int *)(param_1 + 0x14) * _ulMipiDataRate;
  if (b1MipiClockburst != '\0') {
    _ulMipiDataRate = _ulMipiDataRate + 120000;
  }
  uVar4 = _ulMipiDataRate;
  if (_ulMipiDataRate < 0x16e361) {
    HDMI_WriteI2C_Byte(0xff,0x82);
    uVar1 = HDMI_ReadI2C_Byte(0x36);
    HDMI_WriteI2C_Byte(0x36,uVar1 & 0xffffffef);
    HDMI_WriteI2C_Byte(0xff,0x82);
    if (uVar4 >> 10 < 0x271) {
      if (uVar4 >> 9 < 0x271) {
        if (uVar4 >> 8 < 0x271) {
          uVar1 = HDMI_ReadI2C_Byte(0x32);
          if (uVar4 >> 7 < 0x271) {
            uVar1 = uVar1 & 0xffffff8f | 0x30;
            uVar5 = 0x10;
          }
          else {
            uVar1 = uVar1 & 0xffffff8f | 0x20;
            uVar5 = 8;
          }
        }
        else {
          uVar1 = HDMI_ReadI2C_Byte(0x32);
          uVar5 = 4;
          uVar1 = uVar1 & 0xffffff8f | 0x10;
        }
      }
      else {
        uVar1 = HDMI_ReadI2C_Byte(0x32);
        uVar5 = 2;
        uVar1 = uVar1 & 0xffffff8f;
      }
      goto LAB_ffffff8008bbb3e8;
    }
  }
  else {
    uVar4 = _ulMipiDataRate >> 1;
    HDMI_WriteI2C_Byte(0xff,0x82);
  }
  uVar1 = HDMI_ReadI2C_Byte(0x32);
  uVar5 = 1;
  uVar1 = uVar1 & 0xffffff8f | 0x40;
LAB_ffffff8008bbb3e8:
  HDMI_WriteI2C_Byte(0x32,uVar1);
  uVar3 = (ulong)(uVar5 * uVar4 >> 3);
  uVar6 = uVar3 / 0xc35;
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x30,2);
  HDMI_WriteI2C_Byte(0x31,0x28);
  uVar1 = HDMI_ReadI2C_Byte(0x32);
  HDMI_WriteI2C_Byte(0x32,uVar1 & 0xfffffff3);
  HDMI_WriteI2C_Byte(0x34,1);
  HDMI_WriteI2C_Byte(0x35,uVar6);
  printk((char *)0xffffff8009a324e5/*<KERN_3>"ulMipiDataRate: %ld, ulMpiTXPhyClk: %ld, ucSericlkDiv: %d, ucPreDiv: %d, ucDivSet: %d\n"*/,(ulong)_ulMipiDataRate,(ulong)uVar4,(ulong)uVar5,1,
         uVar3 / 0xc35 & 0xff);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0xc,0xfe);
  Ocm_Timer0_Delay1ms(5);
  HDMI_WriteI2C_Byte(0xc,0xff);
  do {
    HDMI_WriteI2C_Byte(0xff,0x87);
    HDMI_WriteI2C_Byte(0xf,0);
    HDMI_WriteI2C_Byte(0xf,1);
    Ocm_Timer0_Delay1ms(0x14);
    uVar4 = (int)uVar6 + 1;
    uVar6 = (ulong)uVar4;
    if (2 < (uVar4 & 0xff)) break;
    uVar3 = HDMI_ReadI2C_Byte(0x39);
  } while ((uVar3 & 1) == 0);
  uVar3 = HDMI_ReadI2C_Byte(0x39);
  fmt = (char *)0xffffff8009a32555/*<KERN_3>"LT9211C tx pll unlocked\n"*/;
  if ((uVar3 & 4) != 0) {
    fmt = (char *)0xffffff8009a3253e/*<KERN_3>"LT9211C tx pll lock\n"*/;
  }
  iVar2 = printk(fmt);
  return iVar2;
}


