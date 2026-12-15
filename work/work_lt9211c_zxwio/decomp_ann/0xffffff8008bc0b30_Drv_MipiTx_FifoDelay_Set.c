/* Drv_MipiTx_FifoDelay_Set @ 0xffffff8008bc0b30/*Drv_MipiTx_FifoDelay_Set*/ body ffffff8008bc0b30-ffffff8008bc0b6f */

void Drv_MipiTx_FifoDelay_Set(uint param_1)

{
  HDMI_WriteI2C_Byte(0xff,0xd4);
  HDMI_WriteI2C_Byte(0x82,param_1 >> 8 & 0xff);
  HDMI_WriteI2C_Byte(0x83,param_1);
  return;
}


