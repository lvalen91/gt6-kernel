/* Drv_LvdsTxPll_Config @ 0xffffff80087ae3c0/*Drv_LvdsTxPll_Config*/ body ffffff80087ae3c0-ffffff80087ae637 */

void Drv_LvdsTxPll_Config(void)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  undefined4 uVar5;
  int iVar6;
  float fVar7;
  
  uVar3 = uRamffffff800a2b0d64 * 7;
  WriteI2C_Byte(0x2d,0xff,0x85);
  uVar4 = ReadI2C_Byte(0x2d,0x6f);
  WriteI2C_Byte(0x2d,0x6f,uVar4 | 1);
  WriteI2C_Byte(0x2d,0xff,0x82);
  if (uRamffffff800a2b0d64 >> 6 < 0x271) {
    uVar4 = 1;
    uVar5 = 0x28;
  }
  else if (uRamffffff800a2b0d64 >> 7 < 0x271) {
    uVar4 = 2;
    uVar5 = 0x29;
  }
  else if (uRamffffff800a2b0d64 < 160000) {
    uVar4 = 4;
    uVar5 = 0x2a;
  }
  else {
    uVar5 = 0x2b;
    if (319999 < uRamffffff800a2b0d64) {
      uVar5 = 0x2f;
    }
    uVar4 = 8;
    if (319999 < uRamffffff800a2b0d64) {
      uVar4 = 0x10;
    }
  }
  WriteI2C_Byte(0x2d,0x31,uVar5);
  WriteI2C_Byte(0x2d,0xff,0x82);
  if (uVar3 >> 0xb < 0x271) {
    if (uVar3 >> 10 < 0x271) {
      if (uVar3 >> 9 < 0x271) {
        uVar5 = 0x22;
        if (uVar3 >> 8 < 0x271) {
          uVar5 = 0x32;
        }
        iVar6 = 8;
        if (uVar3 >> 8 < 0x271) {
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
  WriteI2C_Byte(0x2d,0x32,uVar5);
  WriteI2C_Byte(0x2d,0xff,0x82);
  if (uRamffffff800a2b0d64 < 0x249f1) {
    uVar1 = 0;
    if (uRamffffff800a2b0d64 * 7 != 0) {
      uVar1 = (iVar6 * (uVar3 >> 1)) / (uRamffffff800a2b0d64 * 7);
    }
    uVar2 = uVar1 & 0xff;
    fVar7 = (float)uVar2;
    if (uVar2 < 2) {
      uVar5 = 0;
    }
    else if (uVar2 == 2) {
      uVar5 = 1;
    }
    else {
      uVar5 = 2;
      if (1 < (uVar1 - 3 & 0xff)) {
        uVar5 = 3;
      }
    }
  }
  else {
    fVar7 = 3.5;
    uVar5 = 4;
  }
  WriteI2C_Byte(0x2d,0x33,uVar5);
  uVar1 = 0;
  if (uVar4 != 0) {
    uVar1 = uRamffffff800a2b0d64 / uVar4;
  }
  uVar2 = 0;
  if (uVar1 != 0) {
    uVar2 = (iVar6 * (uVar3 >> 1)) / uVar1;
  }
  WriteI2C_Byte(0x2d,0x34,1);
  WriteI2C_Byte(0x2d,0x35,uVar2);
  printk((double)fVar7,0xffffff80099a013b/*<KERN_3>"ulPclk_Khz: %ld, ucPreDiv: %bd, ucSericlkDiv: %bd, ucPixClkDiv: %.1f, ucDivSet: %bd\n"*/,uRamffffff800a2b0d64,uVar4,iVar6,uVar2 & 0xff);
  return;
}


