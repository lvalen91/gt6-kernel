/* Drv_MipiRx_PhyPowerOn @ 0xffffff80087ad7e0/*Drv_MipiRx_PhyPowerOn*/ body ffffff80087ad7e0-ffffff80087ad923 */

void Drv_MipiRx_PhyPowerOn(void)

{
  undefined4 uVar1;
  
  WriteI2C_Byte(0x2d,0xff,0xd0);
  uVar1 = ReadI2C_Byte(0x2d,0);
  WriteI2C_Byte(0x2d,0,uVar1);
  WriteI2C_Byte(0x2d,0xff,0x82);
  WriteI2C_Byte(0x2d,1,0x11);
  WriteI2C_Byte(0x2d,1,0x91);
  WriteI2C_Byte(0x2d,2,0);
  WriteI2C_Byte(0x2d,3,0xcc);
  WriteI2C_Byte(0x2d,9,0x21);
  WriteI2C_Byte(0x2d,0x13,0xc);
  printk(0xffffff80099a009a/*<KERN_3>"MIPI Input PortA\n"*/);
  WriteI2C_Byte(0x2d,0xff,0xd0);
  WriteI2C_Byte(0x2d,1,0);
  WriteI2C_Byte(0x2d,2,0xe);
  WriteI2C_Byte(0x2d,5,0);
  WriteI2C_Byte(0x2d,0xff,0x81);
  WriteI2C_Byte(0x2d,9,0xde);
  WriteI2C_Byte(0x2d,9,0xdf);
  return;
}


