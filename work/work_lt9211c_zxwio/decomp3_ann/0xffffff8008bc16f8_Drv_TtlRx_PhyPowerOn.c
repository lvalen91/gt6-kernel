/* Drv_TtlRx_PhyPowerOn @ 0xffffff8008bc16f8/*Drv_TtlRx_PhyPowerOn*/ body ffffff8008bc16f8-ffffff8008bc175b */

void Drv_TtlRx_PhyPowerOn(void)

{
  HDMI_WriteI2C_Byte(0xff,0x82);
  HDMI_WriteI2C_Byte(1,0x22);
  HDMI_WriteI2C_Byte(0x60,10);
  HDMI_WriteI2C_Byte(0x61,0x23);
  HDMI_WriteI2C_Byte(0x61,0x33);
  HDMI_WriteI2C_Byte(0x62,8);
  return;
}


