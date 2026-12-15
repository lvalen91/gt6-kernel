/* Drv_MipiRx_HsSettleSet @ 0xffffff80087acfa0 body ffffff80087acfa0-ffffff80087ad027 */

void Drv_MipiRx_HsSettleSet(void)

{
  int iVar1;
  
  if (bRamffffff800a2b0d75 - 0x11 < 0x3f) {
    printk(0xffffff800999ff5a,bRamffffff800a2b0d75 - 5);
    WriteI2C_Byte(0x2d,0xff,0xd0);
    iVar1 = bRamffffff800a2b0d75 - 10;
  }
  else {
    printk(0xffffff800999ff78);
    WriteI2C_Byte(0x2d,0xff,0xd0);
    iVar1 = 8;
  }
  WriteI2C_Byte(0x2d,2,iVar1);
  return;
}


