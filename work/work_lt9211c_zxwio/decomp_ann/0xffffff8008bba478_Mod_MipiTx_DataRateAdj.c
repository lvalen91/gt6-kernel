/* Mod_MipiTx_DataRateAdj @ 0xffffff8008bba478/*Mod_MipiTx_DataRateAdj*/ body ffffff8008bba478-ffffff8008bba4df */

void Mod_MipiTx_DataRateAdj(void)

{
  uint uVar1;
  uint uVar2;
  
  uVar2 = 0;
  if ((uint)bRamffffff800a2df775 * (uint)bRamffffff800a2df774 != 0) {
    uVar2 = (iRamffffff800a2df77c * (uint)bRamffffff800a2df773 * 2) /
            ((uint)bRamffffff800a2df775 * (uint)bRamffffff800a2df774);
  }
  uVar1 = 80000;
  if (g_stMipiTx != '\0') {
    uVar1 = 120000;
  }
  uRamffffff800a2df778 = uVar1 + uVar2;
  if (uVar1 + uVar2 < 0x13881) {
    uRamffffff800a2df778 = 80000;
  }
  if (2699999 < uRamffffff800a2df778) {
    uRamffffff800a2df778 = 2700000;
  }
  return;
}


