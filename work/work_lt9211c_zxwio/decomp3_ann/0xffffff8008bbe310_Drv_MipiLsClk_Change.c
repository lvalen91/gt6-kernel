/* Drv_MipiLsClk_Change @ 0xffffff8008bbe310/*Drv_MipiLsClk_Change*/ body ffffff8008bbe310-ffffff8008bbe363 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

bool Drv_MipiLsClk_Change(void)

{
  uint uVar1;
  
  uVar1 = Drv_System_FmClk_Get(0x1a);
  if (uVar1 == 0) {
    printk((char *)0xffffff8009a32b37/*<KERN_3>"MIPI Repeater Level shift Rx Clk Lost\n"*/);
  }
  else if (_ulMipiLsPixClk - 0x23U <= uVar1) {
    return _ulMipiLsPixClk + 0x23U < uVar1;
  }
  return true;
}


