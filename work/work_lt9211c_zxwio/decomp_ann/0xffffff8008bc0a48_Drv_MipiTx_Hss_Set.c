/* Drv_MipiTx_Hss_Set @ 0xffffff8008bc0a48/*Drv_MipiTx_Hss_Set*/ body ffffff8008bc0a48-ffffff8008bc0aab */

void Drv_MipiTx_Hss_Set(uint param_1)

{
  uint uVar1;
  
  if (0x3fe < (param_1 & 0xffff)) {
    param_1 = 0x3ff;
  }
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar1 = HDMI_ReadI2C_Byte(0x84);
  HDMI_WriteI2C_Byte(0x84,uVar1 | (param_1 & 0xff00) >> 8);
  HDMI_WriteI2C_Byte(0x85,param_1);
  return;
}


