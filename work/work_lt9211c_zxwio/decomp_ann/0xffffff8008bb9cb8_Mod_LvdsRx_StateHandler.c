/* Mod_LvdsRx_StateHandler @ 0xffffff8008bb9cb8/*Mod_LvdsRx_StateHandler*/ body ffffff8008bb9cb8-ffffff8008bb9df3 */

void Mod_LvdsRx_StateHandler(void)

{
  char cVar1;
  undefined8 uVar2;
  
  switch(uRamffffff800a2df7a4) {
  case 1:
    uVar2 = 2;
    break;
  case 2:
    Drv_LvdsRx_PhySet();
    Drv_LvdsRx_ClkSel();
    Drv_System_ActRx_Sel(0);
    Drv_LvdsRx_DataPathSel();
    uVar2 = 3;
    break;
  case 3:
    printk(0xffffff8009a320ad/*<KERN_3>"LVDS RX Config\n"*/);
    Drv_LvdsRxPort_Set();
    uRamffffff800a2df7a3 = Drv_LvdsRxVidFmt_Set();
    Drv_LvdsRxLaneNum_Set();
    Drv_LvdsRxPort_Swap();
    if ((cRamffffff800a2df855 == '\x01') || (cRamffffff800a2df853 == '\0')) {
      Drv_LvdsRx_SelfTimingSet();
    }
    uVar2 = 4;
    break;
  case 4:
    Mod_SystemRx_SetState(5);
    cVar1 = Drv_LvdsRxPll_Cali();
    if (cVar1 == '\0') {
      printk(0xffffff8009a320bf/*<KERN_3>"Drv_LvdsRxPll_Cali() == FAIL\n"*/);
    }
    if (cRamffffff800a2df859 == '\x01') {
      printk(0xffffff8009a320df/*<KERN_3>"dessc mode\n"*/);
      Drv_LvdsRx_DesscPll_Set();
      Drv_LvdsRx_DesscDig_Set();
      return;
    }
    return;
  case 5:
    Drv_System_VidChkClk_Src_Sel(cRamffffff800a2df859 == '\x01');
    Drv_System_VidChk_Src_Sel(0);
    Drv_LvdsRx_VidChkDebug();
    Drv_Csc_Set();
    (*pcRamffffff800a2df7a8)(1);
    uVar2 = 6;
    break;
  default:
    goto LAB_ffffff8008bb9de8;
  }
  Mod_SystemRx_SetState(uVar2);
LAB_ffffff8008bb9de8:
  return;
}


