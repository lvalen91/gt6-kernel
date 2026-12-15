/* Drv_VidChkSingle_Get @ 0xffffff80087ac2c0/*Drv_VidChkSingle_Get*/ body ffffff80087ac2c0-ffffff80087ac4ab */

uint Drv_VidChkSingle_Get(undefined1 param_1)

{
  byte bVar1;
  uint uVar2;
  uchar reg;
  
  WriteI2C_Byte('-',0xff,0x81);
  WriteI2C_Byte('-','\v','\x7f');
  WriteI2C_Byte('-','\v',0xff);
  msleep(0x50);
  WriteI2C_Byte('-',0xff,0x86);
  switch(param_1) {
  case 0:
    bVar1 = ReadI2C_Byte('-','`');
    uVar2 = (uint)bVar1;
    reg = 'a';
    break;
  case 1:
    bVar1 = ReadI2C_Byte('-','\\');
    uVar2 = (uint)bVar1;
    reg = ']';
    break;
  case 2:
    bVar1 = ReadI2C_Byte('-','X');
    uVar2 = (uint)bVar1;
    reg = 'Y';
    break;
  case 3:
    bVar1 = ReadI2C_Byte('-','P');
    uVar2 = (uint)bVar1;
    reg = 'Q';
    break;
  case 4:
    bVar1 = ReadI2C_Byte('-','T');
    uVar2 = (uint)bVar1;
    reg = 'U';
    break;
  case 5:
    bVar1 = ReadI2C_Byte('-','b');
    uVar2 = (uint)bVar1;
    reg = 'c';
    break;
  case 6:
    bVar1 = ReadI2C_Byte('-','^');
    uVar2 = (uint)bVar1;
    reg = '_';
    break;
  case 7:
    bVar1 = ReadI2C_Byte('-','Z');
    uVar2 = (uint)bVar1;
    reg = '[';
    break;
  case 8:
    bVar1 = ReadI2C_Byte('-','R');
    uVar2 = (uint)bVar1;
    reg = 'S';
    break;
  case 9:
    bVar1 = ReadI2C_Byte('-','V');
    uVar2 = (uint)bVar1;
    reg = 'W';
    break;
  case 10:
    bVar1 = ReadI2C_Byte('-','O');
    return bVar1 & 1;
  case 0xb:
    bVar1 = ReadI2C_Byte('-','O');
    return bVar1 & 2;
  default:
    return 0;
  }
  bVar1 = ReadI2C_Byte('-',reg);
  return (uint)bVar1 | uVar2 << 8;
}


