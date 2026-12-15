/* Drv_MipiTx_DPHYCSI8Lane_En @ 0xffffff8008bc0b70/*Drv_MipiTx_DPHYCSI8Lane_En*/ body ffffff8008bc0b70-ffffff8008bc0bbb */

void Drv_MipiTx_DPHYCSI8Lane_En(char param_1)

{
  uint uVar1;
  uint uVar2;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar2 = HDMI_ReadI2C_Byte(0xa0);
  uVar1 = uVar2 & 0xffffffbf;
  if (param_1 != '\0') {
    uVar1 = uVar2 | 0x40;
  }
  HDMI_WriteI2C_Byte(0xa0,uVar1);
  return;
}


