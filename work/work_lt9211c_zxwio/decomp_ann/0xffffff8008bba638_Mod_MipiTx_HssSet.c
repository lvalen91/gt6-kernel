/* Mod_MipiTx_HssSet @ 0xffffff8008bba638/*Mod_MipiTx_HssSet*/ body ffffff8008bba638-ffffff8008bba6a3 */

void Mod_MipiTx_HssSet(void)

{
  int iVar1;
  
  if (cRamffffff800a2df85c == '\0') {
    iVar1 = 10;
  }
  else {
    iVar1 = ((uint)bRamffffff800a2df789 + (uint)bRamffffff800a2df78a * 3 + 9 >> 1) + 0x16;
    if (g_stMipiTx != '\x01') {
      iVar1 = (uint)bRamffffff800a2df78a + (bRamffffff800a2df789 + 0xd >> 1) + 0x14;
    }
  }
  Drv_MipiTx_Hss_Set(iVar1);
  return;
}


