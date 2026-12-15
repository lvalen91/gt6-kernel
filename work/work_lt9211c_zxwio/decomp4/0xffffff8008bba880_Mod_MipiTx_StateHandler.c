/* Mod_MipiTx_StateHandler @ 0xffffff8008bba880 body ffffff8008bba880-ffffff8008bbaa57 */

void Mod_MipiTx_StateHandler(void)

{
  uint uVar1;
  uint uVar2;
  int iVar3;
  undefined8 uVar4;
  
  switch(uRamffffff800a2df79e) {
  case 1:
    memset(g_stMipiTx,0,0x14);
    uVar4 = 2;
    break;
  case 2:
    if (g_stChipTx == '\x01') {
      Drv_MipiTx_VideoSet(0);
      g_stChipTx = '\0';
    }
    if (cRamffffff800a2df79d != '\x01') {
      return;
    }
    uVar4 = 3;
    break;
  case 3:
    Drv_System_TxSram_Sel(1);
    Mod_MipiTx_ParaSet();
    uVar2 = 0;
    if ((uint)g_stMipiTx[5] * (uint)g_stMipiTx[4] != 0) {
      uVar2 = (g_stMipiTx._12_4_ * (uint)g_stMipiTx[3] * 2) /
              ((uint)g_stMipiTx[5] * (uint)g_stMipiTx[4]);
    }
    uVar1 = 80000;
    if (g_stMipiTx[0] != 0) {
      uVar1 = 120000;
    }
    g_stMipiTx._8_4_ = uVar1 + uVar2;
    if (uVar1 + uVar2 < 0x13881) {
      g_stMipiTx._8_4_ = 80000;
    }
    if (2699999 < (uint)g_stMipiTx._8_4_) {
      g_stMipiTx._8_4_ = 2700000;
    }
    Drv_MipiTx_PllSet(g_stMipiTx);
    Drv_MipiTx_PllCali();
    Drv_MipiTx_HalfWrClkSrc_Sel(0);
    Drv_VideChkAll_Get(g_stmVidChk);
    Drv_MipiTx_TimingSet(g_stmVidChk);
    Drv_MipiTx_InHSyncPol_Sel(g_stmVidChk[0x19]);
    Drv_MipiTx_InVSyncPol_Sel(g_stmVidChk[0x1a]);
    Drv_MipiTx_DPhySet();
    Drv_MipiTx_PhyTimingParaSet(g_stMipiTx,g_stMipiTxDPhy);
    Mod_MipiTx_Digital_Config();
    if (g_mstLt9211cVideoTiming[0x30] == 0) {
      iVar3 = 10;
    }
    else {
      iVar3 = ((uint)g_stMipiTxDPhy[5] + (uint)g_stMipiTxDPhy[6] * 3 + 9 >> 1) + 0x16;
      if (g_stMipiTx[0] != 1) {
        iVar3 = (uint)g_stMipiTxDPhy[6] + (g_stMipiTxDPhy[5] + 0xd >> 1) + 0x14;
      }
    }
    Drv_MipiTx_Hss_Set(iVar3);
    Mod_MipiTx_FifoRddly_Config();
    Drv_MipiTx_DPhyClkHsTrig();
    Drv_MipiTx_DPhySkewCali();
    uVar4 = 4;
    break;
  case 4:
    Drv_MipiTx_PanelInit();
    Drv_MipiTx_VideoSet(1);
    uVar4 = 5;
    break;
  default:
    goto LAB_ffffff8008bbaa4c;
  }
  Mod_SystemTx_SetState(uVar4);
LAB_ffffff8008bbaa4c:
  return;
}


