/* Mod_LvdsRx_StateHandler @ 0xffffff8008bb9cb8 body ffffff8008bb9cb8-ffffff8008bb9df3 */

ulong Mod_LvdsRx_StateHandler(ulong param_1)

{
  uint uVar1;
  int iVar2;
  ulong uVar3;
  undefined8 uVar4;
  
  switch(g_stmChipRx[4]) {
  case 1:
    uVar4 = 2;
    break;
  case 2:
    Drv_LvdsRx_PhySet();
    Drv_LvdsRx_ClkSel();
    Drv_System_ActRx_Sel(0);
    Drv_LvdsRx_DataPathSel();
    uVar4 = 3;
    break;
  case 3:
    iVar2 = printk((char *)0xffffff8009a320ad);
    Drv_LvdsRxPort_Set(iVar2);
    g_stmChipRx[3] = Drv_LvdsRxVidFmt_Set();
    Drv_LvdsRxLaneNum_Set();
    Drv_LvdsRxPort_Swap();
    if ((g_mstLt9211cVideoTiming[0x29] == 1) || (g_mstLt9211cVideoTiming[0x27] == 0)) {
      Drv_LvdsRx_SelfTimingSet();
    }
    uVar4 = 4;
    break;
  case 4:
    Mod_SystemRx_SetState(5);
    uVar3 = Drv_LvdsRxPll_Cali();
    if ((uVar3 & 0xff) == 0) {
      uVar1 = printk((char *)0xffffff8009a320bf);
      uVar3 = (ulong)uVar1;
    }
    if (g_mstLt9211cVideoTiming[0x2d] == 1) {
      iVar2 = printk((char *)0xffffff8009a320df);
      Drv_LvdsRx_DesscPll_Set(iVar2);
      uVar3 = Drv_LvdsRx_DesscDig_Set();
      return uVar3;
    }
    return uVar3;
  case 5:
    Drv_System_VidChkClk_Src_Sel(g_mstLt9211cVideoTiming[0x2d] == 1);
    Drv_System_VidChk_Src_Sel(0);
    Drv_LvdsRx_VidChkDebug();
    Drv_Csc_Set();
    (*(code *)g_stmChipRx._8_8_)(1);
    uVar4 = 6;
    break;
  default:
    goto LAB_ffffff8008bb9de8;
  }
  param_1 = Mod_SystemRx_SetState(uVar4);
LAB_ffffff8008bb9de8:
  return param_1;
}


