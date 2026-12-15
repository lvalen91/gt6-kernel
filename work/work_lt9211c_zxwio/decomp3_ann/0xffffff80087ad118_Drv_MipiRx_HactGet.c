/* Drv_MipiRx_HactGet @ 0xffffff80087ad118/*Drv_MipiRx_HactGet*/ body ffffff80087ad118-ffffff80087ad25b */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void Drv_MipiRx_HactGet(void)

{
  uchar uVar1;
  uchar uVar2;
  double dVar3;
  
  WriteI2C_Byte('-',0xff,0xd0);
  uVar1 = ReadI2C_Byte('-',0x85);
  uVar2 = ReadI2C_Byte('-',0x86);
  uRamffffff800a2b0d70 = CONCAT11(uVar1,uVar2);
  bRamffffff800a2b0d72 = ReadI2C_Byte('-',0x84);
  bRamffffff800a2b0d72 = bRamffffff800a2b0d72 & 0xf;
  uRamffffff800a2b0d73 = ReadI2C_Byte('-',0x9c);
  uVar1 = ReadI2C_Byte('-',0x82);
  uVar2 = ReadI2C_Byte('-',0x83);
  uRamffffff800a2b0d6e = CONCAT11(uVar1,uVar2);
  _g_stMipiRxVidTiming_Get = uRamffffff800a2b0d6e;
  switch(bRamffffff800a2b0d72) {
  case 1:
  case 0xe:
    dVar3 = 2.5;
    break;
  default:
    uRamffffff800a2b0d6e = CONCAT11(uVar1,uVar2) / 3;
    return;
  case 3:
  case 7:
    uRamffffff800a2b0d6e = uRamffffff800a2b0d6e >> 1;
    return;
  case 4:
    dVar3 = 3.75;
    break;
  case 5:
    dVar3 = 4.5;
    break;
  case 8:
  case 9:
    dVar3 = 2.25;
    break;
  case 0xb:
    goto LAB_ffffff80087ad248;
  case 0xc:
    dVar3 = 1.25;
    break;
  case 0xd:
    dVar3 = 1.5;
  }
  uRamffffff800a2b0d6e = (ushort)(int)((double)CONCAT11(uVar1,uVar2) / dVar3);
LAB_ffffff80087ad248:
  return;
}


