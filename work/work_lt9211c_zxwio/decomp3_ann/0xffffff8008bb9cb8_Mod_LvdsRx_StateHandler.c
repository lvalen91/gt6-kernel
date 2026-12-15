/* Mod_LvdsRx_StateHandler @ 0xffffff8008bb9cb8/*Mod_LvdsRx_StateHandler*/ body ffffff8008bb9cb8-ffffff8008bb9df3 */

ulong Mod_LvdsRx_StateHandler(ulong param_1)

{
  uint uVar1;
  int iVar2;
  ulong uVar3;
  undefined8 uVar4;
  
  switch(uRamffffff800a2df7a4) {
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
    iVar2 = printk((char *)0xffffff8009a320ad/*<KERN_3>"LVDS RX Config\n"*/);
    Drv_LvdsRxPort_Set(iVar2);
    uRamffffff800a2df7a3 = Drv_LvdsRxVidFmt_Set();
    Drv_LvdsRxLaneNum_Set();
    Drv_LvdsRxPort_Swap();
    if ((cRamffffff800a2df855 == '\x01') || (cRamffffff800a2df853 == '\0')) {
      Drv_LvdsRx_SelfTimingSet();
    }
    uVar4 = 4;
    break;
  case 4:
    Mod_SystemRx_SetState(5);
    uVar3 = Drv_LvdsRxPll_Cali();
    if ((uVar3 & 0xff) == 0) {
      uVar1 = printk((char *)0xffffff8009a320bf/*<KERN_3>"Drv_LvdsRxPll_Cali() == FAIL\n"*/);
      uVar3 = (ulong)uVar1;
    }
    if (cRamffffff800a2df859 == '\x01') {
      iVar2 = printk((char *)0xffffff8009a320df/*<KERN_3>"dessc mode\n"*/);
      Drv_LvdsRx_DesscPll_Set(iVar2);
      uVar3 = Drv_LvdsRx_DesscDig_Set();
      return uVar3;
    }
    return uVar3;
  case 5:
    Drv_System_VidChkClk_Src_Sel(cRamffffff800a2df859 == '\x01');
    Drv_System_VidChk_Src_Sel(0);
    Drv_LvdsRx_VidChkDebug();
    Drv_Csc_Set();
    (*pcRamffffff800a2df7a8)(1);
    uVar4 = 6;
    break;
  default:
    goto LAB_ffffff8008bb9de8;
  }
  param_1 = Mod_SystemRx_SetState(uVar4);
LAB_ffffff8008bb9de8:
  return param_1;
}


