/* Drv_MipiTx_DPHYClkData_Set @ 0xffffff8008bc0d30/*Drv_MipiTx_DPHYClkData_Set*/ body ffffff8008bc0d30-ffffff8008bc0d57 */

void Drv_MipiTx_DPHYClkData_Set(void)

{
  HDMI_WriteI2C_Byte(0xff,0xd4);
  HDMI_WriteI2C_Byte(0xaa,0xaa);
  return;
}


