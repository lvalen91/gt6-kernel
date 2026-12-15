/* Drv_MipiTx_CsiFrameCntSet @ 0xffffff8008bc0f20/*Drv_MipiTx_CsiFrameCntSet*/ body ffffff8008bc0f20-ffffff8008bc0f5f */

void Drv_MipiTx_CsiFrameCntSet(void)

{
  if (cRamffffff800a2df85f == '\0') {
    HDMI_WriteI2C_Byte(0xff,0xd4);
    HDMI_WriteI2C_Byte(0xb9,0x10);
    return;
  }
  return;
}


