/* Drv_MipiRx_HactGet @ 0xffffff80087ad118 body ffffff80087ad118-ffffff80087ad25b */

void Drv_MipiRx_HactGet(void)

{
  byte bVar1;
  byte bVar2;
  uchar uVar3;
  ushort uVar4;
  double dVar5;
  
  WriteI2C_Byte('-',0xff,0xd0);
  bVar1 = ReadI2C_Byte('-',0x85);
  bVar2 = ReadI2C_Byte('-',0x86);
  g_stMipiRxVidTiming_Get[5] = bVar1;
  g_stMipiRxVidTiming_Get[4] = bVar2;
  bVar1 = ReadI2C_Byte('-',0x84);
  g_stMipiRxVidTiming_Get[6] = bVar1 & 0xf;
  g_stMipiRxVidTiming_Get[7] = ReadI2C_Byte('-',0x9c);
  uVar3 = ReadI2C_Byte('-',0x82);
  g_stMipiRxVidTiming_Get[0] = ReadI2C_Byte('-',0x83);
  uVar4 = CONCAT11(uVar3,g_stMipiRxVidTiming_Get[0]);
  g_stMipiRxVidTiming_Get[1] = uVar3;
  switch(g_stMipiRxVidTiming_Get[6]) {
  case 1:
  case 0xe:
    dVar5 = 2.5;
    break;
  default:
    g_stMipiRxVidTiming_Get._2_2_ = CONCAT11(uVar3,g_stMipiRxVidTiming_Get[0]) / 3;
    return;
  case 3:
  case 7:
    g_stMipiRxVidTiming_Get[2] = (char)(uVar4 >> 1);
    g_stMipiRxVidTiming_Get[3] = (char)((uVar4 >> 1) >> 8);
    return;
  case 4:
    dVar5 = 3.75;
    break;
  case 5:
    dVar5 = 4.5;
    break;
  case 8:
  case 9:
    dVar5 = 2.25;
    break;
  case 0xb:
    goto LAB_ffffff80087ad248;
  case 0xc:
    dVar5 = 1.25;
    break;
  case 0xd:
    dVar5 = 1.5;
  }
  uVar4 = (ushort)(int)((double)CONCAT11(uVar3,g_stMipiRxVidTiming_Get[0]) / dVar5);
LAB_ffffff80087ad248:
  g_stMipiRxVidTiming_Get[2] = (char)uVar4;
  g_stMipiRxVidTiming_Get[3] = (char)(uVar4 >> 8);
  return;
}


