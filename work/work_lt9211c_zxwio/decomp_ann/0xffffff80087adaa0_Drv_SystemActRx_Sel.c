/* Drv_SystemActRx_Sel @ 0xffffff80087adaa0/*Drv_SystemActRx_Sel*/ body ffffff80087adaa0-ffffff80087adbc7 */

void Drv_SystemActRx_Sel(undefined1 param_1)

{
  uint uVar1;
  undefined4 uVar2;
  
  WriteI2C_Byte(0x2d,0xff,0x85);
  uVar1 = ReadI2C_Byte(0x2d,0x30);
  WriteI2C_Byte(0x2d,0x30,uVar1 & 0xfffffff8);
  switch(param_1) {
  case 0:
    uVar2 = ReadI2C_Byte(0x2d,0x30);
    WriteI2C_Byte(0x2d,0x30,uVar2);
    uVar1 = ReadI2C_Byte(0x2d,0x30);
    uVar1 = uVar1 & 0xffffffcf;
    break;
  case 1:
    uVar1 = ReadI2C_Byte(0x2d,0x30);
    WriteI2C_Byte(0x2d,0x30,uVar1 | 1);
    uVar1 = ReadI2C_Byte(0x2d,0x30);
    uVar1 = uVar1 | 0x10;
    break;
  case 2:
    uVar1 = ReadI2C_Byte(0x2d,0x30);
    uVar1 = uVar1 | 2;
    break;
  case 3:
    uVar1 = ReadI2C_Byte(0x2d,0x30);
    uVar1 = uVar1 | 3;
    break;
  default:
    uVar1 = ReadI2C_Byte(0x2d,0x30);
  }
  WriteI2C_Byte(0x2d,0x30,uVar1);
  return;
}


