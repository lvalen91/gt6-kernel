/* Drv_MipiTx_Hss_Get @ 0xffffff8008bc0ab0/*Drv_MipiTx_Hss_Get*/ body ffffff8008bc0ab0-ffffff8008bc0aef */

uint Drv_MipiTx_Hss_Get(void)

{
  uint uVar1;
  uint uVar2;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar1 = HDMI_ReadI2C_Byte(0x84);
  uVar2 = HDMI_ReadI2C_Byte(0x85);
  return uVar2 & 0xff | (uVar1 & 3) << 8;
}


