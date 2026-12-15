/* Drv_System_FmClkGet @ 0xffffff80087adc58/*Drv_System_FmClkGet*/ body ffffff80087adc58-ffffff80087add0f */

uint Drv_System_FmClkGet(uint param_1)

{
  uint uVar1;
  uint uVar2;
  uint uVar3;
  uint uVar4;
  
  WriteI2C_Byte(0x2d,0xff,0x86);
  WriteI2C_Byte(0x2d,0x90,param_1);
  msleep(5);
  WriteI2C_Byte(0x2d,0x90,param_1 | 0xffffff80);
  uVar1 = ReadI2C_Byte(0x2d,0x98);
  uVar2 = ReadI2C_Byte(0x2d,0x99);
  uVar3 = ReadI2C_Byte(0x2d,0x9a);
  uVar4 = ReadI2C_Byte(0x2d,0x90);
  WriteI2C_Byte(0x2d,0x90,uVar4 & 0x7f);
  return (uVar1 & 0xf) << 0x10 | (uVar2 & 0xff) << 8 | uVar3 & 0xff;
}


