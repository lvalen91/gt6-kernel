/* Drv_SystemActRx_Sel @ 0xffffff80087adaa0/*Drv_SystemActRx_Sel*/ body ffffff80087adaa0-ffffff80087adbc7 */

int Drv_SystemActRx_Sel(undefined1 param_1)

{
  byte bVar1;
  uchar val;
  int iVar2;
  
  WriteI2C_Byte('-',0xff,0x85);
  bVar1 = ReadI2C_Byte('-','0');
  WriteI2C_Byte('-','0',bVar1 & 0xf8);
  switch(param_1) {
  case 0:
    val = ReadI2C_Byte('-','0');
    WriteI2C_Byte('-','0',val);
    bVar1 = ReadI2C_Byte('-','0');
    bVar1 = bVar1 & 0xcf;
    break;
  case 1:
    bVar1 = ReadI2C_Byte('-','0');
    WriteI2C_Byte('-','0',bVar1 | 1);
    bVar1 = ReadI2C_Byte('-','0');
    bVar1 = bVar1 | 0x10;
    break;
  case 2:
    bVar1 = ReadI2C_Byte('-','0');
    bVar1 = bVar1 | 2;
    break;
  case 3:
    bVar1 = ReadI2C_Byte('-','0');
    bVar1 = bVar1 | 3;
    break;
  default:
    bVar1 = ReadI2C_Byte('-','0');
  }
  iVar2 = WriteI2C_Byte('-','0',bVar1);
  return iVar2;
}


