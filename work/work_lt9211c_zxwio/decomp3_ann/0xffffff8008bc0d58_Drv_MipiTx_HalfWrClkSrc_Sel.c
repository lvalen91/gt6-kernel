/* Drv_MipiTx_HalfWrClkSrc_Sel @ 0xffffff8008bc0d58/*Drv_MipiTx_HalfWrClkSrc_Sel*/ body ffffff8008bc0d58-ffffff8008bc0da3 */

void Drv_MipiTx_HalfWrClkSrc_Sel(char param_1)

{
  uint uVar1;
  uint uVar2;
  
  HDMI_WriteI2C_Byte(0xff,0x82);
  uVar2 = HDMI_ReadI2C_Byte(0x36);
  uVar1 = uVar2 | 0xffffff80;
  if (param_1 != '\0') {
    uVar1 = uVar2 & 0x7f;
  }
  HDMI_WriteI2C_Byte(0x36,uVar1);
  return;
}


