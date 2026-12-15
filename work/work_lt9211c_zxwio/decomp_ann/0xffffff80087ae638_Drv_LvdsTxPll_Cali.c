/* Drv_LvdsTxPll_Cali @ 0xffffff80087ae638/*Drv_LvdsTxPll_Cali*/ body ffffff80087ae638-ffffff80087ae733 */

uint Drv_LvdsTxPll_Cali(void)

{
  undefined8 uVar1;
  uint uVar2;
  ulong uVar3;
  int iVar4;
  
  WriteI2C_Byte(0x2d,0xff,0x81);
  WriteI2C_Byte(0x2d,0xc,0xfe);
  msleep(1);
  WriteI2C_Byte(0x2d,0xc,0xff);
  iVar4 = 0;
  do {
    WriteI2C_Byte(0x2d,0xff,0x87);
    WriteI2C_Byte(0x2d,0xf,0);
    WriteI2C_Byte(0x2d,0xf,1);
    msleep(0x14);
    if (iVar4 == 2) break;
    iVar4 = iVar4 + 1;
    uVar3 = ReadI2C_Byte(0x2d,0x39);
  } while ((uVar3 & 1) == 0);
  uVar2 = ReadI2C_Byte(0x2d,0x39);
  uVar1 = 0xffffff80099a01a1/*<KERN_3>"Tx Pll Unlocked\n"*/;
  if ((uVar2 & 4) != 0) {
    uVar1 = 0xffffff80099a0192/*<KERN_3>"Tx Pll Lock\n"*/;
  }
  printk(uVar1);
  return uVar2 >> 2 & 1;
}


