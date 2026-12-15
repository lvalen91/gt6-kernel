/* Mod_LvdsTx_StateHandler @ 0xffffff8008bb9f00/*Mod_LvdsTx_StateHandler*/ body ffffff8008bb9f00-ffffff8008bba00b */

void Mod_LvdsTx_StateHandler(void)

{
  char cVar1;
  undefined8 uVar2;
  
  switch(uRamffffff800a2df79e) {
  case 1:
    uVar2 = 2;
    break;
  case 2:
    if (g_stChipTx == '\x01') {
      Drv_LVDS_TxPhy_PowerOff();
      g_stChipTx = '\0';
    }
    if (cRamffffff800a2df79d != '\x01') {
      return;
    }
    Drv_System_TxSram_Sel(0);
code_r0xffffff8008bb9ff8/*"`"*/:
    uVar2 = 3;
    break;
  case 3:
    if (cRamffffff800a2df848 == '\0') {
      uRamffffff800a2df7e0 = Drv_System_FmClk_Get(0x1a);
    }
    if (cRamffffff800a2df848 == '\x03') {
      uRamffffff800a2df7e0 = Drv_System_FmClk_Get(0x10);
    }
    if (cRamffffff800a2df848 == '\x06') {
      uRamffffff800a2df7e0 = Drv_System_FmClk_Get(0x1a);
    }
    Drv_Lvds_TxPll_RefPixClk_Set();
    Drv_Lvds_TxPll_Config();
    cVar1 = Drv_Lvds_TxPll_Cali();
    if (cVar1 != '\x01') goto code_r0xffffff8008bb9ff8/*"`"*/;
    uVar2 = 4;
    break;
  case 4:
    Drv_VideChkAll_Get(&g_stmVidChk);
    Drv_Lvds_TxPhy_Poweron();
    Drv_Lvds_TxPort_Set();
    Drv_Lvds_TxVidFmt_Set();
    Drv_Lvds_TxLaneNum_Set();
    Drv_Lvds_TxPort_Swap();
    Drv_Lvds_TxPort_Copy();
    Drv_Lvds_TxSw_Rst();
    uVar2 = 5;
    break;
  default:
    goto LAB_ffffff8008bba000;
  }
  Mod_SystemTx_SetState(uVar2);
LAB_ffffff8008bba000:
  return;
}


