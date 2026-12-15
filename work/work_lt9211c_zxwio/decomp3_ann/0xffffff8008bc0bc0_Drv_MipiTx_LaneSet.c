/* Drv_MipiTx_LaneSet @ 0xffffff8008bc0bc0/*Drv_MipiTx_LaneSet*/ body ffffff8008bc0bc0-ffffff8008bc0c2b */

void Drv_MipiTx_LaneSet(uint param_1)

{
  uint uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar1 = HDMI_ReadI2C_Byte(0x89);
  HDMI_WriteI2C_Byte(0x89,uVar1 & 0xfffffffc);
  if ((param_1 & 0xff) != 4) {
    uVar1 = HDMI_ReadI2C_Byte(0x89);
    HDMI_WriteI2C_Byte(0x89,uVar1 | param_1);
  }
  return;
}


