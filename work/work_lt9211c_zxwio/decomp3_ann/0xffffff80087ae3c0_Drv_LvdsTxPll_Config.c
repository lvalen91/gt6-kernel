/* Drv_LvdsTxPll_Config @ 0xffffff80087ae3c0/*Drv_LvdsTxPll_Config*/ body ffffff80087ae3c0-ffffff80087ae637 */

int Drv_LvdsTxPll_Config(void)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  byte bVar4;
  int iVar5;
  uchar uVar6;
  uint uVar7;
  uint uVar8;
  float fVar9;
  
  uVar3 = uRamffffff800a2b0d64 * 7;
  WriteI2C_Byte('-',0xff,0x85);
  bVar4 = ReadI2C_Byte('-','o');
  WriteI2C_Byte('-','o',bVar4 | 1);
  WriteI2C_Byte('-',0xff,0x82);
  if (uRamffffff800a2b0d64 >> 6 < 0x271) {
    uVar7 = 1;
    uVar6 = '(';
  }
  else if (uRamffffff800a2b0d64 >> 7 < 0x271) {
    uVar7 = 2;
    uVar6 = ')';
  }
  else if (uRamffffff800a2b0d64 < 160000) {
    uVar7 = 4;
    uVar6 = '*';
  }
  else {
    uVar6 = '+';
    if (319999 < uRamffffff800a2b0d64) {
      uVar6 = '/';
    }
    uVar7 = 8;
    if (319999 < uRamffffff800a2b0d64) {
      uVar7 = 0x10;
    }
  }
  WriteI2C_Byte('-','1',uVar6);
  WriteI2C_Byte('-',0xff,0x82);
  if (uVar3 >> 0xb < 0x271) {
    if (uVar3 >> 10 < 0x271) {
      if (uVar3 >> 9 < 0x271) {
        uVar6 = '\"';
        if (uVar3 >> 8 < 0x271) {
          uVar6 = '2';
        }
        uVar8 = 8;
        if (uVar3 >> 8 < 0x271) {
          uVar8 = 0x10;
        }
      }
      else {
        uVar8 = 4;
        uVar6 = '\x12';
      }
    }
    else {
      uVar6 = '\x02';
      uVar8 = 2;
    }
  }
  else {
    uVar8 = 1;
    uVar6 = 'B';
  }
  WriteI2C_Byte('-','2',uVar6);
  WriteI2C_Byte('-',0xff,0x82);
  if (uRamffffff800a2b0d64 < 0x249f1) {
    uVar1 = 0;
    if (uRamffffff800a2b0d64 * 7 != 0) {
      uVar1 = (uVar8 * (uVar3 >> 1)) / (uRamffffff800a2b0d64 * 7);
    }
    uVar2 = uVar1 & 0xff;
    fVar9 = (float)uVar2;
    if (uVar2 < 2) {
      uVar6 = '\0';
    }
    else if (uVar2 == 2) {
      uVar6 = '\x01';
    }
    else {
      uVar6 = '\x02';
      if (1 < (uVar1 - 3 & 0xff)) {
        uVar6 = '\x03';
      }
    }
  }
  else {
    fVar9 = 3.5;
    uVar6 = '\x04';
  }
  WriteI2C_Byte('-','3',uVar6);
  uVar1 = 0;
  if (uVar7 != 0) {
    uVar1 = uRamffffff800a2b0d64 / uVar7;
  }
  uVar2 = 0;
  if (uVar1 != 0) {
    uVar2 = (uVar8 * (uVar3 >> 1)) / uVar1;
  }
  WriteI2C_Byte('-','4','\x01');
  WriteI2C_Byte('-','5',(uchar)uVar2);
  iVar5 = printk((char *)0xffffff80099a013b/*<KERN_3>"ulPclk_Khz: %ld, ucPreDiv: %bd, ucSericlkDiv: %bd, ucPixClkDiv: %.1f, ucDivSet: %bd\n"*/,(double)fVar9,(ulong)uRamffffff800a2b0d64,(ulong)uVar7,
                 (ulong)uVar8,(ulong)(uVar2 & 0xff));
  return iVar5;
}


