/* Mod_MipiTx_HssSet @ 0xffffff8008bba638 body ffffff8008bba638-ffffff8008bba6a3 */

void Mod_MipiTx_HssSet(void)

{
  int iVar1;
  
  if (g_mstLt9211cVideoTiming[0x30] == 0) {
    iVar1 = 10;
  }
  else {
    iVar1 = ((uint)g_stMipiTxDPhy[5] + (uint)g_stMipiTxDPhy[6] * 3 + 9 >> 1) + 0x16;
    if (g_stMipiTx[0] != 1) {
      iVar1 = (uint)g_stMipiTxDPhy[6] + (g_stMipiTxDPhy[5] + 0xd >> 1) + 0x14;
    }
  }
  Drv_MipiTx_Hss_Set(iVar1);
  return;
}


