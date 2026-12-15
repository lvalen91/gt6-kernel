/* Mod_MipiTx_Resolution_Config @ 0xffffff8008bba5f8 body ffffff8008bba5f8-ffffff8008bba637 */

void Mod_MipiTx_Resolution_Config(void)

{
  Drv_VideChkAll_Get(g_stmVidChk);
  Drv_MipiTx_TimingSet(g_stmVidChk);
  Drv_MipiTx_InHSyncPol_Sel(g_stmVidChk[0x19]);
  Drv_MipiTx_InVSyncPol_Sel(g_stmVidChk[0x1a]);
  return;
}


