/* Mod_MipiTx_DPhySkewCali_ForPtn @ 0xffffff8008bbbba8/*Mod_MipiTx_DPhySkewCali_ForPtn*/ body ffffff8008bbbba8-ffffff8008bbbc5b */

void Mod_MipiTx_DPhySkewCali_ForPtn(void)

{
  uint uVar1;
  
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 | 0xf);
  HDMI_WriteI2C_Byte(0xac,0xff);
  HDMI_WriteI2C_Byte(0xad,0xf0);
  HDMI_WriteI2C_Byte(0xae,0x20);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 & 0xffffffef);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 | 0x10);
  Ocm_Timer0_Delay1ms(5);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 & 0xffffffef);
  HDMI_WriteI2C_Byte(0xae,0);
  return;
}


