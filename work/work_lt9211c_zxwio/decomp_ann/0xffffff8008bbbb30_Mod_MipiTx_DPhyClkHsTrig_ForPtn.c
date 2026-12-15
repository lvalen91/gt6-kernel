/* Mod_MipiTx_DPhyClkHsTrig_ForPtn @ 0xffffff8008bbbb30/*Mod_MipiTx_DPhyClkHsTrig_ForPtn*/ body ffffff8008bbbb30-ffffff8008bbbba3 */

void Mod_MipiTx_DPhyClkHsTrig_ForPtn(void)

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


