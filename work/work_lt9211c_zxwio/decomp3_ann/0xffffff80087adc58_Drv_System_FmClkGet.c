/* Drv_System_FmClkGet @ 0xffffff80087adc58/*Drv_System_FmClkGet*/ body ffffff80087adc58-ffffff80087add0f */

uint Drv_System_FmClkGet(byte param_1)

{
  byte bVar1;
  byte bVar2;
  byte bVar3;
  byte bVar4;
  
  WriteI2C_Byte('-',0xff,0x86);
  WriteI2C_Byte('-',0x90,param_1);
  msleep(5);
  WriteI2C_Byte('-',0x90,param_1 | 0x80);
  bVar1 = ReadI2C_Byte('-',0x98);
  bVar2 = ReadI2C_Byte('-',0x99);
  bVar3 = ReadI2C_Byte('-',0x9a);
  bVar4 = ReadI2C_Byte('-',0x90);
  WriteI2C_Byte('-',0x90,bVar4 & 0x7f);
  return (bVar1 & 0xf) << 0x10 | (uint)bVar2 << 8 | (uint)bVar3;
}


