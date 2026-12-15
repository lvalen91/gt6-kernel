/* Mod_MipiLsClkStb_Judge @ 0xffffff8008bba088 body ffffff8008bba088-ffffff8008bba0cf */

void Mod_MipiLsClkStb_Judge(void)

{
  char cVar1;
  
  if (5 < bRamffffff800a2df7a4) {
    cVar1 = Drv_MipiLsClk_Change();
    if (cVar1 == '\x01') {
      printk((char *)0xffffff8009a320ed);
      Mod_SystemRx_SetState(2);
    }
  }
  return;
}


