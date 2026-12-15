/* Drv_Lvds_TxPll_Config @ 0xffffff8008bbdd50/*Drv_Lvds_TxPll_Config*/ body ffffff8008bbdd50-ffffff8008bbdf87 */

void Drv_Lvds_TxPll_Config(void)

{
  uint uVar1;
  uint uVar2;
  int iVar3;
  undefined4 uVar4;
  float fVar5;
  
  uVar1 = uRamffffff800a2df7e0 * 7;
  HDMI_WriteI2C_Byte(0xff,0x85);
  uVar2 = HDMI_ReadI2C_Byte(0x6f);
  HDMI_WriteI2C_Byte(0x6f,uVar2 | 1);
  HDMI_WriteI2C_Byte(0xff,0x82);
  if (uRamffffff800a2df7e0 >> 6 < 0x271) {
    iVar3 = 1;
    uVar4 = 0x28;
  }
  else if (uRamffffff800a2df7e0 >> 7 < 0x271) {
    iVar3 = 2;
    uVar4 = 0x29;
  }
  else if (uRamffffff800a2df7e0 < 160000) {
    iVar3 = 4;
    uVar4 = 0x2a;
  }
  else {
    uVar4 = 0x2b;
    if (319999 < uRamffffff800a2df7e0) {
      uVar4 = 0x2f;
    }
    iVar3 = 8;
    if (319999 < uRamffffff800a2df7e0) {
      iVar3 = 0x10;
    }
  }
  HDMI_WriteI2C_Byte(0x31,uVar4);
  HDMI_WriteI2C_Byte(0xff,0x82);
  if (uVar1 >> 0xb < 0x271) {
    if (uVar1 >> 10 < 0x271) {
      if (uVar1 >> 9 < 0x271) {
        uVar4 = 0x22;
        if (uVar1 >> 8 < 0x271) {
          uVar4 = 0x32;
        }
        uVar2 = 8;
        if (uVar1 >> 8 < 0x271) {
          uVar2 = 0x10;
        }
      }
      else {
        uVar2 = 4;
        uVar4 = 0x12;
      }
    }
    else {
      uVar4 = 2;
      uVar2 = 2;
    }
  }
  else {
    uVar2 = 1;
    uVar4 = 0x42;
  }
  HDMI_WriteI2C_Byte(0x32,uVar4);
  HDMI_WriteI2C_Byte(0xff,0x82);
  if (uRamffffff800a2df7e0 < 0x249f1) {
    uVar1 = uVar2 >> 1;
    fVar5 = (float)uVar1;
    if (uVar1 < 2) {
      uVar4 = 0;
    }
    else if (uVar1 == 2) {
      uVar4 = 1;
    }
    else {
      uVar4 = 2;
      if (1 < (uVar1 - 3 & 0xff)) {
        uVar4 = 3;
      }
    }
  }
  else {
    fVar5 = 3.5;
    uVar4 = 4;
  }
  HDMI_WriteI2C_Byte(0x33,uVar4);
  uVar1 = iVar3 * uVar2 * 7;
  HDMI_WriteI2C_Byte(0x34,1);
  HDMI_WriteI2C_Byte(0x35,uVar1 >> 1);
  printk((double)fVar5,0xffffff8009a32aab/*<KERN_3>"ulPclk_Khz: %ld, ucPreDiv: %d, ucSericlkDiv: %d, ucPixClkDiv: %.1f, ucDivSet: %d\n"*/,uRamffffff800a2df7e0,iVar3,uVar2,uVar1 >> 1 & 0xff);
  printk(0xffffff8009a32aff/*<KERN_3>"temp is: 0x%02x\n"*/,2);
  return;
}


