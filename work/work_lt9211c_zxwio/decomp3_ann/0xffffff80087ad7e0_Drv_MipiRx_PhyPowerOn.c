/* Drv_MipiRx_PhyPowerOn @ 0xffffff80087ad7e0/*Drv_MipiRx_PhyPowerOn*/ body ffffff80087ad7e0-ffffff80087ad923 */

int Drv_MipiRx_PhyPowerOn(void)

{
  uchar val;
  int iVar1;
  
  WriteI2C_Byte('-',0xff,0xd0);
  val = ReadI2C_Byte('-','\0');
  WriteI2C_Byte('-','\0',val);
  WriteI2C_Byte('-',0xff,0x82);
  WriteI2C_Byte('-','\x01','\x11');
  WriteI2C_Byte('-','\x01',0x91);
  WriteI2C_Byte('-','\x02','\0');
  WriteI2C_Byte('-','\x03',0xcc);
  WriteI2C_Byte('-','\t','!');
  WriteI2C_Byte('-','\x13','\f');
  printk((char *)0xffffff80099a009a/*<KERN_3>"MIPI Input PortA\n"*/);
  WriteI2C_Byte('-',0xff,0xd0);
  WriteI2C_Byte('-','\x01','\0');
  WriteI2C_Byte('-','\x02','\x0e');
  WriteI2C_Byte('-','\x05','\0');
  WriteI2C_Byte('-',0xff,0x81);
  WriteI2C_Byte('-','\t',0xde);
  iVar1 = WriteI2C_Byte('-','\t',0xdf);
  return iVar1;
}


