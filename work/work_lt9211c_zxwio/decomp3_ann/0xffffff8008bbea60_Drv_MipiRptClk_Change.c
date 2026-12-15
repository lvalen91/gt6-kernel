/* Drv_MipiRptClk_Change @ 0xffffff8008bbea60/*Drv_MipiRptClk_Change*/ body ffffff8008bbea60-ffffff8008bbeab3 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

bool Drv_MipiRptClk_Change(void)

{
  uint uVar1;
  
  uVar1 = Drv_System_FmClk_Get(0x1a);
  if (uVar1 == 0) {
    printk((char *)0xffffff8009a32c36/*<KERN_3>"MIPI Repeater Rx Clk Lost\n"*/);
  }
  else if (_ulMipiRptPixClk - 0x23U <= uVar1) {
    return _ulMipiRptPixClk + 0x23U < uVar1;
  }
  return true;
}


