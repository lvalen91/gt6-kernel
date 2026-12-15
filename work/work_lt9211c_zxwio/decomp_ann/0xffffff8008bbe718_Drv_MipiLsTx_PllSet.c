/* Drv_MipiLsTx_PllSet @ 0xffffff8008bbe718/*Drv_MipiLsTx_PllSet*/ body ffffff8008bbe718-ffffff8008bbe8e7 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void Drv_MipiLsTx_PllSet(void)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  undefined4 uVar5;
  int iVar6;
  
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x21,0x4a);
  HDMI_WriteI2C_Byte(0x30,0);
  uVar3 = Drv_System_FmClk_Get(0x1a);
  _ulMipiLsPixClk = uVar3;
  printk(0xffffff8009a32b84/*<KERN_3>"ulMipiLsPixClk: %ld, ulMipiTXPhyClk: %ld\n"*/,uVar3,uVar3 * 4);
  HDMI_WriteI2C_Byte(0xff,0x82);
  if (_ulMipiLsPixClk >> 6 < 0x271) {
    uVar4 = 1;
    uVar5 = 0x28;
  }
  else if (_ulMipiLsPixClk < 80000) {
    uVar4 = 2;
    uVar5 = 0x29;
  }
  else if (_ulMipiLsPixClk < 160000) {
    uVar4 = 4;
    uVar5 = 0x2a;
  }
  else {
    uVar5 = 0x2b;
    if (319999 < _ulMipiLsPixClk) {
      uVar5 = 0x2f;
    }
    uVar4 = 8;
    if (319999 < _ulMipiLsPixClk) {
      uVar4 = 0x10;
    }
  }
  HDMI_WriteI2C_Byte(0x31,uVar5);
  HDMI_WriteI2C_Byte(0xff,0x82);
  if ((uVar3 & 0x3fffffff) >> 8 < 0x271) {
    if ((uVar3 & 0x3fffffff) >> 7 < 0x271) {
      if ((uVar3 & 0x3fffffff) >> 6 < 0x271) {
        uVar1 = (uVar3 & 0x3fffffff) >> 5;
        uVar5 = 0x22;
        if (uVar1 < 0x271) {
          uVar5 = 0x32;
        }
        iVar6 = 8;
        if (uVar1 < 0x271) {
          iVar6 = 0x10;
        }
      }
      else {
        iVar6 = 4;
        uVar5 = 0x12;
      }
    }
    else {
      uVar5 = 2;
      iVar6 = 2;
    }
  }
  else {
    iVar6 = 1;
    uVar5 = 0x42;
  }
  HDMI_WriteI2C_Byte(0x32,uVar5);
  uVar1 = 0;
  if (uVar4 != 0) {
    uVar1 = _ulMipiLsPixClk / uVar4;
  }
  uVar2 = 0;
  if (uVar1 != 0) {
    uVar2 = (iVar6 * uVar3 * 4) / uVar1;
  }
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(0x34,1);
  HDMI_WriteI2C_Byte(0x35,uVar2);
  printk(0xffffff8009a32bb0/*<KERN_3>"ucPreDiv :0x%02x, ucSericlkDiv :0x%02x, ucDivSet :0x%02x\n"*/,uVar4,iVar6,uVar2 & 0xff);
  return;
}


