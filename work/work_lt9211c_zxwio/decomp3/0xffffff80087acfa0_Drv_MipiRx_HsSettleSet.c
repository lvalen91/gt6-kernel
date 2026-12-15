/* Drv_MipiRx_HsSettleSet @ 0xffffff80087acfa0 body ffffff80087acfa0-ffffff80087ad027 */

int Drv_MipiRx_HsSettleSet(void)

{
  int iVar1;
  uchar val;
  
  if (bRamffffff800a2b0d75 - 0x11 < 0x3f) {
    printk((char *)0xffffff800999ff5a,(ulong)(bRamffffff800a2b0d75 - 5));
    WriteI2C_Byte('-',0xff,0xd0);
    val = bRamffffff800a2b0d75 - 10;
  }
  else {
    printk((char *)0xffffff800999ff78);
    WriteI2C_Byte('-',0xff,0xd0);
    val = '\b';
  }
  iVar1 = WriteI2C_Byte('-','\x02',val);
  return iVar1;
}


