/* Mod_MipiLsClkStb_Judge @ 0xffffff8008bba088/*Mod_MipiLsClkStb_Judge*/ body ffffff8008bba088-ffffff8008bba0cf */

void Mod_MipiLsClkStb_Judge(void)

{
  char cVar1;
  
  if (5 < bRamffffff800a2df7a4) {
    cVar1 = Drv_MipiLsClk_Change();
    if (cVar1 == '\x01') {
      printk((char *)0xffffff8009a320ed/*<KERN_3>"MIPI Repeater Level Shift Rx Clk Change\n"*/);
      Mod_SystemRx_SetState(2);
    }
  }
  return;
}


