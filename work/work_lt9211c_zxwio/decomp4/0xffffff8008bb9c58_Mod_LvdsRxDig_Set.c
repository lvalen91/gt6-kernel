/* Mod_LvdsRxDig_Set @ 0xffffff8008bb9c58 body ffffff8008bb9c58-ffffff8008bb9cb7 */

void Mod_LvdsRxDig_Set(void)

{
  int iVar1;
  
  iVar1 = printk((char *)0xffffff8009a320ad);
  Drv_LvdsRxPort_Set(iVar1);
  g_stmChipRx[3] = Drv_LvdsRxVidFmt_Set();
  Drv_LvdsRxLaneNum_Set();
  Drv_LvdsRxPort_Swap();
  if ((g_mstLt9211cVideoTiming[0x29] == 1) || (g_mstLt9211cVideoTiming[0x27] == 0)) {
    Drv_LvdsRx_SelfTimingSet();
    return;
  }
  return;
}


