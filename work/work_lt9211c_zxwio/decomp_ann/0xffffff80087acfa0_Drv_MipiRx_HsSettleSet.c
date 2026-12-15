/* Drv_MipiRx_HsSettleSet @ 0xffffff80087acfa0/*Drv_MipiRx_HsSettleSet*/ body ffffff80087acfa0-ffffff80087ad027 */

void Drv_MipiRx_HsSettleSet(void)

{
  int iVar1;
  
  if (bRamffffff800a2b0d75 - 0x11 < 0x3f) {
    printk(0xffffff800999ff5a/*<KERN_3>"Set Mipi Rx Settle: 0x%02x\n"*/,bRamffffff800a2b0d75 - 5);
    WriteI2C_Byte(0x2d,0xff,0xd0);
    iVar1 = bRamffffff800a2b0d75 - 10;
  }
  else {
    printk(0xffffff800999ff78/*<KERN_3>"Set Mipi Rx Settle: 0x0e\n"*/);
    WriteI2C_Byte(0x2d,0xff,0xd0);
    iVar1 = 8;
  }
  WriteI2C_Byte(0x2d,2,iVar1);
  return;
}


