/* Drv_MipiTx_DPHYClkMode_Sel @ 0xffffff8008bc0ce0/*Drv_MipiTx_DPHYClkMode_Sel*/ body ffffff8008bc0ce0-ffffff8008bc0d2b */

void Drv_MipiTx_DPHYClkMode_Sel(char param_1)

{
  uint uVar1;
  uint uVar2;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar2 = HDMI_ReadI2C_Byte(0x89);
  uVar1 = uVar2 & 0x7f;
  if (param_1 != '\0') {
    uVar1 = uVar2 | 0xffffff80;
  }
  HDMI_WriteI2C_Byte(0x89,uVar1);
  return;
}


