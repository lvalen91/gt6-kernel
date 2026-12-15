/* Mod_MipiLs_StateHandler @ 0xffffff8008bba0d0/*Mod_MipiLs_StateHandler*/ body ffffff8008bba0d0-ffffff8008bba163 */

void Mod_MipiLs_StateHandler(void)

{
  char cVar1;
  undefined8 uVar2;
  
  switch(uRamffffff800a2df7a4) {
  case 2:
    Drv_MipiLs_ClkSel();
    Drv_MipiLsRxPhy_Set();
    Drv_MipiLsRxDig_Set();
    uVar2 = 4;
    break;
  default:
    return;
  case 4:
    Drv_MipiLsTx_PllSet();
    cVar1 = Drv_MipiLsTx_PllCali();
    if (cVar1 == '\x01') {
      uVar2 = 5;
      break;
    }
  case 1:
    uVar2 = 2;
    break;
  case 5:
    Drv_MipiLsTxPhy_Set();
    Drv_MipiLsBta_Set();
    uVar2 = 6;
    break;
  case 6:
    Drv_MipiLsClk_Check();
    return;
  }
  Mod_SystemRx_SetState(uVar2);
  return;
}


