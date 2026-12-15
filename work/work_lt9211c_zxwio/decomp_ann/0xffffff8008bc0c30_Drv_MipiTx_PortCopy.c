/* Drv_MipiTx_PortCopy @ 0xffffff8008bc0c30/*Drv_MipiTx_PortCopy*/ body ffffff8008bc0c30-ffffff8008bc0c9b */

void Drv_MipiTx_PortCopy(void)

{
  uint uVar1;
  
  if ((bRamffffff800a2df85d | 2) == 2) {
    HDMI_WriteI2C_Byte(0xff,0x85);
    uVar1 = HDMI_ReadI2C_Byte(0x4a);
    HDMI_WriteI2C_Byte(0x4a,uVar1 | 0x40);
    uVar1 = HDMI_ReadI2C_Byte(0x50);
    HDMI_WriteI2C_Byte(0x50,uVar1 | 0x40);
  }
  return;
}


