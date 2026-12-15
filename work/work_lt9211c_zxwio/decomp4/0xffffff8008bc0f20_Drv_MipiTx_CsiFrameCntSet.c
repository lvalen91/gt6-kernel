/* Drv_MipiTx_CsiFrameCntSet @ 0xffffff8008bc0f20 body ffffff8008bc0f20-ffffff8008bc0f5f */

void Drv_MipiTx_CsiFrameCntSet(void)

{
  if (g_mstLt9211cVideoTiming[0x33] == 0) {
    HDMI_WriteI2C_Byte(0xff,0xd4);
    HDMI_WriteI2C_Byte(0xb9,0x10);
    return;
  }
  return;
}


