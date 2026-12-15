/* Drv_MipiRx_SotGet @ 0xffffff80087ad028/*Drv_MipiRx_SotGet*/ body ffffff80087ad028-ffffff80087ad113 */

int Drv_MipiRx_SotGet(void)

{
  int iVar1;
  
  WriteI2C_Byte('-',0xff,0xd0);
  bRamffffff800a2b0d75 = ReadI2C_Byte('-',0x88);
  bRamffffff800a2b0d79 = ReadI2C_Byte('-',0x89);
  bRamffffff800a2b0d76 = ReadI2C_Byte('-',0x8a);
  bRamffffff800a2b0d7a = ReadI2C_Byte('-',0x8b);
  bRamffffff800a2b0d77 = ReadI2C_Byte('-',0x8c);
  bRamffffff800a2b0d7b = ReadI2C_Byte('-',0x8d);
  bRamffffff800a2b0d78 = ReadI2C_Byte('-',0x8e);
  bRamffffff800a2b0d7c = ReadI2C_Byte('-',0x8f);
  printk((char *)0xffffff800999ff94/*<KERN_3>"Sot Num = 0x%02x, 0x%02x, 0x%02x, 0x%02x\n"*/,(ulong)bRamffffff800a2b0d75,(ulong)bRamffffff800a2b0d76,
         (ulong)bRamffffff800a2b0d77,(ulong)bRamffffff800a2b0d78);
  iVar1 = printk((char *)0xffffff800999ffc0/*<KERN_3>"Sot Dta = 0x%02x, 0x%02x, 0x%02x, 0x%02x\n"*/,(ulong)bRamffffff800a2b0d79,(ulong)bRamffffff800a2b0d7a,
                 (ulong)bRamffffff800a2b0d7b,(ulong)bRamffffff800a2b0d7c);
  return iVar1;
}


