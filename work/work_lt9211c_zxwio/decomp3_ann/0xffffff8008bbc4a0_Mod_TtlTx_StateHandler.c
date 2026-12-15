/* Mod_TtlTx_StateHandler @ 0xffffff8008bbc4a0/*Mod_TtlTx_StateHandler*/ body ffffff8008bbc4a0-ffffff8008bbc583 */

void Mod_TtlTx_StateHandler(void)

{
  undefined8 uVar1;
  
  switch(uRamffffff800a2df79e) {
  case 1:
    uVar1 = 2;
    break;
  case 2:
    Drv_TTlTxPhy_Poweroff();
    if (g_stChipTx == '\x01') {
      g_stChipTx = '\0';
    }
    if (cRamffffff800a2df79d != '\x01') {
      return;
    }
    if ((cRamffffff800a2df848 == '\x02') && (cRamffffff800a2df859 == '\0')) {
      Drv_DesscPll_ForTtlTx();
    }
    if (cRamffffff800a2df848 == '\b') {
      Drv_DesscPll_ForTtlTx();
    }
    Drv_TtlTxHalfBit_Set();
    Drv_TtlTxSyncInter_Set();
    Drv_TtlTxDdrMode_Set();
    Drv_TTlTxPhy_Poweron();
    uVar1 = 3;
    break;
  case 3:
    uVar1 = 4;
    break;
  case 4:
    Drv_VideChkAll_Get(&g_stmVidChk);
    Drv_TtlTxDig_Set();
    Drv_TtlTxMapping_Set();
    Drv_TtlTxPhase_Set();
    uVar1 = 5;
    break;
  default:
    goto LAB_ffffff8008bbc578;
  }
  Mod_SystemTx_SetState(uVar1);
LAB_ffffff8008bbc578:
  return;
}


