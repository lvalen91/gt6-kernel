/* Mod_MipiTx_PortLane_Adj @ 0xffffff8008bba438 body ffffff8008bba438-ffffff8008bba477 */

void Mod_MipiTx_PortLane_Adj(void)

{
  if (g_mstLt9211cVideoTiming[0x30] == 1 && 600000 < (uint)g_stMipiTx._12_4_) {
    g_stMipiTx[1] = 1;
    g_stMipiTx[4] = 1;
    g_stMipiTx[5] = 8;
  }
  return;
}


