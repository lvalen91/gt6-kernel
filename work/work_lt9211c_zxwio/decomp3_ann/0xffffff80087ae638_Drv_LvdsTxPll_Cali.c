/* Drv_LvdsTxPll_Cali @ 0xffffff80087ae638/*Drv_LvdsTxPll_Cali*/ body ffffff80087ae638-ffffff80087ae733 */

byte Drv_LvdsTxPll_Cali(void)

{
  char *fmt;
  byte bVar1;
  int iVar2;
  
  WriteI2C_Byte('-',0xff,0x81);
  WriteI2C_Byte('-','\f',0xfe);
  msleep(1);
  WriteI2C_Byte('-','\f',0xff);
  iVar2 = 0;
  do {
    WriteI2C_Byte('-',0xff,0x87);
    WriteI2C_Byte('-','\x0f','\0');
    WriteI2C_Byte('-','\x0f','\x01');
    msleep(0x14);
    if (iVar2 == 2) break;
    iVar2 = iVar2 + 1;
    bVar1 = ReadI2C_Byte('-','9');
  } while ((bVar1 & 1) == 0);
  bVar1 = ReadI2C_Byte('-','9');
  fmt = (char *)0xffffff80099a01a1/*<KERN_3>"Tx Pll Unlocked\n"*/;
  if ((bVar1 & 4) != 0) {
    fmt = (char *)0xffffff80099a0192/*<KERN_3>"Tx Pll Lock\n"*/;
  }
  printk(fmt);
  return bVar1 >> 2 & 1;
}


