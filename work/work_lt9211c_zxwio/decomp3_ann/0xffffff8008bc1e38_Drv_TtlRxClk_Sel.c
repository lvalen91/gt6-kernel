/* Drv_TtlRxClk_Sel @ 0xffffff8008bc1e38/*Drv_TtlRxClk_Sel*/ body ffffff8008bc1e38-ffffff8008bc1e83 */

void Drv_TtlRxClk_Sel(void)

{
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0xe9,0x88);
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0x80,0);
  HDMI_WriteI2C_Byte(8,0x7f);
  return;
}


