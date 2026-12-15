/* Mod_MipiRptClkStb_Judge @ 0xffffff8008bba1b8/*Mod_MipiRptClkStb_Judge*/ body ffffff8008bba1b8-ffffff8008bba1ff */

void Mod_MipiRptClkStb_Judge(void)

{
  char cVar1;
  
  if (5 < bRamffffff800a2df7a4) {
    cVar1 = Drv_MipiRptClk_Change();
    if (cVar1 == '\x01') {
      printk((char *)0xffffff8009a32118/*<KERN_3>"MIPI Repeater Rx Clk Change\n"*/);
      Mod_SystemRx_SetState(2);
    }
  }
  return;
}


