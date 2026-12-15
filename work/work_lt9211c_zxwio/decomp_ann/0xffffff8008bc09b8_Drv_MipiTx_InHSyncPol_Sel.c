/* Drv_MipiTx_InHSyncPol_Sel @ 0xffffff8008bc09b8/*Drv_MipiTx_InHSyncPol_Sel*/ body ffffff8008bc09b8-ffffff8008bc09ff */

void Drv_MipiTx_InHSyncPol_Sel(char param_1)

{
  uint uVar1;
  uint uVar2;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar2 = HDMI_ReadI2C_Byte(0x70);
  uVar1 = uVar2 | 2;
  if (param_1 != '\0') {
    uVar1 = uVar2 & 0xfffffffd;
  }
  HDMI_WriteI2C_Byte(0x70,uVar1);
  return;
}


