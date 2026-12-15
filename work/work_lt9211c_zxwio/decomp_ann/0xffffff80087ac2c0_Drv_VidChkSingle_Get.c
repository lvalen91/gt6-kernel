/* Drv_VidChkSingle_Get @ 0xffffff80087ac2c0/*Drv_VidChkSingle_Get*/ body ffffff80087ac2c0-ffffff80087ac4ab */

uint Drv_VidChkSingle_Get(undefined1 param_1)

{
  int iVar1;
  uint uVar2;
  undefined8 uVar3;
  
  WriteI2C_Byte(0x2d,0xff,0x81);
  WriteI2C_Byte(0x2d,0xb,0x7f);
  WriteI2C_Byte(0x2d,0xb,0xff);
  msleep(0x50);
  WriteI2C_Byte(0x2d,0xff,0x86);
  switch(param_1) {
  case 0:
    iVar1 = ReadI2C_Byte(0x2d,0x60);
    uVar3 = 0x61;
    break;
  case 1:
    iVar1 = ReadI2C_Byte(0x2d,0x5c);
    uVar3 = 0x5d;
    break;
  case 2:
    iVar1 = ReadI2C_Byte(0x2d,0x58);
    uVar3 = 0x59;
    break;
  case 3:
    iVar1 = ReadI2C_Byte(0x2d,0x50);
    uVar3 = 0x51;
    break;
  case 4:
    iVar1 = ReadI2C_Byte(0x2d,0x54);
    uVar3 = 0x55;
    break;
  case 5:
    iVar1 = ReadI2C_Byte(0x2d,0x62);
    uVar3 = 99;
    break;
  case 6:
    iVar1 = ReadI2C_Byte(0x2d,0x5e);
    uVar3 = 0x5f;
    break;
  case 7:
    iVar1 = ReadI2C_Byte(0x2d,0x5a);
    uVar3 = 0x5b;
    break;
  case 8:
    iVar1 = ReadI2C_Byte(0x2d,0x52);
    uVar3 = 0x53;
    break;
  case 9:
    iVar1 = ReadI2C_Byte(0x2d,0x56);
    uVar3 = 0x57;
    break;
  case 10:
    uVar2 = ReadI2C_Byte(0x2d,0x4f);
    return uVar2 & 1;
  case 0xb:
    uVar2 = ReadI2C_Byte(0x2d,0x4f);
    return uVar2 & 2;
  default:
    return 0;
  }
  uVar2 = ReadI2C_Byte(0x2d,uVar3);
  return uVar2 & 0xff | iVar1 << 8;
}


