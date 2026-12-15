/* Drv_MipiTx_InVSyncPol_Sel @ 0xffffff8008bc0a00/*Drv_MipiTx_InVSyncPol_Sel*/ body ffffff8008bc0a00-ffffff8008bc0a47 */

void Drv_MipiTx_InVSyncPol_Sel(char param_1)

{
  uint uVar1;
  uint uVar2;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar2 = HDMI_ReadI2C_Byte(0x70);
  uVar1 = uVar2 | 1;
  if (param_1 != '\0') {
    uVar1 = uVar2 & 0xfffffffe;
  }
  HDMI_WriteI2C_Byte(0x70,uVar1);
  return;
}


