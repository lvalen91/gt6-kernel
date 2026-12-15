/* Mod_LvdsRxDig_Set @ 0xffffff8008bb9c58/*Mod_LvdsRxDig_Set*/ body ffffff8008bb9c58-ffffff8008bb9cb7 */

void Mod_LvdsRxDig_Set(void)

{
  int iVar1;
  
  iVar1 = printk((char *)0xffffff8009a320ad/*<KERN_3>"LVDS RX Config\n"*/);
  Drv_LvdsRxPort_Set(iVar1);
  uRamffffff800a2df7a3 = Drv_LvdsRxVidFmt_Set();
  Drv_LvdsRxLaneNum_Set();
  Drv_LvdsRxPort_Swap();
  if ((cRamffffff800a2df855 == '\x01') || (cRamffffff800a2df853 == '\0')) {
    Drv_LvdsRx_SelfTimingSet();
    return;
  }
  return;
}


