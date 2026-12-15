/* Drv_MipiRx_VidTiming_Set @ 0xffffff80087ad2f8/*Drv_MipiRx_VidTiming_Set*/ body ffffff80087ad2f8-ffffff80087ad41b */

int Drv_MipiRx_VidTiming_Set(void)

{
  int iVar1;
  
  WriteI2C_Byte('-',0xff,0xd0);
  WriteI2C_Byte('-','\r',uRamffffff800a2b0d63);
  WriteI2C_Byte('-','\x0e',uRamffffff800a2b0d62);
  WriteI2C_Byte('-','\x0f',uRamffffff800a2b0d61);
  WriteI2C_Byte('-','\x10',uRamffffff800a2b0d60);
  WriteI2C_Byte('-','\x15',uRamffffff800a2b0d5c);
  WriteI2C_Byte('-','\x17',uRamffffff800a2b0d5b);
  WriteI2C_Byte('-','\x18',uRamffffff800a2b0d5a);
  WriteI2C_Byte('-','\x11',uRamffffff800a2b0d59);
  WriteI2C_Byte('-','\x12',uRamffffff800a2b0d58);
  WriteI2C_Byte('-','\x13',uRamffffff800a2b0d57);
  WriteI2C_Byte('-','\x14',uRamffffff800a2b0d56);
  WriteI2C_Byte('-','L',uRamffffff800a2b0d53);
  WriteI2C_Byte('-','\x16',uRamffffff800a2b0d52);
  WriteI2C_Byte('-','\x19',uRamffffff800a2b0d51);
  iVar1 = WriteI2C_Byte('-','\x1a',g_stRxVidTiming);
  return iVar1;
}


