/* Drv_TTlTxPhy_Poweroff @ 0xffffff8008bc30d0/*Drv_TTlTxPhy_Poweroff*/ body ffffff8008bc30d0-ffffff8008bc30f7 */

void Drv_TTlTxPhy_Poweroff(void)

{
  HDMI_WriteI2C_Byte(0xff,0x81);
  HDMI_WriteI2C_Byte(0xd,0x7d);
  return;
}


