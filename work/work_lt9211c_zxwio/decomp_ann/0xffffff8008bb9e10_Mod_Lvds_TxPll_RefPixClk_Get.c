/* Mod_Lvds_TxPll_RefPixClk_Get @ 0xffffff8008bb9e10/*Mod_Lvds_TxPll_RefPixClk_Get*/ body ffffff8008bb9e10-ffffff8008bb9e9f */

void Mod_Lvds_TxPll_RefPixClk_Get(void)

{
  if (cRamffffff800a2df848 == '\0') {
    uRamffffff800a2df7e0 = Drv_System_FmClk_Get(0x1a);
  }
  if (cRamffffff800a2df848 == '\x03') {
    uRamffffff800a2df7e0 = Drv_System_FmClk_Get(0x10);
  }
  if (cRamffffff800a2df848 == '\x06') {
    uRamffffff800a2df7e0 = Drv_System_FmClk_Get(0x1a);
  }
  return;
}


