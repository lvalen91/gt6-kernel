/* Mod_MipiLs_Handler @ 0xffffff8008bba168/*Mod_MipiLs_Handler*/ body ffffff8008bba168-ffffff8008bba1b3 */

void Mod_MipiLs_Handler(void)

{
  char cVar1;
  
  if (5 < bRamffffff800a2df7a4) {
    cVar1 = Drv_MipiLsClk_Change();
    if (cVar1 == '\x01') {
      printk((char *)0xffffff8009a320ed/*<KERN_3>"MIPI Repeater Level Shift Rx Clk Change\n"*/);
      Mod_SystemRx_SetState(2);
    }
  }
  Mod_MipiLs_StateHandler();
  return;
}


