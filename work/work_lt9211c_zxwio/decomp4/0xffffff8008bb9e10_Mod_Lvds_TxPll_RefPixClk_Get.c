/* Mod_Lvds_TxPll_RefPixClk_Get @ 0xffffff8008bb9e10 body ffffff8008bb9e10-ffffff8008bb9e9f */

void Mod_Lvds_TxPll_RefPixClk_Get(void)

{
  if (g_mstLt9211cVideoTiming[0x1c] == 0) {
    g_stmRxVidTiming._20_4_ = Drv_System_FmClk_Get(0x1a);
  }
  if (g_mstLt9211cVideoTiming[0x1c] == 3) {
    g_stmRxVidTiming._20_4_ = Drv_System_FmClk_Get(0x10);
  }
  if (g_mstLt9211cVideoTiming[0x1c] == 6) {
    g_stmRxVidTiming._20_4_ = Drv_System_FmClk_Get(0x1a);
  }
  return;
}


