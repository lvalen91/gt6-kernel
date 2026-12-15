/* Drv_MipiTx_FSMHact_Get @ 0xffffff8008bc0af0/*Drv_MipiTx_FSMHact_Get*/ body ffffff8008bc0af0-ffffff8008bc0b2f */

uint Drv_MipiTx_FSMHact_Get(void)

{
  uint uVar1;
  uint uVar2;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar1 = HDMI_ReadI2C_Byte(0xc1);
  uVar2 = HDMI_ReadI2C_Byte(0xc2);
  return uVar2 & 0xff | (uVar1 & 0x3f) << 8;
}


