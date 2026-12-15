/* Drv_MipiRx_VidTiming_Set @ 0xffffff80087ad2f8/*Drv_MipiRx_VidTiming_Set*/ body ffffff80087ad2f8-ffffff80087ad41b */

void Drv_MipiRx_VidTiming_Set(void)

{
  WriteI2C_Byte(0x2d,0xff,0xd0);
  WriteI2C_Byte(0x2d,0xd,uRamffffff800a2b0d63);
  WriteI2C_Byte(0x2d,0xe,uRamffffff800a2b0d62);
  WriteI2C_Byte(0x2d,0xf,uRamffffff800a2b0d61);
  WriteI2C_Byte(0x2d,0x10,uRamffffff800a2b0d60);
  WriteI2C_Byte(0x2d,0x15,uRamffffff800a2b0d5c);
  WriteI2C_Byte(0x2d,0x17,uRamffffff800a2b0d5b);
  WriteI2C_Byte(0x2d,0x18,uRamffffff800a2b0d5a);
  WriteI2C_Byte(0x2d,0x11,uRamffffff800a2b0d59);
  WriteI2C_Byte(0x2d,0x12,uRamffffff800a2b0d58);
  WriteI2C_Byte(0x2d,0x13,uRamffffff800a2b0d57);
  WriteI2C_Byte(0x2d,0x14,uRamffffff800a2b0d56);
  WriteI2C_Byte(0x2d,0x4c,uRamffffff800a2b0d53);
  WriteI2C_Byte(0x2d,0x16,uRamffffff800a2b0d52);
  WriteI2C_Byte(0x2d,0x19,uRamffffff800a2b0d51);
  WriteI2C_Byte(0x2d,0x1a,g_stRxVidTiming);
  return;
}


