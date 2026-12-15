/* Mod_MipiRpt_StateHandler @ 0xffffff8008bba200/*Mod_MipiRpt_StateHandler*/ body ffffff8008bba200-ffffff8008bba28b */

void Mod_MipiRpt_StateHandler(void)

{
  char cVar1;
  undefined8 uVar2;
  
  switch(uRamffffff800a2df7a4) {
  case 1:
    uVar2 = 2;
    break;
  case 2:
    Drv_MipiRpt_ClkSel();
    Drv_MipiRptTx_SkewCali();
    Drv_MipiRptRxPhy_Set();
    Drv_MipiRptRxDig_Set();
    uVar2 = 4;
    break;
  default:
    goto LAB_ffffff8008bba284;
  case 4:
    cVar1 = Drv_MipiRptTx_PllSet();
    if (cVar1 != '\x01') {
      return;
    }
    Drv_MipiRptTx_PllCali();
    uVar2 = 5;
    break;
  case 5:
    Drv_MipiRptTxPhy_Set();
    Drv_MipiRptBta_Set();
    uVar2 = 6;
  }
  Mod_SystemRx_SetState(uVar2);
LAB_ffffff8008bba284:
  return;
}


