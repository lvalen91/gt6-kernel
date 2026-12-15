/* Mod_TtlRx_StateHandler @ 0xffffff8008bbc350 body ffffff8008bbc350-ffffff8008bbc44b */

void Mod_TtlRx_StateHandler(void)

{
  undefined8 uVar1;
  
  uVar1 = 2;
  switch(g_stmChipRx[4]) {
  case 1:
    break;
  case 2:
    Ocm_Timer0_Delay1ms(100);
    Drv_TtlRx_PhyPowerOn();
    Drv_TtlRxClk_Sel();
    Drv_System_ActRx_Sel(2);
    uVar1 = 3;
    break;
  case 3:
    Drv_TtlRxDdrMode_Set();
    Drv_TtlRxHalfBit_Set();
    Drv_TtlRxDig_Set();
    Drv_TtlRxMapping_Set();
    uVar1 = 4;
    break;
  case 4:
    Drv_TtlRx_Pll_Set(2);
    if (g_mstLt9211cVideoTiming[0x22] == 1) {
      Drv_System_VidChkClk_Src_Sel(0);
      Drv_System_VidChk_Src_Sel(6);
      Drv_TtlRx_SelfTimingSet();
    }
    if (g_mstLt9211cVideoTiming[0x1f] != 0) {
      Drv_System_VidChk_Src_Sel(2);
      Drv_TtlRx_DeSyncModeSet();
    }
    uVar1 = 5;
    break;
  case 5:
    Drv_System_VidChkClk_Src_Sel(1);
    Drv_System_VidChk_Src_Sel(2);
    Drv_TtlRx_ClkChkDebug();
    Drv_TtlRx_VidChkDebug();
    Drv_Csc_Set();
    (*(code *)g_stmChipRx._8_8_)(1);
    uVar1 = 6;
    break;
  default:
    goto LAB_ffffff8008bbc440;
  }
  Mod_SystemRx_SetState(uVar1);
LAB_ffffff8008bbc440:
  return;
}


