/* Drv_MipiRx_DesscPll_Set @ 0xffffff80087acb30/*Drv_MipiRx_DesscPll_Set*/ body ffffff80087acb30-ffffff80087acc9b */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void Drv_MipiRx_DesscPll_Set(void)

{
  uint uVar1;
  undefined4 uVar2;
  int iVar3;
  
  WriteI2C_Byte(0x2d,0xff,0x82);
  WriteI2C_Byte(0x2d,0x26,0x20);
  WriteI2C_Byte(0x2d,0x27,0x40);
  printk(0xffffff800999ff11/*<KERN_3>"Mipi Rx PixClk: %ld\n"*/,uRamffffff800a2b0d64);
  if (uRamffffff800a2b0d64 >> 7 < 0x55f) {
    if (uRamffffff800a2b0d64 >> 6 < 0x55f) {
      uVar2 = 6;
      if (uRamffffff800a2b0d64 >> 5 < 0x55f) {
        uVar2 = 7;
      }
      iVar3 = 8;
      if (uRamffffff800a2b0d64 >> 5 < 0x55f) {
        iVar3 = 0x10;
      }
    }
    else {
      iVar3 = 4;
      uVar2 = 5;
    }
  }
  else {
    iVar3 = 2;
    uVar2 = 4;
  }
  WriteI2C_Byte(0x2d,0x2f,uVar2);
  uVar1 = uRamffffff800a2b0d64 * iVar3;
  cRamffffff800a2b0d4d = (char)((uVar1 >> 3) / 0xc35);
  cRamffffff800a2b0d4c = cRamffffff800a2b0d4d + '\x01';
  cRamffffff800a2b0d4d = cRamffffff800a2b0d4d + -1;
  iRamffffff800a2b0d48 = (uVar1 / 0x19 + (uVar1 / 25000) * -1000) * 0x4000;
  _g_stPcrPara = (uVar1 >> 3) / 0xc35;
  DRV_DesscPll_SdmCal();
  WriteI2C_Byte(0x2d,0xff,0x81);
  WriteI2C_Byte(0x2d,3,0xfe);
  msleep(1);
  WriteI2C_Byte(0x2d,3,0xff);
  return;
}


