/* Drv_MipiTx_DPhyClkHsTrig @ 0xffffff8008bc1048/*Drv_MipiTx_DPhyClkHsTrig*/ body ffffff8008bc1048-ffffff8008bc10bb */

void Drv_MipiTx_DPhyClkHsTrig(void)

{
  uint uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 & 0xffffffdf);
  Ocm_Timer0_Delay1ms(5);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 | 0x20);
  Ocm_Timer0_Delay1ms(1);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 & 0xffffffdf);
  return;
}


