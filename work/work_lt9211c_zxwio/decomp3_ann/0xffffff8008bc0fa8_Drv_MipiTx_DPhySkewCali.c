/* Drv_MipiTx_DPhySkewCali @ 0xffffff8008bc0fa8/*Drv_MipiTx_DPhySkewCali*/ body ffffff8008bc0fa8-ffffff8008bc1047 */

void Drv_MipiTx_DPhySkewCali(void)

{
  uint uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 | 0xf);
  HDMI_WriteI2C_Byte(0xac,0x18);
  HDMI_WriteI2C_Byte(0xad,0);
  HDMI_WriteI2C_Byte(0xae,0x20);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 | 0x10);
  Ocm_Timer0_Delay1ms(10);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 & 0xffffffef);
  HDMI_WriteI2C_Byte(0xae,0);
  return;
}


