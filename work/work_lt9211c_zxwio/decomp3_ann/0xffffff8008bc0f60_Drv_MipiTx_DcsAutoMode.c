/* Drv_MipiTx_DcsAutoMode @ 0xffffff8008bc0f60/*Drv_MipiTx_DcsAutoMode*/ body ffffff8008bc0f60-ffffff8008bc0fa7 */

void Drv_MipiTx_DcsAutoMode(void)

{
  uint uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 | 0x40);
  HDMI_WriteI2C_Byte(0xb6,0x10);
  return;
}


