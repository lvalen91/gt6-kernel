/* Drv_MipiRx_VidFmtUpdate @ 0xffffff80087acf40 body ffffff80087acf40-ffffff80087acf9b */

bool Drv_MipiRx_VidFmtUpdate(void)

{
  byte bVar1;
  byte bVar2;
  
  bVar1 = g_stMipiRxVidTiming_Get[6];
  WriteI2C_Byte('-',0xff,0xd0);
  bVar2 = ReadI2C_Byte('-',0x84);
  g_stMipiRxVidTiming_Get[6] = bVar2 & 0xf;
  return bVar1 != (bVar2 & 0xf);
}


