/* Mod_MipiTxPattern_Out @ 0xffffff8008bbbd68/*Mod_MipiTxPattern_Out*/ body ffffff8008bbbd68-ffffff8008bbbe47 */

int Mod_MipiTxPattern_Out(void)

{
  uint uVar1;
  int iVar2;
  
  printk((char *)0xffffff8009a3266f/*<KERN_3>"*************LT9211C MIPITX Pattern Config*************\n"*/);
  HDMI_WriteI2C_Byte(0xff,0x85);
  HDMI_WriteI2C_Byte(0xe9,0x88);
  Mod_MipiTx_PtnTiming_Set(&ptn_timing);
  Mod_DesscPll_ForPtn(&ptn_timing);
  Mod_MipiTxpll_ForPtn(&ptn_timing);
  Mod_MipiTxPhy_ForPtn();
  Mod_MipiTx_TimingSet_ForPtn(&ptn_timing);
  Mod_MipiTx_PhyTimingParaSet_ForPtn();
  HDMI_WriteI2C_Byte(0xff,0xd4);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 & 0xffffffdf);
  Ocm_Timer0_Delay1ms(5);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 | 0x20);
  Ocm_Timer0_Delay1ms(1);
  uVar1 = HDMI_ReadI2C_Byte(0xab);
  HDMI_WriteI2C_Byte(0xab,uVar1 & 0xffffffdf);
  Mod_MipiTx_DPhySkewCali_ForPtn();
  Mod_MipiTxDig_Set_ForPtn();
  Mod_VidChkDebug_ForPtn();
  iVar2 = printk((char *)0xffffff8009a326aa/*<KERN_3>"*************LT9211C MIPITX Vid Pattern Out************\n"*/);
  return iVar2;
}


