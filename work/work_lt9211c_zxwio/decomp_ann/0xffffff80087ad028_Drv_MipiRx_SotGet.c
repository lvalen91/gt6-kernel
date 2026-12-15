/* Drv_MipiRx_SotGet @ 0xffffff80087ad028/*Drv_MipiRx_SotGet*/ body ffffff80087ad028-ffffff80087ad113 */

void Drv_MipiRx_SotGet(void)

{
  WriteI2C_Byte(0x2d,0xff,0xd0);
  uRamffffff800a2b0d75 = ReadI2C_Byte(0x2d,0x88);
  uRamffffff800a2b0d79 = ReadI2C_Byte(0x2d,0x89);
  uRamffffff800a2b0d76 = ReadI2C_Byte(0x2d,0x8a);
  uRamffffff800a2b0d7a = ReadI2C_Byte(0x2d,0x8b);
  uRamffffff800a2b0d77 = ReadI2C_Byte(0x2d,0x8c);
  uRamffffff800a2b0d7b = ReadI2C_Byte(0x2d,0x8d);
  uRamffffff800a2b0d78 = ReadI2C_Byte(0x2d,0x8e);
  uRamffffff800a2b0d7c = ReadI2C_Byte(0x2d,0x8f);
  printk(0xffffff800999ff94/*<KERN_3>"Sot Num = 0x%02x, 0x%02x, 0x%02x, 0x%02x\n"*/,uRamffffff800a2b0d75,uRamffffff800a2b0d76,uRamffffff800a2b0d77,
         uRamffffff800a2b0d78);
  printk(0xffffff800999ffc0/*<KERN_3>"Sot Dta = 0x%02x, 0x%02x, 0x%02x, 0x%02x\n"*/,uRamffffff800a2b0d79,uRamffffff800a2b0d7a,uRamffffff800a2b0d7b,
         uRamffffff800a2b0d7c);
  return;
}


