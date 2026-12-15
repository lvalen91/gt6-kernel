/* Drv_MipiLsTx_PllSet @ 0xffffff8008bbe718/*Drv_MipiLsTx_PllSet*/ body ffffff8008bbe718-ffffff8008bbe8e7 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

int Drv_MipiLsTx_PllSet(void)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  int iVar4;
  uint uVar5;
  undefined4 uVar6;
  uint uVar7;
  
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x21,0x4a);
  HDMI_WriteI2C_Byte(0x30,0);
  uVar3 = Drv_System_FmClk_Get(0x1a);
  _ulMipiLsPixClk = uVar3;
  printk((char *)0xffffff8009a32b84/*<KERN_3>"ulMipiLsPixClk: %ld, ulMipiTXPhyClk: %ld\n"*/,(ulong)uVar3,(ulong)(uVar3 * 4));
  HDMI_WriteI2C_Byte(0xff,0x82);
  if (_ulMipiLsPixClk >> 6 < 0x271) {
    uVar5 = 1;
    uVar6 = 0x28;
  }
  else if (_ulMipiLsPixClk < 80000) {
    uVar5 = 2;
    uVar6 = 0x29;
  }
  else if (_ulMipiLsPixClk < 160000) {
    uVar5 = 4;
    uVar6 = 0x2a;
  }
  else {
    uVar6 = 0x2b;
    if (319999 < _ulMipiLsPixClk) {
      uVar6 = 0x2f;
    }
    uVar5 = 8;
    if (319999 < _ulMipiLsPixClk) {
      uVar5 = 0x10;
    }
  }
  HDMI_WriteI2C_Byte(0x31,uVar6);
  HDMI_WriteI2C_Byte(0xff,0x82);
  if ((uVar3 & 0x3fffffff) >> 8 < 0x271) {
    if ((uVar3 & 0x3fffffff) >> 7 < 0x271) {
      if ((uVar3 & 0x3fffffff) >> 6 < 0x271) {
        uVar1 = (uVar3 & 0x3fffffff) >> 5;
        uVar6 = 0x22;
        if (uVar1 < 0x271) {
          uVar6 = 0x32;
        }
        uVar7 = 8;
        if (uVar1 < 0x271) {
          uVar7 = 0x10;
        }
      }
      else {
        uVar7 = 4;
        uVar6 = 0x12;
      }
    }
    else {
      uVar6 = 2;
      uVar7 = 2;
    }
  }
  else {
    uVar7 = 1;
    uVar6 = 0x42;
  }
  HDMI_WriteI2C_Byte(0x32,uVar6);
  uVar1 = 0;
  if (uVar5 != 0) {
    uVar1 = _ulMipiLsPixClk / uVar5;
  }
  uVar2 = 0;
  if (uVar1 != 0) {
    uVar2 = (uVar7 * uVar3 * 4) / uVar1;
  }
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x34,1);
  HDMI_WriteI2C_Byte(0x35,uVar2);
  iVar4 = printk((char *)0xffffff8009a32bb0/*<KERN_3>"ucPreDiv :0x%02x, ucSericlkDiv :0x%02x, ucDivSet :0x%02x\n"*/,(ulong)uVar5,(ulong)uVar7,(ulong)(uVar2 & 0xff));
  return iVar4;
}


