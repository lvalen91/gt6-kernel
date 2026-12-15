/* Drv_LvdsTxPhy_Poweron @ 0xffffff80087ae1e8/*Drv_LvdsTxPhy_Poweron*/ body ffffff80087ae1e8-ffffff80087ae37f */

int Drv_LvdsTxPhy_Poweron(void)

{
  int iVar1;
  
  WriteI2C_Byte('-',0xff,0x82);
  WriteI2C_Byte('-','6','\x03');
  WriteI2C_Byte('-','7','D');
  printk((char *)0xffffff80099a0124/*<KERN_3>"LVDS Output PortA&B\n"*/);
  WriteI2C_Byte('-','8','\x14');
  WriteI2C_Byte('-','9','1');
  WriteI2C_Byte('-',':',200);
  WriteI2C_Byte('-',';','\0');
  WriteI2C_Byte('-','<','\x0f');
  WriteI2C_Byte('-','F','@');
  WriteI2C_Byte('-','G','@');
  WriteI2C_Byte('-','H','@');
  WriteI2C_Byte('-','I','@');
  WriteI2C_Byte('-','J','@');
  WriteI2C_Byte('-','K','@');
  WriteI2C_Byte('-','L','@');
  WriteI2C_Byte('-','M','@');
  WriteI2C_Byte('-','N','@');
  WriteI2C_Byte('-','O','@');
  WriteI2C_Byte('-','P','@');
  WriteI2C_Byte('-','Q','@');
  WriteI2C_Byte('-',0xff,0x81);
  WriteI2C_Byte('-','\x03',0xbf);
  iVar1 = WriteI2C_Byte('-','\x03',0xff);
  return iVar1;
}


