/* Drv_MipiTx_PortSet @ 0xffffff8008bc0ca0/*Drv_MipiTx_PortSet*/ body ffffff8008bc0ca0-ffffff8008bc0cdf */

void Drv_MipiTx_PortSet(uint param_1)

{
  uint uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar1 = HDMI_ReadI2C_Byte(0x87);
  HDMI_WriteI2C_Byte(0x87,uVar1 | param_1);
  return;
}


