/* Drv_MipiRx_HactGet @ 0xffffff80087ad118/*Drv_MipiRx_HactGet*/ body ffffff80087ad118-ffffff80087ad25b */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void Drv_MipiRx_HactGet(void)

{
  uint uVar1;
  short sVar2;
  ushort uVar3;
  int iVar4;
  uint uVar5;
  double dVar6;
  
  WriteI2C_Byte(0x2d,0xff,0xd0);
  sVar2 = ReadI2C_Byte(0x2d,0x85);
  uVar3 = ReadI2C_Byte(0x2d,0x86);
  uRamffffff800a2b0d70 = uVar3 & 0xff | sVar2 << 8;
  bRamffffff800a2b0d72 = ReadI2C_Byte(0x2d,0x84);
  bRamffffff800a2b0d72 = bRamffffff800a2b0d72 & 0xf;
  uRamffffff800a2b0d73 = ReadI2C_Byte(0x2d,0x9c);
  iVar4 = ReadI2C_Byte(0x2d,0x82);
  uVar5 = ReadI2C_Byte(0x2d,0x83);
  uVar5 = uVar5 & 0xff;
  uVar1 = iVar4 << 8;
  uRamffffff800a2b0d6e = (ushort)(uVar5 | uVar1);
  _g_stMipiRxVidTiming_Get = uRamffffff800a2b0d6e;
  switch(bRamffffff800a2b0d72) {
  case 1:
  case 0xe:
    dVar6 = 2.5;
    break;
  default:
    uRamffffff800a2b0d6e = (short)((uVar5 | uVar1 & 0xffff) / 3);
    return;
  case 3:
  case 7:
    uRamffffff800a2b0d6e = (ushort)((uVar5 | uVar1) >> 1) & 0x7fff;
    return;
  case 4:
    dVar6 = 3.75;
    break;
  case 5:
    dVar6 = 4.5;
    break;
  case 8:
  case 9:
    dVar6 = 2.25;
    break;
  case 0xb:
    goto LAB_ffffff80087ad248;
  case 0xc:
    dVar6 = 1.25;
    break;
  case 0xd:
    dVar6 = 1.5;
  }
  uRamffffff800a2b0d6e = (ushort)(int)((double)(uVar5 | uVar1 & 0xffff) / dVar6);
LAB_ffffff80087ad248:
  return;
}


