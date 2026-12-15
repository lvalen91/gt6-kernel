/* Drv_MipiRx_VidTiming_Set @ 0xffffff80087ad2f8 body ffffff80087ad2f8-ffffff80087ad41b */

int Drv_MipiRx_VidTiming_Set(void)

{
  int iVar1;
  
  WriteI2C_Byte('-',0xff,0xd0);
  WriteI2C_Byte('-','\r',g_stRxVidTiming[0x13]);
  WriteI2C_Byte('-','\x0e',g_stRxVidTiming[0x12]);
  WriteI2C_Byte('-','\x0f',g_stRxVidTiming[0x11]);
  WriteI2C_Byte('-','\x10',g_stRxVidTiming[0x10]);
  WriteI2C_Byte('-','\x15',g_stRxVidTiming[0xc]);
  WriteI2C_Byte('-','\x17',g_stRxVidTiming[0xb]);
  WriteI2C_Byte('-','\x18',g_stRxVidTiming[10]);
  WriteI2C_Byte('-','\x11',g_stRxVidTiming[9]);
  WriteI2C_Byte('-','\x12',g_stRxVidTiming[8]);
  WriteI2C_Byte('-','\x13',g_stRxVidTiming[7]);
  WriteI2C_Byte('-','\x14',g_stRxVidTiming[6]);
  WriteI2C_Byte('-','L',g_stRxVidTiming[3]);
  WriteI2C_Byte('-','\x16',g_stRxVidTiming[2]);
  WriteI2C_Byte('-','\x19',g_stRxVidTiming[1]);
  iVar1 = WriteI2C_Byte('-','\x1a',g_stRxVidTiming[0]);
  return iVar1;
}


